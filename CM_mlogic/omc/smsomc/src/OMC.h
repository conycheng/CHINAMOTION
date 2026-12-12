/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef __OMC_H__
#define __OMC_H__

#include "common.h"

typedef	void	*(*exec_t)(void *);
         
class OMCRun
{
public:
	OMCRun();
	virtual ~OMCRun();

public:
	bool Create(exec_t start_routine,void* arg)
	{
		if(pthread_create(&pt,NULL,start_routine,arg) > 0)
			return true;
		else
			return false;
	}

	bool Join()
	{
		if(pthread_join(pt,0))
			return true;
		else 
			return false;
	}

private:
	pthread_t pt;
};

#endif 
