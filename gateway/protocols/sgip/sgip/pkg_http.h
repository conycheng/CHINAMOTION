/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef PKG_HTTP_H
#define PKG_HTTP_H

#include "iostream.h"
#include "stdlib.h"
#include "pkg_busi.h"
#include "time.h"
#include "stdio.h"

class THttpBase
{
	public:
		THttpBase(){}
		~THttpBase(){}
		int ReplaceStr(char *,const char * ,const char *,char *);
		int Pos(char *source,char *desc);
		int ContinuePos(char *source,char *desc,int prepos);	
		int GetKeyValue(char * psource,char *key,char *keyvalue);
		int GetKeyValue(char * psource,char *key,char *keyvalue,char *pSeparator);
	private:
};

class THttpToSp:public THttpBase
{
	public:
		
		THttpToSp(){}
		~THttpToSp(){}
		int SetLoginInfo(LOGIN_INFO * login);
		int ToHttpString(char *pHttpBody,char *outpHttpString);
		int AuthorationInfo();
		int HttpResp(char *,UINT_1,char *);
	private:
		LOGIN_INFO mylogin;
		int content_length;
		char sp_cgi[32];
		char host_ip[20];
		char authorization_info[80];
};

class THttpReport:public THttpToSp
{
	public:
		THttpReport(){}
		~THttpReport(){}
		int ReportToHttp(char *,char *);
	private:
		TReport *pTReport;
};

class THttpDeliver:public THttpToSp
{
	public:
		THttpDeliver(){}
		~THttpDeliver(){}
		int DeliverToHttp(char *,char*);
	private:
		TDeliver *pTDeliver;
};

class THttpUserRpt:public THttpToSp
{
	public:
		THttpUserRpt(){}
		~THttpUserRpt(){}
		int UserRptToHttp(char *,char*);
	private:
		TUserRpt *pTUserRpt;
};

class THttpSubmit:public THttpBase
{
	private:
		UINT_4 msg_len;         //message length
		UINT_4 cmd_id;          //command id
		UINT_4 seq_sid;         //source id of sequence number
		UINT_4 seq_time;        //timestamp of sequence number
		UINT_4 seq_num;

		char sp_number[SPNUMBER_LEN+1];
		char charge_number[CHARGENUMBER_LEN+1];
		UINT_1 user_count;
		char user_number[100][CHARGENUMBER_LEN+1];
		char corp_id[CORPID_LEN+1];
		char service_type[SERVICETYPE_LEN+1];
		UINT_1 fee_type;
		char fee_value[FEEVALUE_LEN+1];
		char given_value[GIVENVALUE_LEN+1];
		UINT_1 agent_flag;
		UINT_1 mo_flag;
		UINT_1 priority;
		char expire_time[TIME_LEN];
		char schedule_time[TIME_LEN];
		UINT_1 report_flag;
		UINT_1 message_coding;
		UINT_1 message_type;
		UINT_4 message_length;
		char *message_content;
		char reserve[RESERVE_LEN+1];
		char *ret_result;
		char *ret_head;
		
		TSubmit *pTSubmit;
		char *pfirst,*psecond;	
		char package_buf[HTTP_MAX_LEN];	
		char err_code[10];
		char http_server[50];
	public:
		THttpSubmit(){strcpy(err_code,"200");strcpy(http_server,"Openet HTTP Server 1.0(UNIX)"); }
		THttpSubmit(const char *pServer){strcpy(http_server,pServer);strcpy(err_code,"200");}
		~THttpSubmit();
		void Display();
		//void HttpDateTime(char *);
		int Authorization(char *,char *,char *);
		int StrToHttpSubmit(char *recvtextbuf);
		//char *HttpSubmitResp();
		int HttpToSubmitString(char *submitstring);
		int CheckHead(char *recvtextbuf);
		int ResolveUserNumber(char *);
	private:
		//int CheckHead(char *recvtextbuf);
		int ResolvePackage();
};

class THttpSubmitResp:THttpBase
{
	public:
		THttpSubmitResp(){}
		~THttpSubmitResp(){}
		void HttpDateTime(char *);
		int RespString(const char *,const char *,const char * ,const char *,UINT_1,const char *,char *);
		int RespString(const char *,UINT_1,const char *,char *);
	
};

#endif
