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

public class sm_submit_recp {
   private  byte[] body;
  private   String  VSP_ID=null	;//1
  private   String SMG_ID =null;//0
  private   String Dest_Terminal_Id=null	;//1
  private   int Registered_delivery	;//0-1
  private   String Message_State=null	;//0
  private   String Done_Time=null	;//0
  private   String Submit_Time=null	;//0
  private   int Error_Code	;//0
  private   String Reply_Message=null;//	0
  private   int  GW_Message_Id	;//0-1

  public sm_submit_recp(byte[] body) {
    this.body=body;
    parseBody();
  }
  public void parseBody()
  {
      if(body.length <3)
             {
               Common.debug("消息长度错误!");
               return;
             }
             int  i=0 ;
             int currentBeforeLen = 0;
             int bodyLen=body.length ;
             while (i<bodyLen)
             {
               //获取CommonId
               int pType=Common.ByteToInt(body[i]);
               //获取长度
               byte tempByte[]=new byte[2];
               Common.BytesCopy(body,tempByte,i + 1,i + 2,0);
               int len=Common.BytesToInt(tempByte);
               //获取属性值
               byte pByte[]=new byte[len - 3];
               Common.BytesCopy(body,pByte,i + 3,currentBeforeLen+len -1 ,0);
                i=i+len;
                currentBeforeLen = i;

               if(pType==propType.VSP_ID )
               {
                this.setVSP_ID(new String(pByte));
                Common.debug("VSP_ID="+this.getVSP_ID() ) ;
               }
               else if (pType==propType.SMG_ID )
               {
                this.setSMG_ID(new String(pByte));
                Common.debug("SMG_ID="+this.getSMG_ID() );
               }
               else if(pType==propType.Error_Code )
               {

                this.setError_Code(Common.Bytes4ToInt(pByte));
                Common.debug("Error_Code="+this.getError_Code() ) ;
               }
               else if(pType==propType.Reply_Message  )
               {
               this.setReply_Message(new String(pByte));
               Common.debug("Reply_Message="+this.getReply_Message() );
               }
               else if(pType==propType.GW_Message_Id )
               {
                this.setGW_Message_Id(Common.Bytes4ToInt(pByte));
                Common.debug("GWMessage="+this.getGW_Message_Id()  ) ;
               }
               else if(pType == propType.Message_State ){
                   this.setMessage_State(Integer.toString(Common.BytesToInt(pByte)));
                   Common.debug("MessageState: "+ this.getMessage_State());
               }
               else if (pType == propType.Done_Time ){
                   this.setDone_Time(new String(pByte));
                   Common.debug("Done Time:" + this.getDone_Time());
               }
               else if (pType == propType.Dest_Terminal_Id){
                   this.setDest_Terminal_Id(new String(pByte));
                   Common.debug("DestTerminaId: " + this.getDest_Terminal_Id());
               }
               else if (pType == propType.Registered_Delivery ){
                   this.setRegistered_delivery(pByte[0]);
                   Common.debug("Registered  Deliver:" + this.getRegistered_delivery() );
               }
               else if (pType == propType.Submit_Time){
                   this.setSubmit_Time(new String(pByte));
                   Common.debug("Submit Time: "+this.getSubmit_Time() );
               }

               else
                 Common.debug("未找到的属性字错误!");

    }
  }
  public String getDest_Terminal_Id() {
    return Dest_Terminal_Id;
  }
  public String getDone_Time() {
    return Done_Time;
  }
  public int getError_Code() {
    return Error_Code;
  }
  public int getGW_Message_Id() {
    return GW_Message_Id;
  }
  public String getMessage_State() {
    return Message_State;
  }
  public int getRegistered_delivery() {
    return Registered_delivery;
  }
  public String getReply_Message() {
    return Reply_Message;
  }
  public String getSubmit_Time() {
    return Submit_Time;
  }
  public String getSMG_ID() {
    return SMG_ID;
  }
  public String getVSP_ID() {
    return VSP_ID;
  }
  public void setVSP_ID(String VSP_ID) {
    this.VSP_ID = VSP_ID;
  }
  public void setSubmit_Time(String Submit_Time) {
    this.Submit_Time = Submit_Time;
  }
  public void setSMG_ID(String SMG_ID) {
    this.SMG_ID = SMG_ID;
  }
  public void setReply_Message(String Reply_Message) {
    this.Reply_Message = Reply_Message;
  }
  public void setRegistered_delivery(int Registered_delivery) {
    this.Registered_delivery = Registered_delivery;
  }
  public void setMessage_State(String Message_State) {
    this.Message_State = Message_State;
  }
  public void setGW_Message_Id(int GW_Message_Id) {
    this.GW_Message_Id = GW_Message_Id;
  }
  public void setError_Code(int Error_Code) {
    this.Error_Code = Error_Code;
  }
  public void setDone_Time(String Done_Time) {
    this.Done_Time = Done_Time;
  }
  public void setDest_Terminal_Id(String Dest_Terminal_Id) {
    this.Dest_Terminal_Id = Dest_Terminal_Id;
  }

    public void write(OutputStream out) throws IOException {
      out.write(body);
      out.flush();
    }

}