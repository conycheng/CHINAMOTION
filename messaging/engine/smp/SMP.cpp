/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Service Middleware
 *     Code: curber.     Date: 2002-06-27.
 *     Note
 *         Modify: 2002-06-08, 通过CSMP创立SME. curber.
 *         Modify: 2003-04-03, 线程属性改为PTHREAD_CREATE_JOINABLE
 *         Modify: 2003-11-19, 增加元素 CSendMMS. zhst
 *****************************************************************/
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/Date.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/SMGPacket.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"

#include "../include/If.h"
#include "../include/RecvMsg.h"
#include "../include/SMESet.h"
#include "../include/SMEFlow.h"
#include "../include/Var.h"
#include "../include/Assign.h"
#include "../include/Algorithm.h"
#include "../include/DS.h"
#include "../include/SQL.h"
#include "../include/Proc.h"
#include "../include/SendMsg.h"
#include "../include/Log.h"
#include "../include/File.h"
#include "../include/Exit.h"
#include "../include/Sleep.h"
#include "../include/DllLib.h"
#include "../include/DllCall.h"
#include "../include/SendMMS.h"

#include "../include/CommBridge.h"
#include "../include/SMP.h"
	
#define   KEEPING   //DS元素事先执行,保持连接.

/***********************************************
    CSMP类，一个CSMP拥有
       一个CSMEManager，
       一个CVarHouse，
       和一个CSMEFlow.
***********************************************/
	 
pthread_mutex_t  CSMP::m_mutex = PTHREAD_MUTEX_INITIALIZER;

CSMP::CSMP()
{
   m_thd = 0;	
   m_smpid = 0;	
   m_pSmes = 0;
   m_pVars = 0;
   m_pFlow = 0;
   m_status = IDLE;
   m_bForceStop = false;
   m_pBridge = 0;
   m_pLog = 0;
   m_bLoop = true;
   m_pSMELog = 0;

}	
CSMP::CSMP(SMPID smpid,String smpname)
{
   m_thd = 0;		
   m_smpid = smpid;	
   m_smpname = smpname;
   m_pSmes = new CSMESet();
   m_pVars = new CSMPVarHouse();
   m_pFlow = new CSMEFlow();
   m_status = IDLE;
   m_bForceStop = false;
   m_pBridge = 0;
   m_pLog = 0;
   m_bLoop = true;
   m_pSMELog = new CDbgLog();
}	
CSMP::~CSMP()
{	
//   SCR("~CSMP()");
   if(m_status != IDLE) stop();
      
   delete m_pSmes;
   delete m_pVars;
   delete m_pFlow;	
      
   delete m_pSMELog;
}	
  
//XPL和FDL使用的方法.
CSMESet*  CSMP::getSMESet()
{
   return m_pSmes;	
}	
//CSMPVarHouse* CSMP::getSMPVarHouse()
//{
//   return m_pVars;	
//}	
CSMEFlow* CSMP::getSMEFlow()
{
   return m_pFlow;	
}  

void  CSMP::setSysVarHouse(CSysVarHouse* pSysVars)
{
   m_pVars->BindSysHouse(pSysVars);
   //m_pSysVars = pSysVars;
}

void  CSMP::setLoop(Bool bloop)
{
   m_bLoop = bloop;
}   

void  CSMP::setSMPLog(CDbgLog *pLog)
{
   m_pLog = pLog;
} 
   	
