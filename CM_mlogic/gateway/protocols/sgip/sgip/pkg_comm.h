/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef PKG_COMM_H
#define PKG_COMM_H

#include <string.h>
#include <iostream.h>

#include "package.h"
class TBind:public THead
{
	private:
		UINT_1 log_type;
		char *log_name;
		char *log_passwd;
		char *reserve;
	public:
		TBind():THead(){
			log_type = 0;
			log_name = NULL;
			log_passwd = NULL;
			reserve = NULL;
		}
		TBind(
			UINT_4 t_seq_sid,
			UINT_4 t_seq_time,
			UINT_4 t_seq_num,
			UINT_1 t_log_type,
			const char *t_log_name,
			const char *t_log_passwd,
			const char *t_reserve):THead(BIND_LEN,SGIP_BIND,t_seq_sid,t_seq_time,t_seq_num){
			log_type = t_log_type;
			log_name = new char[USERINFO_LEN+1];
			log_passwd = new char[USERINFO_LEN+1];
			reserve = new char[RESERVE_LEN+1];

			memset(log_name,0,USERINFO_LEN+1);
			memset(log_passwd,0,USERINFO_LEN+1);
			memset(reserve,0,RESERVE_LEN+1);

			memcpy(log_name,t_log_name,USERINFO_LEN);
			memcpy(log_passwd,t_log_passwd,USERINFO_LEN);
			memcpy(reserve,t_reserve,RESERVE_LEN);
		}
		virtual char* get_log_name(){ return log_name;}
		virtual char* get_log_passwd(){ return log_passwd;}
		virtual char* get_sp_number(){ return NULL;}
		virtual UINT_1 get_log_type(){ return log_type;}
		virtual ~TBind();
		virtual void Tostring(char *);
		virtual int Fromstring(const char *);
};

class TBindResp:public THead
{
	private:
		UINT_1 result;
		char *reserve;
	public:
		TBindResp():THead(){
			result = 0;
			reserve = NULL;
		}
		TBindResp(
			UINT_4 t_seq_sid,
			UINT_4 t_seq_time,
			UINT_4 t_seq_num,
			UINT_1 t_result,
			const char* t_reserve):THead(BIND_RESP_LEN,SGIP_BIND_RESP,t_seq_sid,t_seq_time,t_seq_num){
			result = t_result;
			reserve = new char[RESERVE_LEN+1];
			memset(reserve,0,RESERVE_LEN+1);
			memcpy(reserve,t_reserve,RESERVE_LEN);
		}
		virtual ~TBindResp();
		virtual UINT_1 get_result(){ return result;}
		virtual void set_result(UINT_1 t_result){ result = t_result;}
		virtual void Tostring(char *);
		virtual int Fromstring(const char *);
};

class TUnbind:public THead
{
	public:
		TUnbind():THead(){};
		TUnbind(UINT_4 t_seq_sid,
			UINT_4 t_seq_time,
			UINT_4 t_seq_num):THead(UNBIND_LEN,SGIP_UNBIND,t_seq_sid,t_seq_time,t_seq_num){}
		virtual ~TUnbind();
		virtual void Tostring(char *);
		virtual int Fromstring(const char *);
};

class TUnbindResp:public THead
{
	public:
		TUnbindResp():THead(){};
		TUnbindResp(UINT_4 t_seq_sid,
			UINT_4 t_seq_time,
			UINT_4 t_seq_num):THead(UNBIND_RESP_LEN,SGIP_UNBIND_RESP,t_seq_sid,t_seq_time,t_seq_num){}
		virtual ~TUnbindResp();
		virtual void Tostring(char *);
		virtual int Fromstring(const char *);
};

class TExtKeepAlive:public THead
{
	public:
		TExtKeepAlive():THead(EXT_KEEP_ALIVE_LEN,SGIP_EXT_KEEP_ALIVE,1,1,1){}
		TExtKeepAlive(UINT_4 t_seq_sid,
			UINT_4 t_seq_time,
			UINT_4 t_seq_num):THead(EXT_KEEP_ALIVE_LEN,SGIP_EXT_KEEP_ALIVE,t_seq_sid,t_seq_time,t_seq_num){}
		virtual ~TExtKeepAlive();
		virtual void Tostring(char *);
		virtual int Fromstring(const char *);
};

#endif
