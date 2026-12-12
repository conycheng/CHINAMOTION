/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "SHMConsole.h"
#define ERR ((struct databuf *) -1) 

CSHMConsole::CSHMConsole()
{

}
CSHMConsole::~CSHMConsole()
{
}

#define _debug
#undef _debug
void CSHMConsole::trace(string msg)
{
#ifdef _debug
	cout << msg.c_str() << endl;
#endif
}

void CSHMConsole::PrintError(char *mess) 
{ 
	perror(mess); 
	exit(1); 
} 
bool CSHMConsole::FreeMem(void *addr)
{
     if(addr == 0)
         return false;
     shmdt((void*)addr);
     return true;
}

bool CSHMConsole::GetMem(long keyid) 
{ 
	key_t MyKey = (key_t)(SHMKEY + keyid);
	if(!GetSem(keyid))
		return false;

	if((shmid =shmget(MyKey,MEM_SIZE,PERMS|IFLAGS)) < 0) 
	{ 
		if( errno == EEXIST) 
		{ 
			shmid=shmget(MyKey,MEM_SIZE,PERMS|IPC_CREAT); 
			if(shmid <0) 
			{
				cout << "user " << keyid <<  endl;
				PrintError("shmget"); 
				return false;
			}
			trace(" 获得 shm ");
			if((zone = (LPCOMZONE)(shmat(shmid,0,0))) == ERR) 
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

		if((zone = (LPCOMZONE)(shmat(shmid,0,0))) == ERR) 
		{
			PrintError("shmat"); 
			return false;
		}
		
		zone->useflag = false;
		return true;
	}
	return false;
} 

bool CSHMConsole::GetSem(long  i) 
{ 
	key_t semkey = SEMKEY + i;
	if((semid = semget(semkey,1,PERMS|IFLAGS)) < 0) //SERVICE_MAX
	{ 
		if(errno == EEXIST) 
		{ 
			semid=semget(semkey,1,PERMS|IPC_CREAT); 
			if( semid <0) 
			{
				PrintError("semget"); 
				return false;
			}
			else
			{
				return true;
			}
		} 
		else 
		{
			PrintError("semget"); 
			return false;
		}
	} 
	if(semctl(semid,0,SETVAL,1) < 0) //
	{
		PrintError("semctl"); 
		return false;
	}

//	cout << "sem " <<endl;
	return true;
} 

bool CSHMConsole::Remove_s(string xmlName) 
{ 
	for(int index = 0;index < MAX_SERVICE_COUNTS ;index ++)
	{
		if(!GetMem(index))
		{
			return false;
		}
//	if(shmctl(shmid,IPC_RMID,NULL) < 0) 
//		PrintError("shmctl"); 

		if(zone->useflag == true)
		{
			string ff = zone->sXMLFName;
			if(ff == xmlName)
			{
				zone->useflag = false;

				if(semctl(semid,IPC_RMID,NULL) < 0) 
				{
					return false;
					PrintError("semctl"); 
				}
                                FreeMem(zone); //curber add.	
				return true;
			}
		}
	}

        FreeMem(zone); //curber add.	
	return false;
} 

bool CSHMConsole::LoadXMLService(string xmlName)
{
	if(xmlName.length() > COM_XMLFNAME_LEN - 1)
	{
		cout << "脚本名字长度>" << COM_XMLFNAME_LEN -1 << endl;
		return false;
	}
	for(int i = 0;i < MAX_SERVICE_COUNTS;i++)
	{
		if(!GetMem(i))
			return false;
		if(zone->useflag == true)
		{
			string ff1 = zone->sXMLFName;
			if(ff1 == xmlName)
			{
                                FreeMem(zone); //curber add.	
				return false;//已经重复
			}
		}
                FreeMem(zone); //curber add.	
	}
	
	for(int i = 0;i < MAX_SERVICE_COUNTS;i++)
	{
		if(!GetMem(i))
			return false;
//		Lock(i);
		if(zone->useflag == false)
		{
			Lock(i);
			char b[20];
			memset(b,0,20);
			sprintf(b,"%06d",i);
			memset(zone->sServiceName,0,sizeof(zone[i].sServiceName));
			memcpy(zone->sServiceName,b,strlen(b));
			memset(zone->sXMLFName,0,sizeof(zone[i].sXMLFName));
			memcpy(zone->sXMLFName,xmlName.c_str(),xmlName.length());
			zone->useflag = true;
			zone->tmsHandled = 0;
			zone->tmsRejTimeover = 0;
			zone->tmsRejOther = 0;
			zone->timeServiceStart = 0;
			zone->heartbeat = 0;
			zone->state = 0;
			memset(zone->sCmd,0,sizeof(zone->sCmd));
			memcpy(zone->sCmd,"load",sizeof("load"));
			memset(zone->sParams,0,sizeof(zone->sParams));
			memcpy(zone->sParams,zone->sXMLFName,sizeof(zone->sXMLFName));
			zone->iFlag = C_COMMAND;
			Unlock(i);
                        FreeMem(zone); //curber add.
			return true;
		}
//		Unlock(i);
                FreeMem(zone); //curber add.
	}
	return false;
}
#define _DEBUG

bool CSHMConsole::UnloadXMLService(string xmlName)
{
	char name[COM_XMLFNAME_LEN + 1];

	for(int i = 0;i < MAX_SERVICE_COUNTS;i++)
	{
		GetMem(i);
//		Lock(i);
		
		if(zone->useflag == true)
		{
//			Lock(i);
			memset(name,0,COM_XMLFNAME_LEN + 1);
			memcpy(name,zone->sXMLFName,COM_XMLFNAME_LEN);
			string ff = name;//zone->sXMLFName;
//			cout << "通信区文件名字为: " << xmlName << endl;
//			cout << "要写在的" << zone->sXMLFName << endl;
				
			
			if(ff == xmlName)
			{
			//	cout << "UnloadXMLService开始枷锁" << endl;
				Lock(i);
			//	cout << "UnloadXMLService成功枷锁" << endl;

				zone->iFlag = C_COMMAND;
				zone->useflag = true;
				zone->state = 0;
				memset(zone->sCmd,0,sizeof(zone->sCmd));
				memcpy(zone->sCmd,"unload",sizeof("unload"));
				memset(zone->sParams,0,sizeof(zone->sParams));
				memcpy(zone->sParams,
				name,//zone->sXMLFName,
				sizeof(zone->sXMLFName));

			//	cout << "UnloadXMLService开始解锁" << endl;
				Unlock(i);
			//	cout << "UnloadXMLService成功解锁" << endl;

			//	cout << "已经接所" << endl;
			//	cout << " use  " << zone->useflag << endl;
			//	cout << " cmd " << zone->sCmd << endl;
			//	cout << "iFlag " << zone->iFlag << endl;

                                FreeMem(zone); //curber add.
				return true;
			}
//			Unlock(i);
		}
//		Unlock(i);	
                FreeMem(zone); //curber add.
	}
	return false;
}

bool CSHMConsole::ListServices(ServiceMap& services)
{
	services.clear();
	
	for(int i = 0;i< MAX_SERVICE_COUNTS;i++)
	{
		GetMem(i);
//		Lock(i);
		if(zone->useflag == true)
		{
			ServiceClass * ps = new ServiceClass;
			memcpy((void*)&ps->m_nCOmZone,(void*)zone,sizeof(COMZONE));
			services.insert(make_pair(i,ps));
		}
//		Unlock(i);
                FreeMem(zone); //curber add.
	}
	
	return true;
}

bool CSHMConsole::CertainServiceInfo(string xmlName,COMZONE& comZone)
{
	
	for(int i = 0;i< MAX_SERVICE_COUNTS;i++)
	{
		if(!GetMem(i))
			return false;
//		Lock(i);
		if(zone->useflag == true)
		{
			string pp = zone->sXMLFName;
			if(pp == xmlName)
			{
				memcpy((void*)&comZone,(void*)zone,sizeof(COMZONE));
//				Unlock(i);
                                FreeMem(zone); //curber add.
				return true;
			}
		}
//		Unlock(i);
                FreeMem(zone); //curber add.
	}
	return false;
}

void CSHMConsole::Lock(int index)
{
	//to be modified
#ifdef _debug
	cout << "Debug:lock sem = " << index << endl;
#endif

	semop(semid,&p,1); 
}

void CSHMConsole::Unlock(int index)
{
	//to be modified
#ifdef _debug	
	cout << "Debug:unlock sem = " << index <<endl;
#endif

	semop(semid,&v,1); 
}

bool CSHMConsole::GetCmdResult(string xmlName,CmdFlag& result)
{
	//cout << "Read Result " << endl;
	for(int i = 0;i< MAX_SERVICE_COUNTS;i++)
	{
		if(!GetMem(i))
			return false;
//		Lock(i);
		if(zone->useflag == true)
		{
			string pp = zone->sXMLFName;
	//		cout << "o:" << pp << " n:" << xmlName << endl;
			if(pp == xmlName)
			{
				
				result = zone->iFlag;
//				Unlock(i); 
                                FreeMem(zone); //curber add.
				//cout << result ;
				return true;
			}
		}
//		Unlock(i);
                FreeMem(zone); //curber add.
	}
	return false;

}
bool CSHMConsole::Empty(string xmlName)
{
	for(int i = 0;i< MAX_SERVICE_COUNTS;i++)
	{
		if(!GetMem(i))
			return false;
		string pp = zone->sXMLFName;
		if(pp == xmlName)
		{
			Lock(i);
			memset(zone,0,sizeof(COMZONE));
			zone->useflag = false;
			Unlock(i);
                        FreeMem(zone); //curber add.
			return true;
		}
                FreeMem(zone); //curber add.
	}
	return false;
}
bool CSHMConsole::RestoreInfo(string xmlName,bool bflag)
{
	for(int i = 0;i< MAX_SERVICE_COUNTS;i++)
	{
		if(!GetMem(i))
			return false;
		string pp = zone->sXMLFName;
		if(pp == xmlName)
		{
		//	cout << "恢复标志枷锁" << endl;
			Lock(i);
		//	cout << "恢复标志枷锁成功" << endl;

			zone->useflag = bflag;

		//	cout << "开始接所恢复" << endl;
			Unlock(i);
		//	cout << "接所恢复成功" << endl;

                        FreeMem(zone); //curber add.
			return true;
		}
                FreeMem(zone); //curber add.
	}
	return false;
}
bool CSHMConsole::enforceClear(string xmlName)
{
	for(int i = 0;i< MAX_SERVICE_COUNTS;i++)
	{
		if(!GetMem(i))
			return false;

		string pp = zone->sXMLFName;
                if(pp == ""){
                    FreeMem(zone); //curber add.
		    continue;
                }
                //===============================================================
                //curber add follow lines for delete all servie with param '*.svc'
                if(xmlName == "*.svc")
		{
			Lock(i);
			zone->useflag = false;
			zone->iFlag = C_INIT;
			memset(zone->sCmd,0,sizeof(zone->sCmd));
			memset(zone->sParams,0,sizeof(zone->sParams));
			memset(zone->sXMLFName,0,sizeof(zone->sXMLFName));
			Unlock(i);
			if(semctl(semid,IPC_RMID,NULL) < 0){ 
                               FreeMem(zone); //curber add.
                               cout << "\t" << i << ":系统强制删除服务[" << pp << "]失败" <<endl;
			       continue;
                        }
                        FreeMem(zone); //curber add.
                        cout << "\t" << i <<":系统强制删除服务[" << pp << "]成功" <<endl;
                        continue;
                } else
                //add end.
                //===============================================================
		if(pp == xmlName)
		{
			Lock(i);
			zone->useflag = false;
			zone->iFlag = C_INIT;
			memset(zone->sCmd,0,sizeof(zone->sCmd));
			memset(zone->sParams,0,sizeof(zone->sParams));
			memset(zone->sXMLFName,0,sizeof(zone->sXMLFName));
			Unlock(i);
			if(semctl(semid,IPC_RMID,NULL) < 0){ 
                               FreeMem(zone); //curber add.
			       return false;
                        }
		}else{
                        FreeMem(zone); //curber add.
                        return false;
                }

                FreeMem(zone); //curber add.
	}
	return true;
}
