/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>
#include <sys/types.h>
#include <dirent.h>
#include <ctype.h>
#include <sys/types.h>
#include <signal.h>
#include <string.h>
#include <stdlib.h>

#include "log.h"

int  find_process(char *cmd);
void check_process(char *cmd);
void str_cut(char *str, int len);

main()
{ 
 	char 	temp[80];
   	FILE 	*r_ftr;

   	if((r_ftr=fopen("check_task.ini", "r"))== NULL)
      	{
		printf("No check_task.ini file\n");
		//OMCLog
	Log::log("smsomc_chack","open check_task.ini for smlink with error");	
		exit(1);
	}

   	while (fgets(temp,80,r_ftr) != NULL)
	{
		//printf(" 1 temp = %s\n", temp);

     		if (temp[strlen(temp)-1] == 0x0a)
         		temp[strlen(temp)-1] = '\0';
		
		//printf(" 2 temp = %s--\n", temp);
		str_cut(temp, strlen(temp));
		//printf(" 3 temp = %s--\n", temp);

      		switch (temp[0])
      		{	 
		case 'T': 
            		check_process(&temp[2]);
			break;

        	case 'Q': 
			break;

        	default:  
			continue; 
      	}   
    }
   fclose(r_ftr);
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
	
	//printf(" cmd = %s!\n", cmd);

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
				//for(i=0; i<80; i++)
				//	if( line[i]==0 )
				//	{
				//		line[i] = ' ';
				//		i = 80;
				//	}	
				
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


void check_process(char *cmd)
{ 
  	int 	job_no;
	char 	tmp[256];
	
	job_no = 0;
	
	//printf(" cmd = %s!\n", cmd);

	job_no = find_process(cmd);
	
	//printf(" %s = %d--\n", cmd, job_no);

	if (job_no==0)
   	{ 
		sprintf(tmp,"nohup %s 1>/dev/null 2>/dev/null &", cmd);
     		printf(" **start :%s\n", tmp);
//	OMCLog::initialize();
//	OMCLog::log(E_ERROR,"smlink进程已经停止，现在正在重新启动接口!");
		Log::log("smsomc_task","smsomc进程已经停止，现在正在启动！");
     		system(tmp);
   	}

}

void str_cut(char *str, int len)
{ 
	int i;

  	for (i=len-1; i>=0; i--)
	{
    	if (str[i] == ' ' || str[i] == '\0')
	       	str[i] = 0;
		else
			break;
	}

}
/* End */

