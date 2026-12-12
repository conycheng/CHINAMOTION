/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Short Middleware
 *     Code: curber.     Date: 2002-06-27.
 *     Note
 *         Modify: 2002-07-08, 增加对类型的支持. curber.
 *
 *****************************************************************/
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/MacroFun.h"
#include "../include/Date.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"

#include "../include/SMGPacket.h"
#include "../include/RecvMsg.h"

extern "C" {
#include <sys/socket.h>
#include <sys/time.h>
#include <sys/types.h>
#include <netinet/in.h>
#include <arpa/inet.h>
#include <sys/ioctl.h>
#include <fcntl.h>
#include <unistd.h>
}

#define _NWORDER
/*************************************************
  接收短信元素.接收到的东西放在系统变量
**************************************************/
CRecvMsg::CRecvMsg() {
    m_strCmd = "";
    m_chSeperate = '\0';
    m_nParamCounts = 0;
    m_bSensibility = false;
    m_strRelayIP = "";
    m_nRelayPort = 0;
    m_hSocket = 0;
}

CRecvMsg::CRecvMsg(SMEID smeid, CVarHouse* pVars) : CSME(SME_RECVMSG, smeid) {
    m_strCmd = "";
    m_chSeperate = '\0';
    m_nParamCounts = 0;
    m_pVars = pVars;
    m_bSensibility = false;
    m_strRelayIP = "";
    m_nRelayPort = 0;
    m_hSocket = 0;
}

CRecvMsg::~CRecvMsg() {
    //LOG("~CRecvMsg()");
    Close();
}
//XPL使用方法

int CRecvMsg::getEvtList(SMEEVT_ITEM evtlist[]) {
    SMEEVT_ITEM  EvtList[2];
    REGEVT(0, "onOK", 0);
    REGEVT(1, "onError", 1);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);
}


void CRecvMsg::setMsgFormat(String strCmd, char chSeperate,UINT nParamCounts,Bool bSensibility)
{
    if(nParamCounts >= MAX_PARAM_COUNTS)
        return;

    m_strCmd = strCmd;
    m_chSeperate = chSeperate;
    m_nParamCounts = nParamCounts;
	m_bSensibility = bSensibility;
	
    //向UserVarHouse设置系统变量.
    m_pVars->setVar("CMD", &m_strCmd);
    String str = String(m_chSeperate,1); //一个字符构成String.
    
    m_pVars->setVar("INPUTSEPERATE", (String*)&str);
	
}
void CRecvMsg::setRelay(String strRelayIP, int nRelayPort)
{
    m_strRelayIP = strRelayIP;
    m_nRelayPort = nRelayPort;
}

void CRecvMsg::setParam(int index,String strParamName, String strParamType)
{
    if (index >= MAX_PARAM_COUNTS)
         return;
    
    if(strParamName[0] == '@')
      m_strParamArray[index] = strParamName.substr(1);
    else  
      m_strParamArray[index] = strParamName;
    m_strTypeArray[index] = strParamType;
    	            
}

void CRecvMsg::debug(){
    cout <<"接收短信SME：CRecvMsg(ID:" << getID() << ")" << endl;
    cout <<"\t--模板命令:" << m_strCmd << endl;
    cout <<"\t--模板参数分隔符:" << m_chSeperate << endl;
    for(int i=0; i<m_nParamCounts; i++){
    cout <<"\t--模板第" << i <<"个参数:@" << m_strParamArray[i] << endl;
    cout <<"\t--模板第" << i <<"个参数类型:" << m_strTypeArray[i] << endl;
    }
    cout <<"----------" << endl;
}

//Runtime使用的方法
void CRecvMsg::TransferMsg(CSMGPacket &pkt) {
    m_pkt = pkt;
}

