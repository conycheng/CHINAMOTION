/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package Mazu;

import java.sql.*;
import java.io.*;

public class Mazu extends Thread
{
  String mobile=null;
  String msg=null;
  public Mazu( String m,String s)
  {
    mobile=m;
    msg=s;
  }
  public void run()
  {
    MAlot(mobile,msg);
  }

/*
	public static void main(String[] args)
	{
		//int a[] = new int[]{2,3,4} ;
		//System.out.println("Hello World!");
		//System.out.println("a[0]="+a[0]);
		//System.out.println(lot(args[0],args[1]));
		String mobile = args[0];
		String message = args[1];


		BufferedReader input = new BufferedReader( new InputStreamReader(System.in));
		String requestStr = "";
		while (true)
		{

		    try{
				requestStr = input.readLine();
				if (requestStr.equals("stop"))
				{

					break;
				}
				else
				{
					message = requestStr;
					//System.out.println(lot(requestStr,""+(int)(Math.random()*100)%60));
					Mazu m=new Mazu(mobile,message);
                                        m.MAlot(mobile,message);
					//String returnMessage = lotData(mobile,message);
					//System.out.println(returnMessage);
					//FETTools.smsOutLog(mobile,returnMessage,message.substring(0,2));
				}

			}catch(IOException e)  {
				System.out.println("err ="+e);
			}
		}
	}

*/
    public  void MAlot(String mobile,String message)
	{

		//MQputException  mqPutException = new MQputException();
		String gamecode = "MA";
		String returnMessage = MAlotData(mobile,message);
		System.out.println(returnMessage);

		if (returnMessage.equals("err")){

			 FETTools.commandException(mobile,gamecode);
                         FETTools.smsOutLog(mobile,"输入指令有误,请输入正确指令!",gamecode);
		}else{
			FETTools.smsOutLog(mobile,returnMessage,gamecode);
		}
	}

	public static String  MAlotData(String mobile,String message)
	{

		String step  = "";
		String value = "";
		if (message.toUpperCase().equals("PLAY")){
			step = "PLAY";
		}else{
			step = message.substring(0,1);
			value = message.substring(1);
		}


		System.out.println("value="+value +"step="+step);
		String str ="";

		if(step.equals("PLAY"))
		{
			setLotMAType(mobile,"matzu");
			str = FETTools.charConvert("选择欲问事由,1事业,2婚姻,3财运,回复请按2加上问题的代号");
		}
		else if (step.equals("2"))
		{
			str = FETTools.charConvert("心诚则灵.,请向神明说明求签事由,开始抽签.回复请按3");
		}
		else if (step.equals("3"))
		{
			str = matzuResult(mobile,step);
		}
		else if (step.equals("4"))
		{
			str = matzuConfirm(mobile,step);
		}
		else if (step.equals("5"))
		{
			str= getMatzuAnalysis(mobile,step);
		}
		else
		{
			str="err";
		}

		return str;
	}


	public static void setLotMAType(String mobile ,String type)
	{
		delLotMAStatusTable(mobile);
		String step = "MA";
		if (type.equals("matzu"))
		{
			step = "MA";
		}

		String SQLStatement = "insert into LOT_STATUS(MEMBER_MOBILE,LOT_STEP,LOT_TYPE,LOT_SERIAL,LOT_CONFIRM) VALUES ("+mobile+",'"+step+"','"+type+"',0,0)";
		System.out.println(FETConnectionPool.execut(SQLStatement));
	}


	public static String matzuResult(String mobile,String step){

		int lot =(int)(Math.random()*60);
		String SQLStatement = "update LOT_STATUS set LOT_STEP='"+step+"',LOT_SERIAL="+lot+"  where MEMBER_MOBILE="+mobile;

		FETConnectionPool.execut(SQLStatement);
		String str =FETTools.charConvert("你抽到第")+ lot +FETTools.charConvert("首签,请向神明请示此签号是否为神明之指示,开始掷杯,回复请按4");
		return str ;


	}
	public static String matzuConfirm(String mobile,String step){

		String SQLStatement = "";
                double r = Math.random();
		int num =(int)(r*100)%2;
                System.out.println("r="+r+" " + r *100 + " " + (int)(r * 100)%2);
                System.out.println("Rand Num: " + num);
                num = 1;//Modify by fyp 030415
		if (num==1)	{
			SQLStatement = "update LOT_STATUS set LOT_STEP='"+step+"',LOT_CONFIRM="+ num +"  where MEMBER_MOBILE="+mobile;
			FETConnectionPool.execut(SQLStatement);
			return FETTools.charConvert("圣杯,回复请按5") ;
		}

		SQLStatement = "update LOT_STATUS set LOT_STEP='"+step+"',LOT_CONFIRM="+ num +"  where MEMBER_MOBILE="+mobile;
		FETConnectionPool.execut(SQLStatement);

		return FETTools.charConvert("笑杯,回复请按5");

	}

	public static String getMatzuAnalysis (String mobile,String step){

		System.out.println("Matzu123456");
		String 	lotTitle    =FETTools.charConvert("签首:");
		String 	lotContent  =FETTools.charConvert("签文:");
		String 	lotAnalysis =FETTools.charConvert("解曰:");
		String allLotAnalysis = "";

		String SQLStatement = "select LOT_CONFIRM,LOT_TYPE,LOT_SERIAL from LOT_STATUS where MEMBER_MOBILE ="+mobile;
		System.out.println(SQLStatement);
                String statusData[][] = FETConnectionPool.query(SQLStatement,0);
                System.out.println("GetData: "+statusData.length);
		if (statusData[0][0].equals("1")) //圣杯
		{
			//String data[][] = FETPoolsRd3.query("select MATZU_CONTENT from MATZU where MATZU_INDEX ="+index,0);
			String data[][] = FETConnectionPool.query("select MATZU_CONTENT from MATZU where MATZU_INDEX ="+statusData[0][2],0);
			delLotMAStatusTable(mobile);
			try{

				allLotAnalysis =
						lotContent + FETTools.DBCharConvert(data[0][0]) ;

			}catch(ArrayIndexOutOfBoundsException e ){
				System.out.println("from method 'getMatzuAnalysis()'==>" + e );
			}
		}
		else
		{
			return MAlotData(mobile,"2");
		}
			return allLotAnalysis;
	}
	public static void delLotMAStatusTable(String mobile)
	{
		String SQLStatement = "delete LOT_STATUS where MEMBER_MOBILE ="+mobile;
		String data = FETConnectionPool.execut(SQLStatement);
	}


}

