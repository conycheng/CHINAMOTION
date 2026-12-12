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
	AprilDisplay AprilDisplay_444474 = new AprilDisplay();
	AprilDisplay_444474.Showcg001_444474(response, out);
	AprilDisplay_444474.Show_Turnto(response, out);
%>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
%>

<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center"> 
    <td class="pt11blue">采购定单明细修改<br>
      <form method="post" action="" name="form1" onsubmit="return Purchase()">
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9">
          <%
String[][] ArrayList=new String[1][6]; 
int pos=0;
int i,l,j,len1;
for (i=0;i<6;i++) {
	ArrayList[0][i] = new String("");
}
String ST_pos = new String("");
String ST_classid= new String("");
String ST_classidname = new String("");
if ("POST".equalsIgnoreCase((String)request.getMethod())){
	if ("update".equals((String)request.getParameter("Hidden_Button"))){
          String ST_hidden=new String("");
          ST_hidden=(String)request.getParameter("Hidden_Check");
   				ST_pos = new String("");
	        Vector Vector_Tmp=new Vector();			
					l=0;
					if (ST_hidden.length()>0){
				    j=0;
					  for (len1=0;ST_hidden.length()>0;len1++) {
						    j=ST_hidden.indexOf("||",0);
						    if (j==-1) break;
						    else {
						    	 ST_pos =	ST_hidden.substring(0,j);
				           Vector_Tmp.addElement(ST_hidden.substring(0,j));
						       ST_hidden=ST_hidden.substring(j+2,ST_hidden.length());
						    }
				    }
				  }
		      Hashtable Hashtable_new=(Hashtable)session.getAttribute("Hashtable_save");
		      if(Hashtable_new==null) {
%>
	<script language="javascript">
		alert("请输入采购明细单");		
		turnto("444477.jsp");
	</script>
<%		   
		SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
		SystemOprate_Tmp1.ResetSystemParameter();
		return;
		      }
		      Hashtable Hashtable_col=(Hashtable)Translation.Hashtable_ColToRow(Hashtable_new); 
		      ArrayList=(String[][])InvertFun.HashToArray(Hashtable_col);
					Integer Int_pos=new Integer(ST_pos);
					pos=Int_pos.intValue();
	}
}
j=0;
%>
          <tr bgcolor="#FFFFFF" align="center"> 
            <td height="28" colspan="4"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9" align="center">
                <tr bgcolor="#FFFFFF"> 
                  <td align="left" width="16%">品类号: </td>
                  <td align="left" width="34%"> 
                    <% 
                       ST_classid=(String)ArrayList[pos][j++];
                       if (ST_classid==null) { ST_classid= new String(""); }
                    %>
                    <%=ST_classid%>
                    <input type="hidden" name="class_id" size="20" class="pt9" onfocus="next(this)" value="<%=ST_classid%>">
                  </td>
                  <td align="left" width="16%">品类名称: </td>
                  <td align="left" width="34%"> 
                    <% 
                       ST_classidname=(String)ArrayList[pos][j++];
                       if (ST_classidname==null) { ST_classidname= new String(""); }
                    %>             
                    <%=ST_classidname%>     
                    <input type="hidden" name="class_id_name" size="20" class="pt9" onfocus="next(this)" value="<%=ST_classidname%>">
                  </td>  
                  </tr>                
                <tr bgcolor="#FFFFFF">                    
                  <td align="left" width="15%">数量:</td>
                  <td align="left" width="35%"> 
                    <input type="text" name="quantity" size="20" class="pt9" onfocus="next(this)" value="<%=(String)ArrayList[pos][j++]%>">
                  </td>
                  <td align="left" width="16%">单价:</td>
                  <td align="left" width="34%"> 
                    <input type="text" name="sin_price" size="20" class="pt9" onfocus="next(this)" value="<%=(String)ArrayList[pos][j++]%>">
                  </td>
                </tr>  
                <tr bgcolor="#FFFFFF"> 
                  <td align="left" width="15%">价格保护:</td>
                  <td align="left" width="35%"> 
                    <input type="text" name="protect_price" size="20" class="pt9" onfocus="next(this)" value="<%=(String)ArrayList[pos][j++]%>">
                  </td>
                  <td align="left" width="16%">帐期:</td>
                  <td align="left" width="34%"> 
                    <input type="text" name="account_date" size="20" class="pt9" onfocus="next(this)" value="<%=(String)ArrayList[pos][j++]%>">
                  </td>
                </tr>  
                <tr bgcolor="#FFFFFF">                   
                  <td align="left" width="15%">有效期:</td>
                  <td align="left" width="35%"> 
                    <input type="text" name="validdate" size="20" class="pt9" onfocus="next(this)" value="<%=(String)ArrayList[pos][j++]%>">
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
            	<input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" Onclick=fNextStep("444474_bridge.jsp") class="pt11">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick=fNextStep("444477.jsp")>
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
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>