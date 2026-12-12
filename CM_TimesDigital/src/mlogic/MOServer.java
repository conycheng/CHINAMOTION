package mlogic;

/**
 * <p>Title: mlogic </p>
 * <p>Description: m .logic protocol 上行服务接收端口</p>
 * <p>Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.</p>
 * <p>Company: China Motion IT Ltd.</p>
 * @author jacee
 * @version 1.0
 */
import java.net.*;
import java.io.*;
public class MOServer extends Thread {
  ServerSocket ssc;
  public MOServer() {

  }
public void run(){
  try{
    ssc=new ServerSocket(8808,0,InetAddress.getByName("192.168.112.33"));

   while(true)
   {
      Socket sc=ssc.accept();
      System.out.println("Get Data: .......");
      new processMO(sc).start();
      processMT.getInstance().start();
   }

  }catch(Exception e){
      try{
          ssc.close();
      }catch(Exception e1){
          e1.printStackTrace();
      }
      e.printStackTrace();
   }
}
}