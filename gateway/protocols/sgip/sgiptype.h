/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef SGIPTYPE_H
#define SGIPTYPE_H

typedef unsigned char 	EUShort;
typedef unsigned short 	EEUShort;
typedef unsigned int 	EULong;

typedef unsigned char 	UINT_1;
typedef unsigned short 	UINT_2;
typedef unsigned int 	UINT_4;
typedef char 			INT_1;
typedef short 			INT_2;
typedef int 			INT_4;

#define HTTP_MAX_LEN 2048	/* HTTP包最大长度 */
#define SGIP_MAX_LEN 2048	/* SGIP包最大长度 */
#define SGIP_HEAD_LEN	20	/* SGIP包头长度 */

#define SPNUMBER_LEN 21		/* sp_number length */
#define CHARGENUMBER_LEN 21	/* charge_number length */
#define TIME_LEN 16			/* time length */
#define SHORT_TIME_LEN 12	/* time length */
#define USERINFO_LEN 16		/* name,passwd length */
#define CORPID_LEN 5		/* Corpid length */
#define SERVICETYPE_LEN 10	/* Service type length */
#define RESERVE_LEN 8		/* reserve length */
#define FEEVALUE_LEN 6		/* FeeValue length */
#define GIVENVALUE_LEN 6	/* GivenValue length */

#define BIND_LEN			61
#define BIND_RESP_LEN		29
#define UNBIND_LEN			20
#define UNBIND_RESP_LEN		20
#define EXT_KEEP_ALIVE_LEN			20
#define EXT_KEEP_ALIVE_RESP_LEN		20
#define SUBMIT_LEN			143		/* 136+7+21n+m */
#define SUBMIT_RESP_LEN		29
#define DELIVER_LEN			77		/* 75+2+n */
#define DELIVER_RESP_LEN	29+21
//#define REPORT_LEN			105
#define REPORT_LEN			64
#define REPORT_RESP_LEN		29
#define USERRPT_LEN			71
#define USERRPT_RESP_LEN	29
#define EXT_LEN				46

#define VFREPORT_LEN			148+8
#define VFREPORT_RESP_LEN			29

#define SGIP_BIND			0x1
#define SGIP_BIND_RESP		0x80000001
#define SGIP_UNBIND			0x2
#define SGIP_UNBIND_RESP	0x80000002
#define SGIP_SUBMIT			0x3
#define SGIP_SUBMIT_RESP	0x80000003
#define SGIP_DELIVER		0x4
#define SGIP_DELIVER_RESP	0x80000004
#define SGIP_REPORT			0x5
#define SGIP_REPORT_RESP	0x80000005
#define SGIP_ADDSP			0x6
#define SGIP_ADDSP_RESP		0x80000006
#define SGIP_MODIFYSP		0x7
#define SGIP_MODIFYSP_RESP	0x80000007
#define SGIP_DELETESP		0x8
#define SGIP_DELETESP_RESP	0x80000008
#define SGIP_QUERYROUTE		0x9
#define SGIP_QUERYROUTE_RESP	0x80000009
#define SGIP_ADDTELESEG		0xa
#define SGIP_ADDTELESEG_RESP	0x8000000a
#define SGIP_MODIFYTELESEG	0xb
#define SGIP_MODIFYTELESEG_RESP	0x8000000b
#define SGIP_DELETETELESEG	0xc
#define SGIP_DELETETELESEG_RESP	0x8000000c
#define SGIP_ADDSMG			0xd
#define SGIP_ADDSMG_RESP	0x8000000d
#define SGIP_MODIFYSMG		0xe
#define SGIP_MODIFYSMG_RESP	0x8000000e
#define SGIP_DELETESMG		0xf
#define SGIP_DELETESMG_RESP	0x8000000f
#define SGIP_CHECKUSER		0x10
#define SGIP_CHECKUSER_RESP	0x80000010
#define SGIP_USERRPT		0x11
#define SGIP_USERRPT_RESP	0x80000011
#define SGIP_BUSY			0x10000099
#define SGIP_VFREPORT		0x00000014
#define SGIP_VFREPORT_RESP	0x80000014

#define SGIP_RESP		0x80000000

#define SGIP_EXT_KEEP_ALIVE	0x10000001
#define SGIP_EXT_KEEP_ALIVE_RESP	0x10000010
#define SGIP_EXT_BIND		0x10000002
#define SGIP_EXT_BIND_RESP	0x90000002

