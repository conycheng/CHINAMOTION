/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.awt.*;
import java.util.*;
import java.io.*;
import java.net.*;
//import amm.net.*;

/**
 * This class is an applet that sends mail to someone.  It will work on any
 * web server that also runs SMTP (on port 25).  Just don't forget to pass the
 * applet 3 parameters:
 * @param to The address to send the mail to
 * @param host The web server running this and SMTP
 * @param success The page to display when the mail has been sent successfully.
 * @see amm.net.Mailer
 * @see amm.net.MailSource
 * @author Aaron Mulder
 * @author ammulder@princeton.edu
 * @author http://www.princeton.edu/~ammulder/java.html
 */
public class BasicMail  implements MailSource {
  public String dest;
  public String host;
  public String done;
  public String sub;
  String opr;
  String mes="";
  String dir;
  String billing_id;
  boolean over;
  int overdue;
  //public Mailer Email;

  /**
   * The constructor simply creates a new Mailer and loads the applet parameters.
   * @see amm.net.Mailer
   */
  public BasicMail(String dest,String billing_id,String opr_name,int overdue) {
    this.dest = dest;//getParameter("to");
    host = "[REDACTED_IP]";//getParameter("host");
    done = "false";//getParameter("success");
    this.overdue = overdue;
    this.billing_id = billing_id;
    opr = opr_name;
    sub = "Overdue Warning";
    over=true;
  }

  
  public void writeMail()
  {
        mes="";
        String title = "系统管理员: \n";
        
        String message = "帐户 " + billing_id;
        
        switch(overdue){
            case 1:
                message += " 第一次警告!";
                break;
            case 2:
                message += " 第二次警告!!";
                break;
            case 3:
                message += " 第三次警告!!!";
                break;
            case 4:
                message += " 请暂停此帐户!!!!";
                break;
        }
        message +="\n\n";
        String end = "         操作员    "+ opr +"\n";
        end +="             " + (new Date()).toString();
        
        mes = title + message + end;
        new Mailer(this).start();
  }
        
    
  
  /**
   * This method is required by MailSource.
   * @see amm.net.MailSource
   */
  public String host(){return host;}

  /**
   * This method is required by MailSource.
   * @see amm.net.MailSource
   */
  public String[] to(){
    String temp[]={dest,};
     return temp;
  }

  /**
   * This method is required by MailSource.
   * @see amm.net.MailSource
   */
  public String[] cc(){
    String temp[]=new String[0];
    return temp;
  }

  /**
   * This method is required by MailSource.
   * @see amm.net.MailSource
   */
  public String from(){ return dest;}

  /**
   * This method is required by MailSource.
   * @see amm.net.MailSource
   */
  public String name() {return dest;}

  /**
   * This method is required by MailSource.
   * @see amm.net.MailSource
   */
  public String subject() {return sub;}

  /**
   * This method is required by MailSource.
   * @see amm.net.MailSource
   */
  public void data(PrintStream out)
  {
    out.print(mes);
    out.flush();
  }

  /**
   * This method is required by MailSource.
   * @see amm.net.MailSource
   */
  public void done(boolean succeeded) {
    if(succeeded){
      System.out.println("Mail transfer successed!");
      if(over==false)
        System.out.println("done: over="+over);
      else
        System.out.println("done: over="+over);
      over=true;
    }
    else
      System.out.println("Mail transfer failed!");
  }

  /**
   * This method is required by MailSource.
   * @see amm.net.MailSource
   */
  public void status(String s){
    System.out.println(s);
  }

  /**
   * This method clears all the text fields.
   */
  
}
