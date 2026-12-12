/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <iostream.h>
#include <time.h>
#include <stdio.h>
#include <string.h>
#include <stdlib.h>
#include <sys/types.h>
#include <netinet/in.h>
#include <inttypes.h>
#include "pkg_busi.h"
#include "pkg_umpp.h"
#include <pthread.h>

extern int log_mode;
extern pthread_mutex_t mutex_ofs_ls;
extern pthread_mutex_t mutex_ofs_tj;
extern pthread_mutex_t mutex_ofs_ts;


TSubmit::~TSubmit()
{
/*
	int i;
	delete []sp_number;
	delete []charge_number;
	delete []corp_id;
	delete []service_type;
	for(i=0;i<user_count;i++)
		delete [](user_number[i]);
	delete []fee_value;
	delete []given_value;
	delete []expire_time;
	delete []schedule_time;
	delete []message_content;
*/
}

void TSubmit::Display(ostream &os)
{
	int i;
	if( log_mode == 1 ){

		for(i=0;i<user_count;i++){

			pthread_mutex_lock( &mutex_ofs_ls );

			os << "Submit:  ";

			pthread_mutex_unlock( &mutex_ofs_ls );

			THead::HeadDisplay(os);

			pthread_mutex_lock( &mutex_ofs_ls );

			os << sp_number << "| " << user_number[i] << "| " << resp_result << endl;

			pthread_mutex_unlock( &mutex_ofs_ls );

		}
	}else if( log_mode == 2 ){
		os << "Submit\t";
		THead::HeadDisplay(os);
		os << sp_number << "\t";
		os << charge_number << "\t";
		os << (UINT_4)user_count << "\t";
		for(i=0;i<user_count;i++)
			os << "(" << user_number[i] << ")" << "\t";
		os << corp_id << "\t";
		os << service_type << "\t";
		os << (UINT_4)fee_type << "\t";
		os << fee_value << "\t";
		os << given_value << "\t";
		os << (UINT_4)agent_flag << "\t";
		os << (UINT_4)mo_flag << "\t";
		os << (UINT_4)priority << "\t";
		os << expire_time << "\t";
		os << schedule_time << "\t";
		os << (UINT_4)tp_pid << "\t";
		os << (UINT_4)tp_udhi << "\t";
		os << (UINT_4)report_flag << "\t";
		os << (UINT_4)message_coding << "\t";
		os << (UINT_4)message_type << "\t";
		os << message_length << "\t";
		if( message_type == 0 ){		//short message
			if(message_coding == 4 || message_coding == 8 ){
				os << "(" << hex;
				for(i=0;i<message_length;i++){
					os << " 0x" << (UINT_2) message_content[i];
				}
				os << dec << " )\t";
			}else{
				os << message_content << "\t";
			}
		}else{
			os << "( " << e_cmd_id << " ";
			os << e_ses_id << " ";
	
			os << hex;
			for(i=0;i<message_length;i++){
				os << " 0x" << (UINT_2)message_content[i];
			}
			os << dec << " )\t";
		}
		os << reserve << endl;

	}

}

void TSubmit::Tostring(char *s)
{
	UINT_4 tmp = 0;
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;
	int j;

	THead::Headtostring(s);
	
	memcpy(s+i,sp_number,SPNUMBER_LEN);
	i += SPNUMBER_LEN;
	memcpy(s+i,charge_number,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	tmp2  = user_count;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	for(j=0;j<user_count;j++){
		memcpy(s+i,user_number[j],CHARGENUMBER_LEN);
		i += CHARGENUMBER_LEN;
	} 

	memcpy(s+i,corp_id,CORPID_LEN);
	i += CORPID_LEN;

	memcpy(s+i,service_type,SERVICETYPE_LEN);
	i += SERVICETYPE_LEN;

	tmp2 = fee_type;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	memcpy(s+i,fee_value,FEEVALUE_LEN);
	i += FEEVALUE_LEN;

	memcpy(s+i,given_value,GIVENVALUE_LEN);
	i += GIVENVALUE_LEN;

	tmp2 = agent_flag;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);
	
	tmp2 = mo_flag;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);
	
	tmp2 = priority;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);
	
	memcpy(s+i,expire_time,TIME_LEN);
	i += TIME_LEN;
	memcpy(s+i,schedule_time,TIME_LEN);
	i += TIME_LEN;

	tmp2 = report_flag;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	tmp2 = tp_pid;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	tmp2 = tp_udhi;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	tmp2 = message_coding;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	tmp2 = message_type;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	tmp = htonl(message_length);
	memcpy(s+i,&tmp,sizeof(UINT_4));
	i += sizeof(UINT_4);

	memcpy(s+i,message_content,message_length);

	i += message_length;

	memcpy(s+i,reserve,RESERVE_LEN);

}