//FDL使用的方法
EVENT CRecvMsg::toDo() 
{	
    SMELOG("-->接收短信SME");	
    if (m_pkt.getPacketLen() == 0){
    	SMELOG("错误：短信包无数据");
        return onERROR;
    }    
        

    if (m_nParamCounts > MAX_PARAM_COUNTS){
    	SMELOG("错误：模板参数个数太多");
        return onERROR;
     }   


    for(int i=0; i<m_nParamCounts; i++){
	    //向UserVarHouse增加变量.
	    if(m_strTypeArray[i] == "INT"){
	    	Int tmpInt = 0;
	    	m_pVars->addVar(m_strParamArray[i], (Int*)&tmpInt);   
	    	 	        
	    }else if(m_strTypeArray[i] == "FLOAT"){
	    	Float tmpFloat = 0;
	    	m_pVars->addVar(m_strParamArray[i], (Float*)&tmpFloat);    
		
	    }else if(m_strTypeArray[i] == "STRING"){
	    	String tmpString = "";
	    	m_pVars->addVar(m_strParamArray[i], (String*)&tmpString);    			
	    	
	    }else if(m_strTypeArray[i] == "DATE"){
	    	Date  tmpDate;
	    	m_pVars->addVar(m_strParamArray[i], (Date*)&tmpDate);    
	    	
	    }else if(m_strTypeArray[i] == "BOOL"){
	    	Bool  tmpBool = false;		
	    	m_pVars->addVar(m_strParamArray[i], (Bool*)&tmpBool);    
	    	
	    }
    }

   /*****************************************
    	以下部分是Relay信息包到另外一台机器
    	不管信息发送成功还是失败,都返回onOK
    *****************************************/
    if(m_strRelayIP != "" && m_nRelayPort > 0){
    	//如果连接断开了. 再次建立连接
    	if(m_hSocket == 0){
    		if(Connect() == false)
				SMELOG("TCP连接%s:%d失败",m_strRelayIP.c_str(), m_nRelayPort);					
			else
				SMELOG("TCP连接%s:%d成功",m_strRelayIP.c_str(), m_nRelayPort);					
		}
		if(m_hSocket != 0){
			//Relay信息
    		if(true == SendPkt(m_pkt.getPacketBuffer(), m_pkt.getPacketLen()))
    			SMELOG("Relay数据包(长度:%d)成功",m_pkt.getPacketLen());
    		else
    			SMELOG("Relay数据包(长度:%d)失败",m_pkt.getPacketLen());
	    	
    		char recvbuf[256] = { 0 };    
    		int len=RecvPkt(recvbuf,sizeof(recvbuf));	
    		SMELOG("ACK数据包(长度:%d)", len);
    	}    			    	
    }
    /*****************************************
    	结束
    *****************************************/
        
    int counts = 0;
    String cmdparam[256] = { "" };
    
    //取出CSMGPacket中的各个字段.放入到变量中.
    char      pdata[1024];
    ATTR_TYPE type;
    int       len = 0;
    
    //首先判断是上行的是状态包还是SUBMIT_RESP消息包
    MSG_TYPE msgtype = 0;
    msgtype = m_pkt.getPacketType();
    if(msgtype == TYPE_SUBMIT_RESP || msgtype == TYPE_SUBMIT_RECP)
    {
    	//一定有Attr_GW_Message_Id,Attr_Message_State,Attr_Error_Code,    	
    	Int msgseq = 0;
    	if(m_pkt.getAttribute(Attr_GW_Message_Id, type, (void*)&msgseq, len) != true)
        	return onERROR;  
        SMELOG("GW_Message_Id(MSGSEQ):0x%08x", msgseq);       
        m_pVars->setVar(String("MSGSEQ"), (Int*)&msgseq);        
       
        if(msgtype == TYPE_SUBMIT_RECP){  
        	//能收到：Message_State，Dest_Terminal_Id，Registered_delivery，Done_Time，Submit_Time
        	memset(pdata,0x00,sizeof(pdata));
	    	if(m_pkt.getAttribute(Attr_Dest_Terminal_Id, type, (void*)&pdata, len) != true)
	        	return onERROR; 
	        //Attr_Dest_Terminal_Id 放到@DESTMOBILE中去
	   		String destmobile = pdata;       
	        m_pVars->setVar(String("DESTMOBILE"), &destmobile);	   
	        SMELOG("DESTMOBILE:%s", destmobile.c_str());
        	//////////////////////////
	        memset(pdata,0x00,sizeof(pdata));
	    	if(m_pkt.getAttribute(Attr_Message_State, type, (void*)&pdata, len) != true)
	        	return onERROR; 
	        //Attr_Message_State 放到@MESSAGE_STATE中去 
	   		String message_state = pdata;       
	        m_pVars->setVar(String("MESSAGE_STATE"), &message_state);	   
	        SMELOG("MESSAGE_STATE:%s", message_state.c_str());
    	}
             	
		if(msgtype == TYPE_SUBMIT_RESP){
			//可能还有Attr_Error_Code
			Int error_code = 0;
	    	if(m_pkt.getAttribute(Attr_Error_Code, type, (void*)&error_code, len) != true)
	        	return onERROR; 		
	      	m_pVars->setVar(String("ERROR_CODE"), &error_code);	   
	        SMELOG("ERROR_CODE:%d", error_code);
    	}
        
      	return  onOK;
    }
    
    //取源手机号码.
    memset(pdata,0x00,sizeof(pdata));
    if(m_pkt.getAttribute(Attr_Src_Terminal_Id, type, pdata, len) != true)
        return onERROR;   
    
    SMELOG("手机源号码:%s", pdata);
          
    char tmp[1024];
    memset(tmp,0x00,sizeof(tmp));
    memcpy(tmp,pdata,len);    
    String orgimobile = tmp;    
    m_pVars->setVar(String("ORGIMOBILE"), &orgimobile);        
    
    //取彩信文件编号MMS_ID
    // begin:: added by zhst 2003/11/20
    //         modified by zhst 2003/12/02
    memset(pdata,0x00,sizeof(pdata));
    if(m_pkt.getAttribute(Attr_MMS_Id, type, pdata, len))
    {
	SMELOG("手机源号码:%s", pdata);
	memset(tmp,0x00,sizeof(tmp));
	memcpy(tmp,pdata,len);
	String mms_id = tmp;
    	m_pVars->setVar(String("MMS_ID"), &mms_id);
    }
    // end:: added by zhst


    //取目标手机号码.
    memset(pdata,0x00,sizeof(pdata));
    if(m_pkt.getAttribute(Attr_Dest_Terminal_Id, type, pdata, len) != true)
        return onERROR;  
    
    SMELOG("目标号码:%s", pdata);
              
    memset(tmp,0x00,sizeof(tmp));
    memcpy(tmp,pdata,len);    
    String destmobile = tmp;    
    m_pVars->setVar(String("DESTMOBILE"), &destmobile);   
    m_pVars->setVar(String("SERVICE_NUM"), &destmobile);   //上行而言，目标号码就是短信接入号。
    
	Bool bFixedNoContent = false;
	int  GW_Message_Id = 0xffffffff;
	int  Subscribe_Type = 0x000000ff;
	String Service_ID = "";
    if(m_pkt.getAttribute(Attr_GW_Message_Id,type,&GW_Message_Id,len) == true){
    	m_pVars->setVar(String("GW_MESSAGE_ID"),(Int*)&GW_Message_Id);
    	SMELOG("GW_MESSAGE_ID:%d", (unsigned int)GW_Message_Id);
    	
    	m_pkt.getAttribute(Attr_Service_Id,type,pdata,len);
    	Service_ID = pdata;
    	m_pVars->setVar(String("SERVICE_ID"),(String*)&Service_ID);    	
    	SMELOG("SERVICE_ID:%s", pdata);
    	
        m_pkt.getAttribute(Attr_Fixed_Subscribe_Type,type,&Subscribe_Type,len);
        m_pVars->setVar(String("FIXED_SUBSCRIBE_TYPE"),(Int*)&Subscribe_Type);
        SMELOG("FIXED_SUBSCRIBE_TYPE:%d", Subscribe_Type);
        
        if(Subscribe_Type == 0 || Subscribe_Type == 1 || Subscribe_Type == 2)                           
             bFixedNoContent = true; 
    }    

    //取手机信息内容.
    if(bFixedNoContent){		            
        strcpy(tmp,"{Fixed_Subscribe}"); //固网短信虚设一个短信内容。
    }else {    	
	    memset(pdata,0x00,sizeof(pdata));
	    if (m_pkt.getAttribute(Attr_Content, type, pdata, len) != true)
	        return onERROR;  
   	    SMELOG("短信内容:%s", pdata);        
	    if(Subscribe_Type == 3){ //固网交互请求，内容是Request_Method =1,2,3,4,5
    		int Request_Method = 0;
    		memcpy(&Request_Method,pdata,1);
    		m_pVars->setVar(String("FIXED_REQUEST_METHOD"),(Int*)&Request_Method);
    		SMELOG("FIXED_REQUEST_METHOD:%d", Request_Method);
    	}	            
	    memset(tmp,0x00,sizeof(tmp));
	    memcpy(tmp,pdata,len); 
	}   
    String content = tmp;         
    m_pVars->setVar(String("MSGCONTENT"),(String*)&content);
    
    //如果m_strCmd是"{*}',表示不分解cmd p1 p2 p3...   #2002-10-25 curber.
    //如果m_strCmd是"{xxxx}',表示不分解cmd p1 p2 p3... "xxxx"是数字  #2003-06-12 curber.
    //if(m_strCmd == "{*}")
    //	return onOK;
    //end
    if(m_strCmd.length() > 0){
    	if(m_strCmd.at(0) == '{' && m_strCmd.at(m_strCmd.length()-1) == '}')
        	return onOK;
        if(m_strCmd.at(0) == '%' && m_strCmd.at(m_strCmd.length()-1) == '%')
        	return onOK;        	
    }
        
    counts = UTIL::parseMsg(content, m_chSeperate, cmdparam);
    
    int pcounts = counts-1;
    m_pVars->setVar(String("PCOUNTS"), (Int*)&pcounts);
    
#ifdef ENABLE_PARAMCOUNTS    
    if (counts != m_nParamCounts+1)
        return onERROR;
#endif        

    if (counts > MAX_PARAM_COUNTS)
        return onERROR;

    //if (cmdparam[0] != m_strCmd) //收到的短信命令不符，应该是消息分发错了。2003-06-25去掉,因为服务可能是忽略大小写.
    //    return onERROR;
    
    String key = cmdparam[0];
    m_pVars->setVar(String("CMD"), (String*)&key);   
    
    //2003-09-01 去掉下4行
    //String sep = String(m_chSeperate,1); //一个字符构成String.
    //m_pVars->setVar(String("INPUTSEPERATE"),(String*)&sep);    
    //Int couts = m_nParamCounts;
    //m_pVars->setVar(String("INPUTPARAMCOUNTS"),(Int*)&couts);
        
    for (int i = 0; i < m_nParamCounts; i++) {//给变量赋值. 
            if(m_strTypeArray[i] == "INT"){
             	Int tmpInt = atoi(cmdparam[i+1].c_str());
             	m_pVars->setVar(m_strParamArray[i], (Int*)&tmpInt);   
             	 	        
             }else if(m_strTypeArray[i] == "FLOAT"){
             	Float tmpFloat =  atof(cmdparam[i+1].c_str());  
             	m_pVars->setVar(m_strParamArray[i], (Float*)&tmpFloat);    
         
             }else if(m_strTypeArray[i] == "STRING"){
             	String tmpString =  cmdparam[i+1];
             	m_pVars->setVar(m_strParamArray[i], (String*)&tmpString);    			
             	
             }else if(m_strTypeArray[i] == "DATE"){
             	Date  tmpDate = Date(cmdparam[i+1].c_str());
             	m_pVars->setVar(m_strParamArray[i], (Date*)&tmpDate);    
             	
             }else if(m_strTypeArray[i] == "BOOL"){
             	Bool  tmpBool = (cmdparam[i+1] == BOOLTRUE) ? true : false;		
             	m_pVars->setVar(m_strParamArray[i], (Bool*)&tmpBool);    
             	
             }else
                return onERROR;
               
    }   //end for. 
    
    return onOK;
}

