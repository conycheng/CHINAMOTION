/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

/*****************************************************************
 *	SGIP_API.C 	Create By Jeb		2002.05
 *
 *
 *
 *****************************************************************/

#include "sms_api.h"

int sgip_bind(int sock_fd, char* loginname, char* password, unsigned long long sourceid)
{
	int		i, res;
	int		log_len, pass_len, sms_len, body_len;
	char 	buf[512], temp[512], tt[5];
	
	res = -1;
	memset(buf, '\0', sizeof(buf));
	memset(temp, '\0', sizeof(temp));
	
	log_len = strlen(loginname);
	pass_len = strlen(password);

	temp[0] = 1;
	memcpy(temp+1, loginname, log_len);
	memcpy(temp+17, password, pass_len);

	sms_len = 61;
	body_len = 41;

	Int2Hex(sms_len, tt);
	memcpy(buf, tt, 4);
	buf[7] = 1;
	Int2Hex((int)sourceid, tt);
	memcpy(buf+8, tt, 4);
	TimeHex(tt);
	memcpy(buf+12, tt, 4);
	buf[19] = 1;

	memcpy(buf+20, temp, body_len);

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
			res = (unsigned char)buf[20];
			return res;
		}
		return -1;
	}

	return -1;
}

int sgip_bind_resp(int sock_fd, char *str, int flag)
{

	int		i, n, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	memcpy(temp, str, 20);

	temp[3] = 29;
	temp[4] = 0x80;
	temp[7] = 0x01;
	temp[20] = flag;

	res = Write_Msg(sock_fd, temp, 29, 60);

	return res;

}

int sgip_deliver_resp(int sock_fd, char *str)
{

	int		i, n, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	memcpy(temp, str, 20);

	temp[3] = 29;
	temp[4] = 0x80;
	temp[7] = 0x04;

	if( debug_flag )
	for(i=0; i<29; i++)
	printf(" sgip_deliver_resp[%02d] = 0x%02X\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 29, 60);

	return res;

}

int sgip_report_resp(int sock_fd, char *str)
{

	int		i, n, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	memcpy(temp, str, 20);

	temp[3] = 29;
	temp[4] = 0x80;
	temp[7] = 0x05;

	res = Write_Msg(sock_fd, temp, 29, 60);

	return res;

}

int sgip_userrpt_resp(int sock_fd, char *str)
{

	int		i, n, res;
	char	temp[50], tt[5];

	memset(temp, '\0', sizeof(temp));

	res = -1;
	memcpy(temp, str, 20);

	temp[3] = 29;
	temp[4] = 0x80;
	temp[7] = 0x11;

	res = Write_Msg(sock_fd, temp, 29, 60);

	return res;

}

int sgip_enquire(int sock_fd, unsigned long long sourceid)
{
	
	int		i, n, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 20;
	temp[4] = 0x10;
	temp[7] = 0x1;
 			
	Int2Hex((int)sourceid, tt);
    memcpy(temp+8, tt, 4);
	TimeHex(tt);
	memcpy(temp+12, tt, 4);
	
	if( debug_flag )
		for(i=0; i<20; i++)
			printf(" qry_link[%02d] = 0x%02x\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 20, 60);

	return res;

}

int sgip_enquire_resp(int sock_fd, char *str)
{
	
	int		i, n, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	memcpy(temp, str, 20);

	temp[3] = 20;
	temp[4] = 0x10;
	temp[7] = 0x10;

	res = Write_Msg(sock_fd, temp, 20, 60);

	return res;

}

int sgip_unbind(int sock_fd, unsigned long long sourceid)
{
	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));

	temp[3] = 20;
	temp[7] = 2;

	Int2Hex((int)sourceid, tt);
    memcpy(temp+8, tt, 4);
	TimeHex(tt);
	memcpy(temp+12, tt, 4);
	
	if (debug_flag)
		for(i=0; i<20; i++)
			printf(" sgip_unbind[%d] = 0x%02X\n", i, (unsigned char)temp[i]);
			
	res = Write_Msg(sock_fd, temp, 20, 5);
	
	return res;

}


