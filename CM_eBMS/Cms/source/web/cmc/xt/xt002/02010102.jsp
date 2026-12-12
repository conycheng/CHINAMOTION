<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<%@ page contentType="text/html; charset=gb2312" %>

<%@ 
		page import="client.cm.ebms.cmc.share.*"	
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
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css" type="text/css">
</head>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<form name="form1" method="post" action="020101.jsp">
  <p>&nbsp;</p>
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF"> 
        商 品 品 类 查 询 结 果</font></b></font> <font color="#0000FF"><b>表</b></font> 
        <br>
        <font color="#0000FF"><span class="pt9"> </span></font><br>
<%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
   Vector Vector_temp = new Vector();
   Vector_temp.add("编号");
   Vector_temp.add("名称");
   Vector_temp.add("型号规格");
   Vector_temp.add("生产商");
   Vector_temp.add("大类码");
   Vector_temp.add("类别码一");
   Vector_temp.add("类别码二");
   Vector_temp.add("规格码");
   Vector_temp.add("备用码");
   Vector_temp.add("产地");
   Vector_temp.add("商品条码");
   Vector_temp.add("说明");
                                         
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
   Vector_LinkFileName.add("");   
   Vector_LinkFileName.add("");       

   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setShowButton(-1);
   //SplitDisplay_Tmp1.setRowPerPage(10);
   //SplitDisplay_Tmp1.setDeletePage("010102_bridge.jsp");
   //SplitDisplay_Tmp1.setAddPage("0102.jsp");
   //SplitDisplay_Tmp1.setUpdatePage("0102.jsp");
   //SplitDisplay_Tmp1.setReturnPage("0101.jsp");
   //SplitDisplay_Tmp1.setScrollPage("010102.jsp");
   //SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
   //以上display的显示做准备
   
   SplitDisplay_Tmp1.Display();
%>

      </td>
    </tr>
  </table>
  <div align="center">
  <input type="button" name="b_add" value="增加(F7)" onfocus=clickbutton(this) Onclick=press_add("020101.jsp") class="pt11">
  <input type="button" name="b_update" value="修改(Alt+F11)" onfocus=clickbutton(this) Onclick=press_update("020101.jsp") class="pt11">
  <input type="button" name="b_delete" value="删除(F8)" onfocus=clickbutton(this) Onclick=press_delete("02010102_bridge.jsp") class="pt11">
  <input type="button" name="b_back" value="返回(Alt+R)" onfocus=clickbutton(this) Onclick=href("0101.jsp") class="pt11">
  <input type="hidden" name="Hidden_Check" value="">
  <input type="hidden" name="Hidden_Button" value="">
  </div>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>