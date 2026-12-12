/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

 package  CT;
import java.io.*;
import java.util.*;
import java.net.*;
import java.text.*;
import java.sql.*;
import java.lang.*;


public class CitizenTest implements Runnable
{
	static boolean DebugFlag = false;
	static boolean PC_EMULATION = false;

	//static final int SECONDS_IN_4_HOURS = 14400;

	private PrintStream  FOutput;
	private PrintStream  Flogout;
	private InputStream  FInStream;

	private StringBuffer FStrBufferOutput;
	DAOConnection        FConnection;

	private String FPhoneID;
	private String FMsg;
    private boolean FWaitingForInput = false;
    private boolean FShowAnswer = false;
    private boolean FUnlimitedHelp = false;


	//=================================================================================
	CitizenTest(String PhoneID, String Msg, PrintStream logOutput)
		throws Exception
	{
		FMsg = Msg;
		init(PhoneID, logOutput);
	}

	//=================================================================================
	CitizenTest(PrintStream output, PrintStream logOutput, InputStream inStream)
		throws Exception
	{
		FInStream = inStream;
		FOutput = output;
        FMsg = "";
		init(new String("0928885414"), logOutput);
	}
	//=================================================================================
	private void init(String PhoneID, PrintStream logOutput )
		throws Exception
	{
		Flogout	= logOutput;
		FPhoneID = PhoneID;
		FStrBufferOutput = new StringBuffer();
       FShowAnswer = true;
        FUnlimitedHelp = false;
        FConnection	= new MySQLDAOConnection(logOutput, DebugFlag);
	}
	//=================================================================================
	public void run()
	{
		//runTest();
        do
        {
		    runTheGame();
            if (PC_EMULATION && FWaitingForInput)
            {
                try
                {
                    BufferedReader inRead = new BufferedReader(new InputStreamReader(FInStream));
                    FMsg = inRead.readLine();
                }
                catch (IOException ioe)
                {
                    return;
                }
            }
        } while (PC_EMULATION);
	}

    private ResultSet checkForPlayingUser(String userId)
    {
        StringBuffer sql = new StringBuffer();
        sql.append("SELECT * FROM user_info WHERE user_id = '").append(userId).append("'");
        sql.append(" AND status <> ").append(UserInfo.GAME_CLOSE_MODE);
        sql.append(" AND status <> ").append(UserInfo.COMPLETED_MODE);
        sql.append(" AND start_time > ").append((int) (System.currentTimeMillis() / (long)1000) - UserInfo.GAME_TIME_SECONDS);
        ResultSet rs = FConnection.selectQuery(sql.toString());
        return rs;
    }

	//=================================================================================
	private void runTheGame()
	{
		try
		{
            UserInfo userInfo;
            ResultSet rs = checkForPlayingUser(FPhoneID);
            if (rs.next())
            {
                userInfo = new UserInfo(FConnection, FPhoneID, FMsg, rs);
                if (FMsg.equalsIgnoreCase("play") &&
                    userInfo.FStatus == UserInfo.WAITING_FOR_RESPONSE_MODE)
                {
                    userInfo.FStatus = UserInfo.QUESTION_MODE;
                }
            }
            else
            {
                userInfo = new UserInfo(FConnection, FPhoneID, FMsg);
            }
			logUserInfo(userInfo);
            ProcessUserStatus(userInfo);
		}
		catch (Exception e)
		{
			//e.printStackTrace(Flogout);
            e.printStackTrace();
		}
	}

