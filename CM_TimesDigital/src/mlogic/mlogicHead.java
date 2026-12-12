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

public class mlogicHead {
  private byte MsgHead[]=new byte[12];
  private byte [] body;
  private int Total_Length;
  private int mType;
  private int seqNO;
  public mlogicHead() {
  }

  public int getMType() {
    return mType;
  }

  public int getSeqNO() {
    return seqNO;
  }

  public int getTotal_Length() {

    return Total_Length;
  }

  public void setMType(int mType) {
    this.mType = mType;
    Common.BytesCopy(Common.IntToBytes4(mType), MsgHead, 0, 3, 4);

  }

  public void setSeqNO(int seqNO) {
    this.seqNO = seqNO;
    Common.BytesCopy(Common.IntToBytes4(seqNO), MsgHead, 0, 3, 8);
  }
  public byte []  getBody(){
    return this.body;
  }
  public void setTotal_Length(int Total_Length) {
    this.Total_Length = Total_Length;

    Common.BytesCopy(Common.IntToBytes4(Total_Length), MsgHead, 0, 3, 0);
  }
  public byte [] createMsgHead() throws IOException{

      byte tempbytes[] = new byte[4];
      tempbytes = Common.IntToBytes4(this.getTotal_Length());
      Common.BytesCopy(tempbytes, MsgHead, 0, 3, 0);
//      this.setTotal_Length( Common.Bytes4ToInt(tempbytes));

      tempbytes = Common.IntToBytes4(this.getMType());
      Common.BytesCopy(tempbytes, MsgHead, 0, 3, 4);
//      this.setMType( Common.Bytes4ToInt(tempbytes));

      tempbytes = Common.IntToBytes4(this.getSeqNO());
      Common.BytesCopy(tempbytes, MsgHead, 0, 3, 8);
//      this.setSeqNO(Common.Bytes4ToInt(tempbytes));

      return this.MsgHead;
  }
  public void read(InputStream input) throws IOException {
    try{
      InputStream in = input;
      int readLength;
      byte tempbytes[] = new byte[4];
      readLength = in.read(tempbytes);
      if (readLength == -1)
        throw new IOException("input stream end!");
      Common.BytesCopy(tempbytes, MsgHead, 0, 3, 0);
      this.setTotal_Length( Common.Bytes4ToInt(tempbytes));

      tempbytes = new byte[4];
      readLength = in.read(tempbytes);
      if (readLength == -1)
        throw new IOException("input stream end!");
      Common.BytesCopy(tempbytes, MsgHead, 0, 3, 4);
      this.setMType( Common.Bytes4ToInt(tempbytes));
      tempbytes = new byte[4];
      readLength = in.read(tempbytes);
      if (readLength == -1)
        throw new IOException("input stream end!");
      Common.BytesCopy(tempbytes, MsgHead, 0, 3, 8);
      this.setSeqNO(Common.Bytes4ToInt(tempbytes));
    }catch(Exception e){
      System.out.println("mlogic Head read wrong!");
      e.printStackTrace();
    }
  }

  public void write(OutputStream out) throws IOException {
    out.write(MsgHead);
    out.flush();
  }

}