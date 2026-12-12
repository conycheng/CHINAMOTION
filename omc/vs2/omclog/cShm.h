/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef __CSHM_H__

#include "shmHead.h"


class cShm  
{
public:
	cShm();
	virtual ~cShm();
	bool GetShm(long id,long& value);
	bool GetMax(long &value);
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
