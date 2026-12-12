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
 *         Modify:
 *
 *****************************************************************/
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/Date.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/SMGPacket.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"

#include "../include/SMEFlow.h"
#include "../include/SMESet.h"
#include "../include/CommBridge.h"
#include "../include/SMP.h"
#include "../include/SMPFlow.h"
#include "../include/SMPSet.h"
#include "../include/ServiceDesc.h"
#include "../include/Service.h"
#include "../include/ServiceManager.h"

#include "../include/xmlparser.h"
#include "../include/CommBridge.h"
#include "../include/CommMonitor.h"

extern "C" {
#include <unistd.h>
}
/******************************************
    Runtime监控CommZone,接收并处理
    Manager的命令消息.
 *****************************************/

CCommMonitor::CCommMonitor()
{
   m_pSvcManager = 0;
   m_status = IDLE;
   m_bForceStop = false;   
}	

CCommMonitor::CCommMonitor(CServiceManager *pSvcManager)
{
   m_pSvcManager =  pSvcManager;
   m_status = IDLE;
   m_bForceStop = false;
}	

CCommMonitor::~CCommMonitor()
{
   //SCR("~CCommMonitor()");
   stop();
}	
   
Bool CCommMonitor::begin()
{
  
   if(m_status != IDLE)
      return false;

   pthread_create(&m_thd, NULL, ThreadFunc, this);    	
 
   return true;	
}
	
Bool CCommMonitor::stop()
{
   if(m_status == IDLE)
      return true;
      
   m_bForceStop = true;
   pthread_join(m_thd,0);
   return true;  	
}	
    
void* CCommMonitor::ThreadFunc(void* pv)
{
   (reinterpret_cast<CCommMonitor *>(pv))->Run();    
   return 0;
}

