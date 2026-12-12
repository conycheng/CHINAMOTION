/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>
#include <termio.h>
#include <termios.h>
#include <curses.h>
#include <time.h>
#include <signal.h>
#define NULL_STR "                                                                               "
char *get_time()  
 { static time_t clock;
   static struct tm *tptr;
   static char temp[80];

   time(&clock);
   tptr = localtime(&clock);
   sprintf(temp,"%02d-%02d-%02d %02d:%02d:%02d",tptr->tm_year%100,tptr->tm_mon+1,tptr->tm_mday,tptr->tm_hour, tptr->tm_min, tptr->tm_sec);
   return((char *)temp);
 }

void init_scr()    
 { initscr();                                   
   refresh();
 }

void alarm_handle()
 { static int i;
   static char *str;
   alarm(0);
   put_scr_mem(0,62,get_time());
   for (i=0; i<24; i++)
   { 
     str = (char *) get_scr_mem(i);
     str[79] = '\0';
     mvaddstr(i, 0, str);
   }
   refresh();
   alarm(1);
   return;
 }

void quit_handle()
 { mvaddstr(23, 10, "Quit Application !                                \n");
   system("stty sane");
   system("clear");
   exit(0);
 } 

main(int argv, char **argu)
 { static char new_char, init_char;
   static char *ptr;
   int i; 
   if (argv >= 2)
      init_char = argu[1][0];
   else 
      init_char = '0';
   signal(SIGINT,  quit_handle);
   signal(SIGALRM, alarm_handle);
   if (open_scr_mem(init_char) < 0)
    { printf("Connect Share-Memory Error ! \n");
      exit(1);
    }
   init_scr();
   alarm(1);
   while (1)
    { new_char = mvgetch(0,0);  
      if (new_char == 'q' || new_char == 'Q') 
          quit_handle();
      if (new_char != init_char && new_char != ERR)
       {    open_scr_mem(new_char); 
            for (i=0; i<24; i++)
               mvaddstr(i, 0, NULL_STR);
            refresh();
            init_char = new_char; 
       }           
    }
 };

