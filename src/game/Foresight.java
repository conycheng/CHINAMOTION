package game;

/**
 * <p>Title: times digital</p>
 * <p>Description: J2EE app</p>
 * <p>Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.</p>
 * <p>Company: China Motion IT Ltd.</p>
 * @author jacee
 * @version 1.0
 */
import snaq.db.ConnectionPoolManager;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.PreparedStatement;
import java.io.DataInputStream;

public class Foresight extends  Thread
 {
  ConnectionPoolManager cpm=ConnectionPoolManager.getInstance();
  Connection conn=null;
  ResultSet rs=null;
  PreparedStatement pstat=null;
  String mobile=null;
  int skey =0;
  String SendContent=null;
  public Foresight(String mobile,int in )
  {
   this.mobile=mobile;
   this.skey=in;
  }
  public void run()
  {
   try
    {
     if (skey<0 || skey >99)
      {
       send.SendTO(mobile,"你输入的数字有误,不是一个小于99的两位数.");
       return ;
      }
     conn=cpm.getConnection("service");
     pstat=conn.prepareStatement("select content,skey from foresight where skey=?") ;
     pstat.setInt(1,skey);
     rs=pstat.executeQuery() ;
     if(rs.isLast() )
     {
      send.SendTO(mobile,"没有你想要的内容");
     }
     while (rs.next() )
     {
       send.SendTO(mobile,rs.getString(1)+"\n欲再测请继续输入!") ;
       break;
     }
    }catch(Exception e){e.printStackTrace();}
    finally
    {
      try{rs.close();}catch(Exception e){}
      try{pstat.close();}catch(Exception e){}
      try{cpm.freeConnection("service",conn) ;}catch(Exception e){}
    }
  }

 public static void  main(String[] args)
 {
  try{
            Foresight f;
			boolean isValid = true;
			if (args[0]==null || args[0].equals("")){
				System.out.println("Please enter mobile number!");
				System.out.println("Please enter mobile number!");
				isValid = false;
			}
			if (args[1]==null || args[1].equals("")){
				System.out.println("Please enter correct game code!");
				isValid = false;
			}
			if (isValid){
			    f=new Foresight(args[0],new Integer(args[1]).intValue() );
                            f.start();
                             boolean b=true;
                              while (b)
                              {
                                DataInputStream   in=new DataInputStream(System.in );
                                String s=in.readLine();
                                if (s.equals("EXIT") )
                                b=false;
                                f=new Foresight(args[0],new Integer(s).intValue() );
                                f.start();

                          }
			}
		}catch (Exception e){
		 System.out.println("Foresight   mobile PLAY");
		}
 }
}