<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html;charset=big5" %>
<%@ page import="java.sql.*, java.util.*, java.net.*, java.io.*, menu.MenuBar" %>
<%@ include file="passwd.jsp" %>
<jsp:useBean id="menuBar" scope="session" class="menu.MenuBar" />
<% 
  String menuOptionString="";
  String v_app_id = null;
  String v_user_id = null;
  String v_gui_lang = null;
  String v_loc_id = null;
  String v_group_id = null;      
  Connection conn = null;
  try
  {  
      v_user_id = session.getValue("s_user_id").toString().toLowerCase().trim();
      v_app_id = session.getValue("s_app_id").toString().trim().toUpperCase();
      v_gui_lang = session.getValue("s_gui_lang").toString().trim();
      v_loc_id = session.getValue("s_loc_id").toString().toUpperCase().trim();
      v_group_id = session.getValue("s_group_id").toString().toUpperCase().trim();		    
    
      Class.forName("sun.jdbc.odbc.JdbcOdbcDriver");
      conn = DriverManager.getConnection(v_mms_conn_url,v_mms_conn_user,v_mms_conn_pwd);     
    
      Statement stmt = conn.createStatement();
      ResultSet rsModule = stmt.executeQuery("SELECT aaa_module.*,aaa_desc.* from aaa_module,aaa_desc where aaa_module.desc_id=aaa_desc.desc_id order by aaa_module.module_id");            
      rsModule.next();          
      
      //Loop through results of query.

      String mainMenu = "00000000";
      String Node = "99";
            
      while(rsModule.next())
      {	 
      	 String v_module_id  = rsModule.getString("module_id");
         String vv_gui_lang  = rsModule.getString(v_gui_lang);
         String v_func_url   = rsModule.getString("func_url"); 
         String v_func_frame = rsModule.getString("func_frame"); 
         String v_func_pic   = rsModule.getString("func_pic"); 
               	
	 Statement stmt2 = conn.createStatement();	 	 
	 ResultSet rsUserLevel = stmt2.executeQuery("select module_id from aaa_group_module where module_id = '" + v_module_id +"' and group_id='"+v_group_id+"'");
         String moduleID = null;  
                  
         if (rsUserLevel.next() || v_module_id.substring(1,9).equals(mainMenu) || v_module_id.substring(1,3).equals(Node))          
         {         	
         	moduleID = v_module_id;         	
         	menuOptionString = menuOptionString + menuBar.getMenu(v_module_id,vv_gui_lang,v_func_url,v_func_frame,v_func_pic);         	
         } 
         else 
         {
		menuOptionString = menuOptionString + menuBar.getMenu(v_module_id,vv_gui_lang,null,null,null);
         }
      }
 
    }
   catch(Exception e)
   {
      response.sendRedirect("redirect.jsp");      
   }
   finally
   {
      //Clean up resources, close the connection.
      if(conn != null)
      {
         try
         {
            conn.close();
         }
         catch (Exception ignored) {}
      }
   }
%>

<html>
<head>
<title>潤迅通信</title>
<meta http-equiv="Content-Type" content="text/html; charset=big5">
<meta HTTP-EQUIV="Pragma" CONTENT="no-cache">
<meta HTTP-EQUIV="Expires" CONTENT="Fri, 01 Sep 2000 09:42:40 GMT">
</head>

<body bgcolor="#6487dc" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0">
<applet code="apPopupMenu" archive="apPopupMenu.class" width="773" height="32">
  <param name="isHorizontal" value="true">
  <param name="buttonType" value="3">
  <param name="popupOver" value="false">
  <param name="status" value="link">
  <param name="systemSubFont" value="true">
  <param name="backPic" value="pix/bgt7.gif">
  <param name="backColor" value="9999ff">
  <param name="fontColor" value="ffffff">
  <param name="font" value="細明體,11,0">
  <param name="menuItems" value="<% out.println(menuOptionString); %>">
  </applet>
</body>
</html>
