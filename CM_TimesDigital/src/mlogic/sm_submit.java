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

public class sm_submit {
 //body
  private byte[] body;
  private   String VSP_ID; //1
  private   String Src_Terminal_Id; //1
//  private   int Number_Of_Dests; //0-1
  private   String Dest_Terminal_Id; //1 or 1+ ?
  private   String Service_Id; //0-1
  private   int Fee_User_Type; //1
  private   String Fee_Type; //1
  private   String Fee_Code; //1
  private   String Fee_Terminal_Id; //0-1
  private   int Priority; //	0-1
  private   int Data_Type; //1
  private   int Data_Encode; //1
  private   int Registered_delivery; //0-1
  private   String Valid_Time; //0-1
  private   String Schedule_Time; //0-1
  private   byte[] Content; //0-1
  private   int Mobile_Vendor; //0-1
//  private   int GW_Message_Id; //0-1
  private   String Mobile_Model; //0-1
//  private   int MOT_Flag; //0-1
  private   int Display_Flag; //0-1
  //Head
  private byte[] msgHead;
  private int msgType;
  private int seqNo;

  public void setMsgType(int id){
      this.msgType = id;
  }
  public int getMsgType(){
      return this.msgType;
  }

  public void setSeqNo(int seqNo){
      this.seqNo = seqNo;
  }
  public int getSeqNo(){
      return this.seqNo;
  }
  public sm_submit() {
  }
  public sm_submit(byte body[])
  {
    this.body=body;
    parseBody();
  }
  public void  parseBody()
  {

  }

  public byte[] getContent() {
    return Content;
  }

  public int getData_Encode() {
    return Data_Encode;
  }

  public int getData_Type() {
    return Data_Type;
  }

  public String getDest_Terminal_Id() {
    return Dest_Terminal_Id;
  }

  public int getDisplay_Flag() {
    return Display_Flag;
  }

  public String getFee_Code() {
    return Fee_Code;
  }

  public String getFee_Type() {
    return Fee_Type;
  }

  public String getFee_Terminal_Id() {
    return Fee_Terminal_Id;
  }

  public int getFee_User_Type() {
    return Fee_User_Type;
  }

//  public int getGW_Message_Id() {
//    return GW_Message_Id;
//  }

  public String getMobile_Model() {
    return Mobile_Model;
  }

  public int getMobile_Vendor() {
    return Mobile_Vendor;
  }

//  public int getMOT_Flag() {
//    return MOT_Flag;
//  }

//  public int getNumber_Of_Dests() {
//    return Number_Of_Dests;
//  }

  public int getPriority() {
    return Priority;
  }

  public int getRegistered_delivery() {
    return Registered_delivery;
  }

  public String getSchedule_Time() {
    return Schedule_Time;
  }

  public String getService_Id() {
    return Service_Id;
  }

  public String getSrc_Terminal_Id() {
    return Src_Terminal_Id;
  }

  public String getValid_Time() {
    return Valid_Time;
  }

  public String getVSP_ID() {
    return VSP_ID;
  }

  public void setVSP_ID(String VSP_ID) {
    this.VSP_ID = VSP_ID;
  }

  public void setValid_Time(String Valid_Time) {
    this.Valid_Time = Valid_Time;
  }

  public void setSrc_Terminal_Id(String Src_Terminal_Id) {
    this.Src_Terminal_Id = Src_Terminal_Id;
  }

  public void setService_Id(String Service_Id) {
    this.Service_Id = Service_Id;
  }

  public void setSchedule_Time(String Schedule_Time) {
    this.Schedule_Time = Schedule_Time;
  }

  public void setRegistered_delivery(int Registered_delivery) {
    this.Registered_delivery = Registered_delivery;
  }

  public void setPriority(int Priority) {
    this.Priority = Priority;
  }

//  public void setNumber_Of_Dests(int Number_Of_Dests) {
//    this.Number_Of_Dests = Number_Of_Dests;
//  }

//  public void setMOT_Flag(int MOT_Flag) {
//    this.MOT_Flag = MOT_Flag;
//  }

  public void setMobile_Vendor(int Mobile_Vendor) {
    this.Mobile_Vendor = Mobile_Vendor;
  }

  public void setMobile_Model(String Mobile_Model) {
    this.Mobile_Model = Mobile_Model;
  }

//  public void setGW_Message_Id(int GW_Message_Id) {
//    this.GW_Message_Id = GW_Message_Id;
//  }

  public void setContent(byte[] Content) {
    this.Content = Content;
  }

