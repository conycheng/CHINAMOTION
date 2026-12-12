/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package game;
import java.io.*;
public class testFlowMe {
    public static void main(String[] args) {

        try{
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
                System.out.println("p1=" + args[0] +" p2="+args[1]);
                new flowMe(args[0],args[1]).start();

                             boolean b=true;
                              while (b)
                              {
                                DataInputStream   in=new DataInputStream(System.in );
                                String s=in.readLine();
                                if (s.equals("EXIT") )
                                b=false;

                                new flowMe(args[0],s).start();

                          }
            }
        }catch (Exception e){
        e.printStackTrace();
         System.out.println("bean   mobile PLAY");
		}
    }


}