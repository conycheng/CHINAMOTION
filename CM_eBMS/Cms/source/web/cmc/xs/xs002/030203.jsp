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
 	String[] ST_StrInXMLFiledDatas=
 																{ 									//上传的数据的DTD文档格式
																"maintain_sn",	    //商品养护单号
																"paymoney",
																"moneytype",
																"paytype"
									   						};

	String ST_StrServlet			 = new String("cms/Xs_002_030203");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_030203.dtd");//上传数据的远程DTD文件名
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

	if (St_ReviewPage.equals("030202.jsp")){

		Vector_Tmp1 = new Vector();
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());

		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());

		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());

		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表

		Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		String[][] ST_ArrayValues=(String[][])session.getAttribute("ST");

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_ArrayValues[0][0]);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],charType.UnicodeToGB((String)request.getParameter("repair_fee")));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],charType.UnicodeToGB((String)request.getParameter("currency")));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[3],charType.UnicodeToGB((String)request.getParameter("pay_type")));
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

		if (i_ErrorNo!=0){
		%>
		<script language="javascript">
			alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
			window.location.href="030202.jsp";
		</script>
		<%
			return;
			}
		%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>


<script languge="javascript">

function href1()

{

	window.location.href="0301.jsp"

}

function href2()

{

	alert('成功打印!')

}

function submit1()

{

	alert('成功提交!')

	window.location.href="0301.jsp"

}

</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
    <td class="pt11blue">
      <p>&nbsp;</p>
      <p class="pt11blue" align="center">商品销售售后管理</p>
      <p class="pt11blue" align="center">维修养护登记_取货</p>
      <form method="post" action="" name="form1">
        <div align="center">
          <table width="480" border="0" cellspacing="0" cellpadding="0" class="pt9">
            <tr>
              <td align="center" valign="middle">
                <div align="center">
                  <table width="480" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td height="41" class="pt9">
                        <div align="center">维修养护单号:</div>
                      </td>
                      <td height="41" class="pt9" valign="middle" align="center"><%=ST_ArrayValues[0][0]%>
                        <div align="center"></div>
                      </td>
                      <td width="130" class="pt9" height="41" valign="middle" align="center">
                        <div align="center">商品序列号:</div>
                      </td>
                      <td width="130" class="pt9" height="41" valign="middle" align="center"><%=ST_ArrayValues[0][1]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td height="39" class="pt9">
                        <div align="center">商品名称:</div>
                      </td>
                      <td height="39" class="pt9" colspan="3" valign="middle" align="center">
                        <%=ST_ArrayValues[0][2]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="130" class="pt9" height="39">
                        <div align="center">故障原因:</div>
                      </td>
                      <td colspan="3" class="pt9" height="39" valign="middle" align="center"><%=ST_ArrayValues[0][3]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="130" class="pt9" height="39">
                        <div align="center">维修估算：</div>
                      </td>
                      <td colspan="3" class="pt9" height="39" valign="middle" align="center"><%=ST_ArrayValues[0][4]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="130" class="pt9" height="41">
                        <div align="center">维修类型:</div>
                      </td>
                      <td width="119" class="pt9" height="41" valign="middle" align="center"><%=ST_ArrayValues[0][5]%>
                        <div align="center"></div>
                      </td>
                      <td width="130" class="pt9" height="41" valign="middle" align="center">
                        <div align="center">维修状态:</div>
                      </td>
                      <td width="130" class="pt9" height="41" valign="middle" align="center"><%=ST_ArrayValues[0][6]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td class="pt9" height="39">
                        <div align="center">客户名称:</div>
                      </td>
                      <td class="pt9" colspan="3" height="39" valign="middle" align="center">
                        <%=ST_ArrayValues[0][7]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                  </table>
                  <p>
                    <input type="button" name="b_print" value="打印（Alt+P）" onClick="href2()" onfocus= clickbutton(this) >
                    <input type="button" name="b_back" value="返回(Alt+R)" onClick=href("0302.jsp") onfocus= clickbutton(this) >
                  </p>
                </div>
              </td>
            </tr>
          </table>
        </div>
        <p>&nbsp;</p>
      </form>
    </td>
    <td class="pt11blue">&nbsp;</td>
  </tr>
</table>

</body>

</html>

<%

	}

	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);

	SystemOprate_Tmp1.ResetSystemParameter();

%>
