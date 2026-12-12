/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
	
/******************************************************************
 OOOOOOOO
 OOOOOOOO	Created	By Jeb.Wu	2002.08
 OOOOOOOO
 OOOOOOOO	add cmpp_smia()	Jeb.Wu	2002.11
 OOOOOOOO	add smgp_tssx() smgp_asiainfo()	Jeb.Wu	2002.12
 OOOOOOOO
 ***	短信协议ID：
 ***		1	SMPP：短信中心短信协议
 ***		2	CMPP：移动短信网关协议
 ***		3	SGIP：联通短信网关协议
 ***		4	SMGP：固网短信网关协议
 ***		5	SMIA：东软修改CMPP协议
 ***	
 ***	各地短信网关软件提供商企业ID
 ***		1	华为
 ***		2	清华深讯
 ***		3	亚信
 ***		4	东软
 ***
 ***	icp_id	组成：短信协议ID+100*各地短信网关提供商企业ID
 ***
 ***
 ***
 ******************************************************************/
#include <stdio.h>

//联通SGIP1.2 错误代码
char *sgip_error(int errno);

//华为：广州IOD CMPP2.0 错误代码
char *cmpp_hw(int errno);

//东软： 江西CMPP2.0错误代码 
char *cmpp_smia(int errno);

//清华深讯 深圳固网SMGP1.3 错误代码
char *smgp_tssx(int errno);

//清华深讯 CMPP2.0错误代码
char *cmpp_tssx(int errno);

//亚信 CMPP2.0错误代码
char *cmpp_asiainfo(int errno);

//亚信 上海天津固网SMGP1.3错误代码
char *smgp_asiainfo(int errno);

//短信错误代码总汇
char *sms_error(int protocol_id, int corp_id, int errno);

/* 联通SGIP1.2 错误代码 */
char *sgip_error(int errno)
{
	static char	tmp[256];

	switch( errno )
	{
		case 0:
			strcpy(tmp, "无错误，命令正确接收");
			break;

		case 1:
			strcpy(tmp, "非法登录，如登录名、口令出错、登录名与口令不符等");
			break;

		case 2:
			strcpy(tmp, "重复登录，如在同一TCP/IP连接中连续两次以上请求登录");
			break;

		case 3:
			strcpy(tmp, "连接过多，指单个节点要求同时建立的连接数过多");
			break;

		case 4:
			strcpy(tmp, "登录类型错，指bind命令中的ogintype字段出错");
			break;

		case 5:
			 strcpy(tmp, "参数格式错，指命令中参数值与参数类型不符或与协议规定的范围不符");
			break;

		case 6:
		 	strcpy(tmp, "非法手机号码，协议中所有手机号码字段出现非86130号码或手机号码前未加86时都应报错");
			break;

		case 7:
			strcpy(tmp, "消息ID错");
			break;

		case 8:
			strcpy(tmp, "信息长度错");
			break;

		case 9:
			strcpy(tmp, "非法序列号，包括序列号重复、序列号格式错误等");
			break;

		case 10:
			strcpy(tmp, "非法操作GNS");

		case 11:	
			 strcpy(tmp, "点忙，指本节点存储队列满或其他原因，暂时不能提供服务的情况");
			break;

		case 21:
			 strcpy(tmp, "目的地址不可达，指路由表存在路由且消息路由正确但被路由的节点暂时不能提供服务的情况");
			break;

		case 22:
			strcpy(tmp, "路由错，指路由表存在路由但消息路由出错的情况，如转错SMG等");
			break;

		case 23:
			strcpy(tmp, "路由不存在，指消息路由的节点在路由表中不存在");
			break;

		case 24:
			strcpy(tmp, "计费号码无效，鉴权不成功时反馈的错误信息");
			break;

		case 25:
			strcpy(tmp, "用户不能通信(如不在服务区、未开机等情况)");
			break;

		case 26:
			strcpy(tmp, "手机内存不足");
			break;

		case 27:
			strcpy(tmp, "手机不支持短消息");
			break;

		case 28:
			strcpy(tmp, "手机接收短消息出现错误");
			break;

		case 29:
			strcpy(tmp, "不知道的用户");
			break;

		case 30:
			strcpy(tmp, "不提供此功能");
			break;

		case 31:
			strcpy(tmp, "非法设备");
			break;

		case 32:
			strcpy(tmp, "系统失败");
			break;

		case 33:
			strcpy(tmp, "短信中心队列满");
			break;
		
		default:
			strcpy(tmp, "其它错误码(待定义)");
			break;
	}
	
	return tmp;
}

