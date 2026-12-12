/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// sShm.cpp: implementation of the sShm class.
//
//////////////////////////////////////////////////////////////////////

#include "sShm.h"

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

sShm::sShm()
{

}

sShm::~sShm()
{

}

#undef _debug
void sShm::trace(string msg)
{
#ifdef _debug
	cout << msg.c_str() << endl;
#endif
}

void sShm::PrintError(char *mess) 
{ 
	perror(mess); 
	exit(1); 
} 
bool sShm::FreeMem(void *addr)
{
	if(addr == 0)
		return false;
	shmdt((void*)addr);
	return true;
}

bool sShm::GetMem(long keyid) 
{ 
	key_t MyKey = (key_t)(SHMKEY + keyid);
	
	if((shmid =shmget(MyKey,MEM_SIZE,PERMS|IFLAGS)) < 0) 
	{ 
		if( errno == EEXIST) 
		{ 
			shmid=shmget(MyKey,MEM_SIZE,PERMS|IPC_CREAT); 
			if(shmid <0) 
			{
				PrintError("shmget"); 
				return false;
			}
	
			trace(" 获得 shm ");
			
			if((zone = (LPHEARTBEAT)(shmat(shmid,0,0))) == ERR) 
			{
				PrintError("shmat"); 
				return false;
			}
			return true;
		} 
		else 
		{
			cout << " 1231231243 " << endl;
			PrintError("shmget"); 
			return false;
		}
	} 
	else
	{
		trace("首次创建 shm");

		if((zone = (LPHEARTBEAT)(shmat(shmid,0,0))) == ERR) 
		{
			PrintError("shmat"); 
			return false;
		}

		return true;
	}
	return false;
} 

bool sShm::SetMax(long value)
{
        if(value > HEARTMAX)
                return false;

        if(!GetMem(0))
                return false;

        zone->sum = value;
        FreeMem(zone); //curber add.
        return true;
}


bool sShm::SetShm(long id,long value)
{
	if(id > HEARTMAX)
		return false;

	if(!GetMem(0))
		return false;

	zone->heart[id] = value;
	FreeMem(zone); //curber add.
	return true;
}

bool sShm::Empty()
{
	if(!GetMem(0))
		return false;
	
	zone->sum = 0;
	for(int i=0;i < HEARTMAX ;i++)
		zone->heart[i] = 0;

  FreeMem(zone); //curber add.
	return true;
}
