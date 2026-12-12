/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef PKG_BUSI_H
#define PKG_BUSI_H

#include <iostream.h>
#include <package.h>
#include <sys/socket.h>
#include <netinet/in.h>
#include <arpa/inet.h>
class TSubmit:public THead
{
	private:
		char sp_number[SPNUMBER_LEN+1];
		char charge_number[CHARGENUMBER_LEN+1];
		UINT_1 user_count;
		char user_number[10][CHARGENUMBER_LEN+1];
		char corp_id[CORPID_LEN+1];
		char service_type[SERVICETYPE_LEN+1];
		UINT_1 fee_type;
		char fee_value[FEEVALUE_LEN+1];
		char given_value[GIVENVALUE_LEN+1];
		UINT_1 agent_flag;
		UINT_1 mo_flag;
		UINT_1 priority;
		char expire_time[TIME_LEN+1];
		char schedule_time[TIME_LEN+1];
		UINT_1 report_flag;
		UINT_1 tp_pid;
		UINT_1 tp_udhi;
		UINT_1 message_coding;
		UINT_1 message_type;
		UINT_4 message_length;
		char message_content[SGIP_MAX_LEN+1];
		char reserve[RESERVE_LEN+1];
//Ext
		UINT_4 e_cmd_id;
		UINT_2 e_ses_id;
	public:
		TSubmit():THead(){
//			sp_number = NULL;
//			charge_number = NULL;
			user_count = 0;
//			corp_id = NULL;
//			service_type = NULL;
			fee_type = 0;
			agent_flag = 0;
			mo_flag = 0;
			priority = 0;
//			expire_time = NULL;
//			schedule_time = NULL;
			report_flag = 0;
			tp_pid = 0;
			tp_udhi = 0;
			message_coding = 0;
			message_type = 0;
			message_length = 0;
//			message_content = NULL;
//			reserve = NULL;
			e_cmd_id = 0;
			e_ses_id = 0;
			memset(sp_number,0,SPNUMBER_LEN+1);
			memset(charge_number,0,CHARGENUMBER_LEN+1);

			for(int i=0;i<100;i++){
				memset(user_number[i],0,CHARGENUMBER_LEN+1);
				
			}

			memset(corp_id,0,CORPID_LEN+1);
			memset(service_type,0,SERVICETYPE_LEN+1);
			memset(fee_value,0,FEEVALUE_LEN+1);
			memset(given_value,0,GIVENVALUE_LEN+1);
			memset(expire_time,0,TIME_LEN+1);
			memset(schedule_time,0,TIME_LEN+1);
			memset(message_content,0,SGIP_MAX_LEN+1);
			memset(reserve,0,RESERVE_LEN+1);
		}
		TSubmit(
			UINT_4 t_seq_sid,
			UINT_4 t_seq_time,
			UINT_4 t_seq_num,
			const char *t_sp_number,
			const char *t_charge_number,
			UINT_1 t_user_count,
			const char (*t_user_number)[CHARGENUMBER_LEN+1],
			const char *t_corp_id,
			const char *t_service_type,
			UINT_1 t_fee_type,
			const char *t_fee_value,
			const char *t_given_value,
			UINT_1 t_agent_flag,
			UINT_1 t_mo_flag,
			UINT_1 t_priority,
			const char *t_expire_time,
			const char *t_schedule_time,
			UINT_1 t_report_flag,
			UINT_1 t_tp_pid,
			UINT_1 t_tp_udhi,
			UINT_1 t_message_coding,
			UINT_1 t_message_type,
			UINT_4 t_message_length,
			const char *t_message_content,
			const char *t_reserve):THead(SUBMIT_LEN+CHARGENUMBER_LEN*t_user_count+t_message_length,SGIP_SUBMIT,t_seq_sid,t_seq_time,t_seq_num){
			int i;
			e_cmd_id = 0;
			e_ses_id = 0;

//			sp_number = new char[SPNUMBER_LEN+1];
			memset(sp_number,0,SPNUMBER_LEN+1);

//			charge_number = new char[CHARGENUMBER_LEN+1];
			memset(charge_number,0,CHARGENUMBER_LEN+1);

			for(i=0;i<t_user_count;i++){
//				user_number[i] = new char[CHARGENUMBER_LEN+1];
				memset(user_number[i],0,CHARGENUMBER_LEN+1);
				
			}

//			corp_id = new char[CORPID_LEN+1];
			memset(corp_id,0,CORPID_LEN+1);

//			service_type = new char[SERVICETYPE_LEN+1];
			memset(service_type,0,SERVICETYPE_LEN+1);

//			fee_value = new char[FEEVALUE_LEN+1];
			memset(fee_value,0,FEEVALUE_LEN+1);

//			given_value = new char[GIVENVALUE_LEN+1];
			memset(given_value,0,GIVENVALUE_LEN+1);

//			expire_time = new char[TIME_LEN+1];
			memset(expire_time,0,TIME_LEN+1);

//			schedule_time = new char[TIME_LEN+1];
			memset(schedule_time,0,TIME_LEN+1);

//			message_content = new char[t_message_length+1];
			memset(message_content,0,t_message_length+1);

//			reserve = new char[RESERVE_LEN+1];
			memset(reserve,0,RESERVE_LEN+1);

			memcpy(sp_number,t_sp_number,SPNUMBER_LEN);
			memcpy(charge_number,t_charge_number,CHARGENUMBER_LEN);

			user_count = t_user_count;

			for(i=0;i<t_user_count;i++){
				memcpy(user_number[i],t_user_number[i],CHARGENUMBER_LEN);
			}

			memcpy(corp_id,t_corp_id,CORPID_LEN);
			memcpy(service_type,t_service_type,SERVICETYPE_LEN);
			fee_type = t_fee_type;
			memcpy(fee_value,t_fee_value,FEEVALUE_LEN);
			memcpy(given_value,t_given_value,GIVENVALUE_LEN);

			agent_flag = t_agent_flag;
			mo_flag = t_mo_flag;

			priority = t_priority;

			memcpy(expire_time,t_expire_time,TIME_LEN);

			memcpy(schedule_time,t_schedule_time,TIME_LEN);

			report_flag = t_report_flag;
			tp_pid = t_tp_pid;
			tp_udhi = t_tp_udhi;
			message_coding = t_message_coding;
			message_type = t_message_type;
			message_length = t_message_length;

			memcpy(message_content,t_message_content,t_message_length);
			memcpy(reserve,t_reserve,RESERVE_LEN);
		}
		virtual ~TSubmit();
		virtual char* get_sp_number(){ return sp_number; }
		virtual UINT_1 get_msg_type(){ return message_type;}
		virtual UINT_2 get_ses_id(){ return e_ses_id;}
		virtual UINT_4 get_e_cmd_id(){ return e_cmd_id;}
		virtual void Tostring(char *);
		virtual int Fromstring(const char *);
		int GetUmppLen();
		virtual int CheckUmpp();
};