CSME* CSMP::createSME(SMETYPE smetype,SMEID smeid)
{
   CSME* pSME = 0;
   switch(smetype) { 	
        case SME_ASSIGN:
             pSME = new CAssign(smeid,m_pVars);
             break;
	case SME_ALGORITHM:
             pSME = new CAlgorithm(smeid,m_pVars);
             break;	
	case SME_SQL:
             pSME = new CSQL(smeid,m_pVars);
             break;	
	case SME_DS:
             pSME = new CDS(smeid,m_pVars);
             break;	
	case SME_PROC:
             pSME = new CProc(smeid,m_pVars);
             break;	
	case SME_IF:
             pSME = new CIf(smeid,m_pVars);
             break;	
	case SME_RECVMSG:
             pSME = new CRecvMsg(smeid,m_pVars);
             break;	
	case SME_SENDMSG:
             pSME = new CSendMsg(smeid,m_pVars);
             break;	
	case SME_LOG:
             pSME = new CLog(smeid,m_pVars);
             break;	
	case SME_VAR:
             pSME = new CVar(smeid,m_pVars);
             break;	
        case SME_FILE:
             pSME = new CFile(smeid,m_pVars);
             break;        
	case SME_EXIT:
             pSME = new CExit(smeid,m_pVars);
             break;	
	case SME_SLEEP:
             pSME = new CSleep(smeid,m_pVars);
             break;	
	case SME_DLLLIB:
             pSME = new CDllLib(smeid,m_pVars);
             break;	
	case SME_DLLCALL:
             pSME = new CDllCall(smeid,m_pVars);
             break;	
	case SME_SENDMMS://added by zhst,2003/11/19 
	     pSME = new CSendMMS(smeid,m_pVars);
	     break;
	default:
	     SCRFMT("不能创立类型为:%d的SME!",smetype);
	     return 0;
   }

   pSME->setSMELog(m_pSMELog);
   //做其他SME的工作.
   
   return pSME;	
}	
	
void CSMP::ReflectTo(CCommBridge* pBridge)
{ 
   m_pBridge = pBridge; 
}     
	
Bool CSMP::putQueue(CSMGPacket pkt)
{//向一个SMP的消息队列里面增加一条消息
   pthread_mutex_lock(&m_mutex);
   if(m_msgQueue.size() > QUEUE_SIZE){
      pthread_mutex_unlock(&m_mutex);	
      return false;
   }   
   m_msgQueue.push(pkt);
   pthread_mutex_unlock(&m_mutex);
   
   if(m_pBridge != 0)
      m_pBridge->setSMPQueueSize(m_smpid, m_msgQueue.size() );
   
   return true;
}

Bool CSMP::getQueue(CSMGPacket &pkt)
{
//重SMP的消息队列里面取一条消息
   pthread_mutex_lock(&m_mutex);
   if(m_msgQueue.size() ==0){
   	pthread_mutex_unlock(&m_mutex);
   	return false;
   }	
   //pkt = m_msgQueue.back();
   pkt = m_msgQueue.front();
   m_msgQueue.pop();
   pthread_mutex_unlock(&m_mutex);   
   
   if(m_pBridge != 0)
      m_pBridge->setSMPQueueSize(m_smpid, m_msgQueue.size() );
   	
   return true;
}	

Bool CSMP::begin()
{ //开始一个SMP的逻辑处理.创立Process线程处理

    if(m_status != IDLE)
       return false;
 
   //打开SME的Log:
    String smeLogPath = m_pLog->getLogPath(); //SMP Log： /svcName/smpx/smp.log              
    m_pSMELog->open(smeLogPath,String("sme.log"));

   
    if(0 != pthread_attr_init(&m_thattr)){
         SMPLOG("不能初始化线程属性");
         return false;  
    }
    //if(0 != pthread_attr_setdetachstate(&m_thattr,PTHREAD_CREATE_DETACHED)){
    if(0 != pthread_attr_setdetachstate(&m_thattr,PTHREAD_CREATE_JOINABLE)){
         SMPLOG("不能设置线程属性");
         return false;
    }
    /*
    if(0 != pthread_attr_setscope(&m_thattr,PTHREAD_SCOPE_SYSTEM)){
         SMPLOG("不能设置线程属性");
         return false;
    } */    
                                 
    pthread_create(&m_thd, &m_thattr, ThreadFunc, this);
    SMPLOG("SMP线程ID:%d", (int)m_thd);
    return true;
    
}
	 
void* CSMP::ThreadFunc(void *pv)
{
    (reinterpret_cast<CSMP* >(pv))->Run();
    return 0;
}

