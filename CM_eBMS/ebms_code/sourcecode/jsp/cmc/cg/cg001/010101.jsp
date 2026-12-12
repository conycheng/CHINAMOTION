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

<%
	AprilDisplay AprilDisplay_010101 = new AprilDisplay();
	AprilDisplay_010101.Show_fNextPrevBackHref(response, out);
	AprilDisplay_010101.Show_Turnto(response, out);
%>

<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td class="pt11blue" height="23">采购定单<br>

      <form method="post" action=""  name="form1">
        <table width="520" border="0" cellspacing="1" cellpadding="1" class="pt9" align="center">

<%
if (("POST".equals(request.getMethod())) && ("01010324.jsp".equals((String)session.getAttribute("Submit_Page")))){
	  Vector Vector_overall=(Vector)session.getAttribute("overall");
	  int i=0;  

%>
        
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">制单人: </td>
            <td align="left" width="34%"></td>
            <td align="left" width="13%">单号:</td>
            <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
            
            <%
            int iii;
            iii=i;
            i++;
            %>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">
              <input type="hidden" name="QUERY_VALUE" value=<%=(String)Vector_overall.elementAt(0)%>>
              到货仓库ID:</td>
            <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
            <%i++;%>
            <td align="left" width="13%">供货商ID:</td>
            <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
            <%i++;%>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">到货日期:</td>
            <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
            <%i++;%>
            <td align="left" width="13%">合同号:</td>
            <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
            <%i++;%>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">采购总量:</td>
            <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
            <%i++;%>
            <td align="left" width="13%">总金额:</td>
            <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
            <%i++;%>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">其他说明: </td>
            <td align="left" colspan="3"><%=(String)Vector_overall.elementAt(i)%></td>
<%
}
else{
%>    
<%
if (("POST".equals(request.getMethod())) && ("010102.jsp".equals((String)session.getAttribute("Submit_Page")))){
	  Vector Vector_overall=(Vector)session.getAttribute("overall");
	  int i=0;  

%>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">制单人: </td>
            <td align="left" width="34%"></td>
            <td align="left" width="13%">单号:</td>
            <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
            <%i++;%>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">到货仓库ID:</td>
            <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
            <%i++;%>
            <td align="left" width="13%">供货商ID:</td>
            <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
            <%i++;%>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">到货日期:</td>
            <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
            <%i++;%>
            <td align="left" width="13%">合同号:</td>
            <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
            <%i++;%>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">采购总量:</td>
            <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
            <%i++;%>
            <td align="left" width="13%">总金额:</td>
            <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
            <%i++;%>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">其他说明: </td>
            <td align="left" colspan="3"><%=(String)Vector_overall.elementAt(i)%></td>
<%
}
else {
%>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">制单人: </td>
            <td align="left" width="34%"></td>
            <td align="left" width="13%">单号:</td>
            <td align="left" width="37%"> </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">到货仓库:</td>
            <td align="left" width="34%"></td>
            <td align="left" width="13%">供货商:</td>
            <td align="left" width="37%"></td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">到货日期:</td>
            <td align="left" width="34%"></td>
            <td align="left" width="13%">合同号:</td>
            <td align="left" width="37%"></td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">采购总量:</td>
            <td align="left" width="34%"></td>
            <td align="left" width="13%">总金额:</td>
            <td align="left" width="37%"></td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">其他说明: </td>
            <td align="left" colspan="3"></td>   
<%
	}
}
%>                 
          </tr>
        </table>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" bgcolor="#003399">
          <tr> 
            <td>
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" width="70">品类号 </td>
                  <td class="pt9" width="70">品类名称</td>
                  <td class="pt9" width="70">数量</td>
                  <td class="pt9" width="70">单价</td>
                  <td class="pt9" width="70">价格保护</td>
                  <td class="pt9" width="70">帐期</td>
                  <td class="pt9" width="70">有效期</td>
                </tr>

<%
if ("POST".equals(request.getMethod()) && "01010324.jsp".equals((String)session.getAttribute("Submit_Page"))){
   Hashtable Hashtable_new=(Hashtable)session.getAttribute("Hashtable_save");
   if (Hashtable_new==null) {
%>
	<script language="javascript">
		alert("请输入采购明细单");		
		turnto("01010324.jsp");
	</script>
<% 
		session.setAttribute("Submit_Page","010101.jsp");
		return;  
   }
   Vector Vector_Tmp1=new Vector();
   Integer Int_j=new Integer(0);
   Vector_Tmp1=(Vector)Hashtable_new.get((Integer)Int_j);
   for (int j=0;j<Vector_Tmp1.size();j++){  
      int count=0;
      Integer IN_Count=new Integer(count);   
%>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
                  </td>
                  <%count++;IN_Count=new Integer(count);%>
                  <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
                  </td>
                  <%count++;IN_Count=new Integer(count);%>                  
                  <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
                  </td>
                  <%count++;IN_Count=new Integer(count);%>
                  <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
                  </td>
                  <%count++;IN_Count=new Integer(count);%>
                  <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
                  </td>
                  <%count++;IN_Count=new Integer(count);%>
                  <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
                  </td>
                  <%count++;IN_Count=new Integer(count);%>
                  <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
                  </td>
                </tr>
<%
   }
}
else{
%>    
<%
if (("POST".equals(request.getMethod())) && ("010102.jsp".equals((String)session.getAttribute("Submit_Page")))){
	  Vector Vector_overall=(Vector)session.getAttribute("overall");
   Hashtable Hashtable_new=(Hashtable)session.getAttribute("Hashtable_save");
   if (Hashtable_new==null) {
%>
	<script language="javascript">
		alert("请输入采购明细单");		
		turnto("01010324.jsp");
	</script>
<% 
		session.setAttribute("Submit_Page","010101.jsp");
		return;  
   }
   Vector Vector_Tmp1=new Vector();
   Integer Int_j=new Integer(0);
   Vector_Tmp1=(Vector)Hashtable_new.get((Integer)Int_j);
   for (int j=0;j<Vector_Tmp1.size();j++){  
      int count=0;
      Integer IN_Count=new Integer(count);  
%>
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
                  </td>
                  <%count++;IN_Count=new Integer(count);%>
                  <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
                  </td>
                  <%count++;IN_Count=new Integer(count);%>                  
                  <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
                  </td>
                  <%count++;IN_Count=new Integer(count);%>
                  <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
                  </td>
                  <%count++;IN_Count=new Integer(count);%>
                  <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
                  </td>
                  <%count++;IN_Count=new Integer(count);%>
                  <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
                  </td>
                  <%count++;IN_Count=new Integer(count);%>
                  <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
                  </td>
                </tr>
<%
  }
}
else {
%>

                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9"> 
                  </td>
                  <td class="pt9"> 
                  </td>                  
                  <td class="pt9">
                  </td>
                  <td class="pt9">
                  </td>
                  <td class="pt9">
                  </td>
                  <td class="pt9">
                  </td>
                  <td class="pt9">
                  </td>
                </tr>
<%
  }
}
%>                                 
              </table>
            </td>
          </tr>
        </table>
        <br>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr align="center">
            <td align="center">
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt11"  onClick=fNextStep("010102.jsp")>
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick=fPrevStep("01010324.jsp")>
            </td>
          </tr>
          <tr align="center"> 
            <td align="center"> &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</td>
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
	session.setAttribute("Submit_Page","010101.jsp");
%>
