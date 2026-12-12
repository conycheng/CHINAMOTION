/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package penguin;
import java.sql.*;
import java.io.*;
import java.util.*;
import com.pocketnet.common.util.*;

public class FETPenguin extends Thread
{

	String sql="";
	String mobile="";
	String message="";
	String returnMessage="";
	String gamecode = "";
/**
	String urBird=FETTools.charConvert("你的企鹅");
	String cNow=FETTools.charConvert("现在有");
	String cm=FETTools.charConvert("公分, ");
	String kg=FETTools.charConvert("公斤, 是");
	String dayUnit=FETTools.charConvert("天大了的");
	String eventUnit=FETTools.charConvert(", 事件:");
	String egg=FETTools.charConvert("蛋");
	String smallBird=FETTools.charConvert("小企鹅");
	String bigBird=FETTools.charConvert("成鸟企鹅");
	String waiting=FETTools.charConvert("等待");
	String strcode=FETTools.charConvert(", 查看游戏指令请回复PNC");
*/
	String urBird="你的企鹅";
	String cNow="现在有";
	String cm="公分, ";
	String kg="公斤, 是";
	String dayUnit="天大了的";
	String eventUnit=", 事件:";
	String egg="蛋";
	String smallBird="小企鹅";
	String bigBird="成鸟企鹅";
	String waiting="等待";
	String strcode=", 查看游戏指令请回复C";
	String bird=egg;
	String special=egg;
    String action = "";
	double weight=5;
	int height=30;
	String event="";
	String eventMsg="";
	int stage=1;
	int day=1;
	boolean isEvent=false;
	//FETConnectionPool FETdb = new FETConnectionPool();
	FETTools fetTools=new FETTools();
	String eventStart;
	String eventTimeOut;
    String mobileNo = "";

	PenguinTools penguinTools=new PenguinTools();
//	MQputException  mqPutException = new MQputException();
	String image="";
    public FETPenguin(String mo,String ac){
        this.mobileNo = mo;
        this.action  = ac;
    }
    public void run(){
        penguin(this.mobile,this.message);
    }
	public void penguin(String m,String s)   //m is mobile number, s is command string
	{
		System.out.println("Penguin Start:"+s);

		if (("PLAY".equals(s.toUpperCase()))){
			s = "PNV";
			System.out.println("Penguin Start");
		}
		else{
			if (s.length()==1){
				s="PN" + s;
				System.out.println("Penguin command is " + s);
			}
			else{
				s="PNV";
			}
		}
//		if(s.equals("PN")){
//			s = s + "V";
//			System.out.println("PN"+" has already +V");
//		}


		mobile=m;
		message=s;
		gamecode = "PN";

		String time[] = TimeTools.getDate();
		String sTime = time[4];
		int CurrentHour =Integer.valueOf(sTime).intValue();

		if (CurrentHour<9 || CurrentHour>21)
		{
			returnMessage = penguinSleep();
			image="3r.bmp";

		}
		else
		{
			if (checkPenguinExist(mobile))
			{
				returnMessage = penguinExist(mobile, message);
			}
			else
			{
				returnMessage = penguinNoExist(mobile, message);
			}
		}
		if (image.equals("")||image.equals(" "))
		{
			if (returnMessage.equals(""))
			{
				//mqPutException.run(mobile, gamecode);
			}
			else
			{
				System.out.println("returnMessage : " + returnMessage);
				fetTools.smsOutLog(mobile, returnMessage, "PN");
			}
		}
		else
		{
			System.out.println("returnMessage : " + returnMessage);
			fetTools.smsOutLogPic(mobile, returnMessage, "PN", image);
		}
	}

	public boolean checkPenguinExist(String mobile)  //检查企鹅是否存在；存在，则抓出企鹅的状态及其况；
	{
		System.out.println("checkPenguinExist");
		boolean result=false;
		//sql="select * from penguin_status where phone='"+mobile+"' and alive='1'".toUpperCase();
		sql="SELECT * FROM PENGUIN_STATUS WHERE PHONE='"+mobile+"' AND ALIVE='1'";
		String dbData[][] = FETConnectionPool.query(sql, 1);
		if (dbData.length!=0)
		{
			weight=Double.valueOf(dbData[0][1]).doubleValue();
			height=Integer.valueOf(dbData[0][2]).intValue();
			event=dbData[0][3];
			day=Integer.valueOf(dbData[0][5]).intValue();
			stage=Integer.valueOf(dbData[0][4]).intValue();
			if (!(event.equals("0")))
			{
				isEvent=true;
				//sql="select * from penguin_command where stage='"+stage+"' and command_code='"+event+"'".toUpperCase();
				sql="SELECT * FROM PENGUIN_COMMAND WHERE STAGE='"+stage+"' AND COMMAND_CODE='"+event+"'";
				try
				{
					String eventData[][] = FETConnectionPool.query(sql, 1);
					eventMsg=eventData[0][0];
				}
				catch (ArrayIndexOutOfBoundsException e)
				{
					System.out.println("MQException");
				}
			}

			if (stage==2)
			{
				bird=smallBird;
			}
			else if (stage==3)
			{
				bird=bigBird;
			}
			result=true;
		}
		return result;
	}

