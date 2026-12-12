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
 *         Modify:
 *
 *****************************************************************/
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/Date.h"
#include "../include/utility.h"

#include "../include/FlowLog.h"

extern "C" {
#include <sys/stat.h>
#include <unistd.h>	
}
	
/***********************************************
    SMP的Log 类,因为一个SMP是一个独立的执行
    单元,所以一个SMP有一个Log文件
    文件名SMPLOG_PATH/SvcID/SMPID.log
 ***********************************************/

CFlowLog::CFlowLog()
{
    m_nMaxSize = 10*1024*1024;
    m_strFileName = "";
    m_strFilePath = "";
    m_pFileStream = 0;	
} 
	
CFlowLog::~CFlowLog()
{
    //LOG("~CFlowLog()");
    if(m_pFileStream != 0){
        m_pFileStream->flush();
        m_pFileStream->close();
    }
    delete m_pFileStream;    	
}	

Bool CFlowLog::open(String &strPath, String &strFile, int maxSize=10*1024*1024)
{
	
    char tmp[512];	
    memset(tmp,0x00,sizeof(tmp));
    //strcpy(tmp,g_SMPLOG_PATH.c_str());
    String g_SMEFLOW_PATH = "/home/devp/smmid/log";
//    String g_SMEFLOW_PATH = "/home/smrun/smmid/log";
    strcpy(tmp,g_SMEFLOW_PATH.c_str());
    
    if(tmp[strlen(tmp)-1] != '/')
        tmp[strlen(tmp)] = '/';
    strcpy(&tmp[strlen(tmp)], strPath.c_str());

    UTIL::makedir(tmp);  //如果路径不存在,就建立路径.
    m_strFilePath = tmp; 
    
    tmp[strlen(tmp)] = '/';
    strcpy(&tmp[strlen(tmp)], strFile.c_str());	
    m_pFileStream = new ofstream(tmp, ios::app|ios::out);
    if (m_pFileStream == 0) {
        WARN("log file: %s error",tmp);
        return false; 
    }  
    	
    m_nMaxSize = maxSize;
    m_strFileName = strFile;
    
    m_strFullName = tmp; //完整路径文件名.
    return true;
}	
        
String CFlowLog::getLogPath()
{
    return m_strFilePath;
}

String CFlowLog::getLogFile()
{
    return m_strFileName;
}

void CFlowLog::Log(String msg)
{
    if(m_pFileStream == 0)
       return;

    checkSize();       	
    
    LogTime();	
    m_pFileStream->write("[",1); 
    m_pFileStream->write(msg.c_str(), msg.length());	
    m_pFileStream->write("]\n",2);
    m_pFileStream->flush();
}

void CFlowLog::Log(char *msg,int len)
{  
    if(m_pFileStream == 0)
       return;
       	 
    checkSize();       	 
    
    LogTime();
    m_pFileStream->write("[",1);     
    m_pFileStream->write(msg, len);	
    m_pFileStream->write("]\n",2);
    m_pFileStream->flush();	
}		

void CFlowLog::Log(int value)
{
    if(m_pFileStream == 0)
       return;
       
    checkSize();       	
    
    LogTime();	
    char tmp[64] = { 0 };
    sprintf(tmp,"%d",value);
    m_pFileStream->write("[",1);    
    m_pFileStream->write(tmp, strlen(tmp));	
    m_pFileStream->write("]\n",2);
    m_pFileStream->flush();	   	
}	        	
 
void CFlowLog::Log(int value1,int value2,int value3)
{
    if(m_pFileStream == 0)
       return;
       
    checkSize();
    
	LogTime();	

	char tmp[64] = { 0 };
	sprintf(tmp,"%d",value1);
	m_pFileStream->write(" ",1);
	m_pFileStream->write(tmp,strlen(tmp));	
	m_pFileStream->write("    ",2);
	sprintf(tmp,"%d",value2);
	m_pFileStream->write(tmp,strlen(tmp));
	m_pFileStream->write("    ",3);
	sprintf(tmp,"%d",value3);
	m_pFileStream->write(tmp,strlen(tmp));
	m_pFileStream->write("\n",4);
	m_pFileStream->flush();	   	
}

void CFlowLog::Log(int value1,String msg,int value3)
{
    if(m_pFileStream == 0)
       return;
       
    checkSize();
    
	LogTime();	

	char tmp[64] = { 0 };
	sprintf(tmp,"%d",value1);
	m_pFileStream->write(" ",1);
	m_pFileStream->write(tmp,strlen(tmp));	
	m_pFileStream->write("    ",2);
    m_pFileStream->write(msg.c_str(), msg.length());	
	m_pFileStream->write("    ",3);
	sprintf(tmp,"%d",value3);
	m_pFileStream->write(tmp,strlen(tmp));
	m_pFileStream->write("\n",4);
	m_pFileStream->flush();	   	
}


int CFlowLog::LogFmt(char *fmt, ...) 
{ 
   checkSize();
   
   char buf[4*1024] = { 0 };
   	
   va_list argptr; 
   int cnt; 

   va_start(argptr, fmt); 
   cnt = vsnprintf(buf, sizeof(buf)-1, fmt, argptr); 
   va_end(argptr); 

   LogTime();
   m_pFileStream->write("[",1);   
   m_pFileStream->write(buf, cnt);	
   m_pFileStream->write("]\n",2);
   m_pFileStream->flush();
   
   return cnt; 
}


void CFlowLog::LogTime()
{
    char      str_time[64] = { 0 };
    time_t    clock;
    struct tm *tmtime;
  
    time( &clock );
    tmtime = localtime( &clock );
    strftime(str_time, sizeof(str_time), "%d/%m/%Y %T: ", tmtime);
    m_pFileStream->write(str_time, strlen(str_time));
    m_pFileStream->flush();
}	                                


void CFlowLog::checkSize()
{
    if(m_strFullName == "")
       return;
    
    struct stat file_stats;
    if(stat(m_strFullName.c_str(), &file_stats) == -1)
       return;
       
    //cout <<  m_strFullName << ":  " << file_stats.st_size << endl;
    
    if(file_stats.st_size > m_nMaxSize){    	
    	char    str_time[32] = { 0 };
        time_t  aclock;
        time( &aclock );
        struct tm * tmtime = localtime( &aclock );
        strftime(str_time,32, "%Y%m%d%H%M", tmtime);
        
    	m_pFileStream->flush();
        m_pFileStream->close();
        delete m_pFileStream;
        m_pFileStream = 0;
        
        char command[1024];
        sprintf(command,"mv -f %s %s.%s.bak",m_strFullName.c_str(),m_strFullName.c_str(),str_time);  
        system(command);
        m_pFileStream = new ofstream(m_strFullName.c_str(), ios::app|ios::out);
        if (m_pFileStream == 0) {
           WARN("log file: %s error",m_strFullName.c_str());       
        }

     }   
        
     return; 	
}	