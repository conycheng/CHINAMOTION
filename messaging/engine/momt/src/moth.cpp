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
#include<iostream.h>
#include<errno.h>
#include <stdio.h>
#include <unistd.h>
#include<pthread.h>
#include<string>
#include <dirent.h>

#define __debug_time__


#include "server.h"
bool getResponse(int sd,char * buffer,long buflen)
{
	return true;
}