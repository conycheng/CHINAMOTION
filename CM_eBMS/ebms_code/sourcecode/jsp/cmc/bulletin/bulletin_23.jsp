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
<%@ include file="../../commom.inc"%>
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
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage=new String("");
	St_ReviewPage = XiTong_Value.getPageName();
%>	

<script language="javascript" src="../../quickey.js"></script> 
<script language="javascript" src="../../enter.js"></script>
<script language="javascript" src="../../CheckAll.js"></script>

<%
	charType charType_charType1=new charType();
 	String strOpening = charType_charType1.UnicodeToGB(request.getParameter("hidden_one_open"));
	String strBDate = charType_charType1.UnicodeToGB(request.getParameter("hidden_one_b_date"));
 	String strSubject = charType_charType1.UnicodeToGB(request.getParameter("hidden_one_subject"));
 	String strContent = charType_charType1.UnicodeToGB(request.getParameter("hidden_one_content"));
  String strAllContents =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_contents"));
  String strAllSenders =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_senders"));
  String strAllOpens =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_open"));
  String strAllBDate =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_b_date"));
  String strAllSubject =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_subject"));
%>

<%
	int i=0,count1=0;
	String[] strSplit1={
						"\r\n",
						" ",
						"&",
						"<",
						">",
						"'",
						"\""
						};

	String[] strRepSplit1={
						"<br>",
						"&nbsp;",
						"&amp;",
						"&lt;",
						"&gt;",
						"&apos;",
						"&quot;"
						};

  String strDisplayContent = strContent;
	StringSplit StringSplit_Tmp1 = new StringSplit();
	for (count1=0;count1<strSplit1.length;count1++){
		StringSplit_Tmp1.ResetString(strDisplayContent,strRepSplit1[count1]);
		String[] strArray1 = StringSplit_Tmp1.toArray();
		strDisplayContent = "";
		for (i=0;i<strArray1.length;i++) strDisplayContent+=strArray1[i]+strSplit1[count1];
		if (strArray1.length>0) strDisplayContent=strDisplayContent.substring(0,strDisplayContent.length()-strSplit1[count1].length());
		}
  //System.out.println("strDisplayContent is:"+strDisplayContent);
%> 


<script languge="javascript">
var strSplit1 =new Array(7);
strSplit1[0]="\r\n";
strSplit1[1]=" ";
strSplit1[2]="&";
strSplit1[3]="<";
strSplit1[4]=">";
strSplit1[5]="'";
strSplit1[6]="\"";

var strRepSplit1 =new Array(7);
strRepSplit1[0]="<br>";
strRepSplit1[1]="&nbsp;";
strRepSplit1[2]="&amp;";
strRepSplit1[3]="&lt;";
strRepSplit1[4]="&gt;";
strRepSplit1[5]="&apos;";
strRepSplit1[6]="&quot;";

function strReplace(strString,strSplit,strRepSplit){
	var strRtn="";
	var str1 = strString;
	var arrayStr1 = str1.split(strSplit);
	var j=0;
	for (j=0;j<arrayStr1.length-1;j++){
		strRtn+=arrayStr1[j]+strRepSplit;
		}
	strRtn+=arrayStr1[j];
	return strRtn;
	}

function CheckLength(strFileName){
	var strRtn=form1.context.value;
	for (var count1=0;count1<strSplit1.length;count1++){
		strRtn=strReplace(strRtn,strSplit1[count1],strRepSplit1[count1]);
		}
	var context_length = 2000;
	var iCommit = 1 ;
	if (strRtn.length>context_length)
		if (!confirm("消息内容已超过"+context_length+"个字符，您确认要提交吗？\n\t如果提交，只能存储前2000个字符")) iCommit = 0;
	if (iCommit == 1)	{
		form1.CommitContext.value = strRtn;
		CheckAllValid(strFileName);
		}
	}
</script>

<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>Untitled Document</title>
<link rel="stylesheet" href="../../ebms.css">
<script language="javascript" src="../../quickey.js"></script>
<script language="javascript" src="../../enter.js"></script>
<script language="javascript" src="../../zth3.js"></script>
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0"  onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
      <td> 
      <p><b class="pt11"><font color="#0000FF">消息管理</font></b></p>
         <form name="form1" method="post" action="bulletin_22.jsp">   
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" height="27">
          <tr align="left"> 
            <td height="22" width="100"> 
              <p align="right">消息标题：</p>
            </td>
            <td height="22" colspan="3"> 
              <input onfocus="next(this)" type="text" name="title" size="50"   CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="消息标题" value="<%=strSubject%>" maxlength="120">
            </td>
          </tr>
          <tr align="left"> 
            <td height="22" width="100"> 
			  <p align="right">开放程度：</p>
            </td>
            <td height="22" colspan="3"> 
              <select  onFocus="next(this)" name="opening">
                <option value="1" selected>对所有人全部开放</option>
                <option value="0">只对自己个人开放</option>
              </select>
              <b><font color="#FF3300">消息内容不超过1000个汉字</font></b> </td>
          </tr>
		  <tr align="left"> 
            <td height="166" width="100"> 
              <p align="right">消息内容：</p>
            </td>
            <td height="166" colspan="3"> 
              <textarea name="context" size="50" cols="50" rows="10"  maxlength="2000"><%=strDisplayContent%></textarea>
            </td>
          </tr>
        
		</table>
        <input type="button"  onfocus=clickbutton(this)   name="b_next" value="保存(F4)" class="pt11"  onclick=CheckLength("bulletin_24.jsp")>
				<input type='button' name='b_exit' onfocus=clickbutton(this) class='pt11' value='返回(F12)' Onclick='press_return("bulletin_22.jsp")'>
				
				<input type="hidden"  name="CommitContext" value="">

				<input type='hidden' name='Hidden_Check' value=''>
				<input type='hidden' name='Hidden_Button' value=''>

				<input type='hidden' name='hidden_all_subject' value='<%=strAllSubject%>'>
				<input type='hidden' name='hidden_all_open' value='<%=strAllOpens%>'>
				<input type='hidden' name='hidden_all_b_date' value='<%=strAllBDate%>'>
				<input type='hidden' name='hidden_all_contents' value='<%=strAllContents%>'>
				<input type='hidden' name='hidden_all_senders' value='<%=strAllSenders%>'>
				<input type='hidden' name='hidden_one_open' value='<%=strOpening%>'>
				<input type='hidden' name='hidden_one_content' value='<%=strContent%>'>
				<input type='hidden' name='hidden_one_subject' value='<%=strSubject%>'>
				<input type='hidden' name='hidden_one_b_date' value='<%=strBDate%>'>

      </form>
      
    </td>
    </tr>
  </table>
        
<div align="center"></div>        
<div align="center"></div>        
</body></html>        

<script languge="javascript">
var opening="<%=strOpening%>";
if (opening=="是") form1.opening.options(0).selected=true;
	else  form1.opening.options(1).selected=true;
</script>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
