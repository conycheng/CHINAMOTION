/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package BEAN;


import java.io.*;
import java.util.*;
import java.net.*;
import com.pocketnet.common.util.*;//output html

public class FETBeanFight{

	/**
	变色擂台 SELECT MENU
	*/
	static void beanArena(String mobile,String direct){
		System.out.println("101----beanArena:"+mobile);
		String sql,content;
		int com_serial[] = {11,27,5}; //command list
		String com[] = FETBeanTools.getCom(com_serial);
		content = FETTools.charConvert("变色擂台可和其它玩家进行比赛,赢的可以吃掉对手,增加自己的体重,速度比猜谜还快,"
		        + "搜寻对手按"+com[0]+",指定对手按"+com[1]+",进行长大考验按"+com[2]);
		FETBean.beanSend(mobile,content);
		com=null;
		System.out.println(content);
	}

	/**
	豆子大战之发战帖OR直接对战
	*/
	static void beanFightList(String mobile,String direct){
		System.out.println("");
		System.out.println("102----benaFightList:"+mobile);
		String sql,content;

	    //1.check on fighting
		if (!FETBeanFightTools.beanCheckFight(mobile)){
			System.out.println("return");
			return;
		}//user is fighting or wait fight
		String mb[][] = FETBeanTools.getMb(mobile);//2.get user
		String list = FETBeanFightTools.getFightList(mobile,mb[0][6]);//3.get fight user
		System.out.println("fight list:"+list);
		if (list.equals("computer")){
			// is computer
		    //FETBeanFightTools.beanMatchFightComputer(mobile);//insert into
		}else{
			int com_serial[] = {29,30}; //command list
			String com[] = FETBeanTools.getCom(com_serial);


			//content = FETTools.charConvert("对手:"+list+",豆子大战一触及发,发战帖心战喊话"+com[0]+"(战帖文字25字以内),二话不说直接对战"+com[1]);
			content = FETTools.charConvert("对手:"+FETBean.getNickName(list)+",豆子大战一触及发,发战帖心战喊话"+com[0]+"(战帖文字25字以内),二话不说直接对战"+com[1]);
			FETBean.beanSend(mobile,content);
			System.out.println(content);
			com=null;
		}
	}

	/**
	Send fight Card
	发战帖
	*/
	static void beanFightCard(String mobile,String direct){
		System.out.println("103----beanFightCard");
		String card,content="",sql;
		int com_serial[] = {29,30,14,15,11,27,25}; //command list
		String com[] = FETBeanTools.getCom(com_serial);

		String list = FETBeanFightTools.getFightCardSide(mobile);
		if (list.equals("")){
			content = FETTools.charConvert("您没有对手 搜寻对手按"+com[4]+",指定对手按"+com[5]+",进行长大考验按"+com[6]);
			FETBean.beanSend(mobile,content);
		}else{
			//Figtht Card length ..... check
			if(direct.substring(2).length()>60){
				direct = direct.substring(0,60);
			}

			sql = "UPDATE BEANFIGHT SET FIGHT_STATUS ='0',FIGHT_CARD='"+direct.substring(2)+"' "
			    + " WHERE MEMBER_MOBILE='"+mobile+"' AND FIGHT_STATUS='7'";
			String aaa = FETConnectionPool.execut(sql);
			//if (com[1].substring(2).equals(direct))
			if (com[1].equals(direct))
			{
				content = FETBeanTools.beanFightCardTxt(mobile,"1","");
			}else{
				content = FETBeanTools.beanFightCardTxt(mobile,"2",direct);
			}
			//FETBean.beanSend(mobile,list,content);
			FETBean.beanSendFree(mobile,list,content);
		}
		System.out.println(content);
		com=null;
	}

