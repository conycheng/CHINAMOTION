/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package  CT;

import java.io.*;
import java.util.*;
import java.net.*;
import java.sql.*;

public class DAOConnection
{
	private    boolean     FShowDebugMessage;
        private    boolean     FIsConnectionFromPool = false;
        private    ConnectionPool FConnectionPool = null;
	protected  PrintStream FOutput; //logging
	protected  Connection  FConnection = null;
	protected  Statement   FLastStatement = null;


    public DAOConnection(ConnectionPool connectionPool,
                         PrintStream output, boolean ShowDebugMessage)
        throws Exception
    {
		FOutput = output;
		FShowDebugMessage = ShowDebugMessage;
        FIsConnectionFromPool = true;
        FConnectionPool = connectionPool;
        FConnection = FConnectionPool.getConnection();
    }

	//=================================================================================
	protected DAOConnection(PrintStream output, boolean ShowDebugMessage)
	{
		FOutput = output;
		FShowDebugMessage = ShowDebugMessage;
	}

	//=================================================================================
	//Deconstruct
	protected void finalize()
	{
        if (!FIsConnectionFromPool)
    		closeConnection();
        else
            FConnectionPool.free(FConnection);
	}

	//=================================================================================
	public Connection getConnection()
	{
		return FConnection;
	}

    public Statement getStatement()
    {
        return FLastStatement;
    }

    public PreparedStatement getPreparedStatement(String PreparedSQL)
    {
        if (FConnection != null)
        {
            try
            {
                return FConnection.prepareStatement(PreparedSQL);
            }
    		catch (SQLException sqle)
	    	{
		    	if (FShowDebugMessage)
                    logSqlException(sqle);
		    }
        }
        return null;
    }

	//=================================================================================
	public void closeConnection()
	{
        if (FIsConnectionFromPool)
            return;
		try
		{
			if (FConnection != null)
			{
				FConnection.close();
				FConnection = null;
			}
		}
		catch (SQLException sqle)
		{
			sqle.printStackTrace();
		}
	}

	private void closeStatement()
		throws SQLException
	{
		if (FLastStatement != null)
		{
			FLastStatement.close();
			FLastStatement = null;
		}
	}

	//=================================================================================
	public ResultSet selectQuery(String SQL)
	{
		try
		{
                      //DebugMessage
                      closeStatement();
                      if (FShowDebugMessage)
                      {
                        synchronized(this)
                        {
			    FOutput.println (new java.util.Date(System.currentTimeMillis()) + "-SQL SELECTE command: " + SQL);
                        }
                      }
                      FLastStatement = FConnection.createStatement();
			//FLastStatement = FConnection.createStatement(ResultSet.TYPE_SCROLL_INSENSITIVE, ResultSet.CONCUR_READ_ONLY);
			//rslt.setFetchDirection(ResultSet.FETCH_UNKNOWN );
			return FLastStatement.executeQuery(SQL);
		}
		catch (SQLException sqle)
		{
			if (FShowDebugMessage)
                            logSqlException(sqle);
		}
		return null;
	}

	//=================================================================================
	public int updateQuery(String SQL)
	{
		try
		{
			closeStatement();
			//DebugMessage
			if (FShowDebugMessage)
            {
                synchronized(this)
                {
				    FOutput.println (new java.util.Date(System.currentTimeMillis()) + "-SQL UPDATE command: " + SQL);
                }
            }
			FLastStatement = FConnection.createStatement(ResultSet.TYPE_SCROLL_SENSITIVE, ResultSet.CONCUR_UPDATABLE);
			int iStatus	= FLastStatement.executeUpdate(SQL);
			//FConnection.commit();
			closeStatement();
			//DebugMessage
			if (FShowDebugMessage)
            {
                synchronized(this)
                {
    				FOutput.println (new java.util.Date(System.currentTimeMillis()) + "-SQL UPDATE Success: " + iStatus);
                }
            }
			//
			return iStatus;
		}
		catch (SQLException sqle)
		{
			if (FShowDebugMessage)
                logSqlException(sqle);
		}
        catch (Exception e)
        {
            e.printStackTrace();
        }
		return -1;
	}

