/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef __COMMON_H__
#define __COMMON_H__
#include<map>
#include<string>
#include<pthread.h>
#include "common/SMGMsgTypeDef.h"
#include "common/SMGAttrDef.h"
#define BUFLEN 1024 * 8

typedef struct tagQueBuf
{
	int trytimes;
	bool bDone;
	char Data[BUFLEN];
	long lDataLen;
}QUEBUF;

typedef std::map<long,QUEBUF*>QBUFFER;

#define _debug
//#undef _debug
#define _log
#undef _log
extern pthread_mutex_t g_lock ;
extern string sig ;

const UInt SMQueryLink		= 127;
const UInt SMQueryLinkAck		= 128;

extern long rTime;
extern long tcpid;

#define TMAX 10

typedef struct
{
	string name;
	string value;
	string filter;
}ATTR;

typedef map<long,ATTR> MapAttr;

extern MapAttr mapAttr[TMAX*2];
extern long links;

typedef struct
{
	string hostname;
	string port;
	string status;
	string flag;
}Parm;

extern Parm LINKS[TMAX*2];
typedef struct
{
	int id;
}param;

extern long co_shm;

#endif
