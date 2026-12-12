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
   int i=0;

  String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"moveout",
											"movein",
											"sto_no"
									    };

  String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"moveoutname",
											"moveinname",
											"sto_no",
											"trandate"
										};

  String ST_MoveInID=new String("");
  String ST_MoveInName=new String("");
  String ST_MoveOutID=new String("");
  String ST_MoveOutName=new String("");
  String ST_MoveMemo=new String("");
  String ST_Stono=new String("");
  String ST_Trandate=new String("");
  String ST_User=new String("");

	String ST_DtdElementName="servletheadtrade";

	String[][] ST_ArrayHead=new String[1][1];

	SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

  Vector Vector_temp;
  String ST_StrServlet	 = new String("Ck_ck002_0101");//远程SERVLET名称
  String ST_StrServerDTDName = new String("dtd/in_ck002_0101_01.dtd");//上传数据的远程DTD文件名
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
	if (St_ReviewPage.equals("0101.jsp")) {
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
	
	  ST_Stono=request.getParameter("sto_no");
	  ST_MoveOutID=request.getParameter("dc");
	  ST_MoveInID=request.getParameter("dr");
	  
	  String aviable_id = "C101,C201,C301,C401,C501,C601,C701";
	  
	  System.out.println(aviable_id + "||" + ST_MoveInID);
	  if(aviable_id .indexOf(ST_MoveInID)==-1){
	  %>
	  <script language="javascript">
		alert("调入地点必须要分仓，如：深圳分仓。");
		turnto("0101.jsp");
	</script>
	  <%
	  	return;
	  }
	
		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_MoveOutID);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_MoveInID);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_Stono);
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
		turnto("0101.jsp");
	</script>
<%
			return;
		}
	}
%>

<%
if ("POST".equals(request.getMethod())){
  if (St_ReviewPage.equals("0101.jsp")){
  ST_MoveOutID = (String)request.getParameter("dc");
  if (ST_MoveOutID==null) ST_MoveOutID = "";
  ST_MoveInID = (String)request.getParameter("dr");
  if (ST_MoveInID==null) ST_MoveInID = "";
  ST_MoveMemo = (String)request.getParameter("dy");
  if (ST_MoveMemo==null) ST_MoveMemo = "";
  ST_User = XiTong_Value.getDTDNameValue();
//  ST_User = "TEST";

  ST_DtdElementName="servletheadtrade";
  ST_ArrayHead	= ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);

  if (ST_ArrayHead!=null && ST_ArrayHead.length>=1 && ST_ArrayHead[0].length>=4) {			  
			  ST_MoveOutName	= (String)ST_ArrayHead[0][0];
			  ST_MoveInName		= (String)ST_ArrayHead[0][1];
	  		  ST_Stono					= (String)ST_ArrayHead[0][2];
			  ST_Trandate				= (String)ST_ArrayHead[0][3];
  }
				Vector_temp=new Vector();
				Vector_temp.add((String)ST_Stono);
				Vector_temp.add((String)ST_MoveOutName);
				Vector_temp.add((String)ST_MoveInName);
				Vector_temp.add((String)ST_User);
				Vector_temp.add((String)ST_Trandate);
				Vector_temp.add((String)ST_MoveMemo);
				Vector_temp.add((String)ST_MoveOutID);
				Vector_temp.add((String)ST_MoveInID);
			  session.setAttribute("cm.ebms.cmc.overall",Vector_temp);
   }
}
%>

<%
   Vector Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");

    i=0;
	 int i_Head_Value_Length=8;
   if (Vector_overall==null){
   		Vector_overall=new Vector();
   		for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");
   		} 
	else{
	   	if (Vector_overall.size()<i_Head_Value_Length)
	   		for (i=Vector_overall.size();i<i_Head_Value_Length;i++) Vector_overall.add(" ");//确保长度与录入框的个数一样
   	}

if ("POST".equals(request.getMethod())){
//	 if (St_ReviewPage.equals("0101_bridge01.jsp") || St_ReviewPage.equals("0102.jsp")) {
		   i=0;
			ST_Stono					= (String)Vector_overall.elementAt(i++);
			ST_MoveOutName	= (String)Vector_overall.elementAt(i++);
			ST_MoveInName	= (String)Vector_overall.elementAt(i++);
			ST_User					= (String)Vector_overall.elementAt(i++);
			ST_Trandate			= (String)Vector_overall.elementAt(i++);
			ST_MoveMemo		= (String)Vector_overall.elementAt(i++);
			ST_MoveOutID		= (String)Vector_overall.elementAt(i++);
			ST_MoveInID			= (String)Vector_overall.elementAt(i++);
//	 }
}

%>

<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../buttonshare.js"></script>
<script language="javascript" src="../../../zth2.js"></script>
<script language="javascript" src="../../../CheckAll.js"></script>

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


	function OnPressAdd(qty, addpage)
	{
			if(checkNumCanEmpty(qty)==false)
			{
				alert ("调拨数量必须是数字！");
			}
			else
				press_add(addpage);
	}	
	
	function Purchase() {
		return true;
	}

	function fNextStep(a) {
		if ( Purchase() ) {
		  submitform(a);   
		}      
	}
