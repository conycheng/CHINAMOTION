<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		周浩靓
Updated：		
Date：			2001-03-28
-->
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


<script language="javascript">
 function clickthis(str1){
	document.form1.action=str1;
	document.form1.submit();
}

</script>

<%

String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
									    };

String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"errorno",
											"ID",//入库单、调拨单、退厂单 中任意一种单据的表单编号 来查序列号商品
											"",//表单类型（入库/调拨等） 
											"",//交易点名称
											"MODEL_CODE",//品类码
											"",//名称
											"",//单品数量
											""//商品类型 
										};

	String ST_DtdElementName="servletheadtrade";
	String[][] ST_ArrayHead=new String[1][1];
	Vector Vector_temp;
  String stor_rec_no=new String("");
  String stor_rec_time=new String("");
  String stoc_no=new String("");
  String stor_id=new String("");
  String dhsj=new String("");
  String supply_id=new String("");
  String stor_rec_mark=new String("");
  String ST_StrServlet	 = new String("cms/Ck_060402");//远程SERVLET名称
  String ST_StrServerDTDName = new String("cms/dtd/in_ck060402_01.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
  int i=0,j=0;

	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();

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
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
		Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
		//以上代码请大家照抄
	  String  ST_QueryName=new String("SNO");
	  String  ST_QueryCon=new String("=");
	  String  ST_QueryValue=request.getParameter("SNO");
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
		alert("<%=charType.UnicodeToGB(ClientTranslate_Translate.getErrorMsg())%>");
		document.location="0401.jsp";
	</script>
<%
		return;
		}
	}

%>


<%
if ("POST".equals(request.getMethod())){
  if (St_ReviewPage.equals("0401.jsp")){
  ST_DtdElementName="servletheadtrade";
  ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
  int len1=ClientTranslate_Translate.getRowCounts(ST_DtdElementName);
  int len2=ClientTranslate_Translate.getMaxColCounts(ST_DtdElementName);		
  for (i=0;i<len1;i++){
	j=0;
  stor_rec_no=(String)(ST_ArrayHead[i][j++]);
}
      Vector_temp=new Vector();
      Vector_temp.add((String)stor_rec_no);
      session.setAttribute("cm.ebms.cmc.overall",Vector_temp);
   }
}
%>
<%
   Vector Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
   i=0;
	 int i_Head_Value_Length=1;//i_Head_Value_Length的初试化数值要各个人自己设定
   if (Vector_overall==null){
   		Vector_overall=new Vector();
   		for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");//确保不空,页面调用Vector的数据不会错!
   		}   
   i=0;
%>



<script language="javascript" src="/cms/js/quickey.js"></script> <script language="javascript" src="/cms/js/enter.js"></script><script language="javascript" src="/cms/js/CheckAll.js"></script>
 
<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" class="bgpicture"  marginwidth="0" marginheight="0">


<tr align="center" valign="middle"> 
  <td> 
    <p align="center"><b class="pt11"><font color="#6699FF">序列号商品修改</font></b></p>
    <p align="center"><b class="pt11"><font color="#6699FF">入库单编号：<%=charType.UnicodeToGB((String)Vector_overall.elementAt(i))%></font></b></p>
        
      <%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   

	if ("POST".equals(request.getMethod())){
	   if (St_ReviewPage.equals("0401.jsp")){
			ST_DtdElementName="servlettrade";
			ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
			SplitDisplay_Tmp1.setHashtable(ST_ArrayHead);


//////

  int len1=ClientTranslate_Translate.getRowCounts(ST_DtdElementName);
  int len2=ClientTranslate_Translate.getMaxColCounts(ST_DtdElementName);		
  String xlh=new String("");
  String sl=new String("");
  String mc=new String("");

  for (i=0;i<len1;i++){
	j=0;
  xlh=(String)(ST_ArrayHead[i][j++]);
  sl=(String)(ST_ArrayHead[i][j++]);
  mc=(String)(ST_ArrayHead[i][j++]);

%>

<SCRIPT LANGUAGE="JavaScript">
<!--
function check<%=i%>newxlh() {
if ((document.form<%=i%>.newxlh.value=='')) {
alert("请填写完整后再查询，谢谢！");
return false;
}
else
return true;
}
//-->
</SCRIPT>

<form name="form<%=i%>" method="post" action="0402submit.jsp" onSubmit="return check<%=i%>newxlh()">
  <table border=1 cellspacing=1 cellpadding=1 align='center' >
    <tr> 
      <td>名称</td>
      <td>序列号</td>
      <td>修改序列号</td>
      <td>提交</td>
    </tr>
    <tr> 
  
<%
      out.println("<td>"+mc+"</td>");
      out.println("<td>"+xlh+"</td>");
      out.println("<input type='hidden' name=\"oldxlh\" value='"+xlh+"'>");
//      out.println("<td><input CM_EBMS_CMC_Check=\"notnull\" CM_EBMS_CMC_Title=\"修改序列号\" onfocus=\"next(this)\" type='text' name=\"newxlh\" value='"+xlh+"'></td>");
      out.println("<td><input onfocus=\"next(this)\" type='text' name=\"newxlh\" value='"+xlh+"'></td>");
      out.println("<td><input  type='Submit' name='Submit' value='提交'></td>");
%>
    </tr>
  </table>
</form>
<%
}
////////


			}
		}
%>
<TABLE  align='center' >
<TR>
	<TD><input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onclick=parenthref("indexout.jsp") class="pt11">
</TD>
</TR>
</TABLE>
      

</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
