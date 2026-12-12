/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
package com.cm.mms;

import java.util.*;
import java.io.*;
import java.util.Date;

public class Log
{
	private static int valid_level = 0;

	public static final int DEBUG = 0;
	public static final int INFO =  1;
	public static final int WARN =  2;
	public static final int ERROR = 3;
	public static final int FATAL = 4;
	
	public static final String info[] = 
	{"调试：","信息: ","警告: ","错误: ","严重错误: "};

	//log File Name
	public static final String fMT_Message = "mt-msg.log";
	public static final String fMT_SQL = "mt-sql.log";
	public static final String fMT_Common = "mt-common.log";

	public static final String fMO_Message = "mo-msg.log";
	public static final String fMO_SQL = "mo-sql.log";
	public static final String fMO_Common = "mo-common.log";

	
	public static String MT_Message;
	public static String MT_SQL;
	public static String MT_Common;

	public static String MO_Message;
	public static String MO_SQL;
	public static String MO_Common;

	public static void initialize(String prx)
	{
		MT_Message	= prx + FileManager.os + fMT_Message;
		MT_SQL		= prx + FileManager.os + fMT_SQL;
		MT_Common	= prx + FileManager.os + fMT_Common;

		MO_Message	= prx + FileManager.os + fMO_Message;
		MO_SQL		= prx + FileManager.os + fMO_SQL;
		MO_Common	= prx + FileManager.os + fMO_Common;
	}

	public static void write(int level,String fileName,String msg)
	{
		/**
		 * 如果没有达到要求的级别，就直接返回
		 */
		if(level < valid_level)
			return;

		String strMsg = new String("[" + new java.util.Date() + "]");
		
		if(level < INFO) level = INFO;
		if(level > FATAL) level = FATAL;
		
		for(int i=0;i<level;i++)
			strMsg += " ";

		strMsg += info[level];
		strMsg += msg;

		try{
           PrintWriter out1 = new PrintWriter(new BufferedWriter(new FileWriter(fileName,true)));
           out1.println(strMsg);
           out1.close();
        }catch(Exception ex)
		{
        	ex.printStackTrace();
        }
		//		System.out.println(strMsg);	
	}
}
