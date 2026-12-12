<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：		格式：有关如何做前端的实例
Designed：		深圳润迅信息技术有限公司eBMS项目组
Parameter：	  无
Author：			章桂华
Updated：		
Date：				2002-7-20
Remark:			
-->
<%@ page contentType="text/html;charset=gb2312" %>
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
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();

  String  ST_QueryName="0";
  String  ST_QueryCon="=";
	String ST_QueryValue = new String("");
	SLWFDate SLWFDate_tmp1 = new SLWFDate();
	ST_QueryValue = SLWFDate_tmp1.getStrSysDate();
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
									    };

	String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"subject",		          //发布标题
											"sender",    	          //发布人
											"b_date", 		          //发布日期
											"b_open", 		          //是否公开，原始1-公开,非1不公开，查询返回界面上用是否表示
											"content" 		          //内容 
											};

	String ST_StrServlet			 = new String("Bul_0001");//远程SERVLET名称
	String ST_StrServerDTDName = new String("dtd/in_bu2_1.dtd");//上传数据的远程DTD文件名
	int intFalsh = 0;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
  charType charType_charType1=new charType();

	//以下代码请大家照抄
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
	XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_QueryName);
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
	XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_QueryCon);
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
	XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_QueryValue);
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
	if (i_ErrorNo==0){
		String[][] ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
		if (ST_TmpArray1.length>0) intFalsh = 1;
		}
%>

<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="ebms.css">
<script language="javascript" src="enter.js"></script>
<script LANGUAGE="JavaScript">
function OpenAnotherWin(szhref){
        AnotherWin = window.open(szhref,"AnotherWin", 
        "status=no,scrollbars=yes,edgeStyle=raised,borderSize=thin,resizeable=0,height=550,width=620,top=0,left=0,toolbar=no,menubar=no,minimize=0");
}
</script>
</head>

<body bgcolor="#FFFFFF" topmargin="0">
<table width="127" border="0" cellspacing="0" cellpadding="0" class="pt9">
  <tr align="center"> 
    <td class="pt9" height="10"></td>
  </tr>

  <tr align="center" height="35" >
    <td class="pt11" height="35" > 
      <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center" height="100%">
        <tr align="center" > 
          <td class="pt11"><b><a href="http://__SET_AT_DEPLOY_IP__/GZCMC/location/gz/gsdt/2001/6/620-2.htm" target=_blank> 报障电话</a></b></td>
        </tr>
      </table>
    </td>
  </tr>
	<br>
  <tr align="center">     
    <td class="pt11" height="21" bgcolor="#E82C78"> 
      <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center" height="100%">
        <tr align="center" bgcolor="#FFF4FB"> 
          <td class="pt11"><b>公文发布</b></td>
        </tr>
      </table>
    </td>    
  </tr>
  <tr align="center"> 
    <td class="pt11" height="21" align="left"> 
      <p>      	
      	<a href="http://__SET_AT_DEPLOY_IP__/gzcmc/ebms/gonggao/200107/706-1.htm" target="_blank">关于换货的通知</a><br>
        <a href="javascript:OpenAnotherWin('doc_news/query.jsp')">编码查询</a><br>
        <a href="javascript:OpenAnotherWin('doc_news/usehelp.jsp')"> eBMS销售计划使用说明</a><br>
        <a href="javascript:OpenAnotherWin('store_rep/index.jsp')"> 营业点库存查询</a><br>
        <a href="javascript:OpenAnotherWin('store_rep/sale_plan.jsp')"> 销售计划查询</a><br>
        <a href="./cmc/bulletin/bulletin_1.jsp" target="_blank">布告栏信息</a>		
        <%if (intFalsh == 1){%>
				<img height="12" src="./image/new.gif" width="24">
        <%}%>
        <br>
      </p>
      </td>
  </tr>
  <tr align="center"> 
    <td class="pt11" height="21" bgcolor="#E82C78"> 
      <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center" height="100%">
        <tr align="center" bgcolor="#FFF4FB"> 
          <td class="pt11"><b>本店信息</b></td>
        </tr>
        <tr bgcolor="#FFFFFF" valign="middle" align="center"> 
          <td><font size="2"><a href="cmc/report/0501.jsp" target="_blank">库存交易查询</a></font></td>
        </tr>
        <tr bgcolor="#FFFFFF" valign="middle" align="center"> 
          <td><font size="2"><a href="cmc/report/0701.jsp" target="_blank">单品信息查询</a></font></td>
        </tr>
        <tr bgcolor="#FFFFFF" valign="middle" align="center"> 
          <td><font size="2"><a href="cmc/report/1001.jsp" target="_blank">在途库存查询</a></font></td>
        </tr  
      ></table>
    </td>
  </tr>
  <tr align="center"> 
    <td class="pt11" height="21"> 
      <p>&nbsp;</p>
      </td>
  </tr>
</table>
</body>
</html>