void CSMP::Run()
{
    SCR("运行SMP处理线程");
    SMPLOG("运行SMP处理线程(ID:%d)", (int)m_thd);
    m_status = RUNNING;	
        
    /////////////////////////////////////
    //这里执行一些"保持信息"元素,如数据库连接等.    
#ifdef  KEEPING  
     if(false==PreHandle(SME_DS)){
        m_bForceStop = false;	
        m_status = IDLE;
        m_thd = 0;
        pthread_exit(0);
        return;
     } 
     if(false==PreHandle(SME_DLLLIB)){
        m_bForceStop = false;	
        m_status = IDLE;
        m_thd = 0;
        pthread_exit(0);
        return;
     }     
#endif
    
    /////////////////////////////////////
    
    Bool bHaveRecvMsg = false;
    SMEID smeid= m_pSmes->getSMEID(SME_RECVMSG); 
    if(smeid != 0){ //如果是短信触发的SMP，那么必须先收到短信然后开始SMP的元素处理。
       bHaveRecvMsg = true;
    }
    
    SMPLOG("开始处理SMP逻辑：");
    while(1){
    	if(m_bForceStop == true){ //强制停止.
    	   SMPLOG("SMP处理线程被强行终止");
    	   break;
    	}
    	pthread_setcancelstate(PTHREAD_CANCEL_ENABLE,0);
        pthread_testcancel();
        pthread_setcancelstate(PTHREAD_CANCEL_DISABLE,0);
          
    	//是否存在RecvMsg元素?    	
        if(bHaveRecvMsg == true){

    	     CSMGPacket pkt;
    	     if(getQueue(pkt) == false){	 //从Queue取一条msg.
    	        //SMPLOG("没有收到短信! Loop...");	
    	        m_status = WAITING;	
    	        usleep(1000); //1s
    	        continue;     	       	   
    	     }    	         	       	     
    	     
    	     if(TransferMsg(pkt) == true){
    	        SMPLOG("把短信包传递给接收短信SME成功");
    	     }else{
    	        SMPLOG("把SMGPacket传递给接收短信SME失败");
    	        continue;
    	     }   
    	     
    	}
    	m_status = RUNNING;    	
    	SMPLOG("开始处理SMP的逻辑");   	      	    	
        m_pVars->preDefine();   //初始化SMPVar.        	
        
    	Process();      	    	
    	
    	m_pVars->clearAll();    //清除SMPVar.	    	
    	SMPLOG("SMP逻辑处理完成");
    	
    	if(m_bLoop==false && bHaveRecvMsg==false )
    	     break;            
    	                       
    }//end while.              
                                   	                       
    m_bForceStop = false;	  
    m_status = IDLE;   
    m_thd = 0; 
    
    SMPLOG("SMP处理线程终止");     
    pthread_exit(0); 
}                              
                               
                               
                               
Bool CSMP::TransferMsg(CSMGPacket &pkt)  
{                              
 //向一个SME传输一条短消息.    
    SMEID smeid= m_pSmes->getSMEID(SME_RECVMSG);
    if(smeid == 0) //这个SMP没有SME_RECVMSG,不支持短信触发
       return false;
       
    CSME *pSME = 0;
    m_pSmes->getSME(smeid,pSME);
    CRecvMsg* pRecvMsgSME = dynamic_cast<CRecvMsg*>(pSME);
    if(pRecvMsgSME == 0){ //not found.    
       return false;
    }
    
    pRecvMsgSME->TransferMsg(pkt);
    
    return true;  
}
	    