	//FightReList == FigthReSearch
	/**
	重新搜寻对手
	*/
	static void beanFightReList(String mobile,String direct){
		System.out.println("");
		System.out.println("104----benaFightReList:"+mobile);
		String sql,content,card;

	    //1.check on fighting
		FETBeanFightTools.beanCancelFight(mobile);//cancel fighter
		String mb[][] = FETBeanTools.getMb(mobile);//2.get user
		//re search
		String list = FETBeanFightTools.getFightList(mobile,mb[0][6]);//3.get fight user
		System.out.println("fight list:"+list);
		if (list.equals("computer")){
			// is computer
		    //FETBeanFightTools.beanMatchFightComputer(mobile);//insert into
		}else{
			int com_serial[] = {29,30}; //command list
			String com[] = FETBeanTools.getCom(com_serial);
			//content = FETTools.charConvert("对手:"+list+",豆子大战一触及发,发战帖心战喊话"+com[0]+"(战帖文字25字以内),二话不说直接对战"+com[1]);
			content = FETTools.charConvert("对手:"+FETBean.getNickName(list)+",豆子大战一触及发,发战帖心战喊话"+com[0]+"(战帖文字25字以内),二话不说直接对战"+com[1]);
			FETBean.beanSend(mobile,content);
			System.out.println(content);
			com=null;
		}
		System.out.println("End beanFigthtReList");
	}

	/**
	assign fighter step 1
	指定对手之一.....输入对手代码
	*/
	static void beanAssign(String mobile,String direct){
		System.out.println("105----beanAssing "+mobile);
		String sql,content;
		int com_serial[] = {28}; //command list
		String com[] = FETBeanTools.getCom(com_serial);
		//if (!FETBeanFightTools.beanCheckFight(mobile)){
		//	return;
		//}//user is fighting or wait fight
		FETBeanFightTools.beanCancelFight(mobile);//cancel fighter
		//content = FETTools.charConvert("请输入"+com[0]+"加上对手代码");
		content = FETTools.charConvert("请输入"+com[0]+"加上对手  称");
		FETBean.beanSend(mobile,content);
		com=null;
		System.out.println(content);
	}

	/**
	assign fighter step 2...get fight number...
	指定对手之二....发送
	*/
	static void beanAssign2(String mobile,String direct){
		System.out.println("106----beanAssing2 "+mobile);
		String sql,content;
		int com_serial[] = {11,27,5,29,30}; //command list
		String com[] = FETBeanTools.getCom(com_serial);
		String fighter0 = "";
		if(direct.length()>2){
			fighter0 = direct.substring(2).trim().toUpperCase();//指定对手号码OR NICKNAME
		}
		//System.out.println("fighter0:"+fighter0);
		String fighter0mb[][] = FETBeanFightTools.getMb2(fighter0);
		String mb[][] = FETBeanFightTools.getMb(mobile);
		//System.out.println("fighter0mb:"+fighter0mb.length);
		if (fighter0mb.length==0){//nobady
			content=FETTools.charConvert("查无此人("+fighter0+"),搜寻对手按"+com[0]+",指定对手按"+com[1]+",进行长大考验按"+com[2]);
			FETBean.beanSend(mobile,content);
			com=null;
			System.out.println(content);
			return;
		}else if (mb.length>0 && mb[0][0].equals(fighter0mb[0][0])){
			content=FETTools.charConvert("同一人("+fighter0+"),搜寻对手按"+com[0]+",指定对手按"+com[1]+",进行长大考验按"+com[2]);
			FETBean.beanSend(mobile,content);
			com=null;
			System.out.println(content);
			return;

		}

		//chekc mobile nick to mobile
		//fighter0 = FETBeanFightTools.nickConvertMobile(mobile,fighter0);
		fighter0 = fighter0mb[0][1];

		if (FETBeanFightTools.beanCheckAssign(mobile,fighter0)){
			FETBeanFightTools.beanMatchFight(mobile,fighter0);
			//content = FETTools.charConvert("对手:"+fighter0+",豆子大战一触及发,发战帖心战喊话"+com[3]+"(战帖文字25字以内),二话不说直接对战"+com[4]);
			//content = FETTools.charConvert("对手:"+FETBean.getNickName(fighter0)+",豆子大战一触及发,发战帖心战喊话"+com[3]+"(战帖文字25字以内),二话不说直接对战"+com[4]);
			content = FETTools.charConvert("对手:"+fighter0mb[0][8]+",豆子大战一触及发,发战帖心战喊话"+com[3]+"(战帖文字25字以内),二话不说直接对战"+com[4]);


			FETBean.beanSend(mobile,content);
		    com=null;
		    System.out.println(content);
		}
	}

