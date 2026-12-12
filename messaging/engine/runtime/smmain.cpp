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
 *         Modify: 增加信号处理  2002-08-15  by curber.
 *                 增加Default.svc 2002-10-15 by curber.
 *****************************************************************/
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/Date.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/SMGPacket.h"
#include "../include/smspipe.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"

#include "../include/RecvMsg.h"
#include "../include/Var.h"
#include "../include/Assign.h"
#include "../include/Algorithm.h"
#include "../include/DS.h"
#include "../include/SQL.h"
#include "../include/Proc.h"
#include "../include/SendMsg.h"
#include "../include/Log.h"
#include "../include/File.h"

#include "../include/SMESet.h"
#include "../include/SMEFlow.h"

#include "../include/SMPFlow.h"
#include "../include/SMPSet.h"

#include "../include/CommBridge.h"
#include "../include/SMP.h"
#include "../include/ServiceDesc.h"
#include "../include/Service.h"
#include "../include/ServiceManager.h"
#include "../include/CommMonitor.h"
#include "../include/SMPOnline.h"

#include "../include/Arguments.h"

extern "C" {
#include <unistd.h>
#include <time.h>
#include <signal.h>
}

/*******************************************
  这是一个测试程序，测试所有的SME，SMP
  在虚构smpXML下的执行情况

********************************************/

String g_GW2SMMID_PIPE = GW2SMMID_PIPE;   
String g_SMMID2GW_PIPE = SMMID2GW_PIPE;
String g_LOAD_SERVICE_PATH = LOAD_SERVICE_PATH;
String g_PID_FILE = PID_FILE;
String g_RUNASUSER = RUNASUSER;
String g_SMPLOG_PATH = SMPLOG_PATH;
String g_OMCLOG_FILE = OMCLOG_FILE;
int    g_DEBUG = 1;
int    g_ENLOG = 1;
CService*  g_ServiceCommID[MAX_SERVICE_COUNTS] = { 0 };
bool       g_ServiceError[MAX_SERVICE_COUNTS] = { false };
SpecSvcHashtable  g_SpecSvcHash; //为润迅的业务要求增加:按照'接入号'定位特别的'服务' 2003-06-13

void sig_handler(int signo);
void install_sig();

