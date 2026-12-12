/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef __SHMHEAD_H__
#define __SHMHEAD_H__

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

#define SHMKEY (key_t) 0x900 

#define IFLAGS (IPC_CREAT|IPC_EXCL) 

#define HEARTMAX 40

#define ERR ((struct databuf *) -1) 

#define PERMS 0666

typedef struct
{
	long sum;
	long heart[HEARTMAX];
}HEARTBEAT,*LPHEARTBEAT;

#define MEM_SIZE (sizeof(HEARTBEAT))
#endif