<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!--
Function：
Designed：	深圳润迅信息技术有限公司eBMS项目组
Descript：
Parameter：
Author：		陈玮
Updated：
Date：			2001-03-20
-->

<html>
<head>
<%@ page contentType="text/html;charset=gb2312" import ="client.cm.ebms.cmc.share.*"%>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
<%@
page	import="
			java.io.*,
			java.util.*,
			javax.servlet.*,
			javax.servlet.http.*,
			client.cm.ebms.cmc.share.ClientTranslate,
			client.cm.ebms.cmc.share.XmlStrRepl,
			client.cm.ebms.cmc.share.charType
			"
%>

<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

</head>

<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"bar_code",				//备机商品编号
											"bac_manger"			//备机商品管理人员
											};

 	String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"result"			 		//备机登记标志
											};

	String ST_StrServlet			 = new String("cms/Xs_002_080103");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_080103.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1,i;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
%>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写

	if (St_ReviewPage.equals("080102.jsp"))

	{
		Vector_Tmp1 = new Vector();
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
		Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
		//再添加一条记录到HASH表
		i=0;
		Vector_Tmp1=new Vector();//Vector_Tmp1复位

		String[] ST_string_session = (String[])session.getAttribute("cm.ebms.cmc.InfoData");

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],(String)ST_string_session[0]);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],charType.UnicodeToGB((String)request.getParameter("manager")));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

		ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
		ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
		ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
		ClientTranslate_Translate.setServletFileName(ST_StrServlet);
		ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
		ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
		ClientTranslate_Translate.TranslateData();

		i_ErrorNo=ClientTranslate_Translate.getErrorNo();

		if (i_ErrorNo!=0)
		{
		%>
		<script language="javascript">
			alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
			window.location.href="080101.jsp";
		</script>
		<%
			return;
		}
		String[][] ST_ArrayValue1=ClientTranslate_Translate.getElementRowColString("servlettrade");
		%>

		<script language="javascript" src="/cms/js/quickey.js"></script>
		<script language="javascript" src="/cms/js/enter.js"></script>
		<script language="javascript" src="/cms/js/buttonshare.js"></script>
		<script language="javascript" src="/cms/js/CheckAll.js"></script>

		<script languge="javascript">
		function href_print()
		{
			form1.action="080103print.jsp";

			form1.submit();
		}

		function href_print()
		{
			window.location.href="0801.jsp"
		}
		</script>

		<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">

		<script language="JavaScript">
		if (document.all)
		document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
		</script>


<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
		    <td class="pt11blue" valign="top">

      <p>&nbsp;</p>
      <p align="center">商品销售售后管理</p>
      <p align="center"><span class="pt11blue">备机管理登记表--增加</span><br>
      </p>
      <form method="post" action="" name="form1">
        <div align="center"><br>
          <table width="480" border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF" align="center">
            <tr>
              <td align="center" valign="middle">
                <div align="center">
                  <p>&nbsp;</p>
                  <p>&nbsp;</p>
                  <p>
                    <input type="button" name="b_print" value="打印（Alt+P）" onClick="href_print()" >
                    <input type="button" name="b_back" value="返回(Alt+R)" onClick="href_back()">
                  </p>
                </div>
              </td>
            </tr>
          </table>
        </div>
        <p>&nbsp; </p>
		        </form>
		    </td>
		  </tr>
		</table>
		</body>

<%
	}
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>

</html>