	/**
	对手回复同意?对战
	*/
	static void beanAgreeFight(String mobile,String direct){
		System.out.println("");
		System.out.println("107----beanAgreeFight:"+mobile);
		String sql,content,content2;

		//....对战局....
		sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,FIGHT_KIND "
	                  //    0            1          2            3            4          5          6         7             8
			+ "FROM BEANFIGHT WHERE FIGHT_SIDE='"+mobile+"' AND (FIGHT_STATUS='0' OR FIGHT_STATUS='7')";
		String list[][] = FETConnectionPool.query(sql,0);

		int com_serial[] = {16,17,18,19,20,21,22,11,5,14,15}; //command list
		String com[] = FETBeanTools.getCom(com_serial);

		if (list.length==0){
		//....未战中.....
			sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,FIGHT_KIND "
					    //    0            1          2            3            4          5          6         7             8
				+ " FIGHT_ANS1,FIGHT_ANS2 FROM BEANFIGHT"
				+ " WHERE (MEMBER_MOBILE='"+mobile+"' OR FIGHT_SIDE='"+mobile+"') AND (FIGHT_STATUS='1')";
			String list2[][] = FETConnectionPool.query(sql,0);
			if (list2.length>0){
				content = FETTools.charConvert("对战中,搜寻对手请按"+com[8]+",进行长大考验请按"+com[7]);
			}else{
				content = FETTools.charConvert("没有玩家向您挑战或对手已经取消挑战,搜寻对手请按"+com[8]+",进行长大考验请按"+com[7]);
			}
			FETBean.beanSend(mobile,content);
			System.out.println(content);
			return;
		//}else if (direct.equals(com[9].substring(2))){//agree
		}else if (direct.equals(com[9])){//agree

			//USER 0....not mobile...挑战者......
			sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE,MEMBER_NICK "
		    + " FROM BEANMB "
			+ " WHERE MEMBER_MOBILE ='"+list[0][3]+"'";
			String user0[][] = FETConnectionPool.query(sql,0);


			//USE 2....mobile....接战者.....
					 //   0             1           2           3           4          5             6          7
			sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE,MEMBER_NICK "
		    + " FROM BEANMB "
			+ " WHERE MEMBER_MOBILE ='"+list[0][7]+"'";
			String user2[][] = FETConnectionPool.query(sql,0);


			//....同意对战.....
			int item = Integer.parseInt(list[0][8]);
			sql = "UPDATE BEANFIGHT SET FIGHT_STATUS='1',FIGHT_MDATE='"+FETBean.beanDate()+"' "
			    + " WHERE FIGHT_SIDE='"+mobile+"' AND (FIGHT_STATUS='7' OR FIGHT_STATUS='0')";
			String aa = FETConnectionPool.execut(sql);
			//System.out.println(sql);

			sql = "SELECT SET_SERIAL,SET_ID,SET_USE,SET_WEIGHT,SET_HIGHT,SET_FRUITAGE FROM BEANSET "
				         //   0          1      2       3          4         5
				+ " WHERE SET_ID = '"+user0[0][2]+"' AND SET_USE= 'lose'";
			String lose[][] = FETConnectionPool.query(sql,0);

			sql = "SELECT SET_SERIAL,SET_ID,SET_USE,SET_WEIGHT,SET_HIGHT,SET_FRUITAGE FROM BEANSET "
				         //   0          1      2       3          4         5
				+ " WHERE SET_ID = '"+user2[0][2]+"' AND SET_USE= 'lose'";
			String lose2[][] = FETConnectionPool.query(sql,0);

//fyp
			String use_i0,use_i2;
			if (user0[0][6].equals("w")){
				use_i0 = "对手"+FETBean.getNickName(user2[0][8])+",体重"+user2[0][3]+"g,胜负值"+lose[0][3]+"g";
			}else if (user0[0][6].equals("h")){
				use_i0 = "对手"+FETBean.getNickName(user2[0][8])+",身高"+user2[0][4]+"cm,胜负值"+lose[0][4]+"cm";
			}else if (user0[0][6].equals("f")){
				use_i0 = "对手"+FETBean.getNickName(user2[0][8])+",果实"+user2[0][5]+"颗,胜负值"+lose[0][5]+"颗";
			}else{
				use_i0 = "对手"+FETBean.getNickName(user2[0][8])+",体重"+user2[0][3]+"g,胜负值"+lose[0][3]+"g";
			}

			if (user2[0][6].equals("w")){
				use_i2 = "对手"+FETBean.getNickName(user0[0][8])+",体重"+user0[0][3]+"g,胜负值"+lose2[0][3]+"g";
			}else if (user2[0][6].equals("h")){
				use_i2 = "对手"+FETBean.getNickName(user0[0][8])+",身高"+user0[0][4]+"cm,胜负值"+lose2[0][4]+"cm";
			}else if (user2[0][6].equals("f")){
				use_i2 = "对手"+FETBean.getNickName(user0[0][8])+",果实"+user0[0][5]+"颗,胜负值"+lose2[0][5]+"颗";
			}else{
				use_i2 = "对手"+FETBean.getNickName(user0[0][8])+",体重"+user0[0][3]+"g,胜负值"+lose2[0][3]+"g";
			}
			//CHECK WHAT KIND OF GAME

			if (item==1){//paper stone
				content =FETTools.charConvert(FETBean.getNickName(use_i0)+"比赛猜拳,剪刀(按"+com[0]+"),石头(按"+com[1]+"),布(按"+com[2]+")");
				content2=FETTools.charConvert(FETBean.getNickName(use_i2)+"比赛猜拳,剪刀(按"+com[0]+"),石头(按"+com[1]+"),布(按"+com[2]+")");
				FETBean.beanSend(mobile,user0[0][1],content);
				FETBean.beanSend(mobile,user2[0][1],content2);
			}else{
				content =FETTools.charConvert(FETBean.getNickName(use_i0)+"比赛棒打老虎鸡吃虫,棒子(按"+com[3]+"),老虎(按"+com[4]+"),鸡(按"+com[5]+",虫(按"+com[6]+")");
				content2=FETTools.charConvert(FETBean.getNickName(use_i2)+"比赛棒打老虎鸡吃虫,棒子(按"+com[3]+"),老虎(按"+com[4]+"),鸡(按"+com[5]+",虫(按"+com[6]+")");
				FETBean.beanSend(mobile,user0[0][1],content);
				FETBean.beanSend(mobile,user2[0][1],content2);
			}
			//content = FETTools.charConvert();
		}else{//no agree
			content = FETTools.charConvert(FETBean.getNickName(list[0][1])+"拒绝你的挑战.");
			content2 = "";
			sql = "UPDATE BEANFIGHT SET FIGHT_STATUS='3' WHERE FIGHT_SIDE='"+mobile+"' AND FIGHT_STATUS='0'";
			String aa = FETConnectionPool.execut(sql);
		    FETBean.beanSend(mobile,list[0][3],content);
			//FETBean.beanSend(mobile,user0[0][1],content);
			//FETBean.beanSendFree(mobile,user0[0][1],content);
		}
		com=null;
		System.out.println("user:"+content);
	    System.out.println("fight:"+content2);
	}

