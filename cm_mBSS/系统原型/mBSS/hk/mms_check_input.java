/*﻿/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;
import java.util.*;
import java.sql.*;

public class mms_check_input extends HttpServlet {
   private Statement statement = null;
   private Connection connection = null;
   private String URL = "jdbc:odbc:test";

   public void init( ServletConfig config )
      throws ServletException
   {
      super.init( config );
	  
      try {
         Class.forName( "sun.jdbc.odbc.JdbcOdbcDriver" );
         connection = 
            DriverManager.getConnection( URL, __SET_AT_DEPLOY__, __SET_AT_DEPLOY__ );
      } 
      catch ( Exception e ) {
         e.printStackTrace();
         connection = null;
      }
   }

   public void doGet( HttpServletRequest req,
                       HttpServletResponse res )
      throws ServletException, IOException
   {      
      String sp_name = req.getParameter("sp_name");
      
      if (sp_name.equals("sp_chk_superss_no")) sp_chk_superss_no(req,res);
      if (sp_name.equals("sp_chk_mrt"))        sp_chk_mrt(req,res);
      if (sp_name.equals("sp_chk_serial"))     sp_chk_serial(req,res);
      if (sp_name.equals("sp_chk_ss_no"))      sp_chk_ss_no(req,res);
      if (sp_name.equals("sp_chk_gmcc_no"))    sp_chk_gmcc_no(req,res);
              
   }     
   
   public void destroy()
   {
      try {
         connection.close();
      }
      catch( Exception e ) {
         System.err.println( "Problem closing the database" );
      }
   }   
   
   public void sp_chk_superss_no( HttpServletRequest req,
                       HttpServletResponse res )
      throws ServletException, IOException
   {
   try {
          PrintWriter output = res.getWriter();
          res.setContentType( "text/html" );	
       
          String para_no       = req.getParameter("no");
          String para_location = req.getParameter("location");
          String para_flag     = req.getParameter("flag");      	
      	
      	  String query = "{call sp_chk_superss_no (?,?,?,?)}";

          CallableStatement stmt = connection.prepareCall(query);

          stmt.setString(1, para_no);
          stmt.setString(2, para_location);
          stmt.setString(3, para_flag);
          stmt.registerOutParameter(4, java.sql.Types.VARCHAR );
          stmt.execute();
        
          String para_rtn       = stmt.getString(4);
          stmt.close();

          output.println(para_rtn +" : "+ para_no);      	
      }
      catch( Exception e ) {
      System.err.println( "Problem connecting the database" );
      }			            
   }

   public void sp_chk_mrt( HttpServletRequest req,
                       HttpServletResponse res )
      throws ServletException, IOException
   {
   try {
          PrintWriter output = res.getWriter();
          res.setContentType( "text/html" );	
       
          String para_no       = req.getParameter("no");
          String para_location = req.getParameter("location");
          String para_flag     = req.getParameter("flag");      	
      	
  	  String query = "{call sp_chk_mrt (?,?,?,?,?)}";

          CallableStatement stmt = connection.prepareCall(query);

          stmt.setString(1, para_no);
          stmt.setString(2, para_location);
          stmt.setString(3, para_flag);
          stmt.registerOutParameter(4, java.sql.Types.VARCHAR );
          stmt.registerOutParameter(5, java.sql.Types.VARCHAR );
          stmt.execute();
          String para_card_type = stmt.getString(4);
          String para_rtn       = stmt.getString(5);
          stmt.close();
          
          if (para_card_type==null) para_card_type=para_no;
          output.println(para_rtn +" : "+ para_card_type);
      }
      catch( Exception e ) {
      System.err.println( "Problem connecting the database" );
      }			            
   }

   public void sp_chk_ss_no( HttpServletRequest req,
                       HttpServletResponse res )
      throws ServletException, IOException
   {
   try {
          PrintWriter output = res.getWriter();
          res.setContentType( "text/html" );	
       
          String para_no       = req.getParameter("no");
          String para_location = req.getParameter("location");
          String para_flag     = req.getParameter("flag");      	
      	
          String query = "{call sp_chk_ss_no (?,?,?,?,?)}";

          CallableStatement stmt = connection.prepareCall(query);

          stmt.setString(1, para_no);
          stmt.setString(2, para_location);
          stmt.setString(3, para_flag);
          stmt.registerOutParameter(4, java.sql.Types.VARCHAR );
          stmt.registerOutParameter(5, java.sql.Types.VARCHAR );
          stmt.execute();
          String para_card_type = stmt.getString(4);
          String para_rtn       = stmt.getString(5);
          stmt.close();
          
          if (para_card_type==null) para_card_type=para_no;
          output.println(para_rtn +" : "+ para_card_type);
      }
      catch( Exception e ) {
      System.err.println( "Problem connecting the database" );
      }			            
   }

   public void sp_chk_gmcc_no( HttpServletRequest req,
                       HttpServletResponse res )
      throws ServletException, IOException
   {
   try {
          PrintWriter output = res.getWriter();
          res.setContentType( "text/html" );	
       
          String para_no       = req.getParameter("no");
          String para_location = req.getParameter("location");
          String para_flag     = req.getParameter("flag");      	
      	
          String query = "{call sp_chk_gmcc_no (?,?,?,?,?)}";

          CallableStatement stmt = connection.prepareCall(query);

          stmt.setString(1, para_no);
          stmt.setString(2, para_location);
          stmt.setString(3, para_flag);
          stmt.registerOutParameter(4, java.sql.Types.VARCHAR );
          stmt.registerOutParameter(5, java.sql.Types.VARCHAR );
          stmt.execute();
          String para_card_type = stmt.getString(4);
          String para_rtn       = stmt.getString(5);
          stmt.close();
          
          if (para_card_type==null) para_card_type=para_no;
          output.println(para_rtn +" : "+ para_card_type);
      }
      catch( Exception e ) {
      System.err.println( "Problem connecting the database" );
      }			            
   }

   public void sp_chk_serial( HttpServletRequest req,
                       HttpServletResponse res )
      throws ServletException, IOException
   {
   try {
          PrintWriter output = res.getWriter();
          res.setContentType( "text/html" );	
       
          String para_serial   = req.getParameter("serial");
          String para_location = req.getParameter("location");
      
          String query = "{call sp_chk_serial (?,?,?,?)}";

          CallableStatement stmt = connection.prepareCall(query);

          stmt.setString(1, para_serial);
          stmt.setString(2, para_location);   
          stmt.registerOutParameter(3, java.sql.Types.VARCHAR );
          stmt.registerOutParameter(4, java.sql.Types.VARCHAR );
          stmt.execute();
          String para_model = stmt.getString(3);
          String para_rtn   = stmt.getString(4);
          stmt.close();
          
          if (para_model==null) para_model=para_serial;
          output.println(para_rtn +" : "+ para_model);
      }
      catch( Exception e ) {
      System.err.println( "Problem connecting the database" );
      }			            
   }
    
}

