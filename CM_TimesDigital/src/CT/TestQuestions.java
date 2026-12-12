/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package  CT;
import java.io.*;
import java.util.*;
import java.net.*;
import java.sql.*;

public class TestQuestions
{
  //Public argument
	private DAOConnection FConnection;
	private PrintStream	FLogOutput; //Logout
	//
	//private String  		BetFriendName[]={" "," "," "," "},bFriend;
	//private int  			BetQuest[]={0,0,0,0},bQuestion;

	int FID;
	String FQuestionBody;
	String FQuestionA1;
	String FQuestionA2;
	String FQuestionA3;
	int    FCorrectAnswer;
	int    FLevel;
    int    FType;

	UserInfo FUserInfo;

	//=================================================================================
	/**load DataBase*/
	public TestQuestions(DAOConnection con, UserInfo userInfo, PrintStream Output)
	{
		FConnection  = con;
		FLogOutput = Output;
		FUserInfo = userInfo;
	}

	//=================================================================================
	private int getTestLevel(int QuestionNo)
	{
		//Get ScoreTable
		try
		{
			ScoreRules FScoreRules = new ScoreRules(FConnection, FLogOutput);
			FScoreRules.GetScoreTable(QuestionNo);
			//DebugMessage
			if (CitizenTest.DebugFlag)
			{
				FLogOutput.println( "getTestLevel:");
				FLogOutput.println( "CurrentNO = " + FScoreRules.FCurrentNo );
				FLogOutput.println( "FailNo = " + FScoreRules.FFailNo );
				FLogOutput.println( "CurrentBouns = " + FScoreRules.FCurrentBouns );
				FLogOutput.println( "FailBouns = " + FScoreRules.FFailBouns );
				FLogOutput.println( "Level = " + FScoreRules.FLevel );
			}
			return FScoreRules.FLevel;
		}
		catch(Exception e)
		{
			//DebugMessage
			if (CitizenTest.DebugFlag)
				e.printStackTrace();
		}
		return -1;
  }

	//=================================================================================
	public void GetOldQuestion(int Index,int nQuestion)
	{
		String rQuestion = "";
		int rand;

		try
		{
			//Get ScoreTable
			int hardLevel = getTestLevel(Index);
			//
			String sQuery    = "SELECT * FROM questions WHERE Level=" + hardLevel;

			ResultSet rslt = FConnection.selectQuery(sQuery);
			rslt.setFetchDirection(ResultSet.FETCH_UNKNOWN );
			//
			if (rslt.absolute(nQuestion))
			//if (rslt.next())
			{
				GetRecord(rslt);
			}
			rslt.close();
		}
		catch(Exception e)
		{
			//DebugMessage
			if (CitizenTest.DebugFlag)
				e.printStackTrace();
		}
	}

	//=================================================================================
	public String GetQuestion(int QuestionNo)
	{
		int level = getTestLevel(QuestionNo);
		int questionId = RandAQuestion(level);
		if (questionId >= 0)
			return SelectQuestion(questionId);
		return null;
	}

	//=================================================================================
	private String SelectQuestion(int randQuestId)
	{
		try
		{

			String mtqQuery  = "SELECT * FROM questions WHERE ID = " +
								randQuestId;

			ResultSet rslt = FConnection.selectQuery(mtqQuery);
			//rslt.setFetchDirection(ResultSet.FETCH_UNKNOWN );
			if (rslt.next())
			{
				GetRecord(rslt);
				rslt.close();
				InsertQuestion(randQuestId);
				FUserInfo.FLastQuestionAnswer = FCorrectAnswer;
				FUserInfo.FLastQuestionId = randQuestId;
				//FUserInfo.FLastQuestionNo++;
				FUserInfo.FStatus = UserInfo.WAITING_FOR_RESPONSE_MODE;
				FUserInfo.updateUserInfo();

				StringBuffer questionStr = new StringBuffer();
				questionStr.append(FQuestionBody).append(" 1.").append(FQuestionA1);
				questionStr.append(" 2.").append(FQuestionA2);
				questionStr.append(" 3.").append(FQuestionA3);
				if (FUserInfo.FAskFriend != 0)
					questionStr.append(" A.请教朋友");
				if (FUserInfo.FEliminate != 0)
					questionStr.append(" B.消去法");
				if (FUserInfo.FSeekOnlineHelp != 0)
					questionStr.append(" C.请教线上网友");
				questionStr.append("，请回答！");
				return questionStr.toString();
			}
			rslt.close();
		}
		catch(Exception e)
		{
			//DebugMessage
			if (CitizenTest.DebugFlag)
				e.printStackTrace();
		}
		return null;
	}


