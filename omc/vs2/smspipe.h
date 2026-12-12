/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SMSPIPE_H

#define _SMSPIPE_H

#include <unistd.h>
#include<sys/socket.h>
#include<netinet/in.h>
#include<arpa/inet.h>
#include<netdb.h>
#include<string.h>
#include <sys/time.h>
#include <sys/types.h>
//#include <unistd.h>


/*************************************************

  管道操作类。SM-Runtime收发短信是通过PIPE实现的

  对于一个Runtime而言，只有一个SmsPipe。所以采用

  SingleTone设计模式.

**************************************************/

class CSmsPipe{

public:

   CSmsPipe();

   virtual ~CSmsPipe();

   bool  Open(); 

public: 

   static CSmsPipe * getSmsPipe(){ return &m_SmsPipe; }

   

   static CSmsPipe m_SmsPipe;

   

public:

   int  SendMsg(char  *pdata, int length);

   int  RecvMsg(char  *pdata, int length);

   int ReadLen(char* pdata);
   

public:

		int  m_fdIN;

   int  m_fdOUT;   

};





#endif