/* 华为：广州IOD CMPP2.0 错误代码 */
char *cmpp_hw(int errno)
{
	static char	tmp[256];

	switch( errno )
	{
		case 0:
			strcpy(tmp, "E_SUCCESS 成功");
			break;

		case 1:
			strcpy(tmp, "E_NOT_INITIAIZED INTERFACE没有初始化");
			break;

		case 2:
			strcpy(tmp, "E_ACK_COMMAND_ERROR 回包命令字错误");
			break;

		case 3: 
			strcpy(tmp, "E_NEWMEMORY_ERROR 分配内存错误");
			break;

		case 4:
			strcpy(tmp, "E_OTHER_ERROR 其他错误");
			break;

		case 5:
			strcpy(tmp, "E_SA_BUFF_TOOBIG SEND缓冲区太大");
			break;

		case 6:
			strcpy(tmp, "E_SA_POCKET_UNINTEGRATE SEND包不完整");
			break;

		case 7:
			strcpy(tmp, "E_SA_PROTOCO_ERROR 协议错");
			break;

		case 8:
			strcpy(tmp, "E_SA_PROTOCO_NO_SUPPORT 协议不支持该格式");
			break;

		case 9:
			strcpy(tmp, "E_SA_CODE_OTHER_ERROR 编码其他错误");
			break;

		case 10:
			strcpy(tmp, "E_SA_TIMEOUT 传送超时");
			break;

		case 11:
			strcpy(tmp, "E_SA_NO_ENOUGH_BUFFER 接收缓冲区不够大");
			break;

		case 12:
			strcpy(tmp, "E_SA_WAITFAIED 等待失败");
			break;

		case 13:
			strcpy(tmp, "E_SA_SEND_FAIED 发送失败");
			break;

		case 14:
			strcpy(tmp, "E_SUBMIT_ORGADDR_ERROR 源地址错误");
			break;

		case 15:
			strcpy(tmp, "E_SUBMIT_DESTADDR_ERROR 目的地址错误");
			break;

		case 16:
			strcpy(tmp, "E_SUBMIT_SCHEDUE_ERROR 参数定时时间错误");
			break;

		case 17:
			strcpy(tmp, "E_SUBMIT_EXPIRE_ERROR 参数超时时间错误");
			break;

		case 18:
			strcpy(tmp, "E_SUBMIT_DCS_ERROR 参数DCS错误");
			break;

		case 19:
			strcpy(tmp, "E_SUBMIT_DCS_CONVERT_ERROR 数据变换错误");
			break;

		case 20:
			strcpy(tmp, "E_SUBMIT_UDHI_ERROR 参数UDHI错误");
			break;

		case 21:
			strcpy(tmp, "E_SUBMIT_UD_ERROR 用户数据错误");
			break;

		case 22:
			strcpy(tmp, "E_SUBMIT_OVER_MO 超过最大提交数");
			break;

		case 23:
			strcpy(tmp, "E_SUBMIT_OVER_MT 超过最大下发数");
			break;

		case 24:
			strcpy(tmp, "E_SUBMIT_INVAID_USER 无效用户，或者用户无权");
			break;

		case 25:
			strcpy(tmp, "E_SUBMIT_INVAID_DATA_FORMAT 无效数据格式");
			break;

		case 26:
			strcpy(tmp, "E_SUBMIT_ADDR_ERROR 地址错误");
			break;

		case 27:
			strcpy(tmp, "E_SUBMIT_CREATE_MESSAGE_ERROR 生成短讯错误");
			break;

		case 28:
			strcpy(tmp, "ERYSMSTATUS_SM_NOT_EXIST 短讯不存在");
			break;

		case 29:
			strcpy(tmp, "ERYSMSTATUS_SM_OTHER_ERR 查询其他错误");
			break;

		case 30:
			strcpy(tmp, "ERYSMSTATUS_ADDR_ERROR 地址错误");
			break;

		case 31:
			strcpy(tmp, "ERYSMDETAI_SM_DETAIS_ZERO 查询不到此");
			break;

		case 32:
			strcpy(tmp, "ERYSMDETAI_SM_DETAIS_FAI 查询失败");
			break;

		case 33:
			strcpy(tmp, "ERYSMDETAI_CONVERT_ERROR 用户数据编码出错");
			break;

		case 34:
			strcpy(tmp, "ERYSMDETAI_EN_ERROR EN参数出错");
			break;

		case 35:
			strcpy(tmp, "ERYSMDETAI_SM_ADDR_ERROR 地址错误");
			break;

		case 36:
			strcpy(tmp, "E_CANCESM_ACK_STATUS_ERROR 回包的STATUS指示出错");
			break;

		case 37:
			strcpy(tmp, "E_REPACESM_ORGADDR_ERROR 源地址错误");
			break;

		case 38:
			strcpy(tmp, "E_REPACESM_SCHEDUE_ERROR 定时数据错误");
			break;

		case 39:
			strcpy(tmp, "E_REPACESM_EXPIRE_ERROR 超时数据错误");
			break;

		case 40:
			strcpy(tmp, "E_REPACESM_DCS_ERROR DCS错误");
			break;

		case 41:
			strcpy(tmp, "E_REPACESM_DCS_CONVERT_ERROR 用户数据编码出错");
			break;

		case 42:
			strcpy(tmp, "E_REPACESM_UD_ERROR 用户数据错误");
			break;

		case 43:
			strcpy(tmp, "E_REPACESM_SM_WORKING 短讯正在下发");
			break;

		case 44:
			strcpy(tmp, "E_REPACESM_SM_ADDR_ERROR 短讯地址错误");
			break;

		case 45:
			strcpy(tmp, "E_REPACESM_SM_INVAID_SOURCE_ADDR 无效的源地址");
			break;

		case 46:
			strcpy(tmp, "E_REPACESM_SM_NO_SUCH_SM 没有指定的短讯");
			break;

		case 47:
			strcpy(tmp, "E_REPACESM_SM_INVAID_DATA_TYPE 无效数据类型");
			break;

		case 48:
			strcpy(tmp, "E_REPACESM_SM_FAI 替换失败");
			break;

		case 49:
			strcpy(tmp, "ERYSMS_DIR_ERROR 参数DIR错");
			break;

		case 50:
			strcpy(tmp, "ERYSMS_ADDR_ERROR 参数用户地址错误");
			break;

		case 51:
			strcpy(tmp, "ERYSMS_DATETIME_ERROR 参数开始时间错误");
			break;

		case 52:
			strcpy(tmp, "ERYSMS_FINATIME_ERROR 参数结束时间错误");
			break;

		case 53:
			strcpy(tmp, "RYSMS_NUMBER_ERROR 参数查询条数错误");
			break;

		case 54:
			strcpy(tmp, "ERYSMS_ACK_STATUS_ERROR 回包的STATUS指示出错");
			break;

		case 55:
			strcpy(tmp, "E_ADDSUB_SUBID_ERROR 参数用户号码错误");
			break;

		case 56:
			strcpy(tmp, "E_ADDSUB_SUBNAME_ERROR 参数用户姓名错误");
			break;

		case 57:
			strcpy(tmp, "E_ADDSUB_SUBADDRESS_ERROR 参数用户地址错误");
			break;

		case 58:
			strcpy(tmp, "E_ADDSUB_PASSWORD_ERROR 参数用户密码错误");
			break;

		case 59:
			strcpy(tmp, "E_ADDSUB_USER_AREADY_EXIST 用户已经存在");
			break;

		case 60:
			strcpy(tmp, "E_ADDSUB_ADD_USER_FAI 添加用户失败");
			break;

		case 61:
			strcpy(tmp, "E_DEETESUB_SUBID_ERROR 参数用户号码错误");
			break;

		case 62:
			strcpy(tmp, "E_DEETESUB_USER_NOT_EXIST 用户不存在");
			break;

		case 63:
			strcpy(tmp, "E_DEETESUB_USER_DE_FAI 删除用户失败");
			break;

		case 64:
			strcpy(tmp, "E_MODIFYSUB_SUBID_ERROR 参数用户号码错误");
			break;

		case 65:
			strcpy(tmp, "E_MODIFUSUB_SUBNAME_ERROR 参数用户姓名错误");
			break;

		case 66:
			strcpy(tmp, "E_MODIFYSUB_SUBADDRESS_ERROR 参数用户地址错误");
			break;

		case 67:
			strcpy(tmp, "E_MODIFYSUB_PASSWORD_ERROR 参数用户密码错误");
			break;

		case 68:
			strcpy(tmp, "E_MODIFYSUB_FAI 修改用户失败");
			break;

		case 69:
			strcpy(tmp, "E_MODIFYSUB_SUB_NOT_EXIST 用户不存在");
			break;

		case 70:
			strcpy(tmp, "E_ENQUIRESUB_SUBID_ERROR 参数用户号码错误");
			break;

		case 71:
			strcpy(tmp, "E_ENQUIRESUB_USER_NOT_EXIST 用户不存在");
			break;

		case 72:
			strcpy(tmp, "E_ENQUIREINK_ERROR 握手失败");
			break;

		case 73:
			strcpy(tmp, "E_DVSM_GETDATA_FAIED GETDATA失败");
			break;

		case 74:
			strcpy(tmp, "E_DVSM_DCS_ERROR 解码出错");
			break;

		case 75:
			strcpy(tmp, "E_NO_RIGHT 没有权限");
			break;

		default:
			strcpy(tmp, "其他未定义错误信息");
			break;
	}

	return tmp;

}