  //=================================================================================
  public void InsertQuestion(int questionId)
  {
	try
	{
		//
        StringBuffer sBuffer = new StringBuffer();

		sBuffer.append("INSERT INTO player_question_log (user_id, no, question_no) VALUES (");
        sBuffer.append("'").append(FUserInfo.FUserId).append("', ");
		sBuffer.append(FUserInfo.FLastQuestionNo).append(", ");
		sBuffer.append(questionId).append(")");
		FConnection.insertQuery(sBuffer.toString());
	}
	catch(Exception e)
	{
		//DebugMessage
		if (CitizenTest.DebugFlag)
			e.printStackTrace();
	}
  }

	//=================================================================================
	private int RandAQuestion(int level)
	{
		try
		{
			int rand;
			String mtqQuery  = "SELECT ID FROM questions WHERE Level=" + level;

			ResultSet rslt = FConnection.selectQuery(mtqQuery);
			//rslt.setFetchDirection(ResultSet.FETCH_UNKNOWN );
			//
                        System.out.println();
			int Count = FConnection.getResultSetCount(rslt);
			//DebugMessage
			if (CitizenTest.DebugFlag)
				FLogOutput.println( "SMSTest-Avail Question count = " + Count );
			do
			{
				rand = ((int)(Math.random()*Count)) + 1;
				rslt.absolute(rand);
				rand = rslt.getInt("ID");
				if ( !IsOldmtqDB(rand) ) // if not exist
				{
					break;
				}
			} while (true);
			rslt.close();
			return rand;
		}
		catch(Exception e)
		{
			//DebugMessage
			if (CitizenTest.DebugFlag)
				e.printStackTrace();
		}
		return -1;
	}

	//=================================================================================
	public boolean IsOldmtqDB(int mtqQuestNo)
	{
		boolean isExist = false;
		try
		{
                  StringBuffer sBuffer = new StringBuffer();
                  sBuffer.append("SELECT * FROM player_question_log WHERE question_no = ").append(mtqQuestNo);
                  sBuffer.append(" AND user_id = '").append(FUserInfo.FUserId).append("'");
                  ResultSet rslt = FConnection.selectQuery(sBuffer.toString());
			//rslt.setFetchDirection(ResultSet.FETCH_UNKNOWN );
			//
                  if (rslt.next())
			isExist = true; // if exist return true
			rslt.close();
                  }
		catch(Exception e)
		{
			//DebugMessage
			if (CitizenTest.DebugFlag)
				e.printStackTrace();
		}
		return isExist;
	}

	//=================================================================================
	public boolean IsRightAnswer(int UserAnswer)
	{
		return (UserAnswer == FCorrectAnswer);
	}

	//=================================================================================
	private void GetRecord(ResultSet rslt)
	{
		try
		{
			FID 		     = rslt.getInt("ID");
			FQuestionBody  = rslt.getString("question_body");
			FQuestionA1    = rslt.getString("question_a1");
			FQuestionA2    = rslt.getString("question_a2");
			FQuestionA3    = rslt.getString("question_a3");
			FCorrectAnswer = rslt.getInt("correct_answer");
			FLevel         = rslt.getInt("level");
            FType          = rslt.getInt("type");
		}
		catch(Exception e)
		{
			//DebugMessage
			if (CitizenTest.DebugFlag)
				e.printStackTrace();
		}
	}