	//paper scissors stone
	/**
	双方出拳
	拆结果
	*/
	static void beanFighting(String mobile,String direct){
		System.out.println("109----beanFighting:"+mobile);
		String sql,content,ans1="",ans2="";
		int fight_serial;

		sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,"
	                  //    0            1          2            3            4          5          6         7
			+ "FIGHT_ANS1,FIGHT_ANS2 "
			+ "FROM BEANFIGHT WHERE (MEMBER_MOBILE='"+mobile+"' OR FIGHT_SIDE='"+mobile+"') AND FIGHT_STATUS='1'";
        String list[][] = FETConnectionPool.query(sql,0);
		if (list.length>1){
			System.out.println("More.....LIST");
		}else if (list.length==1){
			//=======出拳===========
			ans1 = list[0][8];
			ans2 = list[0][9];
			if (list[0][3].equals(mobile)){
				sql = "UPDATE BEANFIGHT SET FIGHT_ANS1='"+direct+"' "
					+ "WHERE MEMBER_MOBILE='"+mobile+"' AND FIGHT_STATUS='1'";//static 1 is fighting
				String aa = FETConnectionPool.execut(sql);
				ans1 = direct;
			}else if (list[0][7].equals(mobile)){
				sql = "UPDATE BEANFIGHT SET FIGHT_ANS2='"+direct+"' "
					+ "WHERE FIGHT_SIDE='"+mobile+"' AND FIGHT_STATUS='1'";//static 1 is fighting
				String aa = FETConnectionPool.execut(sql);
				ans2 = direct;
			}
			//.....决胜负.....
			if (!ans1.trim().equals("")&&!ans2.trim().equals("")){
				beanCheckWin(mobile,list[0][0]);//.....加减分.....
			}else{
				System.out.println("Wait another user....");
			}
			System.out.println("user"+list[0][3]+" ans1:"+ans1);
			System.out.println("user"+list[0][7]+" ans2:"+ans2);
		}else{
			System.out.println("NO LIST");
			int com_serial[] = {11,5}; //command list
		    String com[] = FETBeanTools.getCom(com_serial);
			content = FETTools.charConvert("没有对手,搜寻对手请按"+com[0]+",进行长大考验请按"+com[1]);
			FETBean.beanSend(mobile,content);
			System.out.println(content);
			return;
		}
		System.out.println("End......");
	}

