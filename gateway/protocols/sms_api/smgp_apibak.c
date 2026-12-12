/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

/*****************************************************************
 *	SMGP-API.C 	Create By Jeb		2002.08
 *
 * 
 * 
 *****************************************************************/

#include "sms_api.h"


int smgp_bind(int sock_fd, char *loginname, char *password, int loginmode, int version, int len0)
{

	int		i, res;
	int		log_len, pass_len, sms_len, body_len, md5_len;
	char 	buf[256], md5buf[100], temp[256], tt[5], Dige[16];
	
	res = -1;

	memset(buf, '\0', sizeof(buf));
	memset(temp, '\0', sizeof(temp));
	memset(md5buf, '\0', sizeof(md5buf));

	log_len = strlen(loginname);
	pass_len = strlen(password);

	memcpy(md5buf, loginname, log_len);
	memcpy(md5buf+log_len+len0, password, pass_len);
	memcpy(md5buf+log_len+len0+pass_len, "1111111111", 10);
		
	md5_len = log_len+pass_len+len0+10;

  	Md5HashBuffer(Dige, md5buf, md5_len);

	/*1111111111*/
/*
	timest[0] = 0x42;
	timest[1] = 0x3A;
	timest[2] = 0x35;
	timest[3] = 0xC7;
*/

	tt[0] = 0x42;
	tt[1] = 0x3A;
	tt[2] = 0x35;
	tt[3] = 0xC7;
	tt[4] = 0x00;	

	memcpy(temp, loginname, log_len);
	memcpy(temp+8, Dige, 16);
	temp[24] = loginmode;
	memcpy(temp+25, tt, 4);
	temp[29] = 16*(version/10)+version%10;

	sms_len = 42;
	body_len = 30;

	Int2Hex(sms_len, tt);
	memcpy(buf, tt, 4);
	buf[7] = 1;
	buf[11] = 1;
	
	memcpy(buf+12, temp, body_len);
	
    for(i=0; i<sms_len; i++)
	    printf(" Bind[%02d] = 0x%02X\n", i, (unsigned char)buf[i]);

	res = Write_Msg(sock_fd, buf, sms_len, 60);

	if( res>0 )
	{
		res = Read_Msg(sock_fd, buf, 300, 60);

		for(i=0; i<res; i++)
			printf(" Bind_Resp[%02d] = 0x%02X\n", i, (unsigned char)buf[i]);

		if( res==33 )
		{
			for(i=12; i<16; i++)
				tt[i-12] = buf[i];
			tt[4] = 0;

			res = Hex2Int(tt);
			return res;
		}
	}

	return -1;
}


int smgp_enquire(int sock_fd)
{

	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 12;
	temp[7] = 4;

	res = Write_Msg(sock_fd, temp, 12, 60);
	
	return res;

}

int smgp_enquire_resp(int sock_fd, char *str)
{

	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 12;
	temp[4] = 0x80;
	temp[7] = 4;
	memcpy(temp+8, str, 4);

	res = Write_Msg(sock_fd, temp, 12, 60);
	
	return res;
}

