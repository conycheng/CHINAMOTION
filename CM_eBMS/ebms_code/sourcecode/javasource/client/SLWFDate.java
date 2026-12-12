/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;
/**
 * Function：      	公共页面上添加、删除、修改、查询等按钮处理数据时的共用模块
 * Parameter:         无
 * Origina Author:   刘文锋
 * Origina Date:       2001/3/19
 * Update Author:	刘文锋
 * Update Date:		2001/4/2
 * Return Value：   无
 * Remark：				无
 **/

import client.cm.ebms.cmc.share.*;
import client.cm.*;

import java.util.*;
import java.net.*;
import java.io.*;
import java.lang.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.JspWriter;

public class SLWFDate extends CMCFraObj implements Serializable {
	public Calendar sb_Calendar;
	public Date sb_Date;
	
	public SLWFDate() {
		java.text.SimpleDateFormat formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
    String server_date = formater.format(new java.util.Date());

		sb_Calendar = Calendar.getInstance();
		sb_Date = new java.util.Date();
	}	
	public String getStrSysDate() {
		java.text.SimpleDateFormat formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
    String server_date = formater.format(new java.util.Date());		
    return (server_date);
		//sb_Date = new java.util.Date();
		//return (CM_DatetoString(sb_Date, 9));	   
	}	
	public String getStrAfterOneYear() {
		sb_Calendar = Calendar.getInstance();
		sb_Calendar.add(sb_Calendar.YEAR, 1);
		return (CM_DatetoString(sb_Calendar.getTime(), 9));	   
	}		
 	public String CM_DatetoString(Date dateValue,int flag)
	{
		dateValue= new java.util.Date(dateValue.getTime());
		String str = "", S_Date = "";
		String S_Year, S_Month, S_Day, S_Hour, S_Minute, S_Second;
		S_Date = dateValue.toGMTString();
		int epos;
		epos = S_Date.indexOf(' ');
		S_Day = S_Date.substring(0, epos);
		if(S_Day.length()<2)
		{
			S_Day = "0" + S_Day;
		}
		S_Date = S_Date.substring(epos+1, S_Date.length());
		epos = S_Date.indexOf(' ');
		S_Month = S_Date.substring(0, epos);
		S_Date = S_Date.substring(epos+1, S_Date.length());
		epos = S_Date.indexOf(' ');
		S_Year = S_Date.substring(0, epos);
		S_Date = S_Date.substring(epos+1, S_Date.length());
		epos = S_Date.indexOf(' ');
		S_Hour = S_Date.substring(0, 2);
		S_Minute	= S_Date.substring(3, 5);
		S_Second	= S_Date.substring(6, 8);
		if(S_Month.toLowerCase().equals("jan"))	 {S_Month = "01";}
		else if(S_Month.toLowerCase().equals("feb")){S_Month = "02";}
		else if(S_Month.toLowerCase().equals("mar")){S_Month = "03";}
		else if(S_Month.toLowerCase().equals("apr")){S_Month = "04";}
		else if(S_Month.toLowerCase().equals("may")){S_Month = "05";}
		else if(S_Month.toLowerCase().equals("jun")){S_Month = "06";}
		else if(S_Month.toLowerCase().equals("jul")){S_Month = "07";}
		else if(S_Month.toLowerCase().equals("aug")){S_Month = "08";}
		else if(S_Month.toLowerCase().equals("sep")){S_Month = "09";}
		else if(S_Month.toLowerCase().equals("oct")){S_Month = "10";}
		else if(S_Month.toLowerCase().equals("nov")){S_Month = "11";}
		else if(S_Month.toLowerCase().equals("dec")){S_Month = "12";}
		switch(flag)
		{
			case 0:
				str = S_Year + "-" + S_Month + "-" + S_Day + " " + S_Hour + ":" + S_Minute + ":" + S_Second;
				break;
			case 1:
				str = S_Year;
				break;
			case 2:
				str = S_Month;
				break;
			case 3:
				str = S_Day;
				break;
			case 4:
				str = S_Hour;
				break;
			case 5:
				str = S_Minute;
				break;
			case 6:
				str = S_Second;
				break;
			case 7:
				str = S_Year + S_Month + S_Day + S_Hour + S_Minute + S_Second;
				break;
			case 8:
				str = S_Year + S_Month + S_Day;
				break;
			case 9:
				str = S_Year + "-" + S_Month + "-" + S_Day;
				break;
			case 10:
				str = S_Hour + S_Minute + S_Second;
				break;
			case 11:
				str = S_Hour + ":" + S_Minute + ":" + S_Second;
				break;
			case 12:
				str = S_Year.substring(2) + "." + S_Month + "." + S_Day + "/" + S_Hour + ":" + S_Minute + ":" + S_Second;
				break;
			default:
				str = S_Year + "-" + S_Month + "-" + S_Day + " " + S_Hour + ":" + S_Minute + ":" + S_Second;
		}
		return str;
	}  
}