void CSMP::Process()
{//Process线程体。
    EVENT evt = 0;
    CSME* pSME = 0;
    SMEID cursmeid = 0;
    SMETYPE type;

    CSQL* pSQL=0;
    SMEID sqlid[MAX_SME_COUNTS];
    int sqlcounts = m_pSmes->getSMEListID(SME_SQL,sqlid);
    for(int i=0; i<sqlcounts; i++){ //保证每次执行SMP的逻辑时SQL都是从新toDo。
       m_pSmes->getSME(sqlid[i],pSME);
       pSQL = dynamic_cast<CSQL*>(pSME);
       pSQL->reBuildSQL();
    }
           
    SMEID endsmeid = m_pFlow->getEndSMEID();      
    
    while(1){ 	
       if(m_bForceStop == true)
           break;
	   
       pthread_setcancelstate(PTHREAD_CANCEL_ENABLE,0);
       pthread_testcancel();
       pthread_setcancelstate(PTHREAD_CANCEL_DISABLE,0);
                            	       
       SMPLOG("\t current smeid :%d",cursmeid);
       cursmeid = m_pFlow->getNextSMEID(cursmeid,evt);              
       if(cursmeid == 0){ 
       	  SMPLOG("\t can't seek next smeid !");      	 
          return;
       }   
       SMPLOG("---next    smeid :%d",cursmeid);
       
       pSME = 0;   	
       m_pSmes->getSME(cursmeid,pSME);
       if(pSME == 0){
          SMPLOG("\t next    smeid: %d 在元素集中不存在!", cursmeid);
          return;
       }
       //-------downcast---------
       
       type = pSME->getType();
       
       SMPLOG("\t next  smetype :%d",type);
       switch (type){
       	  case SME_RECVMSG:
       	       pSME = dynamic_cast<CRecvMsg*>(pSME);
       	       break;
       	  case SME_ASSIGN:
       	       pSME = dynamic_cast<CAssign*>(pSME);
       	       break;
	  case SME_ALGORITHM:
	       pSME = dynamic_cast<CAlgorithm*>(pSME);
	       break;
	  case SME_SQL:
	       pSME = dynamic_cast<CSQL*>(pSME);
	       break;
	       
	  case SME_DS:
	       pSME = dynamic_cast<CDS*>(pSME);
	       break;
	       
	  case SME_PROC:
	       pSME = dynamic_cast<CProc*>(pSME);
	       break;
	  case SME_IF:
	       pSME = dynamic_cast<CIf*>(pSME);
	       break;
	  case SME_SENDMSG:
	       pSME = dynamic_cast<CSendMsg*>(pSME);
	       break;	       
	  case SME_LOG:
	       pSME = dynamic_cast<CLog*>(pSME);
	       break;
	  case SME_FILE:
	       pSME = dynamic_cast<CFile*>(pSME);
	       break;	
	  case SME_VAR:
	       pSME = dynamic_cast<CVar*>(pSME);
	       break;	
	  case SME_EXIT:	                     
	       pSME = dynamic_cast<CExit*>(pSME);
	       break;	       
	  case SME_SLEEP:	                     
	       pSME = dynamic_cast<CSleep*>(pSME);
	       break;	

	  case SME_DLLLIB:	                     
	       pSME = dynamic_cast<CDllLib*>(pSME);
	       break;	       

	  case SME_DLLCALL:	                     
	       pSME = dynamic_cast<CDllCall*>(pSME);
	       break;

	  case SME_SENDMMS://added by zhst
	       pSME = dynamic_cast<CSendMMS*>(pSME);
	       break;	       
          default:
               SMPLOG("\t 不可识别的或者是预先处理的元素类型: %d", type); 
               return;  	              	       
       	}

   	        
       //执行元素体。
       	if(pSME != 0){  //可能dynamic_cast失败。
       	    if(m_pBridge != 0)  m_pBridge->setSMEID(m_smpid, pSME->getID()); //表示处理该SME.
       	    SMPLOG("\t go to next sme");
        	    
       	    if(g_DEBUG == 1)    pSME->debug();
       	    SMPLOG("\t do current sme...");

#ifdef  KEEPING
       	    if(pSME->getType()==SME_DS || pSME->getType()==SME_DLLLIB)
       	       evt = 0;       	    
       	    else
#endif     
            evt = pSME->toDo();    
                     
            SMPLOG("\t current event :%d",evt);  
            
            if(g_DEBUG == 1){
               cout << "\t--执行返回代码:" << evt << endl;
               cout << "==============================" << endl;
            }
            
            if(m_pBridge != 0 )  m_pBridge->setSMEID(m_smpid, 0);       //表示该SME处理完了.
         }   
       //------------------------
        if(cursmeid == endsmeid){
            SMPLOG("\t it's end smeid");        	
            return;
        }    
            
    }//end while.	
    
                    
}

