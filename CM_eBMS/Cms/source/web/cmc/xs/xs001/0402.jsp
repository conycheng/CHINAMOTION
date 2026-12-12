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
page		import="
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
	window.location.href="0401.jsp"
}

function href_choose()
{
  var num=0
  for(var i=0;i<form1.elements.length;i++){
    if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")){
      num+=1
    }
  }
  if(num!=1 ){
    alert("您必须选择一个进行查询交易明细!");
  }
  else {
    submitform("0403.jsp");
  }
}

</script>

<%
 	String[]	ST_InXMLFiledDatas_Sys={ 		//上传的DTD文档格式1
 						"user_name",
 						"password",
 						"system_id",
 						"dianmian_id"
 						};

 	String[]	ST_InXMLFiledDatas={ 				//上传的数据的DTD文档格式
						"query_name",								//查询关键字段
						"query_condi",							//查询逻辑关系
						"query_value"								//查询关键字段值
	};

	String[]	ST_OutXMLFiledDatas={				//返回的DTD文档格式
						"accountid",								//交易单编号
						"accounttime",							//交易时间
						"accountsite",							//交易地点
						"accountuser",							//交易人员
						"accountamount",						//交易金额
						"accountflag",							//交易标志
						"accountmemo"								//交易备注
						};

	String ST_StrServlet	   = new String("cms/Xs_001_0402");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs001_0402.dtd");//上传数据的远程DTD文件名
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

	if (St_ReviewPage.equals("0401.jsp"))
	{
		//添加一条记录到HASH表
		Vector_Tmp1 = new Vector();

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDStoreIdLab(),XiTong_Value.getDTDStoreIdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

			if ((XiTong_Value.getDTDNameValue() == null)||(XiTong_Value.getDTDNameValue().equals("")))
					{
					%>
					<script language="javascript">
						alert("用户用户名为空，请重新登录!!!");
						window.location.href="0101.jsp";
						</script>
					<%
						return;
					}

			if ((XiTong_Value.getDTDStoreIdValue() == null)||(XiTong_Value.getDTDStoreIdValue().equals("")))
			{
			%>
			<script language="javascript">
				alert("用户店面编号为空，请重新登录!!!");
				window.location.href="0101.jsp";
				</script>
			<%
				return;
			}

			if (XiTong_Value.getDTDStoreIdValue().equals("0"))
			{
			%>
			<script language="javascript">
				alert("用户店面编号为0不允许，请重新登录!!!");
				window.location.href="0101.jsp";
				</script>
			<%
				return;
			}


		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
		Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

		//再添加一条记录到HASH表
		i=0;

		Vector_Tmp1=new Vector();//Vector_Tmp1复位

		String  ST_Temp2=charType.UnicodeToGB((String)request.getParameter("querycomm"));
		if (ST_Temp2==null) ST_Temp2="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_InXMLFiledDatas[i++],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		ST_Temp2=charType.UnicodeToGB((String)request.getParameter("querycondi"));
		if (ST_Temp2==null) ST_Temp2="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_InXMLFiledDatas[i++],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		ST_Temp2=charType.UnicodeToGB((String)request.getParameter("querytext"));
		if (ST_Temp2==null) ST_Temp2="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_InXMLFiledDatas[i++],ST_Temp2);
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
			window.location.href="0401.jsp";
		</script>
		<%
		return;
		}

		}
	%>

<body bgcolor="#FFFFFF"  class="bgpicture" topmargin="0" onload="foc()">
<script language="JavaScript">
	if (document.all)
		document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <form method="post" action="" name="form1">
  <tr align="center">
    <td class="pt11blue" valign="middle" height="165">
        <p><font face="宋体" class="pt11blue">营业点商品交易查询</font></p>
        <p>&nbsp;</p>
        <div align="center">
          <table width="520" border="0" cellspacing="1" cellpadding="1" height="34" bgcolor="#003399" bordercolor="#FFFFFF">
            <%
  					SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
						SplitDisplay_Tmp1.ClearSession();
						SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

			  		String[][] ST_ArrayValues1=ClientTranslate_Translate.getElementRowColString("servlettrade");

						Vector Vector_temp = new Vector();

						Vector_temp.add("交易单编号");
						Vector_temp.add("交易时间");
						Vector_temp.add("交易地点");
						Vector_temp.add("交易员");
						Vector_temp.add("交易金额");
						Vector_temp.add("标志");
						Vector_temp.add("交易备注");

						Vector Vector_LinkFileName = new Vector();						//一定要与Vector_temp的长度一样

						Vector_LinkFileName.add("");													//空时就不需要加入明细
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");

						//以下display的显示做准备
						SplitDisplay_Tmp1.setTableHeader(Vector_temp);
						SplitDisplay_Tmp1.setHashtable(ST_ArrayValues1);
						SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
						//SplitDisplay_Tmp1.setShowCheckButton(false);
						SplitDisplay_Tmp1.setShowButton(-1);
						//以上display的显示做准备
						SplitDisplay_Tmp1.Display();
						%>
            <p align="center"><font face="宋体" size="4" class="pt9">
              <input type="button" name="b_preview" value="选择(F9)" Onclick="href_choose()" onfocus= clickbutton(this) >

              <input type="button" name="b_back" value="返回(Alt+R)" onClick="href_parent()" onfocus= clickbutton(this) >
              </font></p>
          </table>
        </div>
        <p align="center">
          <input type='hidden' name='Hidden_Check' value=''>
          <input type='hidden' name='Hidden_Button' value=''>
          <input type='hidden' name='Hidden_Select_Name' value=''>
        </p>
      </td>
  </tr>
	</form>
</table>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>