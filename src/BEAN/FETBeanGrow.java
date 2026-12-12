/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package BEAN;


import java.io.*;
import java.util.*;
import java.net.*;
import com.pocketnet.common.util.*;//output html

public class FETBeanGrow{

	/**
	长大考验
	*/
	static void beanGrow(String mobile,String direct){
		System.out.println("benaGrow="+mobile);
		String sql;
		String subject,option1,option2,option3,option4;
		int test_serial;

		                   //0             1           2          3           4           5
		sql = "SELECT BUFFER_SERIAL,BUFFER_DATE,BUFFER_DIE,MEMBER_MOBILE,TEST_SERIAL,TEST_ANSWER "
			+ " FROM BEANTESTBUF WHERE MEMBER_MOBILE='"+mobile+"' AND BUFFER_DIE = '0'";
		String buf[][] = FETConnectionPool.query(sql,0);

		System.out.println("Test_buffer:"+buf.length);

		if (buf.length>=1){
			//****有未答题****
			test_serial = Integer.parseInt(buf[0][4]);

		}else{
			//****出题****
			sql = "SELECT MAX(TEST_SERIAL) FROM BEANTEST";
			String test_serials[][] = FETConnectionPool.query(sql,0);
			int number =  Integer.parseInt(test_serials[0][0]);
			int count=0;
			while (true){
				count +=1;
				test_serial = (((int)(Math.random()*10000))%number)+1;
				String tests[][] = getTest(test_serial);

				//~~~~~~~防止..Answer Exception..重复*********

				if (tests.length==1||count>100){
					try{
						Integer.parseInt(tests[0][6]);
					}catch(Exception e){continue;}

					tests = null;
					break;
				}
			}
		}
		String test[][] = getTest(test_serial);
        System.out.println(FETTools.charConvert(test[0][1])+"/"+FETTools.charConvert(test[0][2])+"/"+FETTools.charConvert(test[0][3])+"/"+test[0][4]+"/"+test[0][5]+"/"+test[0][6]);
		System.out.println("Test_serial:"+test_serial);

		//题目存入buffer
		if (buf.length==0){
			System.out.println("insert beanTestBuffer:"+test_serial);
			//record to buffer
			sql = "INSERT INTO BEANTESTBUF(BUFFER_SERIAL,BUFFER_DATE,BUFFER_DIE,MEMBER_MOBILE,TEST_SERIAL,TEST_ANSWER) "
				+ "VALUES("+FETBean.beanTestBufferSerials()+",'"+FETBean.beanDate()+"','0','"+mobile+"',"+test[0][0]+",'"+test[0][6]+"')";
			String aaa = FETConnectionPool.execut(sql);
		}


        //出题
		int com_serial[] = {7,8,9,10}; //command list
		String com[] = FETBeanTools.getCom(com_serial);

		String content,answer;
		content = FETTools.charConvert("请问?")
		        + FETTools.DBCharConvert(test[0][1]);//subject
		answer  = FETTools.charConvert("答案一:")
		        + FETTools.DBCharConvert(test[0][2])
				+ FETTools.charConvert("请按"+com[0])
				+ FETTools.charConvert("答案二:")
		        + FETTools.DBCharConvert(test[0][3])
				+ FETTools.charConvert("请按"+com[1])
				+ FETTools.charConvert("答案三:")
		        + FETTools.DBCharConvert(test[0][4])
				+ FETTools.charConvert("请按"+com[2]);
		System.out.println("answer4:"+test[0][5]+"~");
		if(test[0][5].equals("")||test[0][5].equals(" ")){
		}else{
			answer +=( FETTools.charConvert("答案四:")
		        	+ FETTools.DBCharConvert(test[0][5])
				    + FETTools.charConvert("请按"+com[3]));
		}
		//com = null;

		//简讯文字分割
		System.out.println("content:"+content.length()+" answer:"+answer.length());
		if ((content.length()+answer.length())>140){
			FETBean.beanSendFree(mobile,content);
			FETBean.beanSend(mobile,answer);
			System.out.println("sms1:"+content);
			System.out.println("sms2:"+answer);
		}else{
			FETBean.beanSend(mobile,content+answer);
			System.out.println(content+answer);
		}

	}

