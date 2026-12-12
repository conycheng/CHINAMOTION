/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package BEAN;

import java.io.*;
import java.util.*;
import java.net.*;
import com.pocketnet.common.util.*;//output html


public class FETBean extends Thread{

    String phoneId = "";
    String action = "";
    public FETBean(String phone,String act){
        this.phoneId = phone;
        this.action =act;
    }
    public void run(){
        FETBean2(this.phoneId,this.action);
    }
	/**
	Bean起始程序
	*/
	public static void FETBean2(String mobile,String direct){
		System.out.println();
		System.out.println("51----FETBean2:"+mobile+" direct:"+direct+"~");
		String sql;

		//...储存玩家登入信息...
		setLogin(mobile,direct);
		//...清除超时对战...
		FETBeanFightTools.beanCleanFight();

		int directer=-1;//com_serial
		String com[][] = FETBeanTools.getCom();

		//match command.....
		//check use wirte infotion
	//	if(directer != 1){
	//		direct = direct.substring(2);
	//	}

		String check=direct;
		if (check==null){
		}else if (check.length()>1){
			if (check.substring(0,1).toUpperCase().equals("U")){
				check = check.substring(0,2);//u...may be user respone message to another
			}
		}
		System.out.println("check:"+check);
		System.out.println("direct:"+direct+"~");

		if(direct.equals("play".toLowerCase()) || direct.toLowerCase().equals("m")){
			directer = 1;
		}

		System.out.println("step0:"+directer);
        System.out.println("com length " + com.length);
		//....指令合.....
		for (int i=0;i<com.length ;i++ ){
			try{
			//	String match = com[i][1].toUpperCase().substring(2);
				String match = com[i][1].toUpperCase();
                System.out.println("match: "+match);
				if (match.equals(check.toUpperCase())){
					directer = Integer.parseInt(com[i][0]);
					System.out.println("match directer "+directer);
					break;
				}
			}catch(Exception e){
				System.out.println("Bean command match:"+e);
			}
		}
		com = null;

		System.out.println("step1:"+directer);

		//....玩家状态.....Game Over...????
			//             0             1           2          3           4          5             6          7
		sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE "
			+ " FROM BEANMB WHERE MEMBER_MOBILE ='"+mobile+"'";
		String mb[][] = FETConnectionPool.query(sql,0);
        System.out.println("mb Length: "+mb.length );
		if (directer==-1){
		}else if (mb.length==0){
			//无会员资料....限制指令....
			if (directer<1||directer>4){
				directer = 1;
				System.out.println("Exception :"+mobile);
			}
		}else{
			//Game Over....限制指令....
			if (mb[0][7].equals("1")){
				System.out.println(mobile+" is die:"+mb[0][7]);
				if (directer<1||directer>4){
					directer = 1;
				}
			}
		}

		System.out.println("step2 directer:"+directer);
        System.out.println("beanStart2: "+direct);
		switch (directer){

			//....Build Bean....
			case 1 :beanStart(mobile,direct);break;//168
            case 2 :beanStart2(mobile,direct);break;//bean
			case 3 :beanStart2(mobile,direct);break;//coffee
			case 4 :beanStart2(mobile,direct);break;//peanut

			//....成长大考验....
			case 5 :FETBeanGrow.beanGrow(mobile,direct);break;
            case 7 :FETBeanGrow.beanGrow2(mobile,direct);break;//1
			case 8 :FETBeanGrow.beanGrow2(mobile,direct);break;//2
			case 9 :FETBeanGrow.beanGrow2(mobile,direct);break;//3
			case 10 :FETBeanGrow.beanGrow2(mobile,direct);break;//4

			//....对战....搜寻....指定欧.....
			case 6 :FETBeanFight.beanArena(mobile,direct);break;
			case 11 :FETBeanFight.beanFightList(mobile,direct);break;  //search
			case 24 :FETBeanFight.beanFightReList(mobile,direct);break;
			case 27 :FETBeanFight.beanAssign(mobile,direct);break;
			case 28 :FETBeanFight.beanAssign2(mobile,direct);break;
			case 29 :FETBeanFight.beanFightCard(mobile,direct);break;
			case 30 :FETBeanFight.beanFightCard(mobile,direct);break;


			//....同意....
			case 14 :FETBeanFight.beanAgreeFight(mobile,direct);break;//agree
			case 15 :FETBeanFight.beanAgreeFight(mobile,direct);break;//noagree

			//....对战中....
			case 16 :FETBeanFight.beanFighting(mobile,direct);break;//scissor
			case 17 :FETBeanFight.beanFighting(mobile,direct);break;//stone
			case 18 :FETBeanFight.beanFighting(mobile,direct);break;//paper
            case 19 :FETBeanFight.beanFighting(mobile,direct);break;//club
			case 20 :FETBeanFight.beanFighting(mobile,direct);break;//tiger
			case 21 :FETBeanFight.beanFighting(mobile,direct);break;//chicken
			case 22 :FETBeanFight.beanFighting(mobile,direct);break;//bug

			//....查询&设定...
			case 12 :beanStatus(mobile,direct);break;
			case 36 :beanStatus(mobile,direct);break;//introdution
			case 25 :beanSet(mobile,direct);break;//accept fighting
			case 26 :beanSet(mobile,direct);break;//refuse fighting
			case 31 :beanInquiry(mobile,direct);break;

			//Ranking....
			case 32 :beanRanking(mobile,direct);break;//ranking menu
			case 33 :beanRanking(mobile,direct);break;//self ranking
			case 34 :beanRanking(mobile,direct);break;//ranking rule
			case 35 :beanRanking(mobile,direct);break;//five names from ranking

			default :
                System.out.println("Default");
			   FETTools.commandException(mobile,"BN");
			   // MQputException mqput = new MQputException();
               // mqput.run(mobile,"BN");

				System.out.println("error respone exception mobile="+mobile+" direct="+direct);
				break;
		}
	}

