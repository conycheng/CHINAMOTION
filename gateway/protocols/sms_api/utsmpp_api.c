/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

/*****************************************************************
 *	UTSMPP_API.C 	Create By Jeb		2003.02
 *
 *
 *
 *****************************************************************/

#include "sms_api.h"


int utsmpp_bind(int sock_fd, char *loginname, char *password, int bind_flag, int system_type, int version)
{
	int		i, res;
	int		log_len, pass_len, sms_len, body_len;
	char 	buf[256], temp[256], tt[5];

	res = -1;

	memset(buf, '\0', sizeof(buf));
	memset(temp, '\0', sizeof(temp));
	
	log_len = strlen(loginname);
	pass_len = strlen(password);

	memcpy(temp, loginname, log_len);
	memcpy(temp+log_len+1, password, pass_len);

	if( system_type>0 )
	{
		temp[log_len+pass_len+2] = system_type;
		temp[log_len+pass_len+4] =  16*(version/10)+version%10;
		body_len = log_len+pass_len+8;

	} else {

		temp[log_len+pass_len+3] = 16*(version/10)+version%10;
		body_len = log_len+pass_len+7;
	}

	sms_len = body_len+16;	

	Int2Hex(sms_len, tt);
	memcpy(buf, tt, 4);
	buf[7] = bind_flag;		// 1:BNDRCV	2:BNDTRN
	buf[15] = 1;

	memcpy(buf+16, temp, body_len);
	
	for(i=0; i<sms_len; i++)
		printf(" Bind[%02d] = 0x%02X\n", i, (unsigned char)buf[i]);

	res = Write_Msg(sock_fd, buf, sms_len, 30);

	if( res>0 )
	{
		res = Read_Msg(sock_fd, buf, 300, 30);

		if( res>0 )	
		{
			for(i=0; i<res; i++)
				printf(" Bind_Resp[%02d] = 0x%02X\n", i, (unsigned char)buf[i]);

			for(i=8; i<12; i++)
				tt[i-8] = buf[i];
			tt[4] = 0;

			res = Hex2Int(tt);
			
			return res;

		}else
			return -1;

	}else
		return -1;

}

int utsmpp_unbind_resp(int sock_fd, char *str)
{
	int		i, res;
	char	temp[50], tt[5];
	
	res = -1;

	memset(temp, '\0', sizeof(temp));

	temp[3] = 16;
	temp[4] = 0x80;
	temp[7] = 6;
	
	memcpy(temp+12, str, 4);

	if (debug_flag)
		for(i=0; i<16; i++)
			printf(" utsmpp_unbind_resp[%d] = 0x%02X\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 16, 60);
	
	return res;

}

int utsmpp_enquire(int sock_fd )
{

	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 16;
	temp[7] = 0x15;
	
	if( debug_flag )
		for(i=0; i<16; i++)
			printf(" qry_link[%02d] = 0x%02x\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 16, 60);
			
	return res;
}

int utsmpp_enquire_resp(int sock_fd, char *str)
{

	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));
	
	temp[3] = 16;
	temp[4] = 0x80;
	temp[7] = 0x15;
	memcpy(temp+12, str, 4);

	res = Write_Msg(sock_fd, temp, 16, 60);
			
	return res;
}

