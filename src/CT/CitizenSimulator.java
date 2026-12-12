/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package  CT;
import java.io.*;
import java.lang.*;
import java.util.*;

public class CitizenSimulator{
	public static void main(String[] args){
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
               CitizenGameFlow.Processcommand(args[0], args[1]);
               boolean b = true;
                while(b){
                    DataInputStream   in=new DataInputStream(System.in );
                    String s=in.readLine();
                    if (s.equals("EXIT") )
                    b=false;
                    CitizenGameFlow.Processcommand(args[0], s);
                }
			}
		}catch (Exception e){
			e.printStackTrace();
		}
	}
}