void CCommMonitor::Run()
{//线程体  
   
   //接收命令处理前,是不是该把ComZone全部清除呢? 
   //不然会有可能是以前残留的信息.
   CDbgLog log;
   String path = "runtime";
   String file = "commbridge.log";
   log.open(path, file);
   
   log.LogFmt("监控线程(ID:%d)启动成功,准备接受命令...", (int)m_thd);   
   
   m_status = RUNNING;	
   while(1){
   	if(m_bForceStop) //强制停止.
    	   break;
    	   
        CService *pSvc = 0;
    	COMMZONE* pComZone;  
    	//遍历所有服务的Share Memory,查看是否有"控制命令"请求.
    	for(int i=0; i< MAX_SERVICE_COUNTS; i++){    		
            CCommBridge* pCommBridge = new CCommBridge(i);
            //pCommBridge->attachTo(i);
            Bool bRtn = pCommBridge->getCommZone(pComZone);
            if( bRtn == false){
               log.LogFmt("Get CommZone Address Error");   
               delete pCommBridge;
               continue;
            }

            //pCommBridge->dispCommZone();	
            //控制命令区
            Bool  useflag;
            char  sCmd[COMM_CMD_LEN+1];         //Service控制命令符,由Console操作 CCommMonitor
            char  sParams[COMM_PARA_LEN+1];     //命令参数,由Console操作          CCommMonitor
            char  sOption[COMM_OPTION_LEN+1]; 
            CmdFlag cmdFlag;         			//是否已经执行的标志
                        
    		////查看该通信区对应的服务是否有异常线程，
    		////如果有异常线程，需要把服务卸载！
    		if(g_ServiceError[i] == true){ //error happened .
    			if(g_ServiceCommID[i] != 0){

    				String svcname = g_ServiceCommID[i]->getServiceName();
    				strcpy(sParams,svcname.c_str());
    				
    				SCRFMT("\n\n================================================");
               		SCRFMT("Unload Service InnerError Caused by: %s",sParams);
               		log.LogFmt("Unload Service InnerError Caused by: %s",sParams);
               		g_ServiceCommID[i] = 0; 
               		g_ServiceError[i] = false;
               		
               		pCommBridge->setServiceState(S_ERROR); 		 //告知TUI异常
               		CDbgLog::logOMC(1,"服务%s异常,服务控制台已经锁定,不能使用\n", svcname.c_str());
               		//unload service,load service,邓键完成.
               		bRtn = UnloadService(m_pSvcManager,sParams); //sParam是xml文件名.               		
               		if(bRtn == true){ 
                  		SCRFMT("Unload Service: %s OK!",sParams);
                  		log.LogFmt("Unload Service: %s OK!",sParams);
               		}else{	
                  		SCRFMT("Unload Service: %s FAIL!" ,sParams);
                  		log.LogFmt("unload Service: %s FAIL!" ,sParams);
               		}  
               		delete  pCommBridge;
               		continue;              
    			}
    		}
    		////end
    		                        
                        
            //新的控制命令.
            memset(sCmd,0x00,sizeof(sCmd));
            memset(sParams,0x00,sizeof(sParams));
            memset(sOption,0x00,sizeof(sOption));
            
            useflag = pComZone->useflag;
            memcpy(sCmd,pComZone->sCmd,sizeof(pComZone->sCmd));
            memcpy(sParams,pComZone->sParams,sizeof(pComZone->sParams));
            memcpy(sOption,pComZone->sOption,sizeof(pComZone->sOption));
            cmdFlag = pComZone->cmdFlag;
    		
            if(cmdFlag != C_COMMAND || useflag != true){ 
               delete pCommBridge;
               usleep(1000);               
               continue;
            }	
                        
            if(strcasecmp(sCmd,"load") == 0){
               //load service,邓键完成.
               SCRFMT("\n\n================================================");
               SCRFMT("Load Service: %s",sParams);
               pSvc = 0;
               log.LogFmt("Load Service: %s",sParams);   
               pSvc = LoadService(m_pSvcManager,sParams);   //sParam是xml文件名.
               if(pSvc != 0){
               	  g_ServiceCommID[i] = pSvc; 
               	  g_ServiceError[i] = false;
                  pCommBridge->setCmdFlag(C_SUCCESS);	
                  SCRFMT("Load Service: %s OK!",sParams);
                  log.LogFmt("Load Service: %s OK!",sParams);
                  pSvc->CreateBridge(i); 
                  pSvc->startSMPThread();
               }else{
                  pCommBridge->setCmdFlag(C_ERROR);	
                  SCRFMT("Load Service: %s FAIL! ",sParams);
                  log.LogFmt("Load Service: %s FAIL! ",sParams);
               }   
               
            }else if(strcasecmp(sCmd,"unload") == 0){	 
               SCRFMT("\n\n================================================");
               SCRFMT("Unload Service: %s",sParams);
               log.LogFmt("Unload Service: %s",sParams);
               g_ServiceCommID[i] = 0; 
               g_ServiceError[i] = false;
               //unload service,load service,邓键完成.
               bRtn = UnloadService(m_pSvcManager,sParams); //sParam是xml文件名.
               if(bRtn == true){ 
                  pCommBridge->setCmdFlag(C_SUCCESS);	
                  SCRFMT("Unload Service: %s OK!",sParams);
                  log.LogFmt("Unload Service: %s OK!",sParams);
               }else{
                  pCommBridge->setCmdFlag(C_ERROR);	
                  //pCommBridge->setCmdFlag(C_SUCCESS);	
                  SCRFMT("Unload Service: %s FAIL!" ,sParams);
                  log.LogFmt("unload Service: %s FAIL!" ,sParams);
               }   

            }else{               
               pCommBridge->setCmdFlag(C_ERROR);
               SCR("不能识别的控制命令");
               log.LogFmt("不能识别的控制命令");
            }        	                        	
            
    	    delete pCommBridge;	

    	} //end for.	   
    	
    	sleep(1);
    	
   } //end while.
   
   log.LogFmt("终止接受命令！"); 
   
   m_bForceStop = false;
   m_status = IDLE;
   	
   return;
}


// CServiceManager* m_pSvcManager;   
       	
