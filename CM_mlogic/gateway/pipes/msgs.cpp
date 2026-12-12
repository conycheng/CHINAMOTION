/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "msgs.h"
#include "SMGPacket.h"

#include <string.h>
#include <netinet/in.h>
#include <stdio.h>

//int get_mt_message();
typedef struct
{
	long sequence;
	long type;
	long length;
}Head;

static unsigned int dbseq = 0;

int get_mt_message(	char* RecvBuf,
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
    int *datacode)
{
       
        int block = 0;

		CSMGPacket pkt;
        int bEncode = 0;
        memcpy(ifencode, &bEncode, sizeof(bEncode));

        dbseq++;
        if(dbseq > 9999999) dbseq = 1;        
        memcpy(seq_no,&dbseq,sizeof(dbseq));

        memcpy(block_total,&block,sizeof(block));
        memcpy(block_no,&block,sizeof(block));

		pkt.Parse(RecvBuf,RecvLen);

		ATTR_TYPE type;

		char ServiceID[64];
		int  svcidlen = sizeof(ServiceID);
		memset(ServiceID,0,sizeof(ServiceID));
		pkt.getAttribute(Attr_Service_Id,type,ServiceID,svcidlen);
		memcpy(service_id,ServiceID,svcidlen);
		
        char FeeType[10];
        int  feelen = sizeof(FeeType);
        memset(FeeType,0,sizeof(FeeType));
        pkt.getAttribute(Attr_Fee_Type,type,FeeType,feelen);
        memcpy(feetype,FeeType,feelen);


        char FeeCode[10];
        int  codelen = sizeof(FeeCode);
        memset(FeeCode,0,sizeof(FeeCode));
        pkt.getAttribute(Attr_Fee_Code,type,FeeCode,codelen);
        memcpy(feecode,FeeCode,codelen);

        int  FeeUsrType;
        int  usrtypelen = sizeof(FeeUsrType);
        FeeUsrType = 0;
        pkt.getAttribute(Attr_Fee_User_Type,type,&FeeUsrType,usrtypelen);
        memcpy(feeusrtype,&FeeUsrType,usrtypelen);

	char SrcId[50];
	int srcid = sizeof(SrcId);
	memset(SrcId,0,srcid);
	pkt.getAttribute(Attr_Src_Terminal_Id,type,SrcId,srcid);
	memcpy(src,SrcId,strlen(SrcId));

	char DestId[50];
	int destid = sizeof(DestId);
	memset(DestId,0,destid);
	pkt.getAttribute(Attr_Dest_Terminal_Id,type,DestId,destid);
	memcpy(dest,DestId,strlen(DestId));

	int DataType;
	int typelen = sizeof(DataType);
	DataType = 0;
	pkt.getAttribute(Attr_Data_Type,type,&DataType,typelen);
	memcpy(datatype,&DataType,typelen);

	int DataCode;
	int datalen = sizeof(DataCode);
	DataCode = 0;
	pkt.getAttribute(Attr_Data_Encode,type,&DataCode,datalen);
	memcpy(datacode,&DataCode,datalen);
		
	char Msg[1024];
	int lmsg = sizeof(Msg);
	memset(Msg,0,lmsg);
	pkt.getAttribute(Attr_Content,type,Msg,lmsg);
	memcpy(msg,Msg,lmsg);

	*msglen = lmsg;
					
	return 0;
}

int set_mo_message(
	char* SrcId,
	char* DestId,
	char* Msg,
	char* buffer)
{
	CSMGPacket pkt;
    
	//@VSP_ID   1 String  
    pkt.setAttribute(Attr_Src_Terminal_Id, STRING, SrcId);
    
    //@Service_Id  6 String
    pkt.setAttribute(Attr_Dest_Terminal_Id, STRING, DestId);
    
    //@Fee_User_Type 7 Octet
    pkt.setAttribute(Attr_Content, STRING,Msg);

	int len = pkt.getPacketLen();
	memcpy(buffer,pkt.getPacketBuffer(),len);
	
	Head head;

	head.sequence = 0;
	head.type = SMDeliver;
	head.length = len;
	
	head.sequence = htonl(head.sequence);
	head.type = htonl(head.type);
	head.length = htonl(head.length);

	memcpy(buffer,&head,sizeof(head));
	return len;
}
