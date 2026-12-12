/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef MSGS_H__
#define MSGS_H__


typedef unsigned long	UInt;
typedef unsigned short	UShort;
typedef char		Octet;
typedef char		Char;
typedef char*		pOctets;
typedef char*		pChars;

const UInt SMSubmit             = 1;
const UInt SMSubmitAck          = 2;
const UInt SMSubmitResp         = 3;
const UInt SMSubmitRespAck      = 4;
const UInt SMSubmitRecp         = 5;
const UInt SMSubmitRecpAck      = 6;
const UInt SMDeliver            = 7;
const UInt SMDeliverAck         = 8;

#ifdef __cplusplus
extern "C"{
#endif

int get_mt_message(		char* RecvBuf,
				   int RecvLen,
				   int smc_id, 
	char *sta_list, 
	int try_time, 
	int *seq_no, 
	int *block_total,	
	int *block_no, 
	char *src, 
	char *dest, 
	char *service_id,
	int *delivery, 
	int *msglen, 
	char *msg, 
	int *ifencode, 
	char *feetype,
        char *feecode,
        int *feeusrtype,
        int *datatype,
        int *datacode);

int set_mo_message(
				   char* SrcId,
				   char* DestId,
				   char* Msg,
				   char* buffer);

#ifdef __cplusplus
}
#endif


#endif
