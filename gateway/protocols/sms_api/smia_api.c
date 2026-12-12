/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

/*****************************************************************
 *	SMIA-API.C 	Create By Jeb		2002.11
 *
 *
 *
 *****************************************************************/

#include "sms_api.h"


int smia_bind(int sock_fd, char *loginname, char *password, int bind_type, int version, int len0)
{
	//loginname000000000password1111111111";

	int		i, res;
	int		log_len, pass_len, sms_len, body_len, md5_len;
	char 	buf[256], md5buf[100], temp[256], tt[5], Dige[16];
	time_t	timestamp;
	unsigned int	logintime;

	res = -1;

	memset(buf, '\0', sizeof(buf));
	memset(temp, '\0', sizeof(temp));
	memset(md5buf, '\0', sizeof(md5buf));
	

	log_len = strlen(loginname);
	pass_len = strlen(password);

	memcpy(md5buf, loginname, log_len);
	memcpy(md5buf+log_len+len0, password, pass_len);

	time(&timestamp);
	logintime = timestamp;
	logintime = htonl(logintime);
	memcpy(tt, &logintime, 4);

	memcpy(md5buf+log_len+len0+pass_len, tt, 4);
		
	md5_len = log_len+pass_len+len0+4;

  	Md5HashBuffer(Dige, md5buf, md5_len);

	if( log_len>6 )
		log_len = 6;

	memcpy(temp, loginname, log_len);
	memcpy(temp+log_len+1, Dige, 16);
	temp[log_len+1+16] = bind_type;	// 0:send 1:rec 2:send/rec 
	temp[log_len+1+16+1] = 16*(version/10)+version%10;
	memcpy(temp+log_len+1+16+1+1, tt, 4);
	
	body_len = 22+log_len+1;
	sms_len = body_len+16;

	Int2Hex(sms_len, tt);
	memcpy(buf, tt, 4);
	buf[7] = 1;
	buf[15] = 1;

	memcpy(buf+16, temp, body_len);
	
    for(i=0; i<sms_len; i++)
	  	printf(" Bind[%02d] = 0x%02X\n", i, (unsigned char)buf[i]);

	res = Write_Msg(sock_fd, buf, sms_len, 60);

	if( res>0 )
	{
		res = Read_Msg(sock_fd, buf, 300, 60);

		for(i=0; i<res; i++)
			printf(" Bind_Resp[%02d] = 0x%02X\n", i, (unsigned char)buf[i]);

		if( res>=16 )
		{
			memset(tt, 0, sizeof(tt));
			memcpy(tt, buf+8, 4);
			res = Hex2Int(tt);
			return res;
		}

	}

	return -1;

}


int smia_enquire(int sock_fd, int seq_no)
{

	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));
	
	Int2Hex(seq_no, tt);

	temp[3] = 16;
	temp[7] = 8;
	
	memcpy(temp+12, tt, 4);

	if( debug_flag )
		for(i=0; i<16; i++)
			printf(" enquire[%d] = 0x%02X\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 16, 60);
	
	if( (res>0)&&(res!=16) )
		return -1;

	return res;

}

int smia_enquire_resp(int sock_fd, char *seq)
{

	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 16;
	temp[7] = 8;
	memcpy(temp+12, seq, 4);

	res = Write_Msg(sock_fd, temp, 16, 60);
	
	if( (res>0)&&(res!=16) )
		return -1;

	return res;
}

