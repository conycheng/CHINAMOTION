/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>
#include <time.h>
#include <stdlib.h>

#include "../omclog/cShm.h"
#include <iostream>
#include "../omclog/omclog.h"

int main()
{
	long 	curr_clock, prev_clock;

	prev_clock = time(0) - 30;

	long pvalue[HEARTMAX];
	long cvalue[HEARTMAX];
	for(int j = 0; j < HEARTMAX;j++)
	{
		pvalue [j] = 0;
		pvalue [j] = 0;
	}

	cShm shm;

	cout << "Started!" << endl;
    
    	OMCLog::initialize();

	for(;;)
	{
		curr_clock = time(0);

	    	if ((curr_clock - prev_clock) > 60)
		{ 
			system("check_task");
			prev_clock = curr_clock;
		}
		
		if((curr_clock - prev_clock ) > 120)
		{
 			long sum;
 			if(!shm.GetMax(sum))
 				return -1;

 			for(int i = 0;i < sum;i++)
 			{
 				shm.GetShm(i,cvalue[i]);
				if(pvalue[i] == cvalue[i])
				{
			//		system("killall -9 smlink");
			//		system("");
			OMCLog::log(E_FATAL,"smlink心跳停止，需要重启接口!");
				}
				pvalue[i] = cvalue[i];
			}
		}

		sleep(3);

	}

	return 1;
}