int utsmpp_unbind(int sock_fd)
{
	int		i, res;
	char	temp[50], tt[5];
	
	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 16;
	temp[7] = 6;

	if (debug_flag)
		for(i=0; i<16; i++)
			printf(" utsmpp_unbind[%d] = 0x%02X\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 16, 5);
	
	return res;
}

int utsmpp_deliver_resp(int sock_fd, char *str)
{

	int		i, res;
    char    temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 17;
	temp[4] = 0x80;
	temp[7] = 0x05;

	memcpy(temp+12, str, 4);
	
	if( debug_flag )
	for(i=0; i<17; i++)
		printf(" deliver_resp[%02d] = 0x%02X\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 17, 60);
	
	return res;
}


int utsmpp_submit(
	int	sock_fd,						/* Socket 描述符 */
	unsigned int  sequence_id,			/* 流水号 */
	char *service_type,					/* 业务类型 */
	unsigned char s_ton,
	unsigned char s_npi,
 	char *source_addr,					/* SP服务代码 */
	unsigned char d_ton,
	unsigned char d_npi,
 	char *destination_addr, 			/* 接收号码 */
	unsigned char esm_class,			/* 短信类型 */
	unsigned char protocol_id,			/* PAS协议类型 */
	unsigned char priority,				/* 优先级 */
	char *valid_time,           		/* 存活时间，格式为YYMMDDhhmmss */
	char *at_time,              		/* 发送时间，格式为YYMMDDhhmmss */
	unsigned char registered_delivery, 	/* 是否需要状态确认,0=no 1=yes */ 
	unsigned char replace,				/* 替换标志 */
	unsigned char data_coding, 			/* 消息格式 0,1,2,3 */
	unsigned char default_msg_id, 		/* 预定义消息ID */
	unsigned char sm_length, 			/* 消息长度 */
	char *short_message 				/* 消息内容 */
)
{
	int		i, n, res, len, sms_len, body_len, ser_len, v_len, a_len;
	char	buf[512], temp[512], tt[5], v_time[64], a_time[64];

	res = -1;

	if( sm_length>120 )
		sm_length = 120;

	memset(temp, '\0', sizeof(temp));
	memset(buf, '\0', sizeof(buf));
	
	ser_len = strlen(service_type);
	
	if( ser_len>6 )
		ser_len=6;

	if( ser_len>0 )
	{
		memcpy(temp, service_type, ser_len);
		temp[ser_len+1] = s_ton;
 		temp[ser_len+2] = s_npi;
  		memcpy(temp+ser_len+3, source_addr, strlen(source_addr));
  		len = strlen(source_addr) + ser_len+4;
	} else {

		temp[1] = s_ton;
 		temp[2] = s_npi;
  		memcpy(temp+3, source_addr, strlen(source_addr));
  		len = strlen(source_addr) + 4;
	}

    temp[len] = d_ton;
	len++;
	temp[len] = d_npi;
	len++;
	memcpy(temp+len, destination_addr, strlen(destination_addr));

	len+=strlen(destination_addr)+1;
	
	temp[len] = esm_class;		//esm_class
	len++;
	temp[len] = protocol_id;	//protocol id
	len++;
	temp[len] = priority;		//priority_flag
	len++;

 	v_len = strlen(valid_time);
    a_len = strlen(at_time);

	if( a_len==12 )
	{
		strcpy(a_time, at_time);
		strcat(a_time, "032+");
		memcpy(temp+len, a_time, strlen(a_time));
		len+=17;
	}else
		len++;

	if( v_len==12 )
	{
		strcpy(v_time, valid_time);
		strcat(v_time, "032+");
		memcpy(temp+len, v_time, strlen(v_time));
		len+=17;
	}else
		len++;

	temp[len] = registered_delivery;
	len++;
	temp[len] = replace;
	len++;
	temp[len] = data_coding;	//Data_Codeing
	len++;
	temp[len] = default_msg_id;
	len++;
	temp[len] = sm_length;
	len++;
	memcpy(temp+len, short_message, sm_length);
	
	body_len = len+sm_length;
	sms_len = body_len+16;

	Int2Hex(sms_len, tt);
	memcpy(buf, tt, 4);
	buf[7] = 4;
	
	Int2Hex(sequence_id, tt);
	memcpy(buf+12, tt, 4);
	
	
	memcpy(buf+16, temp, body_len);
	
	if( debug_flag )
	for(i=0; i<sms_len; i++)
		printf(" submit[%03d] = 0x%02X\n", i, (unsigned char)buf[i]);

	res = Write_Msg(sock_fd, buf, sms_len, 60);

	return res;

}


int utsmpp_deliver(int sock_fd, char *st, char *src, char *dest, char *o_msg, char *msg, int timeout)
{
	int		i, n, res;
	int		fmt_id, base_len, esm_class;
	int		msg_len, cmd_id, cmd_status, seq_no;

	char	msglen[5], cmdid[5], cmdstatus[5], seqno[5];
	char	msg_id[9], sm_buf[512], content[512], buf[512];
	char	do_time[15], submit_time[15], stat[10], smcmsg_id[25];
	
	res = -1;

	strcpy(st, " ");
 	strcpy(src, " ");
    strcpy(dest, " ");
	strcpy(o_msg, " ");
	strcpy(msg, " ");
	
	memset(msglen, '\0', 5);
	memset(cmdid, '\0', 5);
	memset(cmdstatus, '\0', 5);
	memset(seqno, '\0', 5);
	memset(sm_buf, '\0', sizeof(sm_buf));

   	n = Read_Msg(sock_fd, sm_buf, 16, timeout);
	
	if( debug_flag )
		for(i=0; i<n; i++)
			printf(" H[%02d] = 0x%02X\n", i, (unsigned char)sm_buf[i]);

   	if( n==16 )
	{

		memcpy(msglen, sm_buf, 4);
		memcpy(cmdid, sm_buf+4, 4);
		memcpy(cmdstatus, sm_buf+8, 4);
		memcpy(seqno, sm_buf+12, 4);

	  	msg_len = Hex2Int(msglen)-16;
	  	cmd_id = Hex2Int(cmdid);
		cmd_status = Hex2Int(cmdstatus);
		seq_no = Hex2Int(seqno);
		
		if( msg_len<0 )
			return -1;

		if( msg_len>0 )
		{
			memset(sm_buf, '\0', sizeof(sm_buf));
    		n = Read_Msg(sock_fd, sm_buf, msg_len, timeout);

    		if( n>0 )
			{
				base64encode(sm_buf, o_msg, n);
				
				if( debug_flag )
				for(i=0; i<n; i++)
					printf(" B[%03d] = 0x%02X\n", i, (unsigned char)sm_buf[i]);

			}else
				return -1;

		}
				
		switch( cmd_id )
		{
			case UNBIND:
				utsmpp_unbind_resp(sock_fd, seqno);
				res = -8006;
				break;

			case UNBIND_RESP:
				res = -8006;
				break;

			case ENQUIRE_LINK:
				strcpy(st, "E");
				strcpy(src, " ");
				strcpy(dest, " ");
				strcpy(o_msg, " ");
				strcpy(msg, " ");
				res = utsmpp_enquire_resp(sock_fd, seqno);	
				res = 8015;
				break;

			case SUBMIT_SM_RESP: //短信提交应答

				if( n>1 )
				{
					if( n>8 )
						n=8;
					else
						n--;

					for(i=0; i<n; i++)
						msg_id[i] = sm_buf[i];
					msg_id[n] = 0x00;

					sprintf(smcmsg_id, "%d", Octet2Int(msg_id));

					if (debug_flag)
					{
					 	printf(" s cmd_status = %d--\n", cmd_status);
						printf(" s seq_no = %d--\n", seq_no);
						printf(" s smcmsg_id = %s!\n", smcmsg_id);
					}

					strcpy(st, "A");
					sprintf(msg, "%d:%d:%s", cmd_status, seq_no, smcmsg_id);
				} else {

					if (debug_flag)
					{
						printf(" s read msg n = %d--\n", n);
					 	printf(" s cmd_status = %d--\n", cmd_status);
						printf(" s seq_no = %d--\n", seq_no);
					}

					strcpy(st, "A");
					sprintf(msg, "%d:%d:%s", cmd_status, seq_no, "0000000000");

				}

				res = msg_len+16;
				break;

			case DELIVER_SM: //短信下发
				getsubparam(sm_buf, 2, src, 0x00);
				getsubparam(sm_buf, 3, dest, 0x00);

				//base_len 定位esm_class
				base_len = 1+strlen(src)+1+strlen(dest)+1;

				fmt_id = 0;
				fmt_id = (unsigned char)sm_buf[base_len+7];

				msg_len = 0;
				msg_len = (unsigned char)sm_buf[base_len+9];
				esm_class = (unsigned char)sm_buf[base_len];

				cut_ctl(src);
				cut_ctl(dest);

				if( esm_class==0 )
				{
					for(i=base_len+10; i<base_len+10+msg_len; i++)
						content[i-base_len-10] = sm_buf[i];
					content[msg_len] = 0;

					if( fmt_id==2 )
						UNI_GBK(content, msg_len);

					if( debug_flag )
					{
						printf(" s src = %s!\n", src);
					    printf(" s dest = %s!\n", dest);
						printf(" content = %s!\n", content);
					}
					
					strcpy(st, "B");
					strcpy(msg, content);
				}

				if( esm_class==4 )
				{

					for(i=base_len+10; i<base_len+msg_len; i++)
						content[i-base_len-10] = sm_buf[i];
					content[msg_len] = 0;
					
					if( debug_flag )
					{
						printf(" s src = %s!\n", src);
					    printf(" s dest = %s!\n", dest);
						printf(" content = %s!\n", content);
					}

					str_bb(content);

					getsubparam(content, 2, smcmsg_id, ':');
					getsubparam(content, 9, submit_time, ':');
					getsubparam(content, 12, do_time, ':');
					getsubparam(content, 14, stat, ':');

					cutsp(smcmsg_id);
					cutsp(submit_time);
					cutsp(do_time);
					cutsp(stat);

					strcpy(st, "C");
					sprintf(msg, "20%s00:20%s00:%s:%s",submit_time, do_time, stat, smcmsg_id);

				}	

    			res = utsmpp_deliver_resp(sock_fd, seqno);
				if( res>0 )
					res = n+16;

				break;
			
			case ENQUIRE_LINK_RESP:
				strcpy(st, "E");
				strcpy(src, " ");
				strcpy(dest, " ");
				strcpy(o_msg, " ");
				strcpy(msg, " ");
				res = 16;
				break;

			case GENERIC_NACK:
				strcpy(st, "E");
				strcpy(src, " ");
				strcpy(dest, " ");
				strcpy(o_msg, " ");
				strcpy(msg, " ");
				res = 8000;
				break;

			default:
				res = -8000;
				break;

		}
		
		return res;

  	} else 
		return -16;

}

/* End */


