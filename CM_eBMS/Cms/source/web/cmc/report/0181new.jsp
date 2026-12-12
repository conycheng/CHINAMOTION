<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
<%@
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				java.sql.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%>
<%
String 	report_permiss_function_id="bb00304";
%>
<%@ include file="permiss.jsp"%>
<%
if (!LoginCheck.isTruely(request,response))  return;
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
%>
<%
		String ST_now=new String("");
		java.text.SimpleDateFormat formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
		ST_now = formater.format(new java.util.Date());
		String ST_display=new String("");
		String ST_type=new String("");
		ST_type = (String)request.getParameter("type");
		if (ST_type.equals("0")) ST_display="销售查询";
		if (ST_type.equals("1")) ST_display="库存查询";
		if (ST_type.equals("2")) ST_display="收入查询";
%>

<%
cm.CMData dbObj=new cm.CMData();
if(dbObj.DBConnect()!=0)
{
 	dbObj.DBClose();
%>
	<script language="javascript">
  	alert("连接数据库失败！！！");
  </script>
<%
}
ResultSet res;
String ST_sql=new String("");
String ST_mobile_name=new String("");
String ST_mobile=new String("");
ST_mobile=(String)request.getParameter("mobile");

ST_sql="select descript from mobile_kind where code='"+ST_mobile+"'";		
res = dbObj.DBSelect(ST_sql);
if(res==null)
{
 	dbObj.DBClose();
%>
	<script language="javascript">
  	alert("手机品牌为空！！！");
  </script>
<%
}
		
try
{
	while(res.next()){
		ST_mobile_name=res.getString("descript");
	}
}
catch(Exception e){
	  dbObj.DBClose();
%>
	<script language="javascript">
  	alert("读手机品牌时错误！！！");
  </script>
<%
}
%>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="../../ebms.css">
</head>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../buttonshare.js"></script>
<script language="javascript" src="../../../CheckAll.js"></script>
<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">
<table border="0" cellspacing="0" cellpadding="0" align="center" width="">
  <tr align="center" valign="middle">
    <td class="pt9">
      <p><b class="pt11"><font color="#0000FF">营业点手机进、销、存报表--<%=ST_display%></font></b></p>
        <form name="form1" method="post" action="">
        <table width="" border="0" cellspacing="1" cellpadding="1" class="pt9">
          <tr>
            <td>统计时间:<%=(String)request.getParameter("b_date")%>---<%=(String)request.getParameter("e_date")%></td>
          </tr>
          <tr>
            <td>手机品牌:<%=ST_mobile_name%></td>
          </tr>
          <tr>
            <td>制表时间：<%=ST_now%></td>
          </tr>
        </table>

        <div align="left"><br>

        </div>

<%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
   Vector Vector_temp = new Vector();
   Vector_temp=(Vector)session.getAttribute("cm.ebms.cmc.bb.yingshou.head");
   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   for (int h=0;h<Vector_temp.size();h++){
	   Vector_LinkFileName.add("");//空时就不需要加入明细
	 }
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setShowButton(-1);
   SplitDisplay_Tmp1.setShowCheckButton(false);
   SplitDisplay_Tmp1.setPrint(true);
   //以上display的显示做准备
   SplitDisplay_Tmp1.Display();
%>
        <br>
        <input type="button" name="b_print" value="打印(Alt+F5)" class="pt11" onclick=print()>
        <input type="button" name="b_exit" value="退出(F12)" class="pt11" onclick=javascript:history.go(-2)>
      </form>
      </td>
    </tr>
  </table>
</body>
</html>
<Script language="javascript">
  	alert("报表已完成!");
</script>
