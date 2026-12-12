/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package BEAN;

import java.io.*;
import java.util.*;
import java.sql.*;
import com.pocketnet.common.util.*;

class FETBeanSwitchQuestion{
	public static void main(String args[]){

		String sql;
		sql = "DELETE FROM BEANTEST";
		String aa = FETConnectionPool.execut(sql);
//		String filename = "c:\\temp\\0.txt";
//		switchQuestion2(filename);

		for (int i=4;i<11 ;i++ ){
			System.out.println("Cycle "+i);
			String filename = "c:\\temp\\"+i+".txt";
			switchQuestion2(filename);
		}

	}

	public static void switchQuestion2(String filename){
		String sql;
		//String filename = "c:\\temp\\4.txt";
		String db[] = getDB();
		try
		{
			FileInputStream inputstream = new FileInputStream(filename);
			DataInputStream data = new DataInputStream(inputstream);
			int count=0;
			int test_serial=1;
			sql = "SELECT MAX(TEST_SERIAL) FROM BEANTEST";

			String test_serials[][] = FETConnectionPool.query(sql,1);
			if (test_serials[0][0].equals(" "))
			{
				test_serial = 0;
			}else{
				test_serial = Integer.parseInt(test_serials[0][0]);
			}


		    Connection con = DriverManager.getConnection(db[1],db[2],db[3]);
			Statement stmt = con.createStatement();

			while (true)
			{
				System.out.println("");
				test_serial++;
				count++;
				String q = data.readLine();

				if (q==null)
				{
					System.out.println("End Switch");
					break;
				}

				System.out.println("count:"+count+"  :"+q.length());
				System.out.println(CharEncodeTools.toBig5(q));
				System.out.println("serial:"+test_serial);

				String ss[] = StringTools.stringToken(q,",");
				System.out.println("length:"+ss.length);
				if (ss.length==7){         //array is 7
					sql = "INSERT INTO BEANTEST(TEST_SERIAL,TEST_SUBJECT,TEST_OPTION1,TEST_OPTION2,TEST_OPTION3,TEST_OPTION4,"
					    + "TEST_SORT,TEST_SORTNAME,TEST_ANSWER) "
						+ "VALUES("+test_serial+",'"+CharEncodeTools.toBig5(ss[1])+"','"+CharEncodeTools.toBig5(ss[2])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[3])+"','"+CharEncodeTools.toBig5(ss[4])+"','"+CharEncodeTools.toBig5(ss[5])+"',"
						+ "'"+ss[0]+"','"+ss[0]+"','"+ss[6]+"')";

					String aaa = FETConnectionPool.execut(sql);
					System.out.println("Success Insert Question:"+test_serial);
				}else if (ss.length==8){//array is 7
					sql = "INSERT INTO BEANTEST(TEST_SERIAL,TEST_SUBJECT,TEST_OPTION1,TEST_OPTION2,TEST_OPTION3,TEST_OPTION4,"
					    + "TEST_SORT,TEST_SORTNAME,TEST_ANSWER) "
						+ "VALUES("+test_serial+","
						+ "'"+CharEncodeTools.toBig5(ss[1])+","+CharEncodeTools.toBig5(ss[2])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[3])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[4])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[5])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[6])+"',"
						+ "'"+ss[0]+"','"+ss[0]+"','"+ss[7]+"')";

					String aaa = FETConnectionPool.execut(sql);
					System.out.println("Success Insert Question:"+test_serial);
				}else if (ss.length==9){//array is 7
					sql = "INSERT INTO BEANTEST(TEST_SERIAL,TEST_SUBJECT,TEST_OPTION1,TEST_OPTION2,TEST_OPTION3,TEST_OPTION4,"
					    + "TEST_SORT,TEST_SORTNAME,TEST_ANSWER) "
						+ "VALUES("+test_serial+","
						+ "'"+CharEncodeTools.toBig5(ss[1])+","+CharEncodeTools.toBig5(ss[2])+","+CharEncodeTools.toBig5(ss[3])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[4])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[5])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[6])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[7])+"',"
						+ "'"+ss[0]+"','"+ss[0]+"','"+ss[8]+"')";

					String aaa = FETConnectionPool.execut(sql);
					System.out.println("Success Insert Question:"+test_serial);
				}else if (ss.length==10){//array is 7
					sql = "INSERT INTO BEANTEST(TEST_SERIAL,TEST_SUBJECT,TEST_OPTION1,TEST_OPTION2,TEST_OPTION3,TEST_OPTION4,"
					    + "TEST_SORT,TEST_SORTNAME,TEST_ANSWER) "
						+ "VALUES("+test_serial+","
						+ "'"+CharEncodeTools.toBig5(ss[1])+","+CharEncodeTools.toBig5(ss[2])+","+CharEncodeTools.toBig5(ss[3])
						+ ","+CharEncodeTools.toBig5(ss[4])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[5])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[6])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[7])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[8])+"',"
						+ "'"+ss[0]+"','"+ss[0]+"','"+ss[9]+"')";

					String aaa = FETConnectionPool.execut(sql);
					System.out.println("Success Insert Question:"+test_serial);
				}else{
					System.out.println("question array exception:"+ss.length);
				}

				System.out.println("End Cycle");
			}

		}catch (Exception e)
		{
			System.out.println("error code : "+e);
		}
	}

	public static void switchQuestion(String filename){
		String sql;
		//String filename = "c:\\temp\\4.txt";
		String db[] = getDB();
		try
		{
			FileInputStream inputstream = new FileInputStream(filename);
			DataInputStream data = new DataInputStream(inputstream);
			int count=0;
			int test_serial=1;
			sql = "SELECT MAX(TEST_SERIAL) FROM BEANTEST";

			String test_serials[][] = FETConnectionPool.query(sql,1);
			if (test_serials[0][0].equals(" "))
			{
				test_serial = 0;
			}else{
				test_serial = Integer.parseInt(test_serials[0][0]);
			}

		try
		{
			Class.forName (db[0]);
		}
		catch(ClassNotFoundException e)
		{
			System.out.println("Can't find driver");
		}
		try
		{
		    Connection con = DriverManager.getConnection(db[1],db[2],db[3]);
			Statement stmt = con.createStatement();

			while (true)
			{
				System.out.println("");
				test_serial++;
				count++;
				String q = data.readLine();

				if (q==null)
				{
					System.out.println("End Switch");
					break;
				}

				System.out.println("count:"+count+"  :"+q.length());
				System.out.println(CharEncodeTools.toBig5(q));
				System.out.println("serial:"+test_serial);

				String ss[] = StringTools.stringToken(q,",");
				System.out.println("length:"+ss.length);
				if (ss.length==7){         //array is 7
					sql = "INSERT INTO BEANTEST(TEST_SERIAL,TEST_SUBJECT,TEST_OPTION1,TEST_OPTION2,TEST_OPTION3,TEST_OPTION4,"
					    + "TEST_SORT,TEST_SORTNAME,TEST_ANSWER) "
						+ "VALUES("+test_serial+",'"+CharEncodeTools.toBig5(ss[1])+"','"+CharEncodeTools.toBig5(ss[2])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[3])+"','"+CharEncodeTools.toBig5(ss[4])+"','"+CharEncodeTools.toBig5(ss[5])+"',"
						+ "'"+ss[0]+"','"+ss[0]+"','"+ss[6]+"')";
					//System.out.println(sql);
					stmt.executeUpdate(sql);

					//String aaa = FETConnectionPool.execut(sql);
					System.out.println("Success Insert Question:"+test_serial);
				}else if (ss.length==8){//array is 7
					sql = "INSERT INTO BEANTEST(TEST_SERIAL,TEST_SUBJECT,TEST_OPTION1,TEST_OPTION2,TEST_OPTION3,TEST_OPTION4,"
					    + "TEST_SORT,TEST_SORTNAME,TEST_ANSWER) "
						+ "VALUES("+test_serial+","
						+ "'"+CharEncodeTools.toBig5(ss[1])+","+CharEncodeTools.toBig5(ss[2])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[3])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[4])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[5])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[6])+"',"
						+ "'"+ss[0]+"','"+ss[0]+"','"+ss[7]+"')";
					//System.out.println(sql);
					stmt.executeUpdate(sql);

					//String aaa = FETConnectionPool.execut(sql);
					System.out.println("Success Insert Question:"+test_serial);
				}else if (ss.length==9){//array is 7
					sql = "INSERT INTO BEANTEST(TEST_SERIAL,TEST_SUBJECT,TEST_OPTION1,TEST_OPTION2,TEST_OPTION3,TEST_OPTION4,"
					    + "TEST_SORT,TEST_SORTNAME,TEST_ANSWER) "
						+ "VALUES("+test_serial+","
						+ "'"+CharEncodeTools.toBig5(ss[1])+","+CharEncodeTools.toBig5(ss[2])+","+CharEncodeTools.toBig5(ss[3])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[4])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[5])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[6])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[7])+"',"
						+ "'"+ss[0]+"','"+ss[0]+"','"+ss[8]+"')";
					//System.out.println(sql);
					stmt.executeUpdate(sql);

					//String aaa = FETConnectionPool.execut(sql);
					System.out.println("Success Insert Question:"+test_serial);
				}else if (ss.length==10){//array is 7
					sql = "INSERT INTO BEANTEST(TEST_SERIAL,TEST_SUBJECT,TEST_OPTION1,TEST_OPTION2,TEST_OPTION3,TEST_OPTION4,"
					    + "TEST_SORT,TEST_SORTNAME,TEST_ANSWER) "
						+ "VALUES("+test_serial+","
						+ "'"+CharEncodeTools.toBig5(ss[1])+","+CharEncodeTools.toBig5(ss[2])+","+CharEncodeTools.toBig5(ss[3])
						+ ","+CharEncodeTools.toBig5(ss[4])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[5])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[6])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[7])+"',"
						+ "'"+CharEncodeTools.toBig5(ss[8])+"',"
						+ "'"+ss[0]+"','"+ss[0]+"','"+ss[9]+"')";
					//System.out.println(sql);
					stmt.executeUpdate(sql);

					//String aaa = FETConnectionPool.execut(sql);
					System.out.println("Success Insert Question:"+test_serial);
				}else{
					System.out.println("question array exception:"+ss.length);
				}

				System.out.println("End Cycle");
			}
			stmt.close();
			con.close();
			System.out.println("End while");

		}
		catch(SQLException e)
		{
			e.printStackTrace();
		}
			data.close();
			inputstream.close();
		}catch (Exception e)
		{
			System.out.println("error code : "+e);
		}
	}

	public static String[] getDB()
	{
	String db[] =new String[10];
	String db_user="fet";
	String db_pw="fet";
	//add="localhost";
	String add = "211.21.140.230";
	System.out.println("The database ip is "+ add);

	db[0]= "oracle.jdbc.driver.OracleDriver";
	db[1]= "jdbc:oracle:thin:"+db_user+"/"+db_user+"@"+add+":1521:ORCL";
	db[2]= db_user;
	db[3]= db_pw;

	return db;
	}
}