/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package penguin;
import java.io.*;
import java.util.*;
import java.net.*;
import com.pocketnet.common.util.*;

public class PenguinTools
{

	//FETConnectionPool FETdb = new FETConnectionPool();
	FETTools fetTools=new FETTools();

	String sql="";
	String content="";
	String event="";
	String image="";

	public void generateStage1Event(String mobile)
	{
		updateEventDB("1", "H", mobile);
	}

	public void generateStage2Event(String mobile)
	{
		int lot =(int)(Math.random()*100)+1;
		String eventCode="F";		//feed 40%
		if (lot>0 & lot<16)
		{
			eventCode="W";          //取暖 15%
		}
		else if (lot>15 & lot<31)
		{
			eventCode="P";           //play 15%
		}
		else if (lot>30 & lot<46)
		{
			eventCode="S";			//swim 15%
		}
		else if (lot>45 & lot<61)
		{
			eventCode="D";			//docter 15%
		}
		updateEventDB("2", eventCode, mobile);

	}

	public void generateStage3Event(String mobile)
	{
		int lot =(int)(Math.random()*100)+1;
		String eventCode="H";		//hunt 20%
		if (lot>0 & lot<16)
		{
			eventCode="W";			//warm 15%
		}
		else if (lot>15 & lot<26)
		{
			eventCode="P";			//play 10%
		}
		else if (lot>26 & lot<36)
		{
			eventCode="S";			//swim 10%
		}
		else if (lot>35 & lot<51)
		{
			eventCode="O";			//courtship 15%
		}
		else if (lot>50 & lot<66)
		{
			eventCode="D";			//doctor 15%
		}
		else if (lot>65 & lot<81)
		{
			eventCode="L";
		}
		updateEventDB("3", eventCode, mobile);
	}

	public void updateEventDB(String stage, String eventCode, String mobile)
	{
		String time[] = TimeTools.getDate();
		String eventStart =time[0]+"/"+time[1]+"/"+time[2]+"/"+time[4]+"/"+time[5]+"/00";
		String eventTimeOut=addTime("H", eventStart, 1);		//必须在一个小时内回复
		System.out.println("eventStart:"+eventStart);
		int predictHour=Integer.valueOf(time[4]).intValue();
		int predictMin=Integer.valueOf(time[5]).intValue();
		System.out.println("predictHour:"+predictHour);
		if (predictHour<21 || (predictHour==21 & predictMin==0) )
		{
			System.out.println("update event command");
			//sql="select * from penguin_command where stage='"+stage+"' and command_code='"+eventCode+"'";
			sql="SELECT * FROM PENGUIN_COMMAND WHERE STAGE='"+stage+"' AND COMMAND_CODE='"+eventCode+"'";
			String dbData[][] = FETConnectionPool.query(sql, 1);
			content="";
			content=dbData[0][1];
			image=dbData[0][5];
			content=FETTools.charConvert(content);

			System.out.println("auto put Msg : " + content);

			//sql="update penguin_status set event = '"+eventCode+"', start_time='"+eventStart+"', time_out='"+eventTimeOut+"' where phone='"+mobile+"' and alive='1'";
			sql="update PENGUIN_STATUS set EVENT = '"+eventCode+"', START_TIME='"+eventStart+"', TIME_OUT='"+eventTimeOut+"' where PHONE='"+mobile+"' and ALIVE='1'";
			FETConnectionPool.execut(sql);

			//System.out.println("auto put Msg : " + content);
//			fetTools.smsOutLogPic(mobile,content,"PN", image);
//			fetTools.smsOutLogFree(mobile,content, "PN"); //主动发事件给user，不发送图片
			fetTools.smsOutLog(mobile,content, "PN"); //主动发事件给user，不发送图片
		}
	}

