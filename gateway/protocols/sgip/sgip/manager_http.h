/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <math.h>
#include <pthread.h>
#include<netinet/in.h>

#include "sgiptype.h"

#define THREAD_MAX_NUM 16

class ManagerHttp
{
	public:
		ManagerHttp(const char*);
		~ManagerHttp();
		int Bind(UINT_4,UINT_4,UINT_4,int);
		int Unbind(UINT_4,UINT_4,UINT_4);
		int GetSockfdbySid(UINT_4,UINT_4,UINT_4);
		int GetCount() {return count;}
		void Display();  
	private:
		int Locate(UINT_4,UINT_4,UINT_4);
		struct Record 
		{
			UINT_4 seq_sid;    
			UINT_4 seq_time;    
			UINT_4 seq_num;     
			int sockfd;
		};
		pthread_mutex_t counter_mutex; 
		char describe[30];
		long count;
		long max;
		long current;
		Record*  record;
};