    private void ProcessUserStatus(UserInfo userInfo)
        throws Exception
    {
			switch (userInfo.FStatus)
			{
			case UserInfo.START_MODE:
				SMMOutput("欢迎进入淘金乐园,只要通过考验,奖金就有你的份!!!!");
                                // Send the First Question
				TestQuestions testQ = new TestQuestions(FConnection, userInfo, Flogout);
				SMMOutput("第" + (userInfo.FLastQuestionNo) + "题：" + testQ.GetQuestion(userInfo.FLastQuestionNo) );
                if (FShowAnswer)
                    System.out.println("Correct Answer: " + userInfo.FLastQuestionAnswer);
                FWaitingForInput = true;
				break;
			case UserInfo.WAITING_FOR_RESPONSE_MODE:
                if (PC_EMULATION)
                    System.out.println("等待输入");
				DetermineResponse(userInfo);
				break;
			case UserInfo.ASK_FRIEND_MODE:
				AskFriend(userInfo);
				break;
			//case UserInfo.WAITING_FOR_FRIEND_HELP:
			//	WaitingForFriendHelp(userInfo);
			//	break;
			case UserInfo.ELIMINATE_MODE:
				Eliminate(userInfo);
				break;
			case UserInfo.SEEK_ONLINE_HELP_MODE:
				SeekOnlineHelp(userInfo);
				break;
			case UserInfo.QUESTION_MODE:
				TestQuestions test = new TestQuestions(FConnection, userInfo, Flogout);
				SMMOutput("第" + (userInfo.FLastQuestionNo) + "题：" + test.GetQuestion(userInfo.FLastQuestionNo));
                if (FShowAnswer)
                    System.out.println("Correct Answer: " + userInfo.FLastQuestionAnswer);
				break;
            case UserInfo.RIGHT_CHOICE_MODE:
                ProcessRightChoice(userInfo);
                break;
			case UserInfo.WRONG_CHOICE_MODE:
                ProcessWrongChoice(userInfo);
				break;
			case UserInfo.BETCASH_MODE:
                ProcessBetMode(userInfo);
				break;
            case UserInfo.WAITING_FOR_BET_ID:
                ProcessWaitingForBetId(userInfo);
                break;
            case UserInfo.WAITING_ON_BET:
                ProcessWaitingOnBet(userInfo);
                break;
			default:
				break;
			}
    }

    private void ProcessWaitingOnBet(UserInfo userInfo)
    {
        StringBuffer sBuffer = new StringBuffer();
        if (userInfo.FMsg.equalsIgnoreCase("new"))
        {
            userInfo.FStatus = UserInfo.GAME_CLOSE_MODE;
            userInfo.updateUserInfo();
            sBuffer.append("结束游戏:此挑战累计点数为").append(userInfo.FTotalBouns);
            sBuffer.append("。");
            SMMOutput(sBuffer.toString());
            runTheGame();
        }
        else
        {
            sBuffer.append("您现在在押注等待模式，欲放弃押注请输入 NEW 。");
            SMMOutput(sBuffer.toString());
        }
    }

    private boolean checkForValidId(String id)
    {
        return (id != null && id.length() > 0);
    }

    private void updateBetId(UserInfo userInfo, String betId)
    {
        userInfo.FStatus = UserInfo.WAITING_ON_BET;
        userInfo.FBetUserId = betId;
        userInfo.updateUserInfo();
    }

    private void ProcessWaitingForBetId(UserInfo userInfo)
        throws SQLException
    {
        StringBuffer sBuffer = new StringBuffer();
        if (userInfo.FMsg.equalsIgnoreCase("s"))
        {
            userInfo.FStatus = UserInfo.GAME_CLOSE_MODE;
            userInfo.updateUserInfo();
            sBuffer.append("结束游戏:此挑战累计点数为").append(userInfo.FTotalBouns);
            sBuffer.append("。");
        }
        else if (userInfo.FMsg.equalsIgnoreCase("1") && checkForValidId(userInfo.FOnlineUserId[0]))
        {
            updateBetId(userInfo, userInfo.FOnlineUserId[0]);
            sBuffer.append("押注：您押注于玩家一。");
            sBuffer.append("请等待通知。");
        }
        else if (userInfo.FMsg.equalsIgnoreCase("2") && checkForValidId(userInfo.FOnlineUserId[1]))
        {
            updateBetId(userInfo, userInfo.FOnlineUserId[1]);
            sBuffer.append("押注：您押注于玩家二。");
            sBuffer.append("请等待通知。");
        }
        else if (userInfo.FMsg.equalsIgnoreCase("3") && checkForValidId(userInfo.FOnlineUserId[2]))
        {
            updateBetId(userInfo, userInfo.FOnlineUserId[2]);
            sBuffer.append("押注：您押注于玩家三。");
            sBuffer.append("请等待通知。");
        }
        else if (userInfo.FMsg.equalsIgnoreCase("4") && checkForValidId(userInfo.FOnlineUserId[3]))
        {
            updateBetId(userInfo, userInfo.FOnlineUserId[3]);
            sBuffer.append("押注：您押注于玩家四。");
            sBuffer.append("请等待通知。");
        }
        else
        {
        	sBuffer.append("您的输入错误，正确指令：");
            userInfo.seekTop4Rank();
            for (int i = 0; i < userInfo.FOnlineUserId.length; i++)
            {
                StringBuffer sqlBuffer = new StringBuffer();
                if (userInfo.FOnlineUserId[i] != null && userInfo.FOnlineUserId[i].length() > 0)
                {
                    sqlBuffer.append("SELECT * FROM user_info WHERE user_id = '").append(userInfo.FOnlineUserId[i]).append("'");
                    ResultSet rs = FConnection.selectQuery(sqlBuffer.toString());
                    UserInfo u = new UserInfo(FConnection, userInfo.FOnlineUserId[i], "", rs);
                    sBuffer.append("玩家");
                    switch (i)
                    {
                    case 0:
                        sBuffer.append("一(");
                        break;
                    case 1:
                        sBuffer.append("二(");
                        break;
                    case 2:
                        sBuffer.append("三(");
                        break;
                    case 3:
                        sBuffer.append("四(");
                        break;
                    }
                    sBuffer.append(i).append(")目前第").append(u.FLastQuestionNo).append("，");
                 }
            }
            sBuffer.delete(sBuffer.length() - 1, sBuffer.length());
            sBuffer.append("。结束游戏累积点数请回S。");
        }
        SMMOutput(sBuffer.toString());
    }