/* 东软： 江西CMPP2.0错误代码 */
char *cmpp_smia(int errno)
{
	static char	tmp[256];

	switch( errno )
	{
		case 0:
			strcpy(tmp, "正确");
			break;

		case 1:
			strcpy(tmp, "其他错误");
			break;

		case 2:
			strcpy(tmp, "不合法的消息长度");
			break;

		case 3:
			strcpy(tmp, "不能识别的命令");
			break;

		case 4:
			strcpy(tmp, "同步错误");
			break;

		case 5:
			strcpy(tmp, "不合法的消息结构");
			break;

		case 16:
			strcpy(tmp, "不合法的SP ID ");
			break;

		case 17:
			strcpy(tmp, "不合法的SP认证 ");
			break;

		case 18:
			strcpy(tmp, "不合法的绑定类型 ");
			break;

		case 19:
			strcpy(tmp, "已经正确BIND ");
			break;

		case 20:
			strcpy(tmp, "超过最大允许连接数");
			break;

		case 21:
			strcpy(tmp, "尚未正确Bind");
			break;

		case 22:
			strcpy(tmp, "不支持的版本");
			break;

		case 32:
			strcpy(tmp, "不合法的消息模式");
			break;

		case 33:
			strcpy(tmp, "不合法的数据编码");
			break;

		case 34:
			strcpy(tmp, "不合法的服务类型");
			break;

		case 35:
			strcpy(tmp, "不合法的计费类型");
			break;

		case 36:
			strcpy(tmp, "不合法的日期格式");
			break;

		case 37:
			strcpy(tmp, "目标地址数量过多");
			break;

		case 38:
			strcpy(tmp, "短消息过长");
			break;

		case 39:
			strcpy(tmp, "不合法的msisdn");
			break;

		case 40:
			strcpy(tmp, "不合法的参数");
			break;

		case 41:
			strcpy(tmp, "没有目的地址");
			break;

		case 42:
			strcpy(tmp, "没有权限");
			break;

		case 43:
			strcpy(tmp, "找不到路由");
			break;

		case 44:
			strcpy(tmp, "系统错误");
			break;

		case 45:
			strcpy(tmp, "信息费过大");
			break;

		case 46:
			strcpy(tmp, "定时发送时间太大");
			break;

		case 47:
			strcpy(tmp, "发送队列满");
			break;

		case 48:
			strcpy(tmp, "不合法的源地址");
			break;

		case 49:
			strcpy(tmp, "不合法的计费用户类型");
			break;

		case 50:
			strcpy(tmp, "不合法的计费用户");
			break;

		case 64:
			strcpy(tmp, "不合法的消息标识");
			break;

		case 65:
			strcpy(tmp, "包序号重复");
			break;

		case 66:
			strcpy(tmp, "包序号越界");
			break;

		case 67:
			strcpy(tmp, "找不到对应message id的短消息");

		default:
			strcpy(tmp, "其他未定义错误");
			break;
	}

	return tmp;

}