class TSubmitResp:public THead
{
	private:
		UINT_1 result;
		char reserve[RESERVE_LEN+1];
	public:
		TSubmitResp():THead(){
			result = 0;
			memset(reserve,0,RESERVE_LEN+1);
		}
		TSubmitResp(
			UINT_4 t_seq_sid,
			UINT_4 t_seq_time,
			UINT_4 t_seq_num,
			UINT_1 t_result,
			const char* t_reserve):THead(SUBMIT_RESP_LEN,SGIP_SUBMIT_RESP,t_seq_sid,t_seq_time,t_seq_num){
			result = t_result;
			memset(reserve,0,RESERVE_LEN+1);
			memcpy(reserve,t_reserve,RESERVE_LEN);
		}
		virtual ~TSubmitResp();
		virtual UINT_1 get_result(){ return result;}
		virtual void Tostring(char *);
		virtual int Fromstring(const char *);
};

class TDeliver:public THead
{
	private:
		char user_number[CHARGENUMBER_LEN+1];
		char sp_number[SPNUMBER_LEN+1];
		UINT_1 tp_pid;
		UINT_1 tp_udhi;
		UINT_1 message_coding;
		UINT_4 message_length;
		char message_content[SGIP_MAX_LEN+1];
		char reserve[RESERVE_LEN+1];
//Ext
		UINT_4 e_cmd_id;
		UINT_2 e_ses_id;

	public:
		TDeliver():THead(){
			memset(user_number,0,CHARGENUMBER_LEN+1);
			memset(sp_number,0,SPNUMBER_LEN+1);
			memset(message_content,0,SGIP_MAX_LEN+1);
			memset(reserve,0,RESERVE_LEN+1);
			tp_pid = 0;
			tp_udhi = 0;
			message_coding = 0;
			message_length = 0;
			e_cmd_id = 0;
			e_ses_id = 0;
		}
		TDeliver(
			UINT_4 t_seq_sid,
			UINT_4 t_seq_time,
			UINT_4 t_seq_num,
			const char *t_user_number,
			const char *t_sp_number,
			UINT_1 t_tp_pid,
			UINT_1 t_tp_udhi,
			UINT_1 t_message_coding,
			UINT_4 t_message_length,
			const char *t_message_content,
			const char *t_reserve):THead(DELIVER_LEN+EXT_LEN+t_message_length,SGIP_DELIVER,t_seq_sid,t_seq_time,t_seq_num){
			memset(user_number,0,CHARGENUMBER_LEN+1);

			memset(sp_number,0,SPNUMBER_LEN+1);

			memset(message_content,0,t_message_length+1);

			memset(reserve,0,RESERVE_LEN+1);

			tp_pid = t_tp_pid;
			tp_udhi = t_tp_udhi;
			message_coding = t_message_coding;
			message_length = t_message_length;
			e_cmd_id = 0;
			e_ses_id = 0;

			memcpy(user_number,t_user_number,CHARGENUMBER_LEN);
			memcpy(sp_number,t_sp_number,SPNUMBER_LEN);
			memcpy(message_content,t_message_content,t_message_length);
			memcpy(reserve,t_reserve,RESERVE_LEN);
		}
		
