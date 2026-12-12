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

String[] ST_StrOutXMLFiledDatas1={ //返回的数据的DTD文档格式（表头）
											"sto_no",
											"moveoutname	",
											"moveinname",
											"trandate",
											"movememo",
											"username",
											"movein",
											"moveout"
										};

String[] ST_StrOutXMLFiledDatas2={ //返回的数据的DTD文档格式（表内容）
											"good_no",
											"good_name",
											"good_dw",
											"good_qty"
											};

	String ST_DtdElementName="servletheadtrade";

//	String[][] ST_ArrayHead=new String[1][1];

  String[][] ST_ArrayHead=new String[2][1];
  String[][] ST_ArrayTable=new String[2][1];
  Vector Vector_temp;

  String ST_StrServlet	 = new String("cms/Ck_ck002_0501_01");//远程SERVLET名称
  String ST_StrServerDTDName = new String("cms/dtd/in_ck002_0501_01.dtd");//上传数据的远程DTD文件名
  String St_ReviewPage;
  Integer IN_Count=new Integer(0);
  int i_ErrorNo=-1;
  ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
  Hashtable Hashtable_Tmp1=new Hashtable();
  Vector Vector_XmlDTDElementName=new Vector();
  XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
  SplitDisplay  SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
  int i=0, j=0;
  
  String  ST_QueryName=new String("");
	String  ST_QueryCon=new String("");
	String  ST_QueryValue=new String("");
	
	String ST_StoNo=new String("");
	String ST_MoveOutName=new String("");
	String ST_MoveInName=new String("");
	String ST_TranDate=new String("");
	String ST_MoveMemo=new String("");
	String ST_UserName=new String("");
	String ST_MoveOutID=new String("");
	String ST_MoveInID=new String("");	
%>

<%
  //以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("0501.jsp") || St_ReviewPage.equals("0502.jsp") || St_ReviewPage.equals("0503.jsp")) {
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
	
		if (St_ReviewPage.equals("0501.jsp"))
		{ 
			 ST_QueryName=(String)request.getParameter("sto_no");
			 ST_QueryCon=new String("=");
			 ST_QueryValue=new String("ALL");
			 session.setAttribute("cm.ebms.cmc.albert.select1", ST_QueryName);
			 session.setAttribute("cm.ebms.cmc.albert.select2", ST_QueryCon);
			 session.setAttribute("cm.ebms.cmc.albert.select3", ST_QueryValue);
		}
		if (St_ReviewPage.equals("0503.jsp") || St_ReviewPage.equals("0502.jsp") )
		{ 
			 ST_QueryName=(String)session.getAttribute("cm.ebms.cmc.albert.select1");
			 ST_QueryCon=(String)session.getAttribute("cm.ebms.cmc.albert.select2");
			 ST_QueryValue=(String)session.getAttribute("cm.ebms.cmc.albert.select3");
		}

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
		turnto("0501.jsp");
	</script>
<%
			return;
		}
	}
%>

<%
	if ("POST".equals(request.getMethod())){
			ST_DtdElementName="servletheadtrade";
			ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);

			int i_maxheadcount=8;
			Vector_temp=new Vector();
			if (i_maxheadcount<=ST_ArrayHead[0].length)
				for (i=0; i<i_maxheadcount; i++)
					  Vector_temp.add((String)ST_ArrayHead[0][i]);
			else
		   {
				for (i=0; i<ST_ArrayHead[0].length; i++)
					Vector_temp.add((String)ST_ArrayHead[0][i]);
				for (i=ST_ArrayHead[0].length; i<i_maxheadcount; i++)
					Vector_temp.add("");
		   }
		  session.setAttribute("cm.ebms.cmc.overall", Vector_temp);

//			for (i=0; i<ST_ArrayHead[0].length; i++)
//				out.println(ST_ArrayHead[0][i]);

			ST_DtdElementName="servlettrade";
			ST_ArrayTable=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
			Hashtable Hashtable_table = InvertFun.ArrayToHash(ST_ArrayTable);
			session.setAttribute("cm.ebms.cmc.printdetail", Hashtable_table);

	}
%>

<%
   Vector Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
   i=0;
	 int i_Head_Value_Length=8;//i_Head_Value_Length的初试化数值要各个人自己设定
   if (Vector_overall==null){
   		Vector_overall=new Vector();
   		for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");//确保不空,页面调用Vector的数据不会错!
   		}   
   i=0;

  ST_StoNo					=(String)Vector_overall.elementAt(i++);
  ST_MoveOutName	=(String)Vector_overall.elementAt(i++);
  ST_MoveInName		=(String)Vector_overall.elementAt(i++);
  ST_TranDate				=(String)Vector_overall.elementAt(i++);
  ST_MoveMemo			=(String)Vector_overall.elementAt(i++);
  ST_UserName			=(String)Vector_overall.elementAt(i++);
  ST_MoveOutID			=(String)Vector_overall.elementAt(i++);
  ST_MoveInID			=(String)Vector_overall.elementAt(i++);
