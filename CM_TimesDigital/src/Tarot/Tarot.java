/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package Tarot;

import java.sql.*;
import java.io.*;
import com.pocketnet.common.util.*;

public class Tarot extends Thread
{
    String mobile=null;
    String msg=null;

    public Tarot( String m,String s)
    {
      mobile=m;
      msg=s;
    }
    public void run()
    {
      tarotGo(mobile,msg);
    }


/*	public static void main(String[] args)
	{

		String mobile = args[0] ;
		String message= args[1];
		tarotGo(mobile,message);


	}
*/


	public  void tarotGo(String mobile,String message)  //Message is Command
	{
		System.out.println("Function tarotGo:"+mobile+"~"+message);
		//MQputException  mqPutException = new MQputException();
		//String gamecode=message.substring(0,2);
		String returnMessage = "";
		String step  = "";
		String value = "";
		String gamecode="TA";
		if (message.equals("G")){
			returnMessage = FETTools.charConvert(getNumber(mobile));
		}else{
			returnMessage = Tarot(mobile,message);
		}
		System.out.println("RETURN MSG: "+returnMessage);
        System.out.println("FYP Debug1");

		if (message.toUpperCase().equals("PLAY")){
			step = "PLAY";
		}else{
			step = message.substring(0,1);//2
			value = message.substring(1);//22
		}

		if (returnMessage.equals("err")){
			 //mqPutException.run(mobile, gamecode);
			 FETTools.commandException(mobile,"TA");
		}else{
            System.out.println("FYP come in smsOutLogFate function");
			FETTools.smsOutLogFate(mobile,returnMessage,gamecode);
			if(step.equals("4")) {
				FETTools.smsOutLogFate(mobile,FETTools.charConvert("马上回复G您就有机会得到Motorola V70"),gamecode);
			}
		}
	}
	public static String  Tarot(String mobile,String message)
	{
		System.out.println("Function Tarot:"+mobile+"~"+message+"~");
		String step = "" ;
		String value = "";
		if (message.toUpperCase().equals("PLAY")){
			step = "PLAY";
		}else{
			step = message.substring(0,1);//2
			value = message.substring(1);//22
		}

        System.out.println("step: "+ step + "value: "+ value);
		String str="";
		String Torot_Status="";
		if (step.toUpperCase().equals("PLAY"))
		{

                   str = FETTools.charConvert("欢迎来到塔罗占卜区!请选择占卜问题,1吉凶占卜,2爱情,3学业,4事业,5投资,回复请按1和问题代号");
		}
		else if (step.equals("1"))
		{
			String choice = value;
			Torot_Status = "TA"+choice;

			if(choice.equals("1")||choice.equals("2")||choice.equals("3")||choice.equals("4")||choice.equals("5"))
			{

				setTarotChoice(mobile,choice);
				str = FETTools.charConvert("请你在心中想好你要问的问题,然后凭直觉挑一张牌,请选择1~22号,回复请按2加上牌号");
			}
			else
			{
				str = "err";
			}


		}
		else if (step.equals("2"))
		{
			String cardNo = value;
			try
			{
				int i = 0 ;
				i = Integer.parseInt(cardNo);
				if (i>22 || i < 0  )
				{
					str = "err";
				}
				else
				{
					Torot_Status = "TA"+cardNo;
					setTarotCardNo(mobile,cardNo);
					str = FETTools.charConvert("你己经选好了!要开始开牌了,回复开牌请按31,重选请按32");
				}

			}
			catch(Exception e )
			{
				  str = "err";
			}


		}
		else if (step.equals("3"))
		{
			if (value.equals("1"))
			{
				String title = getTarotTitleResult(mobile);
				str = FETTools.charConvert("你选到的牌为:") + title + FETTools.charConvert(",回复观看结果请按41");
			}
			else if (value.equals("2"))
			{
				str = rechoice(mobile);
			}
			else
			{
				str = "err";
			}
		}
		else if(step.equals("4"))
		{
			str = getTarotResult(mobile);
		}else{
			str = "err";
		}

		return str;

	}