/* 清华深讯 深圳固网SMGP1.3 错误代码 */
char *smgp_tssx(int errno)
{
	static char	tmp[256];
	
	switch( errno )
	{
		case 0:
			strcpy(tmp, "成功");
			break;

		case 3:
			strcpy(tmp, "消息结构错消息结构不符SMGP 协议");
			break;

		case 4:
			strcpy(tmp, "非法短消息长度MsgLength");
			break;

		case 5:
			strcpy(tmp, "非法资费代码FeeCode");
			break;

		case 7:
			strcpy(tmp, "非法业务类型ServiceId");
			break;

		case 8:
			strcpy(tmp, "短消息发送速度太快(系统忙)");
			break;

		case 10: 
			strcpy(tmp, "非法CP 编号");
			break;

		case 11:
			strcpy(tmp, "非法信息格式MsgFormat");
			break;

		case 12:
			strcpy(tmp, "非法资费类别FeeType");
			break;

		case 13:
			strcpy(tmp, "非法存活有效期ValidTime");
			break;

		case 14:
			strcpy(tmp, "非法定时发送时间AtTime");
			break;

		case 15:
			strcpy(tmp, "非法计费号码ChargeTermId");
			break;

		case 16:
			strcpy(tmp, "非法目标号码DestTermId");
			break;

		case 17:
			strcpy(tmp, "不能打开目标号码文件DestTermIdFile");
			break;

		case 18:
			strcpy(tmp, "不能打开短消息内容文件MsgFile");
			break;

		case 20:
			strcpy(tmp, "连接短消息网关失败");
			break;

		case 21:
			strcpy(tmp, "登录失败(认证错)");
			break;

		case 23:
			strcpy(tmp, "发送队列满");
			break;

		case 25:
			strcpy(tmp, "命令字错RequestId");
			break;

		case 26:
			strcpy(tmp, "序列号错SequenceId");
			break;

		case 29:
			strcpy(tmp, "版本号不匹配本协议版本号为V1.3");
			break;

		case 30:
			strcpy(tmp, "非法消息类型MsgType");
			break;

		case 31:
			strcpy(tmp, "非法优先级MsgLevel");
			break;

		case 35:
			strcpy(tmp, "非法时间格式时间格式遵循SMPP 协议");
			break;

		case 38:
			strcpy(tmp, "非法查询类型QueryType");
			break;

		case 39:
			strcpy(tmp, "路由错误路由不可及");
			break;

		case 40:
			strcpy(tmp, "非法包月/封顶费FixedFee");
			break;

		case 46:
			strcpy(tmp, "非法发送用户号码SrcTermId");
			break;

		case 99:
			strcpy(tmp, "系统错误");
			break;

		default:
			strcpy(tmp, "保留");
			break;
	}
	
	return tmp;
}

