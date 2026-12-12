/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package BEAN;

import java.sql.*;
import java.util.*;



/**
*  ConnectionPool
*
*
* @author  Ken Lin
* @version 1.00
*
*/
public class ConnectionPool implements Runnable
{
	private String driver,url,username,password;
	private int maxConnections;
	private boolean waitIfBusy;
	private Vector availableConnections,busyConnections;
	private boolean connectionPending = false;


	/**
	* Construct a new ConnectionPool
	*
	* @param driver   DataBase    driver name
	* @param url      DataBase      俱  置
	* @param username DataBase    username
	* @param password DataBase    password
	* @param initialConnections 程  开币   connection 计
	* @param maxConnections  开币  程大 connection 计
	* @param waitIfBusy      connection   计量己骸  是否单   true 单    false   单
	*
	* @exception SQLException if an SQLException error occurs
	*/
	public ConnectionPool(String driver,String url,String username,String password,int initialConnections,int maxConnections
	                     ,boolean waitIfBusy) throws SQLException
	{
		this.driver = driver;
		this.url = url;
		this.username = username;
		this.password = password;
		this.maxConnections = maxConnections;
		this.waitIfBusy = waitIfBusy;
		if (initialConnections > maxConnections)
		{
			initialConnections = maxConnections;
		}
		availableConnections = new Vector(initialConnections);
		busyConnections = new Vector();
		for (int i=0;i<initialConnections;i++ )
		{
			availableConnections.addElement(makeNewConnection());
		}
	}

	/**
	*  get Connection
	*
	*  @return 回肚 connection      ,讽connection     己达 maxConnections
	*		  若 waitIfBusy 设  true则单ㄍ,若设  false 则  出 SQLException
	*
	*  @exception SQLException if an SQLException error occurs
	*/
	public synchronized Connection getConnection() throws SQLException
	{
		if(!availableConnections.isEmpty())
		{
			Connection existingConnection = (Connection)availableConnections.lastElement();
			int lastIndex = availableConnections.size()-1;
			availableConnections.removeElementAt(lastIndex);
			if(existingConnection.isClosed())
			{
				notifyAll();
				return (getConnection());
			}
			else
			{
				busyConnections.addElement(existingConnection);
				return (existingConnection);
			}
		}
		else
		{
			//	  Τ  connection计量小  程大  计量     且
			if((totalConnections()<maxConnections)&&!connectionPending)
			{
				makeBackgroundConnection();
			}
			//  单
			else if(!waitIfBusy)
			{
				throw new SQLException("Connection limit reached");
			}

			try
			{
				wait();
			}catch(InterruptedException ie)
			{
				System.out.println("InterruptedException at getConnection() : " + ie);
			}
			return(getConnection());
		}
	}

	private void makeBackgroundConnection()
	{
		connectionPending = true;
		try
		{
			Thread connectThread = new Thread(this);
			connectThread.start();
		}catch(OutOfMemoryError oome)
		{
			System.out.println("OutOfMemoryError at makeBackgroundConnection() : "+oome);
		}

	}
	//thread币笆  ,玻  新   connection       叫眶  在wait   磅  狐
	public void run()
	{
		try
		{
			Connection connection = makeNewConnection();
			synchronized(this)
			{
				availableConnections.addElement(connection);
				connectionPending = false;
				notifyAll();
			}
		}catch(Exception e)
		{
			System.out.println("Exception at run() : " + e);
		}
	}

	//玻  新   connection
	private Connection makeNewConnection() throws SQLException
	{
		try
		{
			Class.forName(driver);
			Connection connection = DriverManager.getConnection(url,username,password);
			return (connection);
		}catch(ClassNotFoundException cnfe)
		{
			throw new SQLException("Can't find the class for driver : " + driver);
		}
	}


	/**
	*  睦   Connection     .
	*
	*  @param connection  饼睦     connection
	*
	*/

	public synchronized void free(Connection connection)
	{
		busyConnections.removeElement(connection);
		availableConnections.addElement(connection);
		notifyAll();
	}

	/**
	*  回肚  前  ΤConnection      计量.
	*
	*
	*  @return  回肚  Τconnection   计量,abailableConnection + busyConnection
	*
	*/
	public synchronized int totalConnections()
	{
		return(availableConnections.size()+busyConnections.size());
	}


	/**
	*  闽超  Τ   Connection     .
	*
	*/
	public synchronized void closeAllConnections()
	{
		closeConnections(availableConnections);
		availableConnections = new Vector();
		closeConnections(busyConnections);
		busyConnections = new Vector();
	}

	//闽超connection
	public synchronized void closeConnections(Vector connections)
	{
		try
		{
			for(int i=0;i<connections.size();i++)
			{
				Connection connection = (Connection)connections.elementAt(i);
				if(!connection.isClosed())
				{
					connection.close();
				}
			}
		}catch(SQLException sqle)
		{

		}
	}


	/**
	*  回肚  前 ConnectionPool    information.
	*
	*
	*  @return 回肚  前 ConnectionPool    information.包含 data base    url ,uesrname
	*					,availabel connection   计量,Busy connection   计量,和　max　connection   计量
	*
	*/
	public synchronized String getInfo()
	{
		String info = "ConnectionPool("+url+","+username+")\n"
		              +"Availabel = "+availableConnections.size()+"\n"
					  +"Busy = "+busyConnections.size()+"\n"
					  +"Max = "+maxConnections;
		return (info);
	}

}