Bool  CSMP::PreHandle(SMETYPE smetype)
{	
    SMEID smeidlist[CSMESet::MAX_COUNTS];
    int num = m_pSmes->getSMEListID(smetype,smeidlist);   
    //SMPLOG("SMP总共有%d个SME(TYPE:type)元素!",num,smetype);
    for(int i=0; i<num; i++){
    	SMEID cursmeid = smeidlist[i];
    	CSME *pSME = 0;
    	m_pSmes->getSME(cursmeid, pSME);
    	switch (smetype){
            case SME_DS:    		
    	        pSME = dynamic_cast<CDS*>(pSME);
    	        break;
    	    case SME_DLLLIB:
                pSME = dynamic_cast<CDllLib*>(pSME);
    	        break;  
    	    default:
    	        SMPLOG("不能预先处理SME(ID:%d)", cursmeid);
    	        return false;      
    	}
    	if(pSME == 0){
       	    SMPLOG("不能预先处理SME(ID:%d)", cursmeid);	
       	    return false;
       	}else{
       	   SMPLOG("SMP预先处理SME(ID:%d)", cursmeid);
       	   if(g_DEBUG == 1) pSME->debug();
       	   //SMPLOG("\t do current sme ...");
       	   EVENT evt = pSME->toDo();
       	   
       	   SMPLOG("\t current event :%d",evt);  
       	   if(g_DEBUG == 1){
               cout << "\t--执行返回代码:" << evt << endl;
               cout << "==============================" << endl;
           }	
//＝＝＝＝＝＝＝＝＝＝＝＝＝＝＝＝＝		
//这中间的代码表示PreHandle的SME执行失败之后可以仅仅执行逻辑之后的Log SME元素逻辑     
           if(evt != 0){
           		   SMPLOG("SMP预先处理SME(ID:%d)失败(event:%d)",smeidlist[i], evt);
				   SMPLOG("\t current smeid :%d",cursmeid);
		           cursmeid = m_pFlow->getNextSMEID(cursmeid,evt);              
		           if(cursmeid == 0){     
		           	  SMPLOG("\t can't seek next smeid !");      	 
		              return false;             
		           }                      
		           SMPLOG("---next    smeid :%d",cursmeid);
		                                  
		           pSME = 0;   	          
		           m_pSmes->getSME(cursmeid,pSME);
		           if(pSME == 0){         
		              SMPLOG("\t next    smeid: %d 在元素集中不存在!", cursmeid);
		              return false;             
		           }                      
		           //-------downcast---------                                         
		           SMETYPE type = pSME->getType();       
			       if(type == SME_LOG){
			       	  pSME = dynamic_cast<CLog*>(pSME);
			       	  //执行元素体。
				      if(pSME != 0){  //可能dynamic_cast失败。
				       	    if(m_pBridge != 0)  m_pBridge->setSMEID(m_smpid, pSME->getID()); //表示处理该SME.
				       	    SMPLOG("\t go to next sme");
				        	    
				       	    if(g_DEBUG == 1)    pSME->debug();
				       	    SMPLOG("\t do current sme...");				   
				            evt = pSME->toDo(); 
				      }
			       }
			       
       	   	       return false;
	       }
//=====================================                

       	   SMPLOG("SMP预先处理SME(ID:%d)成功(event:%d)",smeidlist[i], evt);   
       	} 
       		
    }//end for.	
       
    return true;
}	

Bool CSMP::stop()
{ //停止一个SMP的逻辑处理.   
   if(m_status == IDLE)
      return false;
      
   m_bForceStop = true;   
   
   SMPLOG("发送终止信号");         
   pthread_cancel(m_thd);
   SMPLOG("等待SMP线程结束... ");         
   pthread_join(m_thd,0);
   SMPLOG("SMP线程结束 ... OK"); 
   
   m_thd = 0;
   m_status = IDLE;
   return true;
    
}
