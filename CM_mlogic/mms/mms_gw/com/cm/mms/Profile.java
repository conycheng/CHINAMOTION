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
import java.util.Properties.*;
import java.lang.Long;

public class Profile
{
	public boolean initialize(String gwId)
	{
		Properties props = new Properties();    
		try
		{
			props.load(new FileInputStream("./mms.prop"));    
			gwId = "." + gwId;

			Protocol = props.getProperty("Protocol" + gwId);
			IcpId = props.getProperty("IcpId" + gwId);
			IcpPass = props.getProperty("IcpPass" + gwId);
			CorpId = props.getProperty("CorpId" + gwId);
			SrcId = props.getProperty("SrcId" + gwId);
			ServerIp = props.getProperty("ServerIp" + gwId);
			
			ServerPort = Integer.parseInt(props.getProperty("ServerPort" + gwId));

			Version = Long.parseLong(props.getProperty("Version" + gwId));
			QryTime = Long.parseLong(props.getProperty("QryTime" + gwId));
			Priority = Long.parseLong(props.getProperty("Priority" + gwId));
			TimeOut = Long.parseLong(props.getProperty("TimeOut" + gwId));
			SourceId = props.getProperty("SourceId" + gwId);
			CountryCode = props.getProperty("CountryCode" + gwId);

			GwId = Integer.parseInt(props.getProperty("GwId" + gwId));
			QueStatus = props.getProperty("QueStatus" + gwId);
			TryTime = Long.parseLong(props.getProperty("TryTime" + gwId));
		
			UserName = props.getProperty("UserName" + gwId);
			PassWord = props.getProperty("PassWord" + gwId);	
			DbSid = props.getProperty("DbSid" + gwId);
			DriverClassName = props.getProperty("DriverClassName" + gwId);
			DbHostIp = props.getProperty("DbHostIp" + gwId);

			LogPath = props.getProperty("LogPath" + gwId);
			CategoryId = props.getProperty("CategoryId" + gwId);
			FileManager.os = props.getProperty("System" + gwId);

		}
		catch(IOException e)
		{
			System.out.println(e);

			return false;
		}

		return true;
	}

	public void debug()
	{
		System.out.println("=====Begin of Starting Parameters=======");
		System.out.println("Protocol = " + Protocol);
		System.out.println("IcpId = " + IcpId);
		System.out.println("IcpPass = " + IcpPass);
		System.out.println("CorpId = " + CorpId);
		System.out.println("SrcId = " + SrcId);
		System.out.println("ServerIp = " + ServerIp);
		System.out.println("ServerPort = " + ServerPort);
		System.out.println("Version = " + Version);
		System.out.println("QryTime = " + QryTime);
		System.out.println("Priority = " + Priority);
		System.out.println("TimeOut = " + TimeOut);
		System.out.println("SourceId = " + SourceId);
		System.out.println("CountryCode = " + CountryCode);

		System.out.println("GwId = " + GwId);
		System.out.println("QueStatus " + QueStatus);
		System.out.println("TryTime = " + TryTime);

		System.out.println("UserName = " + UserName);
		System.out.println("PassWord = " + PassWord);	
		System.out.println("DbSid = " + DbSid);
		System.out.println("DriverClassName = " + DriverClassName);
		System.out.println("DbHost = " + DbHostIp);
	
		System.out.println("LogPath = " + LogPath);
		System.out.println("CategoryId = " + CategoryId);
		System.out.println("=====End of Starting Parameters=======");
	}

	public String getProtocol(){return Protocol;}
	public String getCorpId(){return CorpId;}
	public String getSrcId(){return SrcId;}
    public String getIcpId(){return IcpId;}
	public String getIcpPass(){return IcpPass;}
	public String getServerIp(){return ServerIp;}
	public int getServerPort(){return ServerPort;}
   
	private String Protocol;//=cmpp

	/**
	 * IcpId是网关接入名
	 */
	private String IcpId;//=test

	/**
	 * IcpPass是网关接入密码
	 */
	private String IcpPass;//=test1234

	/**
	 * CorpId是短信网关营运商分配的6位企业代码
	 * VAS.VASP_ID
	 */
	private String CorpId;//=911911

	/**
	 * SrcId是短信网关营运商分配SP的服务代码,实际上是公司的接入号码
	 * VAS.VAS_ID
	 */
	private String SrcId;//=1111

	/**
	 * ServerIp是短信网关营运商网关IP	地址
	 */
	private String ServerIp;//=192.168.1.1

	/**
	 * ServerPort是短信网关营运商网关网关服务端口
	 */
	private int ServerPort;//=7890

	/**
	 * 
	 */
	public String getQueStatus()
	{
		return QueStatus;
	}

	public int getGwId()
	{
		return GwId;
	}
	public long getTryTime()
	{
		return TryTime;
	}

	private long Version;//=0
	private long QryTime;//=30

	/**
	 *Priority是短信网关发送短信的级别，一般0-9
	 */
	private long Priority;//=3

	private long TimeOut;//=120

	public String getCountryCode()
	{
		return CountryCode;
	}

	/**
	 * SourceId是联通短信网关(sgip)源节点编号 
	*/
	private String SourceId;//=3075531004
	private String CountryCode;//=86

	/**
	 * 取短信条件
	 */

	/**
	 * GwId与msg_submit的queue_id对应，表示网关的编号，自己定义。
	 */
	private int GwId;//=1000

	/**
	 * QueStatus与msg_submit的status对应，表示短信状态，取0，11
	 */
	private String QueStatus;//=0,11

	private long TryTime;//=3

	/**
	 * 数据库连接参数
	 */

	public String getUserName(){return UserName;}
	public String getPassWord(){return PassWord;}
	public String getDbSid(){return DbSid;}
	public String getDbHostIp(){return DbHostIp;}
	public String getDriverClassName(){return DriverClassName;}

	private String UserName;//=smstest
	private String PassWord;//=smstest
	private String DbSid;//=testsid
	private String DriverClassName;
	private	String DbHostIp;
	private String LogPath;

	public String getCategoryId(){return CategoryId;}
	public String getLogPath(){return LogPath;}
	
	private String CategoryId;

}
