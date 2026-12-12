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
#include <unistd.h>
#include <iostream>
#include "log.h"

int main()
{
	long 	curr_clock, prev_clock;

	prev_clock = time(0) - 30;


	cout << "Started!" << endl;

	for(;;)
	{
		curr_clock = time(0);

	    	if ((curr_clock - prev_clock) > 60)
		{ 
			system("smsomc_task");
			prev_clock = curr_clock;
		}
	
		//检查是否文件超过1000个，需要暂时保存	
		if((curr_clock - prev_clock ) > 120)
		{
			system("smsomc_files");
 			long sum;
		//	OMCLog::log(E_FATAL,"smlink心跳停止，需要重启接口!");
		}

		sleep(3);

	}

	return 1;
}
