package mlogic;

/**
 * <p>Title: mlogic </p>
 * <p>Description: m .logic protocol</p>
 * <p>Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.</p>
 * <p>Company: China Motion IT Ltd.</p>
 * @author jacee
 * @version 1.0
 */
import java.io.*;

public class sm_deliver {
  private byte[] body;
  private   String VSP_ID; //1
  private   String SMG_ID; //0
  private   String Src_Terminal_Id; //1
  private   String[] Dest_Terminal_Id; //1
  private   byte[] Content; //0-1


  public sm_deliver(byte[] msg)
  {
    this.body =body;
    parseBody();
  }
  /**
   *分解传入的数据
   **/
  public void  parseBody()
  {


  }
  public byte[] getContent() {
    return Content;
  }
  public void setContent(byte[] content) {
    this.Content = content;
  }
  public void setDest_Terminal_Id(String[] Dest_Terminal_Id) {
    this.Dest_Terminal_Id = Dest_Terminal_Id;
  }
  public void setSMG_ID(String SMG_ID) {
    this.SMG_ID = SMG_ID;
  }
  public void setSrc_Terminal_Id(String Src_Terminal_Id) {
    this.Src_Terminal_Id = Src_Terminal_Id;
  }
  public void setVSP_ID(String VSP_ID) {
    this.VSP_ID = VSP_ID;
  }
  public String getVSP_ID() {
    return VSP_ID;
  }
  public String getSrc_Terminal_Id() {
    return Src_Terminal_Id;
  }
  public String getSMG_ID() {
    return SMG_ID;
  }
  public String[] getDest_Terminal_Id() {
    return Dest_Terminal_Id;
  }


    public void write(OutputStream out) throws IOException {
      out.write(body);
      out.flush();
    }

  public sm_deliver() {
  }

}