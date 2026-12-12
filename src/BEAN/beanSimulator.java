/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package BEAN;
import java.io.*;
import java.lang.*;
import java.util.*;
import java.net.*;

import com.pocketnet.common.util.*;
import BEAN.*;
public class beanSimulator{
	public static void main(String[] args){
//        FETConnectionPool.query("select * from beantest",30);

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
				FETBean.FETBean2(args[0], args[1]);
                             boolean b=true;
                              while (b)
                              {
                                DataInputStream   in=new DataInputStream(System.in );
                                String s=in.readLine();
                                if (s.equals("EXIT") )
                                b=false;

                                FETBean.FETBean2(args[0],s);

                          }
			}
		}catch (Exception e){
        e.printStackTrace();
		 System.out.println("bean   mobile PLAY");
		}
	}
}