CServiceManager* psvcManager = 0;
String           default_svc = DEFAULT_SVC;
String           report_svc =  REPORT_SVC;	   
//每一个SMP一个线程.
int main(int argc, const char* argv[])
{	
   printf("当前版本编译时间：%s\n",/*__TIME__,*/__DATE__);
   ///分析命令行参数.
   Arguments args(argc, argv);
   args.get("--inpipe",  g_GW2SMMID_PIPE,     GW2SMMID_PIPE);
   args.get("--oupipe",  g_SMMID2GW_PIPE,     SMMID2GW_PIPE);
   args.get("--svcpath", g_LOAD_SERVICE_PATH, LOAD_SERVICE_PATH);
   args.get("--pidfile", g_PID_FILE,          PID_FILE);
   args.get("--logpath", g_SMPLOG_PATH,       SMPLOG_PATH);
   args.get("--omcfile", g_OMCLOG_FILE,       OMCLOG_FILE);
   args.get("--user",    g_RUNASUSER,         RUNASUSER);
   args.get("--debug",   g_DEBUG,             0);
   args.get("--enlog",   g_ENLOG,             1);    	
   args.debug();
     	
   install_sig();
   
///打开LOG文件。
   CDbgLog log;
   String path = "runtime";
   String file = "message.log";
   log.open(path, file);
   
   log.LogFmt("=========");   
 		  

   if(false == UTIL::lock_pid()){
       printf("\t进程Lock文件错误:%s，程序运行中或无权限\n",g_PID_FILE.c_str());
       log.LogFmt("进程Lock文件错误:%s，程序运行中或无权限",g_PID_FILE.c_str());	
       return 0;
   }

   CDbgLog::logOMC(4,"%s\n","smmain进程启动"); //debug
   
   if(g_DEBUG == 0)
       UTIL::daemon();

   WARN("==========系统启动开始===========");
   CSmsPipe *pipe = CSmsPipe::getSmsPipe();
   if(pipe->openIn() != true){       
       log.LogFmt("打开短信输入管道失败！");	
       return 0;
   }
   if(pipe->openOut() != true){      
       log.LogFmt("打开短信输出管道失败！");	
       //return 0;
   }    
   log.LogFmt("打开短信输入管道成功！");
   SCR("打开短信输入管道成功！");		
   
   //CServiceManager* psvcManager	= new CServiceManager();
   psvcManager	= new CServiceManager();
   CSMPOnline* psmpOnline = CSMPOnline::getSMPOnline();

   log.LogFmt("启动控制处理！");
   CCommMonitor* pCommMonitor = new CCommMonitor(psvcManager);
   pCommMonitor->begin(); //准备接收来自Console的命令请求.
   
   int rtn;

   char msg[1024*4];   
   int  msglength=0;
   
   char tmp_mobile[64];
   char tmp_content[1024*2];
   String mobile;   
   String svcnum;
   String content;
   String svcname;
   time_t lastclock = time(0);
   CService *pSvc = 0;
   while(1){
   	      //每1分钟检测服务是否正常，向其发送心跳。
   	      time_t nowclock = time(0);
   	      if(nowclock-lastclock > 1*60){   	  	
   	          psvcManager->checkService();
   	          lastclock = nowclock;
   	      }
          //读短信管道
          memset(msg,0x00,sizeof(msg));
          memset(tmp_mobile,0x00,sizeof(tmp_mobile));
          memset(tmp_content,0x00,sizeof(tmp_content));
          CSmsPipe *pipe = CSmsPipe::getSmsPipe();                              
          rtn = pipe->RecvMsg(msg, sizeof(msg));
          if(rtn == 0){
             //LOG("pipe no data, loop...!");
             usleep(1000);
             continue;
          }
          if(rtn < 0){
             WARN("pipe break! waiting...");
             sleep(1);
             pipe->openIn();
             continue;
          } 

          SCRFMT("收到包长度:%d",rtn);
          log.LogFmt("收到短信包，长度：%d",rtn);
          msglength = rtn; 
          CSMGPacket pkt;
          if(false == pkt.Parse(msg,msglength)){
              WARN("包长度不匹配!"); 
              log.LogFmt("包长度不匹配!"); 
              continue;
          }              
              
          MSG_TYPE msgtype = pkt.getPacketType();
          log.LogFmt("msgtype: %d", msgtype);        
          if(msgtype == TYPE_SUBMIT_RESP || msgtype == TYPE_SUBMIT_RECP){ //状态报告包, 传递给report.svc
          		 //WARN("收到状态报告包，递交给report.svc");
          		 log.LogFmt("收到状态报告包，递交给report.svc");
		         CService *pReportSvc = psvcManager->getService(report_svc); //默认服务名：report.svc
		         if(pReportSvc == 0){
		         	//WARN("没有加载default.svc,不能向Default服务传递消息");
		         	log.LogFmt("没有加载report.svc,不能向Report服务传递消息");           	     	
		         	continue;
		         }
		         if(false == pReportSvc->passSm(pkt, ROOTSMPID)){ //smpid: 1,传给Root SMP。
		         	  //WARN("传递短信失败！Report服务消息队列满");
		           	  log.LogFmt("传递短信失败！Report服务消息队列满");
		           	  pReportSvc->FreeService();
		           	  continue;
		         }          	       
		         SCR("传递短信到Report服务成功!");
		         log.LogFmt("传递短信到Report服务成功!");
		         pReportSvc->FreeService();          	     
		         continue;
          }
          
          ATTR_TYPE type;
          int       len = 0;   
          char      pdata[1024] = { 0 };          
	/*******************************************************************/
	//   Attr_Fixed_Subscribe_Type = 29,  //Octet for fixed
			Bool bFixedMessage = false;
			int  GW_Message_Id = 0xffffffff;
			int  Subscribe_Type = 0x000000ff;
		    if(pkt.getAttribute(Attr_GW_Message_Id,type,&GW_Message_Id,len) == true){
		          //WARN("GW_Message_Id:%d",GW_Message_Id);
		          log.LogFmt("GW_Message_Id:%d",GW_Message_Id);
		          bFixedMessage = true;  	          	       
		          if(pkt.getAttribute(Attr_Fixed_Subscribe_Type,type,&Subscribe_Type,len) == true){
		          	  //WARN("Subscribe_Type:%d",Subscribe_Type);
		          	  log.LogFmt("Subscribe_Type:%d",Subscribe_Type);
		          }
		    }
	/*******************************************************************/           
          
          //取出其中的源号码. 
          if(pkt.getAttribute(Attr_Src_Terminal_Id,type,pdata,len) != true){
               WARN("无效的数据包：没有源手机号码");
               log.LogFmt("无效的数据包：没有源手机号码");
               continue;
          }
          memcpy(tmp_mobile,pdata,len);
          mobile = tmp_mobile;          
          SCRFMT("源手机号码:%s",tmp_mobile);

          //取出其中的目标号码.
          if(pkt.getAttribute(Attr_Dest_Terminal_Id,type,pdata,len) != true){
               SCRFMT("无效的数据包：没有目标号码");
               log.LogFmt("无效的数据包：没有目标号码");	
               continue;         
          }
          memset(tmp_mobile,0x00,sizeof(tmp_mobile));
          memcpy(tmp_mobile,pdata,len);
          svcnum = tmp_mobile;         
          SCRFMT("目标号码:%s",tmp_mobile);
          
          //这里定位特殊'服务', 到特殊结束**********************************          
          SpecSvcHashtable::iterator pi;	
          String shortnum = svcnum;
          while(shortnum.length()>0){
          	  //log.LogFmt("缩短匹配:%s",shortnum.c_str());
          	  pi = g_SpecSvcHash.find(shortnum);
          	  if(pi != g_SpecSvcHash.end())
          	      break;
          	  shortnum = shortnum.substr(0,shortnum.length()-1);             	   
          }	  	
		  if(pi != g_SpecSvcHash.end()){ //found.
	  		  log.LogFmt("Key:%s,Value:%s",(*pi).first.c_str(),(*pi).second.c_str());
		      svcname = (*pi).second;
		      SCRFMT("定位到特殊服务:%s",svcname.c_str());
		      log.LogFmt("定位到特殊服务:%s",svcname.c_str());
		      CService *pSpecSvc = psvcManager->getService(svcname);
		      
		      if(pSpecSvc == 0){
		      	SCRFMT("没有加载%s,不能向服务传递消息",svcname.c_str()); 
		      	log.LogFmt("没有加载%s,不能向服务传递消息",svcname.c_str());           	     	
		      	continue;
		      }
		      if(false == pSpecSvc->passSm(pkt, ROOTSMPID)){ //smpid: 1,传给Root SMP。
		      	  SCRFMT("传递短信失败！%s服务消息队列满",svcname.c_str()); 
		          log.LogFmt("传递短信失败！%s服务消息队列满",svcname.c_str()); 
		          pSpecSvc->FreeService();
		          continue;
		      }          	       
		      SCRFMT("传递短信到%s服务成功!",svcname.c_str());   
		      log.LogFmt("传递短信到%s服务成功!",svcname.c_str());    
		      pSpecSvc->FreeService();  		      
		      continue;
		  } //特殊结束******************************************************
		  
          //下面是正常处理
                              
          //取出其中的短信内容.
          if(bFixedMessage && (Subscribe_Type == 0 || Subscribe_Type == 1 || Subscribe_Type == 2)){		            
              strcpy(tmp_content,"{Fixed_Subscribe}");  //固网短信虚设一个短信内容。
          }else {
	          if(pkt.getAttribute(Attr_Content,type,pdata,len) != true){
	               WARN("无效的数据包：没有短信内容");
	               log.LogFmt("无效的数据包：没有短信内容");	
	               continue;         
	          }  
	          
	          if(len > SM_LENGTH || len <= 0){
	              WARN("无效的数据包：短信内容超长或无内容");
	              log.LogFmt("无效的数据包：短信内容超长或者无内容");
	              continue;
	          }   
	          memcpy(tmp_content,pdata,len);
          }
          
          if(len > SM_LENGTH){
              WARN("无效的数据包：短信内容超长");
              log.LogFmt("无效的数据包：短信内容超长");
              continue;
          }   
          
          memcpy(tmp_content,pdata,len); 
          content = tmp_content;  
          SCRFMT("源号码:%s .目标号码:%s .短信内容:%s.",mobile.c_str(),tmp_mobile,tmp_content);
          log.LogFmt("源号码:%s.目标号码:%s.短信内容:%s.",mobile.c_str(),tmp_mobile,tmp_content);
                                                     
          //判断当前用户是否Online.
          if(psmpOnline->isOnline(mobile,60*60) == false){ //用户不在线或者60分钟没有交互 
	LAB_NEW_SERVICE: 
				  pSvc = 0;         			  
	          	  pSvc = psvcManager->getServiceByMsg(content);
	          	  if(pSvc == 0){
	LAB_DEFAULT_SERVICE:          	  	
		          	     //WARN("根据短信内容不能定位到Service,递交给default.svc");
		          	     log.LogFmt("根据短信内容不能定位到Service,递交给default.svc");
		          	     CService *pDefaultSvc = psvcManager->getService(default_svc); //默认服务名：default.svc
		          	     if(pDefaultSvc == 0){
		          	     	//WARN("没有加载default.svc,不能向Default服务传递消息");
		          	     	log.LogFmt("没有加载default.svc,不能向Default服务传递消息");           	     	
		          	     	continue;
		          	     }
		          	  	 if(false == pDefaultSvc->passSm(pkt, ROOTSMPID)){ //smpid: 1,传给Root SMP。
		          	     	  WARN("传递短信失败！Default服务消息队列满");
		          	       	  log.LogFmt("传递短信失败！Default服务消息队列满");
		          	       	  pDefaultSvc->FreeService();
		          	       	  continue;
		                 }          	       
		          	  	 SCR("传递短信到Default服务成功!");
		          	     log.LogFmt("传递短信到Default服务成功!");
		          	     pDefaultSvc->FreeService();          	     
		          	     continue;
	          	  }	
	
	              svcname = pSvc->getServiceName();          	       
	          	  SCRFMT("传递短信到%s服务...", svcname.c_str());
	          	  log.LogFmt("传递短信到%s服务...", svcname.c_str());
	          	            	  
	          	  if(false == pSvc->passSm(pkt, ROOTSMPID)){ //smpid: 1,传给Root SMP。
	          	       WARN("传递短信失败！消息队列满");
	          	       log.LogFmt("传递短信失败！消息队列满");
	          	       pSvc->FreeService();
	          	       continue;
	                  }
	                  
	          	  SCRFMT("传递短信到%s服务成功!", svcname.c_str());
	          	  log.LogFmt("传递短信到%s服务成功!", svcname.c_str());
	          	  
	          	  if(pSvc->isMultiLevel() == true){
	          	     //在SMPOnline里面增加该用户信息
	          	     CDate date = CDate::getCurrentTime();
	          	     psmpOnline->addMobile(mobile, pSvc, ROOTSMPID, date);
	          	     SCR("使用多级交互业务: 在SMPOnline里面增加该用户信息");
	          	     log.LogFmt("使用多级交互业务: 在SMPOnline里面增加该用户信息");
	          	  }else{
	          	     SCR("使用单级业务"); 
	          	     log.LogFmt("使用单级业务"); 
	          	  }   
	          	  pSvc->FreeService();       	  
	          	  continue;
          }
          
          //用户在线
          pSvc = psvcManager->getServiceByMsg(content); //用户在线，但用户发的又是一个“根”模板命令。
                                                        //说明用户重新开始了一个多级交互业务（尽管上一次交互没有完成）
          if(pSvc != 0){
	          	 SCR("用户重新开始了一个新业务（尽管上一次交互没有完成)" );
	          	 log.LogFmt("用户重新开始了一个新业务（尽管上一次交互没有完成)" );
	          	 psmpOnline->delMobile(mobile);
	          	 pSvc->FreeService();
	          	 goto LAB_NEW_SERVICE;
          }
          	
          //用户在线.表示用户已经在使用一个多级交互的业务。          
          pSvc = psmpOnline->getService(mobile); 
          if(pSvc == 0) { log.LogFmt("意外的错误发生，取不到服务对象"); continue;  } 
          pSvc->UseService();
          SMPID  lastsmpid = psmpOnline->getSMPID(mobile);
          
          CSMPFlow* pflow = pSvc->getSMPFlow();
          //定位下一个SMPID。传消息给他。
          SMPID nextsmpid = pflow->getNextSMPID(lastsmpid, content);
          
          if(nextsmpid == 0){                       
	          	   //? 这种情况下是否应该把消息传递给default.svc呢？
	          	   pSvc->FreeService();
	          	   goto LAB_DEFAULT_SERVICE;
	/*
	               //把该用户从的SMPOnline中删除.并且报错.
	               psmpOnline->delMobile(mobile);
	               SCR("使用多级交互业务: 从SMPFlow中定位到的下一个SMPID不存在!?");
	               log.LogFmt("使用多级交互业务: 从SMPFlow中定位到的下一个SMPID不存在!?");
	*/               
          }else{
	               //把短信包传递给相应的SMP.
	               Bool bRtn = pSvc->passSm(pkt,nextsmpid);   
	               if (bRtn == false){
	                    SCRFMT("使用多级交互业务: SMPID:%d 消息队列满,该条短信无效!", nextsmpid);
	                    log.LogFmt("使用多级交互业务: SMPID:%d 消息队列满,该条短信无效!", nextsmpid);
	                    pSvc->FreeService();
	                    continue;
	               }
	               SCRFMT("使用多级交互业务: 传递给SMPID:%d 消息队列成功!", nextsmpid);
	               log.LogFmt("使用多级交互业务: 传递给SMPID:%d 消息队列成功!", nextsmpid);
	
	               SMPID endsmpid  = pflow->getEndSMPID();      
	               if(nextsmpid == endsmpid){
	                  //把该用户从的SMPOnline中删除,该用户的业务会话完成。
	                  psmpOnline->delMobile(mobile);
	                  SCR("使用多级交互业务: 把用户从SMPOnline中删除");
	                  log.LogFmt("使用多级交互业务: 把用户从SMPOnline中删除");
	               }else{
	                  //修改SMPOnline。
	                  psmpOnline->setSMPID(mobile, nextsmpid);               
	                  psmpOnline->setRecvTime(mobile, CDate::getCurrentTime());
	                  SCR("使用多级交互业务: 修改用户在SMPOnline中记录");
	                  log.LogFmt("使用多级交互业务: 修改用户在SMPOnline中记录");
	               }
	               pSvc->FreeService();    	               
          }
            
   }//end while.
   
   pCommMonitor->stop();
   
   log.LogFmt("程序退出！");
   
   delete pCommMonitor;
   delete psvcManager;
   //delete psmpOnline;
   
}	



