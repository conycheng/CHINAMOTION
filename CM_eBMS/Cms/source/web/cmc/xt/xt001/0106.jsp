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
<form name="form1" method="post" action="">
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td> <font color="#000000"><b class="pt11"><font color="#0000FF">业 务 对 象 
        登 记 单</font></b></font> <br>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#330099">
          <tr> 
            <td>
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
<%
Vector Vector_list = new Vector();
if ("POST".equals((String)request.getMethod())){       
	int i_Input_Value_Length=10;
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
                  <td width="68" class="pt9" align="right">对象帐号:</td>
                  <td colspan="5" class="pt9" align="left"> 
                    <input type="text" name="textfield32" size="66" class="pt9" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" width="68"> 
                    <p>对象编号:</p>
                  </td>
                  <td class="pt9" align="left" width="111"> 
                    <input type="text" name="textfield" size="15" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="对象编号">
                  </td>
                  <td class="pt9" align="right" width="52">级别:</td>
                  <td class="pt9" align="left" width="49"> 
                    <select name="select" size="1" onfocus="next(this)">
                    <%String ST_select1=(String)Vector_list.elementAt(j++);%>
                      <option value="1" <%=ST_select1.equals("1")?"selected":""%>>grade1</option>
                      <option value="2" <%=ST_select1.equals("2")?"selected":""%>>grade2</option>
                      <option value="3" <%=ST_select1.equals("3")?"selected":""%>>grade3</option>
                      <option value="4" <%=ST_select1.equals("4")?"selected":""%>>grade4</option>
                      <option value="5" <%=ST_select1.equals("5")?"selected":""%>>grade5</option>
                    </select>
                  </td>
                  <td width="72" class="pt9" align="right">名称:</td>
                  <td class="pt9" align="left" width="149"> 
                    <input type="text" name="textfield3" size="21" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" width="68">地址:</td>
                  <td colspan="3" class="pt9" align="left"> 
                    <input type="text" name="textfield4" size="35" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                  <td class="pt9" align="right" width="72">法人代表:</td>
                  <td class="pt9" align="left" width="149"> 
                    <input type="text" name="textfield5" size="21" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" width="68">联系人:</td>
                  <td class="pt9" align="left" width="111"> 
                    <input type="text" name="textfield6" size="15" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                  <td class="pt9" align="right" width="52">性质:</td>
                  <td class="pt9" align="left" width="49"> 
                    <select name="select2" size="1" onFocus="next(this)">
                    <%String ST_select2=(String)Vector_list.elementAt(j++);%>
                      <option value="1" <%=ST_select2.equals("1")?"selected":""%>>pro1</option>
                      <option value="2" <%=ST_select2.equals("2")?"selected":""%>>pro2</option>
                    </select>
                  </td>
                  <td class="pt9" align="right" width="72">联系电话:</td>
                  <td class="pt9" align="left" width="149"> 
                    <input type="text" name="textfield52" size="21" class="pt9" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" width="68"> 
                    <p>&nbsp;</p>
                    <p>备注:</p>
                    <p>&nbsp;</p>
                  </td>
                  <td colspan="5" class="pt9" align="left"> 
                    <textarea name="textfield8" class="pt9" cols="70" rows="3" onfocus="next(this)"><%=(String)Vector_list.elementAt(j++)%></textarea>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_submit" value="提交(F2)" onfocus=clickbutton(this) Onclick=CheckAllValid("0106_bridge.jsp") class="pt11">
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
			form1.textfield32.focus();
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

<p align="center" class="pt9"><font size="+6"> </font></p>
</body>
</html>
<% 
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>  