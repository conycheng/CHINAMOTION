/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package penguin;
import java.io.*;
import java.util.*;
import java.net.*;

class FETBeanFightTools{

	/**
	get user information
	获得玩家信息
	*/
	public static String[][] getMb(String mobile){
		String sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE,MEMBER_NICK FROM BEANMB"
			               //    0             1           2           3            4          5             6          7        8
			+ " WHERE MEMBER_MOBILE ='"+mobile+"'";
		return FETConnectionPool.query(sql,0);
	}

	/**
	get user information
	指定玩家信息
	*/
	public static String[][] getMb2(String mobile){
		String sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE,MEMBER_NICK FROM BEANMB"
			               //    0             1           2           3            4          5             6          7         8
			+ " WHERE MEMBER_MOBILE ='"+mobile+"' OR MEMBER_NICK='"+mobile+"'";
		return FETConnectionPool.query(sql,0);
	}

	/**
	nickname convert to mobile
	*/
	public static String nickConvertMobile(String mobile,String nick){
		String mobile_nick=nick;
		String sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE,MEMBER_NICK FROM BEANMB"
			               //    0             1           2           3            4          5             6          7         8
			+ " WHERE MEMBER_MOBILE ='"+mobile+"'";
		String mb[][] = FETConnectionPool.query(sql,0);
		if(mb.length>0){
		}else{
			sql =  sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE,MEMBER_NICK FROM BEANMB"
			                   //    0             1           2           3            4          5             6          7         8
			+ " WHERE MEMBER_NICK ='"+mobile+"'";
			String mb2[][] = FETConnectionPool.query(sql,0);
			if(mb2.length>0){
				mobile_nick = mb[0][8];
			}
		}
		return mobile_nick;
	}


	/**
	get fight list
	寻找对手
	*/
	public static String getFightList2(String mobile,String bean_phase){
		System.out.println("1----getFightList"+mobile);
		String sql;
		String fight_size="computer";
	//	sql = "SELECT LOGIN_SERIAL,MEMBER_MOBILE,LOGIN_DATE,BEAN_PHASE FROM BEANLOGIN "
	//	    + " WHERE LOGIN_DATE>'"+beanAddDate(-120)+"' AND BEAN_PHASE='"+bean_phase+"' AND MEMBER_MOBILE != '"+mobile+"' ";

		sql = "SELECT A.LOGIN_SERIAL,A.MEMBER_MOBILE,A.LOGIN_DATE,A.BEAN_PHASE FROM BEANLOGIN A,BEANMB B "
		    + " WHERE A.LOGIN_DATE>'"+beanAddDate(-240)+"' AND A.BEAN_PHASE='"+bean_phase+"' AND A.MEMBER_MOBILE != '"+mobile+"' "
			+ " AND B.BEAN_FIGHT='1' AND A.MEMBER_MOBILE=B.MEMBER_MOBILE ORDER BY A.LOGIN_SERIAL DESC";

		//System.out.println(sql);

		String list[][] = FETConnectionPool.query(sql,20);
		if (list.length>0){
			for (int i=0;i<list.length ;i++ ){
				//System.out.println("");
				//System.out.println("search list:"+i);
				sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,FIGHT_KIND "
					    //    0            1          2            3            4          5          6         7             8
				+ " FIGHT_ANS1,FIGHT_ANS2 FROM BEANFIGHT"
				+ " WHERE (MEMBER_MOBILE='"+list[i][1]+"' OR FIGHT_SIDE='"+list[i][1]+"') AND (FIGHT_STATUS='0' OR FIGHT_STATUS='1' OR FIGHT_STATUS='7')";
				String fighter[][] = FETConnectionPool.query(sql,0);
			    if (fighter.length==0){
					fight_size = list[i][1];
					break;
				}
			}
		}

		if (fight_size.equals("computer")){
			beanMatchFightComputer(mobile);
		}else{
			beanMatchFight(mobile,fight_size);
		}
		System.out.println("fight_size:"+fight_size);
		list=null;
		return fight_size;
	}

