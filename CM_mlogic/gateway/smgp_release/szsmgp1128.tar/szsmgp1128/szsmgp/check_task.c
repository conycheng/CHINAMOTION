/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>

void check_job(char *str)
{ 
	char 	tmp[256];
  	FILE 	*w_ftr;
  	int 	job_no;

  	sprintf(tmp,"grep \"%s\"  check_task.ps > check_task.out", str);
  	system(tmp);

  	if ((w_ftr=fopen("check_task.out", "r"))== NULL)
   	{ 
		printf("open check_task.out error\n");
     	return;
   	}
  	job_no=0;

  	while (fgets(tmp,256,w_ftr) != NULL)
   	{ 
		if (strlen(tmp)>10);
			job_no++;
        tmp[6]='\0';
	}

  	
	if (job_no==0)
   	{ 
		sprintf(tmp,"nohup %s 1>/dev/null 2>/dev/null &",str);
     	printf("Start :%s\n", tmp);
     	system(tmp);
   	}
	
  	fclose(w_ftr);
  	return;
}

main(int argv, char **argu)
{ 
 	char temp[80];
   	FILE *r_ftr;


   	if( argv<1 )
      	exit(1);

   	if((r_ftr=fopen("check_task.ini", "r"))== NULL)
      	exit(1);

   	while (fgets(temp,80,r_ftr) != NULL)
	{
		//printf(" temp = %s\n", temp);
     	if (temp[strlen(temp)-1] == 0x0a)
         	temp[strlen(temp)-1] = '\0';

      	//system("ps -e | grep -v vi | grep -v pico > check_task.ps");
      	//system("ps -e a > check_task.ps");
      	system("ps -ef|cut -c10- > check_task.ps");
		
      	switch (temp[0])
      	{ 
			case 'T': 
            	check_job(&temp[2]);
				break;

        	case 'Q': 
				break;

        	default:  
				continue; 
      	}   
    }
   	fclose(r_ftr);

	unlink("check_task.ps");
	unlink("check_task.out");

}

/* End */