	/**
	.....决胜负.....加减分.....
	*/
	static void beanCheckWin(String mobile,String strserial){
		System.out.println("110----beanCheckWin:"+strserial);
		String sql,ans1="",ans2="",winner="",loser="",content="";
		boolean safe=false;
		sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,"
	                  //    0            1          2            3            4          5          6         7
			+ "FIGHT_ANS1,FIGHT_ANS2,FIGHT_KIND "
			    //  8          9          10
			+ "FROM BEANFIGHT WHERE FIGHT_SERIAL="+strserial;
		String list[][] = FETConnectionPool.query(sql,0);

		if (list.length==0){
			//System.out.println("NO list");
		}else{
			//System.out.println("list101");
			if (list[0][10].equals("1")){        //paper....
				winner = beanFinger(list[0][3],list[0][8],list[0][7],list[0][9]);//check winner paper.....
			}else if (list[0][10].equals("2")){
				winner = beanFinger2(list[0][3],list[0][8],list[0][7],list[0][9]);//check winner bug.....
			}

			if (winner.equals(list[0][3])){
				loser = list[0][7];
			}else if (winner.equals(list[0][7])){
				loser = list[0][3];
			}else{
				safe = true;//平手
				System.out.println("It's Safe");
			}

//			System.out.println("winner:"+winner);
//			System.out.println("loser:"+loser);

			int com_serial[] = {11,27,5}; //command list
			String com[] = FETBeanTools.getCom(com_serial);

//			System.out.println("6001----");

			sql = "UPDATE BEANFIGHT SET FIGHT_STATUS='4'"
			    + "WHERE FIGHT_SERIAL="+list[0][0];//static 1 is fighting
			String aa = FETConnectionPool.execut(sql);

			if (safe){
				//....平手....
				content = FETTools.charConvert("好险,没输赢,搜寻对手按"+com[0]+",指定对手按"+com[1]+",进行长大考验按"+com[2]);
				if (!list[0][3].equals("computer")){
					FETBean.beanSend(list[0][3],content);
				}
				if (!list[0][7].equals("computer")){
					FETBean.beanSend(list[0][7],content);
				}
				System.out.println("safe");
			}else{
				//....胜..更新..
				System.out.println("Update Winner.....");
				if (!winner.equals("computer")){
					beanUpdate(winner,"+","2");
					String mb[][] = FETBeanFightTools.getMb(winner);
					if (mb.length==0){
						System.out.println("Error");
					}else{
						String value ;
						if (!mb[0][3].equals("0")){
							value = mb[0][3]+"g";
						}else if (!mb[0][4].equals("0")){
							value = mb[0][4]+"cm";
						}else if (!mb[0][5].equals("0")){
							value = mb[0][5]+"颗";
						}else{
							value = "0";
							System.out.println("bean_phase exception");
						}
						content = FETTools.charConvert("赢了,小豆子长大到"+value+",搜寻对手按"+com[0]+",指定对手按"+com[1]+",进行长大考验按"+com[2]);
						FETBean.beanSend(winner,content);
						System.out.println(content);
					}
				}
				//....负..更新..
				System.out.println("Update Loser.....");
				if (!loser.equals("computer")){
					beanUpdate(loser,"-","2");
					String mb[][] = FETBeanFightTools.getMb(loser);
					if (mb.length==0){
					}else{
						String value ;
						if (!mb[0][3].equals("0")){
							value = mb[0][3]+"g";
						}else if (!mb[0][4].equals("0")){
							value = mb[0][4]+"cm";
						}else if (!mb[0][5].equals("0")){
							value = mb[0][5]+"颗";
						}else{
							value = "0";
							System.out.println("bean_phase exception");
						}
						if (mb.length==0){
							System.out.println("Error");
						//}else if (Integer.parseInt(mb[0][3])<1){
						}else if (mb[0][7].equals("1")){
						//	System.out.println("Life value:"+Integer.parseInt(mb[0][3]));
						//	sql ="UPDATE BEANMB SET BEAN_DIE='1' WHERE MEMBER_MOBILE ='"+mobile+"'";
						//	String aaa = FETConnectionPool.execut(sql);
							content = FETTools.charConvert("您的小豆已经死了,请重新注册");
							FETBean.beanSend(loser,content);
						}else{
							content = FETTools.charConvert("输了,小豆子缩水到"+value+"搜寻对手按"+com[0]+",指定对手按"+com[1]+",进行长大考验按"+com[2]);
							FETBean.beanSend(loser,content);
						}
						System.out.println(content);
					}
				}
			}

			System.out.println("End  ");
		}
	}