	/**
	get fight list
	寻找对手(第二种)
	*/
	public static String getFightList(String mobile,String bean_phase){
		System.out.println("1.1----getFightList2:"+mobile);
		String sql;
		String fight_size="computer";
		int frequency=10;//search frequency
		int last_serial = 0;
		int start_serial = 0;

		String mb[][] = getMb(mobile);

		sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE FROM BEANMB ORDER BY BEAN_SERIAL DESC";
			        //    0             1           2           3            4          5             6          7
		String last[][] = FETConnectionPool.query(sql,1);
		if(last.length>0){
			last_serial = Integer.parseInt(last[0][0]);
		}



		start_serial = (int)(Math.random()*last_serial)+1;
		//System.out.println("start_serial:"+start_serial);

		sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE FROM BEANMB"
			        //    0             1           2           3            4          5             6          7
		//	+ " WHERE BEAN_PHASE='"+mb[0][6]+"' AND BEAN_DIE='0' AND BEAN_FIGHT = '1' AND BEAN_SERIAL>="+start_serial;
			+ " WHERE                               BEAN_DIE='0' AND BEAN_FIGHT = '1' AND BEAN_SERIAL>="+start_serial;
		String list[][] = FETConnectionPool.query(sql,5);

		//System.out.println("....list:"+list.length);

		//if (list.length>4){
			for (int i=0;i<list.length ;i++ ){
				//System.out.println("");
				//System.out.println("search list:"+i);
			//	int er = (((int)(Math.random()*(1000*list.length))%list.length));
				sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,FIGHT_KIND "
					    //    0            1          2            3            4          5          6         7             8
				+ " FIGHT_ANS1,FIGHT_ANS2 FROM BEANFIGHT"
			//	+ " WHERE (MEMBER_MOBILE='"+list[er][1]+"' OR FIGHT_SIDE='"+list[er][1]+"') AND (FIGHT_STATUS='0' OR FIGHT_STATUS='1' OR FIGHT_STATUS='7')";
				+ " WHERE (MEMBER_MOBILE='"+list[i][1]+"' OR FIGHT_SIDE='"+list[i][1]+"') AND (FIGHT_STATUS='0' OR FIGHT_STATUS='1' OR FIGHT_STATUS='7')";
				String fighter[][] = FETConnectionPool.query(sql,0);
			    if (fighter.length==0){
					fight_size = list[i][1];
					break;
				}
			}
		//}

		if (fight_size.equals("computer")){
			beanMatchFightComputer(mobile);
		}else{
			beanMatchFight(mobile,fight_size);
		}
		System.out.println("fight_size:"+fight_size);
		list=null;
		return fight_size;
	}


	/**
	get matchfightcomputer
	计算机对战
	*/
	static void beanMatchFightComputer(String mobile){//with computer
		System.out.println("2----beanMatch with computer");
		String sql,content,receiver="computer";
		int fight_serial,fight_room,ans2;
		//sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM FROM BEANFIGHT ORDER BY FIGHT_SERIAL DESC";
		sql = "SELECT MAX(FIGHT_SERIAL) FROM BEANFIGHT";
		String serials[][] = FETConnectionPool.query(sql,1);
		if (serials.length==0||serials[0][0].equals(" ")){
			fight_serial=1;
			fight_room = 1;
		}else{
			fight_serial = Integer.parseInt(serials[0][0])+1;
			fight_room = fight_serial;
		}

		int item = (((int)(Math.random()*300))%2)+1;

		if (item==1){
			ans2 = (((int)(Math.random()*300))%3)+16;
		}else{
		//}else if(item==2){
			ans2 =(((int)(Math.random()*400))%4)+19;
		}

		int com_serial[] = {16,17,18,ans2,19,20,21,22}; //command list
		String com[] = FETBeanTools.getCom(com_serial);

		if (item==1){
			content = "变色擂台上没有对手,计算机对战,比赛猜拳,剪刀(按"+com[0]+"),石头(按"+com[1]+"),布(按"+com[2]+")";
			ans2 = (((int)(Math.random()*300))%3)+16;
		//}else if (item==2){
		}else{
			content = "变色擂台上没有对手,计算机对战,比赛棒打老虎鸡吃虫,棒子(按"+com[4]+"),老虎(按"+com[5]+"),鸡(按"+com[6]+",虫(按"+com[7]+")";
			ans2 = (((int)(Math.random()*400))%4)+19;
		}

		System.out.println("insert 1000*--");
		sql = "INSERT INTO BEANFIGHT(FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,FIGHT_KIND,FIGHT_ANS2)"
		                           //      0           1          2            3            4          5          6         7
			//+ "VALUES("+fight_serial+","+fight_room+",1,'"+mobile+"','"+FETBean.beanDate()+"','"+FETBean.beanDate()+"','1','"+receiver+"','"+item+"','"+com[3].substring(2)+"')";
			+ "VALUES("+fight_serial+","+fight_room+",1,'"+mobile+"','"+FETBean.beanDate()+"','"+FETBean.beanDate()+"','1','"+receiver+"','"+item+"','"+com[3]+"')";
		String aaa = FETConnectionPool.execut(sql);
		content = FETTools.charConvert(content);
		FETBean.beanSend(mobile,content);
		com = null;
		System.out.println(content);
		System.out.println("End match with computer");
	}