/* 清华深讯 CMPP2.0错误代码 */
char *cmpp_tssx(int errno)
{
	static char tmp[256];
	
	switch( errno )
	{
		case 0:
			strcpy(tmp, "成功");
			break;

		default:
			strcpy(tmp, "其他错误");
			break;
	}

	return tmp;
}

/* 亚信 CMPP2.0错误代码 */
char *cmpp_asiainfo(int errno)
{
	static char tmp[256];

	switch( errno )
	{
		case 0:
			strcpy(tmp, "ERROR_CODE_OK成功");
			break;

		case 1:
			strcpy(tmp, "消息结构错");
			break;

		case 2:
			strcpy(tmp, "命令字错");
			break;

		case 3:
			strcpy(tmp, "消息序号重复");
			break;

		case 4:
			strcpy(tmp, "ERROR_CODE_INVALID_LEN非法短信长度");
			break;

		case 5:
			strcpy(tmp, "ERROR_CODE_INVALID_FEECODE非法资费代码");
			break;

		case 6:
			strcpy(tmp, "ERROR_CODE_TOO_LONG短信长度超长");
			break;

		case 7:
			strcpy(tmp, "ERROR_CODE_INVALID_SERVICEID非法业务类型");
			break;

		case 8:
			strcpy(tmp, "ERROR_CODE_TOO_FAST短信发送速度太快");
			break;
		
		case 10:
			strcpy(tmp, "ERROR_CODE_INVALID_ICP非法ICP 编号");
			break;

		case 11:
			strcpy(tmp, "ERROR_CODE_INVALID_MSGFORMAT非法信息格式");
			break;

		case 12:
			strcpy(tmp, "ERROR_CODE_INVALID_FEETYPE非法计费类别");
			break;
		
		case 13:
			strcpy(tmp, "ERROR_CODE_INVALID_VALIDTIME非法存活有效期");
			break;
		
		case 14:
			strcpy(tmp, "ERROR_CODE_INVALID_ATTIME非法定时发送时间");
			break;

		case 15:
			strcpy(tmp, "ERROR_CODE_INVALID_SRCTERMID非法源号码");
			break;

		case 16:
			strcpy(tmp, "ERROR_CODE_INVALID_DESTTERMID非法目标号码");
			break;

		case 17:
			strcpy(tmp, "ERROR_CODE_INVALID_DESTTERMIDFILE不能打开目标号码文件");
			break;
		
		case 18:
			strcpy(tmp, "ERROR_CODE_INVALID_MSGFILE不能打开短信内容文件");

		case 19:
			strcpy(tmp, "ERROR_CODE_INVALID_MSG非法短信(MsgContent)");
			break;

		case 20:
			strcpy(tmp, "ERROR_CODE_CONNECT_FAIL连接短信网关失败");
			break;

		case 21:
			strcpy(tmp, "ERROR_CODE_LOGIN_FAIL登录失败");
			break;
		
		case 22:
			strcpy(tmp, "ERROR_CODE_GET_RESP_FAIL接收结果数据包失败");
			break;

		case 23:
			strcpy(tmp, "ERROR_CODE_QUEUE_FULL发送队列满");
			break;

		case 24:
			strcpy(tmp, "超出系统限制");
			break;

		case 25:
			strcpy(tmp, "非法计费用户类型FeeUserType必须是0-3数字");
			break;
		
		case 26:
			strcpy(tmp, "非法被计费用户号码FeeTerminalId");
			break;

		case 99:
			strcpy(tmp, "ERROR_CODE_SYSTEM_ERROR系统错误");
			break;

		default:
			strcpy(tmp, "ERROR_CODE_UNKNOWN其他错误");
			break;
	}

	return tmp;
}

