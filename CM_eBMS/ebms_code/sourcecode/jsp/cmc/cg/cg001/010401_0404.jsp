<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：		格式：有关如何做前端的实例
Designed：		深圳润迅信息技术有限公司eBMS项目组
Parameter：	   无
Author：			刘文锋
Updated：		
Date：				2001-3-20
Remark:			第一阶段注意套用格式,并把页面调通,有一些需要各个人自己去修改,在第二阶段需要各
						个人自己添加XML的DTD文档资料和一些SERVLET文件,在第三阶段需要各个人与EJB联调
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
<%
 if (!LoginCheck.isTruely(request,response))  return;
%>
<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
									    };
	String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"stor_no",    	               //单号
											"stor_id",		                  //到货仓库
											"supply_id",                   //供货商
											"stoc_date", 		          //到货日期
											"stoc_bargain_no",                    //合同号
											"stoc_goods_num",              //采购总量
											"stoc_goods_amount",				//总金额
											"stoc_mark",				//其他说明
											"if_delete",				//作废否
											"pers_username",				//制单人
											"model_code",				//品类号
											"stock_detail_count",				//数量
											"stock_detail_price",				//单价
											"stock_detail_price_protect",				//价格保护
											"stock_detail_pay_date",				//帐期
											"stock_detail_validdate"					//有效期
											};

	String ST_StrServlet			 = new String("Cg_010401");//远程SERVLET名称
	String ST_StrServerDTDName = new String("dtd/in_cg010401_01.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
   Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
%>

<%
	//以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("0401.jsp")) {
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
	  String  ST_QueryName=request.getParameter("QUERY_NAME");
	  //System.out.println("ST_QueryName"+ST_QueryName);
	  charType charType_charType1=new charType();
	  ST_QueryName=charType_charType1.GBToUnicode(ST_QueryName);
	  String  ST_QueryCon=request.getParameter("QUERY_CONDITION");  
	  String  ST_QueryValue=request.getParameter("QUERY_VALUE");
	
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
	//	System.out.println(XiTong_Value.getHttpClient());
	//	System.out.println(XiTong_Value.getHttpServer());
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
		document.location="0201.jsp";
	</script>
<%
    return;
		}
	}
%>

<html>
<head>
<title>定单查询结果</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css"></head>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<%
	DisplayModule DisplayModule_010401 = new DisplayModule();
	DisplayModule_010401.setJspWriter(out);
	DisplayModule_010401.ShowHead(response);
%>
<script language="javascript">
function back(a)
{
//window.location.href="0100.jsp"
form1.action=a;
form1.submit();
}

function href1()
{
//window.location.href="0401.jsp"
form1.action="0401.jsp";
form1.submit();
}
function add()
{
window.location.href="0100401.jsp"
}
function CheckAll(form)
  {
  for (var i=0;i<form.elements.length;i++)
    {
    var e = form.elements[i];
    if (e.name != 'chkall')
       e.checked = form.chkall.checked;
    }
  }

function fmodify(a)  {
var num=0;
for(var i=0;i<form1.elements.length;i++){
if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")){
num+=1;
}
}
if(num==0 || num>1)
{alert("您只能请选择一个进行编缉!")
}
else {
document.form1.action=a
document.form1.submit() }
}  

function submit1(){
var num=0
for(var i=0;i<form1.elements.length;i++){
if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")){
num+=1
}
}
if(num==0 || num>1)
{alert("您只能请选择一个进行编缉!")
}
else {
document.form1.submit() }
}  
function submit2(){
var num=0
for(var i=0;i<form1.elements.length;i++){
if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")){
num+=1
}
}
if(num==0 )
{alert("您最少要选择一个才能删除!")
}else {
 if (confirm("您选择了删除"+num+"个记录?"))
     {document.write("删除"+num+"个记录") }
}
}
</script>
<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<form name="form1" method="post" action="" enctype="multipart/form-data">
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF">采 
        购 查 询 结 果</font></b></font> <font color="#0000FF"><b>表</b></font> <br>
        <font color="#0000FF"><span class="pt9"> </span></font><br>
        <%
        if (St_ReviewPage.equals("0401.jsp")){
        	Hashtable_Tmp1=ClientTranslate_Translate.getAllColStringHash();
					DisplayModuleParm TableHeader_Tmp;
					Vector_Tmp1=new Vector();
					TableHeader_Tmp=new DisplayModuleParm("单号" );
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("到货仓库");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("供货商");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("到货日期");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("合同号");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("采购总量");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("总金额");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("其他说明");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("作废否");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("制单人");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("品类号");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("数量");
					Vector_Tmp1.add((Object)TableHeader_Tmp);				
					TableHeader_Tmp=new DisplayModuleParm("单价");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("价格保护");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("帐期"	);
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("有效期");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					
	        DisplayModule Subsection_Tmp1=new DisplayModule(Vector_Tmp1,Hashtable_Tmp1, out);
	        Subsection_Tmp1.FirstSection(response);
	        }
        %>
        <br>
        <font color="#0000FF"><span class="pt9">
<!--        
        <input type="checkbox" name="chkall" value="checkbox" Onclick="CheckAll(this.form)"> 全选</span></font><br>
//-->               
        <input type="button" onfocus=clickbutton(this) name="b_edit" value="编辑(F5)" Onclick=fmodify("010402.jsp")  class="pt11">
        <input type="button" onfocus=clickbutton(this) name="b_print" value="打印(Alt+P)" onClick="" class="pt11">
        <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" onClick=back("0401.jsp") class="pt11">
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
