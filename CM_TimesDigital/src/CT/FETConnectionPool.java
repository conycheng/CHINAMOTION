/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package CT;


import com.pocketnet.common.database.*;

import java.sql.*;
import java.util.*;
import snaq.db.*;


class  FETConnectionPool
{

//	static ConnectionPool connectionPool= null ;
        static snaq.db.ConnectionPoolManager  connectionPool= null ;

        static FETConnectionPool myc = new FETConnectionPool();


        FETConnectionPool()
        {




                if (connectionPool == null)
                {
                        try
                        {
                         //connectionPool = new ConnectionPool (driver,url,username,password,initialConnections,maxConnections,waitIfBusy);
                        connectionPool = ConnectionPoolManager.getInstance();
                        }
                        catch(Exception e)
                        {
                                System.out.println("err =" + e);
                        }
                }
        }

        static public synchronized void FETcloseAllConnections()
        {
//		connectionPool.closeAllConnections();
                connectionPool.release();
        }

        static public String[][] query(String sql_statement,int rowcount)
        {
                //sql_statement = cSql(sql_statement);
                //System.out.println("connectionPool Query:"+sql_statement);

                if (connectionPool == null )
                {
                        System.out.println("connectionPool is null");
                        return null;
                }
                boolean is_beta = false;
            int cols = 0;
            int i = 0;
            ResultSet ms927leRset = null;
            String str1 = "";
            Statement ms927leStatement = null;
            Vector returnVector = new Vector();
            sql_statement = sql_statement;

                  try
                {
                          Connection syCon = connectionPool.getConnection("service");
                        ms927leStatement = syCon.createStatement();
                          ms927leRset = ms927leStatement.executeQuery(sql_statement);
                          cols = (ms927leRset.getMetaData()).getColumnCount();
                        int recno = 0;
                          while (true)
                        {
                                if (rowcount>0)
                                {
                                          if (recno>=rowcount)
                                        {
                                                  break;
                                          }
                                }
                                  if (! ms927leRset.next())
                                {
                                          break;
                                  }
                                  str1 = "";
                                String str_save_col[] = new String[cols];
                                  for (i=1;i<=cols;i++)
                                {
                                        String s = ms927leRset.getString(i);
                                        if (s==null)
                                        {
                                                s = " ";
                                        }
                                        else
                                        {
                                                s = s;
                                        }
                                          str_save_col[i-1] = s;
                                  }
                                  returnVector.addElement(str_save_col);
                                  recno ++;
                          }
                        int int_loop = 0;
                        String str_return[][] = new String[returnVector.size()][cols];
                        while (true)
                        {
                                try
                                {
                                        str_return[int_loop] = (String[])returnVector.elementAt(int_loop);
                                }
                                catch (ArrayIndexOutOfBoundsException e)
                                {
                                        break;
                                }
                                int_loop++;
                        }

                        try
                        {
                                  ms927leRset.close();
                                  ms927leStatement.close();
                                //connectionPool.free("service",syCon);
                                connectionPool.freeConnection("service",syCon);
                          }
                          catch(SQLException e)
                        {
                                  /* Info */ System.out.println("error form query 2 "+e);
                        }
                        return str_return;
                  }
                  catch(SQLException e)
                {
                        String str_temp_2[][] = null;
                        System.out.println("error form query 1"+e);
                        return str_temp_2;
                  }
    }

    static String execut(String sql_statement)
        {
      //  sql_statement = cSql(sql_statement);
                //System.out.println("connectionPool execut:"+sql_statement);

        if (connectionPool == null )
                {
                        System.out.println("connectionPool is null");
                        return null;
                }

        Connection conn = null;
        int cols = 0;
        int i = 0;
        String str1 = "";
        Statement statement = null;

        try
                {
                        conn = connectionPool.getConnection("service");
                        statement = conn.createStatement();

            int int_return = statement.executeUpdate(sql_statement);
            //System.out.println("DB OK!, code: "+int_return);
            statement.close();
//            connectionPool.free("service",conn);
            connectionPool.freeConnection("service",conn);
            return ""+int_return;
        }
        catch(SQLException e)
                {
                        try
            {
                    statement.close();
//	            connectionPool.free("service",conn);
                    connectionPool.freeConnection("service",conn);
            }
            catch (Exception ex)
            {
                    System.out.println("DB Error!");
            }
            return "error by sybase sql statement usage error"+e;
        }
        catch(Exception e1)
                {
                        try
            {
                    statement.close();
//	            connectionPool.free("service",conn);
                    connectionPool.freeConnection("service",conn);
            }
            catch (Exception ex)
            {
            }
            return "error by sybase simple error"+e1;
        }
    }