int TSubmit::Fromstring(const char *s)
{
//	int old_user_count = user_count;
	UINT_4 tmp = 0;
	UINT_4 t_message_length = 0;
	UINT_2 tmp1 = 0;
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;
	int j;
	int errno = 0;

	errno = THead::Headfromstring(s);

	if( errno != 0 )
		return ERR_PARAMETER_TYPE_WRONG;
/*

	if(sp_number == NULL ){
		sp_number = new char[SPNUMBER_LEN+1];
		memset(sp_number,0,SPNUMBER_LEN+1);

		charge_number = new char[CHARGENUMBER_LEN+1];
		memset(charge_number,0,CHARGENUMBER_LEN+1);

		corp_id = new char[CORPID_LEN+1];
		memset(corp_id,0,CORPID_LEN+1);

		service_type = new char[SERVICETYPE_LEN+1];
		memset(service_type,0,SERVICETYPE_LEN+1);

		fee_value = new char[FEEVALUE_LEN+1];
		memset(fee_value,0,FEEVALUE_LEN+1);

		given_value = new char[GIVENVALUE_LEN+1];
		memset(given_value,0,GIVENVALUE_LEN+1);

		expire_time = new char[TIME_LEN+1];
		memset(expire_time,0,TIME_LEN+1);

		schedule_time = new char[TIME_LEN+1];
		memset(schedule_time,0,TIME_LEN+1);

		reserve = new char[RESERVE_LEN+1];
		memset(reserve,0,RESERVE_LEN+1);
	}
*/
	memset(sp_number,0,SPNUMBER_LEN+1);
	memset(charge_number,0,CHARGENUMBER_LEN+1);
	memset(corp_id,0,CORPID_LEN+1);
	memset(service_type,0,SERVICETYPE_LEN+1);
	memset(fee_value,0,FEEVALUE_LEN+1);
	memset(given_value,0,GIVENVALUE_LEN+1);
	memset(expire_time,0,TIME_LEN+1);
	memset(schedule_time,0,TIME_LEN+1);
	memset(reserve,0,RESERVE_LEN+1);
	for(j=0;j<10;j++){
		memset(user_number[j],0,CHARGENUMBER_LEN+1);
	}


	memcpy(sp_number,s+i,SPNUMBER_LEN);
	i += SPNUMBER_LEN;
	memcpy(charge_number,s+i,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	user_count  = tmp2;
	if( user_count <= 0 || user_count > 100)
		return ERR_PARAMETER_TYPE_WRONG;
	i += sizeof(UINT_1);

/*
	for(j=old_user_count;j<user_count;j++){
		user_number[j] = new char[CHARGENUMBER_LEN+1];
		memset(user_number[j],0,CHARGENUMBER_LEN+1);
	}
*/

	for(j=0;j<user_count;j++){
		memcpy(user_number[j],s+i,CHARGENUMBER_LEN);
		i += CHARGENUMBER_LEN;
	}
	
	memcpy(corp_id,s+i,CORPID_LEN);
	i += CORPID_LEN;

	memcpy(service_type,s+i,SERVICETYPE_LEN);
	i += SERVICETYPE_LEN;

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	fee_type = tmp2;
	i += sizeof(UINT_1);

	memcpy(fee_value,s+i,FEEVALUE_LEN);
	i += FEEVALUE_LEN;

	memcpy(given_value,s+i,GIVENVALUE_LEN);
	i += GIVENVALUE_LEN;

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	agent_flag = tmp2;
	i += sizeof(UINT_1);
	
	memcpy(&tmp2,s+i,sizeof(UINT_1));
	mo_flag = tmp2;
	i += sizeof(UINT_1);
	
	memcpy(&tmp2,s+i,sizeof(UINT_1));
	priority = tmp2;
	i += sizeof(UINT_1);
	
	memcpy(expire_time,s+i,TIME_LEN);
	i += TIME_LEN;

	memcpy(schedule_time,s+i,TIME_LEN);
	i += TIME_LEN;

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	report_flag = tmp2;
	i += sizeof(UINT_1);

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	tp_pid = tmp2;
	i += sizeof(UINT_1);

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	tp_udhi = tmp2;
	i += sizeof(UINT_1);

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	message_coding = tmp2;
	i += sizeof(UINT_1);

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	message_type = tmp2;
	i += sizeof(UINT_1);

	memcpy(&tmp,s+i,sizeof(UINT_4));
	message_length = ntohl(tmp);
	i += sizeof(UINT_4);

	if(message_length != (THead::get_msg_len() - (SUBMIT_LEN+CHARGENUMBER_LEN*user_count)) ){
//		cout << "*********Old " << THead::get_msg_len() << "|" <<message_length << endl;
		message_length = THead::get_msg_len() - (SUBMIT_LEN+CHARGENUMBER_LEN*user_count);
//		cout << "*********New " << THead::get_msg_len() << "|" <<message_length << endl;

		t_message_length = 2;
	}

/*
	if(message_content == NULL ){
		message_content = new char[message_length+1];
	}
*/
	memset(message_content,0,message_length+1);

	memcpy(message_content,s+i,message_length);
	i += message_length;

	if( message_coding == 253 || message_coding == 255 ||
		message_type != 0 ){	//FAX or Voice
		memcpy(&tmp,message_content,sizeof(UINT_4) );
		e_cmd_id = ntohl(tmp);
		memcpy( &tmp1,message_content+16,sizeof(UINT_2) );
		e_ses_id = ntohs(tmp1);
	}

	memcpy(reserve,s+i,RESERVE_LEN);

	message_length += t_message_length; 	//保证CheckUmpp能检查出错误
	
	return 0;
}
int TSubmit::CheckUmpp()
{
	int i,result = 0;


	if( THead::get_msg_len() != (SUBMIT_LEN+21*user_count+message_length ) ){
		//return ERR_PARAMETER_TYPE_WRONG;
	}
	
	if( message_type == 0 ){
		for(i=0;i<user_count;i++){
			if ( strncmp(user_number[i],"86",2) != 0 ){
				result = ERR_RECVIVE_NUMBER_ILLEGAL;
				break;
			}
		}
		if( strlen(charge_number) != 0 && strncmp(charge_number,"86",2) != 0){
			result = ERR_RECVIVE_NUMBER_ILLEGAL;
		}
	}else{
/*
		if( message_length != GetUmppLen() ){
			result = ERR_PARAMETER_TYPE_WRONG;
		}
*/
		result = 0;
	}
	return result;
}

int TSubmit:: GetUmppLen()
{
	UINT_1 tmp1;
	UINT_2 tmp2;
	UINT_4 tmp4 = 0;
	int i = 0;
	int result = -1;
	int offset = 0;

	switch( e_cmd_id ){
/*
	case UMPP_VOICE_RECORD:
		offset = UMPP_HEAD_LEN+17;
		memcpy(&tmp4,message_content+offset,sizeof(UINT_4));
		offset += 4+ntohl(tmp4);	
		if(offset > message_length)
			return offset;
		memcpy(&tmp1,message_content+offset,sizeof(UINT_1));
		offset += 1+tmp1;
		break;
	case UMPP_FAX_RECEIVE:
		offset = UMPP_HEAD_LEN+2;
		memcpy(&tmp4,message_content+offset,sizeof(UINT_4));
		offset += 4+ntohl(tmp4);	
		if(offset > message_length)
			return offset;
		memcpy(&tmp1,message_content+offset,sizeof(UINT_1));
		offset += 1+tmp1;
		break;
	case UMPP_VOICE_FAX_SEND:
		UINT_1 num;
		offset = UMPP_HEAD_LEN+14;
		memcpy(&num,message_content+offset,sizeof(UINT_1));
		offset += 1;
		for(i=0;i<num;i++){
			offset += 3;
			memcpy(&tmp4,message_content+offset,sizeof(UINT_4));
			offset += 4+ntohl(tmp4);
			if(offset > message_length)
				return offset;
		}
		offset += 3;
		memcpy(&tmp1,message_content+offset,sizeof(UINT_1));
		offset += 1+tmp1;
		break;
*/
	default:
		offset = message_length;
		break;
	}

	return offset;
}


TSubmitResp::~TSubmitResp()
{
//	delete []reserve;
}

void TSubmitResp::Display(ostream &os)
{
	if( log_mode == 2 ){
	os << "SubmitResp\t";
	THead::HeadDisplay(os);
	os << (UINT_4)result << "\t";
	os << reserve << endl;
	}
}

void TSubmitResp::Tostring(char *s)
{
	UINT_1 tmp = 0;
	int i = SGIP_HEAD_LEN;

	THead::Headtostring(s);
	
	tmp = result;
	memcpy(s+i,&tmp,sizeof(UINT_1));
	i += sizeof(UINT_1);

	memcpy(s+i,reserve,RESERVE_LEN);
}

int TSubmitResp::Fromstring(const char *s)
{
	UINT_1 tmp = 0;
	int i = SGIP_HEAD_LEN;
	int errno = 0;

	errno = THead::Headfromstring(s);
	if( errno != 0 )
		return errno;

/*
	if( reserve == NULL ){
		reserve = new char[RESERVE_LEN+1];
		memset(reserve,0,RESERVE_LEN+1);
	}
*/

	memcpy(&tmp,s+i,sizeof(UINT_1));
	result = tmp;
	s += sizeof(UINT_1);

	memset(reserve,0,RESERVE_LEN+1);
	memcpy(reserve,s+i,RESERVE_LEN);

	return 0;
}

TDeliver::~TDeliver()
{
/*
	delete []user_number;
	delete []sp_number;
	delete []message_content;
	delete []reserve;
	delete []log_name;
	delete []log_passwd;
*/
}

void TDeliver::Display(ostream &os)
{
	int i;
	if( log_mode == 1 ){

		pthread_mutex_lock( &mutex_ofs_ls );
		os << "Deliver:  ";
		pthread_mutex_unlock( &mutex_ofs_ls );

		THead::HeadDisplay(os);
//		os << "\t" << sp_number << "\t" << user_number << '\t' << resp_result  << endl;

		pthread_mutex_lock( &mutex_ofs_ls );
		os << sp_number << "| " << user_number << "| " << resp_result  << endl;
		pthread_mutex_unlock( &mutex_ofs_ls );


	}else if( log_mode == 2 ){
		os << "Deliver\t";
		THead::HeadDisplay(os);
		os << user_number << "\t";
		os << sp_number << "\t";
		os << (UINT_4)tp_pid << "\t";
		os << (UINT_4)tp_udhi << "\t";
		os << (UINT_4)message_coding << "\t";
		os << message_length << "\t";
		if( message_coding == 4 || message_coding == 8 ){
			os <<"(" << hex;
			for(i=0;i<message_length;i++){
				os << " 0x" << (UINT_2)message_content[i];
			}
			os << dec << " )\t";
		}else if (message_coding == 253 || message_coding == 255 ){
			os << "( " << e_cmd_id << " ";
			os << e_ses_id << " ";
			os << message_content+sizeof(UINT_4)+sizeof(UINT_2) << " )\t";
		}else{
			os << message_content << "\t";
		}
		os << reserve << endl;
	}
}


void TDeliver::Tostring(char *s)
{
	UINT_4 tmp = 0;
	UINT_2 tmp1 = 0;
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;

	THead::Headtostring(s);
	
	memcpy(s+i,user_number,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;
	memcpy(s+i,sp_number,SPNUMBER_LEN);
	i += SPNUMBER_LEN;

	tmp2 = tp_pid;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	tmp2 = tp_udhi;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	tmp2 = message_coding;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	tmp = htonl(message_length);
	memcpy(s+i,&tmp,sizeof(UINT_4));
	i += sizeof(UINT_4);

	memcpy(s+i,message_content,message_length);
	i += message_length;

	memcpy(s+i,reserve,RESERVE_LEN);
	i += RESERVE_LEN;

}

int TDeliver::Fromstring(const char *s)
{
	UINT_4 tmp = 0;
	UINT_2 tmp1 = 0;
	UINT_1 tmp2 = 0;
	UINT_1 tmp3 = 12;
	int i = SGIP_HEAD_LEN;
	int errno = 0;

	errno = THead::Headfromstring(s);
	if( errno != 0 )
		return errno;

/*
	if( user_number == NULL ){
		user_number = new char[CHARGENUMBER_LEN+1];

		sp_number = new char[SPNUMBER_LEN+1];

		reserve = new char[RESERVE_LEN+1];

		log_name = new char[USERINFO_LEN+1];

		log_passwd = new char[USERINFO_LEN+1];
	}
*/
		memset(user_number,0,CHARGENUMBER_LEN+1);
		memset(sp_number,0,SPNUMBER_LEN+1);
		memset(reserve,0,RESERVE_LEN+1);

	memcpy(user_number,s+i,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	memcpy(sp_number,s+i,SPNUMBER_LEN);
	i += SPNUMBER_LEN;

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	tp_pid = tmp2;
	i += sizeof(UINT_1);

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	tp_udhi = tmp2;
	i += sizeof(UINT_1);

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	if( tmp2 == 253 || tmp2 == 255 ){
		message_coding = tmp2;				//FAX or Voice
	}else{
		message_coding = ( tmp2 & tmp3 );	//get 2,3 bit 0,4,8
	} 
	i += sizeof(UINT_1);

	memcpy(&tmp,s+i,sizeof(UINT_4));
	message_length = ntohl(tmp);
	i += sizeof(UINT_4);

	tmp = THead::get_msg_len() - (message_length+DELIVER_LEN);
	if( tmp != 0 && tmp != EXT_LEN ){
		message_length = THead::get_msg_len() - ( DELIVER_LEN );
	}

	memcpy(message_content,s+i,message_length);
	i += message_length;

	if( message_coding == 253 || message_coding == 255 ){	//FAX or Voice
		memcpy(&tmp,message_content,sizeof(UINT_4) );
		e_cmd_id = ntohl(tmp);
		memcpy( &tmp1,message_content+16,sizeof(UINT_2) );
		e_ses_id = ntohs(tmp1);
	}

	memcpy(reserve,s+i,RESERVE_LEN);
	i += RESERVE_LEN;

	return 0;
}

TDeliverResp::~TDeliverResp()
{
//	delete []reserve;
}

void TDeliverResp::Display(ostream &os)
{
	if( log_mode == 2 ){
		os << "DeliverResp\t";
		THead::HeadDisplay(os);
		os << user_number << endl;
		os << (UINT_4)result << "\t";
		os << reserve << endl;
	}
}

void TDeliverResp::Tostring(char *s)
{
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;

	THead::Headtostring(s);

	memcpy(s+i,user_number,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;
	tmp2 = result;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);
	
}

int TDeliverResp::Fromstring(const char *s)
{
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;
	int errno = 0;

	errno = THead::Headfromstring(s);
	if( errno != 0 )
		return errno;

/*
	if( reserve == NULL ){
		reserve = new char[RESERVE_LEN+1];
	}
*/

	memset(reserve,0,RESERVE_LEN+1);

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	result = tmp2;
	i += sizeof(UINT_1);

	memcpy(reserve,s+i,RESERVE_LEN);
	
	return 0;
}

TReport::~TReport()
{
//	delete []user_number;
//	delete []reserve;
}

void TReport::Display(ostream &os)
{
	if( log_mode == 1 ){
		time_t now;
		time(&now);
		tm *aaa;
		aaa = localtime(&now);
		char ttt[20];
		sprintf(ttt,"%02d:%02d:%02d",aaa->tm_hour,aaa->tm_min,aaa->tm_sec);

		pthread_mutex_lock( &mutex_ofs_ls );

		os << "Report|\t" << ttt <<"\t64\t5\t";
		os << sub_seq_sid << "\t";
		os << sub_seq_time << "\t";
		os << sub_seq_num << "\t";
		os << (UINT_4)report_type << "\t";
		os << user_number << '\t' << resp_result << endl;
		pthread_mutex_unlock( &mutex_ofs_ls );

	}else if( log_mode == 2 ){
		os << "Report\t";
		THead::HeadDisplay(os);
		os << sub_seq_sid << "\t";
		os << sub_seq_time << "\t";
		os << sub_seq_num << "\t";
		os << (UINT_4)report_type << "\t";
		os << user_number << "\t";
		os << (UINT_4)state << "\t";
		os << (UINT_4)err_code << "\t";
		os << reserve << endl;
	}
}

void TReport::Tostring(char *s)
{
	UINT_4 tmp = 0;
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;

	THead::Headtostring(s);
	
	tmp = htonl(sub_seq_sid);
	memcpy(s+i,&tmp,sizeof(UINT_4));
	i += sizeof(UINT_4);

	tmp = htonl(sub_seq_time);
	memcpy(s+i,&tmp,sizeof(UINT_4));
	i += sizeof(UINT_4);

	tmp = htonl(sub_seq_num);
	memcpy(s+i,&tmp,sizeof(UINT_4));
	i += sizeof(UINT_4);

	tmp2 = report_type;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	memcpy(s+i,user_number,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	tmp2 = state;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	tmp2 = err_code;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	memcpy(s+i,reserve,RESERVE_LEN);

}

int TReport::Fromstring(const char *s)
{
	UINT_4 tmp = 0;
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;
	int errno = 0;

	errno = THead::Headfromstring(s);
	if( errno != 0 )
		return errno;

/*
	if( user_number == NULL ){
		user_number = new char[CHARGENUMBER_LEN+1];
		reserve = new char[RESERVE_LEN+1];
	}
*/
	memset(user_number,0,CHARGENUMBER_LEN+1);
	memset(reserve,0,RESERVE_LEN+1);

	memcpy(&tmp,s+i,sizeof(UINT_4));
	sub_seq_sid = ntohl(tmp);
	i += sizeof(UINT_4);

	memcpy(&tmp,s+i,sizeof(UINT_4));
	sub_seq_time = ntohl(tmp);
	i += sizeof(UINT_4);

	memcpy(&tmp,s+i,sizeof(UINT_4));
	sub_seq_num = ntohl(tmp);
	i += sizeof(UINT_4);

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	report_type = tmp2;
	i += sizeof(UINT_1);

	memcpy(user_number,s+i,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	state = tmp2;
	i += sizeof(UINT_1);

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	err_code = tmp2;
	i += sizeof(UINT_1);

	memcpy(reserve,s+i,RESERVE_LEN);

	return 0;
}

TReportResp::~TReportResp()
{
//	delete []reserve;
}

void TReportResp::Display(ostream &os)
{
	if( log_mode == 2 ){
		os << "ReportResp\t";
		THead::HeadDisplay(os);
		os << (UINT_4)result << "\t";
		os << reserve << endl;
	}
}

void TReportResp::Tostring(char *s)
{
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;

	THead::Headtostring(s);

	tmp2 = result;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	memcpy(s+i,reserve,RESERVE_LEN);
	
}

int TReportResp::Fromstring(const char *s)
{
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;
	int errno = 0;

	errno = THead::Headfromstring(s);
	if( errno != 0 )
		return errno;

/*
	if( reserve == NULL ){
		reserve = new char[RESERVE_LEN+1];
	}
*/

	memset(reserve,0,RESERVE_LEN+1);

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	result = tmp2;
	i += sizeof(UINT_1);

	memcpy(reserve,s+i,RESERVE_LEN);

	return 0;
	
}

TUserRpt::~TUserRpt()
{
	delete []sp_number;
	delete []user_number;
	delete []reserve;
}

void TUserRpt::Display(ostream &os)
{
	if( log_mode == 1 ){
		pthread_mutex_lock( &mutex_ofs_ls );
		os << "UserRpt\t";
		pthread_mutex_unlock( &mutex_ofs_ls );
		THead::HeadDisplay(os);
		pthread_mutex_lock( &mutex_ofs_ls );
		os << sp_number << "\t";
		os << user_number << "\t";
		os << (UINT_4)user_condition << "\t";
		os << reserve << endl;
		pthread_mutex_unlock( &mutex_ofs_ls );

	}
}

void TUserRpt::Tostring(char *s)
{
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;

	THead::Headtostring(s);
	
	memcpy(s+i,sp_number,SPNUMBER_LEN);
	i += SPNUMBER_LEN;
	memcpy(s+i,user_number,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	tmp2 = user_condition;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	memcpy(s+i,reserve,RESERVE_LEN);

}

int TUserRpt::Fromstring(const char *s)
{
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;
	int errno = 0;

	errno = THead::Headfromstring(s);
	if( errno != 0 )
		return errno;

	if( user_number == NULL ){
		sp_number = new char[SPNUMBER_LEN+1];
		memset(sp_number,0,SPNUMBER_LEN+1);
		user_number = new char[CHARGENUMBER_LEN+1];
		memset(user_number,0,CHARGENUMBER_LEN+1);
		reserve = new char[RESERVE_LEN+1];
		memset(reserve,0,RESERVE_LEN+1);
	}

	memcpy(sp_number,s+i,SPNUMBER_LEN);
	i += SPNUMBER_LEN;

	memcpy(user_number,s+i,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	user_condition = tmp2;
	i += sizeof(UINT_1);

	memcpy(reserve,s+i,RESERVE_LEN);

	return 0;
}

TUserRptResp::~TUserRptResp()
{
	delete []reserve;
}

void TUserRptResp::Display(ostream &os)
{
	if( log_mode == 2 ){
		os << "UserRptResp\t";
		THead::HeadDisplay(os);
		os << (UINT_4)result << "\t";
		os << reserve << endl;
	}
}

void TUserRptResp::Tostring(char *s)
{
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;

	THead::Headtostring(s);

	tmp2 = result;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	memcpy(s+i,reserve,RESERVE_LEN);
	
}

int TUserRptResp::Fromstring(const char *s)
{
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;
	int errno = 0;

	errno = THead::Headfromstring(s);
	if( errno != 0 )
		return errno;

	if( reserve == NULL ){
		reserve = new char[RESERVE_LEN+1];
		memset(reserve,0,RESERVE_LEN+1);
	}

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	result = tmp2;
	i += sizeof(UINT_1);

	memcpy(reserve,s+i,RESERVE_LEN);

	return 0;
	
}


TVFReport::~TVFReport()
{
}

void TVFReport::Display(ostream &os)
{
	if( log_mode == 1 ){
		time_t now;
		time(&now);
		tm *aaa;
		aaa = localtime(&now);
		char ttt[20];
		sprintf(ttt,"%02d:%02d:%02d",aaa->tm_hour,aaa->tm_min,aaa->tm_sec);
		
		pthread_mutex_lock( &mutex_ofs_tj );

		os << "VFReport\t" << ttt <<"\t" <<THead::get_msg_len() <<  "\t14\t";
		os << sub_seq_sid << "\t";
		os << sub_seq_time << "\t";
		os << sub_seq_num << "\t";
		os << (UINT_4)report_type << "\t";
		os << user_number << '\t' << resp_result << endl;
		pthread_mutex_unlock( &mutex_ofs_tj );

	}else if( log_mode == 2 ){
		os << "VFReport\t";
		THead::HeadDisplay(os);
		os << sub_seq_sid << "\t";
		os << sub_seq_time << "\t";
		os << sub_seq_num << "\t";
		os << (UINT_4)report_type << "\t";
		os << user_number << "\t";
		os << StartTime << "\t";
		os << EndTime << "\t";
		os << reserve << endl;
	}
}

void TVFReport::Tostring(char *s)
{
	UINT_4 tmp = 0;
	UINT_2 tmp1 = 0;
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;

	THead::Headtostring(s);
	
	tmp = htonl(sub_seq_sid);
	memcpy(s+i,&tmp,sizeof(UINT_4));
	i += sizeof(UINT_4);

	tmp = htonl(sub_seq_time);
	memcpy(s+i,&tmp,sizeof(UINT_4));
	i += sizeof(UINT_4);

	tmp = htonl(sub_seq_num);
	memcpy(s+i,&tmp,sizeof(UINT_4));
	i += sizeof(UINT_4);

	tmp = htonl(MuseId1);
	memcpy(s+i,&tmp,sizeof(UINT_4));
	i += sizeof(UINT_4);
	tmp = htonl(MuseId2);
	memcpy(s+i,&tmp,sizeof(UINT_4));
	i += sizeof(UINT_4);
	tmp = htonl(MuseId3);
	memcpy(s+i,&tmp,sizeof(UINT_4));
	i += sizeof(UINT_4);

	tmp1 = htons(ChannelId);
	memcpy(s+i,&tmp1,sizeof(UINT_2));
	i += sizeof(UINT_2);

	memcpy(s+i,Caller,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	memcpy(s+i,Called,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	memcpy(s+i,sp_number,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	tmp2 = report_type;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	memcpy(s+i,user_number,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	tmp2 = PushFlag;
	memcpy(s+i,&tmp2,sizeof(UINT_1));
	i += sizeof(UINT_1);

	tmp = htonl(Result);
	memcpy(s+i,&tmp,sizeof(UINT_4));
	i += sizeof(UINT_4);

	memcpy(s+i,BeginTime,SHORT_TIME_LEN);
	i += SHORT_TIME_LEN;

	memcpy(s+i,StartTime,SHORT_TIME_LEN);
	i += SHORT_TIME_LEN;

	memcpy(s+i,EndTime,SHORT_TIME_LEN);
	i += SHORT_TIME_LEN;

//	memcpy(s+i,reserve,RESERVE_LEN);

}

int TVFReport::Fromstring(const char *s)
{
	UINT_4 tmp = 0;
	UINT_2 tmp1 = 0;
	UINT_1 tmp2 = 0;
	int i = SGIP_HEAD_LEN;
	int errno = 0;

	errno = THead::Headfromstring(s);
	if( errno != 0 )
		return errno;

	memset(user_number,0,CHARGENUMBER_LEN+1);
	memset(Caller,0,CHARGENUMBER_LEN+1);
	memset(Called,0,CHARGENUMBER_LEN+1);
	memset(BeginTime,0,SHORT_TIME_LEN+1);
	memset(StartTime,0,SHORT_TIME_LEN+1);
	memset(EndTime,0,SHORT_TIME_LEN+1);
	memset(reserve,0,RESERVE_LEN+1);

	memcpy(&tmp,s+i,sizeof(UINT_4));
	sub_seq_sid = ntohl(tmp);
	i += sizeof(UINT_4);

	memcpy(&tmp,s+i,sizeof(UINT_4));
	sub_seq_time = ntohl(tmp);
	i += sizeof(UINT_4);

	memcpy(&tmp,s+i,sizeof(UINT_4));
	sub_seq_num = ntohl(tmp);
	i += sizeof(UINT_4);

	memcpy(&tmp,s+i,sizeof(UINT_4));
	MuseId1 = ntohl(tmp);
	i += sizeof(UINT_4);
	memcpy(&tmp,s+i,sizeof(UINT_4));
	MuseId2 = ntohl(tmp);
	i += sizeof(UINT_4);
	memcpy(&tmp,s+i,sizeof(UINT_4));
	MuseId3 = ntohl(tmp);
	i += sizeof(UINT_4);

	memcpy(&tmp1,s+i,sizeof(UINT_2));
	ChannelId = ntohs(tmp1);
	i += sizeof(UINT_2);

	memcpy(Caller,s+i,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	memcpy(Called,s+i,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	memcpy(sp_number,s+i,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	report_type = tmp2;
	i += sizeof(UINT_1);

	memcpy(user_number,s+i,CHARGENUMBER_LEN);
	i += CHARGENUMBER_LEN;

	memcpy(&tmp2,s+i,sizeof(UINT_1));
	PushFlag = tmp2;
	i += sizeof(UINT_1);

	memcpy(&tmp,s+i,sizeof(UINT_4));
	Result = tmp;
	i += sizeof(UINT_1);

	memcpy(BeginTime,s+i,SHORT_TIME_LEN);
	i += SHORT_TIME_LEN;

	memcpy(StartTime,s+i,SHORT_TIME_LEN);
	i += SHORT_TIME_LEN;

	memcpy(EndTime,s+i,SHORT_TIME_LEN);
	i += SHORT_TIME_LEN;

//	memcpy(reserve,s+i,RESERVE_LEN);

	return 0;
}
