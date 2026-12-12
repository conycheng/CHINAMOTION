/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package mlogic;

import java.io.*;
public class sm_submit_ack {
  private   byte[] body;
  private   String VSP_ID; //1
  private   String SMG_ID;//1
  private   int Error_Code; //0
  private   String Reply_Message; //	0-1
  private   int GW_Message_Id;//1
  //head
  private byte[] msgHead;
  private int msgType;
  private int totalLength;
  private int seqNo;
  public sm_submit_ack(){
  }

  /**
   *分解传入的数据
   **/
  public void  parseBody(byte[] body)
  {
    this.body = body;
   if(body.length <3)
   {
     Common.debug("消息长度错误!");
     return;
   }
   int  i=0 ;
   int bodyLen=body.length ;

   int currentBeforeLen = 0;
   while (i<bodyLen)
   {
     //get CommandId
     int pType=Common.ByteToInt(body[i]);
     //get length
     byte[] tempByte=new byte[2];
     Common.BytesCopy(body,tempByte,i + 1,i + 2,0);
     int len=Common.BytesToInt(tempByte);
     //get value
     byte[] pByte=new byte[len -3];
     Common.BytesCopy(body,pByte,i+3,currentBeforeLen + len -1,0);
     i=i+len;
     currentBeforeLen = i;
     Common.debug("i="+Integer.toString(i));
     //判断获取参数值
     if(pType==propType.VSP_ID )
     {
       this.setVSP_ID(new String(pByte));
       Common.debug("VSP_ID="+this.getVSP_ID() ) ;
     }
     else if (pType==propType.SMG_ID )
     {
       this.setSMG_ID(new String(pByte) );
       Common.debug("SMG_ID="+this.getSMG_ID() );
     }
     else if(pType==propType.Error_Code )
     {
       this.setError_Code(Common.BytesToInt(pByte));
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
       Common.debug("GW_Message_ID="+this.getGW_Message_Id()  ) ;
     }
     else{
       Common.debug("未找到的属性字错误!");
     }
    }
  }
  public void setMsgType(int type){
     this.msgType = type;
 }
 public void setSeqNo(int no){
     this.seqNo = no;
 }
 public int getMsgType(){
     return this.msgType;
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
  public void setError_Code(int Error_Code) {
    this.Error_Code = Error_Code;
  }
  public void setReply_Message(String Reply_Message) {
    this.Reply_Message = Reply_Message;
  }
  public void setVSP_ID(String VSP_ID) {
    this.VSP_ID = VSP_ID;
  }
  public int getGW_Message_Id() {
    return GW_Message_Id;
  }
  public void setGW_Message_Id(int GW_Message_Id) {
    this.GW_Message_Id = GW_Message_Id;
  }
  public void setSMG_ID(String SMG_ID) {
    this.SMG_ID = SMG_ID;
  }
  public String getSMG_ID() {
    return SMG_ID;
  }


  public void write(OutputStream out) throws IOException {
//
//      mlogicHead head = new mlogicHead();
//       head.setMType(this.getMsgType() );
//       head.setSeqNO(this.getSeqNo() );
//       head.setTotal_Length(body.length + 12);
//       this.msgHead = head.createMsgHead();
//       //create msg
//       byte[] msg = new byte[body.length + 12];
//       for(int i = 0; i < 12; i++){
//         msg[i] = msgHead[i];
//
//       }
//       for(int i=0 ;i < body.length ; i++){
//         msg[i+12] = body[i];
//       }
//
//      out.write(msg);
//    out.flush();
  }
/**
 *提供WRITE 方法回写
 * @return body 组合后的字节数组
 **/

  public byte[] getBody() {
      return body;
  }

}