package mlogic;

/**
 * <p>Title: mlogic </p>
 * <p>Description: m .logic protocol</p>
 * <p>Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.</p>
 * <p>Company: China Motion IT Ltd.</p>
 * @author jacee
 * @version 1.0
 */

public class MTMSG {
  private int len;
  private String Mobile_no; //(15)
  private String destno; //(10)
  private String game_code; //(5)
  private String action_code; //(50)
  private String vsp_id;
  private byte body[];

  public MTMSG(byte body[]) {
    this.body = body;
    if (body != null)
      parseBody();
    else
      Common.debug("上行数据为空");
  }

  public void parseBody() {

    this.len = body.length;
    this.setMobile_no(new String(body, 0, 15).trim() );
    this.setDestno(new String(body, 15, 10).trim() );
    this.setGame_code(new String(body, 25, 5).trim() );
    this.setAction_code(new String(body,30,50).trim() );
//    this.setGame_code(new String(body, 30, 50).trim());

  }
  public String getVsp_Id(){
      return this.vsp_id;
  }
  public void setVsp_Id(String vspId){
      this.vsp_id = vspId;
  }
  public String getAction_code() {
    return action_code;
  }

  public String getGame_code() {
    return game_code;
  }

  public String getDestno() {
    return destno;
  }

  public int getLen() {
    return len;
  }

  public String getMobile_no() {
    return Mobile_no;
  }

  public void setAction_code(String action_code) {
    this.action_code = action_code;
    Common.debug("上行的内容=" + action_code);
  }

  public void setDestno(String destno) {
    this.destno = destno;
    Common.debug("上行的目标号码=" + destno);
  }

  public void setGame_code(String game_code) {
    this.game_code = game_code;
    Common.debug("上行的游戏代码=" + game_code);
  }

  public void setLen(int len) {
    this.len = len;
    Common.debug("上行的数据长度=" + len);
  }

  public void setMobile_no(String Mobile_no) {
    this.Mobile_no = Mobile_no;
    Common.debug("上行的手机号码=" + Mobile_no);
  }

}