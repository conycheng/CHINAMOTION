/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

/* 交互与非交互  */
int IIS2CP(char *buf, char *seq_no, char *src, char *service_id, char *msg_id, char *msg)
{
	int		i, res;
	char	tt[5];
	
	memcpy(tt, buf, 4);
	res = Hex2Int(tt);
	sprintf(seq_no, "%d", res);
	
	memcpy(src, buf+5, 17);
	memcpy(service_id, buf+22, 10);

	/*
		订阅标识参数表
		0x00	取消订阅
		0x01	订阅信息
		0x02	点播信息
		0x03	交互式点播、订阅
		其他	保留
	*/
	res = (unsigned char)buf[32];	
	sprintf(msg_id, "%d", res);
	memcpy(msg, buf+33, strlen(buf)-33);

	return 1;
}

/* 非交互 */
int CP2IIS(int seq_no, int msg_type, char *cp_id, char *service_id, char *title, char *msg, int msg_len)
{
	int		i, res;
	int		len, sms_len, body_len;
	char	tt[5], buf[512], temp[512];
	
	memset(temp, 0, sizeof(temp));
	memset(buf, 0, sizeof(buf));

	memcpy(temp, cp_id, strlen(cp_id));
	memcpy(temp+8, service_id, strlen(service_id));
	
	switch( msg_type )
	{
		case 1:	//信息订阅非交互0x8082	
		case 2:	//信息点播0x8083
			if( msg_len>152 )
				msg_len = 152;

			memcpy(temp+18, title, strlen(title));
			temp[38] = 0xFF;
			memcpy(temp+39, msg, msg_len);
			body_len = 39+msg_len;
			break;

		case 3:	//常用语下载0x8084
			if( msg_len>40 )
				msg_len = 40;

			temp[18] = msg_len;
			memcpy(temp+19, msg, msg_len);
			body_len = 19+msg_len;
			break;

		case 4:	//铃声下载0x8085;
		case 5:	//话费详单下载0x8086
		case 6:	//话费帐单下载0x8087
			if( msg_len>152 )
				msg_len = 152;

			len = 1+msg_len+strlen(title);
			temp[18] = len;
			memcpy(temp+19, title, strlen(title));
			temp[39] = 0xFF;
			memcpy(temp+40, msg, msg_len);
			body_len = 40+msg_len;
			break;

		default:
			return -1;
			break;

	}

	buf[0] = 0x80;
	buf[1] = 130+msg_type;
	buf[2] = 5+body_len;
	Int2Hex(seq_no, tt);
	memcpy(buf+3, tt, 4);
	memcpy(buf+8, temp, body_len);

	sms_len = 8+body_len;

	return sms_len;

}

/* 交互 */
int CP2IISE(int seq_no, char *service_id, int enquire_id, int fee_type, int fee_code, int area_code, char *msg, int msg_len)
{
	int		i, res;
	char	len, sms_len, body_len;
	char	tt[5], buf[512], temp[512];

	memset(buf, 0, sizeof(buf));
	memset(temp, 0, sizeof(temp));

	
	temp[0] = 0x80;
	temp[1] = 0x81;
	temp[2] = 23+msg_len;
	Int2Hex(seq_no, tt);
	memcpy(temp+3, tt, 4);
	memcpy(temp+8, service_id, strlen(service_id));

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
	temp[18] = enquire_id;

	/*
		计费方式参数表
		0x00	包月计费
		0x01	按条计费
		0x02	按流量计费
		其他	保留
	*/
	temp[20] = fee_type;	
	Int2Hex(fee_code, tt);	//价格单位为分
	memcpy(temp+21, tt, 4);

	/* 
		服务代码参数表
		0x00	本地业务
		0x01	全国业务
		其他	保留
	*/
	temp[25] = area_code;
	
	memcpy(temp+26, msg, msg_len);
	
	sms_len = 26+msg_len;

}

/*
操作码参数表
0x0000	其他
0x8081	交互式订阅
0x8082	非交互式订阅
0x8083	信息点播
0x8084	软件升级
0x8085	铃声下载
0x8086	常用语
0x8087	话费详单查询
0x8088	话费帐单查询
其他	保留

加密方式参数表
0x00	不加密
0x01	DES加密
0x02	3DES加密
0x03	RSA加密
其他	保留
*/

