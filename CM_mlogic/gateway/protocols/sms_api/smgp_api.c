/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

/*****************************************************************
 *	SMGP-API.C 	Create By Jeb		2002.11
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
	    printf(" smgp_bind[%02d] = 0x%02X\n", i, (unsigned char)buf[i]);

	res = Write_Msg(sock_fd, buf, sms_len, 60);

	if( res==sms_len )
	{
		res = Read_Msg(sock_fd, buf, 300, 60);

		for(i=0; i<res; i++)
		  printf(" smgp_bind_resp[%02d] = 0x%02X\n", i, (unsigned char)buf[i]);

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

	if( debug_flag )
		for(i=0; i<12; i++)
			printf(" qry_link[%02d] = 0x%02x\n", i, (unsigned char)temp[i]);


	res = Write_Msg(sock_fd, temp, 12, 60);

	if( (res>0)&&(res!=12) )
		return -1;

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
	
	if( (res>0)&&(res!=12) )
		return -1;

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
		
	res = Write_Msg(sock_fd, temp, 12, 5);
	
	if( (res>0)&&(res!=12) )
		return -1;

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
	
	if( (res>0)&&(res!=12) )
		return -1;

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

	if( (res>0)&&(res!=26) )
		return -1;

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
			printf(" Submit[%3d] = 0x%02X\n", i, (unsigned char)buf[i]);

	res = Write_Msg(sock_fd, buf, sms_len, 60);

	if( (res>0)&&(res!=sms_len) )
		return -1;
	
	return res;
}

int smgp_submitex(
	int	sock_fd,						/* Socket 描述符 */
	unsigned int sequence_id,	        /* message ID 	*/
	unsigned int iis_id,				/* iis_id 		*/
	char *cp_id,						/* cp_id 		*/
	unsigned char enquire_id,			/* 询问方式0-6	*/
	unsigned char op_code, 				/* 操作码 0x8081 0x8082 ... */
	unsigned char area_id,				/* 服务地区代码 0本地, 1全国 */
	unsigned char msg_type,				/* 短消息类型（1=取消订阅，2=订阅请求，3=点播，4=订阅，5=交互式订阅，6=查询，其他保留） */
 	unsigned char needreport,  	/* 是否要求状态报告 0不要求 1要求 */
 	unsigned char msg_level,    /* 发送优先级（从0到9）*/
 	char *service_id,           /* [10] 业务类型 */
 	char *fee_type, 			/* [2] 00免费 01按条收费 02包月 03封顶 */
	char *fee_code,				/* [6] 资费代码（单位为分）*/
	char *fixed_fee,			/* [6] 包月费(封顶费)（单位为分）*/
 	unsigned char msg_fmt,      /* 消息格式 0,3,4,8,15, .. */
	char *valid_time,           /* [17]存活时间，格式为YYMMDDhhmmss */
	char *at_time,          	/* [17]发送时间，格式为YYMMDDhhmmss */
 	char *src_terminal_id,      /* [21]短消息发送用户号码 */
 	char *fee_terminal_id,		/* [21]计费用户号码 */
 	char *dest_terminal_id,     /* [21]短消息接收号码 */
 	unsigned char msg_length,   /* 消息长度 */
 	char *msg_content           /* 消息内容 */
)
{

	int		i, res, len, sms_len, body_len, v_len, a_len;
	int		fee_typeex, msgtype, new_msglen;

	char	tt[5], v_time[64], a_time[64], fee[10];
	char	buf[512], temp[512], tmp[512], new_content[512];

	res = -1;
	new_msglen = 0;
	sms_len = 0;
	body_len = 0;
	len = 0;

	memset(temp, 0, sizeof(temp));
	memset(buf, 0, sizeof(buf));
	memset(tmp, 0, sizeof(tmp));
	memset(new_content, 0, sizeof(new_content));
	
	memcpy(tmp, cp_id, strlen(cp_id));
	memcpy(tmp+8, service_id, strlen(service_id));
	
	switch( op_code )
	{
		case 0x0000:
			strcpy(new_content, msg_content);
			new_msglen = msg_length;
			break;

		case 0x8081:
			memset(tmp, 0, sizeof(tmp));
			tmp[0] = 0x80;
			tmp[1] = 0x81;
			tmp[2] = 23+msg_length;
			Int2Hex(iis_id, tt);
			memcpy(tmp+3, tt, 4);
			memcpy(tmp+8, service_id, strlen(service_id));

			/*
				询问方式参数表
				0x01	菜单询问或单项选择询问输入
				0x02	确认询问
				0x03	多项选择
				0x04	非选择性数据输入
				0x05	屏幕信息输出
				0x06	退出动态交互流程，回到CTSI的静态主菜单
				其他	保留
			*/
			tmp[18] = enquire_id;

			/*
				计费方式参数表
				0x00	包月计费
				0x01	按条计费
				0x02	按流量计费
				其他	保留
			*/
			switch( atoi(fee_type) )
			{
				case 1:	//按条计费
					fee_typeex = 1;
					strcpy(fee, fee_code);
					break;

				case 2:	//包月计费
					fee_typeex = 0;
					strcpy(fee, fixed_fee);
					break;

				default: //包月计费
					fee_typeex = 0;
					strcpy(fee, fixed_fee);
					break;
			}

			tmp[20] = fee_typeex;	
			Int2Hex(atoi(fee), tt);	//价格单位为分
			memcpy(tmp+21, tt, 4);

			if( area_id>1 )
				area_id = 1;

			tmp[25] = area_id;		//0本地业务 1全国业务
			memcpy(tmp+26, msg_content, msg_length);
			new_msglen = 26+msg_length;

			memcpy(new_content, tmp, new_msglen);

			break;

		case 0x8082:	//信息订阅非交互0x8082	
		case 0x8083:	//信息点播0x8083
			if( msg_length>152 )
				msg_length = 152;

			memcpy(tmp+18, msg_content, msg_length);
			body_len = 18+msg_length;
			break;

		case 0x8086:	//常用语下载0x8086
			if( msg_length>40 )
				msg_length = 40;

			memcpy(tmp+18, msg_content, msg_length);
			body_len = 18+msg_length;
			break;

		case 0x8085:	//铃声下载0x8085;
		case 0x8087:	//话费详单下载0x8087
		case 0x8088:	//话费帐单下载0x8088
			if( msg_length>152 )
				msg_length = 152;

			memcpy(tmp+18, msg_content, msg_length);
			body_len = 18+msg_length;
			break;

		default:
			op_code = 0;
			strcpy(new_content, msg_content);
			new_msglen = msg_length;
			break;
	}
	
	if( op_code>0x8081 )
	{
		Short2Hex(op_code, tt);
		memcpy(new_content, tt, 2);
		/*
			new_content[0] = 0x80;
			new_content[1] = 128+msg_type;
		*/
		new_content[2] = 5+body_len;
		Int2Hex(iis_id, tt);
		memcpy(new_content+3, tt, 4);
		memcpy(new_content+8, tmp, body_len);

		new_msglen = 8+body_len;
	}
	
	if( msg_type>6 )
		msg_type = 0;

	temp[0] = msg_type;
	temp[1] = needreport;
	temp[2] = msg_level;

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
	temp[126] = new_msglen;  /* 短消息长度 */

	/* 短信内容 */
	memcpy(temp+127, new_content, new_msglen);
	
	body_len  = 135+new_msglen;
	sms_len = body_len+12;

	Int2Hex(sms_len, tt);
	memcpy(buf, tt, 4);
	buf[7] = 2;
	
	Int2Hex(sequence_id, tt);
	memcpy(buf+8, tt, 4);
	
	memcpy(buf+12, temp, body_len);

	if( debug_flag )
		for(i=0; i<sms_len; i++)
			printf(" Submit[%3d] = 0x%02X\n", i, (unsigned char)buf[i]);

	res = Write_Msg(sock_fd, buf, sms_len, 60);

	if( (res>0)&&(res!=sms_len) )
		return -1;

	return res;
}