	//=================================================================================
	public int insertQuery(String SQL)
	{
		try
		{
			closeStatement();
			//DebugMessage
			if (FShowDebugMessage)
            {
                synchronized(this)
                {
				    FOutput.println (new java.util.Date(System.currentTimeMillis()) + "-SQL INSERT command: " + SQL);
                }
            }
			FLastStatement = FConnection.createStatement();
			int iStatus	= FLastStatement.executeUpdate(SQL);
			//FConnection.commit();
			closeStatement();
			//DebugMessage
			if (FShowDebugMessage)
            {
                synchronized(this)
                {
    				FOutput.println (new java.util.Date(System.currentTimeMillis()) + "-SQL INSERT Success: " + iStatus);
                }
            }
			//
			return iStatus;
		}
		catch (SQLException sqle)
		{
			if (FShowDebugMessage)
                logSqlException(sqle);
		}
        catch (Exception e)
        {
            e.printStackTrace();
        }
		return -1;
	}

	//=================================================================================
	public int deleteQuery(String SQL)
	{
		try
		{
			closeStatement();
			//DebugMessage
			if (FShowDebugMessage)
            {
                synchronized(this)
                {
    				FOutput.println (new java.util.Date(System.currentTimeMillis()) + "-SQL DELETE command: " + SQL);
                }
            }
			FLastStatement = FConnection.createStatement();
			int iStatus	= FLastStatement.executeUpdate(SQL);
			//FConnection.commit();
			closeStatement();
			//DebugMessage
			if (FShowDebugMessage)
            {
                synchronized(this)
                {
    				FOutput.println (new java.util.Date(System.currentTimeMillis()) + "-SQL DELETE Success: " + iStatus);
                }
            }
			//
			return iStatus;
		}
		catch (SQLException sqle)
		{
			if (FShowDebugMessage)
                logSqlException(sqle);
		}
        catch (Exception e)
        {
             e.printStackTrace();
        }
		return -1;
	}

	//=================================================================================
	public boolean excuteSQL(String SQL)
	{
		try
		{
			closeStatement();
			//DebugMessage
			if (FShowDebugMessage)
                        {
                          synchronized(this)
                          {
    				FOutput.println (new java.util.Date(System.currentTimeMillis()) + "-Exceute SQL command: " + SQL);
                          }
                        }
			FLastStatement = FConnection.createStatement();
			boolean iStatus	= FLastStatement.execute(SQL);
			//DebugMessage
			if (FShowDebugMessage)
                        {
                          synchronized(this)
                          {
    				FOutput.println (new java.util.Date(System.currentTimeMillis()) + "-Excute Success: " + iStatus);
                          }
                        }
			//FConnection.commit();
			//closeStatement();
			//
			return iStatus;
		}
		catch (SQLException sqle)
		{
			if (FShowDebugMessage)
                logSqlException(sqle);
		}
		return false;
	}

    //=================================================================================
    private void logSqlException(SQLException sqle)
    {
		while (sqle != null)
	    {
            synchronized(this)
            {
			FOutput.println (new java.util.Date(System.currentTimeMillis()) + "-SQLState: " + sqle.getSQLState());
    			FOutput.println (new java.util.Date(System.currentTimeMillis()) + "-Message: " + sqle.getMessage());
	    		FOutput.println (new java.util.Date(System.currentTimeMillis()) + "-ErrorCode:  " + sqle.getErrorCode());
			FOutput.println();
            }
		    sqle = sqle.getNextException();
		}
    }

	public static int getResultSetCount(ResultSet rs)
	{
		int rCount = 0;
		try
		{
            //int orgDir = rs.getFetchDirection();
            //rs.setFetchDirection(ResultSet.FETCH_UNKNOWN);
			rs.last();
			rCount = rs.getRow();
            //rs.setFetchDirection(orgDir);
		}
		catch(SQLException sqle)
		{
		}
		return rCount;
	}
}