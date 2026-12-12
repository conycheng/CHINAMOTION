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
      <td> <font color="#000000"><b class="pt11"><font color="#0000FF">专 柜 资 料 
        管 理</font></b></font> <br>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#330099">
          <tr> 
            <td height="120"> 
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

                <tr bgcolor="#FFFFFF" align="center"> 
                  <td width="80" bgcolor="#FFFFFF" class="pt9" align="right"> 
                    专柜编号:</td>
                  <td width="80" class="pt9" align="left"> 
                    <input type="text" name="textfield" size="11" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="专柜编号">
                  </td>
                  <td colspan="2" bgcolor="#FFFFFF" class="pt9" align="right"> 
                    <div width="70">专柜名称:</div>
                  </td>
                  <td colspan="3" class="pt9" align="left"> 
                    <input type="text" name="textfield2" size="19" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="专柜名称">
                  </td>
                  <td width="57" bgcolor="#FFFFFF" class="pt9" align="right"> 
                    级别:</td>
                  <td width="76" class="pt9" align="left">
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
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td bgcolor="#FFFFFF" class="pt9" width="80" align="right"> 
                    专柜业主名称:</td>
                  <td colspan="6" class="pt9" align="left"> 
                    <input type="text" name="textfield4" size="42" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="专柜业主名称">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" width="57" align="right"> 
                    所属地区:</td>
                  <td class="pt9" width="76" align="left"> 
                    <input type="text" name="textfield5" size="10" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td width="80" bgcolor="#FFFFFF" class="pt9" align="right"> 
                    电话:</td>
                  <td colspan="2" class="pt9" align="left"> 
                    <input type="text" name="textfield6" size="16" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                  <td colspan="2" bgcolor="#FFFFFF" class="pt9" align="right"> 
                    柜长工号: </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="center" width="1">&nbsp; 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" align="left" width="83"> 
                    <input type="text" name="textfield7" size="17" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" width="57" align="right"> 
                    柜长姓名:</td>
                  <td class="pt9" width="76" align="left">&nbsp; </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td bgcolor="#FFFFFF" class="pt9" width="80" align="right"> 
                    专柜属性:</td>
                  <td colspan="2" class="pt9" align="left"> 
                    <div width="60">
                    <select name="select2" size="1" onFocus="next(this)">
	                    <%
	                      String ST_select2=(String)Vector_list.elementAt(j++);
	                      ST_select2=(ST_select2.equals("自营"))?"1":"2";
	                    %>
                        <option value="1" <%=ST_select2.equals("1")?"selected":""%>>自营</option>
                        <option value="2" <%=ST_select2.equals("1")?"selected":""%>>加盟</option>
                      </select>
                    </div>
                  </td>
                  <td colspan="2" bgcolor="#FFFFFF" class="pt9" align="right"> 
                    <div width="70">建柜时间:</div>
                  </td>
                  <td class="pt9" width="1" align="center">&nbsp; </td>
                  <td class="pt9" align="left" width="83"> 
                    <input type="text" name="textfield10" size="17" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="date" CM_EBMS_CMC_Title="建柜时间">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" width="57" align="right"> 
                    员工数:</td>
                  <td class="pt9" width="76" align="left"> 
                    <input type="text" name="textfield11" size="10" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="plusnum" CM_EBMS_CMC_Title="员工数">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td bgcolor="#FFFFFF" class="pt9" width="80" align="right">地点: 
                  </td>
                  <td colspan="8" height="28" class="pt9" align="left"> 
                    <input type="text" name="textfield12" size="69" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="地点">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td bgcolor="#FFFFFF" class="pt9" width="80" align="right"> 
                    <p>&nbsp;</p>
                    <p>备注</p>
                    <p>&nbsp;</p>
                  </td>
                  <td colspan="8" class="pt9" align="left"> 
                    <textarea name="textfield13" cols="66" rows="4" class="pt9" onfocus="next(this)"><%=(String)Vector_list.elementAt(j++)%></textarea>
                  </td>          
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_submit" value="提交(F2)" onfocus=clickbutton(this) Onclick=CheckAllValid("010202_bridge.jsp") class="pt11">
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

<p align="center"><font size="+6"> </font></p>
</body>
</html>
<% 
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
