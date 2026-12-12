/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package Tarot;

import com.pocketnet.common.util.*;
import bjysd.*;
import java.sql.*;

/**
* FETTools 。
*
* @author  Ken Lin
* @version 1.00
*
*/
class FETTools
{

   /**
	*
	* 字符串编码转换(数据库读出的字符串).
	*
	* @param  str 要转换的字符串.
	*
	* @return 回传可以在PDA show 中文的码.
	*
	*/
	public static String DBCharConvert(String str){
           try
           {

             System.out.println("org="+str);
             return str;
           }catch(Exception e){return null;}
	}


	/**
	*
	* 字符串编码转换.
	*
	* @param  str 要转换的字符串.
	*
	* @return 回传可以在PDA show 中文的码.
	*
	*/
	public static String charConvert(String str){
         try
          {
           return str;
          // return new String(str.getBytes("GB2312") ,"ISO8859-1");
          }catch(Exception e){return null;}
	}

	/**
	*
	* 发送讯息.
	*
	* @mobile   user 手机.
	* @message  内容.
	* @gameCode 游戏代码
	*
	*
	*/
	static void smsOutLog(String mobile,String message,String gameCode)
        {
                new MT(mobile,message,"ZB").start();
		String sql ="SELECT MAX(SMSOUT_SERIAL) FROM SMSOUTLOG";
		String max[][] = FETConnectionPool.query(sql,0);
		int maxnum = 0;
		if (max[0][0].equals(" ")){
			maxnum = 1;
		}else{
			maxnum = (Integer.parseInt(max[0][0]))+1;
		}

		String time[] = TimeTools.getDate();
		String currenttime =time[0]+"/"+time[1]+"/"+time[2]+"/"+time[4]+"/"+time[5]+"/"+time[6];

		sql ="insert into SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) VALUES "+
								 " ("+maxnum+",'"+currenttime+"','','"+mobile+"','"+message+"','0','0','"+gameCode+"')";
		String go = FETConnectionPool.execut(sql);
		System.out.println("go :"+go);
	}

	static void smsOutLogPic(String mobile,String message,String gameCode, String file){
		String sql ="SELECT MAX(SMSOUT_SERIAL) FROM SMSOUTLOG";
		String max[][] = FETConnectionPool.query(sql,0);
		int maxnum = 0;
		if (max[0][0].equals(" ")){
			maxnum = 1;
		}else{
			maxnum = (Integer.parseInt(max[0][0]))+1;
		}

		String time[] = TimeTools.getDate();
		String currenttime =time[0]+"/"+time[1]+"/"+time[2]+"/"+time[4]+"/"+time[5]+"/"+time[6];

		sql ="insert into SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) VALUES "+
								 " ("+maxnum+",'"+currenttime+"','','"+mobile+"','"+message+"','0','"+file+"','"+gameCode+"')";
		String go = FETConnectionPool.execut(sql);
	}
	/**
	*
	* 发送讯息.
	*
	* @mobile   user 手机.
	* @message  内容.
	* @gameCode 游戏代码
	*
	*
	*/
	static void smsOutLogFate(String mobile,String message,String gameCode)
        {

        new MT(mobile,message,"ZB").start();

        String sql ="SELECT MAX(SMSOUT_SERIAL) FROM SMSOUTLOG_FATE";
        String max[][] = FETConnectionPool.query(sql,1);
        //String max[][] = FYPConPool.query(sql,0);
        System.out.println("FYP Query DB Over");
		int maxnum = 0;
        if (max.length > 0 ){
            if (max[0][0].equals(" ")){
                maxnum = 1;
            }else{
                maxnum = (Integer.parseInt(max[0][0]))+1;
            }
        }else{
            maxnum = 1;
        }

		String time[] = TimeTools.getDate();
		String currenttime =time[0]+"/"+time[1]+"/"+time[2]+"/"+time[4]+"/"+time[5]+"/"+time[6];

		sql ="insert into SMSOUTLOG_FATE(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) VALUES "+
								 " ("+maxnum+",'"+currenttime+"','','"+mobile+"','"+message+"','0','0','"+gameCode+"')";
		String go = FETConnectionPool.execut(sql);
	}

	static void smsOutLogPicFate(String mobile,String message,String gameCode, String file){
		String sql ="SELECT MAX(SMSOUT_SERIAL) FROM SMSOUTLOG_FATE";
		String max[][] = FETConnectionPool.query(sql,0);
		int maxnum = 0;
		if (max[0][0].equals(" ")){
			maxnum = 1;
		}else{
			maxnum = (Integer.parseInt(max[0][0]))+1;
		}

		String time[] = TimeTools.getDate();
		String currenttime =time[0]+"/"+time[1]+"/"+time[2]+"/"+time[4]+"/"+time[5]+"/"+time[6];

		sql ="insert into SMSOUTLOG_FATE(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) VALUES "+
								 " ("+maxnum+",'"+currenttime+"','','"+mobile+"','"+message+"','0','"+file+"','"+gameCode+"')";
		String go = FETConnectionPool.execut(sql);
	}

	public static void commandException(String mobile,String gameCode){
		String message ;
		String code[][] = FETRegister.getGameCode();

		if (gameCode.equals(code[7][0].toUpperCase()))
		{
			message =  FETTools.charConvert("欢迎进入口袋游戏,开始游戏,请回复游戏代码,国王企鹅"+code[8][0]+"限Nokia手机,小豆子"+code[5][0]+",观音灵签"+code[6][0]+",妈祖灵签"+code[2][0]+",塔罗牌"+code[1][0]+",靓女幽魂"+code[4][0]+"");
			smsOutLog(mobile,message,code[7][0]);
		}else{
			message = FETTools.charConvert("输入错误或输入字数过多，请从上一通简讯回复正确的游戏代码");
			smsOutLog(mobile,message,gameCode);
		}

	}

	public static String getGameCodeSql(String socketId){
		String sql="";
		if(socketId.equals("19202")){
			sql = "SELECT SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER "
			    + ",SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE "
			    + " FROM SMSOUTLOG WHERE SMSOUT_STATUS='0' AND GAME_CODE='BN'";
		}else if(socketId.equals("19203")){
			sql = "SELECT SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER "
			    + ",SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE "
			    + " FROM SMSOUTLOG WHERE SMSOUT_STATUS='0' AND GAME_CODE='GH'";
		}
		return sql;
	}

}