//信号捕捉函数
pthread_mutex_t  sig_mutex = PTHREAD_MUTEX_INITIALIZER;
void sig_handler(int signo){
		
   pthread_t thd = pthread_self();
   	
   switch (signo){
   	case SIGHUP:
		WARN("received signal: SIGHUP, from thread id:%d",(int)thd);
		return;

// CTRL+C
	case SIGINT:
		WARN("received signal: SIGINT, from thread id:%d",(int)thd);
		return;
		
	case SIGQUIT:
		WARN("received signal: SIGQUIT, from thread id:%d",(int)thd);
		return;
		
	case SIGILL:
		WARN("received signal: SIGILL, from thread id:%d",(int)thd);
		break;
		
	case SIGTRAP:
		WARN("received signal: SIGTRAP, from thread id:%d",(int)thd);
		return;
		
	case SIGIOT:
		WARN("received signal: SIGIOT, from thread id:%d",(int)thd);
		return;
		
	case SIGBUS:
		WARN("received signal: SIGBUS, from thread id:%d",(int)thd);
		return;
		
	case SIGFPE:
		WARN("received signal: SIGFPE, from thread id:%d",(int)thd);
		break; 
		                    
	case SIGKILL:
		WARN("received signal: SIGKILL, from thread id:%d",(int)thd);
		return;
		
	case SIGUSR1:
		WARN("received signal: SIGUSR1, from thread id:%d",(int)thd);
		return;
		
	case SIGSEGV:
		WARN("received signal: SIGSEGV, from thread id:%d",(int)thd);
		break;
		
	case SIGUSR2:
		WARN("received signal: SIGUSR2, from thread id:%d",(int)thd);
		return;
	                
	case SIGPIPE:
		WARN("received signal: SIGPIPE, from thread id:%d",(int)thd);
		return;
		
	case SIGALRM:
		WARN("received signal: SIGALRM, from thread id:%d",(int)thd);
		return;
		
	case SIGTERM:
		WARN("received signal: SIGTERM, from thread id:%d",(int)thd);
		return;
		
	case SIGCHLD:
		WARN("received signal: SIGCHLD, from thread id:%d",(int)thd);
		return;
	                             
	case SIGCONT:
		WARN("received signal: SIGCONT, from thread id:%d",(int)thd);
		return;
		
	case SIGSTOP:
		WARN("received signal: SIGSTOP, from thread id:%d",(int)thd);
		return;
		
	case SIGTSTP:
		WARN("received signal: SIGTSTP, from thread id:%d",(int)thd);
		return;
		
	case SIGTTIN:
		WARN("received signal: SIGTTIN, from thread id:%d",(int)thd);
		return;
	               
	case SIGTTOU:
		WARN("received signal: SIGTTOU, from thread id:%d",(int)thd);
		return;
		
	case SIGURG:
		WARN("received signal: SIGURG, from thread id:%d",(int)thd);
		return;
		
	case SIGXCPU:
		WARN("received signal: SIGXCPU, from thread id:%d",(int)thd);
		return;
		
	case SIGXFSZ:
		WARN("received signal: SIGXFSZ, from thread id:%d",(int)thd);
		return;
	                
	case SIGVTALRM:
		WARN("received signal: SIGVTALRM, from thread id:%d",(int)thd);
		return;
		
	case SIGPROF:
		WARN("received signal: SIGPROF, from thread id:%d",(int)thd);
		return;
		
	case SIGWINCH:
		WARN("received signal: SIGWINCH, from thread id:%d",(int)thd);
		return;
		
	case SIGIO:
		WARN("received signal: SIGIO, from thread id:%d",(int)thd);
		return;
	            
	case SIGPWR:
		WARN("received signal: SIGPWR, from thread id:%d",(int)thd);
		return;
		
	case SIGSYS:
		WARN("received signal: SIGSYS, from thread id:%d",(int)thd);
		return;      
   }

   if(thd > 0){
    	//while(0 != pthread_mutex_trylock(&sig_mutex)){
    	//	WARN("thread id:%d Waiting...., Busy.....",(int)thd);
    	//	sleep(1);
    	//}
    	//停止出现异常错误的服务.
    	if(psvcManager !=0){
    	    psvcManager->stopService(thd);  //告知CommMonitor Thread可以停止有问题的服务.  	   	    
    	}    
    	//pthread_mutex_unlock(&sig_mutex);
    	sleep(5);
   }	
   
   return;
	
}

