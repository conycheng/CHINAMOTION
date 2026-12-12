<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		章桂华
Updated：		
Date：			2001-03-28
-->
<%@ include file="../../../commom.inc"%>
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

<html>
<head>
<title>品类查询结果</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css"></head>
<script language="javascript">
var old_hand="";
function clickMe(t){
	if (t.name==form1.label_select.value) return;
	eval("form1."+form1.label_select.value+".checked=false;")
	t.checked = true;
	form1.label_select.value = t.name;
	form1.b_value.value = t.value;
	if (old_hand!=""){
		old_hand.form1.class_id.value=form1.b_value.value;
		}
	}

function SelectMe()
	{
	if (old_hand!=""){
		old_hand.form1.class_id.value=form1.b_value.value;//form1.radio1.value;
		}
	old_hand.newWindow.close();
	}
</script>
</head>
<%
if (!LoginCheck.isTruely(request,response))  return;
%>

<%	
	//分段编码长度限制
	int i_EveryUnitCount[] =	{
					3,
					3,
					3,
					3,
					3,
					0,
					0
					};
	int i_CountAll=0;  //编码总长度
	int i_Count =0;
	int i,j;
	int i_ErrorNo;
	for (i=0;i<i_EveryUnitCount.length;i++) i_CountAll+=i_EveryUnitCount[i];
	String ST_ClassId = request.getParameter("class_id");
	//String ST_ClassId = request.getParameter("text1");
	String ST_Spacle = "                    ";
	if (ST_ClassId == null) ST_ClassId = "";
	if (ST_ClassId.length() < i_CountAll) 
		ST_ClassId = ST_ClassId + ST_Spacle.substring(0,i_CountAll - ST_ClassId.length());
	if (ST_ClassId.length()>i_CountAll) ST_ClassId = ST_ClassId.substring(0,i_CountAll);
%>

<%
	String[] ST_StrInXMLFiledDatas1={
		"code1",
		"code2",
		"code3",
		"code4",
		"code5",
		"code6",
		"code7"
		};
  String ST_StrServlet	 = new String("Cg_001_0101");//远程SERVLET名称
  String ST_StrServerDTDName = new String("dtd/in_cg0101_01.dtd");//上传数据的远程DTD文件名
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=null;
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
	
  //以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
  Hashtable_Tmp1=new Hashtable();

  //添加一条记录到HASH表	
  Vector_XmlDTDElementName=new Vector();
  Vector_Tmp1 = new Vector();//系统标志
  XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
  Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
  XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
  Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
  XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
  Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
  Hashtable_Tmp1.put(new Integer(i_Count++),(Object)Vector_Tmp1);	//系统标志
  Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

  //添加一条记录到HASH表	
  Vector_Tmp1 = new Vector();
  int i_Position1 = 0;
	for (i = 0;i < ST_StrInXMLFiledDatas1.length;i++){
		String ST_TmpVal = "";
		if (i_EveryUnitCount[i]>0 ) ST_TmpVal = ST_ClassId.substring(i_Position1,i_Position1+i_EveryUnitCount[i]);
		i_Position1 = i_Position1 + i_EveryUnitCount[i];
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas1[i],ST_TmpVal);
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);
		System.out.println(i+"ST_TmpVal is ="+ST_TmpVal+"=");
		}
	Hashtable_Tmp1.put(new Integer(i_Count++),Vector_Tmp1);//主表
	Vector_XmlDTDElementName.add("clienttrade");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

  ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
  ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
  ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
  ClientTranslate_Translate.setServletFileName(ST_StrServlet);
  ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
  ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
  ClientTranslate_Translate.TranslateData();
  i_ErrorNo=ClientTranslate_Translate.getErrorNo();
  if (i_ErrorNo!=0){
  	out.println(ClientTranslate_Translate.getErrorMsg());
  	out.println("请确认输入的品类编码符合编码规则");
   }
else
	{
	String[][] ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组		
%>
<body bgcolor="#FFFFFF" text="#000000">
<form name="form1" method="post" action="">
  <table width="100%" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
    <tr bgcolor="#FFFFFF"> 
      <td width="13%" > 
        <div align="center"><b>选中标志</b></div>
      </td>
      <td width="41%"> 
        <div align="left"><b>品类ID</b></div>
      </td>
      <td width="46%"> 
        <div align="left"><b>品类描述</b></div>
      </td>
    </tr>
		<%
		for (i=0;i<ST_TmpArray1.length;i++){
			j=0;
		%>
    <tr bgcolor="#FFFFFF"> 
      <td width="13%" >
        <div align="center">
          <input type="radio" name="radio<%=i%>" value="<%=ST_TmpArray1[i][0]%>" onfocus="clickMe(this)"
          <%
          if (i==0)	out.println(" checked ");
          %>
          <%out.println(">");%>
        </div>
      </td>
      <td width="41%"> 
        <div align="left"><%=ST_TmpArray1[i][j++]%></div>
      </td>
      <td width="46%"> 
        <div align="left"><%out.println(ST_TmpArray1[i][j++]);%></div>
      </td>
    </tr>
		<%
		}
		%>

	 </table>
 <p align="center"> 	 
  <input type="button" name="b_selected" value="确 定(Alt+F4)" Onclick="SelectMe()" class="pt11"></p>
  <input type="hidden" name="label_select" value="radio0">
  <input type="hidden" name="b_value" value="<%out.println(ST_TmpArray1[0][0]);%>">
 	</form>
</body>

	<%
	}
	%>

<script language="javascript">
var isChecked=true;
</script>
</html>
