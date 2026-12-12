<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!--
Function：
Designed：	深圳润迅信息技术有限公司eBMS项目组
Descript：
Parameter：
Author：		陈玮
Updated：
Date：			2001-03-20
-->

<html>
<head>
<%@ page contentType="text/html;charset=gb2312" import ="client.cm.ebms.cmc.share.*"%>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">

<%@
page	import="
			java.io.*,
			javax.servlet.*,
			javax.servlet.http.*,
			client.cm.ebms.cmc.share.ClientTranslate,
			client.cm.ebms.cmc.share.XmlStrRepl,
			client.cm.ebms.cmc.share.charType
			"
%>
<%
	Hashtable Hashtable_disp = new Hashtable();
	Hashtable_disp = (Hashtable)session.getAttribute("Hashtable_save_disp");
	String[][] ST_disp_temp = new String[Hashtable_disp.size()][5];
%>
</head>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>

<script languge="javascript">
function href_exit()
{
	////history.back();
	window.location.href="index.jsp"
}
function href_next()
{
	form1.action="01012.jsp";
	form1.submit();
}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center" height="450">
  <tr align="center">
    <td class="pt11blue" valign="top">
      <p>&nbsp;</p>
      <p>询价登记表--<font face="宋体">增加</font><br>
      </p>
      <form method="post" action="" name="form1">
        <table width="520" border="0" cellspacing="1" cellpadding="1" align="center" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center">
            <td width="112" height="30" class="pt9">品 类 码</td>
            <td width="73" class="pt9">实际价格 </td>
            <td width="73" class="pt9">最高价位</td>
            <td width="78" class="pt9">最低价位</td>
            <td width="168" class="pt9">登记地点</td>
          </tr>
           <%
					for (int i=0;i<Hashtable_disp.size();i++)
					{
     				Vector Vector_Tmp1=new Vector();
     				Vector_Tmp1=(Vector)Hashtable_disp.get(new Integer(i));
     				ST_disp_temp[i][0]=(String)Vector_Tmp1.elementAt(0);
     				ST_disp_temp[i][1]=(String)Vector_Tmp1.elementAt(1);
     				ST_disp_temp[i][2]=(String)Vector_Tmp1.elementAt(2);
     				ST_disp_temp[i][3]=(String)Vector_Tmp1.elementAt(3);
     				ST_disp_temp[i][4]=(String)Vector_Tmp1.elementAt(4);
     			%>
          <tr bgcolor="#FFFFFF" align="center">
            <td width="112" class="pt9" height="25"><%=ST_disp_temp[i][0]%></td>
            <td width="73" class="pt9" height="25"><%=ST_disp_temp[i][1]%></td>
            <td width="73" class="pt9" height="25"><%=ST_disp_temp[i][2]%></td>
            <td width="78" class="pt9" height="25"><%=ST_disp_temp[i][3]%></td>
            <td width="168" class="pt9" height="25"><%=ST_disp_temp[i][4]%></td>
          </tr>
           <%
					}
					%>
        </table>
        <br>
        <p>
          <input type="button" name="b_submit" value="确认(F2)" onClick="href_next()" >
          <input type="button" name="b_exit" value="退出(F12)" onClick="href_exit()" >
        </p>
        </form>
    </td>
  </tr>
</table>
</body>
</html>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
