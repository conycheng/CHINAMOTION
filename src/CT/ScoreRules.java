/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package  CT;

import java.io.*;
import java.util.*;
import java.net.*;
import java.sql.*;

public class ScoreRules
{
    //Public argument
    private PrintStream FLogOutput;
    //
    private DAOConnection FConnection;
    int  FCurrentNo;
    int  FFailNo;
    int  FCurrentBouns;
    int  FFailBouns;
    int  FLevel;


    //=================================================================================
    /**load DataBase*/
    public ScoreRules(DAOConnection con, PrintStream logout)
    {
        FConnection    = con;
        FLogOutput     = logout;
    }

    //=================================================================================
    public void GetScoreTable(int QuestioinNo)
    {
        try
        {
            String stQuery = "SELECT * FROM score_rules WHERE current_no = " + QuestioinNo;
      	    ResultSet rsltST = FConnection.selectQuery(stQuery);
            //rsltST.setFetchDirection(ResultSet.FETCH_UNKNOWN );

            if (rsltST.next())
            {
                GetSTRecord(rsltST);
            }
        }
        catch(Exception e)
        {
            //DebugMessage
            if (CitizenTest.DebugFlag)
                e.printStackTrace();
        }
    }

    //=================================================================================
    public boolean GetSTRecord(ResultSet rs)
    {
        try
        {
            FCurrentNo    = rs.getInt("current_no");
            FFailNo 	   = rs.getInt("fail_no");
            FCurrentBouns = rs.getInt("current_bouns");
            FFailBouns    = rs.getInt("fail_bouns");
            FLevel        = rs.getInt("hard_level");
            //
            //DebugMessage
            if (CitizenTest.DebugFlag)
            {
                FLogOutput.println( "SMSScoreTable:" );
                FLogOutput.println( "CurrentNO = " + FCurrentNo );
                FLogOutput.println( "FailNo = " + FFailNo );
                FLogOutput.println( "CurrentBouns = " + FCurrentBouns );
                FLogOutput.println( "FailBouns = " + FFailBouns );
                FLogOutput.println( "Level = " + FLevel );
            }
            return true;
        }
        catch(Exception e)
        {
		    //DebugMessage
            if (CitizenTest.DebugFlag)
                e.printStackTrace();
        }
        return false;
    }
}
