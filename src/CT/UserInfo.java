package  CT;
/**
 * Title:        CitizenTest
 * Description:
 * Copyright: Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Company: China Motion IT Ltd.
 * @author Nash Tsai
 * @version 1.0
 */

import java.io.*;
import java.util.*;
import java.sql.*;


public class UserInfo
{
	public static final int START_MODE    = 0; // 开始游戏模式
	public static final int QUESTION_MODE = 1; // 问题模式
	public static final int RIGHT_CHOICE_MODE = 2; // 选择模式
	public static final int WRONG_CHOICE_MODE = 3; // 押注模式
	public static final int BETCASH_MODE  = 4; // 押注点数模式
	public static final int WAITING_FOR_RESPONSE_MODE = 5;
	public static final int ASK_FRIEND_MODE = 6;
	public static final int ELIMINATE_MODE = 7;
	public static final int SEEK_ONLINE_HELP_MODE = 8;
	public static final int FAILED_MODE = 9;
	public static final int WAITING_FOR_FRIEND_HELP = 11;
	public static final int WAITING_FOR_ONLINE_HELP = 12;
    public static final int WAITING_FOR_BET_ID = 13;

    public static final int WAITING_ON_BET = 64;
	public static final int COMPLETED_MODE = 128;
    public static final int GAME_CLOSE_MODE = 255;

    static final int GAME_TIME_SECONDS = 7200;

	int FStartTime = (int) (System.currentTimeMillis() / (long)1000);
	int FStatus = START_MODE;
	int FLastQuestionNo = 1;
	int FLastQuestionAnswer = -1;
	int FLastQuestionId = 0;
	int FTotalBouns = 0;
	int FAskFriend = 1;
	int FEliminate = 1;
	int FSeekOnlineHelp = 1;
	String FBetUserId = "";
    String []FOnlineUserId = new String[4];
	//String FOnlineUserId_1 = "";
	//String FOnlineUserId_2 = "";
	//String FOnlineUserId_3 = "";
	//String FOnlineUserId_4 = "";

	private DAOConnection FConnection;
	String FUserId;
	String FMsg;

    public UserInfo(DAOConnection connection, String userId, String msg, ResultSet rs)
		throws SQLException
	{
        FConnection = connection;
        FUserId = userId;
        FMsg = msg;
		RetrieveData(rs);
    }

	public UserInfo(DAOConnection connection, String userId, String msg)
		throws SQLException
	{
        for (int i = 0 ; i < 4; i++)
        {
            FOnlineUserId[i] = "";
        }
		FConnection = connection;
		FUserId = userId;
		FMsg = msg;
		InsertUserInfo();
	}
	//=================================================================================
	private void RetrieveData(ResultSet rs)
		throws SQLException
	{
		FStartTime = rs.getInt("start_time");
		FStatus = rs.getInt("status");
		FLastQuestionNo = rs.getInt("last_question_no");
		FLastQuestionAnswer = rs.getInt("last_question_answer");
		FLastQuestionId = rs.getInt("last_question_id");
		FTotalBouns = rs.getInt("total_bouns");
		FAskFriend = rs.getInt("ask_friend");
		FEliminate = rs.getInt("eliminate");
		FSeekOnlineHelp = rs.getInt("seek_online_help");
		FBetUserId = rs.getString("bet_user_id");
		FOnlineUserId[0] = rs.getString("online_user_id_1");
        if (FOnlineUserId[0] == null)
            FOnlineUserId[0] = "";
		FOnlineUserId[1] = rs.getString("online_user_id_2");
        if (FOnlineUserId[1] == null)
            FOnlineUserId[1] = "";
		FOnlineUserId[2] = rs.getString("online_user_id_3");
        if (FOnlineUserId[2] == null)
            FOnlineUserId[2] = "";
		FOnlineUserId[3] = rs.getString("online_user_id_4");
        if (FOnlineUserId[3] == null)
            FOnlineUserId[3] = "";
	}
	//=================================================================================
	/*private void RemoveUserData()
	{
		String deleteSql = "DELETE FROM user_info WHERE user_id = '";
		deleteSql += FUserId;
		deleteSql += "'";
		FConnection.deleteQuery(deleteSql);
		deleteSql = "DELETE FROM ";
		deleteSql += FUserId;
		FConnection.deleteQuery(deleteSql);
		//String dropTableSql = "DROP TABLE " + FUserId;
		//FConnection.excuteSQL(dropTableSql);
	}*/

	private void InsertUserInfo()
	{
			StringBuffer query = new StringBuffer();
			query.append("INSERT INTO user_info (user_id, start_time , last_question_no, status, last_question_answer) VALUES (");
			query.append('\'').append(FUserId).append('\'').append(" , ");
			query.append(String.valueOf(FStartTime)).append(" , ");
			query.append(String.valueOf(FLastQuestionNo)).append(" , ");
			query.append(String.valueOf(FStatus)).append(" , ");
			query.append(String.valueOf(FLastQuestionAnswer)).append(" )");
			FConnection.insertQuery(query.toString());
	}

