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
											"query_name",
											"query_condi",
											"query_value"
									    };

 	String[] ST_StrOutXMLFiledDatas={ //回传的数据的DTD文档格式
											"maintain_sn",	    //商品养护单号
											"model_sn",					//商品编号
											"model_name",		    //商品名称
											"maintain_explain",	//故障原因
											"maintain_fee",			//估算金额
											"maintain_model",		//维修类型
											"maintain_status",	//维修状态
											"custorm_name",			//客户名称
											"paymoney",					//维修金额
									    "moneytype",
											"paytype"
									    };

	String ST_StrServlet			 = new String("cms/Xs_002_03031");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_03031.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage,ST_Temp2;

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

	if (St_ReviewPage.equals("0303.jsp"))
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
		//以上代码请大家照抄

		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位

		ST_Temp2=charType.UnicodeToGB((String)request.getParameter("query_type"));
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		ST_Temp2=charType.UnicodeToGB((String)request.getParameter("query_condi"));
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		ST_Temp2=charType.UnicodeToGB((String)request.getParameter("query_text"));
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_Temp2);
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
		window.location.href="0303.jsp";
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
function submit1(){
  var num=0
  for(var i=0;i<form1.elements.length;i++){
    if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")){
      num+=1
    }
  }
  if(num<=0 ){
    alert("您必须选择一个进行打印!")
  }
  else {
  	submitform("03031print.jsp");
  }
}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<form method="post" action="" name="form1">
  <p>&nbsp;</p>
  <table width="480" name="table1" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center">
      <td align="center" valign="middle">
        <p>&nbsp;</p>
        <p class="pt11blue" align="center">商品销售售后管理</p>
        <p align="center"><font color="#000000"><b class="pt11"><font color="#0000FF"><span class="pt11blue">维修养护查询结果</span></font></b></font><span class="pt11blue"><font color="#0000FF"><b>表</b></font></span></p>
        <p align="center">&nbsp;</p>
        <div align="center">
          <table width="480" border="0" cellspacing="0" cellpadding="0">
            <tr>
              <td align="center" valign="middle">
                <div align="center">

                <%
						 		SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
								SplitDisplay_Tmp1.ClearSession();
								SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

						 		String[][] ST_ArrayValues=ClientTranslate_Translate.getElementRowColString("servlettrade");

						 		Vector Vector_temp = new Vector();

								Vector_temp.add("商品养护单号");
								Vector_temp.add("商品编号"		);
								Vector_temp.add("商品名称"		);
								Vector_temp.add("故障原因"		);
								Vector_temp.add("估算金额"		);
								Vector_temp.add("维修类型"		);
								Vector_temp.add("维修状态"		);
								Vector_temp.add("客户名称"		);
								Vector_temp.add("维修金额"		);
								Vector_temp.add("币种"				);
								Vector_temp.add("付款类型"		);

								Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样

								Vector_LinkFileName.add("");//空时就不需要加入明细
								Vector_LinkFileName.add("");
								Vector_LinkFileName.add("");
								Vector_LinkFileName.add("");
								Vector_LinkFileName.add("");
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

                </div>
              </td>
            </tr>
          </table>
        </div>
        <p align="center">
          <!--<input type="button" name="b_print" value="打印(Alt+P)" onclick="submit_print()" onfocus= clickbutton(this) >-->
          <input type="button" name="b_back" value="返回(Alt+R)" onclick=href("0301.jsp") onfocus= clickbutton(this) >
        </p>
        <p align="center">
          <input type='hidden' name='Hidden_Check' value=''>
          <input type='hidden' name='Hidden_Button' value=''>
          <input type='hidden' name='Hidden_Select_Name' value=''>
        </p>
        <p align="center">&nbsp;</p>
      </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>
<%
	}
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>