    private void ProcessBetMode(UserInfo userInfo)
        throws SQLException
    {
        userInfo.FStatus = UserInfo.WAITING_FOR_BET_ID;
        userInfo.seekTop4Rank();
        userInfo.updateUserInfo();

        StringBuffer sBuffer = new StringBuffer();
        sBuffer.append("押注：");
        for (int i = 0; i < userInfo.FOnlineUserId.length; i++)
        {
            StringBuffer sqlBuffer = new StringBuffer();
            if (userInfo.FOnlineUserId[i] != null && userInfo.FOnlineUserId[i].length() > 0)
            {
                sqlBuffer.append("SELECT * FROM user_info WHERE user_id = '").append(userInfo.FOnlineUserId[i]).append("'");
                ResultSet rs = FConnection.selectQuery(sqlBuffer.toString());
                UserInfo u = new UserInfo(FConnection, userInfo.FOnlineUserId[i], "", rs);
                sBuffer.append("玩家");
                switch (i)
                {
                case 0:
                    sBuffer.append("一(");
                    break;
                case 1:
                    sBuffer.append("二(");
                    break;
                case 2:
                    sBuffer.append("三(");
                    break;
                case 3:
                    sBuffer.append("四(");
                    break;
                }
                sBuffer.append(i).append(")目前第").append(u.FLastQuestionNo).append("，");
             }
        }
        sBuffer.delete(sBuffer.length() - 1, sBuffer.length());
        sBuffer.append("。结束游戏累积点数请回S。");
        SMMOutput(sBuffer.toString());
    }

    //private void

    private void ProcessRightChoice(UserInfo userInfo)
    {
        StringBuffer sBuffer = new StringBuffer();
        if (userInfo.FMsg.equalsIgnoreCase("S"))
        {
            //userInfo.FLastQuestionNo++;
            userInfo.FStatus = UserInfo.GAME_CLOSE_MODE;
            ScoreRules scoreRules = new ScoreRules(FConnection, Flogout);
			scoreRules.GetScoreTable(userInfo.FLastQuestionNo);
            userInfo.FTotalBouns = scoreRules.FFailBouns;
            userInfo.updateUserInfo();
            sBuffer.append("结束游戏:此挑战累计点数为").append(userInfo.FTotalBouns);
            sBuffer.append("。");
            FWaitingForInput = false;
            PC_EMULATION = false;
        }
        else if (userInfo.FMsg.equalsIgnoreCase("N"))
        {
            userInfo.FLastQuestionNo++;
            userInfo.FStatus = UserInfo.QUESTION_MODE;
			TestQuestions test = new TestQuestions(FConnection, userInfo, Flogout);
            sBuffer.append("第").append(userInfo.FLastQuestionNo).append("题：");
            sBuffer.append(test.GetQuestion(userInfo.FLastQuestionNo));
            userInfo.updateUserInfo();
            if (FShowAnswer)
                System.out.println("Correct Answer: " + userInfo.FLastQuestionAnswer);
            FWaitingForInput = true;
        }
        else
        {
			sBuffer.append("您的输入错误，正确指令：");
			sBuffer.append("(N再挑战)。");
			//sBuffer.append("(S结束游戏)。");
            FWaitingForInput = true;
        }
		SMMOutput(sBuffer.toString());
    }