	/**
	get matchfight
	match玩家对战
	*/
	static void beanMatchFight(String sender,String receiver){
		System.out.println("3----beanMatch sender:"+sender+ " receiver:"+receiver);
		String sql ;
		int fight_serial,fight_room;
		//sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM FROM BEANFIGHT ORDER BY FIGHT_SERIAL DESC";
		sql = "SELECT MAX(FIGHT_SERIAL) FROM BEANFIGHT";
		String serials[][] = FETConnectionPool.query(sql,1);
		System.out.println(serials.length);

		if (serials.length==0||serials[0][0].equals(" "))
		{
			fight_serial=1;
			fight_room = 1;
		}else{
			fight_serial = Integer.parseInt(serials[0][0])+1;
			fight_room = Integer.parseInt(serials[0][0])+1;
		}

		System.out.println("fight_serial="+fight_serial);
		int item = (((int)(Math.random()*300))%2)+1;
		System.out.println("insert 1005*--");
		sql = "INSERT INTO BEANFIGHT(FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,FIGHT_KIND)"
		                           //      0           1          2            3            4          5          6         7
			+ "VALUES("+fight_serial+","+fight_room+",1,'"+sender+"','"+FETBean.beanDate()+"','"+FETBean.beanDate()+"','7','"+receiver+"','"+item+"')";
		String aaa = FETConnectionPool.execut(sql);
		System.out.println("End beanMatch");
	}

	/**
	准备对战时
	例外处理
	未在对战中....return true
	else ....return false
	*/
	static boolean beanCheckFight(String mobile){
			System.out.println("4----beanCheckFight:"+mobile);
			String sql,content="";
			boolean check=true;

			sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,FIGHT_KIND, "
					     //    0            1          2            3            4          5          6            7             8
				+ " FIGHT_ANS1,FIGHT_ANS2,FIGHT_CARD FROM BEANFIGHT"
				       // 9          10		  11
				+ " WHERE (MEMBER_MOBILE='"+mobile+"' OR FIGHT_SIDE='"+mobile+"') AND (FIGHT_STATUS='0' OR FIGHT_STATUS='1' OR FIGHT_STATUS='7')";
			String fighter[][] = FETConnectionPool.query(sql,0);

			System.out.println("fight list:"+fighter.length);

			//....未在对战中....
			if (fighter.length==0){
				System.out.println("no fighting");
				return true;
			}
			System.out.println("Fight_serial:"+fighter[0][0]);

			//....等待对战..对战中....
			int com_serial[] = {24,5,29,30}; //command list
			String com[] = FETBeanTools.getCom(com_serial);

			System.out.println("fighter0:"+fighter[0][3]);
			System.out.println("fighter1:"+fighter[0][7]);

			if (fighter.length!=1){
				System.out.println("Execptoin fighter:"+fighter.length);
				check = false;
			}else if (fighter[0][6].equals("7")){//发送战帖中
				if (mobile.equals(fighter[0][7])){//被收者
					content = FETTools.charConvert("等待"+FETBean.getNickName(fighter[0][3])+"发送战帖");
				}else{//发送者
					content = FETTools.charConvert("对手:"+FETBean.getNickName(fighter[0][7])+",豆子大战一触及发,发战帖心战喊话"
					        + com[2]+"(战帖文字25字以内),二话不说直接对战"+com[3]);
				}
				FETBean.beanSend(mobile,content);
				System.out.println(content);
				check = false;
			}else if (fighter[0][6].equals("0")){//等待回复中
				if (mobile.equals(fighter[0][7])){//被收者
					if (fighter[0][11].equals(" ")){
						FETBeanTools.beanFightCardTxt(fighter[0][3],"1","");
					}else{
						FETBeanTools.beanFightCardTxt(fighter[0][3],"2",fighter[0][11]);
					}
				}else{//发送者
					System.out.println("Wait fighting now status = 0 :"+mobile);
				    content = FETTools.charConvert("等待玩家"+FETBean.getNickName(fighter[0][7])+"回复,重新搜寻对手请按"+com[0]+",进行长大考验请按"+com[1]);
				}

			}else if (fighter[0][6].equals("1")){//对战中
				check = false;
				//自己未输入
				if ((fighter[0][9].equals(" ")&&fighter[0][3].equals(mobile))||(fighter[0][10].equals(" ")&&fighter[0][7].equals(mobile))){
						System.out.println("-----99");
						content = FETBeanTools.FETBeanTxt3(Integer.parseInt(fighter[0][8]))
								+ FETTools.charConvert(",重新搜寻对手按"+com[0]+",长大考验请按"+com[1]);
				//对手未输入
				}else if ((fighter[0][9].equals(" ")&&!fighter[0][3].equals(mobile))||(fighter[0][10].equals(" ")&&!fighter[0][7].equals(mobile))){
						System.out.println("100");
						if (mobile.equals(fighter[0][3])){
							content = FETTools.charConvert("等待玩家"+FETBean.getNickName(fighter[0][7])+"回复,重新搜寻对手请按"+com[0]+",进行长大考验请按"+com[1]);
						}else{
							content = FETTools.charConvert("等待玩家"+FETBean.getNickName(fighter[0][3])+"回复,重新搜寻对手请按"+com[0]+",进行长大考验请按"+com[1]);
						}
				}
				System.out.println("one play2001");
				FETBean.beanSend(mobile,content);
				System.out.println(content);
			}else{//exception
				check = true;
				System.out.println("beanCheckFight Expception");
			}
			System.out.println("End beanCheckFight:");

			return check;
	}