	public String penguinSleep()
	{
		//sql="select * from penguin_command where command_code='sleep'".toUpperCase();
		sql="select * from PENGUIN_COMMAND WHERE COMMAND_CODE='sleep'";
		String dbData[][] = FETConnectionPool.query(sql, 1);
		String content=dbData[0][4];
		return content;
	}

	public String penguinNoExist(String mobile, String message)
	{
		System.out.println("penguinNoExist");
		String content="";
		if (message.equals("PNV"))
		{
			String time[] = TimeTools.getDate();
			String birthTime =time[0]+"/"+time[1]+"/"+time[2]+"/"+time[4]+"/"+time[5]+"/00";
			eventTimeOut=penguinTools.addTime("M", birthTime, 1);
			//sql="insert into penguin_status(phone,weight,height,event,stage,day,start_time,alive,daybirth, time_out) VALUES "+" ('"+mobile+"','"+weight+"','"+height+"','0','"+stage+"','"+day+"','"+birthTime+"','1','"+birthTime+"','')".toUpperCase();
			sql="insert into PENGUIN_STATUS(PHONE,WEIGHT,HEIGHT,EVENT,STAGE,DAY,START_TIME,ALIVE,DAYBIRTH, TIME_OUT) VALUES "+" ('"+mobile+"','"+weight+"','"+height+"','0','"+stage+"','"+day+"','"+birthTime+"','1','"+birthTime+"','')";
			String go = FETConnectionPool.execut(sql);
			sql="select * from PENGUIN_COMMAND where STAGE='1' and COMMAND_CODE='O'";
			String dbData[][] = FETConnectionPool.query(sql, 1);
			content=dbData[0][4];
			image=dbData[0][6];
		}
		else
		{
			sql="select * from PENGUIN_COMMAND where STAGE='1' and COMMAND_CODE='W'".toUpperCase();
			String dbData[][] = FETConnectionPool.query(sql, 1);
			content=dbData[0][1];
		}
		content=FETTools.charConvert(content);
		return content;
	}

	public String penguinExist(String mobile, String message)
	{
		System.out.println("penguinExist");
		String time[] = TimeTools.getDate();
		String content="";
		String currenttime =time[0]+""+time[1]+""+time[2]+""+time[4]+""+time[5];
		char code = message.charAt(2);
		char charEvent = event.charAt(0);

		if (stage!=1)
		{
			special="";
		}

		if (("PNV").equals(message.toUpperCase()))
		{
			if (isEvent)
			{
				content=urBird+special+cNow+weight+kg+height+cm+day+dayUnit+bird+eventUnit+waiting+eventMsg;
				System.out.println(content);
				content=FETTools.charConvert(content);
			}
			else
			{
				content=urBird+special+cNow+weight+kg+height+cm+day+dayUnit+bird+strcode;
				System.out.println(content);
				content=FETTools.charConvert(content);
					if (code=='V')
					{
						int lot =(int)(Math.random()*100)+1;
						if (stage==2)
						{
							if (lot>0 & lot<21)
							{
								image="2c1.bmp";;
							}
							else if (lot>20 & lot<41)
							{
								image="2c2.bmp";
							}
							else if (lot>40 & lot<61)
							{
								image="2c3.bmp";
							}
							else if (lot>60 & lot<81)
							{
								image="2c4.bmp";
							}
							else if (lot>80 & lot<101)
							{
								image="2c5.bmp";
							}
						}
						else if (stage==3)
						{
							if (lot>0 & lot<21)
							{
								image="3c1.bmp";;
							}
							else if (lot>20 & lot<41)
							{
								image="3c2.bmp";
							}
							else if (lot>40 & lot<61)
							{
								image="3c3.bmp";
							}
							else if (lot>60 & lot<81)
							{
								image="3c4.bmp";
							}
							else if (lot>80 & lot<101)
							{
								image="3c5.bmp";
							}
						}
					}

			}
		}
		else
		{
			sql="select * from PENGUIN_COMMAND where STAGE='"+stage+"' and COMMAND_CODE='"+code+"'";
			try
			{
				String dbData[][] = FETConnectionPool.query(sql, 0);
				int dbDataLength = dbData.length - 1;
				if (dbDataLength<0)
				{
					content="";
					image="";
				}
				else
				{
					content=FETTools.charConvert(dbData[0][4]);
					System.out.println("content:"+content);
					image=dbData[0][6];
					if (charEvent==code)
					{
						sql="update PENGUIN_STATUS set EVENT = '0' where PHONE='"+mobile+"' and ALIVE='1'";
						FETConnectionPool.execut(sql);
					}

					if (code=='C')
					{
						image="";
					}

					if (((code=='F') & (stage==2)) || ((code=='H') & (stage==3)) )
					{
						weight=weight+0.1;
						height++;
						sql="update PENGUIN_STATUS set WEIGHT = '"+weight+"' where PHONE='"+mobile+"' and ALIVE='1'";
						FETConnectionPool.execut(sql);
						sql="update PENGUIN_STATUS set HEIGHT = '"+height+"' where PHONE='"+mobile+"' and ALIVE='1'";
						FETConnectionPool.execut(sql);
					}
				}
			}
			catch (ArrayIndexOutOfBoundsException e)
			{
				System.out.println("MQException");
			}
		}

		return content;

	}

}

