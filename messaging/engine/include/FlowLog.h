/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _FLOWLOG_H
#define _FLOWLOG_H

/***********************************************
    SMP的Log 类,因为一个SMP是一个独立的执行
    单元,所以一个SMP有一个Log文件
    文件名SMPLOG_PATH/SvcID/SMPID.log'
***********************************************/
class CFlowLog
{
public:
    CFlowLog();
    virtual ~CFlowLog();
    
public:
    String getLogPath();
    String getLogFile(); 
    Bool open(String &strPath, String &strFile, int maxSize = 10*1024*1024);
    void setMaxSize(int maxSize){ m_nMaxSize=maxSize; }
    void Log(String msg);
    void Log(char *msg,int len);
    void Log(int value);
    void Log(int value1,int value2,int value3);
    void Log(int value1,String msg,int value3);
    int  LogFmt(char *fmt, ...);
    void checkSize();
        	
private:
    void LogTime();
    
    int       m_nMaxSize;
    String    m_strFileName;
    String    m_strFilePath;
    String    m_strFullName;
    ofstream *m_pFileStream;
};

#endif