    static String cSql(String content) {
                   String StCon[] = stringToken(content,"'");
                   if (StCon.length>1){
                     int sc = 0;
                    content = "";

                     while (true){
                               try{
                                 if (StCon.length!=(sc+1)){
                                        content += StCon[sc]+"''";
                                 }else{
                                           content += StCon[sc];
                                 }
                               }catch (ArrayIndexOutOfBoundsException e){
                            break;
                               }
                               sc++;
                     }
                   }else{
                     if (content.indexOf("'")>=0){
                                   content += "'";
                     }
                   }
                   return content;
        }


        public static String[] stringToken(String str1,String str2) {

                boolean isR = false;

                boolean isC = false;

                int count1 = 0;

                int count2 = 0;

                int count3 = 0;

                int count4 = 0;

                String str3 = "";

                String str4 = "";

                Vector vect1 = new Vector();

                count2 = str2.length();

                while (true) {

                        try {

                                char ch1 = str1.charAt(count1);

                                isC = false;

                                if (ch1==str2.charAt(0)) {

                                        isC = true;

                                        isR = true;

                                        count1 ++;

                                        count4 = count1;

                                        str4 = ""+ch1;

                                        for(count3=1;count3<count2;count3++) {

                                                ch1 = str1.charAt(count1);

                                                str4 += ch1;

                                                count1 ++;

                                                if (ch1!=str2.charAt(count3)) {

                                                        isR = false;

                                                        break;

                                                }

                                        }

                                        if (isR) {

                                                str4 = "";

                                                vect1.addElement(str3);

                                                str3 = "";

                                                count1 --;

                                        }

                                        else {

                                                str3 += str4;

                                                //count1 = count4;

                                                count1--;

                                        }

                                }

                                else {

                                        str3 += ch1;

                                }

                        }

                        catch(StringIndexOutOfBoundsException e) {

                                if (! isC) {

                                        vect1.addElement(str3);

                                }

                                str3 = "";

                                break;

                        }

                        count1 ++;

                }

                String str5[] = new String[vect1.size()];

                count1 = 0;

                while (true) {

                        try {

                                str5[count1] = (String) vect1.elementAt(count1);

                        }

                        catch(ArrayIndexOutOfBoundsException e) {

                                break;

                        }

                        count1 ++;

                }

                return str5;

        }


}

