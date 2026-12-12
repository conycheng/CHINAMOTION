/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
  /**
  Function: Write a File(*.ini) for ECS System , using FTP.
  Author:
*/

import java.lang.*;
import java.awt.*;
import java.io.*;
import java.net.*;
import sun.net.*;
//import sun.net.ftp.*;

public class WriteIni {
    public static String encrypt(String input) {
        int i=1998;
        StringBuffer cryptcode=new StringBuffer();
        for(int j=0;j<input.length();j++)
            cryptcode.append((char)((int)input.charAt(j)^i));       
        return cryptcode.toString();
    }

    public static boolean loadCfgFile(){
		//Read configuration information from file config.ini
		String tempString;

		File tempFile=new File("./Config.ini");
		if (!tempFile.exists())
		    return false;
		try{
		    ConfigFile=new RandomAccessFile(tempFile,"r");
		    while (ConfigFile.getFilePointer()<ConfigFile.length()) {
		        tempString=ConfigFile.readLine().trim();
		        if(tempString.startsWith("FtpServer=",0)){
		            FtpServer=tempString.substring(10,tempString.length());
		        }
		        else if(tempString.startsWith("FtpServer2=",0)){
		            FtpServer2=tempString.substring(11,tempString.length());
		        }
		        else if(tempString.startsWith("FtpUser=",0)){
		            FtpUser=tempString.substring(8,tempString.length());
		        }
		        else if(tempString.startsWith("FtpPassword=",0)){
		            FtpPassword=tempString.substring(12,tempString.length());
		            FtpPassword=encrypt(FtpPassword);
		        }
		        else if(tempString.startsWith("FtpDirectory=",0)){
		            FtpDirectory=tempString.substring(13,tempString.length());
		        }

		        else if(tempString.startsWith("FtpUser2=",0)){
		            FtpUser2=tempString.substring(9,tempString.length());
		        }
		        else if(tempString.startsWith("FtpPassword2=",0)){
		            FtpPassword2=tempString.substring(13,tempString.length());
		            FtpPassword2=encrypt(FtpPassword2);
		        }
		        else if(tempString.startsWith("FtpMakeDirDirectory=",0)){
		            FtpMakeDirDirectory=tempString.substring(20,tempString.length());
		        }
		        else if(tempString.startsWith("MaxInstallationID=",0)){
		            MaxInstallationID=tempString.substring(18,tempString.length());
		        }
		        else if(tempString.startsWith("UserName=",0)){
		            UserName=tempString.substring(9,tempString.length());
		        }
		        else if(tempString.startsWith("Password=",0)){
		            Password=tempString.substring(9,tempString.length());
		        }
		        else if(tempString.startsWith("ServerName=",0)){
		            ServerName=tempString.substring(11,tempString.length());
		        }
		        else if(tempString.startsWith("bw.con=",0)){
		            bw_con=tempString.substring(7,tempString.length());
		        }
		        else if(tempString.startsWith("hz.con=",0)){
		            hz_con=tempString.substring(7,tempString.length());
		        }
		        else if(tempString.startsWith("ie.dec=",0)){
		            ie_dec=tempString.substring(7,tempString.length());
		        }
		        else if(tempString.startsWith("hz.dec=",0)){
		            hz_dec=tempString.substring(7,tempString.length());
		        }
		        else if(tempString.startsWith("bw.lst=",0)){
		            bw_lst=tempString.substring(7,tempString.length());
		        }
		        else if(tempString.startsWith("hz.lst=",0)){
		            hz_lst=tempString.substring(7,tempString.length());
		        }
		        //else System.out.println("Error config file !");
		    }
		    ConfigFile.close();
		}catch(Exception e) {
		    return false;
		}

		return true;
    }

    public static boolean writeIniFile(DCustomers data) {
        TelnetOutputStream output;
        String tempString;
        byte bArray[];
        String serialNo;

        if( !loadCfgFile() )
          return false;

        corp_id = data.machining_corp_id;
        inst_id = data.inst_id;
        lshg = data.cus_code;
        agent_code = data.corp_id;
        edi_serial_no = data.edi_serial_no;

        //serialNo = "CNC"+cus_code+edi_serial_no;
        serialNo = edi_serial_no;
        hz_dec = hz_dec+"/"+serialNo;
	    try{
	        FileTransfer=new ecsFTP(FtpServer,FtpUser,FtpPassword);
	        //FileTransfer.connect();
	        FileTransfer.cd(FtpDirectory);
   
	        tempString="UserName="+UserName+"\r\n";
            tempString+="Password="+Password+"\r\n";
            tempString+="ServerName="+ServerName+"\r\n";
   	        tempString+="bw.con="+bw_con+"\r\n";
    	    tempString+="hz.con="+hz_con+"\r\n";
    	    tempString+="ie.dec="+ie_dec+"\r\n";
    	    tempString+="hz.dec="+hz_dec+"\r\n";
    	    tempString+="bw.lst="+bw_lst+"\r\n";
    	    tempString+="hz.lst="+hz_lst+"\r\n";
            tempString+="SerialsNo="+serialNo+"\r\n";
            tempString+="lshg="+lshg+"\r\n";
            tempString+="AgentCode="+agent_code+"\r\n";

	        bArray = new byte[tempString.length()];
	        for(int i=0; i<tempString.length(); i++)
	            bArray[i]=(byte)tempString.charAt(i);
	        FileTransfer.put(corp_id+inst_id+".ini", bArray ); 
	        //FileTransfer.cd(FtpMakeDirDirectory);
	        //FileTransfer.mkdir(serialNo);
	        FileTransfer.close();
            //---------------

	        FileTransfer2=new ecsFTP(FtpServer2,FtpUser,FtpPassword);
	        //FileTransfer.connect();
	        FileTransfer2.cd(FtpDirectory);
	        FileTransfer2.put(corp_id+inst_id+".ini", bArray ); 
	        FileTransfer2.close();
	        //=============
	        System.out.println("用户的初始化文件已成功产生！");

	        //( Added by Deng Lin 1999-03-12 16:00
	        FTPMkDir=new ecsFTP(FtpServer,FtpUser2,FtpPassword2);
	        FTPMkDir.cd(FtpMakeDirDirectory);
	        //FTPMkDir.delete(serialNo);
	        FTPMkDir.mkdir(serialNo);
	        FTPMkDir.close();
            //-----------
	        FTPMkDir2=new ecsFTP(FtpServer2,FtpUser2,FtpPassword2);
	        FTPMkDir2.cd(FtpMakeDirDirectory);
	        //FTPMkDir2.delete(serialNo);
	        FTPMkDir2.mkdir(serialNo);
	        FTPMkDir2.close();
            //===========
	        System.out.println("用户的海关回执目录成功产生！");
	        //)
	    }catch(java.io.IOException f){
	        System.out.println("网络连接错误，请检查网络状况或是否有写权限！");
	        return false;
	    }

	    return true;
    }


	public static String FtpServer="",FtpServer2="",FtpUser="",FtpPassword="",FtpDirectory="";
	public static String FtpUser2="",FtpPassword2="",FtpMakeDirDirectory="";
	public static String MaxInstallationID;
	public static String UserName,Password,ServerName,bw_con,hz_con,ie_dec,hz_dec;
	public static String bw_lst,hz_lst;

	public static String corp_id, inst_id, edi_serial_no, lshg, agent_code; //cus_code
	public static ecsFTP FileTransfer, FTPMkDir;
	public static ecsFTP FileTransfer2, FTPMkDir2;
	public static RandomAccessFile ConfigFile;
}