int sgip_unbind_resp(int sock_fd, char *str)
{
	int		i, res;
	char	temp[50], tt[5];

	res = -1;
	memset(temp, '\0', sizeof(temp));
	
	memcpy(temp, str, 20);

	temp[4] = 0x80;

	if (debug_flag)
		for(i=0; i<20; i++)
			printf(" sgip_unbind_resp[%d] = 0x%02X\n", i, (unsigned char)temp[i]);

	res = Write_Msg(sock_fd, temp, 20, 60);
	
	return res;

}

int sgip_read(int sock_fd, char *st, char *msg, int timeout)
{
	int		i, n, res;
	int		msg_len, cmd_id, seq_no, cmd_status;
	char	msglen[5], cmdid[5], seqno[5];
	char	sm_buf[512], str[25], id[20], smsc_id[64];
	
	res = -1;
	cmd_status = 0;

	memset(st, 0, sizeof(st));
	memset(msg, 0, sizeof(msg));

	memset(msglen, 0, sizeof(msglen));
	memset(cmdid, 0, sizeof(cmdid));
	memset(seqno, 0, sizeof(seqno));
	memset(sm_buf, 0, sizeof(sm_buf));
	memset(str, 0, sizeof(str));
	memset(id, 0, sizeof(id));
	memset(smsc_id, 0, sizeof(smsc_id));

	n = -1;
	n = Read_Msg(sock_fd, sm_buf, 20, timeout);
	
	if (debug_flag)
	{
		printf(" Read_Msg head n = %d--\n", n);
		for(i=0; i<n; i++)
			printf(" H[%02d] = 0x%02X\n", i, (unsigned char)sm_buf[i]);
	}

	if (n==20)
	{

		memcpy(str, sm_buf, 20);
		memcpy(msglen, sm_buf, 4);
		memcpy(cmdid, sm_buf+4, 4);
		memcpy(id, sm_buf+12, 8);
		memcpy(seqno, sm_buf+16, 4);

		msg_len = Hex2Int(msglen)-20;
		cmd_id  = Hex2Int(cmdid);
		seq_no = Hex2Int(seqno);
		
		if (debug_flag)
		{
			printf(" msg_len = %d--\n", msg_len);
			printf(" seq_no - %d--\n", seq_no);
		}

		if(msg_len<0)
			return -1;

		if (msg_len>0)
		{
			memset(sm_buf, 0, sizeof(sm_buf));

			n = Read_Msg(sock_fd, sm_buf, msg_len, timeout);
			
			if (debug_flag)
				printf(" Read_Msg body n = %d--\n", n);

			if (n>0)
			{

				if (debug_flag)
				for(i=0; i<n; i++)
					printf(" B[%03d] = 0x%02X\n", i, (unsigned char)sm_buf[i]);

			}else 
				return -1;

			if (n!=msg_len)
				return -4;
		}
		
		switch (cmd_id)
		{
			case SGIP_UNBIND:
				sgip_unbind_resp(sock_fd, str);
				res = -6;
				break;

			case SGIP_UNBIND_RESP:
				res = -8006;
				break;

			case SGIP_SUBMIT_RESP:	//提交短信应答

				cmd_status = (unsigned char)sm_buf[0];
				strcpy(st, "A");
				sgip_smsc_id(id, smsc_id);
				
				if (debug_flag)
				{
					printf(" s cmd_status = %d--\n", cmd_status);
					printf(" s seq_no = %d--\n", seq_no);
					printf(" s smsc_id = %s!\n", smsc_id);
				}	

				sprintf(msg, "%d:%d:%s", cmd_status, seq_no, smsc_id);
				res = n+20;
				break;

			case SGIP_ENQUIRE: //链路检测
				res = sgip_enquire_resp(sock_fd, str);
				break;

			case SGIP_ENQUIRE_RESP:
				strcpy(st, "E");
				res = 21;
				break;

			default:
				res = -8000;
				break;
		}

		return res ;

	} else
		return -20;

}

