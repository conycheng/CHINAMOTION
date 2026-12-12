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

<link rel="stylesheet" href="/cms/ebms.css" type="text/css">
</head>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture" >
<form name="form1" method="post" action="">
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td> <font color="#000000"><b class="pt11"><font color="#0000FF">公 司 编 码 
        登 记 表</font></b></font> <br>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#330099">
          <tr> 
            <td>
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
                <tr bgcolor="#FFFFFF"> 
                  <td width="83" align="right" class="pt9">公司编码(号):</td>
                  <td height="20" class="pt9" align="left" width="169"> 
                    <input type="text" name="textfield" onfocus="next(this)" size="26" value="<%=(String)Vector_list.elementAt(j++)%>" class="pt9" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="公司编码(号)">
                  </td>
                  <td width="83" align="right" class="pt9">上级公司编号:</td>
                  <td height="20" class="pt9" width="172"> 
                    <input type="text" name="textfield2" size="26" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="83" align="right" class="pt9">公司名称:</td>
                  <td colspan="3" class="pt9" align="left"> 
                    <input type="text" name="textfield3" size="69" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" class="pt9" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="公司名称">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="83" align="right" class="pt9">公司地址:</td>
                  <td class="pt9" colspan="3" align="left"> 
                    <input type="text" name="textfield4" size="69" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" class="pt9" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="公司地址">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="83" align="right" class="pt9">公司级别:</td>
                  <td class="pt9" width="169" align="left"> 
                    <select name="select" size="1" onFocus="next(this)" class="pt9">
                    <%String ST_select1=(String)Vector_list.elementAt(j++);%>
                      <option value="1" <%=ST_select1.equals("1")?"selected":""%>>一级</option>
                      <option value="2" <%=ST_select1.equals("2")?"selected":""%>>二级</option>
                      <option value="3" <%=ST_select1.equals("3")?"selected":""%>>三级</option>
                      <option value="4" <%=ST_select1.equals("4")?"selected":""%>>四级</option>
                    </select>
                  </td>
                  <td align="right" width="83" class="pt9">公司电话:</td>
                  <td align="left" width="172" class="pt9"> 
                    <input type="text" name="textfield5" size="26" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" class="pt9" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="公司电话">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="83" align="right" class="pt9">公司传真:</td>
                  <td class="pt9" align="left" width="169"> 
                    <input type="text" name="textfield6" size="25" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" class="pt9" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="公司传真">
                  </td>
                  <td class="pt9" align="right" width="83">公司EMAIL:</td>
                  <td class="pt9" align="left" width="172"> 
                    <input type="text" name="textfield7" size="26" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" class="pt9">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="83" align="right" class="pt9">备注:</td>
                  <td class="pt9" colspan="3" align="left">
                    <textarea name="textfield8" cols="58" rows="3"><%=(String)Vector_list.elementAt(j++)%></textarea>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_submit" value="提交(F2)" onfocus=clickbutton(this) Onclick=CheckAllValid("0203_bridge.jsp") class="pt11">
        <input type="button" name="b_back" value="返回(Alt+R)" onfocus=clickbutton(this) Onclick="javascript:history.back()" class="pt11">
        <input type="hidden" name="Hidden_Button" value="<%=(String)request.getParameter("Hidden_Button")%>">
<%
String ST_temp=new String("");
ST_temp=(String)request.getParameter("Hidden_Check");
%>
        <input type="hidden" name="Hidden_Check" value="<%=ST_temp==null?"":ST_temp%>">
      </td>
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

<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>
<% 
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%> 