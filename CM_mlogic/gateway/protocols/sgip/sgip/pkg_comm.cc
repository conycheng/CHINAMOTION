/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <iostream.h>
#include <fstream.h>
#include <string.h>
#include <stdlib.h>
#include <sys/types.h>
#include <netinet/in.h>
#include <inttypes.h>
#include "pkg_comm.h"

TBind::~TBind()	{}

void TBind::Tostring(char *s)
{
	UINT_1 tmp = 0;
	int i = 20;

	THead::Headtostring(s);
	
	tmp = log_type;
	memcpy(s+i,&tmp,sizeof(UINT_1));
	i+=sizeof(UINT_1);
	
	memcpy(s+i,log_name,USERINFO_LEN);
	i+=USERINFO_LEN;
	memcpy(s+i,log_passwd,USERINFO_LEN);
	i+=USERINFO_LEN;
	memcpy(s+i,reserve,RESERVE_LEN);
}

int TBind::Fromstring(const char *s)
{
	UINT_1 tmp = 0;
	int i = 20;
	int errno = 0;

	errno = THead::Headfromstring(s);
	if( errno != 0 )
		return errno;

	if( log_name == NULL ){
		log_name = new char[USERINFO_LEN+1];
		log_passwd = new char[USERINFO_LEN+1];
		reserve = new char[RESERVE_LEN+1];
		
		memset(log_name,0,USERINFO_LEN+1);
		memset(log_passwd,0,USERINFO_LEN+1);
		memset(reserve,0,RESERVE_LEN);
	}

	memcpy(&tmp,s+i,sizeof(UINT_1));
	log_type = tmp;
	i+=sizeof(UINT_1);
	
	memcpy(log_name,s+i,USERINFO_LEN);
	i+=USERINFO_LEN;
	memcpy(log_passwd,s+i,USERINFO_LEN);
	i+=USERINFO_LEN;
	memcpy(reserve,s+i,RESERVE_LEN);

	return 0;
}

TBindResp::~TBindResp()	{}

void TBindResp::Tostring(char *s)
{
	UINT_1 tmp = 0;
	int i = 20;

	THead::Headtostring(s);
	
	tmp = result;
	memcpy(s+i,&tmp,sizeof(UINT_1));
	i += sizeof(UINT_1);

	memcpy(s+i,reserve,RESERVE_LEN);
}

int TBindResp::Fromstring(const char *s)
{
	UINT_1 tmp = 0;
	int i = 20;
	int errno = 0;

	errno = THead::Headfromstring(s);
	if( errno != 0 )
		return errno;

	if( reserve == NULL ){
		reserve = new char[RESERVE_LEN+1];
		memset(reserve,0,RESERVE_LEN);
	}
	memcpy(&tmp,s+i,sizeof(UINT_1));
	result = tmp;
	i += sizeof(UINT_1);

	memcpy(reserve,s+i,RESERVE_LEN);

	return 0;
}

TUnbindResp::~TUnbindResp() {}

void TUnbindResp::Tostring(char *s)
{
	THead::Headtostring(s);
}

int TUnbindResp::Fromstring(const char *s)
{
	return (THead::Headfromstring(s));
}

TUnbind::~TUnbind() {}

void TUnbind::Tostring(char *s)
{
	THead::Headtostring(s);
}

int TUnbind::Fromstring(const char *s)
{
	return (THead::Headfromstring(s));
}

TExtKeepAlive::~TExtKeepAlive()
{
}


void TExtKeepAlive::Tostring(char *s)
{
	THead::Headtostring(s);
}

int TExtKeepAlive::Fromstring(const char *s)
{
	return (THead::Headfromstring(s));
}