	public void sendEvent()
	{
		String time[] = TimeTools.getDate();
		String eventStart =time[0]+"/"+time[1]+"/"+time[2]+"/"+time[4]+"/"+time[5]+"/00";
		String tdate[]=stringToken(eventStart,"/");
		int year  = Integer.valueOf(tdate[0]).intValue();
		int month = Integer.valueOf(tdate[1]).intValue()-1;
		int day   = Integer.valueOf(tdate[2]).intValue();
		int hour  = Integer.valueOf(tdate[3]).intValue();
		int minute= Integer.valueOf(tdate[4]).intValue();
		int second = 0;
		Calendar currentDate =Calendar.getInstance();
  		currentDate.set(year,month,day,hour,minute,second);//get Cuurent date to calender

		//sql="select * from penguin_status where alive='1' and event='0'";
		//sql="select * from penguin_status where alive='1'";
		sql="SELECT * FROM PENGUIN_STATUS WHERE ALIVE='1'";
		String dbData[][] = FETConnectionPool.query(sql, 0);

		for (int row=0; row<dbData.length; row++)
		{
			String startTime = dbData[row][7];
			String mobile  = dbData[row][0];
			String stage = dbData[row][4];
			String ttdate[]=stringToken(startTime,"/");
			year  = Integer.valueOf(ttdate[0]).intValue();
			month = Integer.valueOf(ttdate[1]).intValue()-1;
			day   = Integer.valueOf(ttdate[2]).intValue();
			hour  = Integer.valueOf(ttdate[3]).intValue()+3;
			minute= Integer.valueOf(ttdate[4]).intValue();
			second = 0;
			Calendar dbCDate =Calendar.getInstance();
	  		dbCDate.set(year,month,day,hour,minute,second);
//			System.out.println("hour:"+hour);
			if (hour<=21 && hour>=9)
			{
		  		if (currentDate.after(dbCDate))
		  		{
		  			System.out.println("update event: "+mobile);
		  			eventGenerater(mobile, stage);
		  		}

		  	}
		}
	}

	public void eventGenerater(String mobile, String stage)
	{
		if (stage.equals("1"))
		{
			generateStage1Event(mobile);
		}
		else if (stage.equals("2"))
		{
			generateStage2Event(mobile);
		}
		else if (stage.equals("3"))
		{
			generateStage3Event(mobile);
		}
	}

	public void checkEventTimeOut()//done
	{
		String time[] = TimeTools.getDate();
		String eventStart =time[0]+"/"+time[1]+"/"+time[2]+"/"+time[4]+"/"+time[5]+"/00";
		String tdate[]=stringToken(eventStart,"/");
		int year  = Integer.valueOf(tdate[0]).intValue();
		int month = Integer.valueOf(tdate[1]).intValue();
		int day   = Integer.valueOf(tdate[2]).intValue();
		int hour  = Integer.valueOf(tdate[3]).intValue();
		int minute= Integer.valueOf(tdate[4]).intValue();
		int second = Integer.valueOf(tdate[5]).intValue();
		Calendar currentDate =Calendar.getInstance();
  		currentDate.set(year,month,day,hour,minute,second);//get Cuurent date to calender

		//sql="select * from penguin_status where alive='1' and event!='0'";
		sql="SELECT * FROM PENGUIN_STATUS WHERE ALIVE='1' AND EVENT!='0'";
		String dbData[][] = FETConnectionPool.query(sql, 0);

		for (int row=0; row<dbData.length; row++)
		{
			String timeOut = dbData[row][10];
			String mobile  = dbData[row][0];
			String ttdate[]=stringToken(timeOut,"/");
			int ayear  = Integer.valueOf(ttdate[0]).intValue();
			int amonth = Integer.valueOf(ttdate[1]).intValue();
			int aday   = Integer.valueOf(ttdate[2]).intValue();
			int ahour  = Integer.valueOf(ttdate[3]).intValue();
			int aminute= Integer.valueOf(ttdate[4]).intValue();
			int asecond = Integer.valueOf(ttdate[5]).intValue();
			Calendar dbCDate =Calendar.getInstance();
	  		dbCDate.set(ayear,amonth,aday,ahour,aminute,asecond);

	  		if (currentDate.after(dbCDate))
	  		{
				//sql="update penguin_status set alive = '0' where phone='"+mobile+"' and alive='1'";
				sql="update PENGUIN_STATUS set ALIVE = '0' where PHONE='"+mobile+"' and ALIVE='1'";
				FETConnectionPool.execut(sql);
				//sql="select * from penguin_command where command_code='DIE'";
				sql="select * from PENGUIN_COMMAND where COMMAND_CODE='DIE'";
				String commandP[][] = FETConnectionPool.query(sql, 1);
				content=FETTools.charConvert(commandP[0][1]);
				image=commandP[0][5];
				System.out.println("content:(DIE)"+content);
				fetTools.smsOutLogPic(mobile, content, "PN", image);
	  		}
		}
	}