    private void ProcessWrongChoice(UserInfo userInfo)
        throws Exception
    {
        StringBuffer sBuffer = new StringBuffer();
        if (userInfo.FMsg.equalsIgnoreCase("S"))
        {
            userInfo.FStatus = UserInfo.GAME_CLOSE_MODE;
            userInfo.updateUserInfo();
            sBuffer.append("结束游戏:此挑战累计点数为").append(userInfo.FTotalBouns);
            sBuffer.append("。");

            StringBuffer sqlBuffer = new StringBuffer();
            sqlBuffer.append("SELECT * FROM user_info WHERE bet_user_id = '").append(userInfo.FUserId).append("'");
            sqlBuffer.append(" AND status = ").append(UserInfo.WAITING_ON_BET);
            ResultSet rs = FConnection.selectQuery(sqlBuffer.toString());
            while (rs.next())
            {
                String userId = rs.getString("user_id");
                UserInfo u = new UserInfo(FConnection, userId, "", rs);
                u.FStatus = UserInfo.GAME_CLOSE_MODE;
                u.FTotalBouns = 0;
                u.updateUserInfo();
                notifyLossBet(userId);
            }

            FWaitingForInput = false;
            PC_EMULATION = false;
        }
        else if (userInfo.FMsg.equalsIgnoreCase("N"))
        {
            userInfo.FStatus = UserInfo.QUESTION_MODE;
            userInfo.updateUserInfo();
			TestQuestions test = new TestQuestions(FConnection, userInfo, Flogout);
            sBuffer.append("第").append(userInfo.FLastQuestionNo).append("题：");
            sBuffer.append(test.GetQuestion(userInfo.FLastQuestionNo));
            if (FShowAnswer)
                System.out.println("Correct Answer: " + userInfo.FLastQuestionAnswer);
            FWaitingForInput = true;
        }
        else if (userInfo.FMsg.equalsIgnoreCase("G"))
        {
            userInfo.FStatus = UserInfo.BETCASH_MODE;
            userInfo.updateUserInfo();
            ProcessUserStatus(userInfo);
            FWaitingForInput = false;
        }
        else
        {
			sBuffer.append("您的输入错误，正确指令：");
			sBuffer.append("(N再挑战)。");
			//sBuffer.append("(G押注剩余点数)，");
			//sBuffer.append("(S结束游戏)。 ");
            FWaitingForInput = true;
        }
        SMMOutput(sBuffer.toString());
    }

    private void notifyWinBet(String userId)
    {
		FETTools.smsOutLog(userId, FETTools.charConvert("您押注的玩家破关。您的押注奖金将成于三倍。"), new String("CT"));
    }

    private void notifyLossBet(String userId)
    {
		FETTools.smsOutLog(userId, FETTools.charConvert("您押注的玩家破关失败。押注奖金将归零。"), new String("CT"));
    }

    private void  ProcessCorrectAnswerResponse(UserInfo userInfo, ScoreRules scoreRules)
        throws SQLException
    {
		userInfo.FTotalBouns = scoreRules.FCurrentBouns;
		if (userInfo.FLastQuestionNo == 20)
		{
			userInfo.FStatus = UserInfo.COMPLETED_MODE;
			//SMMOutput("恭喜您!!挑战抢红包,待活动结束后我们将会您奉上红包奖金,祝您快乐过新年。 ");
			SMMOutput("恭喜您!!!过关...你已经赢得本月大奖,详情请见emome网站");
            FWaitingForInput = false;
            StringBuffer sqlBuffer = new StringBuffer();
            sqlBuffer.append("SELECT * FROM user_info WHERE bet_user_id = '").append(userInfo.FUserId).append("'");
            sqlBuffer.append(" AND status = ").append(UserInfo.WAITING_ON_BET);
            ResultSet rs = FConnection.selectQuery(sqlBuffer.toString());
            while (rs.next())
            {
                String userId = rs.getString("user_id");
                UserInfo u = new UserInfo(FConnection, userId, "", rs);
                u.FStatus = UserInfo.GAME_CLOSE_MODE;
                u.FTotalBouns *= 3;
                u.updateUserInfo();
                notifyWinBet(userId);
            }

            PC_EMULATION = false;
		}
		else
		{
			userInfo.FStatus = UserInfo.RIGHT_CHOICE_MODE;
            StringBuffer sBuffer = new StringBuffer();
            sBuffer.append("恭喜答对了!现在奖励点数为 ").append(scoreRules.FCurrentBouns);
            //sBuffer.append("点,请继续答题回复N,(累计点数为");
			sBuffer.append("点,请继续答题回复N。 ");
            scoreRules.GetScoreTable(userInfo.FLastQuestionNo);
            //sBuffer.append(scoreRules.FFailBouns).append(")。 ");
			SMMOutput(sBuffer.toString());
            FWaitingForInput = true;
		}
		userInfo.updateUserInfo();
    }