int sgip_submit(
	int	sock_fd,					/* Socket 描述符 */
	unsigned int sequence_id,	  	/* 流水号 */      
	unsigned long long sourceid,	/* 节点编号 */
	char *SPNumber,					/* SP接入号 */
	char *ChargeNumber,				/* 付费号码 */
	char *UserNumber, 				/* 接收短信手机号码 */
	char *CorpId,					/* 企业代码 */
	char *ServiceType,				/* 业务代码 */
	unsigned char FeeType, 			/* 计费类型 */
	char *FeeValue,  				/* 该短信收费值 */
	char *GivenValue,				/* 赠送用户话费 */
	unsigned char MorelatetoMTFlag, /* 引起MT消息原因 */
	unsigned char Priority,			/* 优先级0-9 */
	char *ExpireTime,           	/* 存活时间，格式为YYMMDDhhmmss */
	char *ScheduleTime,            	/* 发送时间，格式为YYMMDDhhmmss */
	unsigned char ReportFlag,		/* 状态报告 0,1,2,3 */
	unsigned char TP_pid,			/*					*/
	unsigned char TP_udhi,			/* 短信类型 */
	unsigned char MessageCoding,	/* 编码格式:0,3,4,8,15... */
	unsigned int MessageLength, 	/* 消息长度 */
	char *MessageContent   			/* 消息内容 */
)
{
	int		i, res, len, sms_len, body_len, v_len, a_len;
	char	buf[512], temp[512], tt[5], v_time[64], a_time[64];

	res = -1;

	if( MessageLength>140 )
		MessageLength = 140;

	memset(buf, '\0', sizeof(buf));
	memset(temp, '\0', sizeof(temp));
	
	body_len = 144+MessageLength;
	sms_len = body_len+20;

	memcpy(temp, SPNumber, strlen(SPNumber));

	if( strlen(ChargeNumber)>10 )
		memcpy(temp+21, ChargeNumber, strlen(ChargeNumber));
	temp[42] = 1;

	memcpy(temp+43, UserNumber, strlen(UserNumber));
	memcpy(temp+64, CorpId, strlen(CorpId));
	memcpy(temp+69, ServiceType, strlen(ServiceType));

	temp[79] = FeeType;
	memcpy(temp+80, FeeValue, strlen(FeeValue));
	memcpy(temp+86, GivenValue, strlen(GivenValue));
	temp[92] = 0;				/* 0应收, 1实收 */
	//temp[93] = 2;				/* MorelatetoMTFlag */
	temp[93] = MorelatetoMTFlag;	/* MorelatetoMTFlag */
	temp[94] = Priority;
	
   	v_len = strlen(ExpireTime);
    a_len = strlen(ScheduleTime);

	if( v_len==12 )
	{
		strcpy(v_time, ExpireTime);
		strcat(v_time, "032+");
		memcpy(temp+95, v_time, strlen(v_time));
	}

	if( a_len==12 )
	{
		strcpy(a_time, ScheduleTime);
		strcat(a_time, "032+");
		memcpy(temp+111, a_time, strlen(a_time));
	}

/*
	memcpy(temp+95, ExpireTime, strlen(ExpireTime));
	memcpy(temp+111, ScheduleTime, strlen(ScheduleTime));
*/

	temp[127] = ReportFlag;
	temp[128] = TP_pid;
	temp[129] = TP_udhi;
	temp[130] = MessageCoding;
	temp[131] = 0;
	
	Int2Hex(MessageLength, tt);
	memcpy(temp+132, tt, 4);
	memcpy(temp+136, MessageContent, MessageLength);
	
	Int2Hex(sms_len, tt);
	memcpy(buf, tt, 4);
	buf[7] = 3;

	Int2Hex((int)sourceid, tt);
	memcpy(buf+8, tt, 4);
	TimeHex(tt);
	memcpy(buf+12, tt, 4);
	Int2Hex(sequence_id, tt);
	memcpy(buf+16, tt, 4);

	memcpy(buf+20, temp, body_len);

	if (debug_flag)
	  for(i=0; i<sms_len; i++)
		printf(" Submit[%03d] = 0x%02X\n", i, (unsigned char)buf[i]);

	res = Write_Msg(sock_fd, buf, sms_len, 60);
	
	return res;

}

