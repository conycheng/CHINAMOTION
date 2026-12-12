/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _PKG_MDAP_
#define _PKG_MDAP_

/*******************************************************************/
/* 数据包 */
#define AUTH_VECTOR_LEN    16
#define DATAPACKETLENGTH   4096
#define PACKETHEADLENGTH   AUTH_VECTOR_LEN+28

#define INSERT_SP	480
#define UPDATE_SP	481
#define CLEAR_ALL	483
#define GET_SPINFO	156

#define CONNECT_ON	'1'
#define CONNECT_OFF	'0'



typedef struct data_packet
{
	unsigned short int iOperationCode __attribute__ ((packed));      /* 操作码            */
	short int          iReturnCode __attribute__ ((packed));         /* 返回码            */
	unsigned int       lFunctionCode __attribute__ ((packed));       /* 功能码            */
	char     cAuthVector[AUTH_VECTOR_LEN] __attribute__ ((packed));  /* sign name         */
	unsigned int       lSourceCode __attribute__ ((packed));         /* 源地址(节点地址)  */
	unsigned int       lDestinationCode __attribute__ ((packed));    /* 目标地址(节点地址)*/
	unsigned short     iPacketSerialNumber __attribute__ ((packed)); /* 数据包的序列号    */
	unsigned short     iStructNumber __attribute__ ((packed));       /* 结构数量          */
	unsigned short     iPriorityCode __attribute__ ((packed));       /* 优先级            */
	unsigned int       lReserve0 __attribute__ ((packed));           /* 保留              */
	unsigned short int iPacketLength __attribute__ ((packed));       /* 数据包的长度      */
	char   cPacketBuffer[DATAPACKETLENGTH] __attribute__ ((packed)); /* 数据缓冲          */
} DATA_PACKET;

typedef struct conn_info
{
    char  cSourceId[22]		__attribute__ ((packed));	/* 连接对象		*/
    int   lConnectSeqno		__attribute__ ((packed));	/* 连接序列号	*/
    short iConnectType		__attribute__ ((packed));	/* 连接类型		*/
	char  cConnectStates	__attribute__ ((packed));	/* 连接状态 	*/
    int   lPackageNumber1	__attribute__ ((packed));	/* 成功发包数	*/
    int   lPackageNumber2	__attribute__ ((packed));	/* 失败发包数	*/
    char  cReserved1[22]	__attribute__ ((packed));	/* 保留1        */
    int   lReserved2		__attribute__ ((packed));	/* 保留2        */
    char  cCreateTime[21]   __attribute__ ((packed));    /* 开户日期     */
    char  cModifyTime[21]   __attribute__ ((packed));    /* 最后修改日期 */
}CONN_INFO;

typedef struct
{
   unsigned int   lDescriptor __attribute__ ((packed));
   unsigned short int iTerminalType __attribute__ ((packed)); /* 终端类型               */ 
   unsigned int       lStart __attribute__ ((packed));        /* 开始用户号 OR 开始话路 */
   unsigned int       lEnd __attribute__ ((packed));
   unsigned short int iChannel __attribute__ ((packed));      /* 频点 OR 联网结点地址   */
   unsigned short int iStatus __attribute__ ((packed));
   unsigned char      cBackupFlag __attribute__ ((packed));   /* 是否有备用终端         */
}  CONNECTION_REQUEST_PACKET; 

/**********************************************************************/
/* SP基本数据结构 */
typedef struct sp_base
{
	char  cSpNumber[22] 	__attribute__ ((packed)); 	/* 接入号 		  */
	char  cServiceTag[11] 	__attribute__ ((packed)); 	/* 服务特征串     */
	char  cSpId[7] 			__attribute__ ((packed));   /* SP节点编号，	  */    
    char  cCorpId[6] 		__attribute__ ((packed)); 	/* 企业号         */
	char  cSmgId[7]			__attribute__ ((packed));   /*所属网关	*/
	short iAreaFlag			__attribute__ ((packed));	/*地区标志	*/
    int   lIpAddr 			__attribute__ ((packed));   /* IP地址         */
    short lPort 			__attribute__ ((packed));	/* 端口		      */
    char  cLogin[17] 		__attribute__ ((packed));   /* 登录名         */
    char  cPasswd[17] 		__attribute__ ((packed));   /* 密码           */
}SP_BASE;


void *ConnectInfo(void *);
void *MdapInit(void *);
#endif
