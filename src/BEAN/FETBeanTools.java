/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package BEAN;
class FETBeanTools{

	//get all command
	public static String[][] getCom(){
		String sql = "SELECT COM_SERIAL,COM_CODE,COM_STEP FROM BEANCOM ORDER BY COM_SERIAL";
		return FETConnectionPool.query(sql,0);
	}

	//get list command
	public static String[] getCom(int serial[]){

		String sql = "SELECT COM_SERIAL,COM_NAME,COM_CODE,COM_STEP FROM BEANCOM ORDER BY COM_SERIAL";
		String com[][] = FETConnectionPool.query(sql,0);
		if (serial.length<1){
			String[] coms={"Error"};
			return coms;
		}

		String[] coms=new String[serial.length];
		for (int i=0;i<serial.length ;i++ ){
			coms[i] = com[serial[i]-1][2];
		}
		com = null;
		return coms;
	}

	/**
	get user information
	*/
	public static String[][] getMb(String mobile){
		String sql = "SELECT BEAN_SERIAL,MEMBER_MOBILE,BEAN_BELONG,BEAN_WEIGHT,BEAN_HIGHT,BEAN_FRUITAGE,BEAN_PHASE,BEAN_DIE FROM BEANMB"
			               //    0             1           2           3            4          5             6          7
			+ " WHERE MEMBER_MOBILE ='"+mobile+"'";
		return FETConnectionPool.query(sql,0);
	}

	public static String FETBeanTxt1(){
		int com_serial[] = {16,17,18,30,19,20,21,22}; //command list
		String com[] = FETBeanTools.getCom(com_serial);
		String content;
		content = "重新搜寻对手请按"+com[0]+",进行长大考验请按"+com[1];
		com_serial = null;
		com = null;
		return FETTools.charConvert(content);
	}



	/**
	比赛输入
	*/
	public static String FETBeanTxt3(int item){
		int com_serial[] = {16,17,18,30,19,20,21,22}; //command list
		String com[] = FETBeanTools.getCom(com_serial);
		String content;
		if (item==1){
			content = "比赛猜拳,剪刀(按"+com[0]+"),石头(按"+com[1]+"),布(按"+com[2]+")";
		}else{
			content = "比赛棒打老虎鸡吃虫,棒子按"+com[4]+",老虎按"+com[5]+",鸡按"+com[6]+",虫按"+com[7]+"";
		}
		com_serial = null;
		com = null;
		return FETTools.charConvert(content);
	}

	/**
	发送战帖文字
	*/
	public static String beanFightCardTxt(String mobile,String type,String direct){
		String content;
		int com_serial[] = {14,15}; //command list
		String com[] = FETBeanTools.getCom(com_serial);
		if (type.equals("1")){
			content = FETTools.charConvert("战帖!小豆,别窝在温室里,够胆的话,跳出来和我比赛.超级酷豆,"+ FETBean.getNickName(mobile)
					 + ",同意请按"+com[0]+",不同意请按"+com[1]);
		}else{
			if(direct.length()>1)	content = FETTools.charConvert(direct.substring(2) +",同意请按"+com[0]+",不同意请按"+com[1]);
			else content = FETTools.charConvert("同意请按"+com[0]+",不同意请按"+com[1]);
		}
		return content;
	}
}

