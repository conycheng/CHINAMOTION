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
 	String[] ST_StrInXMLFiledDatas={ 			//上传的数据的DTD文档格式
					"query_name",									//查询条件
					"query_condi",								//查询条件操作符
					"query_value"									//查询条件值
					};
 	String[] ST_StrOutXMLFiledDatas={ 		//上传的数据的DTD文档格式
					"CustID",											//客户编号
					"ID",													//投诉单号
					"Address",										//客户地址
					"Productid",									//投诉商品
					"Person",											//投诉人员
					"Type",												//商品规格
					"Reason",											//投诉细目
					"Handler",										//处理人员
					"Flag",												//处理标志
					"Remark",											//处理细目
					"AppealDate",									//投诉日期；
					"DealDate",										//处理日期；
					"CustName",										//客户姓名；
					"DeptName"										//投诉部门名称
					};

	String ST_StrServlet = new String("cms/Xs_002_090302");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_090302.dtd");//上传数据的远程DTD文件名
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

	if (St_ReviewPage.equals("090301.jsp"))
		{
		//添加一条记录到HASH表
		Vector_Tmp1 = new Vector();
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
		Vector_XmlDTDElementName.add("clientsystem");		//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

		//再添加一条记录到HASH表
		i=0;
		Vector_Tmp1=new Vector();//Vector_Tmp1复位

		String  ST_Temp2=charType.UnicodeToGB((String)request.getParameter("query_name"));
		if (ST_Temp2==null) ST_Temp2="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		ST_Temp2=charType.UnicodeToGB((String)request.getParameter("query_condi"));
		if (ST_Temp2==null) ST_Temp2="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		ST_Temp2=charType.UnicodeToGB((String)request.getParameter("query_value"));
		if (ST_Temp2==null) ST_Temp2="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");		//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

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
			////history.back();
			window.location.href="090301.jsp";
		</script>
		<%
		return;
		}
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script language="javascript">
function submit_print(){
  var num=0
  for(var i=0;i<form1.elements.length;i++)
    if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall"))
      num+=1;
  if(num!=1 ){
    alert("您只能必须选择一个!");
    return;
  	}
  document.form1.Hidden_Button.value = "delete";
  document.form1.action="090303.jsp";
  document.form1.submit();
	}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<form method="post" action="" name="form1">
  <p>&nbsp;</p>
  <table width="530" name="table1" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center">
      <td align="center">
        <p>&nbsp;</p>
        <p><font color="#0033ff"><b>客户投诉<font face="宋体">查询</font></b></font><br>
          <font color="#0000FF"><span class="pt9"> </span></font></p>
        <p><br>
          <%
  				SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
					SplitDisplay_Tmp1.ClearSession();
					SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

  				String[][] ST_ArrayValues=ClientTranslate_Translate.getElementRowColString("servlettrade");

  				Vector Vector_temp = new Vector();

					String[][] ST_ArrayValues_temp = new String[ST_ArrayValues.length][5];

					int i_temp;

					for (i_temp=0;i_temp<ST_ArrayValues.length;i_temp++)
					{
						ST_ArrayValues_temp[i_temp][0]=ST_ArrayValues[i_temp][12];
						ST_ArrayValues_temp[i_temp][1]=ST_ArrayValues[i_temp][2];
						ST_ArrayValues_temp[i_temp][2]=ST_ArrayValues[i_temp][3];
						ST_ArrayValues_temp[i_temp][3]=ST_ArrayValues[i_temp][6];
						ST_ArrayValues_temp[i_temp][4]=ST_ArrayValues[i_temp][10];
					}

					Vector_temp.add("客户姓名");
					Vector_temp.add("客  户  地  址");
					Vector_temp.add("投诉商品品牌");
					Vector_temp.add("客 户 投 诉 细 目");
					Vector_temp.add("客户投诉日期");

					Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
					Vector_LinkFileName.add("");//空时就不需要加入明细
					Vector_LinkFileName.add("");
					Vector_LinkFileName.add("");
					Vector_LinkFileName.add("");
					Vector_LinkFileName.add("");

					//以下display的显示做准备
					SplitDisplay_Tmp1.setTableHeader(Vector_temp);
					SplitDisplay_Tmp1.setHashtable(ST_ArrayValues_temp);
					SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
					SplitDisplay_Tmp1.setShowButton(-1);
					//以上display的显示做准备
					SplitDisplay_Tmp1.Display();
					SplitDisplay_Tmp1.setHashtable(ST_ArrayValues);				//为下页显示做准备
					%>
        </p>
        <p>&nbsp; </p>
      </td>
    </tr>
  </table>
  <p align="center">
    <!--<input type="button" name="b_print" value="打印(Alt+P)" onClick="submit_print()" onfocus= clickbutton(this) >-->
    <input type="button" name="b_back" value="返回(Alt+R)" onClick=href("090301.jsp") onfocus= clickbutton(this) >
  </p>
  <p>
    <input type='hidden' name='Hidden_Check' value='' tabindex=-1>
    <input type='hidden' name='Hidden_Button' value=''  tabindex=-1>
    <input type='hidden' name='Hidden_Select_Name' value='' tabindex=-1>
  </p>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>
<%
	}
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>