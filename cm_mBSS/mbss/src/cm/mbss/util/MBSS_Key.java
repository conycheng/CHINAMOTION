/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.util;

public class MBSS_Key {

    //交易类型
    public static final String CM_OPEN_NEW_CUST 		= "KH001"; //新客户开户
    public static final String CM_OPEN_OLD_CUST 		= "KH002"; //老客户开户
    public static final String CM_OPEN_PRE_CUST 		= "KH003"; //预约客户开户
    public static final String CM_CHANGE_JBZL		    = "YD001"; //异动 - 更改基本资料
    public static final String CM_CHANGE_SFZL 			= "YD002"; //异动 - 更改身份资料
    public static final String CM_CHANGE_TSZL 			= "YD003"; //异动 - 更改托收资料
    public static final String CM_CHANGE_PWD 				= "YD004"; //异动 - 改密码
    public static final String CM_STOP_SERVICE			= "YD005"; //异动 - 暂停机
    public static final String CM_REOPEN_SERVICE 		= "YD006"; //异动 - 重开机
    public static final String CM_CHANGE_CARD 			= "YD007"; //异动 - 换卡
    public static final String CM_REPLACE_CARD 			= "YD008"; //异动 - 补卡
    public static final String CM_CHANGE_SERVNO 		= "YD009"; //异动 - 改号
    public static final String CM_CHANGE_CUST 			= "YD010"; //异动 - 过户
    public static final String CM_DELETE_SERVNO 		= "YD011"; //异动 - 预约销号
    public static final String CM_REOPEN_DELENO 		= "YD012"; //异动 - 预约销号重开机
    public static final String CM_CHANGE_ROAM 			= "YD013"; //异动 - 更改漫游
    public static final String CM_CHANGE_SERVICE 		= "YD014"; //异动 - 更改业务
    public static final String CM_CHANGE_ADDVALUE 	= "YD015"; //异动 - 更改增值业务
    public static final String CM_CHANGE_PACK 			= "YD016"; //异动 - 更改服务计划
    public static final String CM_CARD_YD 					= "YD017"; //异动 - 双飞卡异动

    //实体状态//交易状态
    public static final String CM_NORMAL = "1"; //可用
    public static final String CM_DELETE = "0"; //已作废（被冲）。
    public static final String CM_VOID = "2"; //红单交易
    
    
    //费用项目
    public static final String CM_FEE_DELAY = "ZN";
    public static final String CM_FEE_BALANCE="YE";

    //应付款状态。
    public static final String CM_ACCOUNT_NORMAL = "0"; //正常（未收取）
    public static final String CM_ACCOUNT_CHECKED = "1"; //已经收取
    public static final String CM_ACCOUNT_HUND = "2"; //已挂起的帐单
    public static final String CM_ACCOUNT_PAYING = "3"; //托收中的帐单。
    public static final String CM_ACCOUNT_SUSPEND = "4"; //呆帐
    public static final String CM_ACCOUNT_BAD = "5"; //坏帐

    //应付款生成类型。
    public static final String CM_ACCOUNT_BUSINESS = "1";
    public static final String CM_ACCOUNT_BILLING = "2";


}