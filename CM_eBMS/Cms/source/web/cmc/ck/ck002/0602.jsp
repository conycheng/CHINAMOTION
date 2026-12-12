<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		李富雄
Updated：		
Date：			2001-03-28
-->

<%@ page language="java" contentType="text/html; charset=gb2312" %>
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

<form name="form2" method="post" action="">
		<input type='hidden' name='form_hidden' value=''>
</form>

<script language="javascript">
 function turnto(str1){
	form2.action=str1;
	form2.submit();
}
</script>

<%
  String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
									    };

  String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"stock_name",    // 店面名称
										};

  int i=0;
  int i_SHOWCOLCOUNT=2;
  int i_HEADCOUNT=5;
 	
	String ST_DtdElementName="servletheadtrade";

	String[][] ST_ArrayHead=new String[1][1];

  Vector Vector_temp;
  Vector Vector_overall=new Vector();

  String ST_StrServlet	 = new String("cms/Ck_ck002_0601_01");//远程SERVLET名称
  String ST_StrServerDTDName = new String("cms/dtd/in_ck002_0601_01.dtd");//上传数据的远程DTD文件名
  String St_ReviewPage;
  Integer IN_Count=new Integer(0);
  int i_ErrorNo=-1;
  ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
  Hashtable Hashtable_Tmp1=new Hashtable();
  Vector Vector_XmlDTDElementName=new Vector();
  XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();

  //以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("0601.jsp")) {
		//添加一条记录到HASH表	
		Vector_Tmp1 = new Vector();
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
		Vector_XmlDTDElementName.add("clientsystem");	//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
	//以上代码请大家照抄
	
	  String  ST_QueryName=request.getParameter("dc");
	  String  ST_QueryCon=request.getParameter("dr");
	  String  ST_QueryValue=request.getParameter("trandate");

		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_QueryName);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_QueryCon);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_QueryValue);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");
    //再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
    //	System.out.println(XiTong_Value.getHttpClient());
    //	System.out.println(XiTong_Value.getHttpServer());

		ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
		ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
		ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
		ClientTranslate_Translate.setServletFileName(ST_StrServlet);
		ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
		ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
		ClientTranslate_Translate.TranslateData();
		i_ErrorNo=ClientTranslate_Translate.getErrorNo();
		if (i_ErrorNo!=0){
%>
	<script language="javascript">
		alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
		turnto("0601.jsp");
	</script>
<%
			return;
		}
	}
%>

<%
  String ST_MoveInID=new String("");
  String ST_MoveInName=new String("");
  String ST_MoveOutID=new String("");
  String ST_MoveOutName=new String("");
  String ST_Trandate=new String("");
  
if ("POST".equals(request.getMethod())){
  if (St_ReviewPage.equals("0601.jsp")){
  
  ST_MoveOutID = (String)request.getParameter("dc");
  if (ST_MoveOutID==null) ST_MoveOutID = "";
  ST_MoveInID = (String)request.getParameter("dr");
  if (ST_MoveInID==null) ST_MoveInID = "";
  ST_Trandate = (String)request.getParameter("trandate");
  if (ST_Trandate==null) ST_Trandate = "";

  ST_DtdElementName="servletheadtrade";
  ST_ArrayHead	= ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
  ST_MoveOutName	= (String)ST_ArrayHead[0][0];
  ST_MoveInName	= (String)ST_ArrayHead[1][0];

//  out.println(ST_MoveOutName);
//  out.println(ST_MoveInName);

  Vector_temp=new Vector();
  Vector_temp.add((String)ST_MoveOutID);
  Vector_temp.add((String)ST_MoveOutName);
  Vector_temp.add((String)ST_MoveInID);
  Vector_temp.add((String)ST_MoveInName);
  Vector_temp.add((String)ST_Trandate);
  session.setAttribute("cm.ebms.cmc.overall",Vector_temp);
	
   }
}
%>

<%
  Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");

   if (Vector_overall==null)
   {
   		Vector_overall=new Vector();
   		for (i=0;i<i_HEADCOUNT;i++) Vector_overall.add("");
   } 
   for (i=Vector_overall.size(); i<i_HEADCOUNT; i++)  Vector_overall.add("");
   i=0;
%>