	public void updateUserInfo()
	{
		StringBuffer updateQuery = new StringBuffer();
		updateQuery.append("UPDATE user_info SET ");
		updateQuery.append("  last_question_no = ").append(FLastQuestionNo);
		updateQuery.append(",  last_question_answer = ").append(FLastQuestionAnswer);
		updateQuery.append(",  last_question_id = ").append(FLastQuestionId);
		updateQuery.append(",  status = ").append(FStatus);
		updateQuery.append(",  total_bouns = ").append(FTotalBouns);
		updateQuery.append(",  ask_friend = ").append(FAskFriend);
		updateQuery.append(",  eliminate = ").append(FEliminate);
		updateQuery.append(",  seek_online_help = ").append(FSeekOnlineHelp);
        if (FOnlineUserId[0] != null && FOnlineUserId[0].length() > 0)
    		updateQuery.append(",  online_user_id_1 = ").append("'").append(FOnlineUserId[0]).append("'");
        if (FOnlineUserId[1] != null && FOnlineUserId[1].length() > 0)
		    updateQuery.append(",  online_user_id_2 = ").append("'").append(FOnlineUserId[1]).append("'");
        if (FOnlineUserId[2] != null && FOnlineUserId[2].length() > 0)
	    	updateQuery.append(",  online_user_id_3 = ").append("'").append(FOnlineUserId[2]).append("'");
        if (FOnlineUserId[3] != null && FOnlineUserId[3].length() > 0)
    		updateQuery.append(",  online_user_id_4 = ").append("'").append(FOnlineUserId[3]).append("'");
        if (FBetUserId != null && FBetUserId.length() > 0)
    		updateQuery.append(",  bet_user_id = ").append("'").append(FBetUserId).append("'");
		updateQuery.append("  WHERE user_id = '").append(FUserId).append("'");
		updateQuery.append("  AND start_time = ").append(FStartTime);

		FConnection.updateQuery(updateQuery.toString());
	}

    public void seekTop4Rank()
    {
        int nowSeconds =  (int) (System.currentTimeMillis() / (long)1000);
		StringBuffer sBuffer = new StringBuffer();
		sBuffer.append("SELECT user_id, last_question_no FROM user_info WHERE user_id <> '").append(FUserId).append("'");
        sBuffer.append(" AND start_time > ").append( nowSeconds - UserInfo.GAME_TIME_SECONDS );
        sBuffer.append(" AND status <> ").append( UserInfo.GAME_CLOSE_MODE );
        sBuffer.append(" AND status <> ").append( UserInfo.COMPLETED_MODE );
        sBuffer.append(" AND status <> ").append( UserInfo.WAITING_ON_BET );
        sBuffer.append(" AND status <> ").append( UserInfo.WAITING_FOR_BET_ID );
        sBuffer.append(" ORDER BY last_question_no desc");

        try
        {
    		ResultSet rs = FConnection.selectQuery(sBuffer.toString());
            int rsCount = FConnection.getResultSetCount(rs);
            if (rsCount < 5)
            {
                StringBuffer sOnlineId = new StringBuffer();
                sOnlineId.append("online_user_id_");
                for (int i = 0; i < rsCount; i++)
                {
                    rs.absolute(i + 1);
                    sOnlineId.append(i + 1);
                    FOnlineUserId[i] = rs.getString(sOnlineId.toString());
                    if (FOnlineUserId[i] == null)
                        FOnlineUserId[i] = "";
                    sOnlineId.delete(sOnlineId.length() - 1, sOnlineId.length());
                }

                for (int i = rsCount - 1; i < 4; i++)
                {
                    FOnlineUserId[i] = "";
                }
            }
            else
            {
                StringBuffer sOnlineId = new StringBuffer();
                sOnlineId.append("online_user_id_");
                for (int i = 0; i < 4; i++)
                {
                    rs.absolute(i + 1);
                    sOnlineId.append(i + 1);
                    FOnlineUserId[i] = rs.getString(sOnlineId.toString());
                    if (FOnlineUserId[i] == null)
                        FOnlineUserId[i] = "";
                    sOnlineId.delete(sOnlineId.length() - 1, sOnlineId.length());
                }
            }
        }
        catch (Exception e)
        {
        }
    }

	public void seekOnlineHelp()
	{
		StringBuffer sBuffer = new StringBuffer();
		sBuffer.append("SELECT user_id FROM user_info WHERE user_id <> '").append(FUserId).append("'");

		ResultSet rs = FConnection.selectQuery(sBuffer.toString());
		String selectedId[] = new String[4];
		selectedId[0] = selectedId[1] = selectedId[2] = selectedId[3] = null;
		int rsCount = FConnection.getResultSetCount(rs);
		int idLeft = 4;
		if (rsCount < 5)
		{
			int i = 0;
			try
			{
				while (rs.next())
				{
					selectedId[i] = rs.getString("user_id");
					i++;
				}
			}
			catch (Exception e)
			{
			}
		}
		else
		{
			boolean exist;
			int randId;
			try
			{
				while (idLeft > 0)
				{
					randId = (int) (Math.random() * rsCount);
					if ( rs.absolute(randId) )
					{
						String s = rs.getString("user_id");
						exist = false;
						for (int i = (4 - idLeft) - 1; i >= 0 ; i--)
						{
							if (s.equals(selectedId[i]))
							{
								exist = true;
							}
						}
						if (!exist)
						{
							selectedId[4 - idLeft] = s;
							idLeft--;
						}
					}
				}
			}
			catch (Exception e)
			{
			}
		}
        for (int i = 0; i < 4; i++)
        {
		    if (selectedId[i] != null)
    			FOnlineUserId[i] = selectedId[i];
            else
                FOnlineUserId[i] = "";
        }
	}
}