	public void checkGameFinished()
	{
		System.out.println("checkGameFinished:"+FETBean.beanDate());
		//sql = "select * from penguin_status where alive='1' and day>=30";
		sql = "select * from PENGUIN_STATUS where ALIVE='1' and DAY>=30";
		String dbData[][] = FETConnectionPool.query(sql, 0);
		for (int row=0; row<dbData.length; row++)
		{
			String mobile = dbData[row][0];
//			sql="update penguin_status set alive = '0' where phone='"+mobile+"' and alive='1'";
			sql="update PENGUIN_STATUS set ALIVE = '0' where PHONE='"+mobile+"' and ALIVE='1'";
			String data = FETConnectionPool.execut(sql);
//			sql="select * from penguin_command where command_code='FAM'";
			sql="select * from PENGUIN_COMMAND where COMMAND_CODE='FAM'";
			String commandP[][] = FETConnectionPool.query(sql, 1);
			content=FETTools.charConvert(commandP[0][1]);
			image=commandP[0][5];
			fetTools.smsOutLogPic(mobile, content, "PN", image);
		}
	}

	public void deleteNoAlive()
	{
		sql="delete penguin_status where alive!='1'";
		String data = FETConnectionPool.execut(sql);
	}

	public int updateStage(int day)
	{
		int stage=1;
		if (day>1 & day<15)
		{
			stage=2;
		}
		else
		{
			stage=3;
		}
		return stage;
	}

	public int getCorrectDay(String dbDate, int dbday)
	{

		//System.out.println("getCorrectDay:"+FETBean.beanDate());
		//System.out.println("getCorrectDaydbDate:"+dbDate);
		//System.out.println("getCorrectDaydbDate000:"+dbday);

		//correct time
		String time[] = TimeTools.getDate();
		String eventStart =time[0]+"/"+time[1]+"/"+time[2]+"/"+time[4]+"/"+time[5]+"/00";
		String tdate[]=stringToken(eventStart,"/");
		int year  = Integer.valueOf(tdate[0]).intValue();
		int month = Integer.valueOf(tdate[1]).intValue()-1;
		int day   = Integer.valueOf(tdate[2]).intValue();
		//int hour  = Integer.valueOf(tdate[3]).intValue();//change to 0 for real
		int hour = 0;
		int minute= 0;
		int second = 0;
		Calendar currentDate =Calendar.getInstance();
  		currentDate.set(year,month,day,hour,minute,second);//get Cuurent date to calender

 		System.out.println("getCorrectDay1:"+FETBean.beanDate());

		//compare time
		String ttdate[]=stringToken(dbDate,"/");
		year  = Integer.valueOf(ttdate[0]).intValue();
		month = Integer.valueOf(ttdate[1]).intValue()-1;
		day   = Integer.valueOf(ttdate[2]).intValue();
		//hour  = Integer.valueOf(ttdate[3]).intValue();//change to 0 for real

		minute= 0;
		second = 0;
		Calendar dbCDate =Calendar.getInstance();
  		dbCDate.set(year,month,day,hour,minute,second);
  		//System.out.println("dbCDate0:"+getDates(dbCDate));
  		dbCDate.add(Calendar.DATE, dbday-1);

  		System.out.println("correctDate:"+getDates(currentDate));
  		//System.out.println("dbCDate:"+getDates(dbCDate));

  		if(getDates(currentDate).equals(getDates(dbCDate))){
  		//if (dbCDate.equals(currentDate)){
  			System.out.println("5000 true:");
  			dbday=0;
  		}
  		else
  		{
	  		System.out.println("************");
	  		//System.out.println("getCorrectDay3:"+FETBean.beanDate());
	  		int count = 0;
	  		while (!getDates(currentDate).equals(getDates(dbCDate)))
	  		//while (!(dbCDate.equals(currentDate)))
	  		{
				if(dbCDate.equals(currentDate)){
					System.out.println("************222222true");
				}else{
					System.out.println("************222222false");
				}

				System.out.println("correctDate:"+getDates(currentDate)+"~");
  				System.out.println("dbCDate:"+getDates(dbCDate)+"~");

				//System.out.println("getCorrectDay7:"+FETBean.beanDate());
				if(dbCDate.before(currentDate))
				{
					dbday++;
					dbCDate.add(Calendar.DATE, 1);
					System.out.println("Day--:"+dbday);
					System.out.println("Day--:"+getDates(dbCDate));
				}
				else if (dbCDate.after(currentDate))
				{
					dbday--;
					dbCDate.add(Calendar.DATE, -1);
					System.out.println("Day++:"+dbday);
					System.out.println("Day--:"+getDates(dbCDate));
				}
				count ++;
				if(count>100){
					break;
				}
			}
		}

		System.out.println("End getCorrectDay:"+FETBean.beanDate());

		return dbday;
	}