	//response grow
	/**
	回复答案
	*/
	static void beanGrow2(String mobile,String direct){
		System.out.println("beanGrow2="+mobile+"_direct:"+direct);
		String sql;
		String answer,content,ans;


		sql = "SELECT BUFFER_SERIAL,BUFFER_DATE,BUFFER_DIE,MEMBER_MOBILE,TEST_SERIAL,TEST_ANSWER "
		                   //0             1           2          3           4           5
			+ " FROM BEANTESTBUF WHERE MEMBER_MOBILE='"+mobile+"' AND BUFFER_DIE = '0'";
		String buf[][] = FETConnectionPool.query(sql,0);

		System.out.println("test_buffer="+buf.length);

		answer = direct;

		//update db

		if (buf.length>0){
			System.out.println("correct answer is "+buf[0][5]+" user's answer is "+direct);
			if (answer.equals(buf[0][5])){//correct answer
				ans = "1";
				FETBeanFight.beanUpdate(mobile,"+","1");
			}else{//error answer
				ans = "0";
				System.out.println("error answer");
			}

			//updte beantestbuf
			sql = "UPDATE BEANTESTBUF SET BUFFER_DIE='1' WHERE MEMBER_MOBILE='"+mobile+"'";
			String aaaa = FETConnectionPool.execut(sql);

		}else{
			System.out.println("no subject :"+mobile);
			ans = "2";//no question
		}

		//after update db
		sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE FROM BEANMB"
			         //    0             1           2           3            4          5             6          7
			+ " WHERE MEMBER_MOBILE ='"+mobile+"'";
		String mb[][] = FETConnectionPool.query(sql,0);

		String value ;
		if (!mb[0][3].equals("0")){
			value = mb[0][3]+"g";
		}else if (!mb[0][4].equals("0")){
			value = mb[0][4]+"cm";
		}else if (!mb[0][5].equals("0")){
			value = mb[0][5]+FETTools.charConvert("颗");
		}else{
			value = "0";
			System.out.println("bean_phase exception");
		}
		sql = "SELECT COM_SERIAL,COM_NAME,COM_CODE,COM_STEP FROM BEANCOM WHERE COM_STEP='2'";
		String com[][] = FETConnectionPool.query(sql,0);

		if (ans.equals("1")){//correct answer
			content = FETTools.charConvert("答对了,真是聪明.小豆子长大到"+value+",要继续进行长大考验请按"+com[0][2]+",进行变色擂台请按"+com[1][2]);
		}else if (ans.equals("0")){//error answer
			sql = "SELECT TEST_SERIAL,TEST_OPTION1,TEST_OPTION2,TEST_OPTION3,TEST_OPTION4,TEST_ANSWER,TEST_SORT,TEST_SORTNAME"
			//               0            1            2            3            4            5            6
			+ " FROM BEANTEST WHERE TEST_SERIAL = "+buf[0][4];
				//     7         8
			String test[][] = FETConnectionPool.query(sql,0);
			if (test.length>0){
				try{
					content = FETTools.charConvert("答错了,")
						+ FETTools.DBCharConvert(test[0][Integer.parseInt(test[0][5])])
				        + FETTools.charConvert(",小豆子现在"+value+",继续进行长大考验请按"+com[0][2]+",进行变色擂台请按"+com[1][2]);
//					content = FETTools.charConvert("答错了,")+
//							+ FETTools.DBCharConvert(test[0][Integer.parseInt(test[0][5])])
//				            + FETTools.charConvert(",小豆子现在"+value+",继续进行长大考验请按"+com[0][2]+",进行变色擂台请按"+com[1][2]);

				}catch (Exception e){
					content = FETTools.charConvert("答错了,小豆子现在"+value+",继续进行长大考验请按"+com[0][2]+",进行变色擂台请按"+com[1][2]);
				}
			}else{
				content = FETTools.charConvert("答错了,小豆子现在"+value+",继续进行长大考验请按"+com[0][2]+",进行变色擂台请按"+com[1][2]);
			}
		}else{
			content = FETTools.charConvert("没有问题,小豆子现在"+value+",要继续进行长大考验请按"+com[0][2]+",进行变色擂台请按"+com[1][2]);
		}
        FETBean.beanSend(mobile,content);
		System.out.println(content);

	}

	/**
	抓出题目
	*/
	static String[][] getTest(int test_serial){
		String sql = "SELECT TEST_SERIAL,TEST_SUBJECT,TEST_OPTION1,TEST_OPTION2,TEST_OPTION3,TEST_OPTION4,TEST_ANSWER,TEST_SORT,TEST_SORTNAME"
		        //               0           1            2            3            4            5            6
			+ " FROM BEANTEST WHERE TEST_SERIAL = "+test_serial;
				//     7         8
		String test[][] = FETConnectionPool.query(sql,0);
		return test;
	}
}