		virtual char* get_user_number(){ return user_number; }
		virtual char* get_sp_number(){ return sp_number; }
		virtual UINT_1 get_msg_coding() { return message_coding;}
		char* get_msg_content(){ return message_content; }
		char* get_reserve(){ return reserve;}
		UINT_4  get_msg_length(){ return message_length; }
		virtual UINT_4 get_e_cmd_id(){ return e_cmd_id;}
		virtual ~TDeliver();
		virtual void Tostring(char *);
		virtual int Fromstring(const char *);
};

class TDeliverResp:public THead
{
	private:
		UINT_1 result;
		char reserve[RESERVE_LEN+1];
	public:
		TDeliverResp():THead(){
			result = 0;
			memset(reserve,0,RESERVE_LEN+1);
		}
		TDeliverResp(
			UINT_4 t_seq_sid,
			UINT_4 t_seq_time,
			UINT_4 t_seq_num,
			UINT_1 t_result,
			const char *t_reserve):THead(DELIVER_RESP_LEN,SGIP_DELIVER_RESP,t_seq_sid,t_seq_time,t_seq_num){
			memset(reserve,0,RESERVE_LEN+1);

			result = t_result;
			memcpy(reserve,t_reserve,RESERVE_LEN);
		}
		virtual ~TDeliverResp();
		virtual UINT_1 get_result(){ return result;}
		virtual void Tostring(char *);
		virtual int Fromstring(const char *);
};

class TReport:public THead
{
	private:
		UINT_4 sub_seq_sid;
		UINT_4 sub_seq_time;
		UINT_4 sub_seq_num;
		UINT_1 report_type;
		char user_number[CHARGENUMBER_LEN+1];
		UINT_1 state;
		UINT_1 err_code;
		char reserve[RESERVE_LEN+1];
	public:
		TReport():THead(){
			sub_seq_sid = 0;
			sub_seq_time = 0;
			sub_seq_num = 0;
			report_type = 0;
			memset(user_number,0,CHARGENUMBER_LEN+1);
			memset(reserve,0,RESERVE_LEN+1);
			state = 0;
			err_code = 0;
		}
		TReport(
			UINT_4 t_seq_sid,
			UINT_4 t_seq_time,
			UINT_4 t_seq_num,
			UINT_4 t_sub_seq_sid,
			UINT_4 t_sub_seq_time,
			UINT_4 t_sub_seq_num,
			UINT_1 t_report_type,
			const char *t_user_number,
			UINT_1 t_state,
			UINT_1 t_err_code,
			const char *t_reserve):THead(REPORT_LEN,SGIP_REPORT,t_seq_sid,t_seq_time,t_seq_num){

//			user_number = new char[CHARGENUMBER_LEN+1];
			memset(user_number,0,CHARGENUMBER_LEN+1);

//			reserve = new char[RESERVE_LEN+1];
			memset(reserve,0,RESERVE_LEN+1);

			memcpy(user_number,t_user_number,CHARGENUMBER_LEN);

			sub_seq_sid = t_sub_seq_sid;
			sub_seq_time = t_sub_seq_time;
			sub_seq_num = t_sub_seq_num;
			report_type = t_report_type;
			state = t_state;
			err_code = t_err_code;

			memcpy(reserve,t_reserve,RESERVE_LEN);
		}

		char *get_user_number(){return user_number;}
		virtual UINT_4 get_sub_seq_sid(){return sub_seq_sid;}
		virtual UINT_4 get_sub_seq_time(){return sub_seq_time;}
		virtual UINT_4 get_sub_seq_num(){return sub_seq_num;}
		virtual UINT_1 get_state(){return state;}
		virtual UINT_1 get_err_code(){return err_code;}
		char* get_reserve(){ return reserve;}

		virtual ~TReport();
		virtual UINT_4 get_s_seq_sid() { return sub_seq_sid; }
		virtual void Tostring(char *);
		virtual int Fromstring(const char *);
};

