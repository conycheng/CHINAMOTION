/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include<sys/types.h>
#include<sys/ipc.h>
#include<sys/shm.h>
#include<sys/sem.h>
#include<stdio.h>
#include<errno.h>
#include<iostream.h>
#include <string>
#include <map>
#include <utility>


#define SHMKEY (key_t)0x05b5cb3f

#define K 1920
#define SHMLEN  K*20

#define IFLAGS (IPC_CREAT|IPC_EXCL)


#define PERMS 0666

#define ZONE char
#define LPZONE char*

class CSHM
{
public:
	CSHM();
	virtual ~CSHM();
	
public:
	bool GetData(char* pData,long lData);
	
private:
	bool GetMem(); 
    bool FreeMem(void *addr);
	
private:
	void PrintError(char *mess);
	void trace(string msg);
private:
	int shmid;
	LPZONE zone;
};