	/**
	更新胜负值
	*/
	static void beanUpdate(String mobile,String type,String game){
	//	System.out.println("");
		System.out.println("111----beanUpdate now:"+mobile);

		String sql;
		int weight=0,hight=0,fruitage=0,value;
		String bean_phase,bean_die="0";
		String mb[][] = FETBeanFightTools.getMb(mobile);

		String set[][];
        System.out.println(mb[0][2]);
		//....胜负值....
		if (game.equals("1")){//猜题更新
			sql = "SELECT SET_SERIAL,SET_ID,SET_USE,SET_WEIGHT,SET_HIGHT,SET_FRUITAGE FROM BEANSET "
		             //   0          1      2       3          4         5
			  + " WHERE SET_ID='"+mb[0][2]+"' AND SET_USE= 'test'";
			set = FETConnectionPool.query(sql,0);

		}else{//paper.....  club tiger......
			sql = "SELECT SET_SERIAL,SET_ID,SET_USE,SET_WEIGHT,SET_HIGHT,SET_FRUITAGE FROM BEANSET "
				+ " WHERE SET_ID='"+mb[0][2]+"' AND SET_USE= 'lose'";
		 	set = FETConnectionPool.query(sql,0);
		}


        //....过关值.....
		sql = "SELECT SET_SERIAL,SET_ID,SET_USE,SET_WEIGHT,SET_HIGHT,SET_FRUITAGE FROM BEANSET "
			+ " WHERE SET_ID='"+mb[0][2]+"' AND SET_USE= 'level'";
		String level[][] = FETConnectionPool.query(sql,0);

        //....降级值.....
		sql = "SELECT SET_SERIAL,SET_ID,SET_USE,SET_WEIGHT,SET_HIGHT,SET_FRUITAGE FROM BEANSET "
			+ " WHERE SET_ID='"+mb[0][2]+"' AND SET_USE= 'die'";
		String die[][] = FETConnectionPool.query(sql,0);

		//....各关起始值....
		sql = "SELECT SET_SERIAL,SET_ID,SET_USE,SET_WEIGHT,SET_HIGHT,SET_FRUITAGE FROM BEANSET "
			+ " WHERE SET_ID='"+mb[0][2]+"' AND SET_USE= 'default'";
		String first[][] = FETConnectionPool.query(sql,0);

      //  System.out.println("0.bean_phase:"+mb[0][6]+" bean_die:"+mb[0][7]+" bean_value:"+mb[0][3]+"~"+mb[0][4]+"~"+mb[0][5]);

		bean_phase = mb[0][6];
		weight = Integer.parseInt(mb[0][3]);
		hight = Integer.parseInt(mb[0][4]);
		fruitage = Integer.parseInt(mb[0][5]);
		//....phase....w...
		if (mb[0][6].equals("w")){
			if (type.equals("+")){
				weight += Integer.parseInt(set[0][3]);
			    //.....升级?......
				if (weight>Integer.parseInt(level[0][3])){
					weight = 0;
					hight = Integer.parseInt(first[0][4]);
					bean_phase = "h";
				}
			}else{
				weight -= Integer.parseInt(set[0][3]);
				//...Game Over??....
				if (weight<Integer.parseInt(die[0][3])){
					bean_die = "1";
				}

			}
		//....phase....h...
		}else if (mb[0][6].equals("h")){
			if (type.equals("+")){
				hight += Integer.parseInt(set[0][4]);
				//.....升级?......
				if (hight>Integer.parseInt(level[0][4])){
					hight = 0;
					fruitage = Integer.parseInt(first[0][5]);
					bean_phase = "f";
				}
			}else{
				hight -= Integer.parseInt(set[0][4]);
				//.....降级?......
				if (hight<Integer.parseInt(die[0][4])){
					hight = 0;
					weight = Integer.parseInt(level[0][3]);
					bean_phase = "w";
				}
			}

		}else if (mb[0][6].equals("f")){
			fruitage = Integer.parseInt(mb[0][5]);
			if (type.equals("+")){
				fruitage += Integer.parseInt(set[0][5]);
				//.....升级?......
				if (fruitage>Integer.parseInt(level[0][5])){//winner
				}
			}else{
				fruitage -= Integer.parseInt(set[0][5]);
				//.....降级?......
				if (fruitage<Integer.parseInt(die[0][5])){
					fruitage = 0;
					hight = Integer.parseInt(level[0][4]);
					bean_phase = "h";
				}
			}


		}else{
			System.out.println("bean_phase exception");
		}

	//	System.out.println("bean_phase:"+bean_phase+" bean_die:"+bean_die+" bean_value:"+weight+"~"+hight+"~"+fruitage);
		sql = "UPDATE BEANMB SET BEAN_WEIGHT="+weight+",BEAN_HIGHT="+hight+",BEAN_FRUITAGE="+fruitage+","
		    + "BEAN_PHASE='"+bean_phase+"',BEAN_DIE='"+bean_die+"' WHERE MEMBER_MOBILE='"+mobile+"'";
		String aaa = FETConnectionPool.execut(sql);

		//update bean_score
		FETBean.updateScore(mobile);

		System.out.println("End update ");

	}

