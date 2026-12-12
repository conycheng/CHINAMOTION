<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：		格式：有关如何做前端的实例
Designed：		深圳润迅信息技术有限公司eBMS项目组
Parameter：	   无
Author：			刘文锋
Updated：		
Date：				2001-3-20
Remark:			第一阶段注意套用格式,并把页面调通,有一些需要各个人自己去修改,在第二阶段需要各
						个人自己添加XML的DTD文档资料和一些SERVLET文件,在第三阶段需要各个人与EJB联调
-->
<%@ include file="../../../commom.inc"%>
<%@ page contentType="text/html;charset=gb2312" %>
<%@
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%>
<%
 if (!LoginCheck.isTruely(request,response))  return;
%>
<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage=new String("");
	St_ReviewPage = XiTong_Value.getPageName();
%>	

<html>
<head>
<title>定单查询结果</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css"></head>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../zth3.js"></script>
<%
	AprilDisplay AprilDisplay_010402 = new AprilDisplay();
	AprilDisplay_010402.Show_fNextPrevBackHref(response, out);
%>

<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<form name="form1" method="post" action="">
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF">采 
        购  明 细 查 询 结 果</font></b></font> <font color="#0000FF"><b>表</b></font> <br>
        <font color="#0000FF"><span class="pt9"> </span></font><br>
<%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
   Vector Vector_temp = new Vector();
   Vector_temp.add("单号");
   Vector_temp.add("明细序号");
   Vector_temp.add("品类号");
   Vector_temp.add("数量");
   Vector_temp.add("单价");
   Vector_temp.add("价格保护");
   Vector_temp.add("帐期"	);
   Vector_temp.add("有效期");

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
   SplitDisplay_Tmp1.setRowPerPage(9999999);
   SplitDisplay_Tmp1.setDeletePage("010102_bridge.jsp");
   SplitDisplay_Tmp1.setAddPage("0102.jsp");
   SplitDisplay_Tmp1.setUpdatePage("0102.jsp");
   SplitDisplay_Tmp1.setReturnPage("0101.jsp");
   SplitDisplay_Tmp1.setScrollPage("010102.jsp");
   //SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
   //以上display的显示做准备
   
   SplitDisplay_Tmp1.Display();
%>        
        <br>
        <font color="#0000FF"><span class="pt9">
<!--        
        <input type="checkbox" name="chkall" value="checkbox" Onclick="CheckAll(this.form)"> 全选</span></font><br>
//-->               
        <input type="button" onfocus=clickbutton(this) name="b_update" value="修改(Alt+E)" Onclick=press_update("010403.jsp")  class="pt11">
    	 <input type="button" onfocus=clickbutton(this) name="b_add" value="增加(F7)" Onclick=press_add("010403.jsp") class="pt11">
        <input type="button" onfocus=clickbutton(this) name="b_delete" value="删除(F8)" Onclick=press_delete("010402_bridge.jsp")  class="pt11">
        <input type="button" onfocus=clickbutton(this) name="b_print" value="打印(Alt+P)" onClick="print()"  class="pt11">
        <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" onClick=back("0100.jsp") class="pt11">
  		<input type="hidden" name="Hidden_Check" value="">
  		<input type="hidden" name="Hidden_Button" value="">        
      </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
