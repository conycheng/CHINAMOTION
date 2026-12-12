package mlogic;

/**
 * <p>Title: mlogic </p>
 * <p>Description: m .logic protocol 消息类型</p>
 * <p>Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.</p>
 * <p>Company: China Motion IT Ltd.</p>
 * @author jacee
 * @version 1.0
 */

public class CommandID {
  static public int sm_submit = 1; //VSP -> SMG
  static public int sm_submit_Resp = 0x00000001; //VSP -> SMG
  static public int sm_submit_ack = 2; //SMG -> VSP
  static public int sm_submit_ack_Resp = 0x00000002; //SMG -> VSP
  static public int sm_submit_resp = 3; //SMG -> VSP
  static public int sm_submit_resp_Resp = 0x00000003; //SMG -> VSP
  static public int sm_submit_resp_ack = 4; //VSP -> SMG
  static public int sm_submit_resp_ack_Resp = 0x00000004; //VSP -> SMG
  static public int sm_submit_recp = 5; //SMG -> VSP
  static public int sm_submit_recp_Resp = 0x00000005; //SMG -> VSP
  static public int sm_submit_recp_ack = 6; //VSP -> SMG
  static public int sm_submit_recp_ack_Resp = 0x00000006; //VSP -> SMG
  static public int sm_deliver = 7; //SMG -> VSP
  static public int sm_deliver_Resp = 0x00000007; //SMG -> VSP
  static public int sm_deliver_ack = 8; //VSP -> SMG
  static public int sm_deliver_ack_Resp = 0x00000008; //VSP -> SMG
  static public int sm_query_link = 127; //VSP <-> SMG
  static public int sm_query_link_Resp = 0x0000007f; //VSP <-> SMG
  static public int sm_query_link_ack = 128; //VSP <->SMG
  static public int sm_query_link_ack_Resp = 0x00000080; //VSP <->SMG

  public CommandID() {
  }

}