void install_sig()
{
    //安装线程异常信号处理器
    sigset_t sigsets; 
    sigfillset(&sigsets); 

    struct sigaction act; 
    act.sa_handler = sig_handler; 
    act.sa_mask = sigsets; 
    act.sa_flags = 0; 

    sigaction(SIGFPE, &act, NULL);  //除0
    sigaction(SIGILL, &act, NULL);  //硬件错
    sigaction(SIGSEGV, &act, NULL); //内存错     
    
    sigaction(SIGINT, &act, NULL);  //Ctrl+C 	
    sigaction(SIGTERM, &act, NULL); //Terminate 
    sigaction(SIGPIPE, &act, NULL);
  
/*
    sigaction(SIGHUP, &act, NULL);
    sigaction(SIGINT, &act, NULL);
    sigaction(SIGQUIT, &act, NULL);
    sigaction(SIGILL, &act, NULL);
    sigaction(SIGTRAP, &act, NULL);
    sigaction(SIGABRT, &act, NULL);
    //sigaction(SIGEMT, &act, NULL);
    sigaction(SIGFPE, &act, NULL);
    sigaction(SIGKILL, &act, NULL);
    sigaction(SIGBUS, &act, NULL);
    sigaction(SIGSEGV, &act, NULL);
    sigaction(SIGSYS, &act, NULL);
    sigaction(SIGPIPE, &act, NULL);
    sigaction(SIGALRM, &act, NULL);
    sigaction(SIGTERM, &act, NULL);
    sigaction(SIGURG, &act, NULL);
    sigaction(SIGSTOP, &act, NULL);
    sigaction(SIGTSTP, &act, NULL);
    sigaction(SIGCONT, &act, NULL);
    sigaction(SIGCHLD, &act, NULL);
    sigaction(SIGTTIN, &act, NULL);
    sigaction(SIGTTOU, &act, NULL);
    sigaction(SIGIO, &act, NULL);
    sigaction(SIGXCPU, &act, NULL);
    sigaction(SIGXFSZ, &act, NULL);
    sigaction(SIGVTALRM, &act, NULL);
    sigaction(SIGPROF, &act, NULL);
    sigaction(SIGWINCH, &act, NULL);
    //sigaction(SIGINFO, &act, NULL);
    sigaction(SIGUSR1, &act, NULL);
    sigaction(SIGUSR2, &act, NULL);
*/
}
