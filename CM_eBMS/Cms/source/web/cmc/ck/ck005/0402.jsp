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
	int i_MAXROW = 20, i=0;
  String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name1",
											"query_condition1",
											"query_value1",
											"query_name2",
											"query_condition2",
											"query_value2"
																    };

  String[] ST_StrOutXMLFiledDatas1={ //返回的数据的DTD文档格式
											"stock_name",    // 店面名称
										};

  String[] ST_StrOutXMLFiledDatas2={ //返回的数据的DTD文档格式
											"good_no",
											"good_name",
											"good_dw",
											"good_qty",
											"good_qty2",
											"good_memo"
											};

	String[][] ST_ArrayHead=new String[1][1];
	String[][] ST_ArrayTable=new String[1][1];

	String ST_StrServlet			 = new String("cms/Ck_ck005_0401_01");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_ck005_0401_01.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_Count=0;
	int i_ErrorNo=-1;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
    Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();

	String ST_DtdElementName="";
	Vector Vector_temp = new Vector();
    SplitDisplay SplitDisplay_Tmp1;
%>

<%
	 i_Count=0;

	//以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("0401.jsp")) {

		//添加一条记录到HASH表	
		Vector_Tmp1 = new Vector();
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		Hashtable_Tmp1.put(new Integer(i_Count++), (Object)Vector_Tmp1);	//加到HASH表
		Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
		//以上代码请大家照抄
		
	  String  ST_QueryName1=request.getParameter("transite");
	  String  ST_QueryCon1=new String("=");
	  String  ST_QueryValue1=new String("ALL");
	  String  ST_QueryName2=request.getParameter("trandate");
	  String  ST_QueryCon2=new String("=");
	  String  ST_QueryValue2=new String("ALL");

		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_QueryName1);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_QueryCon1);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_QueryValue1);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		Hashtable_Tmp1.put(new Integer(i_Count++), (Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");		//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	

		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[3],ST_QueryName2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[4],ST_QueryCon2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[5],ST_QueryValue2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		Hashtable_Tmp1.put(new Integer(i_Count++), (Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");		//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	

		ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
		ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
		ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
		ClientTranslate_Translate.setServletFileName(ST_StrServlet);
		ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
		ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
		ClientTranslate_Translate.TranslateData();
		i_ErrorNo=ClientTranslate_Translate.getErrorNo();
		if (i_ErrorNo!=0){
out.println(i_ErrorNo);
%>
	<script language="javascript">
		alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
		turnto("0401.jsp");
	</script>				
<%
			return;
		}
	}
%>

<%
  String ST_Transite=new String("");
  String ST_Sitename=new String("");
  String ST_Trandate = "2001-05-01";

  
if ("POST".equals(request.getMethod())){
  if (St_ReviewPage.equals("0401.jsp")){
  ST_Transite = (String)request.getParameter("transite");
  if (ST_Transite==null) ST_Transite = "";
  ST_Trandate = (String)request.getParameter("trandate");
  if (ST_Trandate==null) ST_Trandate = "";


	ST_DtdElementName="servletheadtrade";
	ST_ArrayHead	= ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
	if (ST_ArrayHead.length>0) ST_Sitename=ST_ArrayHead[0][0];

  Vector_temp=new Vector();
	Vector_temp.add((String)ST_Transite);
	Vector_temp.add((String)ST_Trandate);
	Vector_temp.add((String)ST_Sitename);
   session.setAttribute("cm.ebms.cmc.overall",Vector_temp);

	ST_DtdElementName="servlettrade";
	ST_ArrayTable=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);

	if (ST_ArrayTable!=null && ST_ArrayTable.length>0 && ST_ArrayTable[0].length>=6) {
		// 保存库存数量
		Vector Vector_Save = new Vector();	
		for (int k=0; k<ST_ArrayTable.length; k++) {
			Vector_Save.add(ST_ArrayTable[k][3]);
		}
		session.setAttribute("cm.ebms.cmc.stocksave01", Vector_Save);

		// 去掉库存数量
		String[][] ST_ArrayTable_02 = new String[ST_ArrayTable.length][ST_ArrayTable[0].length -1];
		for (int k=0; k<ST_ArrayTable.length; k++) {
			ST_ArrayTable_02[k][0] = ST_ArrayTable[k][0];
			ST_ArrayTable_02[k][1] = ST_ArrayTable[k][1];
			ST_ArrayTable_02[k][2] = ST_ArrayTable[k][2];
			ST_ArrayTable_02[k][3] = ST_ArrayTable[k][4];
			ST_ArrayTable_02[k][4] = ST_ArrayTable[k][5];
		}
		ST_ArrayTable = ST_ArrayTable_02;
	}

	Hashtable Hashtable_table = InvertFun.ArrayToHash(ST_ArrayTable);
	session.setAttribute("cm.ebms.cmc.printdetail", Hashtable_table);
   }
}
%>

<%
   Vector Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
   i=0;
	 int i_Head_Value_Length=3;//i_Head_Value_Length的初试化数值要各个人自己设定
   if (Vector_overall==null){
   		Vector_overall=new Vector();
   		for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");//确保不空,页面调用Vector的数据不会错!
   		}   

 i=0;
 ST_Transite	=(String)Vector_overall.elementAt(i++);
 ST_Trandate	=(String)Vector_overall.elementAt(i++);
 ST_Sitename	=(String)Vector_overall.elementAt(i++);
 i=0;
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">
<form name="form1" method="post" action="">

<table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr align="center" valign="middle"> 
		<td class="pt11blue"  height=40>盘 点 表</td>
	</tr>
</table>

<table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099" align="center">
	  <tr>
		<td height="30" width="250" class="pt11"  bgcolor="#FFFFFF" ><%="营业点编号："+ST_Transite%></td>
		<td height="30" width="250" class="pt11"  bgcolor="#FFFFFF" ><%="打印时间："+ ST_Trandate%></td>
	  </tr>
	  <tr>
		<td height="30" width="520" colspan=2 class="pt11"  bgcolor="#FFFFFF" ><%="营业点名称："+ST_Sitename%></td>
	  </tr>
 </table>
 <br>

<%
   Vector Vector_Update=(Vector)session.getAttribute("cm.ebms.cmc.UpdateOldValue");//存放待修改记录的数据
	 int i_Input_Value_Length=6;
	 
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
	 if (St_ReviewPage.equals("0401.jsp") ) {
		   Hashtable Hashtable_01 = (Hashtable)session.getAttribute("cm.ebms.cmc.printdetail");
    		ST_ArrayTable = InvertFun.HashToArray(Hashtable_01);
		   SplitDisplay_Tmp1.setHashtable(ST_ArrayTable);

//			for (int ii=0; ii<ST_ArrayTable.length; ii++)
//				for(int jj=0; jj<ST_ArrayTable[ii].length; jj++)
//					out.println("   ST_ArrayTable["+ii+"]["+jj+"]="+ST_ArrayTable[ii][jj]);
	 }

		   Vector_temp = new Vector();
		   Vector_temp.add("品类码");
			Vector_temp.add("商品名称");
			Vector_temp.add("单位");
//		   Vector_temp.add("数量");
			Vector_temp.add("实际数量");
			Vector_temp.add("备注");

		   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
		   Vector_LinkFileName.add("");//空时就不需要加入明细
		   Vector_LinkFileName.add("");
		   Vector_LinkFileName.add("");
//		   Vector_LinkFileName.add("");
		   Vector_LinkFileName.add("");
		   Vector_LinkFileName.add("");

		   Vector Vector_Position=new Vector();
		   Vector_Position.add(new Integer(3));
		   Vector_Position.add(new Integer(4));
		   SplitDisplay_Tmp1.setInputButton(Vector_Position);

		   //以下display的显示做准备
		   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
		   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
		   SplitDisplay_Tmp1.setRowPerPage(500);
		   SplitDisplay_Tmp1.setShowButton(-1);
		   SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
		   SplitDisplay_Tmp1.setTextFocusNo(1);
		   //以上display的显示做准备
   
		   SplitDisplay_Tmp1.Display();
//		   SplitDisplay_Tmp1.getTextFocusNo();
}
%>

<br>
<table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr>
	   <td  align="center">
			<input type="button" name="b_submit" value="提交(F2)" OnFocus=clickbutton(this) OnClick=submitform("0403.jsp") class="pt11">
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