/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef PACKAGE_H
#define PACKAGE_H

#include "sgiptype.h"
#include <iostream.h>

#define DEFAULT_SIZE 16

class THead;
typedef THead * PTHead;
typedef PTHead * PPTHead;

class THead{
	private:
		UINT_4 msg_len;		//message length
		UINT_4 cmd_id;		//command id
		UINT_4 seq_sid;		//source id of sequence number
		UINT_4 seq_time;	//timestamp of sequence number
		UINT_4 seq_num;		//number of sequence number 
	public:
		UINT_4 resp_result;		//Resp Result 
		THead(){
			msg_len = 0;
			cmd_id = 0;
			seq_sid = 0;
			seq_time = 0;
			seq_num = 0;
		}
		THead(UINT_4 t_msg_len,UINT_4 t_cmd_id,UINT_4 t_seq_sid,UINT_4 t_seq_time,UINT_4 t_seq_num){
			msg_len = t_msg_len;
			cmd_id = t_cmd_id;
			seq_sid = t_seq_sid;
			seq_time = t_seq_time;
			seq_num = t_seq_num;
		}
		UINT_4 get_msg_len() { return msg_len; }
		UINT_4 get_cmd_id() { return cmd_id; }
		void set_cmd_id(UINT_4 t_cmd_id) { cmd_id = t_cmd_id; }
		void set_msg_len(UINT_4 t_msg_len) { msg_len = t_msg_len; }
		void set_resp_result(UINT_4 t_resp_result) { resp_result = t_resp_result; }
		UINT_4 get_seq_sid() { return seq_sid; }
		UINT_4 get_seq_time() { return seq_time; }
		UINT_4 get_seq_num() { return seq_num; }
		void HeadDisplay(ostream &os = cout);
		void Headtostring(char *);
		int Headfromstring(const char *);
		bool IsResp(){return (cmd_id>0x80000000);};	
		bool IsMyResp(PTHead p);
		virtual ~THead() {};
		virtual char* get_log_name(){};
		virtual char* get_sp_number(){};
		virtual UINT_1 get_msg_type(){};
		virtual UINT_2 get_ses_id(){};
		virtual UINT_4 get_e_cmd_id(){};
		virtual char* get_user_number(){};
		virtual UINT_4 get_s_seq_sid(){};
		virtual char* get_log_passwd(){};
		virtual UINT_1 get_log_type(){};
		virtual char* get_reserve(){};
		virtual UINT_1 get_result(){};
		virtual void set_result(UINT_1){};
		virtual UINT_4 get_ip_addr(){};
		virtual UINT_2 get_ip_port(){};
		virtual UINT_1 get_msg_coding(){};
		virtual UINT_1 get_push_flag(){};
		virtual UINT_1 get_tp_pid(){};
		virtual UINT_1 get_tp_udhi(){};
		virtual UINT_4 get_sub_seq_sid(){};
		virtual UINT_4 get_sub_seq_time(){};
		virtual UINT_4 get_sub_seq_num(){};
		virtual UINT_1 get_state(){};
		virtual UINT_1 get_err_code(){};
		virtual char* get_msg_content(){};
		virtual UINT_4 get_msg_length(){};
		virtual int CheckUmpp(){};
		virtual void Tostring(char *) {};
		virtual int Fromstring(const char *) {};
};


#endif