#define SUCCESS			0	/* 无错误，命令正确 */
#define ERR_LOGIN_ILLEGAL		1	/* 非法登录 */
#define ERR_LOGIN_DUPLICATION		2	/* 重复登录 */
#define ERR_LOGIN_TYPE_WRONG		3	/* 登录类型错 */
#define ERR_LOGIN_NUMBER			4	/* 登录过多 */
#define ERR_PARAMETER_TYPE_WRONG		5	/* 参数格式错 */
#define ERR_RECVIVE_NUMBER_ILLEGAL 		6	/* 非法接收号码 */
#define ERR_COMMAND_ID 					7	/* 消息ID错 */
#define ERR_MESSAGE_OUT_OD_COMPASS 		8	/* 信息超长 */
#define ERR_SEQUENCE_NUMBER				9	/* 非法序列号，包括序列号重复、序列号格式错误等 */
#define ERR_SYSTEM_FAULT 				32	/* 系统失败 */

#define ERR_SYSTEM_BUSY	99		/* MsgQry FULL */
#define ERR_MSGQRY_FULL	99		/* MsgQry FULL */

#define FEE_SEND_INFORMATION_FREE		0	/* "短消息类型"为"发送"，对"计费用户号码"不计信息费，此类话单仅用于核减SP对称的信道费 */
#define FEE_USER_NUMBER_FREE		1	/* 对"计费用户号码"免费 */
#define FEE_USER_NUMBER_BY_PIECE 		2	/* 对"计费用户号码"按条计信息费 */
#define FEE_USER_NUMBER_BY_MONTH		3	/* 对"计费用户号码"按包月收取信息费 */
#define FEE_USER_NUMBER_BY_SP		4	/* 对"计费用户号码"的收费是由SP实现 */

/*

0	无错误，命令正确接收
1	非法登录，如登录名、口令出错、登录名与口令不符等。
2	重复登录，如在同一TCP/IP连接中连续两次以上请求登录。
3	连接过多，指单个节点要求同时建立的连接数过多。
4	登录类型错，指bind命令中的logintype字段出错。
5	参数格式错，指命令中参数值与参数类型不符或与协议规定的范围不符。
6	非法手机号码，协议中所有手机号码字段出现非86130号码或手机号码前未加"86"时都应报错。
7	消息ID错
8	信息长度错
10	非法操作GNS
21	目的地址不可达，指路由表存在路由且消息路由正确但被路由的节点暂时不能提供服务的情况
22	路由错，指路由表存在路由但消息路由出错的情况，如转错SMG等
23	路由不存在，指消息路由的节点在路由表中不存在
24	计费号码无效，鉴权不成功时反馈的错误信息
25	用户不能通信（如不在服务区、未开机等情况）
26	手机内存不足
27	手机不支持短消息
28	手机接收短消息出现错误
29	不知道的用户
30	不提供此功能
31	非法设备
32	系统失败

*/

typedef struct deliverstr
{
	char 	usernumber[21];
	char	spnumber[21];
    unsigned char    tp_pid;
    unsigned char    tp_udhi;
    unsigned char    messagecoding;
    unsigned int  messagelength;
    char    messagecontent[160];
}DeliverStr;

typedef struct reportstr
{
        unsigned int  sequencenumber1;
        unsigned int  sequencenumber2;
        unsigned int  sequencenumber3;
        char    usernumber[21];
        unsigned char    state;
        unsigned char    errcode;
}ReportStr;

extern void  SGIP_Init(char t_local_ip[],short t_local_port,char t_smg_ip[],short t_smg_port,int t_srcnode);
extern int   SGIP_Bind(char loginname[],char passwd[]);
extern int   SGIP_Submit(char spnumber[],
                char chargenumber[],
                int user_count,
                char usernumber[],
                char corpid[],
                char service_type[],
                UINT_1 fee_type,
                char fee_value[],
                char given_value[],
                UINT_1 agent_flag,
				UINT_1 mo_flag,
				UINT_1 priority,
				char expire_time[],
				char schedule_time[],
				UINT_1 report_flag,
				UINT_1 tp_pid,
				UINT_1 tp_udhi,
				UINT_1 message_coding,
				UINT_1 message_type,
				UINT_4 message_length,
				char message_content[],
				char reserve[],
                UINT_4 *sequencenumber1,
                UINT_4 *sequencenumber2,
                UINT_4 *sequencenumber3);
extern int   SGIP_Unbind();
extern int   SGIP_Listen();
extern int   SGIP_GetPackage(int waittime,int *type,DeliverStr *t_Deliverstr,ReportStr *t_Reportstr);

#endif