	/**
	The method show menu that user can select menu accept or refuse fighting.
	修改接受对战状况
	*/

	static void beanStatus(String mobile,String direct){
		System.out.println("52----beanStatus ");
		String sql,content="";
		String mb[][] = FETBeanFightTools.getMb(mobile);
		int com_serial[] = {12,25,26,36,1}; //command list
		String com[] = FETBeanTools.getCom(com_serial);
		if (mb.length<0){
		}else{
			if(direct.toUpperCase().equals(com[0].substring(2).toUpperCase())){//menu
				content = FETTools.charConvert("呼叫器说明请按"+com[3]+"开启呼叫器按"+com[1]+",关闭呼叫器按"+com[2]+",回主选单请按"+com[4]);

			}else{
				content = FETTools.charConvert("开启呼叫器可让其它玩家搜寻挑战,关闭则不行(系统默认值为开启),"
				        + "开启呼叫器按"+com[1]+",关闭呼叫器按"+com[2]+",回主选单请按"+com[4]);
			}
			beanSend(mobile,content);
		}

		com=null;
		System.out.println(content);
	}

	/**
	This method check user accept fighting or refuse fighting.
	修改接受对战2
	*/
	static void beanSet(String mobile,String direct){
		System.out.println("53----beanSet");
		String sql,bean_fight="1",content;
		int com_serial[] = {25,26,5,6,32}; //command list
		String com[] = FETBeanTools.getCom(com_serial);

		if (com[0].toLowerCase().equals(direct.toLowerCase()))//accept
		{
			bean_fight = "1";
			content = FETTools.charConvert("呼叫器已开启");
		}else{
			bean_fight = "0";
			content = FETTools.charConvert("呼叫器已关闭");
		}
		content += FETTools.charConvert(",要进行长大考验请按"+com[2]+",进行变色擂台请按"+com[3]+"积分排行请按"+com[4]);
		//System.out.println("bean_fight:"+bean_fight);
		sql="UPDATE BEANMB SET BEAN_FIGHT='"+bean_fight+"' WHERE MEMBER_MOBILE='"+mobile+"'";
		String aa = FETConnectionPool.execut(sql);
		beanSend(mobile,content);
		System.out.println(content);
	}



