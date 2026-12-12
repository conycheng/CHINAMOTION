/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef __SSHM_H__

#include "shmHead.h"


class sShm  
{
public:
	sShm();
	virtual ~sShm();
	bool SetShm(long id,long value);
	bool SetMax(long value);
	bool Empty();
private:
	void trace(string msg);
	void PrintError(char *mess);
	bool FreeMem(void *addr);
	bool GetMem(long keyid);
private:
  	LPHEARTBEAT zone;
	int shmid;
};

#endif 
