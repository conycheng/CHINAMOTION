<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
<%@ 
		page import="client.cm.ebms.cmc.share.*,java.util.*"
%>
<%
if (!LoginCheck.isTruely(request,response))  return;
%>

<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0">  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">     
    <td> 
      <p><b class="pt11"><font color="#0000FF">角色权限登记单</font></b></p>
      <form name="form1" method="post" action="0102.jsp" >
        <table width="300" border="0" cellspacing="0" cellpadding="0" bgcolor="#0000FF">
          <tr>
            <td>
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center" height="0">
                <%
Vector Vector_list = new Vector();
if ("POST".equals((String)request.getMethod())){       
	int i_Input_Value_Length=6;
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
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right">角色编号：</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="200" height="23"> 
                    <input type="text" name="textfield" size="20" class="pt9"  onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="角色编号">
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right">上级角色编号：</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20"> 
                    <input type="text" name="textfield1" size="20" onFocus="next(this)" class="pt9" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right">角色名称：</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="19"> 
                    <input type="text" name="textfield2" size="20" onFocus="next(this)" class="pt9" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="角色名称">
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right">角色说明：</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield3" size="20" class="pt9"  onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right">级别：</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield4" size="20" class="pt9"  onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="num" CM_EBMS_CMC_Title="级别">
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right">是否区域限制：</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center"> 
                    <input type="text" name="textfield5" size="20" class="pt9"  onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="num" CM_EBMS_CMC_Title="是否区域限制">
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_submit" value="提交(F2)"  onfocus=clickbutton(this) Onclick=CheckAllValid("0103_bridge.jsp") class="pt11">
        <input type="button" name="b_exit" value="返回(F12)"    onfocus=clickbutton(this) Onclick="javascript:history.back()" class="pt11">
        <input type="hidden" name="Hidden_Button" value="<%=(String)request.getParameter("Hidden_Button")%>">        
<%
String ST_temp=new String("");
ST_temp=(String)request.getParameter("Hidden_Check");
%>
        <input type="hidden" name="Hidden_Check" value="<%=ST_temp==null?"":ST_temp%>">
		  </form>
<%
if ("update".equals((String)request.getParameter("Hidden_Button"))){
%>
		<script language="javascript">
			form1.textfield.readOnly=true;
			form1.textfield1.focus();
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
          </td>

    </tr>
  </table>
</body>
</html>
<% 
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
