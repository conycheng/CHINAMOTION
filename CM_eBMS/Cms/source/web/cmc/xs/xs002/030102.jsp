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

<%@ page contentType="text/html;charset=gb2312" import ="client.cm.ebms.cmc.share.*"%>  <html>

<%
%>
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

<%
 	String[] ST_StrInXMLFiledDatas={ 				//上传的数据的DTD文档格式
											"bar_code",
											"maintain_explain",
											"maintain_fee",
											"maintain_model",
											"custorm_id"
									  };

	String[] ST_OutXMLFiledDatas={					//返回的DTD文档格式
											"maintain_sn",
											"model_name",
											"maintain_explain",
											"maintain_fee",
											"maintain_model",
											"maintain_status",
											"custorm_name",
											"remark"
											};

	String ST_StrServlet			 = new String("cms/Xs_002_030102");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_030102.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1 ,i =0;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Vector Vector_Tmp2=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
	XmlDtdAttObj XmlDtdAttObj_Temp2=new XmlDtdAttObj();
%>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();				//上一个页面名，全部小写

	i=0;

	Vector_Tmp2 = new Vector();

	XmlDtdAttObj_Temp2=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
	Vector_Tmp2.add((Object)XmlDtdAttObj_Temp2);

	XmlDtdAttObj_Temp2=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
	Vector_Tmp2.add((Object)XmlDtdAttObj_Temp2);

	XmlDtdAttObj_Temp2=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
	Vector_Tmp2.add((Object)XmlDtdAttObj_Temp2);

	Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp2);	//加到HASH表
	Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

	String[] 	ST_Values_exage = new String[5];

	if (St_ReviewPage.equals("030101.jsp"))
	{

		Vector_Tmp1=new Vector();//Vector_Tmp1复位

		ST_Values_exage[0] = charType.UnicodeToGB((String)request.getParameter("goods_id"));
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],charType.UnicodeToGB((String)request.getParameter("goods_id")));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		ST_Values_exage[1] = charType.UnicodeToGB((String)request.getParameter("reason"));
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],charType.UnicodeToGB((String)request.getParameter("reason")));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		ST_Values_exage[2] = charType.UnicodeToGB((String)request.getParameter("compute"));
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],charType.UnicodeToGB((String)request.getParameter("compute")));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		ST_Values_exage[3] = charType.UnicodeToGB((String)request.getParameter("service_type"));
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],charType.UnicodeToGB((String)request.getParameter("service_type")));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		ST_Values_exage[4] = charType.UnicodeToGB((String)request.getParameter("cust_id"));
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],charType.UnicodeToGB((String)request.getParameter("cust_id")));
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
			window.location.href="030101.jsp";
		</script>
		<%
		return;
		}
	}

	String[][] ST_ArrayValue_disp = ClientTranslate_Translate.getElementRowColString("servlettrade");

	session.setAttribute("cm.ebms.cmc.InfoData",ST_Values_exage);

%>

<head>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script language="javascript">
function href_back()
{
	window.location.href="030101.jsp"
}

function href_submit()
{
	document.form1.action="030103.jsp";
  document.form1.submit();
}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<form name="form1" method="post" action="" enctype="multipart/form-data">
  <table width="500" name="table1" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center">
      <td align="center">
        <p class="pt11blue">&nbsp;</p>
        <p class="pt11blue" align="center">商品销售售后管理</p>
        <p class="pt11blue" align="center"><span class="pt11blue">维修养护单管理</span></p>
        <p align="center"><span class="pt11blue">维修养护单登记</span></p>
        <div align="center">
          <table width="500" border="0" cellspacing="1" cellpadding="1" name="table3" bgcolor="#003399">
            <tr bgcolor="#FFFFFF" align="center" valign="middle">
              <td class="pt9" width="59" height="40">
                <div align="center">养护单号</div>
              </td>
              <td class="pt9" width="80" height="40">
                <div align="center">商品名称</div>
              </td>
              <td class="pt9" width="196" height="40">
                <div align="center">故障原因</div>
              </td>
              <td class="pt9" width="54" height="40">
                <div align="center">维修金额</div>
              </td>
              <td class="pt9" width="63" height="40">
                <div align="center">客户名称</div>
              </td>
            </tr>
            <tr bgcolor="#FFFFFF" align="center" valign="middle">
              <td width="59" height="41"><%=ST_ArrayValue_disp[0][0]%>
                <div align="center"></div>
              </td>
              <td width="80" height="41"><%=ST_ArrayValue_disp[0][1]%>
                <div align="center"></div>
              </td>
              <td width="196" height="41"><%=ST_ArrayValue_disp[0][2]%>
                <div align="center"></div>
              </td>
              <td width="54" height="41"><%=ST_ArrayValue_disp[0][3]%>
                <div align="center"></div>
              </td>
              <td width="63" height="41"><%=ST_ArrayValue_disp[0][6]%>
                <div align="center"></div>
              </td>
            </tr>
          </table>
        </div>
        <p><br>
        </p>
        <p><font color="#0000FF"></font></p>
        <p>
          <input type="button" name="b_submit" value="确认(F2)" Onclick="href_submit()" onfocus= clickbutton(this) >
          <input type="button" name="b_back" value="返回(Alt+R)" Onclick="href_back()" onfocus= clickbutton(this) >
        </p>
        <p>&nbsp;</p>
      </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>