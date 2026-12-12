<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
<%@ page contentType="text/html; charset=gb2312" %>
<%@ 
		page import="client.cm.ebms.cmc.share.*"
%>
<%
if (!LoginCheck.isTruely(request,response))  return;
%>

<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css" type="text/css">
</head>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>


<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture" >
<form name="form1" method="post" action="010102.jsp">
<table width="527" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center">   
      <td> <font color="#000000"><b class="pt11"><font color="#0000FF">仓 库 资 料 
        管 理</font></b></font> <br>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#330099">
          <tr> 
            <td >
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
  
<%
Vector Vector_list = new Vector();
if ("POST".equals((String)request.getMethod())){       
	int i_Input_Value_Length=9;
	if ("update".equals((String)request.getParameter("Hidden_Button"))){
		 SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);    
		 SplitDisplay_Tmp1.setModifyRecord();
	   Vector_list=(Vector)session.getAttribute("cm.ebms.cmc.UpdateOldValue");         //存放待修改记录的数据
	
	   if (Vector_list==null) {
			  Vector_list=new Vector();
				for (int i=0;i<i_Input_Value_Length;i++) Vector_list.add("");      //确保不空,页面调用Vector的数据不会错!   		
		 }
	}
	else{
	   for (int i=0;i<i_Input_Value_Length;i++) Vector_list.add("");      //确保不空,页面调用Vector的数据不会错!   		
	}
}
int j=0;
%>     
               <tr align="center" bgcolor="#FFFFFF"> 
                  <td width="58" class="pt9" align="right">仓库编号:</td>
                  <td width="100" class="pt9" align="left"> 
                    <input type="text" name="textfield" size="15" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="仓库编号">
                  </td>
                  <td colspan="2" class="pt9" align="right">仓库名称:</td>
                  <td width="112" class="pt9" align="left"> 
                    <input type="text" name="textfield2" size="16" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="仓库名称">
                  </td>
                  <td width="56" class="pt9" align="right">级别:</td>
                  <td width="115" class="pt9" align="left"> 
                    <select name="select" size="1" onfocus="next(this)">
                    <%String ST_select1=(String)Vector_list.elementAt(j++);%>
                      <option value="1" <%=ST_select1.equals("1")?"selected":""%>>一级</option>
                      <option value="2" <%=ST_select1.equals("2")?"selected":""%>>二级</option>
                      <option value="3" <%=ST_select1.equals("3")?"selected":""%>>三级</option>
                      <option value="4" <%=ST_select1.equals("4")?"selected":""%>>四级</option>
                      <option value="5" <%=ST_select1.equals("5")?"selected":""%>>五级</option>
                      <option value="6" <%=ST_select1.equals("6")?"selected":""%>>六级</option>
                    </select>                       
                  </td>
                </tr>
                <tr align="center" bgcolor="#FFFFFF"> 
                  <td class="pt9" width="58" align="right">地点:</td>
                  <td colspan="4" class="pt9" align="left"> 
                    <input type="text" name="textfield4" size="45" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                  <td class="pt9" width="60" align="right">所属地区:</td>
                  <td class="pt9" width="115" align="left"> 
                    <input type="text" name="textfield5" size="17" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr align="center" bgcolor="#FFFFFF"> 
                  <td class="pt9" width="58" align="right">仓库属性:</td>
                  <td colspan="2" class="pt9" align="left"> 
                    <select name="select2" size="1" onFocus="next(this)">
                    <%
                      String ST_select2=(String)Vector_list.elementAt(j++);
                      ST_select2=(ST_select2.equals("总仓"))?"1":"2";
                    %>
                      <option value="1" <%=ST_select2.equals("1")?"selected":""%>>总仓</option>
                      <option value="2" <%=ST_select2.equals("2")?"selected":""%>>分仓</option>
                    </select>
                  </td>
                  <td class="pt9" width="60" align="right">建仓时间:</td>
                  <td class="pt9" width="112" align="left"> 
                    <input type="text" name="textfield7" size="16" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="date" CM_EBMS_CMC_Title="建仓时间">
                  </td>
                  <td class="pt9" width="56" align="right">电话:</td>
                  <td class="pt9" width="115" align="left"> 
                    <input type="text" name="textfield8" size="17" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr align="center" bgcolor="#FFFFFF"> 
                  <td class="pt9" width="58" align="right"> 
                    <p>&nbsp;</p>
                    <p>备注:</p>
                    <p>&nbsp;</p>
                  </td>
                  <td colspan="6" class="pt9" align="left"> 
                    <textarea name="textfield9" cols="66" rows="3" class="pt9" onfocus="next(this)"><%=(String)Vector_list.elementAt(j++)%></textarea>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <span class="pt11">
        <input type="button" name="b_submit" value="提交(F2)" onfocus=clickbutton(this) Onclick=CheckAllValid("0102_bridge.jsp") class="pt11">
        <input type="button" name="b_back" value="返回(Alt+R)" onfocus=clickbutton(this) Onclick="javascript:history.back()" class="pt11">
        <input type="hidden" name="Hidden_Button" value="<%=(String)request.getParameter("Hidden_Button")%>">
<%
String ST_temp=new String("");
ST_temp=(String)request.getParameter("Hidden_Check");
%>
        <input type="hidden" name="Hidden_Check" value="<%=ST_temp==null?"":ST_temp%>">
        </span> </td>
    </tr>
  </table>
</form>  

<%
if ("update".equals((String)request.getParameter("Hidden_Button"))){
%>
		<script language="javascript">
			form1.textfield.readOnly=true;
			form1.textfield2.focus();
		</script>
<%
}
else{
%>
		<script language="javascript">
			form1.textfield.focus();
		</script>
<%
}
%>

<p align="center"><font size="+6"> </font></p>
</body>
</html>

<% 
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