	//selection greenbean,coffeebean,peanut
	/**
	第一页...
	选择豆子...
	*/
	static void beanStart(String mobile,String direct){
		System.out.println("54----baenStart="+mobile+"~"+direct);
		String content;

		int com_serial[] = {2,3,4,5,6,32}; //command list
		String com[] = FETBeanTools.getCom(com_serial);

		String mb[][] = FETBeanFightTools.getMb(mobile);

		if (mb.length==0){
		//....新会员.....

		content = FETTools.charConvert("先选个豆子，培养你的魔力小豆王吧！这里有三个小豆豆，请选择："
		               + "小绿豆(按"+com[0]+"),"//BNGREEN
					   + "咖啡豆(按"+com[1]+"),"//BNCOFFEE
					   + "黑土豆(按"+com[2]+")");//BNBLACK

		}else if (mb[0][7].equals("1")){
		//....Game Over.....
			content = FETTools.charConvert("您的豆子已经死掉,请重新培养你的魔力小豆王吧!这里有三个小豆豆,请选择:"
		               + "小绿豆(按"+com[0]+"),"//BNGREEN
					   + "咖啡豆(按"+com[1]+")"//BNCOFFEE
					   + "黑土豆(按"+com[2]+")");//BNBLACK
		}else{
		//....ok....
			content = FETTools.charConvert("要进行长大考验请按"+com[3]+",进行变色擂台请按"+com[4]+",积分排行查询请按"+com[5]);
		}

		beanSend(mobile,content);
		com = null;
		System.out.println(content);
	}

	//user response selection greenbean,coffeebean,peanut
	/**
	新增豆子
	*/
	static void beanStart2(String mobile,String direct){
		System.out.println("55----baenStart2="+mobile+"~"+direct);
	    String sql,content;
		//check direct exception
		//set value
		sql = "SELECT SET_SERIAL,SET_ID,SET_USE,SET_WEIGHT,SET_HIGHT,SET_FRUITAGE FROM BEANSET "
		             //   0          1      2       3          4         5
			+ " WHERE SET_ID='"+direct.toLowerCase()+"' AND SET_USE= 'default'";
		String first[][] = FETConnectionPool.query(sql,0);
		System.out.println("first:"+first.length);
		int bean_serial = beanSerials();
		sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE "
		    + " FROM BEANMB WHERE MEMBER_MOBILE ='"+mobile+"'";
		String mb[][] = FETConnectionPool.query(sql,0);

        sql = "SELECT COM_SERIAL,COM_NAME,COM_CODE,COM_STEP FROM BEANCOM WHERE COM_STEP='2'";
		String com[][] = FETConnectionPool.query(sql,0);
        if (mb.length>0 && mb[0][7].equals("0")){
			content = FETTools.charConvert("要进行长大考验请按"+com[0][2]+",进行变色擂台请按"+com[1][2]+"");
			beanSend(mobile,content);

        }else{
			//System.out.println("T_3");
            if (mb.length>0){
                bean_serial = Integer.parseInt(mb[0][0]);
                sql = "DELETE FROM BEANMB WHERE MEMBER_MOBILE='"+mobile+"'";
                String aa = FETConnectionPool.execut(sql);
            }
            int bean_weight = 0;
            //add by fyp at 2003-4-3
            if( first.length > 0 ){
                bean_weight = Integer.parseInt(first[0][3]);
            }
            //modify
            sql	= "INSERT INTO BEANMB(BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE,BEAN_FIGHT,MEMBER_NICK,BEAN_SCORE) "
                    + "VALUES("+bean_serial+",'"+mobile+"','"+direct+"',"+bean_weight+",0,0,'w','0','1','"+getNickName(mobile)+"',1)";
			//sql = "INSERT INTO BEANMB(BEAN_SERIAL,MEMBER_MOBILE) VALUES("+bean_serial+",'"+mobile+"')";
			String aaa = FETConnectionPool.execut(sql);

			sql = "SELECT SET_SERIAL,SET_ID,SET_USE,SET_WEIGHT,SET_HIGHT,SET_FRUITAGE FROM BEANSET "
		             //   0          1      2       3          4         5
				+ " WHERE SET_ID='"+direct+"' AND SET_USE= 'level'";
			String level[][] = FETConnectionPool.query(sql,0);

			System.out.println("T_7");
			//response
			//长大考验grow
			//变色擂台arena
            //modify  by fyp
			content = FETTools.charConvert("这是你的豆宝宝,他叫小豆.体重"+bean_weight+"g,要好好对待他喔!当小豆子长到"+level[0][3]+"g就破第一关."
		        + "要进行长大考验请按"+com[0][2]+",进行变色擂台请按"+com[1][2]+"");
            //content = FETTools.charConvert("这是你的豆宝宝,他叫小豆.体重"+bean_weight+"g,要好好对待他喔!当小豆子长到"+"10"+"g就破第一关."
            //        + "要进行长大考验请按"+com[0][2]+",进行变色擂台请按"+com[1][2]+"");

            beanSend(mobile,content);

			//System.out.println("T_8");
			System.out.println(content);
		}
	}

