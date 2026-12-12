/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "omclog.h" 

#include <time.h>
#include <stdio.h>
#include <unistd.h>

#include <stdlib.h>

string OMCLog::m_sHost = "127.0.0.1";
string OMCLog::m_sProc = "smlink";
string OMCLog::m_sFName = "/home/smrun/omclog/smmid.err";


void OMCLog::initialize()
{
	//host
	char host[1024];
	memset(host,0,sizeof(host));

	gethostname(host,sizeof(host));
        m_sHost = host;
	printf("%s\n",m_sHost.c_str());

	//home
        char *pname =getenv ("HOME");
        if (pname != NULL)
	{
        	m_sFName = pname;
		m_sFName = m_sFName +"/omclog/smmid.err";
		delete []pname;
	}
        printf("%s\n",pname);
}

void OMCLog::log(int level,string message)
{
//【时间】#【Level】#【主机名:IP】#【Process Name】#【Message】
	string log;
	//time & level
	char tmp[40];
	memset(tmp,0,sizeof(tmp));
	time_t cur = time(0L);
	tm *cur_ = localtime(&cur);
	sprintf(tmp,"%04d-%02d-%02d %02d:%02d:%02d#%d#",
			cur_->tm_year + 1900,
			cur_->tm_mon + 1,
			cur_->tm_mday,
			cur_->tm_hour,
			cur_->tm_min,
			cur_->tm_sec,
			level);

	log = tmp;
	//host
	log = log + m_sHost;
	log = log + "#";

	//process
	log = log + m_sProc;
	log = log + "#";

	//message
	log = log + message;
	FILE* fp = fopen(m_sFName.c_str(),"a");
	if(fp != NULL)
	{
		fprintf(fp,"%s\n",log.c_str());
		fclose(fp);
	}
}

