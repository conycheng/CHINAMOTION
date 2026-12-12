/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*
 * pidof: return the process ids of a named process.
 *
 * This code was written by orc@pell.chi.il.us (david parsons)
 * and released into the public domain on April 29, 1999.
 */
#include <stdio.h>
#include <sys/types.h>
#include <dirent.h>
#include <ctype.h>
/* kill  */
#include <sys/types.h>
#include <signal.h>

int find_process(char *cmd);

main(int argc, char **argv)
{
	int	res;
	char	comm[128];

	if( argc!=3 )
		exit(1);
	else
		sprintf(comm, "%s %s", argv[1], argv[2]);

	res = find_process(comm);

	printf(" res = %d\n", res);
	
    exit(0);
} 


int find_process(char *cmd)
{
	int		i, res;
    FILE 	*f;
    DIR 	*d;
    char 	*p;
    struct dirent *de;
    char 	line[200];

	res = 0;

    if ((d = opendir("/proc")) == 0) 
	{
		fprintf(stderr, "could not open /proc -- is it mounted?\n");
		return -1;
    }

    while ((de = readdir(d)) != 0) 
	{
		if (de->d_name[0] == 0)		/* zero-length filename? huh? */
	    	continue;

		/* check to see if this is a process file (name is process id) */
		
		for (p = de->d_name; *p; ++p)
	    	if (!isdigit(*p))
				break;
		
		if (*p != 0)
	    	continue;

		/* if it's a process file, pick the name of the process out
	 	 * of the status record.
	 	 */

		sprintf(line, "/proc/%s/cmdline", de->d_name);

		if ((f = fopen(line, "r")) != 0) 
		{
			memset(line, 0, sizeof(line));

	    	while (fgets(line, sizeof(line), f) != 0) 
			{
				for(i=0; i<80; i++)
					if( line[i]==0 )
					{
						line[i] = ' ';
						i = 80;
					}	
				
				//printf(" line = %s!\n", line);

				if (strcmp(line, cmd)==0)
				{
					//printf(" ---%s %s\n", de->d_name, cmd);
					res++;
				}
	    	}
	    
			fclose(f);
		}
	}
	
    closedir(d);
	
	return res;
}
