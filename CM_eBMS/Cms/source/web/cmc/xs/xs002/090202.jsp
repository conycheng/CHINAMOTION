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

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script languge="javascript">
function href_parent()
{
	////history.back();
	window.location.href="090201.jsp"
}

function submit_choose(){
  var num=0
  for(var i=0;i<form1.elements.length;i++){
    if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")){
      num+=1
    }
  }
  if(num!=1 ){
    alert("您必须选择一个进行操作!");
  }
  else {
    submitform("090203.jsp");
  }
}
</script>

</script>

<%
	String[] ST_StrInXMLFiledDatas={ 				//上传的数据的DTD文档格式
					"query_name",										//查询条件
					"query_condi",									//查询条件操作符
					"query_value"										//查询条件值
					};

 	String[] ST_StrOutXMLFiledDatas={ 			//上传的数据的DTD文档格式
					"CustID",												//客户编号
					"ID",														//投诉单号
					"Address",											//客户地址
					"Productid",										//投诉商品
					"Person",												//投诉人员
					"Type",													//商品规格
					"Reason",												//投诉细目
					"Handler",											//处理人员
					"Flag",													//处理标志
					"Remark",												//处理细目
					"AppealDate",										//投诉日期；
					"DealDate",											//处理日期；
					"CustName",											//客户姓名；
					"DeptName"											//投诉名称
					};

	String ST_StrServlet 				= new String("Xs_002_090202");//远程SERVLET名称
	String ST_StrServerDTDName 	= new String("dtd/in_xs002_090202.dtd");//上传数据的远程DTD文件名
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

	if (St_ReviewPage.equals("090201.jsp"))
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
		Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

		//再添加一条记录到HASH表
		i=0;

		Vector_Tmp1=new Vector();//Vector_Tmp1复位

		String  ST_Temp2=charType.UnicodeToGB((String)request.getParameter("query_name"));
		if (ST_Temp2==null) ST_Temp2="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		String  ST_Temp3=charType.UnicodeToGB((String)request.getParameter("query_condi"));
		if (ST_Temp3==null) ST_Temp3="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp3);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		String  ST_Temp4=charType.UnicodeToGB((String)request.getParameter("query_value"));
		if (ST_Temp4==null) ST_Temp4="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp4);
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
		window.location.href="090201.jsp";
	</script>
<%
		return;
		}
	}
%>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">

<script language="JavaScript">
if (document.all)
		document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt9" valign="top">
      <p>&nbsp;</p>
      <p class="pt11blue">商品销售售后管理</p>
      <p class="pt11blue">客户投诉处理</p>
      <form method="post" action="" name="form1">

        <p>&nbsp;</p>
        <table width="480" border="0" cellspacing="1" cellpadding="1" align="center">
          <tr>
            <td align="center" valign="middle">
              <%
  						SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
							SplitDisplay_Tmp1.ClearSession();
							SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

			  			String[][] ST_ArrayValues=ClientTranslate_Translate.getElementRowColString("servlettrade");

							String[][] ST_ArrayValues_temp = new String[ST_ArrayValues.length][6];

							int i_temp;

							for (i_temp=0;i_temp<ST_ArrayValues.length;i_temp++)
							{
									ST_ArrayValues_temp[i_temp][0]=ST_ArrayValues[i_temp][1];
									ST_ArrayValues_temp[i_temp][1]=ST_ArrayValues[i_temp][12];
									ST_ArrayValues_temp[i_temp][2]=ST_ArrayValues[i_temp][2];
									ST_ArrayValues_temp[i_temp][3]=ST_ArrayValues[i_temp][3];
									ST_ArrayValues_temp[i_temp][4]=ST_ArrayValues[i_temp][6];
									ST_ArrayValues_temp[i_temp][5]=ST_ArrayValues[i_temp][8];
							}

							Vector Vector_temp = new Vector();

							Vector_temp.add("投诉单编号");
							Vector_temp.add("客户姓名");
							Vector_temp.add("客户联系地址");
							Vector_temp.add("商品品牌");
							Vector_temp.add("客户投诉细目");
							Vector_temp.add("处理标志");

							Vector Vector_LinkFileName = new Vector();						//一定要与Vector_temp的长度一样
							Vector_LinkFileName.add("");													//空时就不需要加入明细
							Vector_LinkFileName.add("");
							Vector_LinkFileName.add("");
							Vector_LinkFileName.add("");
							Vector_LinkFileName.add("");													//空时就不需要加入明细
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

              <div align="center"><br>
              </div>
              <table width="480" border="0" cellspacing="0" cellpadding="1">
                <tr>
                  <td align="center" valign="middle">
                    <div align="center">
                      <p>&nbsp; </p>
                      <p>
                        <input type="button" name="b_submit" value="确认提交(F2)" onClick="submit_choose()" onfocus= clickbutton(this) >
                        <input type="button" name="b_back" value="确认返回(Alt+R)" onClick="href_parent()"  onfocus= clickbutton(this) >
                        <input type='hidden' name='Hidden_Check' value=''>
                        <input type='hidden' name='Hidden_Button' value=''>
                        <input type='hidden' name='Hidden_Select_Name' value=''>
                      </p>
                    </div>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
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