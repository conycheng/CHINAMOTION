package mlogic;
import com.pocketnet.common.util.TimeTools;
import java.net.*;
/**
 * <p>Title: mlogic </p>
 * <p>Description: m .logic protocol</p>
 * <p>Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.</p>
 * <p>Company: China Motion IT Ltd.</p>
 * @author jacee
 * @version 1.0
 */

public class MainStart extends Thread{

  public MainStart()  {

    MOServer moServer=new MOServer() ;
    moServer.start();
    processMT pmt= processMT.getInstance();
    pmt.active() ;
    try{
      for(int i = 0;i<1000;i++){
        this.sleep(1000);
        pmt.submit("<REDACTED_PHONE>","1368888888","HelloMyFrend!");
        this.sleep(100);
        pmt.submit("<REDACTED_PHONE>","1368888888","HelloMyFrend!");
        this.sleep(100);
        pmt.submit("<REDACTED_PHONE>","1368888888","HelloMyFrend!");
      }
//        pmt.start();


    }catch(Exception e){
      e.printStackTrace();
    }


  }
  public static void main(String[] args) {
    MainStart mainStart1 = new MainStart();
  }
}