/* 亚信 上海天津固网SMGP1.3错误代码 */
char *smgp_asiainfo(int errno)
{
	static char tmp[256];
		
	switch( errno )
	{
		case 0:
			strcpy(tmp, "成功");
			break;
			
		case 3:
			strcpy(tmp, "消息格式错");
			break;

		case 4:
			strcpy(tmp, "非法短消息长度MsgLength>252");
			break;

		case 5:
			strcpy(tmp, "非法资费代码FeeCode>运营商规定上限");
			break;
			
		case 7:
			strcpy(tmp, "非法业务类型ServiceId");
			break;

		case 8:
			strcpy(tmp, "系统忙");
			break;

		case 10:
			strcpy(tmp, "非法CP编号");
			break;

		case 11:
			strcpy(tmp, "非法信息格式MsgFormat<>0/4/15(1.3版不支持短消息写卡操作和UCS2编码)");
			break;

		case 12:
			strcpy(tmp, "非法资费类别FeeType>04");
			break;

		case 13:
			strcpy(tmp, "非法存活有效期ValidTime<RealTime");
			break;

		case 14:
			strcpy(tmp, "非法定时发送时间AtTime<RealTime");
			break;

		case 15:
			strcpy(tmp, "非法计费号码ChargeTermId需为以零开头的数字字符串");
			break;

		case 16:
			strcpy(tmp, "非法目标号码DestTermId需为以零开头的数字字符串");
			break;

		case 17:
			strcpy(tmp, "不能打开目标号码文件DestTermIdFile");
			break;

		case 18:
			strcpy(tmp, "不能打开短消息内容文件MsgFile");
			break;

		case 20:
			strcpy(tmp, "连接短消息网关失败,失败原因包括超过最大连接数等");
			break;

		case 21:
			strcpy(tmp, "认证错,认证错原因包括密码错等");
			break;

		case 23:
			strcpy(tmp, "发送队列满");
			break;

		case 25:
			strcpy(tmp, "命令字错, 命令字不在SMGP协议规范REQUESTID规定范围内，或者不允许此类命令(如CP在接收状态下发送短消息)");
			break;

		case 26:
			strcpy(tmp, "序列号错,SEQUENCEID重复或者并非服务端期望(当服务端与客户端采用收发窗口机制时)");
			break;

		case 29:
			strcpy(tmp, "版本号不匹配Version字段与服务器支持协议版本不符");
			break;

		case 30:
			strcpy(tmp, "非法消息类型MsgType>6");
			break;

		case 31:
			strcpy(tmp, "非法优先级Priority>9");
			break;

		case 35:
			strcpy(tmp, "非法时间格式");
			break;

		case 38:
			strcpy(tmp, "非法查询类型QueryType");
			break;

		case 39:
			strcpy(tmp, "路由错误");
			break;

		case 40:
			strcpy(tmp, "非法包月/封顶费FixedFee>运营商规定上限");
			break;

		case 46:
			strcpy(tmp, "非法发送用户号码SrcTermId需为以0或者118开头的数字字符串");
			break;

		case 99:
			strcpy(tmp, "系统错误");
			break;

		default:
			strcpy(tmp, "保留");
			break;
	}
	
	return tmp;			
}

char *sms_error(int protocol_id, int corp_id, int errno)
{
	char	*tmp;

	switch( protocol_id )
	{
		case 1:	//smpp
			switch( corp_id )
			{
				case 1:
					tmp = cmpp_hw(errno);
					break;
				
				default:
					return NULL;
					break;
			}
			break;
		
		case 2:	//cmpp
			switch( corp_id )
			{
				case 1:
					tmp = cmpp_hw(errno);
					break;

				case 2:
					tmp = cmpp_tssx(errno);
					break;

				case 3:
					tmp = cmpp_asiainfo(errno);
					break;
					
				default:
					return NULL;
					break;
			}
			break;

		case 3:	//sgip
			tmp = sgip_error(errno);
			break;

		case 4:	//smgp
			switch( corp_id )
			{
				case 2:
					tmp = smgp_tssx(errno);
					break;

				case 3:
					tmp = smgp_asiainfo(errno);
					break;

				default:
					return NULL;
					break;

			}
			break;

		case 5:	//smia
			tmp = cmpp_smia(errno);
			break;
		
		default:
			return NULL;
			break;
	}
	
	return tmp;

}

/* End */

