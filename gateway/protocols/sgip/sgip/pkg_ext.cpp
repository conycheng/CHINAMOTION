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
#include <pthread.h>
#include <sys/types.h>
#include <netinet/in.h>
#include <inttypes.h>
#include "pkg_ext.h"

extern pthread_mutex_t mutex_ofs_tj;

TExt::~TExt()
{
}

void TExt::Display(ostream &os)
{
	
	pthread_mutex_lock( &mutex_ofs_tj );
	os << "Ext\t";
	os << serial_no << "\t";
	os << log_type << "\t";
	os << pro_type << "\t";
	os << ip_addr << "\t";
	os << ip_port << "\t";
	os << log_name << "\t";
	os << log_passwd << endl;
	pthread_mutex_unlock( &mutex_ofs_tj );

}

void TExt::Tostring(char *s)
{
	int tmp = 0;
	short tmp2 = 0;
	int i = 0;
	int errno = 0;

	tmp = htonl(serial_no);
	memcpy(s+i,&tmp,sizeof(int));
	i+=sizeof(int);
	
	tmp2 = htons(log_type);
	memcpy(s+i,&tmp2,sizeof(short));
	i+=sizeof(short);
	
	tmp2 = htons(pro_type);
	memcpy(s+i,&tmp2,sizeof(short));
	i+=sizeof(short);
	
	tmp = htonl(ip_addr);
	memcpy(s+i,&tmp,sizeof(int));
	i+=sizeof(int);
	
	tmp2 = htons(ip_port);
	memcpy(s+i,&tmp2,sizeof(short));
	i+=sizeof(short);
	
	memcpy(s+i,log_name,16);
	i+=16;
	memcpy(s+i,log_passwd,16);
}

int TExt::Fromstring(const char *s)
{
	int tmp = 0;
	short tmp2 = 0;
	int i = 0;
	int errno = 0;

	memcpy(&tmp,s+i,sizeof(int));
	serial_no = ntohl(tmp);
	i+=sizeof(int);
	
	memcpy(&tmp2,s+i,sizeof(short));
	log_type = ntohs(tmp2);
	i+=sizeof(short);
	
	memcpy(&tmp2,s+i,sizeof(short));
	pro_type = ntohs(tmp2);
	i+=sizeof(short);
	
	memcpy(&tmp,s+i,sizeof(int));
	ip_addr = ntohl(tmp);
	i+=sizeof(int);
	
	memcpy(&tmp2,s+i,sizeof(short));
	ip_port = ntohs(tmp2);
	i+=sizeof(short);
	
	memcpy(log_name,s+i,16);
	i+=16;
	memcpy(log_passwd,s+i,16);

	return 0;
}