int smgp_unbind(int sock_fd)
{
	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 12;
	temp[7] = 6;
	
	if (debug_flag)
		for(i=0; i<12; i++)
			printf(" smgp_unbind[%d] = 0x%02X\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 12, 60);
	
	return res;

}

int smgp_unbind_resp(int sock_fd, char *str)
{
	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 12;
	temp[4] = 0x80;
	temp[7] = 6;
	
	memcpy(temp+8, str, 4);

	if (debug_flag)
		for(i=0; i<12; i++)
			printf(" smgp_unbind_resp[%d] = 0x%02X\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 12, 60);
	
	return res;

}

int smgp_deliver_resp(int sock_fd, char *seqno, char *msg_id)
{

	int		i, res;
	char	temp[50], tt[5];
	
	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 26;
	temp[4] = 0x80;
	temp[7] = 0x03;

	memcpy(temp+8, seqno, 4);
	memcpy(temp+12, msg_id, 10);

	res = Write_Msg(sock_fd, temp, 26, 60);

	return res;
}

int smgp_submit(
	int	sock_fd,						/* Socket 描述符 */
	unsigned int  sequence_id,	        /* message ID */
	unsigned char msgtype,				/* 短消息类型（1=取消订阅，2=订阅请求，3=点播，4=订阅，5=交互式订阅，6=查询，其他保留） */
 	unsigned char needreport,  	/* 是否要求状态报告 0不要求 1要求 */
 	unsigned char msg_level,    /* 发送优先级（从0到9）*/
 	char *service_id,           /* 业务类型 */
 	char *fee_type, 			/* 00免费 01按条收费 02包月 03封顶 */
	char *fee_code,				/* 资费代码（单位为分）*/
	char *fixed_fee,			/* 包月费(封顶费)（单位为分）*/
 	unsigned char msg_fmt,      /* 消息格式 0,3,4,8,15, .. */
	char *valid_time,           /* 存活时间，格式为YYMMDDhhmmss */
	char *at_time,          	/* 发送时间，格式为YYMMDDhhmmss */
 	char *src_terminal_id,      /* 短消息发送用户号码 */
 	char *fee_terminal_id,		/* 计费用户号码 */
 	char *dest_terminal_id,     /* 短消息接收号码 */
 	unsigned char msg_length,   /* 消息长度 */
 	char *msg_content           /* 消息内容 */
)
{

	int		i, res, len, sms_len, body_len, v_len, a_len;
	char	buf[512], temp[512], tt[5], v_time[64], a_time[64];
	
	res = -1;

	if (msg_length>252)
		msg_length = 252;

	memset(temp, '\0', sizeof(temp));
	memset(buf, '\0', sizeof(buf));
	
	body_len  = 135+msg_length;
	sms_len = body_len+12;
	
	temp[0] = msgtype;
	temp[1]  = needreport;
	temp[2] =  msg_level;

	memcpy(temp+3, service_id, strlen(service_id));
	memcpy(temp+13, fee_type, strlen(fee_type));
	memcpy(temp+15, fee_code, strlen(fee_code));
	memcpy(temp+21, fixed_fee, strlen(fixed_fee));
	
	temp[27] = msg_fmt;
	
	v_len = strlen(valid_time);
	a_len = strlen(at_time);
	
	if( v_len==12 )
	{
		strcpy(v_time, valid_time);
		strcat(v_time, "032+");
		memcpy(temp+28, v_time, strlen(v_time));
	}

	if( a_len==12 )
	{
		strcpy(a_time, at_time);
		strcat(a_time, "032+");
		memcpy(temp+45, a_time, strlen(a_time));
	}

	memcpy(temp+62, src_terminal_id, strlen(src_terminal_id));
	memcpy(temp+83, fee_terminal_id, strlen(fee_terminal_id));

	temp[104] = 1;	/* 短消息接收号码总数 */
	memcpy(temp+105, dest_terminal_id, strlen(dest_terminal_id));
	temp[126] = msg_length;  /* 短消息长度 */
	memcpy(temp+127, msg_content, msg_length);
	
	Int2Hex(sms_len, tt);
	memcpy(buf, tt, 4);
	buf[7] = 2;
	
	Int2Hex(sequence_id, tt);
	memcpy(buf+8, tt, 4);
	
	memcpy(buf+12, temp, body_len);

	if( debug_flag )
	for(i=0; i<sms_len; i++)
		printf(" Submit[%03d] = 0x%02X\n", i, (unsigned char)buf[i]);

	res = Write_Msg(sock_fd, buf, sms_len, 60);
	
	return res;
}


int smgp_deliver(int sock_fd, char *st, char *src, char *dest, char *o_msg, char *msg, int timeout)
{
	int		i, n, res;
	int		fmt_id, reg_id;
	int		msg_len, cmd_id, seq_no;
	char	msglen[5], cmdid[5], seqno[5], tt[5];

	char	sm_buf[512], msg_id[15], content[512];
	char	do_time[15], submit_time[15], stat[10], smcmsg_id[25];
	
	res  = -1;

	strcpy(st, " ");
	strcpy(src, " ");
	strcpy(dest, " ");
	strcpy(o_msg, " ");
	strcpy(msg, " ");
	
	memset(msglen, '\0', sizeof(msglen));
	memset(cmdid, '\0', sizeof(cmdid));
	memset(seqno, '\0', sizeof(seqno));
	memset(sm_buf, '\0', sizeof(sm_buf));

   	n = Read_Msg(sock_fd, sm_buf, 12, timeout);
	
	if( debug_flag )
		for(i=0; i<n; i++)
			printf(" head [%02d] = 0x%02X\n", i, (unsigned char)sm_buf[i]);

   	if( n==12 )
	{

		memcpy(msglen, sm_buf, 4);
		memcpy(cmdid, sm_buf+4, 4);
		memcpy(seqno, sm_buf+8, 4);
		
		msg_len = Hex2Int(msglen)-12;
		cmd_id = Hex2Int(cmdid);
		seq_no = Hex2Int(seqno);
		
		if( msg_len<0 )
			return -1;

		if( msg_len>0 )
		{
			memset(sm_buf, '\0', sizeof(sm_buf));
   			n=Read_Msg(sock_fd, sm_buf, msg_len, timeout);

   			if( n>0 )
			{
				base64encode(sm_buf, o_msg, n);

				if( debug_flag )
        		for(i=0; i<n; i++)
           			printf(" B[%03d]--0x%02X\n", i, (unsigned char)sm_buf[i]);

			}else
				return -1;
		}
		
		switch( cmd_id )
		{

			case SMGP_EXIT:
				cmpp_unbind_resp(sock_fd, seqno);
				res = -1;
				break;

			case SMGP_EXIT_RESP:
				res = -1;
				break;

			case SMGP_SUBMIT_RESP:	//提交短信应答
				
				for(i=0; i<10; i++)
					smcmsg_id[i] = sm_buf[i];
				smcmsg_id[10] = 0;

		     	for(i=10; i<14; i++)
					tt[i-10] = sm_buf[i];
				tt[4] = 0;
				res = Hex2Int(tt);

				strcpy(st, "A");
				sprintf(msg, "%d:%d:%s", res, seq_no, smcmsg_id);
				
				res = msg_len+12;
				break;


			case SMGP_ACTIVE_TEST:	//激活测试
				strcpy(st, "E");
				strcpy(src, " ");
				strcpy(dest, " ");
				strcpy(o_msg, " ");
				strcpy(msg, " ");
				res = smgp_enquire_resp(sock_fd, seqno);
				break;

			case SMGP_DELIVER:	//短信下发

				reg_id = (unsigned char)sm_buf[10];
				fmt_id = (unsigned char)sm_buf[11];
	  			msg_len = (unsigned char)sm_buf[68];
				
				for(i=0; i<10; i++)
					msg_id[i] = sm_buf[i];
				msg_id[10] = 0;

				if( reg_id==0 )	//非状态报告
				{
					for(i=26; i<47; i++)
						src[i-26] = sm_buf[i];
					src[21] = 0;

					for(i=47; i<68; i++)
						dest[i-47] = sm_buf[i];
					dest[21] = 0;

					for(i=69; i<69+msg_len; i++)
						content[i-69] = sm_buf[i];
					content[msg_len] = 0;

					if( fmt_id==8 )
						UNI_GBK(content, msg_len);
					
					strcpy(st, "B");
					strcpy(msg, content);

				}

				if( reg_id==1 )	//状态报告
				{

					for(i=69; i<79; i++)
						smcmsg_id[i-69] = sm_buf[i];
					smcmsg_id[10] = 0;
				
					for(i=85; i<95; i++)
						submit_time[i-85] = sm_buf[i];
					submit_time[10] = 0;
		
					for(i=95; i<105; i++)
						do_time[i-95] = sm_buf[i];
					do_time[10] = 0;
		
					for(i=105; i<112; i++)
						stat[i-105] = sm_buf[i];
					stat[7] = 0;


					if( debug_flag )
						printf(" msgid = %s!\n", smcmsg_id);

					strcpy(st, "C");

					sprintf(msg, "20%s00:20%s00:%s:%s",submit_time, do_time, stat, smcmsg_id);

				}	

				res = smgp_deliver_resp(sock_fd, seqno, msg_id);
				break;
			
			case SMGP_ACTIVE_TEST_RESP:
				strcpy(st, "E");
				strcpy(src, " ");
				strcpy(dest, " ");
				strcpy(o_msg, " ");
				strcpy(msg, " ");
				res = msg_len+12;
				break;

			default:
				res = -1;
				break;

      	}
		
		if (res>0)
			res = msg_len+12;

		return res;


	} else
		return -1;

}

/* End */

