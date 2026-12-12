<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<%@ page contentType="text/html; charset=gb2312" %>

<%@ 
		page import="client.cm.ebms.cmc.share.*,java.util.*"	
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
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>
<script language="javascript">
		function press_browse(a)
		{
		document.form1.Hidden_Button.value = "browse";
		document.form1.action=a;
		document.form1.submit();
		}
</script>

<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<form name="form1" method="post" action="">
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF">角色权限管理</font></b></font><br>
        <br>
<%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
   Vector Vector_temp = new Vector();
   Vector_temp.add("角色编码 ");
   Vector_temp.add("上级角色 ");
   Vector_temp.add("角色名称 ");   
   Vector_temp.add("角色说明 ");
   Vector_temp.add("级别");   
   Vector_temp.add("是否区域限制 ");
   Vector_temp.add("明细");   
   
   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");   

   //<!--**重要:有明细才有以下-->
   Vector_LinkFileName.add("0102.jsp");
   //<!--**重要:有明细才有以上-->
            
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
  <br>
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr> 
      <td width="117" class="pt9" align="center">查询字段</td>
      <td width="84" class="pt9" align="center">逻辑条件</td>
      <td colspan="2" class="pt9" align="center">查询条件</td>
    </tr>
    <tr> 
      <td width="117" align="center"> 
        <select name="select3" class="pt9" onFocus="next(this)">
          <option value="1">角色编码</option>
          <option value="2">角色名称</option>
          <option value="3">上级角色</option>
        </select>
      </td>
      <td width="84" align="center"> 
        <select name="select2" class="pt9" onFocus="next(this)">
          <option value="=">=</option>
          <option value="&gt;">&gt;</option>
          <option value="&lt;=">&lt;=</option>
          <option value="&gt;=">&gt;=</option>
          <option value="!=">!=</option>
        </select>
      </td>
      <td width="262"> 
        <input type="text" name="textfield2" size="36" onFocus="next(this)">
      </td>
      <td width="103" align="center"><font color="#000000"> 
        <input type="button" name="b_submit" value="查询(F2)"  onfocus=clickbutton(this) Onclick=press_browse("0101_bridge.jsp") class="pt9">
        </font></td>
    </tr>
  </table>
  <p align="center">  
    <input type="button" name="b_add" value="增加(F7)" onfocus=clickbutton(this) Onclick=press_add("0103.jsp") class="pt11">
    <input type="button" name="b_update" value="修改(Alt+F11)" onfocus=clickbutton(this) Onclick=press_update("0103.jsp") class="pt11">
    <input type="button" name="b_delete" value="删除(F8)" onfocus=clickbutton(this) Onclick=press_delete("0101_bridge.jsp") class="pt11">
    <input type="button" name="b_back" value="返回(Alt+R)" onfocus=clickbutton(this) Onclick=press_return("0101_bridge.jsp") class="pt11">
		<input type="hidden" name="Hidden_Select_Name" value="">        
    <input type="hidden" name="Hidden_Check" value="">
    <input type="hidden" name="Hidden_Button" value="">
  </p>
  </form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
