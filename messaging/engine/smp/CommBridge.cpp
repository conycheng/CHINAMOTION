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
 *         Modify: 增加freeCommZone() function. curber.--2002-08-29
 *
 *****************************************************************/
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/Date.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"

#include "../include/CommBridge.h"

extern "C" {
#include <sys/ipc.h>
#include <sys/shm.h>
}

/*****************************************
  中间件与外部沟通的"桥"
  这里封装对桥的操作的类.
  一个Service只有一个Bridge.
******************************************/

CCommBridge::CCommBridge()
{
   m_No = -1;
   m_pMem = 0;
   m_bLocked = false;
}
	
CCommBridge::CCommBridge(int no)
{
   m_No = no;
   m_pMem = 0;	
   m_bLocked = false;	
}
	
CCommBridge::~CCommBridge()
{
   Unlock();	
   if(m_pMem != 0)	
   	  shmdt(m_pMem); 

}
	
    
Bool CCommBridge::getCommZone(PCOMMZONE &pCommZone)
{
    if(m_No == -1)
       return false;
    
    int shmid =  shmget((key_t)(SHMKEY+m_No),sizeof(COMMZONE), 0666);   
    if(shmid < 0)
       return false;
       
    //cout << "SHM ID:" << shmid << endl;
       	
    m_pMem = shmat(shmid, 0, 0);
    if(m_pMem == 0)
       return false;
    
    pCommZone = (PCOMMZONE)m_pMem;
    
    return true;   
               
}

Bool CCommBridge::freeCommZone(PCOMMZONE pCommZone)
{
     if(pCommZone == 0)
         return false;
         
     shmdt((void*)pCommZone);
     pCommZone = 0;
     return true;
}
	
Bool  CCommBridge::setSMEID(SMPID smpid,SMEID smeid)
{
    int index = smpid%MAX_SMP_COUNTS;
       	
    PCOMMZONE pCommZone;
    if(getCommZone(pCommZone) == false)
       return false;   	
       
    if(Lock() == false){
       freeCommZone(pCommZone);                  
       return false;   
    }   
    
    pCommZone->smpid[index] = smeid;
    
    Unlock();      
    freeCommZone(pCommZone);     
    return true;	
}

Bool  CCommBridge::setSMPQueueSize(SMPID smpid,long size)
{
       	
    int index = smpid%MAX_SMP_COUNTS;

    PCOMMZONE pCommZone;
    if(getCommZone(pCommZone) == false)
       return false;   	
       
    if(Lock() == false){
       freeCommZone(pCommZone);                  
       return false;   
    }   
    
    pCommZone->smpqueue[index] = size;
    
    Unlock();  
    freeCommZone(pCommZone);         
    return true;	
}
		
Bool  CCommBridge::setServiceStartTime()
{
    PCOMMZONE pCommZone;
    if(getCommZone(pCommZone) == false)
       return false;   	
       
    if(Lock() == false){
       freeCommZone(pCommZone);                  
       return false;   
    }   
    
    pCommZone->timeServiceStart = time(0);
    
    Unlock();  
    freeCommZone(pCommZone);                  
    return true;	
}
	
Bool  CCommBridge::setServiceState(ServiceState state)
{
    PCOMMZONE pCommZone;
    if(getCommZone(pCommZone) == false)
       return false;   	
       
    if(Lock() == false){
       freeCommZone(pCommZone);                  
       return false;   
    }  
    
    pCommZone->state = state;
    
    Unlock();     
    freeCommZone(pCommZone);               
    return true;	
}
	
Bool  CCommBridge::setHeartBeat()
{
    PCOMMZONE pCommZone;
    if(getCommZone(pCommZone) == false)
       return false;   	
       
    if(Lock() == false){
       freeCommZone(pCommZone);                  
       return false;   
    }
    
    if(pCommZone->heartbeat > 999999999)
       pCommZone->heartbeat = 0;
       
    pCommZone->heartbeat++;
    
    Unlock();  
    freeCommZone(pCommZone);                  
    return true;	
}
	
Bool  CCommBridge::setCmdFlag(CmdFlag cmdFlag)
{
    PCOMMZONE pCommZone;
    if(getCommZone(pCommZone) == false)
       return false;   	
       
    if(Lock() == false){
       freeCommZone(pCommZone);                  
       return false;   
    }  
    
    pCommZone->cmdFlag = cmdFlag;
    
    Unlock(); 
    freeCommZone(pCommZone);                   
    return true;	
}	

Bool  CCommBridge::increaseHandledMsg()
{
    PCOMMZONE pCommZone;
    if(getCommZone(pCommZone) == false)
       return false;   	
       
    if(Lock() == false){
       freeCommZone(pCommZone);                  
       return false;   
    }  
    
    pCommZone->tmsHandled++;
    
    Unlock();  
    freeCommZone(pCommZone);                  
    return true;
}
	   
Bool  CCommBridge::increaseRejMsg()
{
    PCOMMZONE pCommZone;
    if(getCommZone(pCommZone) == false)
       return false;   	
       
    if(Lock() == false){
       freeCommZone(pCommZone);                  
       return false;   
    }   
    
    pCommZone->tmsRejOther++;
    
    Unlock();    
    freeCommZone(pCommZone);                
    return true;
}	

