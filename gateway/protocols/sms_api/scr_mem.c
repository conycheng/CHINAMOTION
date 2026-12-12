/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>
#include <sys/types.h>
#include <sys/ipc.h>
#include <sys/shm.h>
#define SCR_MEM_KEY ((key_t) 95800127)
#define ONE_SCR_SIZE 1920
#define MAX_SCR_SIZE 38400
void put_scr_mem(), init_scr_mem(); 
char *get_scr_mem();
static char *scr_mem_ptr, *ret_scr_mem;;

int open_scr_mem(char shr_mem_char)
 { int shmid, flag;

   flag = 0;
   scr_mem_ptr = NULL;

   if ((shmid = shmget(SCR_MEM_KEY, MAX_SCR_SIZE, 0)) < 0) 
     { if ((shmid = shmget(SCR_MEM_KEY, MAX_SCR_SIZE, 0666 | IPC_CREAT)) < 0) 
         { perror("Can't get share memory!");
           return(-1);
         }
       else
         flag = 1;
     }
   if ((scr_mem_ptr = shmat(shmid, 0,0)) == NULL)
    { perror("Can't attached share memory!\n");
      return(-2);
    };
   switch (shr_mem_char)
   {   case '1': scr_mem_ptr = scr_mem_ptr + ONE_SCR_SIZE;
                 break;
       case '2': scr_mem_ptr = scr_mem_ptr + 2*ONE_SCR_SIZE;
                 break;
       case '3': scr_mem_ptr = scr_mem_ptr + 3*ONE_SCR_SIZE;
                 break;
       case '4': scr_mem_ptr = scr_mem_ptr + 4*ONE_SCR_SIZE;
                 break;
       case '5': scr_mem_ptr = scr_mem_ptr + 5*ONE_SCR_SIZE;
                 break;
       case '6': scr_mem_ptr = scr_mem_ptr + 6*ONE_SCR_SIZE;
                 break;
       case '7': scr_mem_ptr = scr_mem_ptr + 7*ONE_SCR_SIZE;
                 break;
       case '8': scr_mem_ptr = scr_mem_ptr + 8*ONE_SCR_SIZE;
                 break;
       case '9': scr_mem_ptr = scr_mem_ptr + 9*ONE_SCR_SIZE;
                 break;
       case 'A':
       case 'a': scr_mem_ptr = scr_mem_ptr + 10*ONE_SCR_SIZE;
                 break;
       case 'B':
       case 'b': scr_mem_ptr = scr_mem_ptr + 11*ONE_SCR_SIZE;
                 break;
       case 'C':
       case 'c': scr_mem_ptr = scr_mem_ptr + 12*ONE_SCR_SIZE;
                 break;
       case 'D':
       case 'd': scr_mem_ptr = scr_mem_ptr + 13*ONE_SCR_SIZE;
                 break;
       case 'E':
       case 'e': scr_mem_ptr = scr_mem_ptr + 14*ONE_SCR_SIZE;
                 break;
       case 'F':
       case 'f': scr_mem_ptr = scr_mem_ptr + 15*ONE_SCR_SIZE;
                 break;
       case 'G':
       case 'g': scr_mem_ptr = scr_mem_ptr + 16*ONE_SCR_SIZE;
                 break;
       case 'H':
       case 'h': scr_mem_ptr = scr_mem_ptr + 17*ONE_SCR_SIZE;
                 break;
       case 'I':
       case 'i': scr_mem_ptr = scr_mem_ptr + 18*ONE_SCR_SIZE;
                 break;
   }
   if (flag)
      memset(scr_mem_ptr, ' ', MAX_SCR_SIZE);
   return(0);
 }
                      
void put_scr_mem(int row, int col, char *put_msg)
 {  int max_num,i; 
    if (row < 0 || row > 23 || col < 0 || col > 79) 
       return;
    max_num = 79 - col;
    if (strlen(put_msg) < max_num)
        max_num = strlen(put_msg);
    for (i=0; i<max_num; i++)
      { if ((unsigned char)put_msg[i] > 26)
           scr_mem_ptr[(row*80)+col+i] = put_msg[i];
        else
           scr_mem_ptr[(row*80)+col+i] = '^';
      }
/*  memcpy(scr_mem_ptr+(row*80)+col, put_msg, max_num);  */
    return; 
 }

void put_scr_mem_l(int row, int col, char *put_msg, int len)
 {  int max_num,i; 
    if (row < 0 || row > 23 || col < 0 || col > 79) 
       return;
    max_num = 79 - col;
    if (len < max_num)
        max_num = len;
    for (i=0; i<max_num; i++)
      { if ((unsigned char)put_msg[i] > 26)
           scr_mem_ptr[(row*80)+col+i] = put_msg[i];
        else
           scr_mem_ptr[(row*80)+col+i] = '^';
      }
    return; 
 }

char *get_scr_mem(int row)
 { if (row <0 || row > 23)
      return(scr_mem_ptr);
      ret_scr_mem = (char *) (scr_mem_ptr + (row*80));
      ret_scr_mem[79] = 0x0;
   return(ret_scr_mem);
 }
   
void init_scr_mem(int s_row, int e_row)
 { int i;
   if (s_row<0 || e_row>23 || s_row > e_row)
      return;
   for (i=s_row; i<=1; i++)
     { memset(scr_mem_ptr+(s_row*80), ' ', (e_row-s_row+1)*80);
       *(scr_mem_ptr+(s_row*80)+79) = 0x0;
     }
   return;
 }

