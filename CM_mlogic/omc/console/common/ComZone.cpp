/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// SHM_RUNTIME.cpp: implementation of the SHM_RUNTIME class.
//
//////////////////////////////////////////////////////////////////////
#include "ComZone.h"
//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////
#define ERR ((LPCOMZONE) -1) 

CComZone::CComZone()
{
}

CComZone::~CComZone()
{
}


#define _debug
#undef _debug
void CComZone::trace(string msg)
{
#ifdef _debug
	cout << msg.c_str() << endl;
#endif
}
void CComZone::PrintError(char *mess) 
{ 
	perror(mess); 
	exit(1); 
} 

bool CComZone::GetMem(int keyid) 
{ 
	if(!GetSem(keyid))
		return false;

	key_t MyKey = (key_t)(SHMKEY + keyid);
	//alloc Share Memory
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

			trace("+Ok,the shm was created");
			if((zone = (LPCOMZONE)(shmat(shmid,0,0))) == ERR) 
			{
				PrintError("shmat"); 
				return false;
			}
			return true;
		} 
	}
	return false;
} 

bool CComZone::GetSem(int i) 
{ 
	key_t semkey = SEMKEY + i;

	if((semid = semget(semkey,1,PERMS|IFLAGS)) < 0) //max
	{ 
		if(errno == EEXIST) 
		{ 
			semid=semget(semkey,1,PERMS|IPC_CREAT); //
			if( semid <0) 
			{
				PrintError("semget"); 
				return false;
			}
			else
			{
                                trace("+create semphore ok!"); 
				return true;
			}
		} 
		else 
		{
			PrintError("semget"); 
			return false;
		}
	} 
	if(semctl(semid,0,SETVAL,1) < 0) 
	{
		PrintError("semctl"); 
		return false;
	}
	return true;
} 


bool CComZone::Remove_s(int index) 
{ 
	if(!GetMem(index))
	{
		return false;
	}
//	if(shmctl(shmid,IPC_RMID,NULL) < 0) 
//		PrintError("shmctl"); 
	if(semctl(semid,IPC_RMID,NULL) < 0) 
	{
		return false;
		PrintError("semctl"); 
	}
	return true;
} 

/* 服务号码 ，可以是系统的唯一识别：
	例如一个Service 可能对应一个唯一的
	service id 
*/
bool CComZone::ReadServiceInfo(long i,COMZONE& comZone)
{
	if(!GetMem(i))
			return false;

	Lock(i);
	if(zone->useflag == true)
	{
		memcpy((void*)&comZone,(void*)zone,sizeof(COMZONE));
		Unlock(i);
		return true;
	}
	Unlock(i);
	return false;
}


bool CComZone::WriteServiceInfo(long i,COMZONE comZone)
{
	if(!GetMem(i))
		return false;

	Lock(i);
	if(zone->useflag == true)
	{
		memcpy((void*)zone,(void*)&comZone,sizeof(COMZONE));
		Unlock(i);//test
		return true;
	}
	Unlock(i);
	return false;
}

void CComZone::Lock(int i)
{

#ifdef _debug
	cout << "lock " << i << endl;
#endif

	semop(semid,&p,1); 
}

void CComZone::Unlock(int i)
{

#ifdef _debug
	cout << "unlock " << i << endl;
#endif

	semop(semid,&v,1); 
}
