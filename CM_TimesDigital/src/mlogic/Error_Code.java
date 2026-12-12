package mlogic;

/**
 * <p>Title: mlogic </p>
 * <p>Description:m.logic protocol   </p>
 * <p>Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.</p>
 * <p>Company: China Motion IT Ltd.</p>
 * @author not attributable
 * @version 1.0
 */

public class Error_Code {
  static public int ESMG_OK = 0; //	OK
  static public int ESMG_INVMSGTYPE = 1; //无效消息类型
  static public int ESMG_INVMSGSEQ = 2; //	无效序列号
  static public int ESMG_REQMORATT = 3; //	缺少属性
  static public int ESMG_INVSRCNUM = 5; //	无效源地址
  static public int ESMG_INVDESNUM = 6; //	无效目标地址
  static public int ESMG_INVTIMEVAL = 7; //	无效时间值
  static public int ESMG_INVCONTENT = 8; //	无效消息内容
  static public int ESMG_INVATTVAL = 9; //	无效属性值
  static public int ESMG_INVFEECODE = 10; //	无效资费代码
  static public int ESMG_INVSERVICEID = 11; //	无效业务代码
  static public int ESMG_INVFEETYPE = 12; //	无效资费类型
  static public int ESMG_FEEUSERTERR = 13; //	计费用户类型错
  static public int ESMG_SYSERR = 128; //	系统错误
  static public int ESMG_INVVSPID = 129; //	非法VSP ID
  static public int ESMG_INVSMGID = 130; //	非法 SMG ID
  static public int ESMG_NOROUTE = 131; //	无路由
  static public int ESMG_FILTERED = 132; //	被过滤
  static public int ESMG_UNKNOWNERR = 255; //	未知错误

}