	//=================================================================================
	/**Get Friend method*/
/*    public String GetFriend()
	{
		try
		{
		String FriendName[]={"李","林","陈","黄","杨","王","蔡","曾","张","刘"};
		String FriendSex[]={"先生","小姐"};
		String FriendSexAdj[]={"他","她"};
		String FriendAdj[]={"应该是","好象是","可能是","大概是"};
		String FName,FSex,FSexAdj,FAdj;
		//int    CollectAnswer[][]={{2,3,4},{1,3,4},{1,2,4},{1,2,3}};
		int    CollectAnswer[][]={{2,3},{1,3},{1,2}};

		int Frand,FAnswer=1;
		//Random FriendName
		Frand   =(int)(Math.random()*10);
		FName   = FriendName[Frand];
		//Random FriendSex
		Frand   =(int)(Math.random()*2);
		FSex    = FriendSex[Frand];
		//Random FriendSexAdj
		Frand   =(int)(Math.random()*2);
		FSexAdj = FriendSexAdj[Frand];
		//Random FriendAdj
		Frand   =(int)(Math.random()*4);
		FAdj    = FriendAdj[Frand];
		//Random Answer
		Frand   =(int)(Math.random()*100);
		if (Frand>=0 && Frand<70)
		{
		  FAnswer = sCorrectAnswer;
		}
		else if (Frand>=70 && Frand<85)
		{
		  FAnswer = CollectAnswer[sCorrectAnswer-1][0];
		}
		else if (Frand>=85 && Frand<100)
		{
		  FAnswer = CollectAnswer[sCorrectAnswer-1][1];
		}
		return ("您设定的朋友是"+FName+FSex+", "+FSexAdj+"说: 答案"+FAdj+FAnswer+".请回答!");
	}
	catch(Exception e)
	{
		//DebugMessage
		if (CitizenTest.DebugFlag)
			e.printStackTrace();
	}
	return "";
  }
*/
	//=================================================================================
	/**Get summon method*/
	public String GetSummon()
	{
		{
			String CorrectAnswer,ErrorAnswer;
			int Frand, FAnswer = 1;
			//Random Answer
			do
			{
				Frand = (int)(Math.random()*3)+1;
			} while (Frand == FCorrectAnswer);

			FAnswer = Frand; //错误答案
			if (FCorrectAnswer<FAnswer)
			{
				return( "现在只剩下 "+ FCorrectAnswer+"."+ GetAnswerString(FCorrectAnswer)
				 + " "+ FAnswer + "." + GetAnswerString(FAnswer));
			}
			else
			{
				return( "现在只剩下 "+FAnswer+"."+GetAnswerString(FAnswer)+" "+
						FCorrectAnswer+"."+GetAnswerString(FCorrectAnswer));
			}
		}
	}

	//=================================================================================
	public String GetAnswerString(int Index)
	{
		if (Index == 1)
			return FQuestionA1;
		else if (Index==2)
			return FQuestionA2;
		else if (Index==3)
			return FQuestionA3;
		return null;
	}

