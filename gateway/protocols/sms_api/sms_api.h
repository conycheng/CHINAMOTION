/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

#include <stdio.h>
#include <time.h>
#include <string.h>

/* SMPP 3.3 3.4 */
#define GENERIC_NACK				0x80000000
#define BIND_RECEIVER				0x00000001
#define BIND_RECEIVER_RESP			0x80000001
#define BIND_TRANSMITTER			0x00000002
#define BIND_TRANSMITTER_RESP		0x80000002
#define QUERY_SM					0x00000003
#define QUERY_SM_RESP				0x80000003
#define SUBMIT_SM					0x00000004
#define SUBMIT_SM_RESP				0x80000004
#define DELIVER_SM					0x00000005
#define DELIVER_SM_RESP				0x80000005
#define UNBIND						0x00000006
#define UNBIND_RESP					0x80000006
#define REPLACE_SM					0x00000007
#define REPLACE_SM_RESP				0x80000007
#define CANCEL_SM					0x00000008
#define CANCEL_SM_RESP				0x80000008
#define ENQUIRE_LINK				0x00000015
#define ENQUIRE_LINK_RESP			0x80000015
#define SUBMIT_MULTI				0x00000021
#define SUBMIT_MULTI_RESP			0x80000021


/* CMPP 2.0 */
#define CMPP_CONNECT				0x00000001
#define CMPP_CONNECT_RESP			0x80000001
#define CMPP_TERMINATE				0x00000002
#define CMPP_TERMINATE_RESP			0x80000002
#define CMPP_SUBMIT					0x00000004
#define CMPP_SUBMIT_RESP			0x80000004
#define CMPP_DELIVER				0x00000005
#define CMPP_DELIVER_RESP			0x80000005
#define CMPP_QUERY					0x00000006
#define CMPP_QUERY_RESP				0x80000006
#define CMPP_CANCEL					0x00000007
#define CMPP_CANCEL_RESP			0x80000007
#define CMPP_ACTIVE_TEST			0x00000008
#define CMPP_ACTIVE_TEST_RESP		0x80000008
#define CMPP_FWD					0x00000009
#define CMPP_FWD_RESP				0x80000009
#define CMPP_MT_ROUTE				0x00000010
#define CMPP_MT_ROUTE_RESP			0x80000010
#define CMPP_MO_ROUTE				0x00000011
#define CMPP_MO_ROUTE_RESP			0x80000011
#define CMPP_GET_ROUTE				0x00000012
#define CMPP_GET_ROUTE_RESP			0x80000012
#define CMPP_MT_ROUTE_UPDATE		0x00000013
#define CMPP_MT_ROUTE_UPDATE_RESP	0x80000013
#define CMPP_MO_ROUTE_UPDATE		0x00000014
#define CMPP_MO_ROUTE_UPDATE_RESP	0x80000014
#define CMPP_PUSH_MT_ROUTE_UPDATE		0x00000015
#define CMPP_PUSH_MT_ROUTE_UPDATE_RESP	0x80000015
#define CMPP_PUSH_MO_ROUTE_UPDATE		0x00000016
#define CMPP_PUSH_MO_ROUTE_UPDATE_RESP	0x80000016


/* SGIP 1.2 */
#define SGIP_BIND					0x00000001
#define SGIP_BIND_RESP				0x80000001
#define SGIP_UNBIND					0x00000002
#define SGIP_UNBIND_RESP			0x80000002
#define SGIP_SUBMIT					0x00000003
#define SGIP_SUBMIT_RESP			0x80000003
#define SGIP_DELIVER				0x00000004
#define SGIP_DELIVER_RESP			0x80000004
#define SGIP_REPORT					0x00000005
#define SGIP_REPORT_RESP			0x80000005
#define SGIP_ADDSP					0x00000006
#define SGIP_ADDSP_RESP				0x80000006
#define SGIP_MODIFYSP				0x00000007
#define SGIP_MODIFYSP_RESP			0x80000007
#define SGIP_DELETESP				0x00000008
#define SGIP_DELETESP_RESP			0x80000008
#define SGIP_QUERYROUTE				0x00000009
#define SGIP_QUERYROUTE_RESP		0x80000009
#define SGIP_ADDTELESEG				0x0000000A
#define SGIP_ADDTELESEG_RESP		0x8000000A
#define SGIP_MODIFYTELESEG			0x0000000B
#define SGIP_MODIFYTELESEG_RESP		0x8000000B
#define SGIP_DELETETELESEG			0x0000000C
#define SGIP_DELETETELESEG_RESP		0x8000000C
#define SGIP_ADDSMG					0x0000000D
#define SGIP_ADDSMG_RESP			0x8000000D
#define SGIP_MODIFYSMG				0x0000000E
#define SGIP_MODIFYSMG_RESP			0x0000000E
#define SGIP_DELETESMG				0x0000000F
#define SGIP_DELETESMG_RESP			0x8000000F
#define SGIP_CHECKUSER				0x00000010
#define SGIP_CHECKUSER_RESP			0x80000010
#define SGIP_USERRPT				0x00000011
#define SGIP_USERRPT_RESP			0x80000011
#define SGIP_TRACE					0x00001000
#define SGIP_TRACE_RESP				0x80001000
#define SGIP_ENQUIRE				0x10000001
#define SGIP_ENQUIRE_RESP			0x10000010

