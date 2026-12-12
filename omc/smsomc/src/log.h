/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef LOG_H__
#define LOG_H__
#include <string>
using namespace std;

#define D_K    1024
#define D_M    D_K * D_K
#define D_10M  10 * D_M

class Log  
{
public:
	static void log(string fName,string msg);
private:
	static string GetSystemTime();
	static string PATH;
	static string FNAME;
	static string FEXT;
};

#endif LOG_H__