	//=================================================================================
	/**Get OnlineFriend method*/
	public String GetOnlineFriend()
	{
		try
		{
			int    Frand[]={0,0,0};
			int    CollectAnswer[][]={{2,3},{1,3},{1,2}};
			String sAnswer1,sAnswer2,sAnswer3,sAnswer4;

			//Random Answer
			int FIndex1 = CollectAnswer[FCorrectAnswer-1][0]-1;
			int FIndex2 = CollectAnswer[FCorrectAnswer-1][1]-1;
			//int FIndex3 = CollectAnswer[sCorrectAnswer-1][2]-1;
			//
			Frand[FCorrectAnswer-1] = (int)(Math.random()*10)+35+1;
			Frand[FIndex1] = (int)(Math.random()*(100-Frand[FCorrectAnswer-1]))+1;

			if (Frand[FIndex1] >= (100 - Frand[ FCorrectAnswer - 1 ]))
				Frand[FIndex2] = 0;
			else
				Frand[FIndex2] = 100 - Frand[FCorrectAnswer-1] - Frand[FIndex1];
			//
			StringBuffer stat = new StringBuffer();
			stat.append(" 1. ").append(Frand[0]).append("%").append(FQuestionA1);
			stat.append(" 2. ").append(Frand[1]).append("%").append(FQuestionA2);
			stat.append(" 1. ").append(Frand[2]).append("%").append(FQuestionA3);
			return( "线上网友民调显示: " + stat.toString());
	}
	catch(Exception e)
	{
		//DebugMessage
		if (CitizenTest.DebugFlag)
			e.printStackTrace();
	}
	return "";
  }
/*  //=================================================================================
  public String GetBetFriend(String MobilPhone)
  {
	try
	{
		String  tempString;
		int     gIndex=0,tempRand=0;
		int     rand[] = {-1,-1,-1,-1};
		int     rSeed = 0;
		boolean RandFlag=false;
		//
		CTUserDB ctuUserDB     = new CTUserDB(FConnection, "UserDBTable", FLogOutput,MobilPhone);
		rSeed  				   = ctuUserDB.GetAllUserDBCount(FConnection,"UserDBTable");
		if ( rSeed < 4 )
			return null;
		//Random BetFriendName
		do
		{
			if (gIndex==0)
			{
				tempRand	= (int)(Math.random()*rSeed)+1;
				ctuUserDB.GetUserDB(tempRand);
				BetFriendName[gIndex] = ctuUserDB.getUDB_UserID();
				rand[gIndex]		  = tempRand;
			}
			else
			{
				do
				{
					tempRand = (int)(Math.random()*rSeed)+1;
					ctuUserDB.GetUserDB(tempRand);
					tempString = ctuUserDB.getUDB_UserID();
					if ( (tempRand!=rand[0]) && (tempRand!=rand[1])
						&& (tempRand!=rand[2]) && (tempRand!=rand[3]) )
					{
					  BetFriendName[gIndex] = tempString;
					  rand[gIndex]		    = tempRand;
					  RandFlag = true;
					}
				} while (!RandFlag);
			}
			BetQuest[gIndex] = ctuUserDB.getUDB_UserQuestNo();
			SetBetGameDB("BetGameTable",gIndex);
			RandFlag = false;
			gIndex++;
		} while(gIndex <= 3);
		//
		return( "押注: " + BetFriendName[0] + "(1)目前第" + BetQuest[0]+"题 ,"
				+ BetFriendName[1] + "(2)目前第" + BetQuest[1]+"题 ,"
				+ BetFriendName[2] + "(3)目前第" + BetQuest[2]+"题 ,"
				+ BetFriendName[3] + "(4)目前第" + BetQuest[3]+"题. 结束游戏累积点数S." );
	}
	catch(Exception e)
	{
		//DebugMessage
		if (CitizenTest.DebugFlag)
			e.printStackTrace();
	}
	return null;
  }
*/

/*  //=================================================================================
  public void SetBetGameDB(String bTable,int Index)
  {
	try
	{
		int n = Index+1;
		String stQuery  = "UPDATE "+bTable+" SET BetFriend = "+"'"+BetFriendName[Index]+"'"+", "
						   +"BetQuestion = "+BetQuest[Index]
						   +" WHERE BetNo = "+n;
		con.updateQuerry(stQuery);
	}
	catch(Exception e)
	{
		//DebugMessage
		if (CitizenTest.DebugFlag)
			e.printStackTrace();
	}
  }
*/
  //=================================================================================
  /*public void GetBetGameDB(String bTable,int Index)
  {
	try
	{
		int n = Index-1;
		String stQuery = "SELECT * FROM " + bTable + " WHERE BetNo = " + Index ;

		rslt 			 = con.executeQuerry(stQuery);
		rslt.setFetchDirection(ResultSet.FETCH_UNKNOWN );
		//
		if (rslt.next())
		{
		  bFriend	= rslt.getString("BetFriend");
		  bQuestion = rslt.getInt("BetQuestion");
		}
	}
	catch(Exception e)
	{
		//DebugMessage
		if (CitizenTest.DebugFlag)
		  e.printStackTrace();
	}
  }*/
}