	/**
	查询豆子状况
	*/
	static void beanInquiry(String mobile,String direct){
		System.out.println("56----beanInqury:"+mobile);
		String sql;
		StringBuffer content = new StringBuffer();
		String mb[][] = FETBeanFightTools.getMb(mobile);
		content.append("你的豆宝宝,他叫小豆,");
		if (mb.length>0)
		{
			if (mb[0][6].equals("w"))
			{
				content.append("体重"+mb[0][3]);
			}else if (mb[0][6].equals("h")){
				content.append("身高"+mb[0][4]);
			}else if (mb[0][6].equals("f")){
				content.append("果实"+mb[0][5]);
			}
		}
		int com_serial[] = {5,6}; //command list
		String com[] = FETBeanTools.getCom(com_serial);
		content.append("要进行长大考验请按"+com[0]+",进行变色擂台请按"+com[1]);
		com=null;

		beanSend(mobile,FETTools.charConvert(content.toString()));
		System.out.println(content.toString());
	}

	/**
	Ranking...
	*/
	static void beanRanking(String mobile,String direct){
		System.out.println("Ranking:"+mobile);
		int com_serial[] = {32,33,34,35,5,6}; //command list
		String com[] = FETBeanTools.getCom(com_serial);
		String content;
		if(direct.equals(com[0])){//ranking menu
	    	content = FETTools.charConvert("查询自己排名请按"+com[1]+",查询目前前五名玩家资料请按"+com[3]+",积分规则请按"+com[2]);
	    }else if(direct.equals(com[1])){//self num of ranking list
			content = getRanking(mobile,0);
		}else if(direct.equals(com[2])){//ranking rule
			content = FETTools.charConvert("魔力小豆王积分方法为将第一关之体重质*1、第二关身高值*2"
			        + "、第三关结果数*3所得结果相加即为总积分,要进行长大考验请按"+com[4]+",进行变色擂台请按"+com[5]);
		}else if(direct.equals(com[3])){//5 list
		    content = getRanking(mobile,5);
		}else{
	 	    content = getRanking(mobile,5);
	 	}
	 	beanSend(mobile,content);
	}

	/**
	count = 0 查询自己排名
	esle count = 5 查询前五名排名
	*/
	static String getRanking(String mobile,int count){
		System.out.println("getRanking:"+mobile);
		String content = "",sql;
		int com_serial[] = {32,33,34,35,5,6}; //command list
		String com[] = FETBeanTools.getCom(com_serial);

		sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,MEMBER_NICK,BEAN_SCORE "
			    + " FROM BEANMB WHERE MEMBER_MOBILE='"+mobile+"'";
		String mb[][] = FETConnectionPool.query(sql,0);
		if(count==0){//SELF RANKING
			sql = "SELECT COUNT(BEAN_SERIAL) AS RANKING FROM BEANMB WHERE BEAN_SCORE>"+mb[0][7];
			String ranking[][] = FETConnectionPool.query(sql,0);
			int rank = Integer.parseInt(ranking[0][0])+1;
			System.out.println(mobile+" score :"+mb[0][7]+" list:"+rank);
			content = FETTools.charConvert("您目前积分为"+mb[0][7]+"分,排行第"+rank+"名,继续查询请按"+com[0]+","
			        + "要进行长大考验请按"+com[4]+",进行变色擂台请按"+com[5]);
		}else{//LIST RANKING
			sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,MEMBER_NICK,BEAN_SCORE "
			             //   0             1           2           3           4          5               6         7
			    + " FROM BEANMB WHERE BEAN_SCORE > 1 ORDER BY BEAN_SCORE DESC";
			String ranking[][] = FETConnectionPool.query(sql,count);
			if(ranking.length>0){
				for(int i=0;i<ranking.length;i++){
					content += "["+(i+1)+"]"+ranking[i][6]+"("+ranking[i][7]+"分)"+"\n";
					if(i>count){
						break;
					}
				}
			}else{
					content = "没有前五名,";
			}
			content = FETTools.charConvert(content+"要进行长大考验请按"+com[4]+",进行变色擂台请按"+com[5]);
		}
		return content;
	}


