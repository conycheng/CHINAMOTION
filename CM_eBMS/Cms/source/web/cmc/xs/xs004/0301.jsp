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
			javax.servlet.*,
			javax.servlet.http.*,
			client.cm.ebms.cmc.share.ClientTranslate,
			client.cm.ebms.cmc.share.XmlStrRepl,
			client.cm.ebms.cmc.share.charType
			"
%>
</head>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>

<script languge="javascript">
	function href_exit()
	{
		////history.back();
		window.location.href="index.jsp"
	}

	function submit_print()
	{
   alert("打印成功!")
	}

</script>

<%
	String[] ST_StrInXMLFiledDatas={
				"goods_price_set_site"																//商品询价登记地点
				};

 	String[] ST_StrOutXMLFiledDatas={
        "goods_model_desc",																		//商品的品类描述
        "goods_set_time",																			//商品的询价登记有效时间
        "goods_set_price",																		//商品询价实际价格
        "goods_high_price",																		//商品询价最高价格
        "goods_low_price",																		//商品询价最低价格
        "goods_set_site",																		//商品询价询问地点
        "goods_set_memo"																			//商品询价备注
        };

	String ST_StrServlet			 = new String("Xs_004_0301");						//远程SERVLET名称,功能为查询商品的品类描述，商品序列号以及商品的销售单价
	String ST_StrServerDTDName = new String("dtd/in_xs004_0301.dtd");	//定义JSP上传数据的远程IN_DTD文件名
	String ST_ReviewPage;																									//定义上一级页面的名称，以便错误返回

	Integer IN_Count=new Integer(0);																			//定义？
	int i_ErrorNo=-1,i_count;																							//定义？
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
  charType charType_charType1=new charType();

	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);

	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	ST_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写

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
	i_count=0;

	if (ST_ReviewPage.equals(XiTong_Value.getPageName()))
		{

		Vector_Tmp1		= new Vector();
		String ST_Goods_Price_Set_Site	= (String)("001");
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_Goods_Price_Set_Site);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);

		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

		ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
		ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
		ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
		ClientTranslate_Translate.setServletFileName(ST_StrServlet);
		ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
		ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
		System.out.println("==========================1===================================");
		ClientTranslate_Translate.TranslateData();

		i_ErrorNo=ClientTranslate_Translate.getErrorNo();
		System.out.println("===========================2==================================");
		//系统调用判断，如果错误返回上级页面
		if (i_ErrorNo!=0)
		{
		%>
		<script language="javascript">
			alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
			window.location.href="index.jsp";
		</script>
		<%
			return;
		}
System.out.println("===========================3==================================");
	}
	%>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

  <form method="post" action="" name="form1">
  <table width="530" name="table1" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center">
      <td align="center">
        <p><font color="#0033ff"><b>询价登记表<font face="宋体">查询</font></b></font></p>
        <table width="520" border="0" cellspacing="1" cellpadding="1" name="table3" bgcolor="#003399" height="52">
          <tr bgcolor="#FFFFFF" align="center">
            <td class="pt9" width="149" height="26">商品名称</td>
            <td class="pt9" width="65" height="26">登记有效期</td>
            <td class="pt9" width="52" height="26">实际价位</td>
            <td class="pt9" width="59" height="26">最高价位</td>
            <td class="pt9" width="52" height="26">最低价位</td>
            <td class="pt9" width="64" height="26">登记地点</td>
            <td class="pt9" width="57" height="26">备    注</td>
          </tr>
          <%
          int i_temp;

					String[][] ST_ArrayValues=ClientTranslate_Translate.getElementRowColString("servlettrade");

					for (i_temp=0;i_temp<ST_ArrayValues.length;i_temp++)
					{
					%>
          <tr bgcolor="#FFFFFF" align="center">
            <td width="149" height="27"><%=ST_ArrayValues[0][0]%></td>
            <td width="65" height="27"><%=ST_ArrayValues[0][1]%></td>
            <td width="52" height="27"><%=ST_ArrayValues[0][2]%></td>
            <td width="59" height="27"><%=ST_ArrayValues[0][3]%></td>
            <td width="52" height="27"><%=ST_ArrayValues[0][4]%></td>
            <td width="64" height="27"><%=ST_ArrayValues[0][5]%></td>
            <td width="57" height="27"><%=ST_ArrayValues[0][6]%></td>
          </tr>
          <%
          }
          %>
        </table>
        <p>
          <input type="button" name="b_print" value="打印(Alt+F5)" Onclick="submit_print()">
          <input type="button" name="b_back" value="返回(F10)" onClick=href("index.jsp")>
        </p>
        <p>&nbsp; </p>
        </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>