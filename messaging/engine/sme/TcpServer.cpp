/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Service Middleware
 *     Code: curber.     Date: 2003-08-10.
 *     Note
 *         Modify:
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

#include "../include/TcpServer.h" 

extern "C" {
#include <sys/socket.h>
#include <netinet/in.h>
#include <arpa/inet.h>
#include <sys/ioctl.h>
}
 
pthread_mutex_t  CSMP::m_mutex = PTHREAD_MUTEX_INITIALIZER;
   	
//构造对象
CTcpServer::CTcpServer()
{
    m_strUser = "";
    m_strPasswd = "";
    m_nPort = 1277;
    m_nMaxClient = 1;
	memset((void*)m_hSocket, 0, sizeof(m_hSocket));
    m_hSvcSocket = 0;   	
}	

CTcpServer::CTcpServer(SMEID smeid,CVarHouse* pVars): CSME(SME_TCPSERVER, smeid) {
    m_pVars = pVars;
    m_strUser = "";
    m_strPasswd = "";
    m_nPort = 1277;
    m_nMaxClient = 1;
    memset((void*)m_hSocket, 0, sizeof(m_hSocket));
    m_hSvcSocket = 0;   	
}

CTcpServer::~CTcpServer()
{   
   Shutdown();	
}	
   
//XPL使用方法
int  CTcpServer::getEvtList(SMEEVT_ITEM evtlist[])
{
    SMEEVT_ITEM  EvtList[2];
    REGEVT(0, "onOK", 0);
    REGEVT(1, "onError", 1);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);	
}
	
void CTcpServer::setInfo(String strUser, String strPasswd, int nPort, int nMaxClient)
{
    m_strUser = strUser;
    m_strPasswd = strPasswd;
    m_nPort = nPort;
    m_nMaxClient = nMaxClient;
}	

void CTcpServer::debug()
{
    cout <<"TCP服务方SME:CTcpServer(ID:" << getID() << ")" << endl;
    cout <<"\t--User:" << m_strIP << endl;
    cout <<"\t--Passwd:" << m_strIP << endl;    
    cout <<"\t--Port:" << m_nPort << endl;   
    cout <<"\t--MaxClient:" << m_nMaxClient << endl;  
    cout <<"----------" << endl;	
}	
   
//FDL使用方法
EVENT CTcpServer::toDo()
{
    SMELOG("-->TCP服务方SME");	

    if (m_nMaxClient <= 0 || m_nMaxClient > MAX_CLIENTS){
    	SMELOG("无效的Client最大连接数");
        return onERROR;
    }    

    if( 0 != pthread_mutex_trylock(&m_mutex)){   //Lock
       return onRETRY;
    }

    if(m_hSocket > 0){
    	SMELOG("TCP服务正常");	
    	pthread_mutex_unlock(&m_mutex);          //Unlock
        return onOK;
    }else{
        for(int i=0; i<MAX_CLIENTS; i++){
        	if(m_hSocket[i] > 0) close(m_hSocket[i]);
        	m_hSocket[i] = 0;
        }        
        //重新创立Listen线程
        if(0 != pthread_attr_setdetachstate(&m_thattr,/*PTHREAD_CREATE_DETACHED*/PTHREAD_CREATE_JOINABLE)){
         	SMELOG("不能设置线程属性");
         	pthread_mutex_unlock(&m_mutex);      //Unlock
         	return onERROR;
    	}                                     
    	pthread_create(&m_thd, &m_thattr, AcceptFunc, this);
    	SMELOG("内部Accept线程ID:%d", (int)m_thd);
		pthread_mutex_unlock(&m_mutex);          //Unlock
	}
	
	SMELOG("启动TCP贞听服务成功");
    return onOK;   
}	

void* CTcpServer::AcceptFunc(void* param)
{
    (reinterpret_cast<CTcpServer* >(pv))->Accept();
    return 0;	
}


void  CTcpServer::Accept()
{
    struct sockaddr_in server_address;	
    int reuse_addr = 1;	        
    int sock = 0;	
    
	pthread_setcancelstate(PTHREAD_CANCEL_ENABLE,0);
	
    sock = socket(AF_INET, SOCK_STREAM, 0);
    if (sock < 0) {        	
        return ;
    }
    /* So that we can re-bind to it without TIME_WAIT problems */
    setsockopt(sock, SOL_SOCKET, SO_REUSEADDR, &reuse_addr, sizeof(reuse_addr));

    /* Get the address information, and bind it to the socket */
    memset((char *) &server_address, 0, sizeof(server_address));
    server_address.sin_family = AF_INET;
    server_address.sin_addr.s_addr = htonl(INADDR_ANY);
    server_address.sin_port = htons(listen_port);
    if (bind(sock, (struct sockaddr *) &server_address, sizeof(server_address)) < 0 ) {                           
           close(sock);
           SMELOG("Socket bind 错误!");               
           return ;
    }

    /* Set up queue for incoming connections. */
    if(-1 == listen(sock,m_nMaxClient)){ // 最多MAX_CLIENTS个连接
        close(sock);            
        SMELOG("Socket listen 错误!");            
        return ;
    }

	pthread_mutex_lock(&m_mutex);       	     //Lock                  
    m_hSvcSock = sock;
    pthread_mutex_unlock(&m_mutex);       	     //Unlock

    
    int client;	
    int have = 0;       
    int idle_index = 0;
    pthread_mutex_lock(&m_mutex);             //Lock
    while(m_hSvcSock > 0){
       for(int i=0; i<m_nMaxClient; i++){     // 最多MAX_CLIENTS个连接
          if(m_hSocket[i] == 0){
              idle_index = i;
              have = 1;
              break;
          }    
       }	
       pthread_mutex_unlock(&m_mutex);        //Unlock
       if(have == 0){
       	  usleep(100000);
       	  continue;       	   	
       }	
       
       client = accept(m_hSvcSock, NULL, NULL);
       if(client <= 0)
           break;
           
	   int opt_val = 1;
       ioctl(client,FIONBIO,(void *)&opt_val);     /* non-block */   
       
       pthread_mutex_lock(&m_mutex);          //Lock
       m_hSocket[idle_index] = client;    
       pthread_mutex_unlock(&m_mutex);        //Unlock
       
    } 
    //Close Client
    CloseAll{);
    //Close Server.
    pthread_mutex_lock(&m_mutex);          //Lock
    if(m_hSvcSocket > 0) close(m_hSvcSocket);
    m_hSocket[i] = 0;	
    pthread_mutex_lock(&m_mutex);          //Unlock        
	return;	       
}	

