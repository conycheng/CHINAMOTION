/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package Ghost;

public class FetGhostData{

//--------------------------------------------------------------------------------------------
	public static String getSetupMessage(String command,String mobile){
		String message="";
		String sql="";
		String go="";
		//------------游戏设定-------------
		if(command.equals(FetGhostTools.getCmd(3))){

			sql = "UPDATE GHOST SET GHOST_OPEN='Y' WHERE MB_MOBILE='"+mobile+"'";
			go=FETConnectionPool.execut(sql);
			message = "设定完成,目前您短消息是开放的状态,回上层按"+FetGhostTools.getCmd(2)+"";

		}else if(command.equals(FetGhostTools.getCmd(4))){

			sql = "UPDATE GHOST SET GHOST_OPEN='N' WHERE MB_MOBILE='"+mobile+"'";
			go=FETConnectionPool.execut(sql);
			message = "设定完成,目前您短消息是关闭的状态,回上层按"+FetGhostTools.getCmd(2)+"";

		}else if(command.equals(FetGhostTools.getCmd(5))){

			sql = "SELECT GHOST_OPEN FROM GHOST WHERE MB_MOBILE='"+mobile+"'";
			String open[][]=FETConnectionPool.query(sql,0);
			if (open.length>0){
				if(open[0][0].equals("Y"))
					message = "目前您短消息是开放的状态,回上层按"+FetGhostTools.getCmd(2)+"";
				if(open[0][0].equals("N"))
					message = "目前您短消息是关闭的状态,回上层按"+FetGhostTools.getCmd(2)+"";
			}
		}
		return message;
	}



//--------------------------------------------------------------------------------------------
	public static String getSingleMessage(String command,String mobile){

			String gameCode ="GH";
			String message="";
			String sql="";
			String go="";
			int rand =0;
			int role =0;
			//System.out.println("mobile="+mobile);
			//System.out.println("command="+command);
			role = FetGhostTools.getRoleCode(mobile);
			boolean ismb = true;
			ismb = FetGhostTools.isMember(mobile);
			//--------------第一次输入-------------
			if (command.equals(FetGhostTools.getCmd(76)) || command.equals(FetGhostTools.getCmd(2))){
				if(!ismb){
					message = "请选择你准备要扮演的角色：1.女鬼茜茜(按"+FetGhostTools.getCmd(10)+")2.书生小臣(按"+FetGhostTools.getCmd(11)+")3.道士(按"+FetGhostTools.getCmd(12)+")";
				}else{
					String roletext="";
					roletext = FetGhostTools.getLastRole(mobile);
					message = "您上次进入游戏扮演角色为"+roletext+"1.继续游戏(按"+FetGhostTools.getCmd(7)+")2.变换角色(按"+FetGhostTools.getCmd(8)+")3.游戏设定(按"+FetGhostTools.getCmd(9)+")";
				}

			//--------------zone1----------------
			}else if(command.equals(FetGhostTools.getCmd(7))){
				if (role==1){
					message = "你是靓女鬼茜茜,选择剧情:1.住古庙(道士按"+FetGhostTools.getCmd(13)+")2.飘湖心(书生按"+FetGhostTools.getCmd(14)+")3.练鬼技(女鬼按"+FetGhostTools.getCmd(14)+")4.退出游戏(按"+FetGhostTools.getCmd(6)+")";
				}else if (role==2){
					message = "你是书生小臣，选择剧情：1.住古庙(道士按"+FetGhostTools.getCmd(24)+")2.游湖心(女鬼按"+FetGhostTools.getCmd(25)+")3.阅诗经(书生按"+FetGhostTools.getCmd(26)+")4.退出游戏(按"+FetGhostTools.getCmd(6)+")";
				}else{
					message = "你是道士烟大侠,选择剧情:1.住古庙(女鬼按"+FetGhostTools.getCmd(34)+")2.帮湖心(书生按"+FetGhostTools.getCmd(34)+")3.修道法(道士按"+FetGhostTools.getCmd(35)+")4.退出游戏(按"+FetGhostTools.getCmd(6)+")";
				}
			}else if(command.equals(FetGhostTools.getCmd(8))){
				message = "请选择你准备要扮演的角色：1.女鬼茜茜(按"+FetGhostTools.getCmd(10)+")2.书生小臣(按"+FetGhostTools.getCmd(11)+")3.道士(按"+FetGhostTools.getCmd(12)+")";
			}else if(command.equals(FetGhostTools.getCmd(9))){
				message = "您可于游戏的任一流程，设定是否可被其它玩家传短消息。1.开放短消息(按"+FetGhostTools.getCmd(3)+")2.关闭短消息(按"+FetGhostTools.getCmd(4)+")3.查询简讯状态(按"+FetGhostTools.getCmd(5)+")";

			//--------------zone2----------------
			}else if(command.equals(FetGhostTools.getCmd(10))){
				sql = "UPDATE GHOST SET GHOST_ROLE=1 WHERE MB_MOBILE='"+mobile+"'";
				go=FETConnectionPool.execut(sql);
				message = "你是靓女鬼茜茜,选择剧情:1.住古庙(道士按"+FetGhostTools.getCmd(13)+")2.飘湖心(书生按"+FetGhostTools.getCmd(14)+")3.练鬼技(女鬼按"+FetGhostTools.getCmd(15)+")4.退出游戏(按"+FetGhostTools.getCmd(6)+")";
			}else if(command.equals(FetGhostTools.getCmd(11))){
				sql = "UPDATE GHOST SET GHOST_ROLE=2 WHERE MB_MOBILE='"+mobile+"'";
				go=FETConnectionPool.execut(sql);
				message = "你是书生小臣，选择剧情：1.住古庙(道士按"+FetGhostTools.getCmd(24)+")2.游湖心(女鬼按"+FetGhostTools.getCmd(25)+")3.阅诗经(书生按"+FetGhostTools.getCmd(26)+")4.退出游戏(按"+FetGhostTools.getCmd(6)+")";
			}else if(command.equals(FetGhostTools.getCmd(12))){
				sql = "UPDATE GHOST SET GHOST_ROLE=3 WHERE MB_MOBILE='"+mobile+"'";
				go=FETConnectionPool.execut(sql);
				message = "你是道士烟大侠,选择剧情:1.住古庙(女鬼按"+FetGhostTools.getCmd(34)+")2.游湖心(书生按"+FetGhostTools.getCmd(35)+")3.修道法(道士按"+FetGhostTools.getCmd(36)+")4.退出游戏(按"+FetGhostTools.getCmd(6)+")";

			//--------------zone3----------------
			}else if(command.equals(FetGhostTools.getCmd(13))){
				message = "1.选择和其它玩家对战(按"+FetGhostTools.getCmd(16)+")2.选择和上次玩家对战(按"+FetGhostTools.getCmd(17)+")3.选择和计算机玩家对战(按"+FetGhostTools.getCmd(18)+")";
			}else if(command.equals(FetGhostTools.getCmd(14))){
				message = "1.选择和其它玩家对战(按"+FetGhostTools.getCmd(19)+")2.选择和上次玩家对战(按"+FetGhostTools.getCmd(20)+")3.选择和计算机玩家对战(按"+FetGhostTools.getCmd(21)+")";
			}else if(command.equals(FetGhostTools.getCmd(15))){
				message = "女鬼茜茜,出生于贫寒家庭,从小被卖给王大户家,作为童养媳,但年届50之王大户竟垂涎于茜茜美色,强行污染了年仅18年华的茜茜,继续按"+FetGhostTools.getCmd(22)+"";
			}else if(command.equals(FetGhostTools.getCmd(22))){
				message = "之后更将茜茜转卖给醉香楼,可怜的茜茜被妓院里的老鸨强迫必须接客,常常是被凌辱的体无完肤,茜茜再也无法忍受这种非人生活,继续按"+FetGhostTools.getCmd(23)+"";
			}else if(command.equals(FetGhostTools.getCmd(23))){
				message = "于是于20岁那年,在古庙外的树上自尽身亡,但茜茜悲惨的命运在此更甚,死后被山精姥姥控制,被逼须吸人阳气(回上层按"+FetGhostTools.getCmd(6)+")";

			}else if(command.equals(FetGhostTools.getCmd(16))){
				String enemyMobile = FetGhostTools.searchPlayer(3,mobile);
				if (enemyMobile.equals("0")){
					message ="未搜寻到任何其它玩家1.选择和上次玩家对战(按"+FetGhostTools.getCmd(17)+")2.选择和计算机玩家对战(按"+FetGhostTools.getCmd(18)+")";
				}else{
					message ="已搜寻到其它玩家，等待对方响应中请稍后!";
					sql = "UPDATE GHOST SET GHOST_STATUS='W' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+enemyMobile+"'";
					FetGhostTools.enemyMatchAction(mobile,enemyMobile,gameCode,sql);
				}
			}else if(command.equals(FetGhostTools.getCmd(17))){
				String lastEnemyMobile = FetGhostTools.searchLastPlayer(3,mobile);
				if (lastEnemyMobile.equals("0")){
					message ="未搜寻到上次其它玩家1.选择和任何玩家对战(按"+FetGhostTools.getCmd(16)+")2.选择和计算机玩家对战(按"+FetGhostTools.getCmd(18)+")";
				}else{
					message ="已搜寻到上次玩家，等待对方响应中请稍后！";
					sql = "UPDATE GHOST SET GHOST_STATUS='W' WHERE MB_MOBILE='"+mobile+"'"+" OR MB_MOBILE='"+lastEnemyMobile+"'";
					FetGhostTools.enemyMatchAction(mobile,lastEnemyMobile,gameCode,sql);
				}
			}else if(command.equals(FetGhostTools.getCmd(18))){
				message = "道士碍我好事,施展鬼技与道士斗法:1.甩长绢(按GH6A)2.藏匿障眼法(按GH6B)3.求救(按GH6C)";

			}else if(command.equals(FetGhostTools.getCmd(19))){
				String  enemyMobile = FetGhostTools.searchPlayer(2,mobile);
				if (enemyMobile.equals("0")){
					message ="未搜寻到任何其它玩家1.选择和上次玩家对战(按"+FetGhostTools.getCmd(20)+")2.选择和计算机玩家对战(按"+FetGhostTools.getCmd(21)+")";
				}else{
					message ="已搜寻到其它玩家，等待对方响应中请稍后!";
					sql = "UPDATE GHOST SET GHOST_STATUS='W' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+enemyMobile+"'";
					FetGhostTools.enemyMatchAction(mobile,enemyMobile,gameCode,sql);
				}
			}else if(command.equals(FetGhostTools.getCmd(20))){

				String  lastEnemyMobile = FetGhostTools.searchLastPlayer(2,mobile);
				if (lastEnemyMobile.equals("0")){
					message ="未搜寻到上次其它玩家1.选择和任何玩家对战(按"+FetGhostTools.getCmd(19)+")2.选择和计算机玩家对战(按"+FetGhostTools.getCmd(21)+")";
				}else{
					message ="已搜寻到上次玩家，等待对方响应中请稍后！";
					sql = "UPDATE GHOST SET GHOST_STATUS='W' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+lastEnemyMobile+"'";
					FetGhostTools.enemyMatchAction(mobile,lastEnemyMobile,gameCode,sql);
				}
			}else if(command.equals(FetGhostTools.getCmd(21))){
				message = "朗诵诗经声不绝,清秀书生,湖中孤舟:1.梵音魔法(按"+FetGhostTools.getCmd(51)+")2.拂发媚笑(按"+FetGhostTools.getCmd(52)+")3.不对胃口(按"+FetGhostTools.getCmd(53)+")";

			//--------------zone4----------------
			}else if(command.equals(FetGhostTools.getCmd(24))){
				message = "1.选择和其它玩家对战(按"+FetGhostTools.getCmd(27)+")2.选择和上次玩家对战(按"+FetGhostTools.getCmd(28)+")3.选择和计算机玩家对战(按"+FetGhostTools.getCmd(29)+")";
			}else if(command.equals(FetGhostTools.getCmd(25))){
				message = "1.选择和其它玩家对战(按"+FetGhostTools.getCmd(30)+")2.选择和上次玩家对战(按"+FetGhostTools.getCmd(31)+")3.选择和计算机玩家对战(按"+FetGhostTools.getCmd(32)+")";
			}else if(command.equals(FetGhostTools.getCmd(26))){
				message = "阅诗经忠厚老实的书生小臣,自小生于书香世家,立志要考取功名回乡耀祖,因家境琴寒,所以须步行上京应试,继续按"+FetGhostTools.getCmd(33)+"";
			}else if(command.equals(FetGhostTools.getCmd(33))){
				message = "此踥路途遥远,使得他餐风露宿...一路上更遇到了许多不可思议的遭遇(回上层按"+FetGhostTools.getCmd(2)+")";
			}else if(command.equals(FetGhostTools.getCmd(27))){
				String  enemyMobile = FetGhostTools.searchPlayer(3,mobile);
				if (enemyMobile.equals("0")){
					message ="未搜寻到任何其它玩家1.选择和上次玩家对战(按"+FetGhostTools.getCmd(28)+")2.选择和计算机玩家对战(按"+FetGhostTools.getCmd(29)+")";
				}else{
					message ="已搜寻到其它玩家，等待对方响应中请稍后!";
					sql = "UPDATE GHOST SET GHOST_STATUS='W' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+enemyMobile+"'";
					FetGhostTools.enemyMatchAction(mobile,enemyMobile,gameCode,sql);
				}
			}else if(command.equals(FetGhostTools.getCmd(28))){
				String  lastEnemyMobile = FetGhostTools.searchLastPlayer(3,mobile);
				if (lastEnemyMobile.equals("0")){
					message ="未搜寻到上次其它玩家1.选择和任何玩家对战(按"+FetGhostTools.getCmd(27)+")2.选择和计算机玩家对战(按"+FetGhostTools.getCmd(29)+")";
				}else{
					message ="已搜寻到上次玩家，等待对方响应中请稍后！";
					sql = "UPDATE GHOST SET GHOST_STATUS='W' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+lastEnemyMobile+"'";
					FetGhostTools.enemyMatchAction(mobile,lastEnemyMobile,gameCode,sql);
				}
			}else if(command.equals(FetGhostTools.getCmd(29))){
				message = "烟大侠告诫应正心去念:1.接受净身(按"+FetGhostTools.getCmd(56)+")2.出家学道(按"+FetGhostTools.getCmd(57)+")3.不予理会(按"+FetGhostTools.getCmd(58)+")";
			}else if(command.equals("GH4B1")){
				String  enemyMobile = FetGhostTools.searchPlayer(1,mobile);
				if (enemyMobile.equals("0")){
					message ="未搜寻到任何其它玩家1.选择和上次玩家对战(按"+FetGhostTools.getCmd(31)+")2.选择和计算机玩家对战(按"+FetGhostTools.getCmd(32)+")";
				}else{
					message ="已搜寻到其它玩家，等待对方响应中请稍后!";
					sql = "UPDATE GHOST SET GHOST_STATUS='W' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+enemyMobile+"'";
					FetGhostTools.enemyMatchAction(mobile,enemyMobile,gameCode,sql);
				}
			}else if(command.equals(FetGhostTools.getCmd(31))){
				String  lastEnemyMobile = FetGhostTools.searchLastPlayer(1,mobile);
				if (lastEnemyMobile.equals("0")){
					message ="未搜寻到上次其它玩家1.选择和任何玩家对战(按"+FetGhostTools.getCmd(30)+")2.选择和计算机玩家对战(按"+FetGhostTools.getCmd(32)+")";
				}else{
					message ="已搜寻到上次玩家，等待对方响应中请稍后！";
					sql = "UPDATE GHOST SET GHOST_STATUS='W' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+lastEnemyMobile+"'";
					FetGhostTools.enemyMatchAction(mobile,lastEnemyMobile,gameCode,sql);
				}
			}else if(command.equals(FetGhostTools.getCmd(32))){
				message = "明月高挂,琴音绕耳,寻芳踪:1.琴萧合鸣(按"+FetGhostTools.getCmd(60)+")2.明哲保身(按"+FetGhostTools.getCmd(61)+")3.求救道士(按"+FetGhostTools.getCmd(62)+")";

			//--------------zone5----------------
			}else if(command.equals(FetGhostTools.getCmd(34))){
				message = "1.选择和其它玩家对战(按"+FetGhostTools.getCmd(37)+")2.选择和上次玩家对战(按"+FetGhostTools.getCmd(38)+")3.选择和计算机玩家对战(按"+FetGhostTools.getCmd(39)+")";
			}else if(command.equals(FetGhostTools.getCmd(35))){
				message = "1.选择和其它玩家对战(按"+FetGhostTools.getCmd(40)+")2.选择和上次玩家对战(按"+FetGhostTools.getCmd(41)+")3.选择和计算机玩家对战(按"+FetGhostTools.getCmd(42)+")";
			}else if(command.equals(FetGhostTools.getCmd(36))){
				message = "烟大侠自小无父无母,跟着学道的师傅以展妖除魔,维护正道为己任,流浪天涯,居无定所,继续按"+FetGhostTools.getCmd(43)+"";
			}else if(command.equals(FetGhostTools.getCmd(43))){
				message = "此行到达妖气冲天的古庙,他知道将无法避免的一场斗智斗法即将展开......";


			}else if(command.equals(FetGhostTools.getCmd(37))){
				String  enemyMobile = FetGhostTools.searchPlayer(3,mobile);
				if (enemyMobile.equals("0")){
					message ="未搜寻到任何其它玩家1.选择和上次玩家对战(按"+FetGhostTools.getCmd(38)+")2.选择和计算机玩家对战(按"+FetGhostTools.getCmd(39)+")";
				}else{
					message ="已搜寻到其它玩家，等待对方响应中请稍后!";
					sql = "UPDATE GHOST SET GHOST_STATUS='W' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+enemyMobile+"'";
					FetGhostTools.enemyMatchAction(mobile,enemyMobile,gameCode,sql);
				}
			}else if(command.equals(FetGhostTools.getCmd(38))){
				String  lastEnemyMobile = FetGhostTools.searchLastPlayer(3,mobile);
				if (lastEnemyMobile.equals("0")){
					message ="未搜寻到上次其它玩家1.选择和任何玩家对战(按"+FetGhostTools.getCmd(37)+")2.选择和计算机玩家对战(按"+FetGhostTools.getCmd(39)+")";
				}else{
					message ="已搜寻到上次玩家，等待对方响应中请稍后！";
					sql = "UPDATE GHOST SET GHOST_STATUS='W' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+lastEnemyMobile+"'";
					FetGhostTools.enemyMatchAction(mobile,lastEnemyMobile,gameCode,sql);
				}
			}else if(command.equals(FetGhostTools.getCmd(39))){
				message = "女鬼茜茜藏匿古庙,阴气逼人:1.做法驱鬼(按"+FetGhostTools.getCmd(64)+")2.饶她一命(按"+FetGhostTools.getCmd(65)+")3.求救(按"+FetGhostTools.getCmd(66)+")";
			}else if(command.equals(FetGhostTools.getCmd(40))){
				String  enemyMobile = FetGhostTools.searchPlayer(1,mobile);
				if (enemyMobile.equals("0")){
					message ="未搜寻到任何其它玩家1.选择和上次玩家对战(按"+FetGhostTools.getCmd(41)+")2.选择和计算机玩家对战(按"+FetGhostTools.getCmd(42)+")";
				}else{
					message ="已搜寻到其它玩家，等待对方响应中请稍后!";
					sql = "UPDATE GHOST SET GHOST_STATUS='W' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+enemyMobile+"'";
					FetGhostTools.enemyMatchAction(mobile,enemyMobile,gameCode,sql);
				}
			}else if(command.equals(FetGhostTools.getCmd(41))){
				String lastEnemyMobile = FetGhostTools.searchLastPlayer(1,mobile);
				if (lastEnemyMobile.equals("0")){
					message ="未搜寻到上次其它玩家1.选择和任何玩家对战(按"+FetGhostTools.getCmd(40)+")2.选择和计算机玩家对战(按"+FetGhostTools.getCmd(42)+")";
				}else{
					message ="已搜寻到上次玩家，等待对方响应中请稍后！";
					sql = "UPDATE GHOST SET GHOST_STATUS='W' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+lastEnemyMobile+"'";
					FetGhostTools.enemyMatchAction(mobile,lastEnemyMobile,gameCode,sql);
				}
			}else if(command.equals(FetGhostTools.getCmd(42))){
				message = "芸芸众生,皆应心存善念:1.阐道扬法(按"+FetGhostTools.getCmd(69)+")2.孺子不可教(按"+FetGhostTools.getCmd(70)+")3.化缘酒肉(按"+FetGhostTools.getCmd(71)+")";

			//--------------zone6----------------
			}else if(command.equals(FetGhostTools.getCmd(44))){
				rand = (((int)(Math.random()*10))%2)+1;
				if(rand==1){
					message = "道高一尺,魔高一丈如何处置烟大侠:1.歼灭烟大侠(按"+FetGhostTools.getCmd(47)+")2.纵虎归山,放他走(按"+FetGhostTools.getCmd(48)+")";
				}else{
					message = "不敌烟大侠法力高强,斗法败马,等候烟大侠处置:(回主选单按"+FetGhostTools.getCmd(2)+")";
				}
			}else if(command.equals(FetGhostTools.getCmd(45))){
				rand = (((int)(Math.random()*10))%2)+1;
				if(rand==1){
					message = "障眼大法,成功逃过烟大侠之法眼:(回主选单按"+FetGhostTools.getCmd(2)+")";
				}else{
					message = "烟大侠施展天眼通,让你无所遁形:(回主选单按"+FetGhostTools.getCmd(2)+")";
				}
			}else if(command.equals(FetGhostTools.getCmd(46))){
				rand = (((int)(Math.random()*10))%2)+1;
				if(rand==1){
					message = "法力高强之女鬼姊妹,击败烟大侠,如何处置烟大侠:1.歼灭烟大侠(按"+FetGhostTools.getCmd(49)+")2.纵虎归山,放他走(按"+FetGhostTools.getCmd(50)+")";
				}else{
					message = "不敌烟大侠法力高强,斗法败马,等候烟大侠处置:(回主选单按"+FetGhostTools.getCmd(2)+")";
				}

			}else if(command.equals(FetGhostTools.getCmd(47)) || command.equals(FetGhostTools.getCmd(49))){
				message = "您已成功歼灭烟大侠,是否继续游戏:1.是(回主选单按"+FetGhostTools.getCmd(2)+")2.否(退出游戏按"+FetGhostTools.getCmd(6)+")";
			}else if(command.equals(FetGhostTools.getCmd(48)) || command.equals(FetGhostTools.getCmd(50))){
				message = "您已放走烟大侠,是否继续游戏:1.是(回主选单按"+FetGhostTools.getCmd(2)+")2.否(退出游戏按"+FetGhostTools.getCmd(6)+")";
			//--------------zone7----------------
			}else if(command.equals(FetGhostTools.getCmd(51))){
				rand = (((int)(Math.random()*10))%2)+1;
				if(rand==1){
					message = "果然此书生无法抵挡我梵音魔力,陷入我陷阱之中:1.吸尽书生阳气(按"+FetGhostTools.getCmd(54)+")";
				}else{
					message = "书生小臣竟有金刚经护身,不敢靠近:1.放弃,寻找下一猎物(回主选单按"+FetGhostTools.getCmd(2)+")";
				}
			}else if(command.equals(FetGhostTools.getCmd(52))){
				rand = (((int)(Math.random()*10))%2)+1;
				if(rand==1){
					message = "果然此书生无法抵挡我美色诱惑,陷入我陷阱之中:1.吸尽书生阳气(按"+FetGhostTools.getCmd(55)+")";
				}else{
					message = "书生小臣竟有金刚经护身,不敢靠近:1.放弃,寻找下一猎物(回主选单按"+FetGhostTools.getCmd(2)+")";
				}
			}else if(command.equals(FetGhostTools.getCmd(53))){
				message = "看此书生,心正善良,就是女鬼如我,也不忍伤害(回主选单按"+FetGhostTools.getCmd(2)+")";
			}else if(command.equals("GH7A1") || command.equals(FetGhostTools.getCmd(55))){
				message = "你吸光书生小臣之阳气,返回与姥姥报告(回主选单按"+FetGhostTools.getCmd(2)+")";
			//--------------zone8----------------
			}else if(command.equals(FetGhostTools.getCmd(56))){
				message = "接受烟大侠诵经净身...并赠与护身保命法器:1.仪式完毕(回主选单按"+FetGhostTools.getCmd(2)+")";
			}else if(command.equals(FetGhostTools.getCmd(57))){
				message = "受了烟大侠侠义心肠感动,决定学习烟大侠展妖除魔,为民谋福之义行:1.出家修道(按"+FetGhostTools.getCmd(59)+")";
			}else if(command.equals(FetGhostTools.getCmd(58))){
				message = "怪怪的道士,还是少惹为妙(回主选单按"+FetGhostTools.getCmd(2)+")";
			}else if(command.equals(FetGhostTools.getCmd(59))){
				message = "选择出家修道后,你将转换身分成为另一位烟大侠,继续展妖除魔的任务:1.确定(回主选单按"+FetGhostTools.getCmd(2)+")";
				sql = "UPDATE GHOST SET GHOST_ROLE=3 WHERE MB_MOBILE='"+mobile+"'";
				go=FETConnectionPool.execut(sql);

			//--------------zone9----------------
			}else if(command.equals(FetGhostTools.getCmd(60))){
				message = "如此优美的琴声伤我心魂,想必一定是某户人家小姐于此抚琴纾解心情:(回主选单按"+FetGhostTools.getCmd(2)+")";
			}else if(command.equals(FetGhostTools.getCmd(61))){
				message = "夜已如此深了,怎还会有如此琴声环绕湖边,应是幻觉,赶紧回庙中歇息:(回主选单按"+FetGhostTools.getCmd(2)+")";
			}else if(command.equals(FetGhostTools.getCmd(62))){
				message = "真是太可怕了,如此荒无人烟之地,怎会传来一曲曲伤人琴音,赶紧回庙中歇息:(回主选单按"+FetGhostTools.getCmd(2)+")";

			//--------------zone10----------------
			}else if(command.equals(FetGhostTools.getCmd(64))){
				rand = (((int)(Math.random()*10))%2)+1;
				if(rand==1){
					message = "收伏茜茜,如何处置女鬼茜茜:1.为免后患,歼灭女鬼(按"+FetGhostTools.getCmd(67)+")2.其情可悯,放她走(按"+FetGhostTools.getCmd(68)+")";
				}else{
					message = "不敌烟大侠法力高强,斗法败马,等候烟大侠处置:(回主选单按"+FetGhostTools.getCmd(2)+")";
				}
			}else if(command.equals(FetGhostTools.getCmd(65))){
				message = "饶她一命此女鬼之遭遇令人动容,饶她一命希望她可以修成正果:(回主选单按"+FetGhostTools.getCmd(2)+")";
			}else if(command.equals("GH10C")){
				message = "求救此妖女鬼法高强,备必已修练成精,须设法与其它道友联络:(回主选单按"+FetGhostTools.getCmd(2)+")";
			}else if(command.equals("GH10A1")){
				message = "您已成功歼灭女鬼茜茜,是否继续游戏:1.是(回主选单按"+FetGhostTools.getCmd(2)+")2.否(退出游戏按"+FetGhostTools.getCmd(6)+")";
			}else if(command.equals(FetGhostTools.getCmd(68))){
				message = "您已放走烟大侠,是否继续游戏:1.是(回主选单按GHM)2.否(退出游戏按GHQ)";
			//--------------zone11----------------
			}else if(command.equals(FetGhostTools.getCmd(69))){
				message = "阐道扬法此书生尚为单纯,为保他性命,与他阐述佛法:(回主选单按"+FetGhostTools.getCmd(2)+")";
			}else if(command.equals(FetGhostTools.getCmd(70))){
				message = "饶她一命此书生看来一付色欲熏心之样,遇到女鬼绝无法克制,真是无可救药:(回主选单按"+FetGhostTools.getCmd(2)+")";
			}else if(command.equals(FetGhostTools.getCmd(71))){
				message = "化缘酒肉所谓酒肉穿肠过,佛在心中坐,与此书生化缘:(回主选单按"+FetGhostTools.getCmd(2)+")";
			}

			return message;
	}

//--------------------------------------------------------------------------------------------
	public static String getWaitMessage(String command,String mobile){
		String gameCode =FetGhostTools.getCmd(76);
		String message="";
		String enemyMessage ="";
		String sql="";
		String go="";
		int role =0;

		role = FetGhostTools.getRoleCode(mobile);

		if(command.equals(FetGhostTools.getCmd(77))){

			sql = "SELECT ENEMY_MOBILE FROM GHOST WHERE MB_MOBILE='"+mobile+"'";
			String enemy[][]=FETConnectionPool.query(sql,0);

			sql ="UPDATE GHOST SET LASTENEMY_MOBILE='"+enemy[0][0]+"' WHERE MB_MOBILE='"+mobile+"'";
			go = FETConnectionPool.execut(sql);
			sql ="UPDATE GHOST SET LASTENEMY_MOBILE='"+mobile+"' WHERE MB_MOBILE='"+enemy[0][0]+"'";
			go = FETConnectionPool.execut(sql);

			int enemyRole=0;
			if (enemy.length>0){

				enemyRole = FetGhostTools.getRoleCode(enemy[0][0]);

				if (role ==1){
					if (enemyRole==2){
						message = "对方正在出招!";
						enemyMessage = "明月高挂,琴音绕耳,寻芳踪聧:1.琴萧合鸣(按"+FetGhostTools.getCmd(60)+")2.明哲保身(按"+FetGhostTools.getCmd(61)+")3.求救道士(按"+FetGhostTools.getCmd(62)+")";
					}
					if (enemyRole==3){
						message = "对方正在出招!";
						enemyMessage = "女鬼茜茜藏匿古庙,阴气逼人:1.做法驱鬼(按"+FetGhostTools.getCmd(64)+")2.饶她一命(按"+FetGhostTools.getCmd(65)+")3.求救(按"+FetGhostTools.getCmd(66)+")";
					}
				}else if (role ==2){
					if (enemyRole==1){
						message = "对方正在出招!";
						enemyMessage = "朗诵诗经声不绝,清秀书生,湖中孤舟:1.梵音魔法(按"+FetGhostTools.getCmd(51)+")2.拂发媚笑(按"+FetGhostTools.getCmd(52)+")3.不对胃口(按"+FetGhostTools.getCmd(53)+")";
					}
					if (enemyRole==3){
						message = "对方正在出招!";
						enemyMessage = "芸芸众生,皆应心存善念:1.阐道扬法(按"+FetGhostTools.getCmd(69)+")2.孺子不可教(按"+FetGhostTools.getCmd(70)+")3.化缘酒肉(按"+FetGhostTools.getCmd(71)+")";

					}
				}else if (role ==3){
					if (enemyRole==1){
						message = "对方正在出招!";
						enemyMessage = "道士碍我好事,施展鬼技与道士斗法:1.甩长绢(按"+FetGhostTools.getCmd(44)+")2.藏匿障眼法(按"+FetGhostTools.getCmd(45)+")3.求救(按"+FetGhostTools.getCmd(46)+")";
					}
					if (enemyRole==2){
						message = "对方正在出招!";
						enemyMessage = "烟大侠告诫应正心去念:1.接受净身(按"+FetGhostTools.getCmd(56)+")2.出家学道(按"+FetGhostTools.getCmd(57)+")3.不予理会(按"+FetGhostTools.getCmd(58)+")";
					}
				}
				sql = "UPDATE GHOST SET GHOST_STATUS='Y' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+enemy[0][0]+"'";
				go=FETConnectionPool.execut(sql);

				FETTools.smsOutLog(enemy[0][0],enemyMessage,gameCode);
			}
		}else if(command.equals(FetGhostTools.getCmd(78))){

			sql = "SELECT ENEMY_MOBILE FROM GHOST WHERE MB_MOBILE='"+mobile+"'";
			String enemy[][]=FETConnectionPool.query(sql,0);
			int enemyRole=0;

			if (enemy.length>0){

				enemyRole = FetGhostTools.getRoleCode(enemy[0][0]);

				message = "您已回复对方不对战!";

				if (role ==1){
					if (enemyRole==2)
						enemyMessage ="玩家不同意您的挑战同意喔!选择和计算机玩家对战(按"+FetGhostTools.getCmd(21)+")";
					if (enemyRole==3)
						enemyMessage ="玩家不同意您的挑战同意喔!选择和计算机玩家对战(按"+FetGhostTools.getCmd(18)+")";
				}else if (role ==2){
					if (enemyRole==1)
						enemyMessage ="玩家不同意您的挑战同意喔!选择和计算机玩家对战(按"+FetGhostTools.getCmd(29)+")";
					if (enemyRole==3)
						enemyMessage ="玩家不同意您的挑战同意喔!选择和计算机玩家对战(按"+FetGhostTools.getCmd(33)+")";
				}else if (role ==3){
					if (enemyRole==1)
						enemyMessage ="玩家不同意您的挑战同意喔!选择和计算机玩家对战(按"+FetGhostTools.getCmd(39)+")";
					if (enemyRole==2)
						enemyMessage ="玩家不同意您的挑战同意喔!选择和计算机玩家对战(按"+FetGhostTools.getCmd(42)+")";
				}
				sql = "UPDATE GHOST SET GHOST_STATUS='N' WHERE MB_MOBILE='"+mobile+"' OR MB_MOBILE='"+enemy[0][0]+"'";
				go=FETConnectionPool.execut(sql);

				FETTools.smsOutLog(enemy[0][0],enemyMessage,gameCode);
			}
		}
		//System.out.println("getWaitMessage--enemyMessage="+enemyMessage);
		return message;
	}



//--------------------------------------------------------------------------------------------
	public static String getFightMessage(String command,String mobile,String enemyMobile){
		String gameCode =FetGhostTools.getCmd(76);
		String message="";
		String enemyMessage="";
		String sql="";
		String go="";
		int rand =0;

		//--------------zone6----------------
		if(command.equals(FetGhostTools.getCmd(44))){
			rand = (((int)(Math.random()*10))%2)+1;
			if(rand==1){
				enemyMessage = "收伏茜茜,如何处置女鬼茜茜:1.为免后患,歼灭女鬼(按"+FetGhostTools.getCmd(79)+")2.与茜茜对谈(按"+FetGhostTools.getCmd(79)+")3.其情可悯,放她走(按"+FetGhostTools.getCmd(80)+")";
				message = "等候对方出招!";
			}else{
				enemyMessage = "不敌茜茜魔力高强,斗法败马,与茜茜对谈(按"+FetGhostTools.getCmd(81)+")";
				message = "您魔力高强,烟大侠斗法败马,烟大侠选择与您对谈,请稍后";
			}
		}else if(command.equals(FetGhostTools.getCmd(45))){
			enemyMessage = "饶她一命此女鬼之遭遇令人动容,饶她一命希望她可以修成正果:1.与茜茜对谈(按"+FetGhostTools.getCmd(81)+")2.回主选单(按"+FetGhostTools.getCmd(2)+")";
			message = "烟大侠饶您一命,烟大侠选择与您对谈,请稍后";
		}else if(command.equals(FetGhostTools.getCmd(46))){
			rand = (((int)(Math.random()*10))%2)+1;
			if(rand==1){
				enemyMessage = "此妖女鬼法高强,与其它道友合力收伏茜茜,如何处置女鬼茜茜:1.为免后患,歼灭女鬼(按"+FetGhostTools.getCmd(79)+")2.与茜茜对谈(按"+FetGhostTools.getCmd(81)+")3.其情可悯,放她走(按"+FetGhostTools.getCmd(80)+")";
				message = "您魔力高强,烟大侠与其它道友合力收伏您了,烟大侠选择与您对谈,请稍后";
			}else{
				enemyMessage = "茜茜魔力高强,与其它道友合力还是败马,与茜茜对谈(按"+FetGhostTools.getCmd(81)+")";
				message = "您魔力高强,烟大侠斗法败马,烟大侠选择与您对谈,请稍后";
			}
		}else if(command.equals(FetGhostTools.getCmd(79))){
			message = "您已成功歼灭女鬼茜茜,是否继续游戏:1.是(回主选单按"+FetGhostTools.getCmd(2)+")2.否(退出游戏按"+FetGhostTools.getCmd(6)+")";
			enemyMessage = "您已被歼灭了,是否继续游戏:1.是(回主选单按"+FetGhostTools.getCmd(2)+")2.否(退出游戏按"+FetGhostTools.getCmd(6)+")";
		}else if(command.equals("GH6E")){
			message = "您已放走女鬼茜茜,是否继续游戏:1.是(回主选单按"+FetGhostTools.getCmd(2)+")2.否(退出游戏按"+FetGhostTools.getCmd(6)+")";
			enemyMessage = "您已被放走了,是否继续游戏:1.是(回主选单按"+FetGhostTools.getCmd(2)+")2.否(退出游戏按"+FetGhostTools.getCmd(6)+")";
		//--------------zone10----------------
		}else if(command.equals(FetGhostTools.getCmd(64))){
			rand = (((int)(Math.random()*10))%2)+1;
			if(rand==1){
				enemyMessage = "道高一尺,魔高一丈如何处置烟大侠:1.歼灭烟大侠(按"+FetGhostTools.getCmd(82)+")2.与烟大侠对谈(按"+FetGhostTools.getCmd(84)+")3.纵虎归山,放他走(按"+FetGhostTools.getCmd(85)+")";
				message = "女鬼茜茜魔力高强,您被收伏了,茜茜选择与您对谈,请稍后";
			}else{
				enemyMessage = "不敌烟大侠法力高强,斗法败马:1.与烟大侠对谈(按"+FetGhostTools.getCmd(84)+")";
				message = "您法力高强,女鬼茜茜被收伏了,茜茜选择与您对谈,请稍后";
			}

		}else if(command.equals(FetGhostTools.getCmd(65))){
			rand = (((int)(Math.random()*10))%2)+1;
			if(rand==1){
				enemyMessage = "障眼大法,成功逃过烟大侠之法眼:(回主选单按"+FetGhostTools.getCmd(2)+")";
				message = "女鬼茜茜实行障眼大法,成功逃过您之法眼:(回主选单按"+FetGhostTools.getCmd(2)+")";
			}else{
				enemyMessage = "烟大侠施展天眼通,让你无所捩形:1.与烟大侠对谈(按"+FetGhostTools.getCmd(84)+")";
				message = "您施展天眼通,让女鬼茜茜无所捩形,茜茜选择与您对谈,请稍后";
			}
		}else if(command.equals(FetGhostTools.getCmd(66))){
			rand = (((int)(Math.random()*10))%2)+1;
			if(rand==1){
				enemyMessage = "道高一尺,魔高一丈,与其它女鬼姊妹合力收伏烟大侠,如何处置烟大侠:1.歼灭烟大侠(按"+FetGhostTools.getCmd(82)+")2.与烟大侠对谈(按"+FetGhostTools.getCmd(84)+")3.纵虎归山,放他走(按"+FetGhostTools.getCmd(85)+")";
				message = "等候对方出招!";
				}else{
				enemyMessage = "不敌烟大侠法力高强,与其它女鬼姊妹合力还是败马:1.与烟大侠对谈(按"+FetGhostTools.getCmd(84)+")";
				message = "您法力高强,女鬼茜茜被收伏了,茜茜选择与您对谈,请稍后";
			}
		}else if(command.equals(FetGhostTools.getCmd(82))){
			message = "您已成功歼灭烟大侠,是否继续游戏:1.是(回主选单按"+FetGhostTools.getCmd(2)+")2.否(退出游戏按"+FetGhostTools.getCmd(6)+")";
			enemyMessage = "您已被歼灭了,是否继续游戏:1.是(回主选单按"+FetGhostTools.getCmd(2)+")2.否(退出游戏按"+FetGhostTools.getCmd(6)+")";
		}else if(command.equals("GH10E")){
			message = "您已放走烟大侠,是否继续游戏:1.是(回主选单按"+FetGhostTools.getCmd(2)+")2.否(退出游戏按"+FetGhostTools.getCmd(6)+")";
			enemyMessage = "您已被放走了,是否继续游戏:1.是(回主选单按"+FetGhostTools.getCmd(2)+")2.否(退出游戏按"+FetGhostTools.getCmd(6)+")";

		//--------------zone7----------------
		}else if(command.equals(FetGhostTools.getCmd(51))){
			enemyMessage = "如此优美的琴声伤我心魂,备必一定是某户人家小姐于此翨琴纾解心情:1.与茜茜对谈(按"+FetGhostTools.getCmd(81)+")";
			message = "书生选择与您对谈,请稍后";
		}else if(command.equals(FetGhostTools.getCmd(52))){
			enemyMessage = "夜已如此深了,怎还会有如此琴声环绕湖边,应是幻觉,赶紧回庙中歇息1.与茜茜对谈(按"+FetGhostTools.getCmd(81)+")2.回主选单(按"+FetGhostTools.getCmd(2)+")";
			message = "书生选择与您对谈,请稍后";
		}else if(command.equals(FetGhostTools.getCmd(53))){
			enemyMessage = "看到书生如我,心正善良,就是女鬼,也不忍伤害(回主选单按"+FetGhostTools.getCmd(2)+")";
			message = "看到书生心正善良,也不忍伤害,(回主选单按"+FetGhostTools.getCmd(2)+")";
		//--------------zone9----------------
		}else if(command.equals(FetGhostTools.getCmd(60))){
			rand = (((int)(Math.random()*10))%2)+1;
			if(rand==1){
				enemyMessage = "果然此书生无法抵挡我梵音魔力,陷入我陷阱之中:1.与书生对谈(按"+FetGhostTools.getCmd(83)+")2.吸尽书生阳气(按"+FetGhostTools.getCmd(63)+")";
				message = "等候对方出招!";
			}else{
				enemyMessage = "书生小臣竟有,金刚经护身,不敢靠近:1.与书生对谈(按"+FetGhostTools.getCmd(83)+")2.放弃,寻找下一猎物(回主选单按"+FetGhostTools.getCmd(2)+")";
				message = "您有金刚经护身,女鬼茜茜不敢靠近,茜茜选择与您对谈,请稍后";
			}
		}else if(command.equals(FetGhostTools.getCmd(61))){
			rand = (((int)(Math.random()*10))%2)+1;
			if(rand==1){
				enemyMessage = "果然此书生无法抵挡我美色诱惑,陷入我陷阱之中:1.与书生对谈(按"+FetGhostTools.getCmd(83)+")2.吸尽书生阳气(按"+FetGhostTools.getCmd(63)+")";
				message = "等候对方出招!";
			}else{
				enemyMessage = "书生小臣竟有,金刚经护身,不敢靠近:1.与书生对谈(按"+FetGhostTools.getCmd(83)+")2.放弃,寻找下一猎物(回主选单按"+FetGhostTools.getCmd(2)+")";
				message = "您有金刚经护身,女鬼茜茜不敢靠近,茜茜选择与您对谈,请稍后";
			}
		}else if(command.equals(FetGhostTools.getCmd(62))){
			enemyMessage = "看此书生,心正善良,就是女鬼如我,也不忍伤害(回主选单按"+FetGhostTools.getCmd(2)+")";
			message = "女鬼看到书生如我,心正善良,也不忍伤害,(回主选单按"+FetGhostTools.getCmd(2)+")";
		}else if(command.equals(FetGhostTools.getCmd(63))){
			enemyMessage = "你吸光书生小臣之阳气,返回与姥姥报告(回主选单按"+FetGhostTools.getCmd(2)+")";
			message = "女鬼吸光您之阳气(回主选单按"+FetGhostTools.getCmd(2)+")";
		//--------------zone8----------------
		}else if(command.equals(FetGhostTools.getCmd(56))){
			enemyMessage = "阐道扬法此书生尚为单纯,为保他性命,与他阐述佛法:1.与书生对谈(按"+FetGhostTools.getCmd(83)+")2.回主选单(按"+FetGhostTools.getCmd(2)+")";
			message = "道士选择阐道扬法,道士与您对谈,请稍后";
		}else if(command.equals(FetGhostTools.getCmd(57))){
			enemyMessage = "饶他一命此书生看来一付色欲熏心之样,遇到女鬼绝无法克制,真是无可救药:1.与书生对话(按"+FetGhostTools.getCmd(83)+")2.回主选单(按"+FetGhostTools.getCmd(2)+")";
			message = "道士饶您一命,道士与您对谈,请稍后";
		}else if(command.equals(FetGhostTools.getCmd(58))){
			enemyMessage = "化缘酒肉所谓酒肉穿肠过,佛在心中坐,与此书生化缘:1.与书生对谈(按"+FetGhostTools.getCmd(83)+")2.回主选单(按"+FetGhostTools.getCmd(2)+")";
			message = "道士与您化缘酒肉,道士与您对谈,请稍后";
		//--------------zone11----------------
		}else if(command.equals(FetGhostTools.getCmd(69))){
			enemyMessage = "接受烟大侠诵经净身...并赠与护身保命法器:1.对谈烟大侠(按"+FetGhostTools.getCmd(84)+")2.仪式完毕(回主选单按"+FetGhostTools.getCmd(2)+")";
			message = "书生接受您的诵经净身...并赠与护身保命法器,道士与您对谈,请稍后";
		}else if(command.equals(FetGhostTools.getCmd(70))){
			enemyMessage = "受了烟大侠狭义心肠感动,决定学习烟大侠展妖除魔,为民谋福之义行:1.出家修道(按"+FetGhostTools.getCmd(72)+")";
			message = "等候对方出招!";
		}else if(command.equals(FetGhostTools.getCmd(71))){
			enemyMessage = "怪怪的道士,还是少惹为妙(回主选单按"+FetGhostTools.getCmd(2)+")";
			message = "怪怪的书生,还是少惹为妙(回主选单按"+FetGhostTools.getCmd(2)+")";
		}else if(command.equals(FetGhostTools.getCmd(72))){
			enemyMessage = "选择出家修道后,你将转换身分成为另一位烟大侠,继续展妖除魔的任务(回主选单按"+FetGhostTools.getCmd(2)+")";
			message = "书生决定学习烟大侠展妖除魔,为民谋福之义行,已出家修道了(回主选单按"+FetGhostTools.getCmd(72)+")";
			sql = "UPDATE GHOST SET GHOST_ROLE=3 WHERE MB_MOBILE='"+enemyMobile+"'";
			go=FETConnectionPool.execut(sql);

		//--------------TALK MODE-------------
		}else if(command.equals(FetGhostTools.getCmd(81))){
			enemyMessage = "你选择与茜茜对谈,请输入文字:1.送出(按"+FetGhostTools.getCmd(1)+"+文字)2.放弃对谈(回主选单按"+FetGhostTools.getCmd(2)+")";
			message = "茜茜选择与您对谈,请稍后";
		}else if(command.equals(FetGhostTools.getCmd(83))){
			enemyMessage = "你选择与书生对谈,请输入文字:1.送出(按"+FetGhostTools.getCmd(1)+"+文字)2.放弃对谈(回主选单按"+FetGhostTools.getCmd(2)+")";
			message = "书生选择与您对谈,请稍后";
		}else if(command.equals(FetGhostTools.getCmd(84))){
			enemyMessage = "你选择与烟大侠对谈,请输入文字:1.送出(按"+FetGhostTools.getCmd(1)+"+文字)2.放弃对谈(回主选单按"+FetGhostTools.getCmd(2)+")";
			message = "烟大侠选择与您对谈,请稍后";
		}

		FETTools.smsOutLog(enemyMobile,enemyMessage,gameCode);
		//System.out.println("getFightMessage--enemyMessage="+enemyMessage);
		return message;
	}
}

