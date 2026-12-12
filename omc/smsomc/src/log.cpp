/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "log.h"
#include <time.h>
#include <sys/stat.h>
#include <unistd.h>
#include <stdio.h>

string Log::PATH = "log";
string Log::FNAME = "sm.log";
string Log::FEXT = "log";

void Log::log(string fName, string msg)
{
	string fname(fName);
	string strTime = GetSystemTime();
	strTime = strTime + " [";
	strTime = strTime + msg;
	strTime = strTime + "]";
	msg = strTime + "\n";
   	
	char *filename = new char[1024];
	memset(filename, 0, 1024);
 
	strcat(filename,PATH.c_str());
	if(filename[strlen(filename)-1] != '/')
	filename[strlen(filename)] = '/';
       
	struct stat st;
	if(stat(filename, &st) < 0)
	{
		if(mkdir(filename,0755) != 0)
		{
			 printf("Error Create Dir\n");
		}
		else
		{
			printf("Dir %s Was Created!\n",filename);
		}
	}
	
	if(fname == "")             
    	fname = FNAME;

	string tmpFName(filename);
   
	strcat(filename, fname.c_str());
	strcat(filename,".");
	strcat(filename,FEXT.c_str());
    
  	FILE *fp = fopen(filename, "a");
  	fseek( fp, 0, SEEK_END );
  	long lenfile = ftell(fp);
  	if(lenfile >= D_10M)
  	{
    		fclose(fp);
	
		tmpFName = tmpFName + "log";
		char tmp[30];
		memset(tmp,0,sizeof(tmp));
		time_t cur = time(0L);
		tm *cur_ = localtime(&cur);
		sprintf(tmp,"%04d%02d%02d-%02d%02d%02d",
			cur_->tm_year + 1900,
			cur_->tm_mon + 1,
			cur_->tm_mday,
			cur_->tm_hour,
			cur_->tm_min,
			cur_->tm_sec);
		tmpFName = tmpFName + tmp;
		tmpFName = tmpFName + ".back";

		string cp;
		cp = "mv -f ";
		cp = cp + filename;
		cp = cp + " ";
		cp = cp + tmpFName;
		system(cp.c_str());
		fp = fopen(filename,"a");
	}
	
  	delete [] filename;

  	if(fp == NULL)
	{
  		return;
  	}	
    
  	fwrite(msg.c_str(), sizeof(char), msg.length(), fp);
  	fclose(fp);
    
  	return ;
}

string Log::GetSystemTime() 
{
    string strTime;

    time_t ltime;
    time(&ltime);
    tm *u_tm = localtime(&ltime) ;
    //covert into "YYYY-MM-DD HH24:MI:SEC" format
    char uu[30];
    memset(uu, 0, sizeof(uu));
    sprintf(uu, "%04d-%02d-%02d %02d:%02d:%02d",
            u_tm->tm_year + 1900,
            u_tm->tm_mon + 1,
            u_tm->tm_mday,
            u_tm->tm_hour,
            u_tm->tm_min,
            u_tm->tm_sec);

    strTime = uu;
    return strTime;
}