  public void setData_Encode(int Data_Encode) {
    this.Data_Encode = Data_Encode;
  }

  public void setData_Type(int Data_Type) {
    this.Data_Type = Data_Type;
  }

  public void setDest_Terminal_Id(String Dest_Terminal_Id) {
    this.Dest_Terminal_Id = Dest_Terminal_Id;
  }

  public void setDisplay_Flag(int Display_Flag) {
    this.Display_Flag = Display_Flag;
  }

  public void setFee_Terminal_Id(String Fee_Terminal_Id) {
    this.Fee_Terminal_Id = Fee_Terminal_Id;
  }

  public void setFee_Code(String Fee_Code) {
    this.Fee_Code = Fee_Code;
  }

  public void setFee_Type(String Fee_Type) {
    this.Fee_Type = Fee_Type;
  }

  public void setFee_User_Type(int Fee_User_Type) {
    this.Fee_User_Type = Fee_User_Type;
  }


  public void write(OutputStream out) throws IOException {

    //Msg Body
      this.body = this.getBody();
    //Msg Head
    mlogicHead head = new mlogicHead();
    head.setMType(this.getMsgType());
    head.setSeqNO(this.getSeqNo() );
    head.setTotal_Length(body.length + 12);
    this.msgHead = head.createMsgHead();
    //Create Msg
    byte  [] msg = new byte[body.length + 12];

    for(int i = 0;i<12;i++){
        msg[i] = msgHead[i];
    }
    for(int i=0;i < this.body.length;i++){
        msg[i+12] = body[i];
    }
    //write msg
    out.write(msg);
    out.flush();
  }
  /**
 *提供WRITE 方法回写
 * @return body 组合后的字节数组
 **/
  public byte[] getBody() {
    byte tempbyte[];
    byte tempVSP[];
    tempbyte=this.getVSP_ID().getBytes();
    tempVSP=new byte[tempbyte.length +3];
    tempVSP[0]=Common.IntToByte( propType.VSP_ID) ;
    Common.BytesCopy(Common.IntToBytes(tempVSP.length ),tempVSP,0,1,1);
    Common.BytesCopy(tempbyte,tempVSP,0,tempbyte.length -1 ,3);
    //Src_TerminalId
    tempbyte = this.getSrc_Terminal_Id().getBytes();
    byte[] tempSrcTerminalId = new byte[tempbyte.length + 3];
    tempSrcTerminalId[0] = Common.IntToByte(propType.Src_Terminal_Id);
    Common.BytesCopy(Common.IntToBytes(tempSrcTerminalId.length),tempSrcTerminalId,0,1,1);
    Common.BytesCopy(tempbyte,tempSrcTerminalId,0,tempbyte.length -1,3);
    //Number_Of_Dests
//    byte[] tempNumOfDest = new byte[4];
//    tempNumOfDest[0] = Common.IntToByte(propType.Number_Of_Dests );
//    Common.BytesCopy(Common.IntToBytes(4),tempNumOfDest,0,1,1);
//    tempNumOfDest[3] = Common.IntToByte(this.getNumber_Of_Dests() );
    //Dest_Terminal_Id
    tempbyte = this.getDest_Terminal_Id().getBytes();
    byte[] tempDestTerminalId = new byte[tempbyte.length + 3];
    tempDestTerminalId[0] = Common.IntToByte(propType.Dest_Terminal_Id );
    Common.BytesCopy(Common.IntToBytes(tempDestTerminalId.length),tempDestTerminalId,0,1,1);
    Common.BytesCopy(tempbyte,tempDestTerminalId,0,tempbyte.length -1 ,3);
    //ServiceId
    tempbyte = this.getService_Id().getBytes();
    byte[] tempServiceId = new byte[tempbyte.length + 3];
    tempServiceId[0] = Common.IntToByte(propType.Service_Id);
    Common.BytesCopy(Common.IntToBytes(tempServiceId.length),tempServiceId,0,1,1);
    Common.BytesCopy(tempbyte,tempServiceId,0,tempbyte.length -1 ,3);
    //Fee_User_Type
    byte[] tempFeeUserType = new byte[4];
    tempFeeUserType[0] = Common.IntToByte(propType.Fee_User_Type);
    Common.BytesCopy(Common.IntToBytes(4),tempFeeUserType,0,1,1);
    tempFeeUserType[3] = Common.IntToByte(this.getFee_User_Type());
    //Fee_Type
    tempbyte = this.getFee_Type().getBytes();
    byte[] tempFeeType = new byte[tempbyte.length + 3];
    tempFeeType[0] = Common.IntToByte(propType.Fee_Type);
    Common.BytesCopy(Common.IntToBytes(tempFeeType.length),tempFeeType,0,1,1);
    Common.BytesCopy(tempbyte,tempFeeType,0,tempbyte.length -1 ,3);
    //Fee_Code
    tempbyte = this.getFee_Code().getBytes();
    byte[] tempFeeCode = new byte[tempbyte.length + 3];
    tempFeeCode[0] = Common.IntToByte(propType.Fee_Code);
    Common.BytesCopy(Common.IntToBytes(tempFeeCode.length),tempFeeCode,0,1,1);
    Common.BytesCopy(tempbyte,tempFeeCode,0,tempbyte.length -1 ,3);
    //Fee_Terminal_Id
    tempbyte = this.getFee_Terminal_Id().getBytes();
    byte[] tempFeeTerminalId = new byte[tempbyte.length + 3];
    tempFeeTerminalId[0] = Common.IntToByte(propType.Fee_Terminal_Id);
    Common.BytesCopy(Common.IntToBytes(tempFeeTerminalId.length),tempFeeTerminalId,0,1,1);
    Common.BytesCopy(tempbyte,tempFeeTerminalId,0,tempbyte.length -1,3);
    //Priority
    byte[] tempPriority = new byte[4];
    tempPriority[0] = Common.IntToByte(propType.Priority);
    Common.BytesCopy(Common.IntToBytes(4),tempPriority,0,1,1);
    tempPriority[3] = Common.IntToByte(this.getPriority());
    //Data_Type
    byte[] tempDataType = new byte[4];
    tempDataType[0] = Common.IntToByte(propType.Data_Type);
    Common.BytesCopy(Common.IntToBytes(4),tempDataType,0,1,1);
    tempDataType[3] = Common.IntToByte(this.getData_Type());
    //Data_Encode
    byte[] tempDataEncode = new byte[4];
    tempDataEncode[0] = Common.IntToByte(propType.Data_Encode );
    Common.BytesCopy(Common.IntToBytes(4),tempDataEncode,0,1,1);
    tempDataEncode[3] = Common.IntToByte(this.getData_Encode());
    //Registered_Deliver
    byte[] tempRegDeliver = new byte[4];
    tempRegDeliver[0] = Common.IntToByte(propType.Registered_Delivery );
    Common.BytesCopy(Common.IntToBytes(4),tempRegDeliver,0,1,1);
    tempRegDeliver[3] = Common.IntToByte(this.getRegistered_delivery());
    //Valid_Time
    tempbyte = this.getValid_Time().getBytes();
    byte[] tempValidTime = new byte[tempbyte.length + 3];
    tempValidTime[0] = Common.IntToByte(propType.Valid_Time);
    Common.BytesCopy(Common.IntToBytes(tempValidTime.length),tempValidTime,0,1,1);
    Common.BytesCopy(tempbyte,tempValidTime,0,tempbyte.length -1 ,3);
    //Schedule_Time
    tempbyte = this.getSchedule_Time().getBytes();
    byte[] tempScheduleTime = new byte[tempbyte.length + 3];
    tempScheduleTime[0] = Common.IntToByte(propType.Schedule_Time);
    Common.BytesCopy(Common.IntToBytes(tempScheduleTime.length),tempScheduleTime,0,1,1);
    Common.BytesCopy(tempbyte,tempScheduleTime,0,tempbyte.length -1 ,3);
    //Mobile_Vendor
    byte[] tempMobileVendor = new byte[4];
    tempMobileVendor[0] = Common.IntToByte(propType.Mobile_Vendor );
    Common.BytesCopy(Common.IntToBytes(4),tempMobileVendor,0,1,1);
    tempMobileVendor[3] = Common.IntToByte(this.getMobile_Vendor() );
    //GW_Message_Id
//    byte[] tempGWMId = new byte[4];
//    tempGWMId[0] = Common.IntToByte(propType.GW_Message_Id );
//    Common.BytesCopy(Common.IntToBytes(4),tempGWMId,0,1,1);
//    tempGWMId[3] = Common.IntToByte(this.getGW_Message_Id() );
    //Mobile_Model
    tempbyte = this.getMobile_Model().getBytes();
    byte[] tempMobileModel = new byte[tempbyte.length + 3];
    tempMobileModel[0] = Common.IntToByte(propType.Mobile_Model);
    Common.BytesCopy(Common.IntToBytes(tempMobileModel.length),tempMobileModel,0,1,1);
    Common.BytesCopy(tempbyte,tempMobileModel,0,tempbyte.length -1 ,3);
    //MOT_Flag
//    byte[] tempMotFlag = new byte[4];
//    tempMotFlag[0] = Common.IntToByte(propType.MOT_Flag);
//    Common.BytesCopy(Common.IntToBytes(4),tempMotFlag,0,1,1);
//    tempMotFlag[3] = Common.IntToByte(this.getMOT_Flag());
    //Display_Flag
//    byte[] tempDispFlag = new byte[4];
//    tempDispFlag[0] = Common.IntToByte(propType.Display_Flag);
//    Common.BytesCopy(Common.IntToBytes(4),tempDispFlag,0,1,1);
//    tempDispFlag[3] = Common.IntToByte(this.getDisplay_Flag() );
    //Content
    tempbyte = this.getContent() ;
    byte[] tempContent = new byte[tempbyte.length + 3];
    tempContent[0] = Common.IntToByte(propType.Content );
    Common.BytesCopy(Common.IntToBytes(tempContent.length),tempContent,0,1,1);
    Common.BytesCopy(tempbyte,tempContent,0,tempbyte.length -1 ,3);

    int i = tempVSP.length + tempSrcTerminalId.length +tempDestTerminalId.length +tempServiceId.length +
            tempFeeUserType.length + tempFeeType.length + tempFeeCode.length + tempFeeTerminalId.length +
            tempPriority.length + tempDataType.length + tempDataEncode.length + tempRegDeliver.length +
            tempValidTime.length + tempScheduleTime.length + tempMobileVendor.length +
            tempMobileModel.length +  tempContent.length
             ;
    body = new byte[i];
    Common.BytesCopy(tempVSP,body,0,tempVSP.length -1 ,0);
    int j = tempVSP.length;
    Common.BytesCopy(tempSrcTerminalId,body,0,tempSrcTerminalId.length -1,j);
    j = j + tempSrcTerminalId.length;
//    Common.BytesCopy(tempNumOfDest,body,0,tempNumOfDest.length -1,j);
//    j = j + tempNumOfDest.length;
    Common.BytesCopy(tempDestTerminalId,body,0,tempDestTerminalId.length -1,j);
    j = j + tempDestTerminalId.length;
    Common.BytesCopy(tempServiceId,body,0,tempServiceId.length -1,j);
    j = j + tempServiceId.length;
    Common.BytesCopy(tempFeeUserType,body,0,tempFeeUserType.length -1,j);
    j = j + tempFeeUserType.length;
    Common.BytesCopy(tempFeeType,body,0,tempFeeType.length -1,j);
    j = j + tempFeeType.length;
    Common.BytesCopy(tempFeeCode,body,0,tempFeeCode.length -1,j);
    j = j + tempFeeCode.length;
    Common.BytesCopy(tempFeeTerminalId,body,0,tempFeeTerminalId.length -1,j);
    j = j + tempFeeTerminalId.length;
    Common.BytesCopy(tempPriority,body,0,tempPriority.length -1,j);
    j = j + tempPriority.length;
    Common.BytesCopy(tempDataType,body,0,tempDataType.length -1,j);
    j = j + tempDataType.length;
    Common.BytesCopy(tempDataEncode,body,0,tempDataEncode.length -1,j);
    j = j + tempDataEncode.length;
    Common.BytesCopy(tempRegDeliver,body,0,tempRegDeliver.length -1,j);
    j = j + tempRegDeliver.length;
    Common.BytesCopy(tempValidTime,body,0,tempValidTime.length -1,j);
    j = j + tempValidTime.length;
    Common.BytesCopy(tempScheduleTime,body,0,tempScheduleTime.length -1,j);
    j = j + tempScheduleTime.length;
    Common.BytesCopy(tempMobileVendor,body,0,tempMobileVendor.length -1,j);
    j = j + tempMobileVendor.length;
//    Common.BytesCopy(tempGWMId,body,0,tempGWMId.length -1,j);
//    j = j + tempGWMId.length;
    Common.BytesCopy(tempMobileModel,body,0,tempMobileModel.length -1,j);
    j = j + tempMobileModel.length;
//    Common.BytesCopy(tempMotFlag,body,0,tempMotFlag.length -1,j);
//    j = j + tempMotFlag.length;
//    Common.BytesCopy(tempDispFlag,body,0,tempDispFlag.length -1,j);
//    j = j + tempDispFlag.length;
    Common.BytesCopy(tempContent,body,0,tempContent.length -1,j);

     return body;
  }


}