int sgip_submit_multi(
	int	sock_fd,					/* Socket 描述符 */
	unsigned int sequence_id,	  	/* 流水号 */      
	unsigned long long sourceid,	/* 节点编号 */
	char *SPNumber,					/* SP接入号 */
	char *ChargeNumber,				/* 付费号码 */
	unsigned char user_multi,   	/* 接收用户数量 */
	char *UserNumber, 				/* 接收短信手机号码 */
	char *CorpId,					/* 企业代码 */
	char *ServiceType,				/* 业务代码 */
	unsigned char FeeType, 			/* 计费类型 */
	char *FeeValue,  				/* 该短信收费值 */
	char *GivenValue,				/* 赠送用户话费 */
	unsigned char MorelatetoMTFlag, /* 引起MT消息原因 */
	unsigned char Priority,			/* 优先级0-9 */
	char *ExpireTime,           	/* 存活时间，格式为YYMMDDhhmmss */
	char *ScheduleTime,            	/* 发送时间，格式为YYMMDDhhmmss */
	unsigned char ReportFlag,		/* 状态报告 0,1,2,3 */
	unsigned char TP_pid,			/*					*/
	unsigned char TP_udhi,			/* 短信类型 */
	unsigned char MessageCoding,	/* 编码格式:0,3,4,8,15... */
	unsigned int MessageLength, 	/* 消息长度 */
	char *MessageContent   			/* 消息内容 */
)
{
	int		i, res, len, dest_len, mul_len, sms_len, body_len, v_len, a_len;
	char	buf[4000], temp[3000], tt[5], v_time[64], a_time[64];
	char    dest_tmp[25], dest[30], dest_multi[3000];

	res = -1;

	if (MessageLength>140)
		MessageLength = 140;

	memset(buf, 0, sizeof(buf));
	memset(temp, 0, sizeof(temp));
	
	memcpy(temp, SPNumber, strlen(SPNumber));

	if( strlen(ChargeNumber)>10 )
		memcpy(temp+21, ChargeNumber, strlen(ChargeNumber));

	len = 42;
	temp[len++] = user_multi;

	if (user_multi==1)
	{
		memcpy(temp+len, UserNumber, strlen(UserNumber));
		len+=21;
	} else {

		memset(dest_multi, 0, sizeof(dest_multi));
		mul_len = 0;

		for(i=0; i<user_multi; i++)
		{
			memset(dest_tmp, 0, sizeof(dest_tmp));
			getsubparam(UserNumber, i+1, dest_tmp, ',');
			cutsp(dest_tmp);
			dest_len = 0;
			dest_len = strlen(dest_tmp)+2;
			sprintf(dest, "86%s", dest_tmp);
			memcpy(dest_multi+21*i, dest, dest_len);
		}
	}

	mul_len = 21*user_multi;
	memcpy(temp+len, dest_multi, mul_len);
	
	len +=mul_len;
	memcpy(temp+len, CorpId, strlen(CorpId));

	len+=5;
	memcpy(temp+len, ServiceType, strlen(ServiceType));

	len+=10;
	temp[len++] = FeeType;
	memcpy(temp+len, FeeValue, strlen(FeeValue));

	len+=6;
	memcpy(temp+len, GivenValue, strlen(GivenValue));

	len+=6;
	temp[len++] = 0;					/* 0应收, 1实收 */
	temp[len++] = MorelatetoMTFlag;	/* MorelatetoMTFlag */

	temp[len++] = Priority;
	
   	v_len = strlen(ExpireTime);
    a_len = strlen(ScheduleTime);
	
	if (v_len==12)
	{
		strcpy(v_time, ExpireTime);
		strcat(v_time, "032+");
		memcpy(temp+len, v_time, strlen(v_time));
	} 
	len+=16;

	if (a_len==12)
	{
		strcpy(a_time, ScheduleTime);
		strcat(a_time, "032+");
		memcpy(temp+len, a_time, strlen(a_time));
	}
	len+=16;

	temp[len++] = ReportFlag;
	temp[len++] = TP_pid;
	temp[len++] = TP_udhi;
	temp[len++] = MessageCoding;
	temp[len++] = 0;

	Int2Hex(MessageLength, tt);
	memcpy(temp+len, tt, 4);
	memcpy(temp+len+4, MessageContent, MessageLength);
	
	body_len = len+4+MessageLength+8;
	sms_len = body_len+20;

	Int2Hex(sms_len, tt);
	memcpy(buf, tt, 4);
	buf[7] = 3;

	Int2Hex((int)sourceid, tt);
	memcpy(buf+8, tt, 4);
	TimeHex(tt);
	memcpy(buf+12, tt, 4);
	Int2Hex(sequence_id, tt);
	memcpy(buf+16, tt, 4);

	memcpy(buf+20, temp, body_len);

	if (debug_flag)
	  for(i=0; i<sms_len; i++)
		printf(" Submit[%03d] = 0x%02X\n", i, (unsigned char)buf[i]);

	res = Write_Msg(sock_fd, buf, sms_len, 60);
	
	return res;

}

/* End */

