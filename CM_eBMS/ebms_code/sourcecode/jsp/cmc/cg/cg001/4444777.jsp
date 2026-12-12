<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：		格式：有关如何做前端的实例
Designed：		深圳润迅信息技术有限公司eBMS项目组
Parameter：	   无
Author：			刘文锋
Updated：		
Date：				2001-3-20
Remark:			第一阶段注意套用格式,并把页面调通,有一些需要各个人自己去修改,在第二阶段需要各
						个人自己添加XML的DTD文档资料和一些SERVLET文件,在第三阶段需要各个人与EJB联调
-->
<%@ include file="../../../commom.inc"%>
<%@ page contentType="text/html;charset=gb2312" %>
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
<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage=new String("");
	St_ReviewPage = XiTong_Value.getPageName();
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
	AprilDisplay AprilDisplay_4444777 = new AprilDisplay();
	AprilDisplay_4444777.Show_fNextPrevBackHref(response, out);
	AprilDisplay_4444777.Show_Turnto(response, out);
%>

<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center"> 
    <td class="pt11blue" height="23">采购定单<br>
      <form method="post" action=""  name="form1">
        <table width="520" border="0" cellspacing="1" cellpadding="1" class="pt9" align="center">

<%
if (("POST".equals(request.getMethod())) && (St_ReviewPage.equals("444477.jsp"))){
	  Vector Vector_overall=(Vector)session.getAttribute("overall");
	  int i=0;  
%>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">制单人: </td>
            <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
            <%i++;%>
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
				session.setAttribute("overall",Vector_overall);
}
else{
%>   
<%
if (("POST".equals(request.getMethod())) && (St_ReviewPage.equals("4444777_bridge.jsp"))){
	  Vector Vector_overall=(Vector)session.getAttribute("overall");
	  int i=0;  
%> 
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">制单人: </td>
            <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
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
            <td align="left" width="37%"></td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">到货仓库ID:</td>
            <td align="left" width="34%"></td>
            <td align="left" width="13%">供货商ID:</td>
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
if (("POST".equals(request.getMethod())) && (St_ReviewPage.equals("444477.jsp"))){
   Hashtable Hashtable_new=(Hashtable)session.getAttribute("Hashtable_save");
   if (Hashtable_new==null) {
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
   							session.setAttribute("Hashtable_save",Hashtable_new);		
}
else{
%>    
<%
if (("POST".equals(request.getMethod())) && (St_ReviewPage.equals("4444777_bridge.jsp"))){
   Hashtable Hashtable_new=(Hashtable)session.getAttribute("Hashtable_save");
   if (Hashtable_new==null) {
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
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt11"  onClick=fNextStep("4444777_bridge.jsp")>
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick=fPrevStep("444477.jsp")>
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
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
