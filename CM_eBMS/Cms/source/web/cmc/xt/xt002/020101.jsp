<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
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
  <table width="532" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td> <font color="#000000"><b class="pt11"><font color="#0000FF">商 品 品 类 
        编 码 表</font></b></font> <br>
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
System.out.println("size is "+Vector_list.size());
%>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" width="67" align="right">编号:</td>
                  <td class="pt9" colspan="3">
                    <input type="text" name="textfield0" class="pt9" size="26" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="编号">
                  </td>
                  <td class="pt9" align="right" width="58">名称:</td>
                  <td class="pt9" colspan="3" align="left"> 
                    <input type="text" name="textfield" class="pt9" size="33" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="名称">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" width="67" align="right">型号规格:</td>
                  <td class="pt9" colspan="3"> 
                    <input type="text" name="textfield2" class="pt9" size="26" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="型号规格">
                  </td>
                  <td class="pt9" align="right" width="58">生产商:</td>
                  <td class="pt9" colspan="3" align="left"> 
                    <input type="text" name="textfield3" class="pt9" size="33" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="生产商">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" width="67" align="right">大类码:</td>
                  <td class="pt9" width="55" align="left"> 
                    <input type="text" name="textfield4" size="7" class="pt9" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="大类码">
                  </td>
                  <td class="pt9" width="60" align="right">类别码一: </td>
                  <td class="pt9" width="50" align="left"> 
                    <input type="text" name="textfield5" size="6" class="pt9" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="类别码一">
                  </td>
                  <td class="pt9" align="right" width="58">类别码二:</td>
                  <td class="pt9" width="75"> 
                    <input type="text" name="textfield6" size="10" class="pt9" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="类别码二">
                  </td>
                  <td class="pt9" align="right" width="57">规格码:</td>
                  <td class="pt9" width="73"> 
                    <input type="text" name="textfield7" size="10" class="pt9" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="规格码">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" width="67" align="right">备用码:</td>
                  <td class="pt9" width="55" align="left"> 
                    <input type="text" name="textfield8" class="pt9" size="7" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                  <td class="pt9" width="60" align="right">产地:</td>
                  <td class="pt9" colspan="5" align="left"> 
                    <input type="text" name="textfield9" class="pt9" size="52" onFocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="产地">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" width="67" align="right">商品条码:</td>
                  <td class="pt9" colspan="7" height="24" align="left"> 
                    <input type="text" name="textfield10" class="pt9" size="72" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" width="67" align="right">说明:</td>
                  <td class="pt9" colspan="7" align="left"> 
                    <textarea name="textfield11" class="pt9" rows="3" cols="70" onfocus="next(this)"><%=(String)Vector_list.elementAt(j++)%></textarea>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_submit" value="提交(F2)" onfocus=clickbutton(this) Onclick=CheckAllValid("020101_bridge.jsp") class="pt11">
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