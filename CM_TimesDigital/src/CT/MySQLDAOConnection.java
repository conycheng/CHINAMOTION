/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package  CT;
import java.io.*;
import java.util.*;
import java.net.*;
import java.sql.*;
import snaq.db.ConnectionPoolManager;
public class MySQLDAOConnection extends DAOConnection
{

       public MySQLDAOConnection(PrintStream output,boolean ShowDebugMessage)
                       throws Exception
               {
                       super(output, ShowDebugMessage);
                     FConnection = ConnectionPoolManager.getInstance().getConnection("service") ;

               }

}
