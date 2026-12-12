/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package Ghost;

import com.pocketnet.common.util.*;
import java.util.*;
import java.lang.*;
import java.io.*;
public class FetGhostTools{

//*************************************************************************************
	public static boolean isMember(String mobile){

		boolean ch = true;
		String sql="";
		sql ="SELECT MB_SERIAL FROM GHOST WHERE MB_MOBILE='"+mobile+"'";
		String mobi[][] = FETConnectionPool.query(sql,0);
		if (mobi.length==0)
			ch = false;
		else
			ch = true;

		return ch;
	}
//*************************************************************************************
	public static void sendText(String mobile,String text,String gameCode,String command){
		String sql="";
		String go="";
		String time[] = TimeTools.getDate();
		String currentTime =time[0]+"/"+time[1]+"/"+time[2]+"/"+time[4]+"/"+time[5]+"/00";
		sql = "UPDATE GHOST SET GHOST_ACTION='"+command+"',GHOST_DATE='"+currentTime+"' WHERE MB_MOBILE='"+mobile+"'";
		go = FETConnectionPool.execut(sql);

		sql = "SELECT ENEMY_MOBILE FROM GHOST WHERE MB_MOBILE='"+mobile+"'";
		String enemy[][]=FETConnectionPool.query(sql,0);
		if (enemy.length>0){
			FETTools.smsOutLog(enemy[0][0],text,gameCode);
		}
	}
//*************************************************************************************
	public static void insertMember(String mobile){

		String sql ="SELECT MAX(MB_SERIAL) FROM GHOST";
		String max[][] = FETConnectionPool.query(sql,0);
		int maxnum = 0;

		if (max[0][0].equals(" ")){
			maxnum = 1;
		}else{
			maxnum = (Integer.parseInt(max[0][0]))+1;
		}

		String time[] = TimeTools.getDate();
		String currentTime =time[0]+"/"+time[1]+"/"+time[2]+"/"+time[4]+"/"+time[5]+"/00";

		sql ="INSERT INTO GHOST(MB_SERIAL,MB_MOBILE,ENEMY_MOBILE,GHOST_PHASE,GHOST_ACTION,GHOST_ROLE,GHOST_DATE,GHOST_END,GHOST_OPEN,GHOST_STATUS) VALUES "+
							 " ("+maxnum+",'"+mobile+"','111111111',0,'GH',1,'"+currentTime+"','N','Y','N')";

		String go = FETConnectionPool.execut(sql);

	}
//*************************************************************************************
		public static String to88591(String s)
    {
                  return s;
//        try
//        {
//            String s1 = "";
//            s1 = new String(s.getBytes(), "8859_1");
//            return s1;
//        }
//        catch(UnsupportedEncodingException _ex)
//        {
//            return "";
//        }
    }
//*************************************************************************************
	public static String getLastRole(String mobile){

		String role ="";
		String sql="";
		sql ="SELECT GHOST_ROLE FROM GHOST WHERE MB_MOBILE='"+mobile+"'";
		String type[][] = FETConnectionPool.query(sql,0);
		if (type.length>0){

			if(type[0][0].equals("1"))
				role ="女鬼茜茜";
			else if (type[0][0].equals("2"))
				role ="书生小臣";
			else
				role ="道士";
		}
		return role;
	}

//*************************************************************************************
	public static int getRoleCode(String mobile){

		int role =0;
		String sql="";
		sql ="SELECT GHOST_ROLE FROM GHOST WHERE MB_MOBILE='"+mobile+"'";
		String type[][] = FETConnectionPool.query(sql,0);

		if (type.length>0){
			if(type[0][0].equals("1"))
				role =1;
			else if (type[0][0].equals("2"))
				role =2;
			else
				role =3;
		}
		return role;
	}

//*************************************************************************************
	public static boolean checkCommand(String command){

		boolean isRight=false;
		//File f=new File("/usr/home/kai/GHOST/ghost.txt");
//                File f = new File("F:/mlogic/src/Ghost/ghost.txt");
                File f = new File("ghost.txt");
		String line="";
		String aa[]=null;
		String getData[][]=null;
		FileInputStream fin = null;
		BufferedReader reader = null ;
		String cmd="";
		int index = 0;
		System.out.println("Start CHECK COMMAND");
		System.out.println("Sended COMMAND is "+command);
		try
		{

		if (f.exists())
			{
			fin = new FileInputStream(f);
			reader = new BufferedReader(new InputStreamReader(fin));
				while (reader.ready())
				{
					line = reader.readLine();
					aa = stringToken(line,":");
					if( command.equals(aa[1].trim()) )
					{
						isRight=true;
						System.out.println("TURN RIGHT!");
					}
				}
			}
		else{
		System.out.println("No File!");
		}
		}
		catch (Exception e)
		{
		}
		return isRight;
	}

//*************************************************************************************
	public static String searchPlayer(int enemyRole,String mobile){
		//System.out.println("searchPlayer--enemyRole="+enemyRole);

		String enemyMobile="";
		String sql="";
		String go="";
		sql ="SELECT MB_MOBILE FROM GHOST WHERE GHOST_ROLE="+enemyRole+" AND GHOST_STATUS='N' ORDER BY MB_SERIAL DESC";
		String type[][] = FETConnectionPool.query(sql,0);
		if (type.length>0){
			enemyMobile = type[0][0];
			sql ="UPDATE GHOST SET ENEMY_MOBILE='"+enemyMobile+"' WHERE MB_MOBILE='"+mobile+"'";
			go = FETConnectionPool.execut(sql);
			sql ="UPDATE GHOST SET ENEMY_MOBILE='"+mobile+"' WHERE MB_MOBILE='"+enemyMobile+"'";
			go = FETConnectionPool.execut(sql);
		}else{
			enemyMobile ="0";
		}
		//System.out.println("searchPlayer--enemyMobile="+enemyMobile);
		return enemyMobile;
	}

//*************************************************************************************
	public static String getCmd(int cmdid){
		//System.out.println("searchPlayer--enemyRole="+enemyRole);

		//File f=new File("/usr/home/kai/GHOST/ghost.txt");
                //File f = new File("F:/mlogic/src/Ghost/ghost.txt");
                File f = new File("ghost.txt");


		String line="";

		String aa[]=null;
		String getData[][]=null;
		FileInputStream fin = null;
		BufferedReader reader = null ;
		String cmd="";
		int index = 0;

		try
		{

		if (f.exists()){
			fin = new FileInputStream(f);
			reader = new BufferedReader(new InputStreamReader(fin));
			while (reader.ready())
			{
				line = reader.readLine();
				aa = stringToken(line,":");
				if( (cmdid+"").equals(aa[0].trim()) )
				{
					cmd=aa[1];
				}
			}
			}else{
				System.out.println("No File");
			}
		}
		catch (Exception e)
		{
		}
		return cmd;
	}

//*************************************************************************************
	public static String searchLastPlayer(int enemyRole,String mobile){
		String lastEnemyMobile="";
		String sql="";
		String go="";
		sql ="SELECT LASTENEMY_MOBILE FROM GHOST WHERE MB_MOBILE='"+mobile+"' AND GHOST_STATUS='N'";
		String type[][] = FETConnectionPool.query(sql,0);

		if (type.length>0){
			lastEnemyMobile = type[0][0];
			sql ="UPDATE GHOST SET ENEMY_MOBILE='"+lastEnemyMobile+"' WHERE MB_MOBILE='"+mobile+"'";
			go = FETConnectionPool.execut(sql);
			sql ="UPDATE GHOST SET ENEMY_MOBILE='"+mobile+"' WHERE MB_MOBILE='"+lastEnemyMobile+"'";
			go = FETConnectionPool.execut(sql);
		}else{
			lastEnemyMobile ="0";
		}
		return lastEnemyMobile;
	}

//*************************************************************************************
	public static void enemyMatchAction(String mobile,String enemyMobile,String gameCode,String sql){
		String go="";
		String message="";
		go=FETConnectionPool.execut(sql);

		message ="玩家向您挑战同意请按GHYES,不同意请按GHNO";
		FETTools.smsOutLog(enemyMobile,message,gameCode);
		//System.out.println("enemyMatchAction--message="+message);
	}

//*************************************************************************************
	public static boolean checkOnline(String enemyMobile){
		boolean isOnline=false;

		String sql ="SELECT GHOST_DATE FROM GHOST WHERE MB_MOBILE='"+enemyMobile+"'";
		String date[][] = FETConnectionPool.query(sql,0);

		String compareTime = getCompareDate(-20);

		if (date.length>0){
			isOnline = checkNowTime(date[0][0],compareTime);
		}
		return isOnline;

	}
//*************************************************************************************
	public static String getCompareDate(int time){
  		Calendar date =Calendar.getInstance();
		String[] s = new String[6];
        date.add(Calendar.MINUTE,time);

		int year=date.get(Calendar.YEAR);
        int month=date.get(Calendar.MONTH)+1;
        int day=date.get(Calendar.DATE);
        int hour=date.get(Calendar.HOUR_OF_DAY);
        int minute=date.get(Calendar.MINUTE);
        int second=date.get(Calendar.SECOND);

		s[0] = Integer.toString(year);
		s[1] = Integer.toString(month);
		s[2] = Integer.toString(day);
		s[3] = Integer.toString(hour);
		s[4] = Integer.toString(minute);
		s[5] = Integer.toString(second);

		if (s[1].length()==1){
		    s[1] = "0" + s[1];
		}
		if (s[2].length()==1){
		    s[2] = "0" + s[2];
		}
		if (s[3].length()==1){
		    s[3] = "0" + s[3];
		}
		if (s[4].length()==1){
		    s[4] = "0" + s[4];
		}
		if (s[5].length()==1){
		    s[5] = "0" + s[5];
		}
        String ss = s[0]+"/"+s[1]+"/"+s[2]+"/"+s[3]+"/"+s[4]+"/"+s[5];
		return ss ;
	}
//*************************************************************************************
	/**
	  和目前时间比对.
	  String adddate[]=checkNowTime("2000/10/10/12/10/10").
	  @param before_date 年/月/日/时/分/秒 例:2000/10/10/12/10/00.
	  @return
	   return  true OR false <br>
	        如果输入的时间在系统时间之后则回传true
	*/
	public static boolean checkNowTime(String before_date,String after_date){
		String date1[]=stringToken(before_date,"/");
	   	String date2[]=stringToken(after_date,"/");
		int b_y =Integer.valueOf(date1[0]).intValue();
		int b_m =Integer.valueOf(date1[1]).intValue()-1;
		int b_d =Integer.valueOf(date1[2]).intValue();
		int b_h =Integer.valueOf(date1[3]).intValue();
		int b_mm=Integer.valueOf(date1[4]).intValue();
		int b_s =Integer.valueOf(date1[5]).intValue();

		int a_y =Integer.valueOf(date2[0]).intValue();
		int a_m =Integer.valueOf(date2[1]).intValue()-1;
		int a_d =Integer.valueOf(date2[2]).intValue();
		int a_h =Integer.valueOf(date2[3]).intValue();
		int a_mm=Integer.valueOf(date2[4]).intValue();
		int a_s =Integer.valueOf(date2[5]).intValue();
		Calendar b_date  =Calendar.getInstance();
		Calendar a_date=Calendar.getInstance();
		boolean bool=false;
		b_date.set(b_y,b_m,b_d,b_h,b_mm,b_s);
		a_date.set(a_y,a_m,a_d,a_h,a_mm,a_s);
		if (b_date.after(a_date)){
			bool=true;
		}else{
			bool=false;
		}
        return bool;
	}
//*************************************************************************************
/**
		Objective of the function: To distinguish/identify/separate the string(str1) by str2.
		Ex:
			String[] a=StringToken("2000/10/9","/");.

		@param str1 String
		@param Str2	String

		@return
		return	a[0]=2000; a[1]=10; a[2]=9 ;
*/
    public static String[] stringToken(String str1,String str2){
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
		while (true){
			try{
				char ch1 = str1.charAt(count1);
				isC = false;
				if (ch1==str2.charAt(0)){
					isC = true;
					isR = true;
					count1 ++;
					count4 = count1;
					str4 = ""+ch1;
					for(count3=1;count3<count2;count3++){
						ch1 = str1.charAt(count1);
						str4 += ch1;
						count1 ++;
						if (ch1!=str2.charAt(count3)){
							isR = false;
							break;
						}
					}
					if (isR){
						str4 = "";
						vect1.addElement(str3);
						str3 = "";
						count1 --;
					}else{
						str3 += str4;
						count1 = count4;
					}
				}else{
					str3 += ch1;
				}
			}catch(StringIndexOutOfBoundsException e){
				if (! isC){
					vect1.addElement(str3);
				}
				str3 = "";
				break;
			}
			count1 ++;
		}
		String str5[] = new String[vect1.size()];
		count1 = 0;
		while (true){
			try{
				str5[count1] = (String) vect1.elementAt(count1);
			}catch(ArrayIndexOutOfBoundsException e){
				break;
			}
			count1 ++;
		}
		return str5;
	}
//*************************************************************************************
}

