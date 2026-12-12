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
SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
String St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
int i_MinLength=2,i,i_row=1,j,len;
Vector Vector_temp=new Vector();
SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
%>

<%
if ("POST".equals(request.getMethod())){
	if ("0102.jsp".equals(St_ReviewPage)||"0102submit.jsp".equals(St_ReviewPage)){
		SplitDisplay_Tmp1.BackupTextDatas();
		SplitDisplay_Tmp1.BakupSession();
		SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
		String ST_SelectName=(String)request.getParameter("Hidden_Select_Name");
		String St_DetailValue=(String)request.getParameter(ST_SelectName);//得到上一个页面的详细信息,记录之间以北&&隔开,字段之间以||隔开
		session.setAttribute("cm.ebms.cmc.Save.Detail.RowCol",ST_SelectName);
		StringSplit StringSplit_Tmp1=new StringSplit();
		StringSplit_Tmp1.ResetString(St_DetailValue,"&&");
		String[] ST_Rst1=StringSplit_Tmp1.toArray();
		if (ST_Rst1.length>0) i_row=ST_Rst1.length;
		if (St_DetailValue.length()>0) {
			String[][] ST_Hash=new String[i_row][i_MinLength];
			for (i=0;i<i_row;i++){
				StringSplit_Tmp1.ResetString(ST_Rst1[i],"||");
				String[] ST_Rst2=StringSplit_Tmp1.toArray();
				len=i_MinLength;
				if (ST_Rst2.length<i_MinLength) len=ST_Rst2.length;
				for (j=0;j<len;j++)	ST_Hash[i][j]=ST_Rst2[j];
				for (j=len;j<i_MinLength;j++) ST_Hash[i][j]="";
				}
			SplitDisplay_Tmp1.setHashtable(ST_Hash);
			}
		}
	}
%>
<html>
<head>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  marginwidth="0" marginheight="0" onload="foc()">

<table border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center"> 
    <td> <b class="pt11"><font color="#0000FF">序列号商品查询</font></b> 

      <form name="form1" method="post" action="">       
        <table width="300" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#000099">
<%
   Vector Vector_Update=(Vector)session.getAttribute("cm.ebms.cmc.UpdateOldValue");//存放待修改记录的数据
   if (Vector_Update==null) {
		  Vector_Update=new Vector();
   for (i=0;i<i_MinLength;i++) 
     {
        if (i==1)
            Vector_Update.add("1");//确保不空,页面调用Vector的数据不会错!   		  
        else
            Vector_Update.add("");//确保不空,页面调用Vector的数据不会错!   		
     }

   		}
   else{
	   	if (Vector_Update.size()<i_MinLength)
	   		for (i=Vector_Update.size();i<i_MinLength;i++) Vector_Update.add(" ");//确保长度与录入框的个数一样
   		}
   i=0;
%>

<SCRIPT LANGUAGE="JavaScript">
<!--
function keyfun()
{
	document.onkeydown=keypresscheck;
  function keypresscheck(){
			var instring="";
 			instring+=window.event.keyCode;
      if(instring=="13")
    {
      press_add("0102detail_bridge.jsp");
      }
  	}
  	return;
	}
//-->
</SCRIPT>


          <tr>
            <td width="300"> 

              <table width="100%" align="center" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt11" align="center" width="220" height="20">序列号起</td>
                  <td class="pt11" align="center" width="80">数量</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td> 
                    <input type="text" name="class_id" size="29" onFocus="keyfun()"  value=<%=charType.UnicodeToGB((String)Vector_Update.elementAt(i++))%>>
                  </td>
                  <td> 
                    <input type="text" name="quantity" size="10" onFocus='next(this)'  value=<%=charType.UnicodeToGB((String)Vector_Update.elementAt(i++))%>>
                  </td>
                </tr>
              </table>
          </td>
        </tr>
      </table>      
<b bgcolor="#FFFFFF" class="pt9"><font color="#0000FF">输入序列号后，如果直接按回车则跳过数量自动添加，如果按TAB键就可修改数量</font></b>
<%
   Vector_temp = new Vector();
   Vector_temp.add("明细品类号");
   Vector_temp.add("明细数量");

   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   
   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
   SplitDisplay_Tmp1.setRowPerPage(500);
   SplitDisplay_Tmp1.setShowButton(0);
   SplitDisplay_Tmp1.setDeletePage("0102detail_bridge.jsp");
   SplitDisplay_Tmp1.setAddPage("0102detail_bridge.jsp");
   SplitDisplay_Tmp1.setUpdatePage("0102detail_bridge.jsp");
   SplitDisplay_Tmp1.setReturnPage("0102detail_bridge.jsp");
   SplitDisplay_Tmp1.setScrollPage("010201.jsp");
   //SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
   //以上display的显示做准备
   SplitDisplay_Tmp1.Display();
%>
<input type="button" onfocus=clickbutton(this)  name='b_back' class='pt9' value='返回(Alt+R)' Onclick='press_return("0102detail_bridge.jsp")'><BR>
               
      </form>
</body>  
</html>  
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>

