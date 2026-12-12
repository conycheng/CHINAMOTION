package mlogic;

import java.io.*;

/**
 * <p>Title: mlogic </p>
 * <p>Description: m .logic protocol 属性定义</p>
 * <p>Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.</p>
 * <p>Company: China Motion IT Ltd.</p>
 * @author jacee
 * @version 1.0
 */

public class propType {
  static public int VSP_ID = 1; //String	VSP ID；由SMG分配给VSP的ID号，用于网关对VSP身份确认。下行消息必须携带这个属性。
  static public int SMG_ID = 2; //String	SMG ID；网关ID号，用于VSP对网关身份确认。可选。
  static public int Src_Terminal_Id = 3; //	String	消息源号码；
  static public int Number_Of_Dests = 4; //	Octet	（目前暂不采用）
  static public int Dest_Terminal_Id = 5; //	String	消息目标号码；指定接收消息的终端号码。
  static public int Service_Id = 6; //String	业务类型；参看CMPP V2.0。
  static public int Fee_User_Type = 7; //	Octet	计费用户类型；0：对目的终端MSISDN计费；1：对源终端MSISDN计费；2：对SP计费；3：表示本字段无效，对谁计费参见Fee_terminal_Id字段。详细定义参见6.3节。参见CMPP V2.0。
  static public int Fee_Type = 8; //String	资费类别；详细定义参见 6.4节。
  static public int Fee_Code = 9; //String	资费代码（以分为单位）；参见CMPP V2.0。
  static public int Fee_Terminal_Id = 10; //	String	被计费用户的号码；（如本字节填空，则表示本字段无效，对谁计费参见Fee_UserType字段，本字段与Fee_UserType字段互斥）；参见CMPP V2.0。
  static public int Priority = 11; //Octet	消息优先级别；目前只有0，1两个优先级别可用：0 = nonpriority1 = priority>1 = reserved
  static public int Data_Type = 12; //Octet	数据类型；表示Content属性携带的数据类型，如文本、图片、铃声等。参见6.5节。
  static public int Data_Encode = 13; //Octet	数据编码；定义文本数据的字符集编码格式、图片数据的编码格式、铃声数据的编码格式等。参见6.6节。
  static public int Registered_Delivery = 14; //	Octet	状态报告标识；在sm_submit中，表示是否要求返回状态确认报告：0：不需要1：需要2：产生SMC话单 （该类型短信仅供网关计费使用，不发送给目的终端）参见CMPP2.0。
  static public int Message_State = 15; //	String	短信状态；在用户收条中返回，详细定义参见6.7节。
  static public int Valid_Time = 16; //String	消息存活有效期；消息保留在SMC直到被成功发送到用户终端之前的有效时间点。以绝对时间形式表示。按照Time的定义格式，详细定义参见6.1节。
  static public int Schedule_Time = 17; //	String	消息定时发送时间；按照Time的定义格式。详细定义参见6.1节。
  static public int Done_Time = 18; //	String	消息发送到目标号码的时间；在用户收条中返回，按照Time的定义格式。
  static public int Submit_Time = 19; //String	消息提交到短信中心的时间；在用户收条中返回，按照Time的定义格式。
  static public int Content = 20; //Octets	短信内容；文本或二进制字节流。
  static public int Error_Code = 21; //Integer	消息处理的结果代码；在各种应答消息中返回，标识对应的消息处理结果。详细定义参见6.8节
  static public int Reply_Message = 22; //String	消息处理的结果信息；作为对结果代码的补充信息在各种应答中返回。
  static public int Mobile_Vendor = 23; //Octet	手机厂商类型；一般在下行消息为铃声或图片时需要提供。详细定义参看6.9节。
  static public int GW_Message_Id = 24; //Integer	网关消息号；SMG给每个收到的sm_submit消息分配一个序列号，在sm_submi_ack中返回，用于匹配后续返回的消息应答。
  static public int Query_Type = 25; //Octet	查询类型；0：总数查询1：按业务代码查询
  static public int Mobile_Model = 26; //String	手机型号；如Mobile_Vendor为Nokia，则可为 3310, 6510, 8310等；如Mobile_Vendor为 Motorola，则可为8088,388等。
  static public int MOT_Flag = 27; //	Octet	SGIP需要的消息上下行关联标识：0：MO点播引起的第一条MT消息； 1：MO点播引起的非第一条MT消息； 2：非MO点播引起的MT消息； 3：系统反馈引起的MT消息。 详细定义参见6.10节。
  static public int Message_Style = 28; //Octet	短消息类型（固网短信）；下行消息中提供。定义：1：取消订阅2：订阅请求3：点播4：订阅5：交互式订阅6：查询其他：保留详细定义参见6.11节。
  static public int Subscribe_Type = 29; //Octet	订阅标识（固网短信）。上行消息中提供 。定义：0：取消订阅1：订阅信息2：点播信息3：交互式点播、订阅其他：保留详细定义参见6.12节。
  static public int Request_Method = 30; //	Octet	询问方式（固网短信）；下行消息中提供，表明内容的格式类型。定义：1：菜单询问和单项选择询问输入2：确认询问3：多项选择4：非选择性数据输入5：屏幕信息输入6：退出动态交互流程，回到CTSI地静态主菜单其他：保留详细定义参见6.13节。
  static public int Area_Code = 31; //Octet	服务代码（固网短信）；下行消息中提供。定义：0：本地业务1：全国业务其他：保留详细定义参见6.14节。
  static public int Operation_Code = 32; //	Integer	操作码（固网短信）；下行消息中提供。详细定义参见6.15节。
  static public int Fixed_Fee = 33; //String	包月费（封顶费）（以分为单位）（固网短信）；用法与Fee_Code类似。参见SMGP协议文档。
  static public int Display_Flag = 34; //	Octet	显示标识；0：默认1：直接显示取值0和跟不设本字段的效果一样。

  public propType() {
  }

}