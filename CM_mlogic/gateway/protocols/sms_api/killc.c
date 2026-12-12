/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <sys/types.h>
#include <signal.h>
#include <errno.h>
#include <string.h>

main(int argc, char **argv)
{
	int		res;
	pid_t	pid;
	
	if( argc!=2 )
	{
		printf("\n");
		printf(" 	format : %s process_pid \n", argv[0]);
		printf("\n");
		exit(1);
	}

	pid = 0-atoi(argv[1]);

	res = kill(pid, 15);

	printf(" kill res = %d--\n", res);
	
	printf(" result : [%d] = %s!\n", errno, strerror(errno));
		
}
