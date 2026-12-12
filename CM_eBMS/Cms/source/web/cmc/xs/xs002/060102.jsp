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

<%
	//no cache cotroll  inc page
    response.setHeader("Pragma", "No-cache");
    response.setHeader("Cache-Control", "no-cache");
    response.setDateHeader("Expires", 0);
%>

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
 	String[] ST_StrInXMLFiledDatas=
 											{ 							//上传的数据的DTD文档格式
											"bak_mac_sn"		,//备机编号
											"lend_type"			,//借出类型
											"explain"				,//借出原因
											"out_date"			,//借用日期
											"back_date"			,//归还期
											"deposit"				,//押金
											"debit_man"			,//借用人
											"agree_man"			//批借人
											};

 	String[] ST_StrOutXMLFiledDatas=
 											{								//下传的数据的DTD文档格式
											"result",				//客户登记结果
										  };

	String ST_StrServlet			 = new String("cms/Xs_002_060102");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_060102.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;

	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1,i,i_Length;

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

	if	(St_ReviewPage.equals("060101.jsp")) {

			Vector_Tmp1 = new Vector();

			XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

			XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

			XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

			Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
			Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

			i=0;

			i_Length=10;

			String[] ST_ResultValue=new String[i_Length];

			ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("bak_mac_sn"));
			ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("lend_type"));
			ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("explain"));
			ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("out_date"));
			ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("back_date"));
			ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("deposit"));
      ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("debit_man"));
			ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("agree_man"));

			//再添加一条记录到HASH表
			i=0;

			Vector_Tmp1=new Vector();//Vector_Tmp1复位
			XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i],ST_ResultValue[i++]);

			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
			XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i],ST_ResultValue[i++]);

			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
			XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i],ST_ResultValue[i++]);

			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
			XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i],ST_ResultValue[i++]);

			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
			XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i],ST_ResultValue[i++]);

			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
			XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i],ST_ResultValue[i++]);

			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
			XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i],ST_ResultValue[i++]);

			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
			XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i],ST_ResultValue[i++]);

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
			window.location.href="060101.jsp";
		</script>
	<%
		return;
		}
	}
		i=0;

		String[][] ST_ArrayValue1=ClientTranslate_Translate.getElementRowColString("servlettrade");
	%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script languge="javascript">
function href_back()
{
	window.location.href="0601.jsp"
}

</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script languge="javascript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="top">
      <p>&nbsp;</p>
      <p>商品销售售后管理</p>
      <p>备机借用登记表增加</p>
      <form method="post" action="" name="form1">
        <table width="480" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr>
            <td align="center" valign="middle">
              <div align="center">
                <table width="480" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
                  <tr bgcolor="#FFFFFF">
                    <td width="132" height="37" align="right" class="pt9">商品序列号:</td>
                    <td width="132" height="37" align="left" class="pt9">&nbsp;</td>
                    <td width="132" align="right" class="pt9" height="37">借出类型:</td>
                    <td width="132" class="pt9" height="37">&nbsp;</td>
                  </tr>
                  <tr bgcolor="#FFFFFF">
                    <td width="132" height="35" align="right" class="pt9">原因:</td>
                    <td width="132" height="35" align="left" class="pt9">&nbsp;</td>
                    <td width="132" align="right" class="pt9" height="35">&nbsp;</td>
                    <td width="132" class="pt9" height="35">&nbsp;</td>
                  </tr>
                  <tr bgcolor="#FFFFFF">
                    <td align="right" class="pt9" height="35">押金:</td>
                    <td colspan="3" class="pt9" height="35">&nbsp;</td>
                  </tr>
                  <tr bgcolor="#FFFFFF">
                    <td width="132" align="right" class="pt9" height="32">借用日期:</td>
                    <td width="132" class="pt9" height="32">&nbsp;</td>
                    <td width="132" align="right" class="pt9" height="32">归还期:</td>
                    <td width="132" class="pt9" height="32">&nbsp;</td>
                  </tr>
                  <tr bgcolor="#FFFFFF">
                    <td width="132" align="right" class="pt9" height="33">借用人:</td>
                    <td width="132" align="left" class="pt9" height="33">&nbsp;</td>
                    <td width="132" align="right" class="pt9" height="33">批借人:</td>
                    <td width="132" class="pt9" height="33">&nbsp;</td>
                  </tr>
                </table>
                <p>
                  <!--<input type="button" name="b_print" value="打印（Alt+P）" onClick="submit1()" onfocus= clickbutton(this) >-->
                  <input type="button" name="b_back" value="返回(Alt+R)" onClick=href("0601.jsp") onfocus= clickbutton(this) >
                </p>
              </div>
            </td>
          </tr>
        </table>
        <br>
        <p>&nbsp; </p>
      </form>
    </td>
  </tr>
</table>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>