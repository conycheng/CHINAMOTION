/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "ComZoneBase.h"

#define PERMS 0666



class ServiceClass
{
public:
	COMZONE m_nCOmZone;
	ServiceClass(){};
	~ServiceClass(){};
};

typedef std::map<int,ServiceClass*>ServiceMap;

class CSHMConsole : public CComZoneBase
{
public:
	CSHMConsole();
	virtual ~CSHMConsole();

private:
	void Unlock(int index);
	void Lock(int index);
public:
	/* get info of a certain xml service */
	bool CertainServiceInfo(string xmlName,COMZONE& comZone);

	/* list all the services */
	bool ListServices(ServiceMap &services);
	
	/* unload a certain service */
	bool UnloadXMLService(string xmlName);

	/* mount a xml service */
	bool LoadXMLService(string xmlName);

	bool GetCmdResult(string xmlName,CmdFlag& result);
	
	bool RestoreInfo(string xmlName,bool bflag);
	bool Empty(string xmlName);

public:
	bool Remove_s(string xmlName);//
public:
	bool enforceClear(string xmlName);

private:
	bool GetMem(long keyid); 
        bool FreeMem(void *addr);
private:
	void PrintError(char *mess);
	bool GetSem(long semkey_off);
	void trace(string msg);
private:
	int semid,shmid;
	LPCOMZONE zone;
};