/*
import com.pocketnet.common.database.*;

import java.sql.*;
import java.util.*;



class  FETConnectionPool
{

        static ConnectionPool connectionPool= null ;
        String ip = "211.78.82.44";
        String port = "1521";
        String sid ="orcl";
        String driver = "oracle.jdbc.driver.OracleDriver";
        String url    = "jdbc:oracle:thin:@"+ip+":"+port+":"+sid;
        String username ="FET";
        String password = "<REDACTED>";
        int initialConnections = 4;
        int maxConnections	   = 10;
        boolean waitIfBusy    = true;

        static FETConnectionPool myc = new FETConnectionPool();


        FETConnectionPool()
        {
                if (connectionPool == null)
                {
                        try	{
                         connectionPool = new ConnectionPool (driver,url,username,password,initialConnections,maxConnections,waitIfBusy);
                        }
                        catch(Exception e) {
                                System.out.println("err =" + e);
                        }
                }
        }

        static public synchronized void FETcloseAllConnections()
        {
                connectionPool.closeAllConnections();
        }

        static public String[][] query(String sql_statement,int rowcount)
        {
                //sql_statement = cSql(sql_statement);
                //System.out.println("connectionPool Query:"+sql_statement);

                if (connectionPool == null )
                {
                        System.out.println("connectionPool is null");
                        return null;
                }
                boolean is_beta = false;
            int cols = 0;
            int i = 0;
            ResultSet ms927leRset = null;
            String str1 = "";
            Statement ms927leStatement = null;
            Vector returnVector = new Vector();
            sql_statement = sql_statement;

                  try
                {
                          Connection syCon = connectionPool.getConnection();
                        ms927leStatement = syCon.createStatement();
                          ms927leRset = ms927leStatement.executeQuery(sql_statement);
                          cols = (ms927leRset.getMetaData()).getColumnCount();
                        int recno = 0;
                          while (true)
                        {
                                if (rowcount>0)
                                {
                                          if (recno>=rowcount)
                                        {
                                                  break;
                                          }
                                }
                                  if (! ms927leRset.next())
                                {
                                          break;
                                  }
                                  str1 = "";
                                String str_save_col[] = new String[cols];
                                  for (i=1;i<=cols;i++)
                                {
                                        String s = ms927leRset.getString(i);
                                        if (s==null)
                                        {
                                                s = " ";
                                        }
                                        else
                                        {
                                                s = s;
                                        }
                                          str_save_col[i-1] = s;
                                  }
                                  returnVector.addElement(str_save_col);
                                  recno ++;
                          }
                        int int_loop = 0;
                        String str_return[][] = new String[returnVector.size()][cols];
                        while (true)
                        {
                                try
                                {
                                        str_return[int_loop] = (String[])returnVector.elementAt(int_loop);
                                }
                                catch (ArrayIndexOutOfBoundsException e)
                                {
                                        break;
                                }
                                int_loop++;
                        }

                        try
                        {
                                  ms927leRset.close();
                                  ms927leStatement.close();
                                connectionPool.free(syCon);
                          }
                          catch(SQLException e)
                        {
                                   System.out.println("error form query 2 "+e);
                        }
                        return str_return;
                  }
                  catch(SQLException e)
                {
                        String str_temp_2[][] = null;
                        System.out.println("error form query 1"+e);
                        return str_temp_2;
                  }
    }

    static String execut(String sql_statement)
        {
      //  sql_statement = cSql(sql_statement);
                //System.out.println("connectionPool execut:"+sql_statement);

        if (connectionPool == null )
                {
                        System.out.println("connectionPool is null");
                        return null;
                }

        Connection conn = null;
        int cols = 0;
        int i = 0;
        String str1 = "";
        Statement statement = null;

        try
                {
                        conn = connectionPool.getConnection();
                        statement = conn.createStatement();

            int int_return = statement.executeUpdate(sql_statement);
            //System.out.println("DB OK!, code: "+int_return);
            statement.close();
            connectionPool.free(conn);

            return ""+int_return;
        }
        catch(SQLException e)
                {
                        try
            {
                    statement.close();
                    connectionPool.free(conn);
            }
            catch (Exception ex)
            {
                    System.out.println("DB Error!");
            }
            return "error by sybase sql statement usage error"+e;
        }
        catch(Exception e1)
                {
                        try
            {
                    statement.close();
                    connectionPool.free(conn);
            }
            catch (Exception ex)
            {
            }
            return "error by sybase simple error"+e1;
        }
    }

    static String cSql(String content) {
                   String StCon[] = stringToken(content,"'");
                   if (StCon.length>1){
                     int sc = 0;
                    content = "";

                     while (true){
                               try{
                                 if (StCon.length!=(sc+1)){
                                        content += StCon[sc]+"''";
                                 }else{
                                           content += StCon[sc];
                                 }
                               }catch (ArrayIndexOutOfBoundsException e){
                            break;
                               }
                               sc++;
                     }
                   }else{
                     if (content.indexOf("'")>=0){
                                   content += "'";
                     }
                   }
                   return content;
        }


        public static String[] stringToken(String str1,String str2) {

                boolean isR = false;

                boolean isC = false;

                int count1 = 0;

                int count2 = 0;

                int count3 = 0;

                int count4 = 0;

                String str3 = "";

                String str4 = "";

                Vector vect1 = new Vector();

                count2 = str2.length();

                while (true) {

                        try {

                                char ch1 = str1.charAt(count1);

                                isC = false;

                                if (ch1==str2.charAt(0)) {

                                        isC = true;

                                        isR = true;

                                        count1 ++;

                                        count4 = count1;

                                        str4 = ""+ch1;

                                        for(count3=1;count3<count2;count3++) {

                                                ch1 = str1.charAt(count1);

                                                str4 += ch1;

                                                count1 ++;

                                                if (ch1!=str2.charAt(count3)) {

                                                        isR = false;

                                                        break;

                                                }

                                        }

                                        if (isR) {

                                                str4 = "";

                                                vect1.addElement(str3);

                                                str3 = "";

                                                count1 --;

                                        }

                                        else {

                                                str3 += str4;

                                                //count1 = count4;

                                                count1--;

                                        }

                                }

                                else {

                                        str3 += ch1;

                                }

                        }

                        catch(StringIndexOutOfBoundsException e) {

                                if (! isC) {

                                        vect1.addElement(str3);

                                }

                                str3 = "";

                                break;

                        }

                        count1 ++;

                }

                String str5[] = new String[vect1.size()];

                count1 = 0;

                while (true) {

                        try {

                                str5[count1] = (String) vect1.elementAt(count1);

                        }

                        catch(ArrayIndexOutOfBoundsException e) {

                                break;

                        }

                        count1 ++;

                }

                return str5;

        }


}
*/