    private void ProcessIncorrectAnswerResponse(UserInfo userInfo, ScoreRules scoreRules)
        throws SQLException
    {
        StringBuffer sBuffer = new StringBuffer();
		//userInfo.FLastQuestionNo = scoreRules.FFailNo;
   	    //userInfo.FTotalBouns = scoreRules.FFailBouns;
        userInfo.FTotalBouns = 0;

        //sBuffer.append("非常遗憾！您答错了，正确答案为：").append(userInfo.FLastQuestionAnswer);
		//if (userInfo.FLastQuestionNo < 1)
		{
			userInfo.FStatus = UserInfo.GAME_CLOSE_MODE;
            //sBuffer.append("，游戏结束。 ");
			sBuffer.append("真可惜!!别灰心…,再次挑战请回复PLAY。 ");

    		SMMOutput(sBuffer.toString());
		    userInfo.updateUserInfo();

            /*StringBuffer sqlBuffer = new StringBuffer();
            sqlBuffer.append("SELECT * FROM user_info WHERE bet_user_id = '").append(userInfo.FUserId).append("'");
            sqlBuffer.append(" AND status = ").append(UserInfo.WAITING_ON_BET);
            ResultSet rs = FConnection.selectQuery(sqlBuffer.toString());
            while (rs.next())
            {
                String userId = rs.getString("user_id");
                UserInfo u = new UserInfo(FConnection, userId, "", rs);
                u.FStatus = UserInfo.GAME_CLOSE_MODE;
                u.FTotalBouns = 0;
                u.updateUserInfo();
                notifyLossBet(userId);
            }*/

            FWaitingForInput = false;
            PC_EMULATION = false;
		}
		/*else
		{
			userInfo.FStatus = UserInfo.WRONG_CHOICE_MODE;
			sBuffer.append("。您的点数剩").append(userInfo.FTotalBouns);
            sBuffer.append("点，回复N可以从第").append(userInfo.FLastQuestionNo);
            sBuffer.append("题再一次挑战，欲押注请回复G，结束游戏点数请回复S。 ");
    		SMMOutput(sBuffer.toString());
            FWaitingForInput = true;
		}*/
    }

	private void  DetermineResponse(UserInfo userInfo)
        throws Exception
	{
		if (userInfo.FMsg.equalsIgnoreCase("1") ||
			userInfo.FMsg.equalsIgnoreCase("2") ||
			userInfo.FMsg.equalsIgnoreCase("3"))
		{
			ScoreRules scoreRules = new ScoreRules(FConnection, Flogout);
   			scoreRules.GetScoreTable(userInfo.FLastQuestionNo);
			if (userInfo.FLastQuestionAnswer == Integer.parseInt(userInfo.FMsg))
			{
                ProcessCorrectAnswerResponse(userInfo, scoreRules);
			}
			else
			{
                ProcessIncorrectAnswerResponse(userInfo, scoreRules);
			}
		}
		else if (userInfo.FMsg.equalsIgnoreCase("A") && userInfo.FAskFriend != 0) // Get Friend Help
		{
			userInfo.FStatus = UserInfo.ASK_FRIEND_MODE;
            if ( !FUnlimitedHelp )
    			userInfo.FAskFriend = 0;
			userInfo.updateUserInfo();
            ProcessUserStatus(userInfo);
		}
		else if (userInfo.FMsg.equalsIgnoreCase("B") && userInfo.FEliminate != 0) // Eliminate
		{
			userInfo.FStatus = UserInfo.ELIMINATE_MODE;
            if ( !FUnlimitedHelp )
			    userInfo.FEliminate = 0;
			userInfo.updateUserInfo();
            ProcessUserStatus(userInfo);
		}
		else if (userInfo.FMsg.equalsIgnoreCase("C") && userInfo.FSeekOnlineHelp != 0) // Seek Online help
		{
			userInfo.FStatus = UserInfo.SEEK_ONLINE_HELP_MODE;
            if ( !FUnlimitedHelp )
    			userInfo.FSeekOnlineHelp = 0;
			userInfo.updateUserInfo();
            ProcessUserStatus(userInfo);
		}
		else
		{
			StringBuffer sBuffer = new StringBuffer();
			sBuffer.append("您的输入错误，正确指令：");
			if (userInfo.FAskFriend != 0)
				sBuffer.append("(A请教朋友)，");
			if (userInfo.FEliminate != 0)
				sBuffer.append("(B消去法)，");
			if (userInfo.FSeekOnlineHelp != 0)
				sBuffer.append("(C请教线上网友)，");
			sBuffer.append("(1，2，3各题答案)。 ");
            FWaitingForInput = true;
			SMMOutput(sBuffer.toString());
		}
	}

