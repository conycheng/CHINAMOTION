/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "common.h"
#ifndef _PRINTINFO_H
#define _PRINTINFO_H 1
#ifndef MAXLENGTH
#define MAXLENGTH 1024
#endif
extern int daemon_flag;

extern int print_msg(char *str,int print_flag,char *filename);
extern pthread_mutex_t /*PTHREAD_MUTEX_INIT*/ glo_mutex;
extern pthread_mutex_t /*THREAD_MUTEX_INIT*/ glo_mutex_write_file;
extern pthread_mutex_t /*PTHREAD_MUTEX_INIT glo_*/ sock_mutex;
void PRINT(char *info)
{
	if (daemon_flag)
		syslog(LOG_INFO|LOG_USER,"%s\n",info);
	else
		printf("%s\n",info);
}
struct tm *GetLocalTime()
{
	time_t times;
	struct tm *local;
	time(&times);
	local=localtime(&times);
	
	return (struct tm *)local;
}	
void Logfile(char *info,char *filename)
{
	FILE *fp;
	struct tm *times;
	char buffer[MAXLENGTH]={0,},path[130]={0,};
	char Logname[130]={0,};
	times=GetLocalTime();
	if (!times)
		return ;
	sprintf(buffer,"[%02d:%02d:%02d]",times->tm_hour,times->tm_min,times->tm_sec);
	sprintf(Logname,"%s_%02d_%02d_%04d",filename,times->tm_mon+1,times->tm_mday,times->tm_year+1900);
	if (Logname[0]!='.'){
		strcat(path,"./");
		strcat(path,Logname);
		strcpy(Logname,path);
	}
	LOCKF;
	fp=fopen(Logname,"a+");
	if (fp){
		fputs(buffer,fp);
		fputs(info,fp);
		if (info[strlen(info)-1]!='\n')
			fputs("\n",fp);
	}
	if (fp)
		fclose(fp);
	UNLOCKF;
}
int print_msg(char *str,int print_flag,char *filename)
{
	
	if (print_flag<=0){
		if (filename){
			Logfile(str,filename);
		}
		return strlen(str);
	}
	printf("%s",str);
	return strlen(str);
}	
#endif
