<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
<%@
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%>
<html> 
<head>
<link rel="stylesheet" href="../../ebms.css">
</head>

<script language="javascript">
function turnto(a){
	form1.action=a;
	form1.submit();
}
</script>

<table border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
    <td class="pt9">
      <p><b class="pt11"><font color="#0000FF">营 业 额 核 算 日/月 报 表</font></b></p>
        <form name="form1" method="post" action="">
        <table border="0" cellspacing="1" cellpadding="1" class="pt9">
          <tr>
            <td>统计时间：<%=(String)request.getParameter("b_date")%>---<%=request.getParameter("e_date")%></td>
          </tr>
          <tr>
            <td>营业点名称：<%=(String)request.getParameter("tran_site")%></td>
          </tr>
        </table>
        <div align="left"><br>
        </div>
<%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

   Vector Vector_temp = new Vector();
   Vector_temp.add("商品名称");
   Vector_temp.add("商品编号");
   Vector_temp.add("单价");
   Vector_temp.add("数量");
   Vector_temp.add("售价");
   Vector_temp.add("销售金额");
   Vector_temp.add("厂家");
   Vector_temp.add("交易点");
   Vector_temp.add("交易员");
   Vector_temp.add("交易时间");
   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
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
      </form>
      </td>
    </tr>
  </table>
</body>
</html>
<script language="javascript">
  print();
  javascript:history.back();
</script>