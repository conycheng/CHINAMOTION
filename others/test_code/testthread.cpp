/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>

#include <stdlib.h>
#include <pthread.h>

void* func1(void* p)
{
   while(1){
      printf("this is fun1!\n");
      usleep(10000);   	
   }		  
}


void* func2(void* p)
{
   while(1){
      printf("this is fun2!\n");
      usleep(10000);
   }
   return;
}

void main()
{
   pthread_t m_thd1, m_thd2;
   pthread_attr_t m_thattr;

   if(0 != pthread_attr_init(&m_thattr)){
         return false;  
    }
    
    /*    
    if(0 != pthread_attr_setdetachstate(&m_thattr,PTHREAD_CREATE_DETACHED)){
         SMPLOG("不能设置线程属性");
         return false;
    }

    if(0 != pthread_attr_setscope(&m_thattr,PTHREAD_SCOPE_SYSTEM)){
         SMPLOG("不能设置线程属性");
         return false;
    } */    
                                 
    pthread_create(&m_thd1, &m_thattr, func1, 0);   
    
    pthread_create(&m_thd2, &m_thattr, func2, 0);   
    
    pthread_join(m_thd1,0);
    pthread_join(m_thd2,0);
   
}