	private void AskFriend(UserInfo userInfo)
	{
		/*
        StringBuffer sBuffer = new StringBuffer();
		sBuffer.append("请朋友作答： 请输入朋友手机号码。 ");
		userInfo.FStatus = UserInfo.WAITING_FOR_FRIEND_HELP;
		//userInfo.FStatus = UserInfo.QUESTION_MODE;
		userInfo.updateUserInfo();
        */
        int [] twoOfOne = new int[2];
        int assigned = 2;
        for (int i = 1 ; i <= 3; i++)
        {
            if (i != userInfo.FLastQuestionAnswer)
            {
                twoOfOne [2 - assigned] = i;
                assigned--;
            }
        }
        twoOfOne[((int)(Math.random() * 1000)) % 2] = userInfo.FLastQuestionAnswer;
        StringBuffer sBuffer = new StringBuffer();
        sBuffer.append("请朋友作答: 答案为(").append(twoOfOne[((int)(Math.random() * 1000)) % 2]).append(") ");
        userInfo.FStatus = UserInfo.WAITING_FOR_RESPONSE_MODE;
		userInfo.updateUserInfo();
		SMMOutput(sBuffer.toString());
        FWaitingForInput = true;
	}

	/*private void WaitingForFriendHelp(UserInfo userInfo)
	{
		try
		{
			if (!FMsg.startsWith("09"))
				throw new Exception();
			Integer.parseInt(userInfo.FMsg);
			StringBuffer sBuffer = new StringBuffer();
			sBuffer.append("问题已寄出给：").append(userInfo.FMsg).append(" ");
			userInfo.FStatus = UserInfo.QUESTION_MODE;
			userInfo.updateUserInfo();
			SMMOutput(sBuffer.toString());
			postQuestionToOther(userInfo.FMsg, userInfo.FLastQuestionId);
		}
		catch (Exception e)
		{
		}
	}*/

	private void postQuestionToOther(String OherMobileId, int QuestionId)
	{
		if (OherMobileId != null &&
			OherMobileId.length() > 0)
		{
		}
	}

	private void Eliminate(UserInfo userInfo)
	{
		StringBuffer sBuffer = new StringBuffer();
		sBuffer.append("消去法: 答案有可能是");
		int used = 2;
		boolean hasAns = false;
		if ( userInfo.FLastQuestionAnswer == 1)
		{
			sBuffer.append("(").append(userInfo.FLastQuestionAnswer).append(")或");
			used--;
			hasAns = true;;
		}
		while (used > 0)
		{
			int randAns = (int)(Math.random() * 3) + 1;
			if (!hasAns)
			{
				if ( randAns != userInfo.FLastQuestionAnswer &&
					 used != 1 &&
					 userInfo.FLastQuestionAnswer > randAns )
				{
					sBuffer.append("(").append(randAns).append(")或");
					used--;
				}
				else if ( randAns == userInfo.FLastQuestionAnswer )
				{
					if ( !(randAns == 3 && used == 2) )
					{
						sBuffer.append("(").append(userInfo.FLastQuestionAnswer).append(")或");
						used--;
						hasAns = true;;
					}
				}
			}
			else
			{
				if ( randAns != userInfo.FLastQuestionAnswer &&
					 userInfo.FLastQuestionAnswer < randAns )
				{
					sBuffer.append("(").append(randAns).append(")或");
					used--;
				}
			}
		}
		sBuffer.deleteCharAt(sBuffer.length() - 1);
		sBuffer.append(" ");
		userInfo.FStatus = UserInfo.WAITING_FOR_RESPONSE_MODE;
		userInfo.updateUserInfo();
		SMMOutput(sBuffer.toString());
        FWaitingForInput = true;
	}

