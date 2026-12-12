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

#define THREAD_MAX_NUM 200

class Manager
{
	public:
		Manager(const char*);
		~Manager();
		int Bind(UINT_4,UINT_1,int);			//记录SP连接信息（sid,logtype,fd)
		int Unbind(UINT_4,int);					//删除连接信息
		int BindResp(UINT_4,int);				//认证成功
		int GetStatebySid(UINT_4,int);			//取连接状态
		int GetStatebyfd(int);					//取连接状态
		int SetState(UINT_4 t_sid, int t_sockfd,int state);	//设置连接状态
		int GetSockfdbySid(UINT_4);				//根据SID找SOCKET描述符
		int SetSockfdbySid(UINT_4,int);				//根据SID找SOCKET描述符
		int GetNextSockfd();					//找下一个可用连接
		int GetCount(UINT_4);					//取SID登录次数
		void Display();  
	private:
		int Locate(UINT_4,int);
		int Locate2(UINT_4);
		struct Record 
		{
			UINT_4 sid; 
			int sockfd;
			UINT_1 type;
			int state;
		};
		pthread_mutex_t counter_mutex; 
		char describe[30];
		long count;
		long max;
		long current;
		Record*  record;
};
