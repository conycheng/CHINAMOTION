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
      <td> <font color="#000000"><b class="pt11"><font color="#0000FF">人 员 资 料 
        登 记 表</font></b></font> <br>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#330099">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
<%
Vector Vector_list = new Vector();
if ("POST".equals((String)request.getMethod())){       
	int i_Input_Value_Length=13;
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
                  <td class="pt9" width="70" align="right">人员编号:</td>
                  <td class="pt9" width="70" align="left"> 
                    <input type="text" name="textfield0" class="pt9" size="10" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="员工编号">
                  </td>
                  <td class="pt9" width="68" align="right">姓名: </td>
                  <td class="pt9" width="60"> 
                    <input type="text" name="textfield" class="pt9" size="8" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="姓名">
                  </td>
                  <td class="pt9" width="30" align="left">性别: </td>
                  <td class="pt9" width="50" align="right"> 
                    <select name="select" onFocus="next(this)" size="1">
                    <%String ST_select1=(String)Vector_list.elementAt(j++);%>
                      <option value="男" <%=ST_select1.equals("男")?"selected":""%>>男</option>
                      <option value="女" <%=ST_select1.equals("女")?"selected":""%>>女</option>
                    </select>
                  </td>
                  <td class="pt9" width="55">出生年月: </td>
                  <td class="pt9" width="60"> 
                    <input type="text" name="textfield3" size="10" class="pt9" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" width="70" align="right">身份证号码:</td>
                  <td class="pt9" colspan="4" align="left"> 
                    <input type="text" name="textfield5" class="pt9" size="37" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                  <td class="pt9" align="right">联系电话:</td>
                  <td class="pt9" colspan="2"> 
                    <input type="text" name="textfield4" class="pt9" size="19" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" width="70" align="right">学历:</td>
                  <td class="pt9" align="left"> 
                    <select name="select2" onfocus="next(this)">
                    <%String ST_select2=(String)Vector_list.elementAt(j++);%>
                      <option value="小学" <%=ST_select2.equals("小学")?"selected":""%>>小学</option>
                      <option value="中学" <%=ST_select2.equals("中学")?"selected":""%>>中学</option>
                      <option value="高中" <%=ST_select2.equals("高中")?"selected":""%>>高中</option>
                      <option value="中专" <%=ST_select2.equals("中专")?"selected":""%>>中专</option>
                      <option value="大专" <%=ST_select2.equals("大专")?"selected":""%>>大专</option>
                      <option value="本科" <%=ST_select2.equals("本科")?"selected":""%>>本科</option>
                      <option value="硕士" <%=ST_select2.equals("硕士")?"selected":""%>>硕士</option>
                      <option value="博士" <%=ST_select2.equals("博士")?"selected":""%>>博士</option>
                      <option value="博士后" <%=ST_select2.equals("博士后")?"selected":""%>>博士后</option>
                    </select>
                  </td>
                  <td class="pt9" align="right" width="68">户口所在地:</td>
                  <td class="pt9" colspan="5"> 
                    <input type="text" name="textfield9" class="pt9" size="45" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" width="70" align="right">住址:</td>
                  <td class="pt9" colspan="7" align="left"> 
                    <input type="text" name="textfield10" class="pt9" size="70" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" width="70" align="right">岗位:</td>
                  <td class="pt9" align="left" colspan="2"> 
                    <input type="text" name="textfield7" class="pt9" size="22" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="岗位">
                  </td>
                  <td class="pt9" colspan="2" align="right">门店或仓库:</td>
                  <td class="pt9" align="left" width="52">
                    <input type="text" name="textfield12" size="7" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                  <td class="pt9" align="right">角色: </td>
                  <td class="pt9">
                    <input type="text" name="textfield13" size="10" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="角色">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" width="70" align="right"> 
                    <p>&nbsp;</p>
                    <p>备注:</p>
                    <p>&nbsp;</p>
                  </td>
                  <td class="pt9" colspan="7" align="left"> 
                    <textarea name="textfield11" class="pt9" cols="69" rows="3" onfocus="next(this)"><%=(String)Vector_list.elementAt(j++)%></textarea>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_submit" value="提交(F2)" onfocus=clickbutton(this) Onclick=CheckAllValid("0108_bridge.jsp") class="pt11">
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
			form1.textfield0.readOnly=true;
			form1.textfield.focus();
		</script>
<%
}
else{
%>
		<script language="javascript">
			form1.textfield0.focus();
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