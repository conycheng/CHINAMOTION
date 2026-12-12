package mlogic;

/**
 * <p>Title: mlogic </p>
 * <p>Description: m.logic protocol 处理上行消息</p>
 * <p>Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.</p>
 * <p>Company: China Motion IT Ltd.</p>
 * @author jacee
 * @version 1.0
 */
import java.io.*;
import java.net.Socket;
import BEAN.*;
import Mazu.*;
import Tarot.*;
import CT.*;
import game.*;
import penguin.*;
import Ghost.*;
public class processMO extends Thread {
  Socket sc = null;
  InputStream in = null;
  OutputStream out = null;
  public processMO(Socket sc) {
    this.sc = sc;
  }

  public void run() {
    parseMSG();
  }

  public void parseMSG() {
    String returnCode = "00";

    try {

      in = sc.getInputStream();
      out = sc.getOutputStream();
      int len;
      byte[] tempbyte = new byte[82];
      byte[] body = new byte[80];
      len = in.read(tempbyte);
      Common.debug("上行的头长度 = "+len);
      if (len == -1)
        returnCode = "12";
      else {
          Common.BytesCopy(tempbyte,body,2,tempbyte.length - 1,0);
          int bodyLen = body.length;
          if (bodyLen < 15)
              returnCode = "12";
      }

          MTMSG momsg = new MTMSG(body);
          Common.debug("GameCode: "+momsg.getGame_code()+" mobileNo: " + momsg.getMobile_no()+" ActionCode: " + momsg.getAction_code());
          // 取得上行代码
          //判断游戏代码
          if (momsg.getGame_code().toUpperCase().equals("TZD"))
          {
            String act = "";
            if (momsg.getAction_code() == null || "".equals(momsg.getAction_code() )){
              act = "PLAY";
            }
            else{
              act = momsg.getAction_code();
            }

              //游戏1重这里开始
            new FETBean(momsg.getMobile_no(),act).start() ;
          }
          else if(momsg.getGame_code() == "ZBE")
          {
              //游戏2重这里开始
            String act = "";
            if (momsg.getAction_code() == null || "".equals(momsg.getAction_code() )){
              act = "PLAY";
            }
            else{
              act = momsg.getAction_code();
            }

              new Mazu(momsg.getMobile_no(),act).start();
          }
          else if(momsg.getGame_code() == "ZBF")
          {
            String act = "";
            if (momsg.getAction_code() == null || "".equals(momsg.getAction_code() )){
              act = "PLAY";
            }
            else{
              act = momsg.getAction_code();
            }

              //游戏3重这里开始
              new Tarot(momsg.getMobile_no(),act).start();
          }
          else if(momsg.getGame_code().toUpperCase().equals("IQC"))
          {
              String act = "";
              if(momsg.getAction_code() == null || "".equals(momsg.getAction_code()))
              {
                act = "PLAY";
              }else{
                act = momsg.getAction_code();
              }
                new CitizenGameFlow(momsg.getMobile_no(),act).start() ;

          }
          else if(momsg.getGame_code().toUpperCase().equals("QE")){
            String act = "";
            if (momsg.getAction_code() == null || "".equals(momsg.getAction_code() )){
              act = "PLAY";
            }
            else{
              act = momsg.getAction_code();
            }

              new FETPenguin(momsg.getMobile_no(),act).start() ;
          }
          else if(momsg.getGame_code().toUpperCase().equals("QN"))
          {
            String act = "";
            if (momsg.getAction_code() == null || "".equals(momsg.getAction_code() )){
              act = "PLAY";
            }
            else{
              act = momsg.getAction_code();
            }
            new FetGhostMain(momsg.getMobile_no(),act,"","QN").start() ;

//              new flowMe(momsg.getMobile_no(),momsg.getAction_code()).start();
          }
          else
          {
              Common.debug(" 未定义的游戏代码");
              returnCode = "10";
          }
          //返回上行信息！
          System.out.println("RetCodeLength:"+returnCode.length());
          byte[] rtnMO = new byte[returnCode.length() + 2];
          Common.BytesCopy(Common.IntToBytes(rtnMO.length),rtnMO,0,1,0);
          Common.BytesCopy(returnCode.getBytes(),rtnMO,0,returnCode.length() -1,2);
          this.out.write(rtnMO);

          /*
          //如果没有成功处理返回错误信息
          if (!returnCode.equals("00")){
              sm_deliver_ack deliver_ack = new sm_deliver_ack();
              deliver_ack.setError_Code(Integer.parseInt(returnCode));
              deliver_ack.setReply_Message("Failed Receive Data!");
              deliver_ack.setVSP_ID(Config.VSP_ID);
              deliver_ack.write(this.out );
          }else{
              sm_deliver_ack deliver_ack = new sm_deliver_ack();
              deliver_ack.setError_Code(0);
              deliver_ack.setReply_Message("Success Receive Data!");
              deliver_ack.setVSP_ID(Config.VSP_ID);
              deliver_ack.write(this.out );

          }
          */

    }
    catch (Exception e) {
      e.printStackTrace();
    }
    finally {
      try {
        if (in != null)
          in.close();
      }
      catch (Exception e) {}
      try {
        if (out != null)
          out.close();
      }
      catch (Exception e) {}
      try {
        if (sc != null)
          sc.close();
      }
      catch (Exception e) {}

    }
  }

}