</script>

<html>
<head>
<title>商品调拨(调出)单</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css">
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">  
 <form name="form1" method="post" action="" >
		<table width=100%  border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF" align="center">
			<tr align=center><td><b class="pt11"><font color="#0000FF">商品调拨(调出)单</font></b> </td></tr>
			<tr><td  height=35></td></tr>
		</table>
		
		<table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099"  align="center">
              <tr  height="30"> 
                  <td width=50%  bgcolor="#FFFFFF" class="pt11"  align="left" colspan=2><%="调拨单号："+ST_Stono%></td>
              </tr>
              <tr  height="30"> 
                  <td width=50%  bgcolor="#FFFFFF" class="pt11"  align="left" ><%="调出地点："+charType.UnicodeToGB(ST_MoveOutName)%></td>
                  <td width=50%  bgcolor="#FFFFFF"   class="pt11"  align="left"><%="调入地点："+charType.UnicodeToGB(ST_MoveInName)%></td>
              </tr>
              <tr  height="30"> 
                  <td width=50%  bgcolor="#FFFFFF"   class="pt11"  align="left" ><%="制表人："+charType.UnicodeToGB(ST_User)%></td>
                  <td width=50%  bgcolor="#FFFFFF"   class="pt11"  align="left" ><%="调拨时间："+ST_Trandate%></td>
              </tr>
              <tr  height="30"> 
                  <td width=100%  bgcolor="#FFFFFF"   class="pt11"  align="left" colspan=2 ><%="调拨原因："+charType.UnicodeToGB(ST_MoveMemo)%></td>
			  </tr>
		</table>
<br>
	   <table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099" align="center">
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt11" align="right" height="35">条码：</td>
                  <td bgcolor="#FFFFFF" class="pt11" align="left"> 
                    <input type="text" name="modelcode" size="20"  onFocus="next(this)">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt11" align="right" height="35" >数量：</td>
                  <td bgcolor="#FFFFFF" class="pt11" align="left"> 
                    <input type="text" name="qty" size="10" onFocus="OnFocusQty(this)" onKeydown="OnKeydownQty(this, '0102_bridge.jsp')" value=1>
                    <input type="button" name="b_add001" value="增加(Enter)" onClick="OnPressAdd(qty.value, '0102_bridge.jsp')">
                  </td>
                  
               </tr>
           </table>
<br>

<%
   Vector Vector_Update=(Vector)session.getAttribute("cm.ebms.cmc.UpdateOldValue");//存放待修改记录的数据
	 int i_Input_Value_Length=2;
	 
   if (Vector_Update==null) {
		  Vector_Update=new Vector();
   		for (i=0;i<i_Input_Value_Length;i++) Vector_Update.add("");//确保不空,页面调用Vector的数据不会错!   		
   		}
   else{
	   	if (Vector_Update.size()<i_Input_Value_Length)
	   		for (i=Vector_Update.size();i<i_Input_Value_Length;i++) Vector_Update.add(" ");//确保长度与录入框的个数一样
   		}
//   i=0;
%>

<%
   SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
	Vector_temp = new Vector();
   Vector_temp.add("条码");
   Vector_temp.add("数量");

   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");

   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
   SplitDisplay_Tmp1.setRowPerPage(500);
   SplitDisplay_Tmp1.setShowButton(-1);
   SplitDisplay_Tmp1.setDeletePage("0102_bridge.jsp");
   SplitDisplay_Tmp1.setAddPage("0102_bridge.jsp");
   SplitDisplay_Tmp1.setUpdatePage("0102_bridge.jsp");
   SplitDisplay_Tmp1.setReturnPage("0102_bridge.jsp");
   SplitDisplay_Tmp1.setScrollPage("0102.jsp");
   //SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
   //以上display的显示做准备
   
   SplitDisplay_Tmp1.Display();
   
   // 以下是保存cm.ebms.cmc.Hashtable_save --> cm.ebms.cmc.lfx.Hashtable_save 用于打印明细
   		Hashtable Hashtable_session = (Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
   		if (Hashtable_session==null) Hashtable_session = new Hashtable();
   		session.setAttribute("cm.ebms.cmc.lfx.Hashtable_save", Hashtable_session);
   // 以上是保存cm.ebms.cmc.Hashtable_save --> cm.ebms.cmc.lfx.Hashtable_save 用于打印明细
%>

	   <br>
	   <table width=100%  border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF" align="center">
			<tr align=center><td>
			    <input type="button" name="b_delete" value="删除(F8)"  OnFocus=clickbutton(this) OnClick=press_delete("0102_bridge.jsp") class="pt11">
				<input type="button" name="b_submit" value="提交(F2)" OnFocus=clickbutton(this) OnClick=fNextStep("0104.jsp") class="pt11">
			    <input type="button" name="b_back" value="返回(Alt+R)"  OnFocus=clickbutton(this) OnClick=href("index.jsp") class="pt11">
			</td></tr>
		</table>

		<input type='hidden' name='Hidden_Check' value=''>
		<input type='hidden' name='Hidden_Button' value=''>
		<input type='hidden' name='Hidden_Select_Name' value=''>

</form>
</body></html>

<%
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>