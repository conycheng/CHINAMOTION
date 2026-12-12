/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "cShm.h"


void main()
{
	long sum;
	if(!GetMax(sum))
		return;
	for(int i = 0;i < sum;i++)
	{
		GetShm(i,value);
	}
}


