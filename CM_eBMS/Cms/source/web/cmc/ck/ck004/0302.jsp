<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		周浩靓
Updated：		
Date：			2001-03-28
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
if (!LoginCheck.isTruely(request,response))  return;
%>


<%
String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
									    };

String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"store_batch_code",//品类号/批次码
											"model_name",//名称
											"dw",//单位 
											"number",//数量
											"desc"//原因
											};
String return_sn=new String("");
String lrsj=new String("");
String jzsj=new String("");
  
  Vector Vector_temp;
  SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
  SplitDisplay_Tmp1.ClearSession();
  SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
  String[][] ST_ArrayHead=new String[1][1];
  String ST_DtdElementName="servlettrade";
  String ST_StrServlet			 = new String("cms/Ck_040302");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_ck040302_01.dtd");//上传数据的远程DTD文件名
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
	if (St_ReviewPage.equals("0301.jsp")) {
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
	  String  ST_QueryName=new String("1");
	  String  ST_QueryCon=new String("=");
	  String  ST_QueryValue=request.getParameter("RETURN_SN");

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
		alert("<%=charType.UnicodeToGB(ClientTranslate_Translate.getErrorMsg())%>");
		document.location="0301.jsp";
	</script>
<%
		return;
		}
	}
%>
<script language="javascript" src="/cms/js/quickey.js"></script>
 <script language="javascript" src="/cms/js/enter.js"></script>
 <script language="javascript" src="/cms/js/CheckAll.js"></script>
 
<script language="javascript" src="/cms/js/buttonshar.js"></script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0">

<%
if ("POST".equals(request.getMethod())){
  if (St_ReviewPage.equals("0301.jsp")){
  ST_DtdElementName="servletheadtrade";
  ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
	int len1=ClientTranslate_Translate.getRowCounts(ST_DtdElementName);
  int len2=ClientTranslate_Translate.getMaxColCounts(ST_DtdElementName);		
  int j=0;
  for (int i=0;i<len1;i++){
	j=0;
  return_sn	=(String)(ST_ArrayHead[i][j++]);
  lrsj		=(String)(ST_ArrayHead[i][j++]);
  jzsj		=(String)(ST_ArrayHead[i][j++]);
  }
      Vector_temp=new Vector();
      Vector_temp.add((String)return_sn);
      Vector_temp.add((String)lrsj);
      Vector_temp.add((String)jzsj);
  
      session.setAttribute("cm.ebms.cmc.overall",Vector_temp);
  }
}
%>
<%
  Vector Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
int i=0;
%>

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr>
      <td>
        <form name="form1" method="post" action="0302.jsp">

        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" class="pt11">
          <tr align="center"> 
            <td height="25" colspan="2"><b><b><span class="pt11blue">损 益</span></b><span class="pt11blue"> 
              单</span></b> <span class="pt11blue"><b class="pt11"><font color="#0000FF">确 
              认</font></b></span></td>
          </tr>
          <tr align="center"> 
            <td height="25" colspan="2">&nbsp;</td>
          </tr>
          <tr> 
            <td height="25">损益单号：<%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
            <td height="25">&nbsp;</td>
          </tr>
          <tr> 
            <td height="25">人员：<%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
            <td height="25">备注：<%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
          </tr>
        </table>
        
      <br>
<%
      if (St_ReviewPage.equals("0301.jsp")){
			ST_DtdElementName="servlettrade";
			ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
			SplitDisplay_Tmp1.setHashtable(ST_ArrayHead);

		Vector_temp = new Vector();
		Vector_temp.add("批次码"); 
		Vector_temp.add("名称");
		Vector_temp.add("单位");
		Vector_temp.add("数量");
		Vector_temp.add("品类编码");
		Vector_temp.add("备注"); 


   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");

   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);
   SplitDisplay_Tmp1.setRowPerPage(500);
   SplitDisplay_Tmp1.setShowButton(-1);
SplitDisplay_Tmp1.setShowCheckButton(false);
   //以上display的显示做准备
   SplitDisplay_Tmp1.Display();
	        }

%>

 <input type='hidden' name='Hidden_Check' value=''>


        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr> 
            <td height="40"> 
              <p align="left" class="pt11">损益部门签字: 　　　　　　　　财务部签字:　　　　　　　　　制单人:</p>
            </td>
          </tr>
          <tr align="center"> 
            <td>
                    <input type="button"  onfocus=clickbutton(this)   name="b_submit" value="确认(F2)"  onclick=submitform("0302submit.jsp") class="pt11">
                    <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"  onclick=parenthref("indexout.jsp") class="pt11">
            </td>
          </tr>
        </table></form>
      </td>
    </tr>
  </table>
  </body></html>              
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>