	public void updateDay()
	{
		//System.out.println("updateDay:"+FETBean.beanDate());

		sql = "select * from PENGUIN_STATUS where ALIVE='1'".toUpperCase();
		String dbData[][] = FETConnectionPool.query(sql, 0);
		//System.out.println("alive penguin:"+dbData.length);
		for (int row=0; row<dbData.length; row++)
		{
			//System.out.println("updateDay:"+row);
			String dbDate = dbData[row][9];
			String mobile = dbData[row][0];
			String day    = dbData[row][5];
			int iDay      = Integer.valueOf(day).intValue();

			//System.out.println("updateDay0.1:"+row);

			iDay = getCorrectDay(dbDate, iDay);

			//System.out.println("updateDay:100");

			if (iDay!=0)
			{
				//System.out.println("updateDay200:"+row);

				int stage=updateStage(iDay);
				sql="update PENGUIN_STATUS set DAY = '"+iDay+"', STAGE='"+stage+"' where PHONE='"+mobile+"' and ALIVE='1'".toUpperCase();
				FETConnectionPool.execut(sql);
				//System.out.println("updateDay:205"+row);
				if (iDay==2)
				{
				//System.out.println("updateDay300:"+row);
					sql="select * from PENGUIN_COMMAND where COMMAND_CODE='BIR'".toUpperCase();
					String commandP[][] = FETConnectionPool.query(sql, 1);
					String content=commandP[0][1];
					image=commandP[0][5];
					fetTools.smsOutLogPic(mobile, FETTools.charConvert(content), "PN", image);
				}
				else if (iDay==5)
				{
				//System.out.println("updateDay:400"+row);
					sql="select * from PENGUIN_COMMAND where COMMAND_CODE='GROW'".toUpperCase();
					String commandP[][] = FETConnectionPool.query(sql, 1);
					String content=commandP[0][1];
					image=commandP[0][5];
					fetTools.smsOutLogPic(mobile, FETTools.charConvert(content), "PN", image);
				}
				//System.out.println("updateDay500:"+row);
				checkGameFinished();
			}
		}
	}

