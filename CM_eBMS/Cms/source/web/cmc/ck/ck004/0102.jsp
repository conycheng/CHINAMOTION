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
%>

<%
if ("POST".equals(request.getMethod())){
   if ("0101.jsp".equals(St_ReviewPage)){
      String ST_sn=(String)request.getParameter("sn");
      String ST_pers_userid=(String)request.getParameter("pers_userid");
      String ST_jzsj=(String)request.getParameter("jzsj");
      String ST_lrsj=(String)request.getParameter("lrsj");
      String ST_jydd=(String)request.getParameter("jydd");
      
      Vector Vector_temp=new Vector();
      Vector_temp.add((String)ST_sn);
      Vector_temp.add((String)ST_pers_userid);
      Vector_temp.add((String)ST_jzsj);
      Vector_temp.add((String)ST_lrsj);
      Vector_temp.add((String)ST_jydd);
      session.setAttribute("cm.ebms.cmc.overall",Vector_temp);
   }
}
%>
<%
   Vector Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
   int i=0;
	 int i_Head_Value_Length=5;//i_Head_Value_Length的初试化数值要各个人自己设定
   if (Vector_overall==null){
   		Vector_overall=new Vector();
   		for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");//确保不空,页面调用Vector的数据不会错!
   		}   
   i=0;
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


<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr>
      <td>
      <form name="form1" method="post" action="0103.jsp">
  
      <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" class="pt11">
        <tr align="center"> 
          <td height="25" colspan="2"><b><b><span class="pt11blue">损 益</span></b><span class="pt11blue"> 
            单</span></b><span class="pt11blue"> 输 入</span></td>
        </tr>
        <tr> 
          <td height="25">损益单号: <%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
          <td height="25">制单人: <%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
        </tr>
        <tr> 
          <td height="25">录入时间: <%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
          <td height="25">记帐时间： <%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
        </tr>
        <tr> 
          <td height="25">交易地点: <%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
          <td height="25"></td>
        </tr>
      </table>
      <%
   Vector Vector_Update=(Vector)session.getAttribute("cm.ebms.cmc.UpdateOldValue");//存放待修改记录的数据
	 
	 
	 int i_Input_Value_Length=3;//i_Input_Value_Length的初试化数值要各个人自己设定,要根据下面的输入框设定!!!
	
   if (Vector_Update==null) {
		  Vector_Update=new Vector();
   		for (i=0;i<i_Input_Value_Length;i++) 
     {
        if (i==1)
            Vector_Update.add("1");//确保不空,页面调用Vector的数据不会错!   		  
        else
            Vector_Update.add("");//确保不空,页面调用Vector的数据不会错!   		
     }
   		}
   else{
	   	if (Vector_Update.size()<i_Input_Value_Length)
	   		for (i=Vector_Update.size();i<i_Input_Value_Length;i++) Vector_Update.add(" ");//确保长度与录入框的个数一样
   		}
   i=0;
%>

        
      <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
        <tr> 
          <td bgcolor="#FFFFFF" class="pt9" align="center" height="20">品类号/批次码</td>
          <td bgcolor="#FFFFFF" align="center" class="pt9">数量</td>
          <td bgcolor="#FFFFFF" align="center" class="pt9">原因</td>
        </tr>
        <tr> 
          <td bgcolor="#FFFFFF" class="pt9" align="center" height="20"> 
            <input type="text"  onfocus="next(this)" name="plm" size="15"  value="<%=charType.UnicodeToGB((String)Vector_Update.elementAt(i++))%>"   CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="品类号/批次码">
          </td>
          <td bgcolor="#FFFFFF" align="center"> 
            <input type="text"  onfocus="next(this)" name="sl" size="8" value="<%=charType.UnicodeToGB((String)Vector_Update.elementAt(i++))%>"   CM_EBMS_CMC_Check="onlynum" CM_EBMS_CMC_Title="数量">
          </td>
          <td bgcolor="#FFFFFF" align="center"> 
            <input type="text"  onfocus="next(this)" name="yy" size="35"  value="<%=charType.UnicodeToGB((String)Vector_Update.elementAt(i++))%>" >
          </td>
        </tr>
        <tr align="center"> 
          <td bgcolor="#FFFFFF" class="pt11" align="center" height="40" colspan="4">&nbsp; 
          </td>
        </tr>
      </table>

      <%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
   Vector Vector_temp = new Vector();
   Vector_temp.add("品类号");
   Vector_temp.add("数量");
   Vector_temp.add("原因");

   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");

   //以下display的显示做准备   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
   SplitDisplay_Tmp1.setRowPerPage(500);
   SplitDisplay_Tmp1.setShowButton(0);
   SplitDisplay_Tmp1.setDeletePage("0102bridge.jsp");
   SplitDisplay_Tmp1.setAddPage("0102bridge.jsp");
   SplitDisplay_Tmp1.setUpdatePage("0102bridge.jsp");
   SplitDisplay_Tmp1.setReturnPage("0102bridge.jsp");
   SplitDisplay_Tmp1.setScrollPage("0102.jsp");

   //SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
   //以上display的显示做准备
   
   SplitDisplay_Tmp1.Display();
%>

      <table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
        <tr align="center"> 
          <td> 
            <input type="button"  onfocus=clickbutton(this)   name="b_next"  value="下一步(F4)" 
<%
			Hashtable Hashtable_save=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
      if ((Hashtable_save==null) || (Translation.Hashtable_ColToRow(Hashtable_save).size()<=0)){
        System.out.println(" disabled=true ");
        out.print(" disabled=true ");
  		  }
%>                         
            onclick=submitform("0102submit.jsp") class="pt11">
            <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onclick=parenthref("indexout.jsp") class="pt11">
          </td>
        </tr>
      </table>

</form>
</body>
</html>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);//
	SystemOprate_Tmp1.ResetSystemParameter();//href("0701.jsp")
%>