	/**
    剪刀石头布
	决胜
	*/
	static String beanFinger(String user1,String ans1,String user2,String ans2){
		System.out.println("112----beanFinger:"+user1+"~"+user2);
		System.out.println("112----beanFinger:"+ans1+"~"+ans2);
		int intuse1,intuse2;
		String winner;
		//int scissor,stone,paper;
		String sql;
		//scissor=1,stone=2,paper=3
		sql = "SELECT COM_SERIAL,COM_NAME,COM_CODE,COM_STEP,COM_VALUE FROM BEANCOM "
		    + " WHERE COM_SERIAL=16 OR COM_SERIAL=17 OR COM_SERIAL=18 ORDER BY COM_SERIAL";
		String com[][] = FETConnectionPool.query(sql,0);

		//scissor = Integer.parseInt(com[0][4]);
		//stone   = Integer.parseInt(com[1][4]);
		//paper   = Integer.parseInt(com[2][4]);
		//System.out.println(com[0][2]);
		//System.out.println(com[1][2]);
		//System.out.println(com[2][2]);

		//if (ans1.equals(com[0][2].substring(2))){
		if (ans1.equals(com[0][2])){
			intuse1 =1;
		//}else if (ans1.equals(com[1][2].substring(2))){
		}else if (ans1.equals(com[1][2])){
			intuse1 =2;
		}else{
			intuse1 =3;
		}
		System.out.println("ans1:"+intuse1);
		//if (ans2.equals(com[0][2].substring(2))){
		if (ans2.equals(com[0][2])){
			intuse2 =1;
		//}else if (ans2.equals(com[1][2].substring(2))){
		}else if (ans2.equals(com[1][2])){
			intuse2 =2;
		}else{
			intuse2 =3;
		}
		System.out.println("ans2:"+intuse2);
	    if (intuse1==intuse2){
			winner = "";
		}else{
			intuse1 += 1;
			if (intuse1>3){
				intuse1 -= 3;
			}
		    if (intuse1==intuse2){//user1 lose,user2 win
				winner=user2;
			}else{//user1 win,user lose
				winner=user1;
			}
		}
		System.out.println("End winner:"+winner);
		return winner;
	}

