<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
<%@
 	page import="client.cm.ebms.cmc.share.*"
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
      <p><b class="pt11"><font color="#0000FF">采 购 定 单 汇 总 报 表</font></b></p>
        <form name="form1" method="post" action="">
        <table width="" border="0" cellspacing="1" cellpadding="1" class="pt9">
          <tr>
            <td><div align="center">统计时间：<%=(String)request.getParameter("b_date")%>---<%=request.getParameter("e_date")%></td>
          </tr>
        </table>
        <div align="left"><br>
        </div>
<%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
   Vector Vector_temp = new Vector();
   Vector_temp.add("");
   Vector_temp.add("商品类别");
   Vector_temp.add("商品代码");
   Vector_temp.add("商品名称");
   Vector_temp.add("单价");
   Vector_temp.add("供应商");
   Vector_temp.add("数量");
   Vector_temp.add("金额");
   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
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
        <input type="button" name="b_exit" value="退出(F12)" class="pt11" onclick=href("0170.jsp")>
      </form>
      </td>
    </tr>
  </table>
</body>
</html>
<Script language="javascript">
  	alert("报表已完成!");
</script>