class TReportResp:public THead
{
	private:
		UINT_1 result;
		char reserve[RESERVE_LEN+1];
	public:
		TReportResp():THead(){
			result = 0;
			memset(reserve,0,RESERVE_LEN+1);
		}
		TReportResp(
			UINT_4 t_seq_sid,
			UINT_4 t_seq_time,
			UINT_4 t_seq_num,
			UINT_1 t_result,
			const char* t_reserve):THead(REPORT_RESP_LEN,SGIP_REPORT_RESP,t_seq_sid,t_seq_time,t_seq_num){
			result = t_result;
			memset(reserve,0,RESERVE_LEN+1);
			memcpy(reserve,t_reserve,RESERVE_LEN);
		}
		virtual ~TReportResp();
		virtual void Tostring(char *);
		virtual int Fromstring(const char *);
};

class TUserRpt:public THead
{
	private:
		char *sp_number;
		char *user_number;
		UINT_1 user_condition;
		char *reserve;
	public:
		TUserRpt():THead(){
			sp_number = NULL;
			user_number = NULL;
			user_condition = 0;
			reserve = NULL;
		}
		TUserRpt(
			UINT_4 t_seq_sid,
			UINT_4 t_seq_time,
			UINT_4 t_seq_num,
			const char *t_sp_number,
			const char *t_user_number,
			UINT_1 t_user_condition,
			const char *t_reserve):THead(USERRPT_LEN,SGIP_USERRPT,t_seq_sid,t_seq_time,t_seq_num){
			sp_number = new char[SPNUMBER_LEN+1];
			memset(sp_number,0,SPNUMBER_LEN+1);

			user_number = new char[CHARGENUMBER_LEN+1];
			memset(user_number,0,CHARGENUMBER_LEN+1);

			reserve = new char[RESERVE_LEN+1];
			memset(reserve,0,RESERVE_LEN+1);

			memcpy(sp_number,t_sp_number,SPNUMBER_LEN);
			memcpy(user_number,t_user_number,CHARGENUMBER_LEN);
			memcpy(reserve,t_reserve,RESERVE_LEN);

			user_condition = t_user_condition;
		}
		virtual ~TUserRpt();
		char *get_user_number(){return user_number;}
		UINT_1 get_user_condition(){return user_condition;}	
		virtual char *get_sp_number(){return sp_number;}
		char* get_reserve(){ return reserve;}
		virtual void Tostring(char *);
		virtual int Fromstring(const char *);
};

class TUserRptResp:public THead
{
	private:
		UINT_1 result;
		char *reserve;
	public:
		TUserRptResp():THead(){
			result = 0;
			reserve = NULL;
		}
		TUserRptResp(
			UINT_4 t_seq_sid,
			UINT_4 t_seq_time,
			UINT_4 t_seq_num,
			UINT_1 t_result,
			const char* t_reserve):THead(USERRPT_RESP_LEN,SGIP_USERRPT_RESP,t_seq_sid,t_seq_time,t_seq_num){
			result = t_result;

			reserve = new char[RESERVE_LEN+1];
			memset(reserve,0,RESERVE_LEN+1);
			memcpy(reserve,t_reserve,RESERVE_LEN);
		}
		virtual ~TUserRptResp();
		virtual void Tostring(char *);
		virtual int Fromstring(const char *);
};

class TVFReport:public THead
{
	private:
		UINT_4 sub_seq_sid;
		UINT_4 sub_seq_time;
		UINT_4 sub_seq_num;
//		UINT_1 state;
//		UINT_1 err_code;
		UINT_4 MuseId1;
		UINT_4 MuseId2;
		UINT_4 MuseId3;
		UINT_2 ChannelId;
		char Caller[CHARGENUMBER_LEN+1];
		char Called[CHARGENUMBER_LEN+1];
		char sp_number[CHARGENUMBER_LEN+1];
		UINT_1 report_type;
		char user_number[CHARGENUMBER_LEN+1];
		UINT_1 PushFlag;
		UINT_4 Result;
		char BeginTime[SHORT_TIME_LEN+1];
		char StartTime[SHORT_TIME_LEN+1];
		char EndTime[SHORT_TIME_LEN+1];
		char reserve[RESERVE_LEN+1];
	public:
		TVFReport():THead(){
			sub_seq_sid = 0;
			sub_seq_time = 0;
			sub_seq_num = 0;
			report_type = 0;
			PushFlag = 0;
			Result = 0;
			MuseId1 = 0;
			MuseId2 = 0;
			MuseId3 = 0;
		}

		char *get_user_number(){return user_number;}
		virtual UINT_4 get_sub_seq_sid(){return sub_seq_sid;}
		virtual UINT_4 get_sub_seq_time(){return sub_seq_time;}
		virtual UINT_4 get_sub_seq_num(){return sub_seq_num;}
		char* get_reserve(){ return reserve;}

		virtual ~TVFReport();
		virtual UINT_4 get_s_seq_sid() { return sub_seq_sid; }
		virtual UINT_1 get_push_flag() { return PushFlag; }
		virtual void Tostring(char *);
		virtual int Fromstring(const char *);
};

#endif