void CTcpServer::Shutdown()
{   
	pthread_cancel(m_thd);    
    pthread_join(m_thd,0);
    //Close Client
    CloseAll{);
    //Close Server.
    pthread_mutex_lock(&m_mutex);          //Lock
    if(m_hSvcSocket > 0) close(m_hSvcSocket);
    m_hSocket[i] = 0;	
    pthread_mutex_lock(&m_mutex);          //Unlock
}

void CTcpServer::Close(int slot)
{
	if(slot <= 0 || slot > MAX_CLIENTS){
    	SMELOG("无效的slot");
        return;
    } 
	pthread_mutex_lock(&m_mutex);          //Lock

    if(m_hSocket[slot] > 0) close(m_hSocket[slot]);
    m_hSocket[slot] = 0;
	
    pthread_mutex_lock(&m_mutex);          //Unlock
    
}

void CTcpServer::CloseAll{)
{
	pthread_mutex_lock(&m_mutex);          //Lock
    for(int i=0; i<MAX_CLIENTS; i++){
       	if(m_hSocket[i] > 0) close(m_hSocket[i]);
       	m_hSocket[i] = 0;
    } 		
    pthread_mutex_lock(&m_mutex);          //Unlock
}

Bool CTcpServer::SendPkt(int slot, char *sendbuf, int len)
{
	
	if(m_hSocket[slot] <= 0)   return false;
	    	
	if(len != write(m_hSocket[slot], sendbuf, len))		
		return false;	
	
	return true;	
}
	
Bool CTcpServer::RecvPkt(int &slot, char *recvbuf, int len)
{	
    int rtn = 0;
	int highsock = 0;
	
//select,发现哪个socket有数据,就读取该socket
	fd_set rset;
	FD_ZERO(&rset);	
	for(int i=0; i<m_nMaxClient; i++){
		if(m_hSocket[i] > 0){
 			FD_SET(m_hSocket[i], &rset);
 			if(m_hSocket[i] > highsock)  highsock = m_hSocket[i];
        }
 	}
 	//timeout.tv_sec =  0;
    //timeout.tv_usec = 100;
    if(select(highsock+1,&rset,(fd_set *)0,(fd_set *)0,NULL/*&timeout*/) <= 0) //Block
    	return false;    	
//have data    	
    if(m_nSlot = 99999999) m_nSlot = 0;   
    for(m_nSlot=m_nSlot%m_nMaxClient; m_nSlot<m_nMaxClient; m_nSlot++)
        if(FD_ISSET(m_hSocket[m_nSlot],&rset))
           	    break;
    
	time_t curtime, lasttime;     	
 	time(&lasttime);
 	rtn = 0;
 	while(rtn != 4 ){
 		time(&curtime);
 		if(curtime-lasttime > 1){ //1秒超时,断开Socket
 			m_hSocket[m_nSlot] = 0;
   			close(m_hSocket[m_nSlot]);
   			return false;
 		}	
 		rtn = read(m_hSocket[m_nSlot], recvbuf, 4);   //读长度表示字段。
   		if(rtn < 0){
   			m_hSocket[m_nSlot] = 0;
   			close(m_hSocket[m_nSlot]);
   			return false;
   		}
   		if(rtn == 0){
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
   		m_hSocket[m_nSlot] = 0;
   		close(m_hSocket[m_nSlot]);
   		return false;   		
   	}
   	
   	time(&lasttime);
 	rtn = 0;
 	while(rtn != pktlen ){
 		time(&curtime);
 		if(curtime-lasttime > 1){ //1秒超时,断开Socket
 			m_hSocket[m_nSlot] = 0;
   			close(m_hSocket[m_nSlot]);
   			return false;
 		} 		
  
		rtn = read(m_hSocket[m_nSlot], &recvbuf[4], pktlen);
   		if(rtn < 0){
   			m_hSocket[m_nSlot] = 0;
   			close(m_hSocket[m_nSlot]);
   			return false;
   		}
   		if(rtn == 0){
   		   usleep(100000);
   		   continue;
   		}   				
 	}
 	
 	slot = m_nSlot;
 	return true;
}