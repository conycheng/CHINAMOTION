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

<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condi",
											"query_value"
									    };

 	String[] ST_StrOutXMLFiledDatas={ //上传的数据的DTD文档格式
											"goods_sn",				//商品编号
											"bak_mac_sn"		,	//1备机编号
											"model_name"		,	//3品类名称
											"bak_man"				,	//5备用人
											"bak_date"			,	//6备用日期
											"state"					,	//7状态
											"if_del"					//是否删除
							    		};

	String ST_StrServlet			 = new String("cms/Xs_002_080302");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_080302.dtd");//上传数据的远程DTD文件名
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
	if (St_ReviewPage.equals("080201.jsp")){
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

		String  ST_Temp2=charType.UnicodeToGB((String)request.getParameter("queryname"));
		if (ST_Temp2==null) ST_Temp2="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		ST_Temp2=charType.UnicodeToGB((String)request.getParameter("querycondi"));
		if (ST_Temp2==null) ST_Temp2="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		ST_Temp2=charType.UnicodeToGB((String)request.getParameter("queryvalues"));
		if (ST_Temp2==null) ST_Temp2="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp2);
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
			window.location.href="080201.jsp";
		</script>
		<%
		return;
		}
		String[][] ST_ArrayValue1=ClientTranslate_Translate.getElementRowColString("servlettrade");
		session.setAttribute("cm.ebms.cmc.InfoData",ST_ArrayValue1[0]);
		i=0;
		%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script language="javascript">
function href_del(){
  var num=0
  for(var i=0;i<form1.elements.length;i++)
    if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall"))
      num+=1
  if(num==0 ){
    alert("您必须选择一个进行操作删除!");
    return;
  	}
  document.form1.Hidden_Button.value = "delete";
  document.form1.action="080203.jsp";
  document.form1.submit();
	}

function href_back()
{
	window.location.href="080201.jsp"
}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="1" align="center">
  <tr>
    <td height="69" align="center" valign="middle">
      <div align="center">
        <form name="form1" method="post" action="">
          <p>&nbsp;</p>
          <p class="pt11blue">商品销售售后管理</p>
          <p class="pt11blue"><font color="#0033ff"><b class="pt11blue">备机管理_</b><b>备机删除</b></font></p>
          <p>&nbsp;</p>
          <p>
            <%
						SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
						SplitDisplay_Tmp1.ClearSession();
						SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
						String[][] ST_ArrayValues=ClientTranslate_Translate.getElementRowColString("servlettrade");
						Vector Vector_temp = new Vector();
						Vector_temp.add("商品编号");
						Vector_temp.add("备机编号");
						Vector_temp.add("品类名称");
						Vector_temp.add("备用人  ");
						Vector_temp.add("备用日期");
						Vector_temp.add("状态    ");
						Vector_temp.add("是否删除");

						Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
						Vector_LinkFileName.add("");//空时就不需要加入明细
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");

						//以下display的显示做准备
						SplitDisplay_Tmp1.setTableHeader(Vector_temp);
						SplitDisplay_Tmp1.setHashtable(ST_ArrayValues);
						SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
						SplitDisplay_Tmp1.setShowButton(-1);
						//以上display的显示做准备
						SplitDisplay_Tmp1.Display();
						%>
          </p>
          <p>
            <input type="button" name="b_submit" value="删除操作(F2)" onClick="href_del()" onfocus=clickbutton(this) >
            <input type="button" name="b_back" value="操作返回(Alt+R)" onClick="href_back()" onfocus=clickbutton(this)  >
          </p>
          <p>
            <input type='hidden' name='Hidden_Check' value='' tabindex=-1>
            <input type='hidden' name='Hidden_Button' value=''  tabindex=-1>
            <input type='hidden' name='Hidden_Select_Name' value='' tabindex=-1>
          </p>
          <p>&nbsp;</p>
        </form>
      </div>
    </td>
  </tr>
</table>
<p>&nbsp;</p>
<p>&nbsp; </p>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>

<%
	}
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>