Bool  CCommBridge::clearUseFlag()
{
    PCOMMZONE pCommZone;
    if(getCommZone(pCommZone) == false)
       return false;   	
       
    if(Lock() == false){
       freeCommZone(pCommZone);                  
       return false;   
    }  
    
    pCommZone->useflag = false;
    
    Unlock();  
    freeCommZone(pCommZone);                  
    return true;
}
        
Bool CCommBridge::clearCommZone()
{
    
    PCOMMZONE pCommZone;
    if(getCommZone(pCommZone) == false)
       return false;   	
       
    if(Lock() == false){
       freeCommZone(pCommZone);                  
       return false;   
    }  
    
    memset(pCommZone,0x00,sizeof(COMMZONE));
    
    Unlock();     
    freeCommZone(pCommZone);               
    return true;
	
}	



void  CCommBridge::dispCommZone()
{
    COMMZONE CommZone, *pCommZone;
    if(getCommZone(pCommZone) == true){
       memcpy(&CommZone,pCommZone,sizeof(COMMZONE));
       
       cout << "================= " << m_No << " ================" << endl;

       CommZone.sServiceName[COMM_SERVNAME_LEN-1] = 0;  //服务名,由Runtime操作.
       cout << "===CommZone.sServiceName:" << CommZone.sServiceName << endl;
       
       CommZone.sXMLFName[COMM_XMLFNAME_LEN-1] = 0;     //启动该项服务对应XML文件名
       cout << "===CommZone.sXMLFName:" << CommZone.sXMLFName << endl;

      // CommZone.heartbeat;         //心跳,由Runtime操作,防止Servie崩溃而Console无法知道.
       cout << "===CommZone.heartbeat:" << CommZone.heartbeat << endl;
       
      // CommZone.useflag;           //Bridge使用标志,由Console操作改变,如被使用为true,否则false.
       cout << "===CommZone.useflag:" << CommZone.useflag << endl;
       
      // CommZone.state;             //服务状态,由Runtime操作
       cout << "===CommZone.state:" << CommZone.state << endl;
 
      // CommZone.timeServiceStart;  //服务开始时间,由Runtime操作
       cout << "===CommZone.timeServiceStart:" << CommZone.timeServiceStart << endl;
 
      // CommZone.tmsHandled;        //处理请求服务的总次数,由Runtime操作
       cout << "===CommZone.tmsHandled:" << CommZone.tmsHandled << endl;
      // CommZone.tmsRejTimeover;    //服务超时放弃处理的总次数,由Runtime操作
       cout << "===CommZone.tmsRejTimeover:" << CommZone.tmsRejTimeover << endl;
      // CommZone.tmsRejOther;       //其他原因放弃处理的总次数,由Runtime操作
       cout << "===CommZone.tmsRejOther:" <<  CommZone.tmsRejOther << endl;
 

      // CommZone.sCmd[COMM_CMD_LEN];         //Service控制命令符,由Console操作
       CommZone.sCmd[COMM_CMD_LEN-1] = 0; 
       cout << "===CommZone.sCmd:" << CommZone.sCmd << endl;
      // CommZone.sParams[COMM_PARA_LEN];     //命令参数,由Console操作
       CommZone.sParams[COMM_PARA_LEN-1] = 0;
       cout << "===CommZone.sParams:" << CommZone.sParams << endl;
      // CommZone.sOption[COMM_OPTION_LEN];   //选项（强制／正常),由Console操作
       CommZone.sOption[COMM_OPTION_LEN-1] = 0;
       cout << "===CommZone.sOptione:" << CommZone.sOption << endl;
   
      // CommZone.cmdFlag;                    //是否执行状态标志,由Runtime操作	
       cout << "===CommZone.cmdFlag:" << CommZone.cmdFlag << endl;
       
       freeCommZone(pCommZone);         
    }	
    
}	

Bool CCommBridge::Lock()
{//读不用lock,写才需要lock
    struct sembuf  lockbuf;
    
    if(m_bLocked == true)
       return true;
    
    int semid;
    semid = semget((key_t)(SEMKEY+m_No), 1, 0666);
    if(semid < 0){
       WARN("There Happened Error To lock Share Memory No:%d！", m_No);
       return false;
    }
    
    //cout << "Lock SEMID:" << semid << endl;
    
    lockbuf.sem_num = 0;
    lockbuf.sem_op = -1;
    lockbuf.sem_flg = 0;
    
    semop(semid,&lockbuf,1);  //lock.
    m_bLocked = true; 
       
    return true;    
}
    	
Bool CCommBridge::Unlock()
{
    struct sembuf  lockbuf;
    	
    if(m_bLocked != true)
       return true;
   
    int semid;
    semid = semget((key_t)(SEMKEY+m_No), 1, 0666);
    if(semid < 0){
       WARN("There Happened Error To Unlock Share Memory No:%d！", m_No);
       return false;
    }
    
    //cout << "Unlock SMEID:" << semid << endl;
        
    lockbuf.sem_num = 0;
    lockbuf.sem_op = 1;
    lockbuf.sem_flg = 0;
    
    semop(semid,&lockbuf,1);   //unlock.
    m_bLocked = false; 
         	
    return true;	
}	
	
