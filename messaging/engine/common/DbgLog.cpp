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
 *         Modify: 增加static function，log到OMC文件 2003－04－14
 *
 *****************************************************************/
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/Date.h"
#include "../include/utility.h"

#include "../include/DbgLog.h"

extern "C" {
#include <sys/stat.h>
#include <unistd.h>	
#include <time.h>
#include <sys/time.h>
}

	
/***********************************************
    SMP的Log 类,因为一个SMP是一个独立的执行
    单元,所以一个SMP有一个Log文件
    文件名SMPLOG_PATH/SvcID/SMPID.log
 ***********************************************/

CDbgLog::CDbgLog()
{
    m_nMaxSize = 10*1024*1024;
    m_strFileName = "";
    m_strFilePath = "";
    m_strRelatePath = "";
    m_pFileStream = 0;	
} 
	
CDbgLog::~CDbgLog()
{
    //LOG("~CDbgLog()");
    if(m_pFileStream != 0){
        m_pFileStream->flush();
        m_pFileStream->close();
    }
    delete m_pFileStream;    	
}	

Bool CDbgLog::open(String strPath, String strFile, int maxSize=10*1024*1024)
{
    m_strRelatePath = strPath;
    
    char tmp[512];	
    memset(tmp,0x00,sizeof(tmp));
    strcpy(tmp,g_SMPLOG_PATH.c_str());
    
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
        
String CDbgLog::getLogPath()
{
    return m_strRelatePath;
}

String CDbgLog::getLogFile()
{
    return m_strFileName;
}

void CDbgLog::Log(String msg)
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

void CDbgLog::Log(char *msg,int len)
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

void CDbgLog::Log(int value)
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
 
int CDbgLog::LogFmt(char *fmt, ...) 
{ 
   if(m_pFileStream == 0)
       return 0; 
       	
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


void CDbgLog::LogTime()
{
    char      str_time[64] = { 0 };
    time_t    clock;
    struct tm *tmtime;
  
    time( &clock );
    tmtime = localtime( &clock );
    strftime(str_time, sizeof(str_time), "%Y-%m-%d %T: ", tmtime);
    m_pFileStream->write(str_time, strlen(str_time));
    m_pFileStream->flush();
}	                                


void CDbgLog::checkSize()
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

//log一行到omc文件
//【时间】【Level】【主机名:IP】【Process Name】【Message】
pthread_mutex_t  omc_mutex = PTHREAD_MUTEX_INITIALIZER;
int CDbgLog::logOMC(int level, char *fmt, ...)
{
	char buf[4*1024] = { 0 };
	char msg[3*1024] = { 0 };
	
	char tmp[264] = { 0 };
    //取时间
    char      str_time[64] = { 0 };
    time_t    clock;
    struct tm *tmtime;
  
    time( &clock );
    tmtime = localtime( &clock );
    strftime(str_time, sizeof(str_time), "%Y-%m-%d %T", tmtime);	
    strcpy(buf, str_time);
    strcat(buf,"#"); //时间
    
    
    sprintf(tmp,"%d", level);
    strcat(buf, tmp);
    strcat(buf,"#"); //级别
    
    
    char hostname[256] = { 0 };
    //char hostip[64] = { 0 };
    gethostname(hostname, sizeof(hostname));
    strcat(buf,hostname);
    strcat(buf,"#"); //主机名：IP
    
    
    char *processname = "smmain";
    strcat(buf,processname);
    strcat(buf,"#"); //进程名
        	   	
    va_list argptr; 
    va_start(argptr, fmt); 
    vsnprintf(msg, sizeof(msg)-1, fmt, argptr); 
    va_end(argptr);     
    strcat(buf,msg); //信息
      
    //打开OMCLog文件
    //ofstream *pOMCFile = new ofstream(g_OMCLOG_FILE.c_str(), ios::app|ios::out);
    char omcfile[512] = { 0 };
    strcpy(omcfile,g_OMCLOG_FILE.c_str());
    if(omcfile[strlen(omcfile)-1] != '/') 
       omcfile[strlen(omcfile)] = '/';
    char randfile[64] = { 0 };
    if(-1 == getFileSeq(randfile,sizeof(randfile)))
        return 0;
    strcat(omcfile,randfile);
    ofstream *pOMCFile = new ofstream(omcfile, ios::app|ios::out);
    if (pOMCFile == 0) {
        WARN("open omclog file:%s error",omcfile);
        return 0; 
    }     
    //记录到Log
    pthread_mutex_lock(&omc_mutex);
	pOMCFile->write(buf, strlen(buf));
    pOMCFile->flush();    
    pthread_mutex_unlock(&omc_mutex);
    delete pOMCFile;
            
    return strlen(buf);
              
}
long CDbgLog::getFileSeq(char* outTime,long length)
{
    if(length < 20)
       return -1;

    const short M = 9999;

    struct timeval t_cur;
    gettimeofday(&t_cur,0);
    srand(t_cur.tv_usec);
    long res = rand() % M;
 
    long inTime = time(0L);
    tm* date = localtime(&inTime);
    strftime(outTime,length,"smmid%m%d%H%M%S",date);
    sprintf(outTime,"%s%04d.err",outTime,(int)res);

    return 0;
}