    //send sms message to smscenter
	/**
	传送简讯....1
	*/
	static void beanSend(String mobile,String content){
		System.out.println("57----beanSend mobile:"+mobile);
		int serials = beanSmsOutSerials();
		String sql;
		System.out.println("smsoutlong="+serials+" :"+mobile + " content"+content+" length="+content.length());
		//add by fyp 03-04-04
        FETTools.smsOutLog(mobile,content,"BN");
        if(content.length()>160){
			//free
			sql = "INSERT INTO SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) "
		    +  "VALUES("+serials+",'"+beanDate()+"','','"+mobile+"','"+content.substring(0,70)+"','3','0','BN')";
			String aa = FETConnectionPool.execut(sql);

			//charge
			serials++;
			sql = "INSERT INTO SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) "
		    +  "VALUES("+serials+",'"+beanDate()+"','','"+mobile+"','"+content.substring(70)+"','0','0','BN')";
			String aaa = FETConnectionPool.execut(sql);

		}else{
			sql = "INSERT INTO SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) "
		    +  "VALUES("+serials+",'"+beanDate()+"','','"+mobile+"','"+content+"','0','0','BN')";
			String aaa = FETConnectionPool.execut(sql);
		}
	}

	//send sms message to smscenter
	/**
	传送简讯....1....free
	SMSOUT_STATUS = 3 is free
	*/
	static void beanSendFree(String mobile,String content){
		System.out.println("57----beanSend mobile:"+mobile);
		int serials = beanSmsOutSerials();
		String sql;
		System.out.println("smsoutlong="+serials+" :"+mobile + " content length="+content.length());
        //add by fyp 03-04-04
        FETTools.smsOutLog(mobile,content,"BN");
        if(content.length()>160){
			//free
			sql = "INSERT INTO SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) "
		    +  "VALUES("+serials+",'"+beanDate()+"','','"+mobile+"','"+content.substring(0,70)+"','3','0','BN')";
			String aa = FETConnectionPool.execut(sql);

			//charge
			serials++;
			sql = "INSERT INTO SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) "
		    +  "VALUES("+serials+",'"+beanDate()+"','','"+mobile+"','"+content.substring(70)+"','3','0','BN')";
			String aaa = FETConnectionPool.execut(sql);

		}else{
			sql = "INSERT INTO SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) "
		    +  "VALUES("+serials+",'"+beanDate()+"','','"+mobile+"','"+content+"','3','0','BN')";
			String aaa = FETConnectionPool.execut(sql);
		}
	}


	//send sms message to smscenter
	/**
	传送简讯....2
	*/
	static void beanSend(String sender,String receiver,String content){
		System.out.println("58----beanSend2 sender="+sender+" receiver ="+receiver+" content="+content);
		int serials = beanSmsOutSerials();
		String sql;
		System.out.println("smsoutlong="+serials +" content length="+content.length());
        //add by fyp 03-04-04
        //FETTools.smsOutLog(mobile,content,"BN");
        if(content.length()>160){
			sql = "INSERT INTO SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) "
		    +  "VALUES("+serials+",'"+beanDate()+"','"+sender+"','"+receiver+"','"+content.substring(0,70)+"','3','0','BN')";
			String aa = FETConnectionPool.execut(sql);

			serials++;
			sql = "INSERT INTO SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) "
		    +  "VALUES("+serials+",'"+beanDate()+"','"+sender+"','"+receiver+"','"+content.substring(70)+"','0','0','BN')";
			String aaa = FETConnectionPool.execut(sql);
		}else{
			sql = "INSERT INTO SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) "
		    +  "VALUES("+serials+",'"+beanDate()+"','"+sender+"','"+receiver+"','"+content+"','0','0','BN')";
			String aaa = FETConnectionPool.execut(sql);
		}
	}

