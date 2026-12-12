/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include	<math.h>
#include	<pthread.h>
#include	<netinet/in.h>
#include	<iostream.h>
#include	<fstream.h>

#include	"sgiptype.h"

#define		THREAD_MAX_NUM	200

class Register
{
public:
	Register();
	~Register();
	int Bind(pthread_t,int);		//记录SP连接信息（sid,logtype,fd)
	int Check(pthread_t,int);			

private:
	int Locate(int);
	struct Record 
	{
		pthread_t tid;
		int sockfd;
	};
	pthread_mutex_t counter_mutex; 
	char describe[30];
	long count;
	long max;
	long current;
	Record  record[THREAD_MAX_NUM];
};