	public static String setTarotChoice(String mobile,String choice)
	{
		delTarotStatusTable(mobile);
		String step = "TA1";
		String SQLStatement = "INSERT INTO TAROT_STATUS(MEMBER_MOBILE,TAROT_STEP,TAROT_CHOICE,TAROT_CARDNO) VALUES ("+mobile+",'"+step+"',"+choice+",0)";
		System.out.println(SQLStatement);
        return FETConnectionPool.execut(SQLStatement);
	}

	public static String setTarotCardNo(String mobile,String cardNo)
	{
		String step = "TA2";
		String SQLStatement = "update TAROT_STATUS set TAROT_STEP='"+step+"',TAROT_CARDNO="+cardNo+"  where MEMBER_MOBILE="+mobile;
		return FETConnectionPool.execut(SQLStatement);
	}

	public static String getTarotTitleResult(String mobile)
	{

		String SQLStatement = "select A.PLAY_TITLE,A.PLAY_CONTENT from TAROT A,TAROT_STATUS B WHERE A.PLAY_CARDNO = B.TAROT_CARDNO AND A.PLAY_CHOICE = B.TAROT_CHOICE AND B.MEMBER_MOBILE ="+mobile;
		String data[][] = FETConnectionPool.query(SQLStatement,0);
		System.out.println("getTarotTitleResult="+data[0][0]);
		//return FETTools.DBCharConvert(data[0][0]);
		return FETTools.charConvert(data[0][0]);
	}
	public static String getTarotResult(String mobile)
	{
		String SQLStatement = "select A.PLAY_TITLE,A.PLAY_CONTENT from TAROT A,TAROT_STATUS B WHERE A.PLAY_CARDNO = B.TAROT_CARDNO AND A.PLAY_CHOICE = B.TAROT_CHOICE AND B.MEMBER_MOBILE ="+mobile;
		String data[][] = FETConnectionPool.query(SQLStatement,0);
		//System.out.println(data[0][0]);
		delTarotStatusTable(mobile);
		//return FETTools.DBCharConvert(data[0][1]);
		return FETTools.charConvert(data[0][1]);
	}
	public static String rechoice(String mobile)
	{
		delTarotStatusTable(mobile);
		return Tarot(mobile,"PLAY");
	}

	public static void delTarotStatusTable(String mobile)
	{
		String SQLStatement = "delete TAROT_STATUS where MEMBER_MOBILE ="+mobile;
		String data = FETConnectionPool.execut(SQLStatement);
	}
	/**
	取000~999随机数
	*/
	public static String getNumber(String phone_id){
		String number="";
		String sql = "";
		String time[] = TimeTools.getDate();
		String currenttime =time[0]+"/"+time[1]+"/"+time[2];
		int lot =(int)(Math.random()*1000)-1;
		if (lot<=0){
			lot=1;
		}else if ( lot==111 || lot == 222 || lot == 333 || lot == 444 || lot == 555 || lot == 666 || lot == 777 || lot == 888 || lot == 999){
			lot=lot-1;
		}
		if (lot<10){
			number="00"+lot;
		}else if (lot<100){
			number="0"+lot;
		}else{
			number=""+lot;
		}
		number=number+"哎呀~~差一点,继续请回复G";
		return number;
	}

}



 /*

 static void smsoutlog(String imgfile,String user_mobile){
		String sql ="SELECT MAX(SMSOUT_INDEX) FROM "+db_smsoutlog;
		String max[][] = PoolsRd3.query(sql,0);

		int maxnum = (Integer.parseInt(max[0][0]))+1;

		String time[] = SmsTools.getDate();
		String currenttime =time[0]+"/"+time[1]+"/"+time[2]+"/"+time[3]+"/"+time[4]+"/00";

		sql ="INSERT INTO smsoutlog VALUES("+maxnum+",'"+currenttime+"','0900123456','"+imgfile+"','"+user_mobile+"','Y')";
		String go = PoolsRd3.execut(sql);
	}



*/