/* no-block connect() */
Bool  CRecvMsg::Connect()
{
/////////////
    struct sockaddr_in sockaddr;	
    //int opt_val = 1;
    int rtn = 0;	
        	
    int sockfd = socket(AF_INET, SOCK_STREAM, 0);
    if(sockfd == -1) {
        return false;
    }

    int opts = 0;
    opts = O_NONBLOCK | fcntl(sockfd,F_GETFL);
    fcntl(sockfd,F_SETFL,opts);
        
    bzero(&sockaddr, sizeof(sockaddr));
    sockaddr.sin_family=AF_INET;
    sockaddr.sin_port=htons(m_nRelayPort);
    sockaddr.sin_addr.s_addr=inet_addr(m_strRelayIP.c_str());
	
    rtn= connect(sockfd, (struct sockaddr *)&sockaddr, sizeof(sockaddr));
	struct timeval timeout;
	timeout.tv_sec =  1; //1秒钟
    timeout.tv_usec = 0;
	fd_set wset;
	int times = 0;
    while(times <5){ //查询5次
		FD_ZERO(&wset);	
		FD_SET(sockfd, &wset);
		select(sockfd+1,0,&wset,0, &timeout);
		if(FD_ISSET(sockfd,&wset)){ //writeable
			int opt=0;
            int len;    
            getsockopt(sockfd,SOL_SOCKET,SO_ERROR, (void*)&opt, (socklen_t*)&len);
            if(opt != 0 ){
            	usleep(10000);
            	times++;  
            	continue;
            }  
            m_hSocket = sockfd;	
            return true;      	
         } //if
         times++;  	  	
	}//while    
	
	close(sockfd);
	return false;
	  
}	

