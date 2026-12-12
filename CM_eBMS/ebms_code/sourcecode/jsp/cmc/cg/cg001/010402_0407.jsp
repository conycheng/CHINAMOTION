<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
<%@ page contentType="text/html; charset=gb2312" %>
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
<html>

<head>

<title>采购定单</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="../../../ebms.css">

</head>

<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../zth3.js"></script>
<script language="javascript" src="../../../zth2.js"></script>

<%
	AprilDisplay AprilDisplay_010402 = new AprilDisplay();
	AprilDisplay_010402.Showcg001_010402(response, out);
%>

<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center"> 
    <td class="pt11blue">采购定单修改<br>
      <form method="post" action="" name="form1" onsubmit="return Purchase()">
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9">
<%
Vector Vector_list = new Vector();
if ("POST".equalsIgnoreCase((String)request.getMethod())){
	int i_Input_Value_Length=16;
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
            <td align="right"> 
              <div align="right">单号:</div>
            </td>
            <td align="left">
            <input type="text" name="dan_hao" size="20" class="pt9" readonly=true onfocus="next(this)"  value="<%=(String)Vector_list.elementAt(j++)%>">
             </td>
            <td align="right"> 
              <div align="right">到货仓库:</div>
            </td>
            <td align="left">
              <input type="text" name="textfield2" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right" width="16%"> 
              <div align="right">供货商:</div>
            </td>
            <td align="left" width="24%">
              <input type="text" name="textfield3" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
            </td>
            <td align="right" width="19%"> 
              <div align="right">到货日期:</div>
            </td>
            <td align="left" width="41%">
              <input type="text" name="textfield4" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right" width="16%">合同号:</td>
            <td align="left" width="24%">
              <input type="text" name="textfield5" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
            </td>

            <td align="right" width="19%">采购总量:</td>
            <td align="left" width="41%">
              <input type="text" name="textfield7" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
            </td>

          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right" width="16%"> 
              <div align="right">采购总金额:</div>
            </td>
            <td align="left" width="24%">
              <input type="text" name="textfield8" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
            </td>

            <td align="left" width="19%"> 
              <div align="right"></div>
            </td>
            <td align="left" width="41%">&nbsp; </td>

          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right" height="68" width="16%">其他说明:</td>
            <td align="left" colspan="3" height="68"> 
              <textarea name="textfield6" cols="65" class="pt9" onfocus="next(this)"><%=(String)Vector_list.elementAt(j++)%></textarea>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="center"> 
            <td height="28" colspan="4"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9" align="center">
                <tr bgcolor="#FFFFFF">
                  <td align="left" width="16%">作废否:</td>
                  <td align="left" width="34%">
                  <input type="text" name="zuo_fei_fou" size="20" class="pt9" readonly=true onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                  <td align="left" width="15%">制单人:</td>
                  <td align="left" width="35%">
                  <input type="text" name="zhi_dan_ren" size="20" class="pt9" readonly=true onfocus="next(this)"  value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td align="left" width="16%">品类号: </td>
                  <td align="left" width="34%"> 
                    <input type="text" name="class_id" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                  <td align="left" width="15%">数量:</td>
                  <td align="left" width="35%"> 
                    <input type="text" name="quantity" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td align="left" width="16%">单价:</td>
                  <td align="left" width="34%"> 
                    <input type="text" name="sin_price" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                  <td align="left" width="15%">价格保护:</td>
                  <td align="left" width="35%"> 
                    <input type="text" name="protect_price" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td align="left" width="16%">帐期:</td>
                  <td align="left" width="34%"> 
                    <input type="text" name="account_date" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                  <td align="left" width="15%">有效期:</td>
                  <td align="left" width="35%"> 
                    <input type="text" name="validdate" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                </tr>
              </table>
            </td>
          <tr bgcolor="#FFFFFF" align="center"> 
            <td height="28" colspan="4">日期格式为：2000-12-31 </td>
        </table>
        <br>
        <br>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr align="center"> 
            <td align="center"> 
            	<input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" Onclick=submitform("010402_bridge.jsp") class="pt11">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick="javascript:history.back()">
				<input type="hidden" name="Hidden_Button" value="<%=(String)request.getParameter("Hidden_Button")%>">
<%
String ST_temp=new String("");
ST_temp=(String)request.getParameter("Hidden_Check");
%>
        		<input type="hidden" name="Hidden_Check" value="<%=ST_temp==null?"":ST_temp%>">              
            </td>
          </tr>
          <tr align="center"> 
            <td align="center">&nbsp;</td>
          </tr>
          <tr align="center"> 
            <td> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
          </tr>
        </table>

      </form>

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