	/**
	指定玩家
	*/
	static boolean beanCheckAssign(String mobile,String mobile2){
			System.out.println("5----beanCheckAssign"+mobile);
			String sql,content;
			boolean check=true;
			sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,FIGHT_KIND "
					    //    0            1          2            3            4          5          6         7             8
				+ " FIGHT_ANS1,FIGHT_ANS2 FROM BEANFIGHT"
				+ " WHERE (MEMBER_MOBILE='"+mobile+"' OR FIGHT_SIDE='"+mobile+"') AND (FIGHT_STATUS='0' OR FIGHT_STATUS='1' OR FIGHT_STATUS='7')";
			String fighter[][] = FETConnectionPool.query(sql,0);

			sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,FIGHT_KIND "
					    //    0            1          2            3            4          5          6         7             8
				+ " FIGHT_ANS1,FIGHT_ANS2 FROM BEANFIGHT"
				+ " WHERE (MEMBER_MOBILE='"+mobile2+"' OR FIGHT_SIDE='"+mobile2+"') AND (FIGHT_STATUS='0' OR FIGHT_STATUS='1' OR FIGHT_STATUS='7')";
			String fighter2[][] = FETConnectionPool.query(sql,0);
			if (fighter2.length>=1){
				check = false;
				content = FETTools.charConvert("玩家"+FETBean.getNickName(mobile2)+"对战中,请稍后再挑战");
				FETBean.beanSend(mobile,content);
				System.out.println(content);
			}else if (fighter.length>=1){
				check = false;
				content = FETTools.charConvert("对战中,请稍后再挑战");
				FETBean.beanSend(mobile,content);
				System.out.println(content);
			}
			System.out.println("check result:"+check);
			return check;
	}

	/**
	发送战帖之
	取得对手信息
	*/
	static String getFightCardSide(String mobile){
		System.out.println("6----getFightSide"+mobile);
		String sql;
		sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,FIGHT_KIND "
			    	    //    0            1          2            3            4          5          6         7             8
				+ " FIGHT_ANS1,FIGHT_ANS2 FROM BEANFIGHT"
				+ " WHERE MEMBER_MOBILE='"+mobile+"' AND FIGHT_STATUS='7'";
		String fighter[][] = FETConnectionPool.query(sql,0);
		if (fighter.length==1){
			return fighter[0][7];
		}else{
			return "";
		}
	}

	/**
	清除对战纪录over two hours
	*/
	static void beanCleanFight(){
		System.out.println("7----Update beanCleanFight");
		String sql;
		sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,FIGHT_KIND "
			    	    //    0            1          2            3            4          5          6         7             8
				+ " FIGHT_ANS1,FIGHT_ANS2 FROM BEANFIGHT"
				+ " WHERE FIGHT_DATE<'"+beanAddDate(-120)+"' AND (FIGHT_STATUS='0' OR FIGHT_STATUS='1' OR FIGHT_STATUS='7')";
		String fighter[][] = FETConnectionPool.query(sql,0);
		System.out.println("over two hour list:"+fighter.length);

		sql = "UPDATE BEANFIGHT SET FIGHT_STATUS ='5' WHERE FIGHT_DATE<'"+beanAddDate(-120)+"' AND (FIGHT_STATUS='0' OR FIGHT_STATUS='1' OR FIGHT_STATUS='7')";
		String aaa = FETConnectionPool.execut(sql);
		System.out.println("End beanCleanFight");
	}