	/**
	棒打老虎鸡吃虫
	决胜
	*/
	static String beanFinger2(String user1,String ans1,String user2,String ans2){
		System.out.println("113----beanFinger:"+user1+"~"+user2);
		System.out.println("113----beanFinger:"+ans1+"~"+ans2);
		int intuse1,intuse2;
		String winner;
		String sql;
		int com_serial[] = {19,20,21,22}; //command list
		String com[] = FETBeanTools.getCom(com_serial);

	/*	if (ans1.equals(com[0].substring(2))){
			intuse1 =1;
		}else if (ans1.equals(com[1].substring(2))){
			intuse1 =2;
		}else if (ans1.equals(com[2].substring(2))){
			intuse1 =3;
		}else{
			intuse1 =4;
		}
		*/
		if (ans1.equals(com[0])){
			intuse1 =1;
		}else if (ans1.equals(com[1])){
			intuse1 =2;
		}else if (ans1.equals(com[2])){
			intuse1 =3;
		}else{
			intuse1 =4;
		}
		System.out.println("ans1:"+intuse1);
	/*	if (ans2.equals(com[0].substring(2))){
			intuse2 =1;
		}else if (ans2.equals(com[1].substring(2))){
			intuse2 =2;
		}else if (ans2.equals(com[2].substring(2))){
			intuse2 =3;
		}else{
			intuse2 =4;
		}
		*/
		if (ans2.equals(com[0])){
			intuse2 =1;
		}else if (ans2.equals(com[1])){
			intuse2 =2;
		}else if (ans2.equals(com[2])){
			intuse2 =3;
		}else{
			intuse2 =4;
		}
		System.out.println("ans2:"+intuse2);
	    if (intuse1==intuse2){
			winner = "";
		}else if ((intuse1+2)==intuse2){
			winner = "";
		}else{
			if ((intuse1+2)>4){
				if ((intuse1-4)==intuse2){
					winner="";
				}
			}
			if ((intuse1+1)>4){
				if ((intuse1-4+1)==intuse2){
					winner=user1;
				}else{
					winner=user2;
				}
			}else{
				if ((intuse1+1)==intuse2){
					winner=user1;
				}else{
					winner=user2;
				}
			}
		}
		System.out.println("End winner:"+winner);
		return winner;
	}
}

