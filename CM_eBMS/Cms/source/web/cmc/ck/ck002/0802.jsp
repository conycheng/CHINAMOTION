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
  	int i=0, j=0;
  String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
									    };

String[] ST_StrOutXMLFiledDatas1={ //返回的数据的DTD文档格式（表头）
											"moveoutname	",
											"moveinname",
											"trandate",
											"username",
											"moveout",
											"movein"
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
  String[][] ST_ArrayTable=new String[1][1];
  Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样

  Vector Vector_temp;
  int i_SHOWCOLCOUNT=4;
  SplitDisplay  SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
  String ST_StrServlet	 = new String("cms/Ck_ck002_0801_01");//远程SERVLET名称
  String ST_StrServerDTDName = new String("cms/dtd/in_ck002_0801_01.dtd");//上传数据的远程DTD文件名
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
	if (St_ReviewPage.equals("0801.jsp")) {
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
	
	  String  ST_QueryName=(String)request.getParameter("sto_no");
	  String  ST_QueryCon=new String("=");
	  String  ST_QueryValue=request.getParameter("dc");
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
		turnto("0801.jsp");
	</script>
<%
			return;
		}
	}
%>

<%
  String ST_Stono=new String("");
  String ST_MoveInID=new String("");
  String ST_MoveInName=new String("");
  String ST_MoveOutID=new String("");
  String ST_MoveOutName=new String("");
  String ST_Trandate=new String("");
  String ST_Username=new String("");
  
if ("POST".equals(request.getMethod())){
  if (St_ReviewPage.equals("0801.jsp")){
  
  ST_Stono = (String)request.getParameter("sto_no");
  if (ST_Stono==null) ST_Stono = " ";

  ST_DtdElementName="servletheadtrade";
  ST_ArrayHead	= ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
  if (ST_ArrayHead.length>0 && ST_ArrayHead[0].length>=6) {
	  i=0;
	  ST_MoveOutName	= ST_ArrayHead[0][i++];
	  ST_MoveInName		= ST_ArrayHead[0][i++];
	  ST_Trandate				= ST_ArrayHead[0][i++];
	  ST_Username			=	ST_ArrayHead[0][i++];
	  ST_MoveOutID			=	ST_ArrayHead[0][i++];
 	  ST_MoveInID				=	ST_ArrayHead[0][i++];
	  i=0;
  }
//System.out.println("=========================ST_MoveOutID="+ST_MoveOutID);
//System.out.println("=========================ST_MoveInID="+ST_MoveInID);

  Vector_temp=new Vector();
  Vector_temp.add((String)ST_Stono);
  Vector_temp.add((String)ST_MoveOutName);
  Vector_temp.add((String)ST_MoveInName);
  Vector_temp.add((String)ST_Trandate);
  Vector_temp.add((String)ST_Username);
  Vector_temp.add((String)ST_MoveOutID);
  Vector_temp.add((String)ST_MoveInID);
  session.setAttribute("cm.ebms.cmc.overall",Vector_temp);

	ST_DtdElementName="servlettrade";
	ST_ArrayTable=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
	Hashtable Hashtable_table = InvertFun.ArrayToHash(ST_ArrayTable);
	session.setAttribute("cm.ebms.cmc.printdetail", Hashtable_table);

   }
}
%>

<%
	Vector Vector_overall = (Vector)session.getAttribute("cm.ebms.cmc.overall");
	int i_Head_Value_Length=7;
	if (Vector_overall==null){
		Vector_overall=new Vector();
		for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");
	} 
	else{
		if (Vector_overall.size()<i_Head_Value_Length)
			for (i=Vector_overall.size();i<i_Head_Value_Length;i++) Vector_overall.add(" ");//确保长度与录入框的个数一样
	}
	
	i=0;
	ST_Stono					= (String)Vector_overall.elementAt(i++);
	ST_MoveOutName	= (String)Vector_overall.elementAt(i++);
	ST_MoveInName	= (String)Vector_overall.elementAt(i++);
	ST_Trandate			= (String)Vector_overall.elementAt(i++);
	ST_Username			= (String)Vector_overall.elementAt(i++);
	ST_MoveOutID		= (String)Vector_overall.elementAt(i++);
	ST_MoveInID			= (String)Vector_overall.elementAt(i++);
	i=0;
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<html>
<head>
<title>调拨申请单修改</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">  
<form name="form1" method="post" action="">

<table width="520" border="0" cellspacing="0" cellpadding="0" class="pt11blue" align="center">
	<tr height=40 align=center><td>调拨申请单修改</td></tr>
</table>


<table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099" align="center">
    <tr> 
      <td align=left width=260  height=35 bgcolor="#FFFFFF" class="pt11"><%="调出地点:"+charType.UnicodeToGB(ST_MoveOutName)%></td>
      <td align=left width=260 bgcolor="#FFFFFF" class="pt11"><%="调入地点:"+charType.UnicodeToGB(ST_MoveInName)%></td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align=left width="100%"  colspan=2  height=35 bgcolor="#FFFFFF" class="pt11"><%="到货日期: "+ST_Trandate%></td>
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
		if (St_ReviewPage.equals("0801.jsp"))	SplitDisplay_Tmp1.setHashtable(ST_ArrayTable);
		
		Vector_temp = new Vector();
		Vector_temp.add("品类码");
		Vector_temp.add("商品名称");
		Vector_temp.add("单位");
		Vector_temp.add("调拨数量");

		Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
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
	   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);
	   SplitDisplay_Tmp1.setRowPerPage(500);
	   SplitDisplay_Tmp1.setShowButton(-1);
		
		SplitDisplay_Tmp1.Display();
%>

<br>
		<table width="520" border="0" cellspacing="0" cellpadding="0"  align="center">
			<tr height=40 align=center>
			  <td>
				<input type="button" name="b_next" value="提交(F2)"  OnFocus=clickbutton(this) OnClick=submitform("0803.jsp") class="pt11">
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
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
