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
// 创建替换（特殊字符的处理）对象源程序见
//文件: /export/home/ebmsdev/weblogic/myserver/servlet/test/XmlStrRepl.java 
XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl();
//得到上一个页面的一些数据

String  ST_QueryName=new String("SN");	//损益单
System.out.println(ST_QueryName);

String  ST_QueryCon=new String("=");	//
System.out.println(ST_QueryCon);

String  ST_QueryValue=request.getParameter("SN");//查询内容
XmlStrRepl_Tmp1.setXmlStrRepl(ST_QueryValue); //重先设置替换的字符串
ST_QueryValue=XmlStrRepl_Tmp1.beginReplace();
System.out.println(ST_QueryValue);

String  ST_StrTanslating[]={"","",""};
	
String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
									    };

String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"errorno",
											"SN",//损益单号
											"",//录入时间
											"",//记帐时间
											"STORE_BATCH_CODE",//品类号/批次码
											"MODEL_NAME",//名称
											"",//单位 
											"NUMBER",//数量
											"DESC"//原因
											};
	
String ST_StrServlet	 =new String("Ck_040402");
String ST_StrServerDTDName	=new String("dtd/in_ck040402.dtd");	//上传数据的远程DTD文件名(XML的DTD文件在/export/home/weblogic/weblogic/myserver/public_html/下)
String ST_StrClientDTDName	=new String("dtd/out_ck040402.dtd");//回送/接受的远程DTD文件名(http://__SET_AT_DEPLOY_IP__:7001/)(XML的DTD文件在/export/home/weblogic/weblogic/myserver/public_html/下)

int count=0,len1;
int interr=-1;
//处理文件: /export/home/ebmsdev/weblogic/myserver/servlet/test/ClientTranslate.java
ClientTranslate ClientTranslate_Translate=new ClientTranslate();
ClientTranslate_Translate.setURL("http://__SET_AT_DEPLOY_IP__:7001/");	
count=0;  
ST_StrTanslating[count++]=ST_UserName + " = '" + ST_StrTanslating[count] + "' ";
ST_StrTanslating[count++]=ST_PassWd + " = '" + ST_StrTanslating[count] + "' ";
ST_StrTanslating[count++]=ST_Transite + " = '" + ST_StrTanslating[count] + "' ";
//开始上传数据到Servlet，Servlet是http://__SET_AT_DEPLOY_IP__:7001/dtd/Xt_010802
  
ClientTranslate_Translate.TranslateData(ST_StrTanslating,ST_StrServlet,ST_StrServerDTDName,ST_StrClientDTDName);

//ST_StrTanslating=ClientTranslate_Translate.getResultXML();

String[][] strArrayValue=ClientTranslate_Translate.getAnyElement();
int intRecNos=ClientTranslate_Translate.getRecordsCount();
System.out.println("ClientTranslate_Translate.getDTDOneAttrCount() is" + ClientTranslate_Translate.getDTDOneAttrCount());
System.out.println(" getRecordsCount() is " + intRecNos);
interr=ClientTranslate_Translate.getErrorNo();
if (interr<0) 
	{
%>
	<script language="javascript">
		alert("<%=charType.UnicodeToGB(ClientTranslate_Translate.getErrorMsg())%>");
		document.location="0401.jsp";
	</script>
<%
		return;
		}
%>


<script language="javascript" src="/cms/js/quickey.js"></script> <script language="javascript" src="/cms/js/enter.js"></script><script language="javascript" src="/cms/js/CheckAll.js"></script>
 
<script languge="javascript">
function href0()
{
parent.location.href="indexout.jsp"
}
function href1()
{
window.location.href="0401.jsp"
}
function href2()
{
window.location.href=""
}
function href3()
{
window.location.href=""
}
</script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr>
      <td>
        <form name="form1" method="post" action="0402.jsp">

        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" class="pt11">
          <tr align="center"> 
            <td height="25" colspan="2"><b><b><span class="pt11blue">损 益</span></b><span class="pt11blue"> 
              单</span></b> <span class="pt11blue"><b class="pt11"><font color="#0000FF">作 
              废</font></b></span></td>
          </tr>
          <tr align="center"> 
            <td height="25" colspan="2">&nbsp;</td>
          </tr>
          <tr> 
            <td height="25">损益单号:&nbsp;</td>
            <td height="25">&nbsp;</td>
          </tr>
          <tr> 
            <td height="25">录入时间:</td>
            <td height="25">记帐时间：</td>
          </tr>
        </table>
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
            <td> 
              
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt11" width="100" align="right"> 
                    品类号/批次码</td>
                  <td bgcolor="#FFFFFF" class="pt11" width="152" align="center"> 
                    名称</td>
                  <td bgcolor="#FFFFFF" width="59" align="right" class="pt11"> 
                    <p align="center">单位 
                  </td>
                  <td bgcolor="#FFFFFF" width="67" align="center" class="pt11"> 
                    数量 </td>
                  <td bgcolor="#FFFFFF" width="126" align="center" class="pt11"> 
                    原因 </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" width="100">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="152">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9" width="59">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="67">&nbsp; </td>
                  <td bgcolor="#FFFFFF" align="center" width="126"> 　 </td>
                </tr>
                <tr>
                  <td bgcolor="#FFFFFF" class="pt9" align="right" width="100">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="152">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9" width="59">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="67">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="126">&nbsp;</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" width="100">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="152">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9" width="59">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="67">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="126">&nbsp;</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" width="100">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="152">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9" width="59">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="67">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="126">&nbsp;</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" width="100">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="152">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9" width="59">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="67">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="126">&nbsp;</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" width="100">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="152">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9" width="59">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="67">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="126">&nbsp;</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" width="100">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="152">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9" width="59">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="67">&nbsp;</td>
                  <td bgcolor="#FFFFFF" align="center" width="126">&nbsp;</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" width="100">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="152">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" align="right" class="pt9" width="59"> 
                    <p align="center">&nbsp;</p>
                  </td>
                  <td bgcolor="#FFFFFF" align="center" width="67">&nbsp; </td>
                  <td bgcolor="#FFFFFF" align="center" width="126"> 　 </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" colspan="3"> 
                    <p align="left">&nbsp;&nbsp;&nbsp; <span class="pt11">合&nbsp;&nbsp;&nbsp; 
                      计: </span>
                  </td>
                  <td bgcolor="#FFFFFF" align="center" width="67">&nbsp; </td>
                  <td bgcolor="#FFFFFF" align="center" width="126"> 　 </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr> 
            <td height="40"> 
              <p align="left" class="pt11">损益部门签字: 　　　　　　　　财务部签字:　　　　　　　　　制单人:</p>
            </td>
          </tr>
          <tr align="center"> 
            <td>
                    <input type="button"  onfocus=clickbutton(this)   name="b_submit" value="作废(F2)"  onclick="submit()" class="pt11">
                    <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"   onclick=parenthref("indexout.jsp") class="pt11">
            </td>
          </tr>
        </table></form>
      </td>
    </tr>
  </table>
</body></html>                