<%
if ("POST".equals(request.getMethod())){
//   if (St_ReviewPage.equals("0601_bridge01.jsp") || St_ReviewPage.equals("0602.jsp")){
			i=0;
			ST_MoveOutID		= (String)Vector_overall.elementAt(i++);
			ST_MoveOutName	= (String)Vector_overall.elementAt(i++);
			ST_MoveInID			= (String)Vector_overall.elementAt(i++);
			ST_MoveInName	= (String)Vector_overall.elementAt(i++);
			ST_Trandate			= (String)Vector_overall.elementAt(i++);
			i=0;   
//	}
}
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="../../../zth2.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script language=javascript>
	function OnFocusQty(object_text) 
	{
		if (object_text.type=="text" && object_text.value=="") 
			object_text.value="1";
	}	

	function OnKeydownQty(object_text, addpage)
	{
		var object_value=" ";
		if (object_text.type=="text" && event.keyCode=="13")
		{
			object_value=object_text.value;
			if(checkNumCanEmpty(object_value)==false)
			{
				alert ("调拨数量必须是数字！");
			    object_text.focus();
			}
			else
				press_add(addpage);
		}
	}	
	
	
</script>

<html>
<head>
<title>调拨申请明细单</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">  
<form name="form1" method="post" action="">

<table width="520" border="0" cellspacing="0" cellpadding="0" class="pt11blue" align="center">
	<tr height=40 align=center><td>调拨申请明细单录入</td></tr>
</table>

<table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099" align="center">
    <tr> 
      <td align=left width=260  height=35 class="pt11"  bgcolor="#FFFFFF" ><%="调出地点:"+charType.UnicodeToGB(ST_MoveOutName)%></td>
      <td align=left width=260 class="pt11"  bgcolor="#FFFFFF" ><%="调入地点:"+charType.UnicodeToGB(ST_MoveInName)%></td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align=left width="100%" colspan=2  height=35  class="pt11"  bgcolor="#FFFFFF" ><%="到货日期: "+ST_Trandate%></td>
    </tr>
</table>

<br>
<table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099" align="center">
    <tr bgcolor="#FFFFFF"> 
        <td align="left" width="16%"> 品类码: </td>
        <td align="left" width="34%">
              <input type="text" name="modelcode" size="20" class="pt9" onFocus="next(this)">
        </td>
        <td align="left" width="15%">数量:</td>
        <td align="left" width="35%">
              <input type="text" name="qty" size="20" onFocus="OnFocusQty(this)" onKeydown="OnKeydownQty(this, '0602_bridge.jsp')" value =1>
        </td>
    </tr>
</table>
<br>

<%
   Vector Vector_Update=(Vector)session.getAttribute("cm.ebms.cmc.UpdateOldValue");//存放待修改记录的数据
 
   if (Vector_Update==null) {
		  Vector_Update=new Vector();
   		for (i=0;i<i_SHOWCOLCOUNT;i++) Vector_Update.add("");//确保不空,页面调用Vector的数据不会错!   		
   		}
   else{
	   	if (Vector_Update.size()<i_SHOWCOLCOUNT)
	   		for (i=Vector_Update.size();i<i_SHOWCOLCOUNT;i++) Vector_Update.add(" ");//确保长度与录入框的个数一样
   		}
//   i=0;
%>

<%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
   Vector_temp = new Vector();
   Vector_temp.add("品类码");
   Vector_temp.add("数量");

   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");

   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
   SplitDisplay_Tmp1.setRowPerPage(500);
   SplitDisplay_Tmp1.setShowButton(-1);
   SplitDisplay_Tmp1.setDeletePage("0602_bridge.jsp");
   SplitDisplay_Tmp1.setAddPage("0602_bridge.jsp");
   SplitDisplay_Tmp1.setUpdatePage("0602_bridge.jsp");
   SplitDisplay_Tmp1.setReturnPage("0602_bridge.jsp");
   SplitDisplay_Tmp1.setScrollPage("0602.jsp");
   //SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
   //以上display的显示做准备
   
   SplitDisplay_Tmp1.Display();
%>



<br>
<table width="520" border="0" cellspacing="0" cellpadding="0"  align="center">
	<tr height=40 align=center>
	  <td>
			 <input type="button" name="b_delete" value="删除(F8)"  OnFocus=clickbutton(this) OnClick=press_delete("0602_bridge.jsp") class="pt11">
		<input type="button" name="b_submit" value="提交(F2)"  OnFocus=clickbutton(this) OnClick=submitform("0603.jsp") class="pt11">
	    <input type="button" name="b_back" value="返回(Alt+R)"  OnFocus=clickbutton(this) OnClick=href("index.jsp") class="pt11">
	  </td>
	</tr>
</table>

		<input type='hidden' name='Hidden_Check' value=''>
		<input type='hidden' name='Hidden_Button' value=''>
		<input type='hidden' name='Hidden_Select_Name' value=''>

</form>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>