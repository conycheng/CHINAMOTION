package bjysd;


/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.</p>
 * <p>Company: China Motion IT Ltd.</p>
 * @author unascribed
 * @version 1.0
 */
import java.io.*;
import java.net.*;
import com.pocketnet.common.util.*;
import BEAN.*;
import mlogic.processMT;
public class MT extends Thread
{
    String mobile = "",msg = "",code="";
  public MT(String m,String s,String c )
  {
   this.mobile=m;
   this.msg =s;
//   this.msg = "This is a test";
   this.code =c;

  }
  public void run()
  {
    processMT();
  }

  public void processMT()
  {
      processMT mt = processMT.getInstance();
      mt.active();
      mt.start();
      mt.submit(this.mobile,this.mobile,this.msg);


  }
}