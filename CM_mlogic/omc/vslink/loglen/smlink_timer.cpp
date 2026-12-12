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
#include <iostream>

#include "log.h"

int main()
{
	long 	curr_clock, prev_clock;

	prev_clock = time(0) - 30;

	for(;;)
	{
		curr_clock = time(0);

	    	if ((curr_clock - prev_clock) > 120)
		{ 
			system("check_flen");
			prev_clock = curr_clock;
		}

		sleep(3);

	}

	return 1;
}
