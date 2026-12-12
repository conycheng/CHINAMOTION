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
	AprilDisplay AprilDisplay_010403 = new AprilDisplay();
	AprilDisplay_010403.Showcg001_010403(response, out);
%>

<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center"> 
    <td class="pt11blue">采购定单明细修改<br>
      <form method="post" action="" name="form1" onsubmit="return Purchase()">
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9">
          <%
Vector Vector_list = new Vector();
if ("POST".equalsIgnoreCase((String)request.getMethod())){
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
	   //new add
	   String ST_Col1 = new String();
	   String ST_Col2 = new String();
	   String ST_Num = new String();
	   ST_Col1 = "";
	   ST_Col2 = "";
	   Vector Vector_col1 = new Vector();
	   Vector Vector_col2 = new Vector();
	   Hashtable Hashtable_old = new Hashtable();
	   Hashtable_old =(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
	   if (Hashtable_old!=null) {
	   			Vector_col1 =  (Vector)Hashtable_old.get(new Integer(0));
	   			Vector_col2 =  (Vector)Hashtable_old.get(new Integer(1));
	   			if (Vector_col1!=null) { ST_Col1 = (String)Vector_col1.elementAt(0); }
	   			if (Vector_col2!=null) { ST_Num = (String)Vector_col2.elementAt(Vector_col2.size() -1 );  ST_Col2 = String.valueOf(Integer.valueOf(ST_Num).intValue()+1);  }
	   			//String ST_Value1="1";
	   			//ST_Value1=String.valueOf(Integer.valueOf(ST_Num).intValue()+1);
	   }		
	   Vector_list.add(ST_Col1);  // i=0
	   Vector_list.add(ST_Col2);  // i=1	
	   for (int i=2;i<i_Input_Value_Length;i++)  Vector_list.add(""); //确保不空,页面调用Vector的数据不会错! 
	}
}
int j=0;
%>
          <tr bgcolor="#FFFFFF" align="center"> 
            <td height="28" colspan="4"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9" align="center">
                <tr bgcolor="#FFFFFF"> 
                  <td align="left" width="16%">单号:</td>
                  <td align="left" width="34%"> 
                    <input type="text" name="dan_hao" size="20" class="pt9" readonly=true  onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
                  </td>
                  <td align="left" width="15%">明细序号</td>
                  <td align="left" width="35%"> 
                    <input type="text" name="detail_sn" size="20" class="pt9" readonly=true  onfocus="next(this)" value="<%=(String)Vector_list.elementAt(j++)%>">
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
            	<input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" Onclick=fNextStep("010403_bridge.jsp") class="pt11">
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