/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "SHM.h"
#define ERR ((void *) -1)

CSHM::CSHM()
{
}
CSHM::~CSHM()
{
}
	
bool CSHM::GetData(char* pData,long lData)
{
	GetMem();
	memcpy(pData,zone,SHMLEN);
	FreeMem(zone);
	
	return true;
}
	
bool CSHM::GetMem()
{
	key_t MyKey = (key_t)(SHMKEY);

	if((shmid =shmget(MyKey,SHMLEN,PERMS|IFLAGS)) < 0)
	{
		if( errno == EEXIST)
		{
			shmid=shmget(MyKey,SHMLEN,PERMS|IPC_CREAT);
			if(shmid <0)
			{
				PrintError("shmget");
				return false;
			}
		}
	}
	if((zone = (LPZONE)(shmat(shmid,0,0))) == ERR)
	{
		PrintError("shmat");
		return false;
	}

	return true;
}
bool CSHM::FreeMem(void *addr)
{
    if(addr == 0)
	     return false;
	shmdt((void*)addr);
	return true;
}
	
void CSHM::PrintError(char *mess)
{
    perror(mess);
	exit(1);			
}
void CSHM::trace(string msg)
{
#ifdef _debug
	cout << msg.c_str() << endl;
#endif
}

