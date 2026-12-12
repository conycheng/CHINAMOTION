<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!--
Function：
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	JDK1.3,weblogic5.1
Author：		钟学明
Updated：
Date：			2001-3-29
-->
<%@ page contentType="text/html; charset=gb2312" %>
<%@
		page import="client.cm.ebms.cmc.share.*"
%>
<%
if (!LoginCheck.isTruely(request,response))  return;
%>

<%
String ST_group=new String("");
String ST_func=new String("");
String ST_desc=new String("");
//String ST_Page=new String("");
Vector Vector_group=new Vector();
Vector Vector_func=new Vector();
String ST_Rolename=new String("");
ST_Rolename=charType.UnicodeToGB((String)request.getParameter("Hidden_Rolename"));

if ("POST".equals(request.getMethod())){
		//ST_Page=(String)request.getParameter("Hidden_Page");
		Vector_group=(Vector)session.getAttribute("cm.ebms.cmc.Function_group");
		if (Vector_group==null){
		   Vector_group=new Vector();
		   Vector_group.add("");
		}
		Vector_func=(Vector)session.getAttribute("cm.ebms.cmc.Function_list");
		if (Vector_func==null){
		   Vector_func=new Vector();
		   Vector_func.add("");
		}

    ST_desc=(String)session.getAttribute("cm.ebms.cmc.Function_desc");
		if (ST_desc==null) ST_desc="";

		ST_group=(String)request.getParameter("Hidden_Groupid");
		if (ST_group==null) ST_group="";
		ST_func=(String)request.getParameter("Hidden_Funcid");
		if (ST_func==null) ST_func="";
		System.out.println("ST_group is "+ST_group);
		System.out.println("ST_func is "+ST_func);
}
%>
<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../../../../Macromedia/Dreamweaver%204/Lessons/Lesson%20Files/ebms.css" type="text/css">
</head>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../buttonshare.js"></script>
<script language="javascript" src="../../../CheckAll.js"></script>
<script language="javascript">
function group_change()
{
form1.action="0104group_bridge.jsp";
form1.submit();
}

function func_change()
{
form1.action="0104func_bridge.jsp";
form1.submit();
}
</script>

<body bgcolor="#FFFFFF" text="#000000"  onload="foc()">
<p class="pt11" align="center"><font color="#0000FF"><b>增加角色--(<%=ST_Rolename%>)的功能列表</b></font></p>
<form name="form1" method="post" action="">
  <table width="300" border="0" cellspacing="0" cellpadding="0" bgcolor="#0000FF" align="center">
    <tr>
      <td>
        <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
          <tr bgcolor="#FFFFFF">
            <td align="right" class="pt9">功能组:</td>
            <td>
              <select name="select" class="pt9" onfocus="next(this)" onChange="group_change()">
              <option value=""></option>
              <%if (Vector_group.size()>0){
		              for (int i=0;i<Vector_group.size();i++){
              %>
				              <option value="<%=Vector_group.elementAt(i)%>" <%=ST_group.equals(Vector_group.elementAt(i))?"selected":""%>><%=Vector_group.elementAt(i)%></option>
              <%
		              }
              }
              %>
              </select>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF">
            <td align="right" class="pt9">功能编码:</td>
            <td>
              <select name="select2" class="pt9" onfocus="next(this)" onChange="func_change()">
              <option value=""></option>
              <%if (Vector_func.size()>0){
		              for (int i=0;i<Vector_func.size();i++){
              %>
				              <option value="<%=Vector_func.elementAt(i)%>" <%=ST_func.equals(Vector_func.elementAt(i))?"selected":""%>><%=Vector_func.elementAt(i)%></option>
              <%
		              }
              }
              %>
              </select>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF">
            <td align="right" class="pt9">功能描述:</td>
            <td>
              <input type="text" name="textfield" class="pt9" value="<%=ST_func.equals("")?"":ST_desc%>" readOnly=true>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF">
            <td align="right" class="pt9">级别:</td>
            <td>
              <input type="text" name="textfield2" class="pt9" onfocus="next(this)" value="" CM_EBMS_CMC_Check="onlynum" CM_EBMS_CMC_Title="级别">
            </td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  <p align="center"><span class="pt11">
    <input type="button" name="b_submit" value="提交(F2)" onfocus=clickbutton(this) Onclick=CheckAllValid("0104_bridge.jsp") class="pt11">
    <input type="button" name="b_back" value="返回(Alt+R)" onfocus=clickbutton(this) Onclick=press_return("0104_bridge.jsp") class="pt11">
    <input type="hidden" name="Hidden_Button" value="<%=(String)request.getParameter("Hidden_Button")%>">
    <input type="hidden" name="Hidden_Roleid" value="<%=(String)request.getParameter("Hidden_Roleid")%>">
    <input type="hidden" name="Hidden_Rolename" value="<%=(String)request.getParameter("Hidden_Rolename")%>">

    </span> </p>
</form>
</body>
</html>
