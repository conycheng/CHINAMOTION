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

public class sm_deliver_ack {

//body
private byte[] body;
private  String VSP_ID; //1
private  int Error_Code; //1
private  String Reply_Message; //	1
//head
 private byte[] msgHead;
 private int msgType;
 private int totalLength;
  private int seqNo;

  public sm_deliver_ack() {
  }
  public  sm_deliver_ack(byte[] body)
  {
    this.body=body;
    parseBody();
  }
  public void parseBody()
  {

  }

  public int getError_Code() {
    return Error_Code;
  }

  public String getReply_Message() {
    return Reply_Message;
  }

  public String getVSP_ID() {
    return VSP_ID;
  }

  public void setError_Code(int Error_Code) {
    this.Error_Code = Error_Code;
  }

  public void setReply_Message(String Reply_Message) {
    this.Reply_Message = Reply_Message;
  }

  public void setVSP_ID(String VSP_ID) {
    this.VSP_ID = VSP_ID;
  }



  public void write(OutputStream out) throws IOException {
      this.body = getBody();
       //create msg
       byte msg[] = new byte[body.length + 2];
       Common.BytesCopy(Common.IntToBytes(msg.length),msg,0,1,0);

       for(int i=0 ;i < body.length ; i++){
         msg[i+2] = body[i];
       }
       out.write(msg);
       out.flush();
  }
  private byte[] getBody(){
      //VSP_ID
      byte[] tempbyte;
      tempbyte=Config.VSP_ID.getBytes();
      byte[] tempVSP=new byte[tempbyte.length +3];
      tempVSP[0]=Common.IntToByte( propType.VSP_ID) ;
      Common.BytesCopy(Common.IntToBytes(tempVSP.length ),tempVSP,0,1,1);
      Common.BytesCopy(tempbyte,tempVSP,0,tempbyte.length -1 ,3);
      //Error_Code
      byte [] tempErrCode = new byte[7];
      tempErrCode[0] = Common.IntToByte(propType.Error_Code);
      Common.BytesCopy(Common.IntToBytes(7),tempErrCode,0,1,1);
      Common.BytesCopy(Common.IntToBytes4(this.getError_Code()),tempErrCode,0,1,3);

      //Replay_Message
      tempbyte = "The Server Get The Data Successfully".getBytes();
      byte [] tempRepMsg = new byte[tempbyte.length + 3];
      tempRepMsg[0] = Common.IntToByte(propType.Reply_Message );
      Common.BytesCopy(Common.IntToBytes(tempRepMsg.length),tempRepMsg,0,1,1);
      Common.BytesCopy(tempbyte,tempRepMsg,0,tempbyte.length - 1,3);

      body = new byte[tempVSP.length + tempErrCode.length + tempRepMsg.length ];
      Common.BytesCopy(tempVSP,body,0,tempVSP.length -1 ,0);
      Common.BytesCopy(tempErrCode,body,0,tempErrCode.length -1,tempVSP.length );
      Common.BytesCopy(tempRepMsg,body,0,tempRepMsg.length -1 ,tempVSP.length + tempErrCode.length);

      return body;

  }

}