	//send sms message to smscenter
	/**
	传送简讯....2.1
	*/
	static void beanSendFree(String sender,String receiver,String content){
		System.out.println("58----beanSend2 sender="+sender+" receiver ="+receiver+" content="+content);
		int serials = beanSmsOutSerials();
		String sql;
		System.out.println("smsoutlong="+serials +" content length="+content.length());
		if(content.length()>160){
			sql = "INSERT INTO SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) "
		    +  "VALUES("+serials+",'"+beanDate()+"','"+sender+"','"+receiver+"','"+content.substring(0,70)+"','3','0','BN')";
			String aa = FETConnectionPool.execut(sql);

			serials++;
			sql = "INSERT INTO SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) "
		    +  "VALUES("+serials+",'"+beanDate()+"','"+sender+"','"+receiver+"','"+content.substring(70)+"','3','0','BN')";
			String aaa = FETConnectionPool.execut(sql);
		}else{
			sql = "INSERT INTO SMSOUTLOG(SMSOUT_SERIAL,SMSOUT_DATE,SMSOUT_SENDER,SMSOUT_RECEIVER,SMSOUT_CONTENT,SMSOUT_STATUS,SMSOUT_ISPIC,GAME_CODE) "
		    +  "VALUES("+serials+",'"+beanDate()+"','"+sender+"','"+receiver+"','"+content+"','3','0','BN')";
			String aaa = FETConnectionPool.execut(sql);
		}
	}

	//record user login
	/**
	储存玩家Login
	*/
	static void setLogin(String mobile,String direct){
		System.out.println("59----setLogin:"+mobile);
		String sql;
		String bean_phase="";
		String bean_score = "0";
		int login_serial;

		sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE,BEAN_SCORE FROM BEANMB"
			        //    0             1           2           3            4          5             6          7        8
			+ " WHERE MEMBER_MOBILE ='"+mobile+"'";
        System.out.println(sql);
		String mb[][] = FETConnectionPool.query(sql,0);
        System.out.println("length: "+mb.length);
		if (mb.length>0){
			bean_phase = mb[0][6];
			bean_score = mb[0][8];
		}

		sql = "SELECT MAX(LOGIN_SERIAL) FROM BEANLOGIN";
		String login_serials[][] = FETConnectionPool.query(sql,0);
        System.out.println(login_serials.length);
        //modify by fyp
        if (login_serials.length > 0 ){
            if (login_serials[0][0].equals(" ")){
                login_serial = 1;
            }else{
                login_serial = Integer.parseInt(login_serials[0][0])+1;
            }
        }else{
            login_serial = 1;
        }
        //end modify
		sql = "INSERT INTO BEANLOGIN(LOGIN_SERIAL,MEMBER_MOBILE,LOGIN_DATE,BEAN_PHASE,LOGIN_COM,BEAN_SCORE) "
		    +" VALUES("+login_serial+",'"+mobile+"','"+beanDate()+"','"+bean_phase+"','"+direct+"',"+bean_score+")";
		System.out.println(sql);
        String aaa = FETConnectionPool.execut(sql);
		System.out.println("End Login");

		//suspend..........
		//updateScore(mobile);
	}


	//get all serial value
	/**
	取得最新的输出(SMSOUTLOG) serial
	*/
	static int beanSmsOutSerials(){
		String sql;
		int smsoutlog_serial;

		//smsoutlog_serial
		sql = "SELECT MAX(SMSOUT_SERIAL) FROM SMSOUTLOG";
		String serials[][] = FETConnectionPool.query(sql,0);
        //add by fyp
        if(serials.length > 0 ){
            if (serials[0][0].equals(" ")){
                smsoutlog_serial = 1;
            }else{
                smsoutlog_serial = Integer.parseInt(serials[0][0])+1;
            }
        }else{
            smsoutlog_serial = 1;
        }

		return smsoutlog_serial;
	}

	//get all serial value
	/**
	取得最新的输出(BEANMB) serial
	*/
	static int beanSerials(){
		System.out.println("beanSerials");
		String sql;
        int bean_serial;

		//bean_serial
		sql = "SELECT MAX(BEAN_SERIAL) AS ABC FROM BEANMB";
		String bean_serials[][] = FETConnectionPool.query(sql,0);
        //add by fyp 2003-04-3
        if(bean_serials.length > 0){
            System.out.println("beanSerials2="+bean_serials[0][0]);
            if (bean_serials[0][0].equals(" ")){
                bean_serial = 1;
            }else{
                bean_serial = Integer.parseInt(bean_serials[0][0])+1;
            }
            System.out.println("return beanSerials2="+bean_serial);
        }else{
            bean_serial = 1;
        }
            return bean_serial;

	}