	public static String addTime(String type, String target, int unit)
	{
		String tdate[]=stringToken(target,"/");
		int year  = Integer.valueOf(tdate[0]).intValue();
		int month = Integer.valueOf(tdate[1]).intValue()-1;
		int day   = Integer.valueOf(tdate[2]).intValue();
		int hour  = Integer.valueOf(tdate[3]).intValue();
		int minute= Integer.valueOf(tdate[4]).intValue();
		int second = Integer.valueOf(tdate[5]).intValue();

		Calendar date =Calendar.getInstance();
  		date.set(year,month,day,hour,minute,second);
	        if (type.equals("Y"))
	        {
				date.add(Calendar.YEAR,unit);
	        }
	        else if (type.equals("M"))
	        {
				date.add(Calendar.MONTH,unit);
	        }
	        else if (type.equals("D"))
	        {
				date.add(Calendar.DATE,unit);
	        }
	        else if (type.equals("H"))
	        {
				date.add(Calendar.HOUR,unit);
	        }
	        else if (type.equals("MIN"))
	        {
				date.add(Calendar.MINUTE,unit);
	        }
	        else
	        {
				String edate="error";
				return edate;
	        }

		year=date.get(Calendar.YEAR);
	        month=date.get(Calendar.MONTH)+1;
	        day=date.get(Calendar.DATE);
	        hour=date.get(Calendar.HOUR_OF_DAY);
	        minute=date.get(Calendar.MINUTE);
	        second=date.get(Calendar.SECOND);
		String fdate=year+"/"+month+"/"+day+"/"+hour+"/"+minute+"/"+second;
		return fdate;
	}

	public static String[] stringToken(String str1,String str2)
	{
		boolean isR = false;
		boolean isC = false;
		int count1 = 0;
		int count2 = 0;
		int count3 = 0;
		int count4 = 0;
		String str3 = "";
		String str4 = "";
		Vector vect1 = new Vector();
		count2 = str2.length();
		while (true)
		{
			try
			{
				char ch1 = str1.charAt(count1);
				isC = false;
				if (ch1==str2.charAt(0))
				{
					isC = true;
					isR = true;
					count1 ++;
					count4 = count1;
					str4 = ""+ch1;
					for(count3=1;count3<count2;count3++)
					{
						ch1 = str1.charAt(count1);
						str4 += ch1;
						count1 ++;
						if (ch1!=str2.charAt(count3))
						{
							isR = false;
							break;
						}
					}
					if (isR)
					{
						str4 = "";
						vect1.addElement(str3);
						str3 = "";
						count1 --;
					}
					else
					{
						str3 += str4;
						count1 = count4;
					}
				}
				else
				{
					str3 += ch1;
				}
			}
			catch(StringIndexOutOfBoundsException e)
			{
				if (! isC)
				{
					vect1.addElement(str3);
				}
				str3 = "";
				break;
			}
			count1 ++;
		}
		String str5[] = new String[vect1.size()];
		count1 = 0;
		while (true)
		{
			try
			{
				str5[count1] = (String) vect1.elementAt(count1);
			}
			catch(ArrayIndexOutOfBoundsException e)
			{
				break;
			}
			count1 ++;
		}
		return str5;
	}

	//date
	/**
	取得日期Stirng
	exp:2001/05/01/12/23/55
	*/
	static String getDates(Calendar date){
	//	Calendar date = Calendar.getInstance();
	//	date = tdate;
	/*

		String tdate[]=stringToken(eventStart,"/");
		int year  = Integer.valueOf(tdate[0]).intValue();
		int month = Integer.valueOf(tdate[1]).intValue()-1;
		int day   = Integer.valueOf(tdate[2]).intValue();
		int hour  = Integer.valueOf(tdate[3]).intValue();//change to 0 for real
		int minute= Integer.valueOf(tdate[4]).intValue();;
		int second = Integer.valueOf(tdate[5]).intValue();;
  		date.set(year,month,day,hour,minute,second);
		*/
		StringBuffer now = new StringBuffer();
        now.append(date.get(Calendar.YEAR));
		int month = date.get(Calendar.MONTH)+1;
		if (month<10){
			now.append("/0"+month);
		}else{
			now.append("/"+month);
		}
        int day=date.get(Calendar.DATE);
        if (day<10){
			now.append("/0"+day);
		}else{
			now.append("/"+day);
		}
		int hour=date.get(Calendar.HOUR_OF_DAY);
        if (hour<10){
			now.append("/0"+hour);
		}else{
			now.append("/"+hour);
		}
		int minute=date.get(Calendar.MINUTE);
		if (minute<10){
			now.append("/0"+minute);
		}else{
			now.append("/"+minute);
		}
		int second=date.get(Calendar.SECOND);
		if (second<10){
			now.append("/0"+second);
		}else{
			now.append("/"+second);
		}
		return now.toString();
	}

}

