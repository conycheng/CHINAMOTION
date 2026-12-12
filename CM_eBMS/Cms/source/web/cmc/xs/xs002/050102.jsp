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
			client.cm.ebms.cmc.share.*
			"
%>

<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

</head>

<%
 	String[] ST_StrInXMLFiledDatas=
 											{ 							//上传的数据的DTD文档格式
											"cust_name",		//姓名
											"cust_sex",			//性别
											"cust_age",			//年龄
											"cust_type",		//客户类别
											"cust_tele",		//电话
											"cust_address",	//地址
											"cust_mark"			//备注
									    };
 	String[] ST_StrOutXMLFiledDatas=
 											{								//下传的数据的DTD文档格式
											"result",				//客户登记结果
										  };

	String ST_StrServlet			 = new String("cms/Xs_002_050102");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_050102.dtd");//上传数据的远程DTD文件名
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

	if	(St_ReviewPage.equals("050101.jsp")) {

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

			ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("cust_name"));
			ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("cust_sex"));
			ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("cust_age"));
			ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("cust_type"));
			ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("cust_tele"));
			ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("cust_adress"));
			ST_ResultValue[i++] = charType.UnicodeToGB((String)request.getParameter("cust_memo"));

			session.setAttribute("cm.ebms.cmc.InfoData",ST_ResultValue);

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
			window.location.href="050101.jsp";
		</script>
	<%
		return;
		}
		i=0;

		String[][] ST_ArrayValue_result=ClientTranslate_Translate.getElementRowColString("servlettrade");
	%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script languge="javascript">
function href_exit()
{
	window.location.href="0501.jsp"
}
function href_print()
{
	alert('成功打印!')
}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="top">
      <p>&nbsp;</p>
      <p class="pt11blue" align="center">商品销售售后管理</p>
      <p align="center"><span class="pt11blue">客户资料管理_资料增加</span></p>
      <form method="post" action="" name="form1">
        <div align="center"><br>
          <table width="480" border="0" cellspacing="0" cellpadding="0">
            <tr align="center">
              <td valign="middle">
                <div align="center">
                  <table border="0" cellspacing="1" cellpadding="1" width="480" bgcolor="#003399">
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="116">
                        <div align="center">客户姓名</div>
                      </td>
                      <td colspan="3">
                        <div align="center"></div>
                        <div align="center"></div>
                        <%=ST_ResultValue[i++]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="116">
                        <div align="center">性别</div>
                      </td>
                      <td width="138"><%=ST_ResultValue[i++]%>
                        <div align="center"></div>
                      </td>
                      <td width="109">
                        <div align="center">年龄</div>
                      </td>
                      <td width="104"><%=ST_ResultValue[i++]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="116">
                        <div align="center">客户类别</div>
                      </td>
                      <td colspan="3"><%=ST_ResultValue[i++]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="116" height="36">
                        <div align="center">电话</div>
                      </td>
                      <td colspan="3" height="36">
                        <div align="center"><%=ST_ResultValue[i++]%></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="116" height="34">
                        <div align="center">地址</div>
                      </td>
                      <td colspan="3" height="34">
                        <div align="center"><%=ST_ResultValue[i++]%></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="116">
                        <div align="center">备注</div>
                      </td>
                      <td colspan="3"><%=ST_ResultValue[i++]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                  </table>
                </div>
              </td>
            </tr>
          </table>
        </div>
        <p align="center">
          <!--<input type="button" name="b_print" value="打印（Alt+P）" onClick="href_print()" >-->
          <input type="button" name="b_exit" value="退出(F12)" onClick="href_exit()" >
        </p>
        </form>
    </td>
  </tr>
</table>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
	}
%>