	//get all serial value
	/**
	取得最新的输出(BEANTESTBUF) serial
	*/
	static int beanTestBufferSerials(){
		String sql;
		int buffer_serial;//table beantestbuf

		//buffer_serial
		sql = "SELECT MAX(BUFFER_SERIAL) FROM BEANTESTBUF";
		String buffer_serials[][] = FETConnectionPool.query(sql,0);
		//add by fyp at 2003-4-3
        if(buffer_serials.length > 0 ){
            if (buffer_serials[0][0].equals(" ")){
                buffer_serial = 1;
            }else{
                buffer_serial = Integer.parseInt(buffer_serials[0][0])+1;
            }
        }else{
            buffer_serial = 1;
        }
		return buffer_serial;
	}

	//date
	/**
	取得日期Stirng
	exp:2001/05/01/12/23/55
	*/
	static String beanDate(){
		Calendar date = Calendar.getInstance();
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

	static String getNickName(String mobile){
		String sql = "SELECT MEMBER_NICK FROM MEMBER WHERE MEMBER_MOBILE='"+mobile+"'";
		String mb[][] = FETConnectionPool.query(sql,0);
		String nick;
		if(mb.length>0) nick = mb[0][0];
		else nick = mobile;
		return nick;
	}

	static void updateScore(String mobile){
		String sql;
		int score=0;
		sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE FROM BEANMB"
			         //    0             1           2           3            4          5             6          7
			+ " WHERE MEMBER_MOBILE ='"+mobile+"'";
		String mb[][] = FETConnectionPool.query(sql,1);

		sql = "SELECT SET_WEIGHT,SET_HIGHT,SET_FRUITAGE FROM BEANSET WHERE SET_USE='score'";
		String set[][] = FETConnectionPool.query(sql,1);

		sql = "SELECT SET_WEIGHT,SET_HIGHT,SET_FRUITAGE FROM BEANSET WHERE SET_USE='level'";
		String level[][] = FETConnectionPool.query(sql,1);

		if(mb.length>0){
			if(Integer.parseInt(mb[0][5])>0){
		    	score = Integer.parseInt(level[0][0])*Integer.parseInt(set[0][0])
				  	+ Integer.parseInt(level[0][1])*Integer.parseInt(set[0][1])
				  	+ Integer.parseInt(mb[0][5])*Integer.parseInt(set[0][2]);
		    }else if(Integer.parseInt(mb[0][4])>0){
				score = Integer.parseInt(level[0][0])*Integer.parseInt(set[0][0])
				  	+ Integer.parseInt(mb[0][4])*Integer.parseInt(set[0][1]);
			}else{
				score = Integer.parseInt(mb[0][3])*Integer.parseInt(set[0][0]);
			}

			sql = "UPDATE BEANMB SET BEAN_SCORE="+score+" WHERE MEMBER_MOBILE='"+mobile+"'";
			String aa = FETConnectionPool.execut(sql);
			updateScoreRankD(mobile,score);
		}
	}

	static void updateScoreRankD(String mobile,int score){
		System.out.println("");
		System.out.println("updateScoreRankD:"+mobile+" score:"+score);

		String sql,sdate;
		int score_d;

		Calendar date = Calendar.getInstance();
		int month = date.get(Calendar.MONTH)+1;
		int day= date.get(Calendar.DATE);
		if(day<10)sdate=""+month+"0"+day;
		else sdate = ""+month+day;

		if(sdate.equals("1229")||sdate.equals("1230")) sdate = "1228";
		if(sdate.equals("101")||sdate.equals("102")) sdate = "1231";
		if(sdate.equals("104")||sdate.equals("105")) sdate = "103";
		if(sdate.equals("107")||sdate.equals("108")) sdate = "106";
		if(sdate.equals("110")||sdate.equals("111")) sdate = "109";
		if(sdate.equals("113")||sdate.equals("114")) sdate = "112";


		sql= "SELECT MEMBER_MOBILE ,RANKB_DATE ,RANKB_SCORE ,RANKB_CDATE  FROM RANKB WHERE MEMBER_MOBILE='"+mobile+"' AND RANKB_CDATE="+sdate ;
		String rankb[][] = FETConnectionPool.query(sql,1);
		sql= "SELECT MEMBER_MOBILE ,RANKD_DATE ,RANKD_SCORE ,RANKD_CDATE  FROM RANKD WHERE MEMBER_MOBILE='"+mobile+"' AND RANKD_CDATE="+sdate ;
		String rankd[][] = FETConnectionPool.query(sql,1);
		if(rankb.length>0 && rankd.length>0){
			try{
				score_d = score - Integer.parseInt(rankb[0][2]);
			System.out.println("score:"+score+" base score:"+Integer.parseInt(rankb[0][2])+" ="+score_d );
				sql = "UPDATE RANKD SET RANKD_SCORE= "+score_d+ " WHERE MEMBER_MOBILE = '"+mobile+"' AND RANKD_CDATE = "+sdate ;
			System.out.println(sql);
				String aa = FETConnectionPool.execut(sql);
			}catch(Exception e){System.out.println(e);}

		}else if(rankb.length>0 && rankd.length==0){
			try{
				score_d = score - Integer.parseInt(rankb[0][2]);
			System.out.println("score:"+score+" base score:"+Integer.parseInt(rankb[0][2])+" ="+score_d );
				sql = "INSERT INTO RANKD (MEMBER_MOBILE ,RANKD_DATE ,RANKD_SCORE ,RANKD_CDATE) "+
				      " VALUES('"+mobile+"','"+beanDate()+"',"+score_d+","+sdate+")"   ;
				String aa = FETConnectionPool.execut(sql);
			}catch(Exception e){System.out.println(e);}
		}else{
			try{
				sql = "SELECT BEAN_SERIAL,BEAN_SCORE FROM BEANMB"
				+ " WHERE MEMBER_MOBILE ='"+mobile+"'";
				String mb[][] = FETConnectionPool.query(sql,1);
				score_d = Integer.parseInt(mb[0][1])-score;
				if(mb.length>0){
					sql = "INSERT INTO RANKB (MEMBER_MOBILE ,RANKB_DATE ,RANKB_SCORE ,RANKB_CDATE) "+
				    	  " VALUES('"+mobile+"','"+beanDate()+"',"+score_d+","+sdate+")"   ;
					String aa = FETConnectionPool.execut(sql);
					sql = "INSERT INTO RANKD (MEMBER_MOBILE ,RANKD_DATE ,RANKD_SCORE ,RANKD_CDATE) "+
				      " VALUES('"+mobile+"','"+beanDate()+"',"+score+","+sdate+")"   ;
					String aaa = FETConnectionPool.execut(sql);
				}
				System.out.println("nEW720");
			}catch(Exception e){System.out.println(e);}
		}

		//********rankingAll**********
	/*
		if(day<8){
			try{
				int score_a=0;
				sql= "SELECT MEMBER_MOBILE ,RANKB_DATE ,RANKB_SCORE ,RANKB_CDATE  FROM RANKB WHERE MEMBER_MOBILE='"+mobile+"' AND RANKB_CDATE > 1204 ORDER BY RANKB_CDATE" ;
				String rankbA[][] = FETConnectionPool.query(sql,1);
				sql= "SELECT MEMBER_MOBILE ,RANKA_DATE ,RANKA_SCORE ,RANKA_CDATE  FROM RANKA WHERE MEMBER_MOBILE='"+mobile+"'" ;
				String ranka[][] = FETConnectionPool.query(sql,1);
				score_a = score - Integer.parseInt(rankbA[0][2]);
				System.out.println("Rank All score:"+score+" base score:"+Integer.parseInt(rankbA[0][2])+" ="+score_a );
				if(rankbA.length>0 && ranka.length==0){
					sql = "INSERT INTO RANKA (MEMBER_MOBILE ,RANKA_DATE ,RANKA_SCORE ,RANKA_CDATE) "+
				    	  " VALUES('"+mobile+"','"+beanDate()+"',"+score_a+","+sdate+")"   ;
					String aa = FETConnectionPool.execut(sql);

				}else if(rankbA.length>0 && ranka.length>0){
					sql = "UPDATE RANKA SET RANKA_SCORE= "+score_a+ " WHERE MEMBER_MOBILE = '"+mobile+"'";
					String aa = FETConnectionPool.execut(sql);

				}else{
					System.out.println("Ranking All Exception");
				}
			}catch(Exception e){System.out.println(e);}
		}
	*/
		System.out.println("End   ...   updateScoreRankD:"+mobile+" score:"+score);
	}
}

