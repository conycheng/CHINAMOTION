/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SMPLOG_H
#define _SMPLOG_H

/***********************************************
    SMP的Log 类,因为一个SMP是一个独立的执行
    单元,所以一个SMP有一个Log文件
    文件名SMPLOG_PATH/SvcID/SMPID.log'

***********************************************/
class CDbgLog
{
public:
    CDbgLog();
    virtual ~CDbgLog();
    
public:
    String getLogPath();
    String getLogFile(); 
    String getRelatePath();
    Bool open(String strPath, String strFile, int maxSize = 10*1024*1024);
    void setMaxSize(int maxSize){ m_nMaxSize=maxSize; }
    void Log(String msg);
    void Log(char *msg,int len);
    void Log(int value);
    int  LogFmt(char *fmt, ...);
    void checkSize();
    
    static int logOMC(int level, char *fmt, ...);  	

private:
    void LogTime();
    static long getFileSeq(char* outTime,long length); //这个函数是赵博士完成.   

    int       m_nMaxSize;
    String    m_strFileName;
    String    m_strFilePath;
    String    m_strRelatePath;
    String    m_strFullName;
    ofstream *m_pFileStream;
};

#endif