/* SMGP 1.3 */
#define SMGP_LOGIN					0x00000001	
#define SMGP_LOGIN_RESP				0x80000001
#define SMGP_SUBMIT					0x00000002
#define SMGP_SUBMIT_RESP			0x80000002
#define SMGP_DELIVER				0x00000003
#define SMGP_DELIVER_RESP			0x80000003
#define SMGP_ACTIVE_TEST			0x00000004
#define SMGP_ACTIVE_TEST_RESP		0x80000004
#define SMGP_FORWARD				0x00000005
#define SMGP_FORWARD_RESP			0x80000005
#define SMGP_EXIT					0x00000006
#define SMGP_EXIT_RESP				0x80000006
#define SMGP_QUERY					0x00000007
#define SMGP_QUERY_RESP				0x80000007
#define SMGP_MT_ROUTE_UDATE			0x00000008
#define SMGP_MT_ROUTE_UDATE_RESP	0x80000008
#define SMGP_MO_ROUTE_UPDATE		0x00000009
#define SMGP_MO_ROUTE_UPDATE_RESP	0x80000009

/* SMIAS 2.0 */
#define	SMIA_NACK_RESP				0x80000000
#define	SMIA_LOGIN					0x00000001
#define	SMIA_LOGIN_RESP				0x80000001
#define	SMIA_LOGOUT					0x00000002
#define	SMIA_LOGOUT_RESP			0x80000002
#define	SMIA_ROUTE					0x00000003
#define	SMIA_ROUTE_RESP				0x80000003
#define	SMIA_SUBMIT					0x00000004
#define	SMIA_SUBMIT_RESP			0x80000004
#define	SMIA_DELIVER				0x00000005
#define	SMIA_DELIVER_RESP			0x80000005
#define	SMIA_QUERY					0x00000006
#define	SMIA_QUERY_RESP				0x80000006
#define	SMIA_CANCEL					0x00000007
#define	SMIA_CANCEL_RESP			0x80000007
#define	SMIA_ACTIVE					0x00000008
#define	SMIA_ACTIVE_RESP			0x80000008
#define	SMIA_FWD_SUBMIT 			0x00000009
#define	SMIA_FWD_SUBMIT_RESP		0x80000009
#define	SMIA_FWD_DELIVER			0x0000000A
#define	SMIA_FWD_DELIVER_RESP		0x8000000A
#define	SMIA_ICPMO_LOGIN			0x0000000B
#define	SMIA_ICPMO_LOGIN_RESP		0x8000000B
#define	SMIA_ICPMO_REQ				0x0000000C
#define	SMIA_ICPMO_REQ_RESP			0x8000000C
#define	SMIA_ICPMO_LOGOUT			0x0000000D
#define	SMIA_ICPMO_LOGOUT_RESP		0x8000000D

char LogPath[128];
char errlog[128];
char mtlog[128];
char molog[128];
char mocon[128];
int  debug_flag;

struct smpp_head
{
    unsigned int msg_len;
    unsigned int cmd_id;
    unsigned int cmd_status;
    unsigned int seq_no;
};

struct cmpp_head
{
    unsigned int msg_len;
    unsigned int cmd_id;
    unsigned int seq_no;
};

struct sgip_head
{
    unsigned int msg_len;
    unsigned int cmd_id;
    unsigned int seq_no1;
    unsigned int seq_no2;
    unsigned int seq_no3;
};

struct smgp_head
{
	unsigned int msg_len;
	unsigned int cmd_id;
	unsigned int seq_no;
};

struct Msg_Id
{
    unsigned long long  msgid;
};

/* End */


