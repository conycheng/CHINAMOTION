/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package  Tarot;
import java.io.*;
import java.util.*;
import java.net.*;
import com.pocketnet.common.util.*;//output html

public class FETRegister{

	static String code[][] = getGameCode();



	/**
	member regist & nickname
	*/
	public static boolean register(String mobile,String gamecode,String content){
		System.out.println("Register check:"+mobile);
		boolean reg = false;//never register
		String sql;

		sql =  "SELECT MEMBER_SERIAL,MEMBER_ID,MEMBER_PW,MEMBER_MOBILE,MEMBER_DATE,MEMBER_NICK FROM MEMBER "+
			   "WHERE MEMBER_MOBILE='"+mobile+"'";
		String mb[][] = FETConnectionPool.query(sql,0);
		if(mb.length>=1){
			reg = true;
		}else{
			reg = inputNickName(mobile,gamecode,content);
		}
		//System.out.println("Register check:"+reg);
		return reg;
	}

	/**
	input  nickname
	*/
	static  boolean  inputNickName(String mobile,String gamecode,String content){
		System.out.println("");
		System.out.println("inputNickName:"+mobile+" inputContent:"+content);
		//String code[][] = getGameCode();
		String sql;
		content = content.toUpperCase();
		boolean reg = false; //no register success
		if(!gamecode.equals(code[0][0])){
			content= FETTools.charConvert("请输入昵称:"+code[0][0]+"加上昵称(限十个字内),例如:"+code[0][0]+"MARY");
			sendSms(mobile,content);
		}else if(content==null||content.length()<1){
			content= FETTools.charConvert("请输入昵称:"+code[0][0]+"加上昵称(限十个字内),例如:"+code[0][0]+"MARY");
			sendSms(mobile,content);
		}else if(content.length()>20){
			content= FETTools.charConvert("请输入昵称过长,请重新输入昵称:"+code[0][0]+"加上昵称(限十个字内)");
			sendSms(mobile,content);
		}else{
			System.out.println("while insert member:0");

			//exception "'"
			String str_content[] = stringToken(content,"'");
		  	if(str_content.length>1){
				content= FETTools.charConvert("昵称中请勿有符号',请重新输入昵称:"+code[0][0]+"加上昵称(限十个字内)");
				sendSms(mobile,content);
		  	}else{


				sql = "SELECT * FROM MEMBER WHERE MEMBER_NICK='"+content+"' ";
				String mb[][] = FETConnectionPool.query(sql,0);
				if(mb.length>0){//重复
					int count = 1;
					String new_nick;
					while(true){
						new_nick = content + count;
						sql = "SELECT * FROM MEMBER WHERE MEMBER_NICK='"+new_nick+"' ";
						String mb2[][] = FETConnectionPool.query(sql,0);
						if(mb2.length==0){
							break;
						}

						if(count>=10){
							count += 1;
						}else if(count>20){
							break;
						}else{
							count ++;
						}
						if(count>20){break;}
					}
					System.out.println("End while ..... suggest nick:"+new_nick);
					content = FETTools.charConvert(content+"已经有人使用,请改用其它昵称,ex:"+new_nick)
					        + FETTools.charConvert("请输入昵称:"+code[7][0]+"昵称(限十个字内),例如:"+code[0][0]+"MARY");
					sendSms(mobile,content);

				}else{//mb.length
					System.out.println("insert member:"+mobile+":"+content);
					sql = "INSERT INTO MEMBER(MEMBER_SERIAL,MEMBER_ID,MEMBER_MOBILE,MEMBER_DATE,MEMBER_NICK)"
				    	+ " VALUES("+getMemberSerial()+",'"+mobile+"','"+mobile+"','"+FETBean.beanDate()+"','"+content+"')";
					String aaa = FETConnectionPool.execut(sql);
					reg = true;
				}
		  	}
		}
		System.out.println("register89:"+content);
		return reg;
	}

	//send sms message to smscenter
	/**
	传送简讯....1
	*/
	static void sendSms(String mobile,String content){
		System.out.println("");
		//System.out.println("beanSend mobile="+mobile+" content="+content);
		System.out.println("FETRegister--Send mobile:"+mobile);
		int serials = FETBean.beanSmsOutSerials();
		System.out.println("smsoutlong="+serials);
		String sql;
		System.out.println(mobile + " content length="+content.length());
		sql = "INSERT INTO SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) "
		    +  "VALUES("+serials+",'"+FETBean.beanDate()+"','','"+mobile+"','"+content+"','0','0','"+code[7][0]+"')";
		String aaa = FETConnectionPool.execut(sql);
		System.out.println("57----End");
		//System.out.println(sql);
	}

	/**
	*/
	static String[][] getGameCode(){
		String sql;
		sql = "SELECT GAME_CODE,GAME_SERIAL FROM GAMECODE ORDER BY GAME_SERIAL";
		return FETConnectionPool.query(sql,0);
	}

	static int getMemberSerial(){
		System.out.println("MemberSerials");
		String sql;
        int bean_serial;

		//bean_serial
		sql = "SELECT MAX(MEMBER_SERIAL) AS ABC FROM MEMBER";
		String bean_serials[][] = FETConnectionPool.query(sql,0);
		System.out.println("beanSerials2="+bean_serials[0][0]);
		if (bean_serials[0][0].equals(" ")){
			bean_serial = 1;
		}else{
			bean_serial = Integer.parseInt(bean_serials[0][0])+1;
		}
		System.out.println("return beanSerials2="+bean_serial);
		return bean_serial;
	}

	public static String[] stringToken(String str1,String str2) {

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

		while (true) {

			try {

				char ch1 = str1.charAt(count1);

				isC = false;

				if (ch1==str2.charAt(0)) {

					isC = true;

					isR = true;

					count1 ++;

					count4 = count1;

					str4 = ""+ch1;

					for(count3=1;count3<count2;count3++) {

						ch1 = str1.charAt(count1);

						str4 += ch1;

						count1 ++;

						if (ch1!=str2.charAt(count3)) {

							isR = false;

							break;

						}

					}

					if (isR) {

						str4 = "";

						vect1.addElement(str3);

						str3 = "";

						count1 --;

					}

					else {

						str3 += str4;

						//count1 = count4;

						count1--;

					}

				}

				else {

					str3 += ch1;

				}

			}

			catch(StringIndexOutOfBoundsException e) {

				if (! isC) {

					vect1.addElement(str3);

				}

				str3 = "";

				break;

			}

			count1 ++;

		}

		String str5[] = new String[vect1.size()];

		count1 = 0;

		while (true) {

			try {

				str5[count1] = (String) vect1.elementAt(count1);

			}

			catch(ArrayIndexOutOfBoundsException e) {

				break;

			}

			count1 ++;

		}

		return str5;

	}

	/*
	static boolean checkMember(String mobile,String nick){
		return true;
	}
	*/

	/*
	 public static String cSql(String content) {



   String StCon[] = stringToken(content,"'");

   if (StCon.length>1) {

     int sc = 0;

     content = "";

     while (true){

       try{

         if (StCon.length!=(sc+1)){

           content += StCon[sc]+"''";

         }else{

           content += StCon[sc];

         }

       } catch (ArrayIndexOutOfBoundsException e) {
            break;
       }

       sc++;
     }

   }else{

     if (content.indexOf("'")>=0)

     {

	   content += "'";

     }

   }

   return content;

 }

	*/

}

