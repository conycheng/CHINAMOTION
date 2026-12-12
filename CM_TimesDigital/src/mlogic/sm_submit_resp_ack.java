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
public class sm_submit_resp_ack {
  //Define body v
    private   byte[] body;
    private   String VSP_ID; //1
    private   int Error_Code = 0; //默认为成功1
    private   String Reply_Message=""; //	0-1
    // Define Msg Head
    private byte[] msgHead;
    private int seqNo;



  public sm_submit_resp_ack (byte [] body)
  {
    this.body=body;
    parseBody();
  }
  public void parseBody()
  {

  }
  public void setSeqNo(int no){
      this.seqNo = no;
  }
  public int getSeqNo(){
      return this.seqNo;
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

  public void setVSP_ID(String VSP_ID) {
    this.VSP_ID = VSP_ID;
  }

  public void setReply_Message(String Reply_Message) {
    this.Reply_Message = Reply_Message;
  }

  public void setError_Code(int Error_Code) {
    this.Error_Code = Error_Code;
  }

  public sm_submit_resp_ack() {
  }

    public void write(OutputStream out) throws IOException {
        this.body = getBody();
        mlogicHead head = new mlogicHead();
        head.setMType(CommandID.sm_submit_resp_ack);
        head.setSeqNO(this.getSeqNo() );
        head.setTotal_Length(body.length + 12);
        this.msgHead = head.createMsgHead();
        //create msg
        byte msg[] = new byte[body.length + 12];
        for(int i = 0; i < 12; i++){
            msg[i] = msgHead[i];
        }
        for(int i=0 ;i < body.length ; i++){
            msg[i+12] = body[i];
        }
        //write it
        out.write(msg);
        out.flush();
    }
 private byte[] getBody(){
     //VspId String
    byte tempbyte[];
    byte tempVSP[];
    tempbyte=this.getVSP_ID().getBytes();
    tempVSP=new byte[tempbyte.length +3];
    tempVSP[0]=Common.IntToByte( propType.VSP_ID) ;
    Common.BytesCopy(Common.IntToBytes(tempbyte.length ),tempVSP,0,1,1);
    Common.BytesCopy(tempbyte,tempVSP,0,tempbyte.length -1 ,3);
    //ErrCode int
    byte[] tempError_code=new byte[4];
    tempError_code[0]=Common.IntToByte(propType.Error_Code );
    Common.BytesCopy(Common.IntToBytes(4),tempError_code,0,1,1);
    tempError_code[3]=Common.IntToByte(this.getError_Code() );
    //ReplyMsg String
     tempbyte=this.getReply_Message().getBytes();
     byte[] tempReply_message=new byte[tempbyte.length + 3];
     tempReply_message[0]=Common.IntToByte(propType.Reply_Message  );
     Common.BytesCopy(Common.IntToBytes(tempReply_message.length ),tempReply_message,0,1,1);
     Common.BytesCopy(tempbyte,tempReply_message,0,tempbyte.length -1 ,3);

     //create msg body
     body=new byte[tempVSP.length +tempError_code.length +tempReply_message.length  ];
     Common.BytesCopy(tempVSP,body,0,tempVSP.length -1,0);
     Common.BytesCopy(tempError_code,body,0,tempError_code.length -1 ,tempVSP.length);
     Common.BytesCopy(tempReply_message,body,0,tempReply_message.length -1 ,tempVSP.length+tempError_code.length  );

     return body;
 }
}