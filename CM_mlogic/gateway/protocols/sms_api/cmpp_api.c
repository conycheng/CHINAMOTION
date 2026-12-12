/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

/*****************************************************************
 *	CMPP-API.C 	Create By Jeb		2002.05
 *
 *
 *
 *****************************************************************/

#include "sms_api.h"


int cmpp_bind(int sock_fd, char *loginname, char *password, int version, int len0)
{
	//loginname000000000password1111111111";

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
	memcpy(temp+6, Dige, 16);
	temp[22] = 16*(version/10)+version%10;
	memcpy(temp+23, tt, 4);
	
	sms_len = 39;
	body_len = 27;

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


		if( res>0 )
		{
			res = (unsigned char)buf[12];
			return res;
		}

		return -1;
	}

	return -1;

}


int cmpp_enquire(int sock_fd)
{

	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 12;
	temp[7] = 8;

	if( debug_flag )
		for(i=0; i<12; i++)
			printf(" qry_link[%02d] = 0x%02X\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 12, 60);
	
	return res;

}

int cmpp_enquire_resp(int sock_fd, char *str)
{

	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 13;
	temp[4] = 0x80;
	temp[7] = 8;
	memcpy(temp+8, str, 4);

	if( debug_flag )
		for(i=0; i<13; i++)
			printf(" qry_link_resp[%02d] = 0x%02X\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 13, 60);
	
	return res;
}

int cmpp_unbind(int sock_fd)
{
	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 12;
	temp[7] = 2;

	if( debug_flag )
		for(i=0; i<12; i++)
			printf(" cmpp_unbind[%d] = 0x%02X\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 12, 5);
	
	return res;

}

int cmpp_unbind_resp(int sock_fd, char *str)
{
	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 12;
	temp[4] = 0x80;
	temp[7] = 2;
	
	memcpy(temp+8, str, 4);

	if( debug_flag )
		for(i=0; i<12; i++)
			printf(" cmpp_unbind_resp[%d] = 0x%02X\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 12, 60);
	
	return res;

}

int cmpp_deliver_resp(int sock_fd, char *seqno, char *msg_id)
{

	int		i, res;
	char	temp[50], tt[5];
	
	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 21;
	temp[4] = 0x80;
	temp[7] = 0x05;

	memcpy(temp+8, seqno, 4);
	memcpy(temp+12, msg_id, 8);

	res = Write_Msg(sock_fd, temp, 21, 60);

	return res;
}

int cmpp_submit(
	int	sock_fd,						/* Socket 描述符 */
	unsigned int  sequence_id,	        /* message ID */
 	unsigned char registered_delivery,  /* 是否需要状态确认,0=no 1=yes 3=smc */
 	unsigned char msg_level,    /* 消息级别 */
 	char *service_id,           /* 业务代码 */
 	unsigned char fee_usertype, /* 计费用户类型 0=dest 1=src 2=sp 3=无效 */
 	char	*fee_terminal_id,	/* 被计费号码 */
	unsigned char tp_pid,		/*				*/
 	unsigned char tp_udhi,		/* 短信类型 */
 	unsigned char msg_fmt,      /* 消息格式 0,3,4,8,15,245 .. */
 	char *msg_src,              /* 消息来源 SP_ID 企业代码 */
 	char *feetype,              /* 01=免费 02=按条 03=包月 04=封顶 05=SP收费 */
 	char *feecode,              /* 资费代码，以分为单位 */
	char *valid_time,           /* 存活时间，格式为YYMMDDhhmmss */
	char *at_time,          	/* 发送时间，格式为YYMMDDhhmmss */
 	char *src_terminal_id,      /* SP服务代码 */
 	char *dest_terminal_id,     /* 接收手机号码 */
 	unsigned char msg_length,   /* 消息长度 */
 	char *msg_content           /* 消息内容 */
)
{

	int		i, res, len, sms_len, body_len, v_len, a_len;
	char	buf[512], temp[512], tt[5], v_time[64], a_time[64];
	
	res = -1;

	if( msg_length>140 )
		msg_length= 140;

	memset(temp, '\0', sizeof(temp));
	memset(buf, '\0', sizeof(buf));
	
	body_len  = 147+msg_length;
	sms_len = body_len+12;

	temp[8] = 1;
	temp[9] = 1;
	temp[10] = registered_delivery;
	temp[11] = msg_level;
	memcpy(temp+12, service_id, strlen(service_id));
	
	temp[22] = fee_usertype;

	if( strlen(fee_terminal_id)>10 )
		memcpy(temp+23, fee_terminal_id, strlen(fee_terminal_id));
	
	temp[44] = tp_pid;
	temp[45] = tp_udhi;
	temp[46] = msg_fmt;
	memcpy(temp+47, msg_src, strlen(msg_src));
	memcpy(temp+53, feetype, strlen(feetype));
	memcpy(temp+55, feecode, strlen(feecode));
	
	v_len = strlen(valid_time);
	a_len = strlen(at_time);
	
	if( v_len==12 )
	{
		strcpy(v_time, valid_time);
		strcat(v_time, "032+");
		memcpy(temp+61, v_time, strlen(v_time));
	}

	if( a_len==12 )
	{
		strcpy(a_time, at_time);
		strcat(a_time, "032+");
		memcpy(temp+78, a_time, strlen(a_time));
	}

/*
	memcpy(temp+61, valid_time, strlen(valid_time));
	memcpy(temp+78, at_time, strlen(at_time));
*/

	memcpy(temp+95, src_terminal_id, strlen(src_terminal_id));
	temp[116] = 1;
	memcpy(temp+117, dest_terminal_id, strlen(dest_terminal_id));
	temp[138] = msg_length;
	memcpy(temp+139, msg_content, msg_length);
	
	Int2Hex(sms_len, tt);
	memcpy(buf, tt, 4);
	buf[7] = 4;
	
	Int2Hex(sequence_id, tt);
	memcpy(buf+8, tt, 4);
	
	memcpy(buf+12, temp, body_len);
	
	if( debug_flag )
		for(i=0; i<sms_len; i++)
			printf(" Submit[%03d] = 0x%02X\n", i, (unsigned char)buf[i]);

	res = Write_Msg(sock_fd, buf, sms_len, 60);
	
	return res;
}

int cmpp_submit_multi(
	int	sock_fd,						/* Socket 描述符 */
	unsigned int  sequence_id,	        /* message ID */
 	unsigned char registered_delivery,  /* 是否需要状态确认,0=no 1=yes 3=smc */
 	unsigned char msg_level,    /* 消息级别 */
 	char *service_id,           /* 业务代码 */
 	unsigned char fee_usertype, /* 计费用户类型 0=dest 1=src 2=sp 3=无效 */
 	char	*fee_terminal_id,	/* 被计费号码 */
	unsigned char tp_pid,		/*				*/
 	unsigned char tp_udhi,		/* 短信类型 */
 	unsigned char msg_fmt,      /* 消息格式 0,3,4,8,15,245 .. */
 	char *msg_src,              /* 消息来源 SP_ID 企业代码 */
 	char *feetype,              /* 01=免费 02=按条 03=包月 04=封顶 05=SP收费 */
 	char *feecode,              /* 资费代码，以分为单位 */
	char *valid_time,           /* 存活时间，格式为YYMMDDhhmmss */
	char *at_time,          	/* 发送时间，格式为YYMMDDhhmmss */
 	char *src_terminal_id,      /* SP服务代码 */
	unsigned char user_multi,   /* 接收用户数量 */
 	char *dest_terminal_id,     /* 接收手机号码 */
 	unsigned char msg_length,   /* 消息长度 */
 	char *msg_content           /* 消息内容 */
)
{

	int		i, res, len, sms_len, body_len, dest_len, mul_len, v_len, a_len;
	char	buf[40000], temp[3000], tt[5], v_time[64], a_time[64];
	char    dest_tmp[30], dest_multi[3000];

	res = -1;

	if (msg_length>140)
		msg_length= 140;

	memset(temp, 0, sizeof(temp));
	memset(buf, 0, sizeof(buf));
	
	temp[8] = 1;
	temp[9] = 1;
	temp[10] = registered_delivery;
	temp[11] = msg_level;
	memcpy(temp+12, service_id, strlen(service_id));
	
	temp[22] = fee_usertype;

	if( strlen(fee_terminal_id)>10 )
		memcpy(temp+23, fee_terminal_id, strlen(fee_terminal_id));
	
	temp[44] = tp_pid;
	temp[45] = tp_udhi;
	temp[46] = msg_fmt;
	memcpy(temp+47, msg_src, strlen(msg_src));
	memcpy(temp+53, feetype, strlen(feetype));
	memcpy(temp+55, feecode, strlen(feecode));
	
	v_len = strlen(valid_time);
	a_len = strlen(at_time);
	
	if( v_len==12 )
	{
		strcpy(v_time, valid_time);
		strcat(v_time, "032+");
		memcpy(temp+61, v_time, strlen(v_time));
	}

	if( a_len==12 )
	{
		strcpy(a_time, at_time);
		strcat(a_time, "032+");
		memcpy(temp+78, a_time, strlen(a_time));
	}

	memcpy(temp+95, src_terminal_id, strlen(src_terminal_id));
	
	if (user_multi==1)
	{
		temp[116] = 1;
		memcpy(temp+117, dest_terminal_id, strlen(dest_terminal_id));

		temp[138] = msg_length;
		len = 139;

	} else {
		
		temp[116] = user_multi;
		memset(dest_multi, 0, sizeof(dest_multi));

		for(i=0; i<user_multi; i++)
		{
			memset(dest_tmp, 0, sizeof(dest_tmp));
			getsubparam(dest_terminal_id, i+1, dest_tmp, ',');
			cutsp(dest_tmp);
			dest_len = 0;
			dest_len = strlen(dest_tmp);
			memcpy(dest_multi+21*i, dest_tmp, dest_len);
		}

		len = 117;
		mul_len = 21*user_multi;
		memcpy(temp+len, dest_multi, mul_len);

		len+=mul_len;

		temp[len] = msg_length;
		len++;
	}
	
	memcpy(temp+len, msg_content, msg_length);
	
	body_len = len+msg_length+8;
	sms_len = body_len+12;

	Int2Hex(sms_len, tt);
	memcpy(buf, tt, 4);
	buf[7] = 4;
	
	Int2Hex(sequence_id, tt);
	memcpy(buf+8, tt, 4);
	
	memcpy(buf+12, temp, body_len);
	
	if (debug_flag)
		for(i=0; i<sms_len; i++)
			printf(" Submit[%03d] = 0x%02X\n", i, (unsigned char)buf[i]);

	res = Write_Msg(sock_fd, buf, sms_len, 60);
	
	return res;
}

int cmpp_deliver(int sock_fd, char *st, char *src, char *dest, char *o_msg, char *msg, int timeout)
{
	int		i, n, res;
	int		fmt_id, reg_id;
	int		msg_len, cmd_id, seq_no;
	char	msglen[5], cmdid[5], seqno[5];

	char	sm_buf[512], msg_id[12], content[512];
	char	do_time[15], submit_time[15], stat[10], smcmsg_id[64], Msg_ID[12];
	
	//struct Msg_Id		*msg_ptr;

	res  = -1;
	//msg_ptr = (struct Msg_Id *)Msg_ID;
	
	strcpy(st, " ");
	strcpy(src, " ");
	strcpy(dest, " ");
	strcpy(o_msg, " ");
	strcpy(msg, " ");
	
	memset(msglen, 0, sizeof(msglen));
	memset(cmdid, 0, sizeof(cmdid));
	memset(seqno, 0, sizeof(seqno));
	memset(sm_buf, 0, sizeof(sm_buf));
	memset(msg_id, 0, sizeof(msg_id));
	memset(Msg_ID, 0, sizeof(Msg_ID));

   	n = Read_Msg(sock_fd, sm_buf, 12, timeout);
	
	if (debug_flag)
	{
		printf(" Read_Msg head n = %d--\n", n);

		for(i=0; i<n; i++)
			printf(" H[%02d] = 0x%02X\n", i, (unsigned char)sm_buf[i]);
	}

   	if (n==12)
	{

		memcpy(msglen, sm_buf, 4);
		memcpy(cmdid, sm_buf+4, 4);
		memcpy(seqno, sm_buf+8, 4);
		
		msg_len = Hex2Int(msglen)-12;
		cmd_id = Hex2Int(cmdid);
		seq_no = Hex2Int(seqno);
		
		if (debug_flag)
		{
			printf(" msg_len = %d--\n", msg_len);
			printf(" seq_no = %d--\n", seq_no);
		}

		if (msg_len<0)
			return -1;

		if (msg_len>0)
		{
			memset(sm_buf, 0, sizeof(sm_buf));
   			n=Read_Msg(sock_fd, sm_buf, msg_len, timeout);
			
			if (debug_flag)
				printf(" Read_Msg body n = %d--\n", n);

   			if (n>0)
			{
				base64encode(sm_buf, o_msg, n);

				if( debug_flag )
        		for(i=0; i<n; i++)
           			printf(" B[%03d]--0x%02X\n", i, (unsigned char)sm_buf[i]);

			}else
				return -1;

			if (n!=msg_len)
				return -4;
		}
		
		switch (cmd_id)
		{

			case CMPP_TERMINATE:
				cmpp_unbind_resp(sock_fd, seqno);
				res = -6;
				break;

			case CMPP_TERMINATE_RESP:
				res = -8006;
				break;

			case CMPP_SUBMIT_RESP:	//提交短信应答

      			res = (unsigned char)sm_buf[8];
					
		     	for(i=0; i<8; i++)
					msg_id[i] = sm_buf[i];
				msg_id[i] = 0;

			/*
				high_low((char * )&msg_ptr->msgid,  8);
				sprintf(smcmsg_id, "%llu",  msg_ptr->msgid);
			*/

				cmpp_smsc_id(msg_id, smcmsg_id);

				if (debug_flag)
				{
					printf(" s status = %d--\n", res);
					printf(" s seq_no = %d--\n", seq_no);
					printf(" s smcmsg_id = %s!\n", smcmsg_id);
				}

				strcpy(st, "A");
				sprintf(msg, "%d:%d:%s", res, seq_no, smcmsg_id);
				
				res = msg_len+12;
				break;


			case CMPP_ACTIVE_TEST:	//激活测试
				strcpy(st, "E");
				strcpy(src, " ");
				strcpy(dest, " ");
				strcpy(o_msg, " ");
				strcpy(msg, " ");
				res = cmpp_enquire_resp(sock_fd, seqno);
				break;

			case CMPP_DELIVER:	//短信下发

				fmt_id = (unsigned char)sm_buf[41];
				reg_id = (unsigned char)sm_buf[63];
	  			msg_len = (unsigned char)sm_buf[64];
				
				for(i=0; i<8; i++)
					msg_id[i] = sm_buf[i];
				msg_id[i] = 0;

				for(i=8; i<29; i++)
					dest[i-8] = sm_buf[i];
				dest[21] = 0;

				if (reg_id==0)	//非状态报告
				{
					for(i=42; i<63; i++)
						src[i-42] = sm_buf[i];
					src[21] = 0;

					for(i=65; i<65+msg_len; i++)
						content[i-65] = sm_buf[i];
					content[msg_len] = 0;

					if (fmt_id==8||fmt_id==24)
						UNI_GBK(content, msg_len);
					
					if (debug_flag)
					{
						printf(" s src = %s!\n", src);
						printf(" s dest = %s!\n", dest);
						printf(" s content = %s!\n", content);
					}

					strcpy(st, "B");
					strcpy(msg, content);

				}

				if (reg_id==1)	//状态报告
				{
					for(i=65; i<65+msg_len; i++)
						content[i-65] = sm_buf[i];
					content[msg_len] = 0;
					
					if (debug_flag)
						printf(" s content = %s!\n", content);

					if (fmt_id==8)
						UNI_GBK(content, msg_len);

					for(i=0; i<8; i++)
						Msg_ID[i] = content[i];
					Msg_ID[8] = 0;
				
					for(i=8; i<15; i++)
						stat[i-8] = content[i];
					stat[7] = 0;

					for(i=15; i<25; i++)
						submit_time[i-15] = content[i];
					submit_time[10] = 0;
		
					for(i=25; i<35; i++)
						do_time[i-25] = content[i];
					do_time[10] = 0;
		
					for(i=35; i<46; i++)
						src[i-35] = content[i];
					src[21] = 0;

				/*
					high_low((char * )&msg_ptr->msgid, 8);

					if( debug_flag )
						printf(" s msgid = %llu--\n", msg_ptr->msgid);

					sprintf(smcmsg_id, "%llu", msg_ptr->msgid);
				*/

					cmpp_smsc_id(Msg_ID, smcmsg_id);

					if (debug_flag)
						printf(" s smcmsg_id = %s!\n", smcmsg_id);
							
					strcpy(st, "C");

					sprintf(msg, "20%s00:20%s00:%s:%s",submit_time, do_time, stat, smcmsg_id);
					
					if (debug_flag)
						printf(" s delivery msg = %s!\n", msg);
				}	

				res = cmpp_deliver_resp(sock_fd, seqno, msg_id);
				if (res>0)
					res = n+12;

				break;
			
			case CMPP_ACTIVE_TEST_RESP:
				strcpy(st, "E");
				strcpy(src, " ");
				strcpy(dest, " ");
				strcpy(o_msg, " ");
				strcpy(msg, " ");
				res = 8008;
				break;

			default:
				res = -8000;
				break;

      	}

		return res;

	} else
		return -12;

}

/* End */

