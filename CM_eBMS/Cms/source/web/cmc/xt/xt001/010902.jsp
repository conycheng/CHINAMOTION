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
      <td> <font color="#000000"><b class="pt11"><font color="#0000FF">会 员 登 记 
        表</font></b></font> <br>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#330099">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
<%
Vector Vector_list = new Vector();
if ("POST".equals((String)request.getMethod())){       
	int i_Input_Value_Length=12;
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
                  <td width="130" class="pt9" align="right">会员编码(号):</td>
                  <td width="135" class="pt9" align="left"> 
                    <input type="text" name="textfield" class="pt9" size="20" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                  <td width="73" class="pt9" align="right">性别:</td>
                  <td width="45" class="pt9" align="left"> 
                    <select name="select" size="1" onfocus="next(this)">
                    <%String ST_select1=(String)Vector_list.elementAt(j++);%>   
                      <option value="M" <%=ST_select1.equals("M")?"selected":""%>>男</option>
                      <option value="F" <%=ST_select1.equals("F")?"selected":""%>>女</option>
                    </select>
                  </td>
                  <td width="60" class="pt9" align="right">年龄:</td>
                  <td width="118" class="pt9" align="left"> 
                    <input type="text" name="textfield11" size="15" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="plusnum" CM_EBMS_CMC_Title="年龄">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right">姓名:</td>
                  <td width="135" class="pt9" align="left"> 
                    <input type="text" name="textfield2" class="pt9" size="20" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="姓名">
                  </td>
                  <td width="73" class="pt9" align="right">会员类别:</td>
                  <td colspan="3" class="pt9" align="left"> 
                    <input type="text" name="textfield9" size="28" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="会员类别">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right">电话:</td>
                  <td width="135" class="pt9" align="left"> 
                    <input type="text" name="textfield3" class="pt9" size="20" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="电话">
                  </td>
                  <td width="73" class="pt9" align="right">入会时间:</td>
                  <td colspan="3" class="pt9" align="left"> 
                    <input type="text" name="textfield10" size="28" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="date" CM_EBMS_CMC_Title="入会时间">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right">卡号:</td>
                  <td width="135" class="pt9" align="left" height="28"> 
                    <input type="text" name="textfield4" class="pt9" size="20" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="卡号">
                  </td>
                  <td width="73" class="pt9" align="right">婚否</td>
                  <td width="45" class="pt9" align="left"> 
                    <p>
                      <select name="select2" size="1" onFocus="next(this)">
                      <%String ST_select2=(String)Vector_list.elementAt(j++);%>  
                        <option value="Y" <%=ST_select2.equals("Y")?"selected":""%>>是</option>
                        <option value="N" <%=ST_select2.equals("N")?"selected":""%>>否</option>
                      </select>
                    </p>
                    </td>
                  <td width="60" class="pt9" align="right"> 
                    <p>职业:</p>
                    </td>
                  <td width="118" class="pt9" align="left">
                    <input type="text" name="textfield112" size="12" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right">地址:</td>
                  <td colspan="5" class="pt9" align="left"> 
                    <input type="text" name="textfield5" class="pt9" size="69" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="地址">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right"> 
                    <p>&nbsp;</p>
                    <p>备注:</p>
                    <p>&nbsp;</p>
                  </td>
                  <td colspan="5" class="pt9" align="left"> 
                    <textarea name="textfield6" class="pt9" cols="67" rows="3" onfocus="next(this)"><%=(String)Vector_list.elementAt(j++)%></textarea>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_submit" value="提交(F2)" onfocus=clickbutton(this) Onclick=CheckAllValid("010902_bridge.jsp") class="pt11">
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

<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>
<% 
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>