int smgp_deliver(int sock_fd, char *st, char *src, char *dest, char *iis_id, char *service_id, char *iis_flag, char *o_msg, char *msg, char *conlen, int timeout)
{
	int		i, n, res;
	int		fmt_id, reg_id;
	int		len, msg_len, cmd_id, seq_no;
	char	msglen[5], cmdid[5], seqno[5], tt[5];

	char	sm_buf[512], msg_id[25], content[512];
	char	do_time[15], submit_time[15], stat[10], tmp_id[25], smcmsg_id[25];
	
	res  = -1;

	memset(st, 0, sizeof(st));
	memset(src, 0, sizeof(src));
	memset(dest, 0, sizeof(dest));
	memset(o_msg, 0, sizeof(o_msg));
	memset(conlen, 0, sizeof(conlen));
	memset(msg, 0, sizeof(msg));
	memset(iis_id, 0, sizeof(iis_id));
	memset(service_id, 0, sizeof(service_id));
	memset(iis_flag, 0, sizeof(iis_flag));

	memset(msglen, 0, sizeof(msglen));
	memset(cmdid, 0, sizeof(cmdid));
	memset(seqno, 0, sizeof(seqno));
	memset(sm_buf, 0, sizeof(sm_buf));

   	n = Read_Msg(sock_fd, sm_buf, 12, timeout);
	
	if( debug_flag )
		for(i=0; i<n; i++)
			printf(" H[%02d] = 0x%02X\n", i, (unsigned char)sm_buf[i]);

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
				return n;
		}
		
		switch( cmd_id )
		{

			case SMGP_EXIT:
				cmpp_unbind_resp(sock_fd, seqno);
				res = -6;
				break;

			case SMGP_EXIT_RESP:
				res = -8006;
				break;

			case SMGP_SUBMIT_RESP:	//提交短信应答
				
				for(i=0; i<10; i++)
					tmp_id[i] = sm_buf[i];
				tmp_id[10] = 0;
				
				memset(smcmsg_id, 0, sizeof(smcmsg_id));
				for(i=0; i<10; i++)
				{
					sprintf(tt, "%02X", (unsigned char)tmp_id[i]);
					strcat(smcmsg_id, tt);
				}
				smcmsg_id[20] = 0;

		     	for(i=10; i<14; i++)
					tt[i-10] = sm_buf[i];
				tt[4] = 0;
				res = Hex2Int(tt);

				if (debug_flag)
				{
					printf(" s cmd_status = %d--\n", res);
					printf(" s seq_no = %d--\n", seq_no);
					printf(" s smcmsg_id = %s!\n", smcmsg_id);
				}

				strcpy(st, "A");
				sprintf(msg, "%d:%d:%s", res, seq_no, smcmsg_id);
				
				res = n+12;
				break;


			case SMGP_ACTIVE_TEST:	//激活测试
				strcpy(st, "E");
				strcpy(src, " ");
				strcpy(dest, " ");
				strcpy(o_msg, " ");
				strcpy(msg, " ");
				res = smgp_enquire_resp(sock_fd, seqno);
				if( res>0 )
					res = 8;
				break;

			case SMGP_DELIVER:	//短信下发
				
				msg_len = 0;
				reg_id = (unsigned char)sm_buf[10];
				fmt_id = (unsigned char)sm_buf[11];
	  			msg_len = (unsigned char)sm_buf[68];
				
				for(i=0; i<10; i++)
					msg_id[i] = sm_buf[i];
				msg_id[10] = 0;

				memset(smcmsg_id, 0, sizeof(smcmsg_id));
				for(i=0; i<10; i++)
				{
					sprintf(tt, "%02X", (unsigned char)msg_id[i]);
					strcat(smcmsg_id, tt);
				}
				smcmsg_id[20] = 0;

				if( debug_flag )
					printf(" s msg_id = %s!\n", smcmsg_id);

				if( reg_id==0 )	//非状态报告
				{
					for(i=26; i<47; i++)
						src[i-26] = sm_buf[i];
					src[21] = 0;
					
					for(i=47; i<68; i++)
						dest[i-47] = sm_buf[i];
					dest[21] = 0;

					if( debug_flag )
					{
						printf(" s src = %s!\n", src);
						printf(" s dest = %s!\n", dest);
					}

					for(i=69; i<69+msg_len; i++)
						content[i-69] = sm_buf[i];
					content[msg_len] = 0;

					if( fmt_id==8 )
						UNI_GBK(content, msg_len);
				
					/* IIS->ICP */
					memcpy(tt, content, 4);
					res = Hex2Int(tt);
					sprintf(iis_id, "%d", res);

					for(i=5; i<22; i++)
					{
						src[i-5] = content[i];
						if( content[i]==0x00 )
							i=30;
					}

					len = 5+strlen(src)+1;
					memcpy(service_id, content+len, 10);
					cut_ctl(service_id);
					len+=10;
					res = (unsigned char)content[len];	
					sprintf(iis_flag, "%d", res);

					res = msg_len-len-1;
					if( res<0 )
						res = 0;

					memcpy(msg, content+len+1, res);
					sprintf(conlen, "%d", res);

					strcpy(st, "B");

					if( debug_flag )
					{
						printf(" s st = %s!\n", st);
						printf(" s src = %s!\n", src);
						printf(" s dest = %s!\n", dest);
						printf(" s iis_id = %s!\n", iis_id);
						printf(" s service_id = %s!\n", service_id);
						printf(" s iis_flag = %s!\n", iis_flag);
						printf(" s conlen = %s!\n", conlen);
						printf(" s msg = %s!\n", msg);
					}

				}

				if( reg_id==1 )	//状态报告
				{

					for(i=69; i<79; i++)
						tmp_id[i-69] = sm_buf[i];
					tmp_id[10] = 0;

					memset(smcmsg_id, 0, sizeof(smcmsg_id));
					for(i=0; i<10; i++)
					{
						sprintf(tt, "%02X", (unsigned char)tmp_id[i]);
						strcat(smcmsg_id, tt);
					}
					smcmsg_id[20] = 0;
				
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
						printf(" s smcmsg_id = %s!\n", smcmsg_id);

					strcpy(st, "C");

					sprintf(msg, "20%s00:20%s00:%s:%s",submit_time, do_time, stat, smcmsg_id);

				}	

				res = smgp_deliver_resp(sock_fd, seqno, msg_id);
				if( res>0 )
					res = n+12;
				break;
			
			case SMGP_ACTIVE_TEST_RESP:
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

