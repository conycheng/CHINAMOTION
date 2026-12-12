/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package Ghost;

import com.pocketnet.common.util.*;
public class FetGhostMain extends Thread{
        static String  org=null;
        static String  gameCode=null;
        static String  phoneId = "";
        static String  action = "";
        public FetGhostMain(String mobile,String msg,String org,String gameCode){
          this.org = org;
          this.gameCode = gameCode;
          this.phoneId = mobile;
          this.action = msg;
        }
        public void run(){
          sendMessage(this.org,this.phoneId,this.action,this.gameCode);

        }
	public static void sendMessage(String org,String mobile,String command,String gameCode){

                org=org;
		String sql="";
		String go="";
		String message ="";
		String text="";
		gameCode =gameCode;
		String time[] = TimeTools.getDate();
		String currentTime =time[0]+"/"+time[1]+"/"+time[2]+"/"+time[4]+"/"+time[5]+"/00";
		System.out.println("text test"+FetGhostTools.getCmd(1));
		System.out.println("command="+command);
		if (command.length()>6){
			text = command.substring(6,command.length());
			command = command.substring(0,6);
			System.out.println("command="+command);
			System.out.println("text="+text);
			sql = "UPDATE GHOST SET GHOST_ACTION='"+command+"',GHOST_DATE='"+currentTime+"' WHERE MB_MOBILE='"+mobile+"'";
			go = FETConnectionPool.execut(sql);
			text = text +"回复请按"+FetGhostTools.getCmd(1)+"+文字";
			FetGhostTools.sendText(mobile,text,gameCode,command);
		}else{

			boolean isCorrect = true;
			isCorrect = FetGhostTools.checkCommand(command);

			System.out.println("isCorrect="+isCorrect);

			boolean ismb = true;
			ismb = FetGhostTools.isMember(mobile);

			System.out.println("isMember="+ismb);
			if (isCorrect){
				if(!ismb){
					FetGhostTools.insertMember(mobile);
				}
				message = getMessage(mobile,command);
				System.out.println("message="+message);
				FETTools.smsOutLog(mobile,message,gameCode);
			}else{
				FETTools.commandException(mobile,gameCode);
				System.out.println("error=xx"+message);

			}
		}

	}




	public static String getMessage(String mobile,String command){

		String sql="";
		String go="";
		String message ="";

		String time[] = TimeTools.getDate();
		String currentTime =time[0]+"/"+time[1]+"/"+time[2]+"/"+time[4]+"/"+time[5]+"/00";


		sql = "UPDATE GHOST SET GHOST_ACTION='"+command+"',GHOST_DATE='"+currentTime+"' WHERE MB_MOBILE='"+mobile+"'";
		go = FETConnectionPool.execut(sql);

		FetGhostData.getSetupMessage(command,mobile);


		sql = "SELECT GHOST_STATUS,ENEMY_MOBILE FROM GHOST WHERE MB_MOBILE='"+mobile+"'";
		String status[][] = FETConnectionPool.query(sql,0);

		boolean isOnline = false;

		if (status.length>0){
			//------------------1人对战----------------------
			if (status[0][0].equals("N")){

				message = FetGhostData.getSingleMessage(command,mobile);
				//System.out.println("getSingleMessage");

			//------------------等待搓和---------------------
			}else if (status[0][0].equals("W")){
				isOnline = FetGhostTools.checkOnline(status[0][1]);
				if (isOnline){
					message = FetGhostData.getWaitMessage(command,mobile);
					//System.out.println("getWaitMessage");
				}else{
					sql = "UPDATE GHOST SET GHOST_STATUS='N' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+status[0][1]+"'";
					go=FETConnectionPool.execut(sql);
					message = "对方没有响应喔!(回主选单按"+FetGhostTools.getCmd(2)+")";
				}
			//------------------两家对战---------------------
			}else if (status[0][0].equals("Y")){
				isOnline = FetGhostTools.checkOnline(status[0][1]);
				if (isOnline){
					message = FetGhostData.getFightMessage(command,mobile,status[0][1]);
					//System.out.println("getFightMessage");
				}else{
					sql = "UPDATE GHOST SET GHOST_STATUS='N' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+status[0][1]+"'";
					go=FETConnectionPool.execut(sql);
					message = "对方没有响应喔!(回主选单按"+FetGhostTools.getCmd(2)+")";
				}
			}

		}
		if (message.equals(""))
			message ="您输入错误的指令喔！";
		message=FetGhostTools.to88591(message);
		return message;
	}


}