/* block connect() */
/*
Bool  CRecvMsg::Connect()
{
/////////////
    struct sockaddr_in sockaddr;	
    //int opt_val = 1;
    int rtn = 0;	
        	
    int sockfd = socket(AF_INET, SOCK_STREAM, 0);
    if(sockfd == -1) {
        return false;
    }
    
    bzero(&sockaddr, sizeof(sockaddr));
    sockaddr.sin_family=AF_INET;
    sockaddr.sin_port=htons(m_nRelayPort);
    sockaddr.sin_addr.s_addr=inet_addr(m_strRelayIP.c_str());

    rtn= connect(sockfd, (struct sockaddr *)&sockaddr, sizeof(sockaddr));
    if(rtn == -1) {
  	  close(sockfd);  	  
	  return false;
    }
  
    //ioctl(sockfd,FIONBIO,(void *)&opt_val);
    int opts = 0;
    opts = O_NONBLOCK | fcntl(sockfd,F_GETFL);
    fcntl(sockfd,F_SETFL,opts);
      
    m_hSocket = sockfd;	
    return true;
}	
*/
void  CRecvMsg::Close()
{
	if(m_hSocket <= 0){
    	SMELOG("TCP连接已断开");	
        return;
    }	
    
    close(m_hSocket);
    m_hSocket = 0;
    
    SMELOG("TCP连接断开成功");	
}
Bool CRecvMsg::SendPkt(char *sendbuf, int len)
{
	struct timeval timeout;
	timeout.tv_sec =  0;
    timeout.tv_usec = 1000;
	fd_set eset; //wset
	//FD_ZERO(&wset);
	FD_ZERO(&eset);
	FD_SET(m_hSocket, &eset);
	select(m_hSocket+1,0,0,&eset, &timeout);
	if(FD_ISSET(m_hSocket,&eset)){ //except 
		close(m_hSocket);
		m_hSocket = 0;
	}
	
	if(m_hSocket <= 0)   Connect(); //重连接
	if(m_hSocket <= 0)   return false;
	    	
	if(len != write(m_hSocket, sendbuf, len)){
		close(m_hSocket);
   		m_hSocket = 0;
		return false;
	}
		
	return true;	
}	
int CRecvMsg::RecvPkt(char *recvbuf, int len)
{	
    int rtn = 0;
 	
	if(m_hSocket <= 0)   toDo(); //重连接
	if(m_hSocket <= 0)   return -4;

 	time_t curtime, lasttime;	     	
 	time(&lasttime);
 	rtn = 0;
 	while(rtn != 4 ){
 		time(&curtime);
 		if(curtime-lasttime > 5){ //5秒超时,断开Socket 			
   			close(m_hSocket);
   			m_hSocket = 0;
   			return -1;
 		}	
 		rtn = read(m_hSocket, recvbuf, 4);   //读长度表示字段。
 		//SMELOG("rtn:%d",rtn);
   		if(rtn < 0 && errno != EAGAIN){   		
   			close(m_hSocket);
   			m_hSocket = 0;   			
   			return -2;
   		}
   		//if(rtn == 0){
   		if(rtn == -1 && errno == EAGAIN){
   		   usleep(100000);
   		   continue;
   		}
   	}
   	
   	int pktlen = 0;
   	memcpy(&pktlen,recvbuf,4);   
#ifdef _NWORDER
   	pktlen = ntohl(pktlen);
#endif   
   	if(pktlen > 2*1024){ //包太长   		
   		close(m_hSocket);
   		m_hSocket = 0;
   		return -3;   		
   	}
   	
   	int llen = pktlen-4; //要读取的剩余的长度   	   	
   	time(&lasttime);
   	rtn = 0;
 	while(rtn != llen ){
 		time(&curtime);
 		if(curtime-lasttime > 5){ //5秒超时,断开Socket 			
   			close(m_hSocket);
   			m_hSocket = 0;
   			return -1;
 		} 		
  		llen -= rtn;
		rtn = read(m_hSocket, &recvbuf[pktlen-llen], llen);
   		if(rtn < 0 && errno != EAGAIN){   		   			
   			close(m_hSocket);
   			m_hSocket = 0;
   			return -2;
   		}
   		//if(rtn == 0){
   		if(rtn == -1 && errno == EAGAIN){
   		   usleep(100000);
   		   continue;
   		} 
   		  				
 	} //while
 	
 	return pktlen;
}
