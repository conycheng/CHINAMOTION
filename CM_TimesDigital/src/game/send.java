package game;
import bjysd.*;
/**
 * <p>Title: times digital</p>
 * <p>Description: J2EE app</p>
 * <p>Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.</p>
 * <p>Company: China Motion IT Ltd.</p>
 * @author jacee
 * @version 1.0
 */

public class send {


  public send()
  {
  }
  public static void SendTO(String dest,String content)
  {
      new MT(dest,content,"QN");
      System.out.println(content) ;

  }
}