<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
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
<form name="form1" method="post" action="0108.jsp">
  <p>&nbsp;</p>
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF">人 
        员 资 料 查 询 结 果</font></b></font> <font color="#0000FF"><b>表</b></font> 
        <br>
        <font color="#0000FF"><span class="pt9"> </span></font><br>
<%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
   Vector Vector_temp = new Vector();
   Vector_temp.add("人员编号");
   Vector_temp.add("姓名");
   Vector_temp.add("性别");
   Vector_temp.add("出生年月");    
   Vector_temp.add("身份证号码"); 
   Vector_temp.add("联系电话");
   Vector_temp.add("学历");
   Vector_temp.add("户口所在地");
   Vector_temp.add("住址");
   Vector_temp.add("岗位");
   Vector_temp.add("门店或仓库");
   Vector_temp.add("角色");
   Vector_temp.add("备注");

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
   Vector_LinkFileName.add("");                        
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setShowButton(-1);
   //SplitDisplay_Tmp1.setRowPerPage(10);
   SplitDisplay_Tmp1.setDeletePage("010802_bridge.jsp");
   SplitDisplay_Tmp1.setAddPage("0108.jsp");
   SplitDisplay_Tmp1.setUpdatePage("0108.jsp");
   SplitDisplay_Tmp1.setReturnPage("0701.jsp");
   SplitDisplay_Tmp1.setScrollPage("010802.jsp");
   //SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
   //以上display的显示做准备
   
   SplitDisplay_Tmp1.Display();
%>

      </td>
    </tr>
  </table>
  <div align="center">
  <input type="button" name="b_add" value="增加(F7)" onfocus=clickbutton(this) Onclick=press_add("0108.jsp") class="pt11">
  <input type="button" name="b_update" value="修改(Alt+F11)" onfocus=clickbutton(this) Onclick=press_update("0108.jsp") class="pt11">
  <input type="button" name="b_delete" value="删除(F8)" onfocus=clickbutton(this) Onclick=press_delete("010802_bridge.jsp") class="pt11">
  <input type="button" name="b_back" value="返回(Alt+R)" onfocus=clickbutton(this) Onclick=href("0701.jsp") class="pt11">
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
