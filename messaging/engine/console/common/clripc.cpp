/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
//#include "ComZoneBase.h"
#include "SHMConsole.h"

#include<string>

int main(int argc,char* argv[])
{
	if(argc != 2)
	{
		cout << "Usage: clripc [service number]" << endl;
		return -1;
	}
	int all = atoi((char*)argv[1]);

	if(all > 1000)
		return -1;

	int keyid = 0,shmid,semid;

	LPCOMZONE zone;
	for(keyid=0;keyid<all;keyid++)
	{
		key_t MyKey = (key_t)(SHMKEY + keyid);

		if((shmid=shmget(MyKey,MEM_SIZE,PERMS|IPC_CREAT)) < 0)
		{ 		
			if( errno == EEXIST) 		
			{
				continue;
			} 	
		}
		
		if((zone = (LPCOMZONE)(shmat(shmid,0,0))) == (LPCOMZONE)-1) 
		{
			continue;
		}

		shmctl(shmid,IPC_RMID,(void*)zone);
		shmdt((void*)zone);
		cout << "deleted shmid = " << shmid << endl; 
	}

       	for(keyid=0;keyid<all;keyid++)
 	{
         	key_t MyKey = (key_t)(SEMKEY + keyid);

                if((semid =semget(MyKey,1,PERMS|IPC_CREAT)) < 0)
                { 
      			continue;
  		}
		cout << "deleted semid= " << semid << endl;
         	semctl(semid,0,IPC_RMID,0);
	}

}

