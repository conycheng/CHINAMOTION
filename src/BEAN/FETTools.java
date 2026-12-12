/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package BEAN;

import bjysd.*;
import com.pocketnet.common.util.*;

/**
* FETTools 。
*
* @author  Ken Lin
* @version 1.00
*
*/
public class FETTools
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
//        return str;
//		return CharEncodeTools.to88591(str);
//        String rtn = "";
       try{
           return str;
          // rtn =  new String(str.getBytes("ISO8859-1"),"GB2312");
//             rtn = str;
           //System.out.println("before convert "+str+" after convert "+rtn);

       }catch(Exception e){
           e.printStackTrace();
           return null;
       }

//        return EncodeConvert.to88591(str);


        //        return CharEncodeTools.to88591(str);
		//return str;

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
//		return CharEncodeTools.to88591(str);
//        return EncodeConvert.to88591(str);
        /*String rtn = "";
        try{
            byte [] t = str.getBytes("GB2312");
            rtn =  new String(t ,"ISO8859-1");
            return rtn;
        }catch(Exception e){
            e.printStackTrace();
            return null;
        }
//        System.out.println("1222222222222111111111111111");
//       System.out.println("before convert "+str+" after convert "+rtn);

//        String rtn = "";
//       try{
//           rtn =  new String(str.getBytes("ISO-8859-1"),"GBK");
//           rtn =  new String(str.getBytes("GBK"),"ISO8859_1");

//
//       }catch(Exception e){
//           e.printStackTrace();
//       }
*/
       return str;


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
	static void smsOutLog(String mobile,String message,String gameCode){
        //smg
        new MT(mobile,message,"20017003").start();
		//local db
        String sql ="SELECT MAX(SMSOUT_SERIAL) FROM SMSOUTLOG";
		String max[][] = FETConnectionPool.query(sql,0);
		int maxnum = 0;
        //add by fyp 2003-4-3
        if(max.length > 0){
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

		sql ="insert into SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) VALUES "+
								 " ("+maxnum+",'"+currenttime+"','','"+mobile+"','"+message+"','0','0','"+gameCode+"')";
		String go = FETConnectionPool.execut(sql);
	}

	static void smsOutLogPic(String mobile,String message,String gameCode, String file){
        new MT(mobile,message,"20017003").start();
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

	public static void commandException(String mobile,String gameCode){
		String message ;
        System.out.println("gameCode:"+gameCode);
		String code[][] = FETRegister.getGameCode();

        System.out.println("Register getGamecode: "+code[5][0]+"/"+code[0][1]+"/"+code[1][0]+"/"+code[2][0] );

		if (gameCode.equals(code[7][0].toUpperCase()))
        //if (gameCode.equals("BN"))
		{
			//message =  FETTools.charConvert("欢迎进入口袋游戏,开始游戏,请回复游戏代码,国王企鹅"+code[8][0]+"限Nokia手机,小豆子"+code[5][0]+",观音灵签"+code[6][0]+",妈祖灵签"+code[2][0]+",塔罗牌"+code[1][0]+",靓女幽魂"+code[4][0]+"");
            message =  FETTools.charConvert("欢迎进入口袋游戏,开始游戏,请回复游戏代码,国王企鹅,限Nokia手机,小豆子,观音灵签,妈祖灵签,塔罗牌,靓女幽魂");
			//smsOutLog(mobile,message,code[7][0]);
            smsOutLog(mobile,message,"BN");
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

