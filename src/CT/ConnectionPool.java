/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package  CT;


import java.sql.*;

import java.util.*;

//import chtsms.*;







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

	* @param driver   DataBase 的 driver name

	* @param url      DataBase 的 完整位置

	* @param username DataBase 的 username

	* @param password DataBase 的 password

	* @param initialConnections 最初开启的 connection 数目

	* @param maxConnections  开启的最大 connection 数目

	* @param waitIfBusy      connection 的数量己满时是否等待 true 等待  false 不等待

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

	*  get Connection 对象

	*

	*  @return 回传 connection 对象 ,当connection 对象己达 maxConnections 时

	*		  若 waitIfBusy 设为true则等侍,若设为false 则丢出 SQLException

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

			//	所有的connection数量小于最大的数量     且

			if((totalConnections()<maxConnections)&&!connectionPending)

			{

				makeBackgroundConnection();

			}

			//不等待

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

	//thread激活  ,产生新的 connection 对象并叫醒正在wait 的执行绪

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



	//产生新的 connection 对象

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

	*  释放 Connection 对象.

	*

	*  @param connection  欲释放的 connection

	*

	*/



	public synchronized void free(Connection connection)

	{

		busyConnections.removeElement(connection);

		availableConnections.addElement(connection);

		notifyAll();

	}



	/**

	*  回传目前所有Connection对象的数量.

	*

	*

	*  @return  回传所有connection 的数量,abailableConnection + busyConnection

	*

	*/

	public synchronized int totalConnections()

	{

		return(availableConnections.size()+busyConnections.size());

	}





	/**

	*  关闭所有的 Connection 对象.

	*

	*/

	public synchronized void closeAllConnections()

	{

		closeConnections(availableConnections);

		availableConnections = new Vector();

		closeConnections(busyConnections);

		busyConnections = new Vector();

	}



	//关闭connection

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

	*  回传目前 ConnectionPool 的 information.

	*

	*

	*  @return 回传目前 ConnectionPool 的 information.包含 data base 的 url ,uesrname

	*					,availabel connection 的数量,Busy connection 的数量,和　max　connection 的数量

	*

	*/

	public synchronized String getInfo()

	{

		String info = "ConnectionPool("+url+","+username+") "

		              +"Availabel = "+availableConnections.size()+" "

					  +"Busy = "+busyConnections.size()+" "

					  +"Max = "+maxConnections;

		return (info);

	}



}

