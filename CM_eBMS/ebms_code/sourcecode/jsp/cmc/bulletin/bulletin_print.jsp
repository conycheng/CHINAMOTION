<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function:		格式:有关如何做前端的实例
Designed:		深圳润迅信息技术有限公司eBMS项目组
Parameter:	  无
Author:			章桂华
Updated:		
Date:				2002-7-20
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
	charType charType_charType1=new charType();
 	String strOpening = charType_charType1.UnicodeToGB(request.getParameter("hidden_one_open"));
	String strBDate = charType_charType1.UnicodeToGB(request.getParameter("hidden_one_b_date"));
 	String strSubject = charType_charType1.UnicodeToGB(request.getParameter("hidden_one_subject"));
 	String strContent = charType_charType1.UnicodeToGB(request.getParameter("hidden_one_content"));
  String strAllContents =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_contents"));
  String strAllSenders =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_senders"));
  String strAllOpens =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_open"));
  String strAllSubject =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_subject"));
  String strAllBDate =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_b_date"));
%>
<%
	int i=0;

	String[] strSplit1={"'"};
	String[] strRepSplit1={"&apos;"};
  String strDisplayContent = strContent;
  StringSplit StringSplit_Tmp1 = new StringSplit();
  for (int count1=0;count1<strRepSplit1.length;count1++){
	  StringSplit_Tmp1.ResetString(strDisplayContent,strRepSplit1[count1]);
	  strDisplayContent="";
		String[] strArray1=StringSplit_Tmp1.toArray();
		for (i=0;i<strArray1.length;i++) strDisplayContent+=strArray1[i]+strSplit1[count1];
		if (strArray1.length>0) strDisplayContent=strDisplayContent.substring(0,strDisplayContent.length()-strSplit1[count1].length());
		}
%> 
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<title>润迅概念布告栏消息打印</title>
<link rel="stylesheet" href="../../ebms.css">

<script language="javascript" src="../../quickey.js"></script>
<script language="javascript" src="../../enter.js"></script>
<script language="javascript" src="../../zth3.js"></script>
</head>

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0"  onload="foc()">
  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
      <td> 
      <p><b class="pt11"><font color="#0000FF">&nbsp;</font></b></p>
         <form name="form1" method="post" action="bulletin_22.jsp">   
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" height="1">
          <tr align="left"> 
            <td height="22" width="60"> 
              <p align="left"><b><font color="#FF0000">消息标题:</font></b></p>
            </td>
            <td height="22"> 
							<%=strSubject%>
            </td>
          </tr>

          <tr align="left"> 
            <td height="22" width="60"> 
              <p align="left"><b><font color="#FF0000">发布人员:</font></b></p>
            </td>
            <td height="22"> 
							<%=charType_charType1.UnicodeToGB(request.getParameter("BulletinOwner"))%>
            </td>
          </tr>

          <tr align="left"> 
            <td height="22" width="60"> 
              <p align="left"><b><font color="#FF0000">发布日期:</font></b></p>
            </td>
            <td height="22"> 
							<%=strBDate%>
            </td>
          </tr>
          <tr align="left"> 
            <td height="22" width="60"> 
			  <p align="left"><b><font color="#FF0000">开放程度:</font></b></p>
            </td>
            <td height="22"> 
            <%
            if (strOpening.equals("是")) 
            	out.println("对所有人全部开放");
						else 
							out.println("只对自己个人开放");
						%>
            </td>
          </tr>
		  <tr align="left"> 
            <td height="19" colspan="2"> 
              <p align="left"><font color="#FF3300"><b><font color="#FF0000">消息内容:</font></b></p>
              <p align="left">
              <font color="#000000">
              <%=strDisplayContent%>
              </p>
            </td>
          </tr>
        
		</table>
				<input type="button" name="b_print" value="打印(Alt+F5)" class="pt11" onclick=press_print()>
				<input type='submit' name='b_exit' onfocus=clickbutton(this) class='pt11' value='返回(F12)'> 
 
				<input type='hidden' name='Hidden_Check' value=''> 
				<input type='hidden' name='Hidden_Button' value=''> 
 
				<input type='hidden' name='hidden_all_subject' value='<%=strAllSubject%>'> 
				<input type='hidden' name='hidden_all_open' value='<%=strAllOpens%>'> 
				<input type='hidden' name='hidden_all_contents' value='<%=strAllContents%>'> 
				<input type='hidden' name='hidden_all_b_date' value='<%=strAllBDate%>'> 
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
</body> 
</html>         
<% 
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value); 
	SystemOprate_Tmp1.ResetSystemParameter(); 
%> 
 
<script languge="javascript"> 
function press_print(){ 
	form1.b_print.style.visibility="hidden"; 
	form1.b_exit.style.visibility="hidden"; 
	print(); 
	form1.b_print.style.visibility="visible"; 
	form1.b_exit.style.visibility="visible"; 
	} 
</script> 