	/**
	取消对战
	If FIGHT_STATUS ='0' or '1'
	Else FIGHT_STATUS ='7'
	Then
	Update FIGHT_STATUS ='6'
	*/
	static void beanCancelFight(String mobile){
		System.out.println("8----beanCancel "+mobile);
		String sql,content;

		//on fighting or wait fighting
		sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,FIGHT_KIND "
			    	    //    0            1          2            3            4          5          6         7             8
				+ " FIGHT_ANS1,FIGHT_ANS2 FROM BEANFIGHT"
				+ " WHERE (MEMBER_MOBILE='"+mobile+"' OR FIGHT_SIDE='"+mobile+"') AND (FIGHT_STATUS='0' OR FIGHT_STATUS='1')";
		String fighter[][] = FETConnectionPool.query(sql,0);
	System.out.println("cancel number:"+fighter.length);
		int com_serial[] = {11,27,5}; //command list
		String com[] = FETBeanTools.getCom(com_serial);
	System.out.println("1------:"+fighter.length);
		if (fighter.length>=1){
			for (int i=0;i<fighter.length;i++ ){
				System.out.println("");
				System.out.println("update fight_status serial is :"+fighter[i][0]);
				System.out.println("cancel:"+mobile+"&"+" "+fighter[i][7]);

				sql = "UPDATE BEANFIGHT SET FIGHT_STATUS ='6' WHERE FIGHT_SERIAL="+fighter[i][0];
				String aaa = FETConnectionPool.execut(sql);
				content = FETTools.charConvert(FETBean.getNickName(mobile)+"取消战帖!搜寻对手按"+com[0]+",指定对手按"+com[1]+",进行长大考验按"+com[2]);

				if (fighter[i][7].equals("computer")){
					FETBean.beanSend(mobile,fighter[i][3],content);
				}else{
					FETBean.beanSend(mobile,fighter[i][3],content);
					FETBean.beanSend(mobile,fighter[i][7],content);
				}
			}
		}


		//on status is 7
		sql = "SELECT FIGHT_SERIAL,FIGHT_ROOM,FIGHT_ORDER,MEMBER_MOBILE,FIGHT_MDATE,FIGHT_DATE,FIGHT_STATUS,FIGHT_SIDE,FIGHT_KIND "
			    	    //    0            1          2            3            4          5          6         7             8
				+ " FIGHT_ANS1,FIGHT_ANS2 FROM BEANFIGHT"
				+ " WHERE (MEMBER_MOBILE='"+mobile+"' OR FIGHT_SIDE='"+mobile+"') AND (FIGHT_STATUS='7')";
		String fighter2[][] = FETConnectionPool.query(sql,0);
		System.out.println("cancel number 2:"+fighter2.length);
	System.out.println("2------:"+fighter2.length);
		if (fighter2.length>=1){
			for (int i=0;i<fighter2.length;i++ ){
				System.out.println("");
				System.out.println("update fight_status serial is :"+fighter2[i][0]);
				System.out.println("cancel:"+mobile+"&"+" "+fighter2[i][7]);

				sql = "UPDATE BEANFIGHT SET FIGHT_STATUS ='6' WHERE FIGHT_SERIAL="+fighter2[i][0];
				String aaa = FETConnectionPool.execut(sql);
				content = FETTools.charConvert(FETBean.getNickName(mobile)+"取消战帖!搜寻对手按"+com[0]+",指定对手按"+com[1]+",进行长大考验按"+com[2]);

				if (fighter2[i][7].equals("computer")){
				//	FETBean.beanSend(mobile,fighter2[i][3],content);
				}else{
				//	FETBean.beanSend(mobile,fighter2[i][3],content);
				//	FETBean.beanSend(mobile,fighter2[i][7],content);
				}
			}
		}

		System.out.println("End beanCancel"+mobile);
		System.out.println("");
	}

	/**
	计算变动日期(以分钟为单位)
	输入分钟差
	输出日期
	exp:2001/05/01/12/23/55
	*/
	static String beanAddDate(int minutes){
		Calendar date = Calendar.getInstance();
		date.add(Calendar.MINUTE,minutes);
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
}

