/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package bjysd;
import java.io.*;
import Tarot.*;
import Mazu.*;
import CT.*;
public class test {
  public static void main(String[] args) {
    test t =new test();
    t.ttt(args);
  }
  private void ct(){

  }
  private void ttt(String[] args){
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
//      new Tarot(args[0],args[1]).start();
            new Mazu(args[0],args[1]).start();
      boolean b = true;
      try{
        while (b)
        {
          DataInputStream   in=new DataInputStream(System.in );
          String s=in.readLine();
          if (s.equals("EXIT") )
            b=false;
//          new Tarot(args[0],s).start();
            new Mazu(args[0],s).start();
        }
    }catch(Exception e){
      e.printStackTrace();
    }
    }
//    new Tarot("<REDACTED_PHONE>","").start() ;
//    new Mazu("<REDACTED_PHONE>","play").start() ;

  }
}