	private void SeekOnlineHelp(UserInfo userInfo)
	{
		StringBuffer sBuffer = new StringBuffer();
		/*
		sBuffer.append("请线上玩家作答，请等待其它玩家帮忙。 ");
        userInfo.FStatus = UserInfo.QUESTION_MODE;
		userInfo.seekOnlineHelp();
		userInfo.updateUserInfo();
		SMMOutput(sBuffer.toString());
		postQuestionToOther(userInfo.FOnlineUserId[0], userInfo.FLastQuestionId);
		postQuestionToOther(userInfo.FOnlineUserId[1], userInfo.FLastQuestionId);
		postQuestionToOther(userInfo.FOnlineUserId[2], userInfo.FLastQuestionId);
		postQuestionToOther(userInfo.FOnlineUserId[3], userInfo.FLastQuestionId);
        */
        int left = 10;
        int []totalPer = new int[3];
        int max = 0;
        int maxIndex = 0;
        for (int i = 0 ; i < 2 ; i++)
        {
            if (left > 0)
                totalPer[i] = ((int) (Math.random() * left) + 1);
            else
                totalPer[i] = 0;
            left -= totalPer[i];
            if (totalPer[i] > max)
            {
                max = totalPer[i];
                maxIndex = i;
            }
        }
        totalPer[2] = left;
        if (totalPer[2] > max)
        {
            max = totalPer[2];
            maxIndex = 2;
        }


        if ((maxIndex + 1) != userInfo.FLastQuestionAnswer)
        {
            int swap;
            for (int i = 0 ; i < 3; i++)
            {
                swap = totalPer[maxIndex];
                totalPer[maxIndex] = totalPer[userInfo.FLastQuestionAnswer - 1];
                totalPer[userInfo.FLastQuestionAnswer - 1] = swap;
            }
        }
        sBuffer.append("请教线上朋友: 机率是-答案(1) ").append(totalPer[0] * 10).append("%，");
        sBuffer.append("答案(2) ").append(totalPer[1] * 10).append("%，");
        sBuffer.append("答案(3) ").append(totalPer[2] * 10).append("%，请回答。");
		userInfo.FStatus = UserInfo.WAITING_FOR_RESPONSE_MODE;
		userInfo.updateUserInfo();
		SMMOutput(sBuffer.toString());
        FWaitingForInput = true;
	}

	//=================================================================================
	private void logUserInfo(UserInfo userInfo)
	{
		if (DebugFlag)
		{
			Flogout.println( "CitizenTest:");
			Flogout.println( "QuestionIndex: " + userInfo.FLastQuestionNo );
			Flogout.println( "AnswerMode: " + userInfo.FStatus );
			Flogout.println( "LastQuestionAnswer: " + userInfo.FLastQuestionAnswer );
			//Flogout.println( "BetUser: " + bUser );
		}
	}

	//=================================================================================
	//=================================================================================
	public void sendTCCMSG(String sUrl)
	{
		try
		{
			URL  u  = new URL(sUrl);
			BufferedInputStream bufInStream = new BufferedInputStream(u.openStream());
			BufferedOutputStream fileBufOutStream = new BufferedOutputStream(new FileOutputStream("Result.res"));
			byte []buffer = new byte[1024];
			int readSize;
			do
			{
				readSize = bufInStream.read(buffer, 0, 1024);
				fileBufOutStream.write(buffer, 0, readSize);
			} while (readSize > 0);
			bufInStream.close();
			fileBufOutStream.close();
			//BufferedReader bufferReader  = new BufferedReader( new InputStreamReader(new BufferedInputStream(u.openStream())));
			//AnsiString s = bufferReader.readLine();
			//bufferReader.readLine();
			//bufferReader.close();

		}
		catch (IOException e)
		{
			System.err.println(e);
		}
	}

	//=================================================================================
	public void SMMOutput(String smg)
	{
		try
		{
			System.out.println(smg);
			if ( PC_EMULATION )
            {
				FOutput.print( smg );
            }
			else
            {
                FETTools.smsOutLog(FPhoneID, FETTools.charConvert(smg), new String("CT"));
				//FStrBufferOutput.append(smg);
            }
		}
		catch(Exception e)
		{
		}
	}

	//=================================================================================


}

