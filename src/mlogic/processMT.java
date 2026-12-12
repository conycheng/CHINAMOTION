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
import java.net.*;
import com.pocketnet.common.util.TimeTools;
public class processMT extends Thread {
  private Socket sc=null;
  private  InputStream in=null;
  private  OutputStream  out=null;
  static private  processMT mt=null;
  static private int sequenceID=0;
  static private boolean  isConn=true;
//  private boolean isStopThread = false;
  public processMT() {
  }


  public static processMT getInstance()
  {
    if(mt==null)
      mt=new processMT();
    return mt;
  }
  public void active()
  {
    new Thread(this).start();
  }

  public void run ()
  {
    try{Connect();}catch(Exception e){e.printStackTrace() ;}
    new Receive().start() ;
    new ActiveTest().start();
  }

  /***
   * 如果连接不上服务器抛出例外
   * @throws IOException
   */

  public  synchronized  void Connect() throws IOException
  {
    sc=new Socket(Config.MTServer ,Config.MTPort );
    Common.debug("get socket");
    setIsConn(true);
    this.in = sc.getInputStream();
    this.out = sc.getOutputStream();
  }

  /**
   *游戏下行都网关的接口
   * @param org 源手机号码,下行时为接入号
   * @param dest 目标手机号码 下行时为用户手机号
   * @param connect 发送的内容
   */
  public void  submit(String srcMobile,String destMobile,String content)
  {
      String [] temptime = TimeTools.getDate();
      String  time = temptime[0]+temptime[1]+temptime[2]+temptime[4]+temptime[5]+temptime[6];
      if (Integer.parseInt(temptime[1]+1) > 12 ){
          temptime[0] = temptime[0] + 1;
      }else{
          temptime[1] = temptime[1] + 1;
      }
      String validTime = temptime[0]+temptime[1]+temptime[2]+temptime[4]+temptime[5]+temptime[6];
      sm_submit sm = new sm_submit();
      sm.setSeqNo(this.getSequenceID());
      sm.setVSP_ID(Config.VSP_ID);
      sm.setMsgType(CommandID.sm_submit);
      sm.setSrc_Terminal_Id(srcMobile);
      sm.setDest_Terminal_Id(destMobile);
      sm.setService_Id("yx");
      sm.setFee_User_Type(0);
      sm.setFee_Type("02");
      sm.setFee_Code("");
      sm.setFee_Terminal_Id("");
      sm.setPriority(1);
      sm.setData_Type(0);
      sm.setData_Encode(2);//GB文本
      sm.setRegistered_delivery(1);//需要
      sm.setValid_Time(validTime);//保留一个月的时间
      sm.setSchedule_Time(time);
      sm.setContent(content.getBytes());
      sm.setMobile_Vendor(0);
//      sm.setGW_Message_Id(0);
      sm.setMobile_Model("");
//      sm.setMOT_Flag(0);

      try{
        sm.write(this.out);
      }catch(Exception e){
        e.printStackTrace();
      }

  }
  /**
   * 取得Sequence
   *@return sequence
   **/

