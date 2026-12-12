/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef __OMCLOG_H__
#define __OMCLOG_H__

using namespace std;
#include <string>

#define E_FATAL	0  //致命错误 
#define E_ERROR	1 // 错误
#define E_WARNNING	//2  警告
#define E_INFO	3  //一般信息
#define E_DEBUG	4  //Debug信息

class OMCLog
{
public:
//【时间】#【Level】#【主机名:IP】#【Process Name】#【Message】
	static void log(int level,string content);
	static void initialize();
	static void setProc(string proc){m_sProc = proc;}
private:
	static string m_sHost;
	static string m_sProc;
	static string m_sFName;
};

#endif