//  System.out.println("ST_MoveOutID="+ST_MoveOutID);
//  System.out.println("ST_MoveInID="+ST_MoveInID);
	i=0;
	
	// 返回已修改的东东
	if (St_ReviewPage.equals("0503.jsp") || St_ReviewPage.equals("0502.jsp"))
	{
		ST_MoveMemo = (String)session.getAttribute("cm.ebms.cmc.albert.movememo");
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
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0"  onload="foc()">  
 <form name="form1" method="post" action="" >
		<table width=100%  border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF" align="center">
			<tr align=center><td><b class="pt11"><font color="#0000FF">调拨单修改 </font></b> </td></tr>
			<tr><td  height=35></td></tr>
		</table>

		<br>		
		<table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099"  align="center">
              <tr> 
                  <td width=50%  class="pt9"  align="left"  height="30" bgcolor="#FFFFFF" class="pt11" ><%="调出地点："+charType.UnicodeToGB(ST_MoveOutName)%></td>
                  <td width=50%  class="pt9"  align="left"  height="30" bgcolor="#FFFFFF" class="pt11" ><%="调入地点："+charType.UnicodeToGB(ST_MoveInName)%></td>
              </tr>
              <tr> 
                  <td width=50%  class="pt9"  align="left"  height="30" bgcolor="#FFFFFF" class="pt11" ><%="制表人："+charType.UnicodeToGB(ST_UserName)%></td>
                  <td width=50%  class="pt9"  align="left"  height="30" bgcolor="#FFFFFF" class="pt11" ><%="调拨时间："+ST_TranDate%></td>
              </tr>
			  <tr>
				  <td width=100%  class="pt9"  align="left" colspan=2  height="30" bgcolor="#FFFFFF">调拨原因：
						<input type="text" name="dy"  class="pt9"   size="40"  onFocus="next(this)" value=<%=charType.UnicodeToGB(ST_MoveMemo)%>>
				  </td>
			  </tr>
		</table>
		
	   <table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099" align="center">
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" height="35">条码：</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="left"> 
                    <input type="text" name="modelcode" size="20"  onFocus="next(this)">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="right" height="35">数量：</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="left"> 
                    <input type="text" name="qty" size="20" onFocus="OnFocusQty(this)" onKeydown="OnKeydownQty(this, '0502_bridge.jsp')" >
                  </td>
               </tr>
       </table>
<br>

<%
   Vector Vector_Update=(Vector)session.getAttribute("cm.ebms.cmc.UpdateOldValue");//存放待修改记录的数据
	 int i_Input_Value_Length=4;
	 
	if (Vector_Update==null) {
		  Vector_Update=new Vector();
   		for (i=0;i<i_Input_Value_Length;i++) Vector_Update.add(" ");//确保不空,页面调用Vector的数据不会错!   		
   		}
   else{
	   	if (Vector_Update.size()<i_Input_Value_Length)
	   		for (i=Vector_Update.size();i<i_Input_Value_Length;i++) Vector_Update.add(" ");//确保长度与录入框的个数一样
   		}
   i=0;
%>

<%
   SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

if ("POST".equals(request.getMethod())){
	 if (St_ReviewPage.equals("0501.jsp") ) {
		   Hashtable Hashtable_01 = (Hashtable)session.getAttribute("cm.ebms.cmc.printdetail");
    		ST_ArrayTable = InvertFun.HashToArray(Hashtable_01);
		   SplitDisplay_Tmp1.setHashtable(ST_ArrayTable);

//			for (int ii=0; ii<ST_ArrayTable.length; ii++)
//				for(int jj=0; jj<ST_ArrayTable[ii].length; jj++)
//					out.println("   ST_ArrayTable["+ii+"]["+jj+"]="+ST_ArrayTable[ii][jj]);
	 }

		   Vector_temp = new Vector();
		   Vector_temp.add("条码");
			Vector_temp.add("商品名称");
			Vector_temp.add("单位");
		   Vector_temp.add("数量");

		   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
		   Vector_LinkFileName.add("");//空时就不需要加入明细
		   Vector_LinkFileName.add("");
		   Vector_LinkFileName.add("");
		   Vector_LinkFileName.add("");

		   Vector Vector_Position=new Vector();
		   Vector_Position.add(new Integer(0));
		   Vector_Position.add(new Integer(3));
		   SplitDisplay_Tmp1.setInputButton(Vector_Position);

		   //以下display的显示做准备
		   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
		   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
		   SplitDisplay_Tmp1.setRowPerPage(500);
		   SplitDisplay_Tmp1.setShowButton(-1);
		   SplitDisplay_Tmp1.setDeletePage("0502_bridge.jsp");
		   SplitDisplay_Tmp1.setAddPage("0502_bridge.jsp");
		   SplitDisplay_Tmp1.setUpdatePage("0502_bridge.jsp");
		   SplitDisplay_Tmp1.setReturnPage("0502_bridge.jsp");
		   SplitDisplay_Tmp1.setScrollPage("0502.jsp");
		   //SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
		   //以上display的显示做准备
   
		   SplitDisplay_Tmp1.Display();
}
%>

       <br><br>
	   <table width=100%  border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF" align="center">
			<tr align=center><td>
			    <input type="button" name="b_delete" value="删除(F8)"  OnFocus=clickbutton(this) OnClick=press_delete("0502_bridge.jsp") class="pt11">
				<input type="button" name="b_submit" value="提交(F2)" OnFocus=clickbutton(this) OnClick=submitform("0503.jsp")  class="pt11">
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