  synchronized static  private  int getSequenceID()
  {
    sequenceID++;
    if(sequenceID>0x7ffffff)
      sequenceID=0;
    return sequenceID;
  }
  /**
   * 接收线程
   */
  class Receive extends Thread
  {
    byte [] body;
    public void run()
    {

        receive();
    }
    private void receive()
    {

      while(true)
      {
        while(!getIsConn())
        {
          Common.debug("联路断! 等待重联!");
          try
          {
            Thread.currentThread().sleep(5*1000);
            }catch(InterruptedException e){}
        }
        try
        {
          Common.debug("  receive start!");
          //byte[] body=null;
          mlogicHead head=new mlogicHead();

          head.read(in);
          if(head.getTotal_Length() >12)
          {

            body=new byte[head.getTotal_Length() -12];
            byte[] tempMsg = new byte[head.getTotal_Length()];
            Common.debug(Integer.toString(head.getTotal_Length()));
            int i=in.read(body);
            Common.debug(Integer.toString(body.length));

            if (i==-1){
              throw new IOException();
            }
          }
            Common.debug("mlogic receive end!");
            int commandId=head.getMType() ;
            int receiveSequence=head.getSeqNO() ;
            Common.debug("CommandId:"+commandId +" seqNo: " + receiveSequence +"Length:"+head.getTotal_Length());

            if(commandId==CommandID.sm_query_link )//接收到链路激活测试包
            {

              Common.debug("mlogic received sm query link");
            }
            else if(commandId==CommandID.sm_query_link_ack )//接收到链包
            {
              Common.debug("mlogic received sm_query_link_ack");
            }

            //SMG在收到VSP发送过来的sm_submit消息后的应答消息。消息体中应该带有一个错误代码属性，表示对应的sm_submit消息是否已成功接收。
            else if(commandId==CommandID.sm_submit_ack  )
            {
              Common.debug("mlogic received sm_submit_ack");
              SMSubAck submit_ack = new SMSubAck();
//              sm_submit_ack submit_ack = new sm_submit_ack();
              submit_ack.parseBody(this.body );

              Common.debug(" errCode: "+submit_ack.getError_Code() +" msg: "+submit_ack.getReply_Message() );
              if (submit_ack.getError_Code() != 0 ){
                //错误处理
                Common.debug("Submit Receive Error!");
                //重发该信息
                //new ErrSendMsg(submit_ack.getGW_Message_Id() ).start() ;
              }
              else{
                Common.debug("Submit Receive Data Success!");

              }

            }
            //下行消息用户收条；当sm_submit需要最终用户状态报告时，由SMG主动发送到VSP的用户收条消息。
            else if(commandId==CommandID.sm_submit_recp  )
            {
              /*
              Common.debug("mlogic received sm_submit_recp");
              sm_submit_recp submit_recp=new sm_submit_recp(body);
              submit_recp.parseBody();

              //删除本地数据库中该条信息记录
              new SuccessSendMsg(submit_recp.getGW_Message_Id()).start();

                //不一定返回错误码,########
              if (submit_recp.getError_Code() != 0 ){
                //错误处理,重新发送?
                Common.debug("用户收条信息有误:" + submit_recp.getReply_Message());
                //new ErrSendMsg(submit_recp.getGW_Message_Id()).start();
              }
              else {
                Common.debug("用户收条信息成功:" + submit_recp.getReply_Message());
              }

              //返回信息,成功接收到该信息
                sm_submit_recp_ack recp_ack = new sm_submit_recp_ack(body);
                recp_ack.setSeqNo(receiveSequence);
                recp_ack.setError_Code(0);
                recp_ack.setReply_Message("Data Received!");
                recp_ack.write(out);

              */
            }
            //下行消息发送结果；由SMG主动发送到VSP，消息体中带有的错误代码属性标识对应的sm_submit消息是否已被SMC成功接收。
            else if(commandId==CommandID.sm_submit_resp )
            {
              /*
              Common.debug("mlogic received sm_submit_resp");
              sm_submit_resp submit_resp=new sm_submit_resp(body);
              submit_resp.parseBody();
              Common.debug("ErrCode:"+submit_resp.getError_Code()+"SMGID"+submit_resp.getSMG_ID());
              Common.debug("MsgState:"+submit_resp.getMessage_State() +"GWMsgId:"+submit_resp.getGW_Message_Id());

              //请加如处理
              if (submit_resp.getError_Code() != 0 ){
                //错误处理,send again!交给错误处理线程处理
                Common.debug("消息没有SMC成功接收!errCode = " + submit_resp.getError_Code());

              }
              else{
                Common.debug("消息被SMC成功接收!");
//                new SuccessSendMsg(submit_resp.getGW_Message_Id()).start();
              }
            //返回信息
            sm_submit_resp_ack resp_ack = new sm_submit_resp_ack(body);
            resp_ack.setSeqNo(receiveSequence);
            resp_ack.setError_Code(0);
            resp_ack.setReply_Message("Data Received!");
            resp_ack.write(out);
              */
            }

            else
            {
              throw new IOException();
            }

        }
        catch(IOException  e)
        {
          setIsConn(false);
          Common.debug("mlogic receive io "+e.toString() );
        }
        catch(Exception e)
        {
          Common.debug("mlogic receive "+e.toString() );
        }
      }
    }


  }

  /**
   *
   * 联路维护
   */

  private void queryLink()
  {
    try
    {
      mlogicHead mh=new mlogicHead();
      mh.setTotal_Length(12);
      mh.setMType(CommandID.sm_query_link );
      mh.setSeqNO(getSequenceID());
      mh.write(out) ;

      }catch(Exception e){e.printStackTrace() ;}
  }

  /**
*联路维护类
**/
private class ActiveTest extends Thread
{
    public void run()
    {
        while(true)
        {

            try{
                queryLink();
                try{Thread.currentThread().sleep(10000);}catch(Exception ex){}
            }catch(Exception e){
                setIsConn(false);
                try{ Connect(); }catch(Exception ex){ex.printStackTrace();}
            }
        }
    }
}


  /**
   *设置联路断开标志
   *
   **/
  synchronized public void setIsConn(boolean isConn) {
    this.isConn = isConn;
  }
  /**
   *取得联路断开标志
   **/


  synchronized public boolean getIsConn() {
    return isConn;
  }



  public static void main(String[] args) {

  }

}