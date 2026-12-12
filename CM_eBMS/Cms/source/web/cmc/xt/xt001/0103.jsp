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
      <td> <font color="#000000"><b class="pt11"><font color="#0000FF">供 货 商 资 
        料 管 理</font></b></font> <br>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#330099">
          <tr> 
            <td height="120"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
<%
Vector Vector_list = new Vector();
if ("POST".equals((String)request.getMethod())){       
	int i_Input_Value_Length=8;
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
                  <td class="pt9" width="81" bgcolor="#FFFFFF" align="right"> 
                    供货商编号:</td>
                  <td class="pt9" width="87" align="left"> 
                    <input type="text" name="textfield" class="pt9" size="12" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="供货商编号">
                  </td>
                  <td class="pt9" width="30" bgcolor="#FFFFFF" align="right"> 
                    级别:</td>
                  <td class="pt9" width="76" align="left"> 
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
                  <td class="pt9" width="62" bgcolor="#FFFFFF" align="right"> 
                    名称:</td>
                  <td class="pt9" width="180" align="left"> 
                    <input type="text" name="textfield3" size="28" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="名称">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" bgcolor="#FFFFFF" align="right" width="81"> 
                    地址:</td>
                  <td class="pt9" colspan="3" align="left"> 
                    <input type="text" name="textfield4" size="30" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="地址">
                  </td>
                  <td class="pt9" width="62" bgcolor="#FFFFFF" align="right"> 
                    法人代表:</td>
                  <td class="pt9" align="left" width="180"> 
                    <input type="text" name="textfield5" size="28" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="法人代表">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" bgcolor="#FFFFFF" align="right" width="81"> 
                    联系人:</td>
                  <td class="pt9" align="left" width="87"> 
                    <p> 
                      <input type="text" name="textfield6" size="12" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="联系人">
                    </p>
                    </td>
                  <td class="pt9" colspan="2" bgcolor="#FFFFFF" align="right"> 
                    联系电话:</td>
                  <td class="pt9" colspan="2" align="left"> 
                    <input type="text" name="textfield7" size="38" class="pt9" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="联系电话">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" bgcolor="#FFFFFF" align="right" width="81"> 
                    <p>&nbsp;</p>
                    <p>备注:</p>
                    <p>&nbsp;</p>
                  </td>
                  <td class="pt9" colspan="5" align="left"> 
                    <textarea name="textfield8" cols="70" class="pt9" rows="3" onfocus="next(this)"><%=(String)Vector_list.elementAt(j++)%></textarea>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_submit" value="提交(F2)" onfocus=clickbutton(this) Onclick=CheckAllValid("0103_bridge.jsp") class="pt11">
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
			form1.select.focus();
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