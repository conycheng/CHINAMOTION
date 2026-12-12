/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <time.h>
#include <stdio.h>
#include <string.h>
#include <stdlib.h>
#include <sys/types.h>
#include <netinet/in.h>
#include <inttypes.h>
#include <sys/stat.h>
#include "package.h"

void THead::Headtostring(char *s)
{
	UINT_4 tmp = 0;
	int i = 0;

	tmp = htonl(msg_len);
	memcpy(s,&tmp,4);
	i+=4;

	tmp = htonl(cmd_id);
	memcpy(s+i,&tmp,4);
	i+=4;

	tmp = htonl(seq_sid);
	memcpy(s+i,&tmp,4);
	i+=4;

	tmp = htonl(seq_time);
	memcpy(s+i,&tmp,4);
	i+=4;

	tmp = htonl(seq_num);
	memcpy(s+i,&tmp,4);
}

int THead::Headfromstring(const char *s)
{
	UINT_4 tmp = 0;
	int i = 0;
	int result = 0;

	memcpy(&tmp,s,4);
	msg_len = ntohl(tmp);
	i+=4;

	memcpy(&tmp,s+i,4);
	cmd_id = ntohl(tmp);
	i+=4;

	memcpy(&tmp,s+i,4);
	seq_sid = ntohl(tmp);
	i+=4;

	memcpy(&tmp,s+i,4);
	seq_time = ntohl(tmp);
	i+=4;

	memcpy(&tmp,s+i,4);
	seq_num = ntohl(tmp);

	if( msg_len >= SGIP_MAX_LEN )
		return 1;

	switch(cmd_id){
	case SGIP_BIND:
		result =!( msg_len == BIND_LEN );
		break;
	case SGIP_BIND_RESP:
		result =!( msg_len == BIND_RESP_LEN );
		break;
	case SGIP_UNBIND:
		result =!( msg_len == UNBIND_LEN );
		break;
	case SGIP_UNBIND_RESP:
		result =!( msg_len == UNBIND_RESP_LEN );
		break;
	case SGIP_EXT_KEEP_ALIVE:
		result =!( msg_len == EXT_KEEP_ALIVE_LEN );
		break;
	case SGIP_BUSY:
		result =!( msg_len == EXT_KEEP_ALIVE_LEN );
		break;
	case SGIP_EXT_KEEP_ALIVE_RESP:
		result =!( msg_len == EXT_KEEP_ALIVE_RESP_LEN );
		break;
	case SGIP_SUBMIT:
		result =!( msg_len > SUBMIT_LEN );
		break;
	case SGIP_SUBMIT_RESP:
		result =!( msg_len == SUBMIT_RESP_LEN );
		break;
	case SGIP_DELIVER:
		result =!( msg_len > DELIVER_LEN );
		break;
	case SGIP_DELIVER_RESP:
		result =!( msg_len == DELIVER_RESP_LEN );
		break;
	case SGIP_REPORT:
		if( msg_len == REPORT_LEN+EXT_LEN || msg_len == REPORT_LEN ){
			result = 0;
		} else{
			result = 1;
		}
		break;
	case SGIP_REPORT_RESP:
		result =!( msg_len == REPORT_RESP_LEN );
		break;
	case SGIP_VFREPORT:
		if( msg_len >= VFREPORT_LEN ){
			result = 0;
		} else{
			result = 1;
		}
		break;
	case SGIP_VFREPORT_RESP:
		result =!( msg_len == VFREPORT_RESP_LEN );
		break;
	default:
		result = 1;
		break;
	}

	return result;
}

