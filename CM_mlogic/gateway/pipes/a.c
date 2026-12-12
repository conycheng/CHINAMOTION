/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "smspipe.h"
#include <string.h>
#include <stdio.h>

main()
{
	pipe_mo_open();
	while(1)
	{
		pipe_mo_send("111",3);
		if(getchar() == 'a')
			break;
	}
	pipe_mo_close();
}