int smia_unbind(int sock_fd, int seq_no)
{
	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	Int2Hex(seq_no, tt);

	temp[3] = 16;
	temp[7] = 2;
	
	memcpy(temp+12, tt, 4);

	if( debug_flag )
		for(i=0; i<16; i++)
			printf(" unbind[%d] = 0x%02X\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 16, 5);
	
	if( (res>0)&&(res!=16) )
		return -1;

	return res;

}

int smia_unbind_resp(int sock_fd, char *seq	)
{
	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 16;
	temp[4] = 0x80;
	temp[7] = 2;
	
	memcpy(temp+12, seq, 4);

	if( debug_flag )
		for(i=0; i<16; i++)
			printf(" unbind[%d] = 0x%02X\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 16, 60);

	if( (res>0)&&(res!=16) )
		return -1;
	
	return res;

}

int smia_deliver_resp(int sock_fd, char *seq)
{

	int		i, res;
	char	temp[50], tt[5];
	
	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 16;
	temp[4] = 0x80;
	temp[7] = 0x05;

	memcpy(temp+12, seq, 4);

	res = Write_Msg(sock_fd, temp, 16, 60);

	if( (res>0)&&(res!=16) )
		return -1;

	return res;
}

int smia_submit(
	int	sock_fd,						/* Socket 描述符 	*/
	unsigned int  sequence_id,	        /* message ID 		*/
	char *spid,					/* SP_ID 			*/
 	char *service_id,           /* 业务类型 */
 	char *feetype,              /* 01=免费 02=按条 03=包月 04=封顶 05=SP收费 */
 	char *feecode,              /* 资费代码，以分为单位 */
	unsigned char tp_pid,		/* 协议标识	*/
 	unsigned char tp_udhi,		/* 消息模式 */
 	unsigned char msg_level,    /* 消息级别 */
	char *valid_time,           /* 存活时间，格式为YYMMDDhhmmss */
	char *at_time,          	/* 发送时间，格式为YYMMDDhhmmss */
 	unsigned char fee_usertype, /* 计费用户类型 0=dest 1=src 2=sp 3=指定用户 */
 	char	*fee_terminal_id,	/* 被计费号码 	*/
 	char *src_id,               /* 消息来源号码 */
 	char *dest_terminal_id,     /* 接收手机号码 */
 	unsigned char msg_fmt,      /* 消息格式 0,3,4,8,15,245 .. */
 	unsigned char msg_length,   /* 消息长度 */
 	char *msg_content           /* 消息内容 */
)
{

	int		i, res, len, sp_len, ser_len, sms_len, body_len, v_len, a_len;
	char	buf[512], temp[512], tt[5], v_time[64], a_time[64];
	
	res = -1;

	if (msg_length>140)
		msg_length= 140;

	memset(temp, 0, sizeof(temp));
	memset(buf, 0, sizeof(buf));
	
	sp_len = strlen(spid);
	ser_len = strlen(service_id);
	
	if (sp_len>6)
		sp_len = 6;

	if (ser_len>10)
		ser_len = 10;

	memcpy(temp, spid, sp_len);
	memcpy(temp+sp_len+1, service_id, ser_len);
	
	len = sp_len+1+ser_len+1;
	
	temp[len++] = atoi(feetype);
	
	Int2Hex(atoi(feecode), tt);
	memcpy(temp+len, tt, 4);
	
	len+=4;

	temp[len++] = tp_pid;
	temp[len++] = tp_udhi;
	temp[len++] = msg_level;

	v_len = strlen(valid_time);
	a_len = strlen(at_time);
	
	if (v_len==12)
	{
		strcpy(v_time, valid_time);
		strcat(v_time, "032+");
		memcpy(temp+len, v_time, strlen(v_time));
		len+=17;
	} else
		len++;

	if (a_len==12)
	{
		strcpy(a_time, at_time);
		strcat(a_time, "032+");
		memcpy(temp+len, a_time, strlen(a_time));
		len+=17;
	} else
		len++;
	
	temp[len++] = fee_usertype;

	if (fee_usertype==3)
	{
		if( strlen(fee_terminal_id)<10 )
			strcpy(fee_terminal_id, dest_terminal_id);
		memcpy(temp+len, fee_terminal_id, strlen(fee_terminal_id));
		len = len+strlen(fee_terminal_id)+1;
	} else
		len++;
	
	if (strlen(src_id)>0)
	{
		memcpy(temp+len, src_id, strlen(src_id));
		len = len+strlen(src_id)+1;
	} else
		len++;

	temp[len++] = 1;
	memcpy(temp+len, dest_terminal_id, strlen(dest_terminal_id));
	len = len+strlen(dest_terminal_id)+1;

	temp[len++] = msg_fmt;
	temp[len++] = msg_length;

	memcpy(temp+len, msg_content, msg_length);
	
	body_len  = len+msg_length;
	sms_len = body_len+16;
	//sms_len = body_len+16+1;	//last 0x00

	Int2Hex(sms_len, tt);
	memcpy(buf, tt, 4);
	buf[7] = 4;
	
	Int2Hex(sequence_id, tt);
	memcpy(buf+12, tt, 4);
	
	memcpy(buf+16, temp, body_len);

	if (debug_flag)
		for(i=0; i<sms_len; i++)
			printf(" Submit[%03d] = 0x%02X\n", i, (unsigned char)buf[i]);

	res = Write_Msg(sock_fd, buf, sms_len, 60);
	
	if( (res>0)&&(res!=sms_len) )
		return -1;

	return res;
}

int smia_submit_multi(
	int	sock_fd,						/* Socket 描述符 	*/
	unsigned int  sequence_id,	        /* message ID 		*/
	char	*spid,						/* SP_ID 			*/
 	char *service_id,           /* 业务类型 */
 	char *feetype,              /* 01=免费 02=按条 03=包月 04=封顶 05=SP收费 */
 	char *feecode,              /* 资费代码，以分为单位 */
	unsigned char tp_pid,		/* 协议标识	*/
 	unsigned char tp_udhi,		/* 消息模式 */
 	unsigned char msg_level,    /* 消息级别 */
	char *valid_time,           /* 存活时间，格式为YYMMDDhhmmss */
	char *at_time,          	/* 发送时间，格式为YYMMDDhhmmss */
 	unsigned char fee_usertype, /* 计费用户类型 0=dest 1=src 2=sp 3=指定用户 */
 	char *fee_terminal_id,		/* 被计费号码 	*/
 	char *src_id,               /* 消息来源号码 */
	unsigned char user_multi,	/* 接收用户数量 */
 	char *dest_terminal_id,     /* 接收手机号码 */
 	unsigned char msg_fmt,      /* 消息格式 0,3,4,8,15,245 .. */
 	unsigned char msg_length,   /* 消息长度 */
 	char *msg_content           /* 消息内容 */
)
{

	int		i, res, len, sp_len, ser_len, sms_len, body_len;
	int		dest_len, v_len, a_len;
	char	buf[6000], temp[6000], tt[5], v_time[64], a_time[64];
	char	dest_multi[5500], dest_tmp[30];

	res = -1;

	if (msg_length>140)
		msg_length= 140;

	memset(temp, 0, sizeof(temp));
	memset(buf, 0, sizeof(buf));
	
	sp_len = strlen(spid);
	ser_len = strlen(service_id);
	
	if (sp_len>6)
		sp_len = 6;

	if (ser_len>10)
		ser_len = 10;

	memcpy(temp, spid, sp_len);
	memcpy(temp+sp_len+1, service_id, ser_len);
	
	len = sp_len+1+ser_len+1;
	
	temp[len++] = atoi(feetype);
	
	Int2Hex(atoi(feecode), tt);
	memcpy(temp+len, tt, 4);
	
	len+=4;

	temp[len++] = tp_pid;
	temp[len++] = tp_udhi;
	temp[len++] = msg_level;

	v_len = strlen(valid_time);
	a_len = strlen(at_time);
	
	if (v_len==12)
	{
		strcpy(v_time, valid_time);
		strcat(v_time, "032+");
		memcpy(temp+len, v_time, strlen(v_time));
		len+=17;
	} else
		len++;

	if (a_len==12)
	{
		strcpy(a_time, at_time);
		strcat(a_time, "032+");
		memcpy(temp+len, a_time, strlen(a_time));
		len+=17;
	} else
		len++;
	
	temp[len++] = fee_usertype;

	if (fee_usertype==3)
	{
		if (strlen(fee_terminal_id)<10)
			strcpy(fee_terminal_id, dest_terminal_id);
		memcpy(temp+len, fee_terminal_id, strlen(fee_terminal_id));
		len = len+strlen(fee_terminal_id)+1;
	} else
		len++;
	
	if( strlen(src_id)>0 )
	{
		memcpy(temp+len, src_id, strlen(src_id));
		len = len+strlen(src_id)+1;
	} else
		len++;

/*
	temp[len++] = 1;
	memcpy(temp+len, dest_terminal_id, strlen(dest_terminal_id));
	len = len+strlen(dest_terminal_id)+1;
*/
	temp[len++] = user_multi;
	memset(dest_multi, 0, sizeof(dest_multi));
    for(i=0; i<user_multi; i++)
	{
		memset(dest_tmp, 0, sizeof(dest_tmp));
		getsubparam(dest_terminal_id, i+1, dest_tmp, ',');
		cutsp(dest_tmp);
		dest_len = 0;
		dest_len = strlen(dest_tmp);
		memcpy(temp+len, dest_tmp, dest_len);
		len = len+dest_len+1;
	}

	temp[len++] = msg_fmt;
	temp[len++] = msg_length;

	memcpy(temp+len, msg_content, msg_length);
	
	body_len  = len+msg_length;
	sms_len = body_len+16+1;	//+0x00

	Int2Hex(sms_len, tt);
	memcpy(buf, tt, 4);
	buf[7] = 4;
	
	Int2Hex(sequence_id, tt);
	memcpy(buf+12, tt, 4);
	
	memcpy(buf+16, temp, body_len);

	if (debug_flag)
	  for(i=0; i<sms_len; i++)
		printf(" Submit[%03d] = 0x%02X\n", i, (unsigned char)buf[i]);

	res = Write_Msg(sock_fd, buf, sms_len, 60);
	
	return res;
}


int smia_deliver(int sock_fd, char *st, char *src, char *dest, char *o_msg, char *msg, int timeout)
{
	int		i, n, res;
	int		fail_count, err_index, err_status;
	int		msg_len, cmd_id, cmd_status, seq_no;
	int		fmt_id, reg_id, base_len, msg_length, tp_pid, priority, sta_id;

	char	msglen[5], cmdid[5], cmdstatus[5], seqno[5];
	char	sm_buf[512], content[512], service_type[12];
	char	do_time[15], submit_time[15], stat[10], smcmsg_id[65], msg_id[64];
	
	res  = -1;
	
	strcpy(st, " ");
	strcpy(src, " ");
	strcpy(dest, " ");
	strcpy(o_msg, " ");
	strcpy(msg, " ");
	
	memset(msglen, 0, sizeof(msglen));
	memset(cmdid, 0, sizeof(cmdid));
	memset(cmdstatus, 0, sizeof(cmdstatus));
	memset(seqno, 0, sizeof(seqno));
	memset(sm_buf, 0, sizeof(sm_buf));

   	n = Read_Msg(sock_fd, sm_buf, 16, timeout);
	
	if (debug_flag)
		for(i=0; i<n; i++)
			printf(" head [%02d] = 0x%02X\n", i, (unsigned char)sm_buf[i]);

   	if (n==16)
	{

		memcpy(msglen, sm_buf, 4);
		memcpy(cmdid, sm_buf+4, 4);
		memcpy(cmdstatus, sm_buf+8, 4);
		memcpy(seqno, sm_buf+12, 4);
		
		msg_len = Hex2Int(msglen)-16;
		cmd_id = Hex2Int(cmdid);
		cmd_status = Hex2Int(cmdstatus);
		seq_no = Hex2Int(seqno);
		
		if (debug_flag)
		{
			printf(" msg_len = %d--\n", msg_len);
			printf(" cmd_status = %d--\n", cmd_status);
			printf(" seq_no = %d--\n", seq_no);
		}

		if (msg_len<0)
			return -1;

		if (msg_len>0)
		{
			memset(sm_buf, 0, sizeof(sm_buf));
   			n=Read_Msg(sock_fd, sm_buf, msg_len, timeout);
			
			if (debug_flag)
				printf(" Read_Msg Body n = %d--\n", n);

   			if (n>0)
			{
				base64encode(sm_buf, o_msg, n);

			if (debug_flag)
        		for(i=0; i<n; i++)
           			printf(" B[%03d]--0x%02X\n", i, (unsigned char)sm_buf[i]);

			}else
				return -1;
			
			if (n!=msg_len)
				return -4;
		}
		
		switch (cmd_id)
		{

			case SMIA_LOGOUT:
				smia_unbind_resp(sock_fd, seqno);
				res = -6;
				break;

			case SMIA_LOGOUT_RESP:
				res = -8006;
				break;

			case SMIA_SUBMIT_RESP:	//提交短信应答

				fail_count = 0;
				err_index = 0;
				err_status = 0;

				memset(msg_id, 0, sizeof(msg_id));
				getsubparam(sm_buf, 1, msg_id, 0x00);
				
				if (strlen(msg_id))
				{
					fail_count = (unsigned char)sm_buf[strlen(msg_id)+1];
					
					if (fail_count)
					{
						err_index = (unsigned char)sm_buf[strlen(msg_id)+2];
						err_status = (unsigned char)sm_buf[strlen(msg_id)+3];
					}

				} else
					return -4;
				
				strcpy(st, "A");

				if (debug_flag)
				{
					printf(" s msg_id len = %d--\n", strlen(msg_id));
					printf(" s source msg_id = %s!\n", msg_id);
					printf(" s cmd_status = %d--\n", cmd_status);
					printf(" s fail_count = %d--\n", fail_count);
					printf(" s err_index = %d--\n", err_index);
					printf(" s err_status = %d--\n", err_status);
				}
				
				sprintf(msg, "%d:%d:%s", cmd_status, seq_no, msg_id);
				res = n+16;
				break;

			case SMIA_ACTIVE:	//激活测试
				strcpy(st, "E");
				strcpy(src, " ");
				strcpy(dest, " ");
				strcpy(o_msg, " ");
				strcpy(msg, " ");
				res = smia_enquire_resp(sock_fd, seqno);
				if( res>0 )
					res = 8;
				break;

			case SMIA_DELIVER:	//短信下发

				getsubparam(sm_buf, 1, src, 0x00);
				getsubparam(sm_buf, 2, dest, 0x00);
				getsubparam(sm_buf, 3, service_type, 0x00);
				
				base_len = strlen(src)+strlen(dest)+strlen(service_type)+3;

				tp_pid = (unsigned char)sm_buf[base_len];
				reg_id = (unsigned char)sm_buf[base_len+1];
				priority = (unsigned char)sm_buf[base_len+2];
				fmt_id = (unsigned char)sm_buf[base_len+3];
				msg_length = (unsigned char)sm_buf[base_len+4];

				if (debug_flag)
				{
					printf(" s src = %s!\n", src);
					printf(" s dest = %s!\n", dest);
					printf(" s service_type = %s!\n", service_type);
					printf(" s base_len = %d--\n", base_len);
					printf(" s tp_pid = %d--\n", tp_pid);
					printf(" s reg_id = %d--\n", reg_id);
					printf(" s priority = %d--\n", priority);
					printf(" s fmt_id = %d--\n", fmt_id);
					printf(" s msg_lentth = %d--\n", msg_length);
				}
				
				switch (reg_id)
				{
					case 0:
						memcpy(content, sm_buf+base_len+5, msg_length);
						content[msg_length] = 0;

						if (fmt_id==8 || fmt_id==24)
							UNI_GBK(content, msg_length);
						
						if (debug_flag)
							printf(" content = %s!\n", content);

						strcpy(st, "B");
						strcpy(msg, content);
						break;

					case 1:
						memcpy(content, sm_buf+base_len+5, msg_length);
						content[msg_length] = 0;

						if( fmt_id==8 )
							UNI_GBK(content, msg_length);
						
						getsubparam(content, 1, smcmsg_id, 0x09);
						getsubparam(content, 2, stat, 0x09);
						getsubparam(content, 3, submit_time, 0x09);
						getsubparam(content, 4, do_time, 0x09);

						if (debug_flag)
						{
							printf(" s content = %s!\n", content);
							printf(" s smcmsg_id = %s!\n", smcmsg_id);
							printf(" s stat = %s!\n", stat);
							printf(" s submit_time = %s!\n", submit_time);
							printf(" s do_time = %s!\n", do_time);
						}

						sta_id = atoi(stat);
						switch (sta_id)
						{
							case 0:	//成功下发
								strcpy(stat, "DELIVRD");
								break;
							
							case 1:	//临时错误
								strcpy(stat, "UNKNOWN");
								break;

							case 2:	//没有路由
								strcpy(stat, "ENROUTE");
								break;

							case 3:	//消息被删除
								strcpy(stat, "DELETED");
								break;

							case 4:	//处理失败
								strcpy(stat, "REJECTD");
								break;

							case 5:	//消息过期
								strcpy(stat, "EXPIRED");
								break;

							case 6:	//无法提交给SMSC	
								strcpy(stat, "UNDELIV");
								break;

							case 7:	//消息被取消
								strcpy(stat, "DELETED");
								break;

							case 8:	//系统错误
								strcpy(stat, "UNKNOWN");
								break;
							
							default:	//其它错误
								strcpy(stat, "UNKNOWN");
								break;
						}

						if (debug_flag)
							printf(" s stat = %s!\n", stat);

						strcpy(st, "C");
						sprintf(msg, "20%s:20%s:%s:%s",submit_time, do_time, stat, smcmsg_id);
						break;

					default:
						strcpy(st, "E");
						break;
				}

				res = smia_deliver_resp(sock_fd, seqno);
				if (res>0)
					res = n+16;
				break;
			
			case SMIA_ACTIVE_RESP:
				strcpy(st, "E");
				strcpy(src, " ");
				strcpy(dest, " ");
				strcpy(o_msg, " ");
				strcpy(msg, " ");
				res = 8008;
				break;

			case SMIA_NACK_RESP:
				res = -8000;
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

