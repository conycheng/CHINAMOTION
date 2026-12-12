/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
package com.cm.mms;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class FileManager
{
	public FileManager(){}
	private static SimpleDateFormat sdate = new SimpleDateFormat("yyyyMMdd");
	private static SimpleDateFormat sdatetime = new SimpleDateFormat("yyyyMMddHHmmss");

	/**
	 * 得到当前的系统时间的日期显示格式yyyyMMdd
	 */
	public static String dateString(Date s)
	{
		String d = sdate.format(s);
		return d;
	}

	/**
	 * 得到当前的系统时间的日期时间显示格式yyyyMMddHHmmss
	 */
	public static String datetimeString(Date s)
	{
		String d = sdatetime.format(s);
		return d;
	}

	/**
	 * @判断目录是否存在
	 * destDir -- 目录
	 * pname   -- 比较的目录或者文件名字
	 */
	public static boolean isExist(String destDir,String pname)
	{
		if(pname == ""||destDir == "")
			return false;

		File f = new File(destDir);
		String []dir = f.list();
		if(dir == null)
		{
			return false;
		}
		
		for(int i=0;i<dir.length;i++)
		{
 			if(pname.compareTo(dir[i]) == 0)
				return true;
		}
		return false;
	}

	/**
	 * 创建目录
	 * destDir -- 目录
	 * pname   -- 比较的目录或者文件名字
	 */
	public static boolean create(String destDir,String pname)
	{
		if(pname == ""||destDir == "")
			return false;

		if(isExist(destDir,pname))
			return true;

		String tmp = destDir + os + pname;

		System.out.println(tmp);

		File f = new File(tmp);
		return f.mkdir();
	}

	public static boolean createEnforce(String path,String name)
	{
		if(FileManager.isExist(path,name))
		{
			Log.write(Log.DEBUG,Log.MO_Message,"Ok");
			return true;
		}
		else
		{
			Log.write(Log.DEBUG,Log.MO_Message,"No data");
			if(FileManager.create(path,name))
			{
				Log.write(Log.DEBUG,Log.MO_Message,"Create Ok");				
				return true;
			}			
		}
		Log.write(Log.DEBUG,Log.MO_Message,"Create Error");			
		return false;
	}

	public static void main(String []args)
	{
		
		String path = "C:\\mms\\mt\\20031126";
		String name = "004";
		if(!FileManager.createEnforce(path,name))
			Log.write(Log.DEBUG,Log.MO_Message,"Error");


		System.out.println(
		FileManager.dateString(new java.util.Date()));
	}

	public static String os = "\\";
}
