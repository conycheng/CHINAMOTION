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
<script language="javascript" src="../../../zth2.js"></script>
<%
	AprilDisplay AprilDisplay_4444 = new AprilDisplay();
	AprilDisplay_4444.Showcg001_4444(response, out);
%>
<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center"> 
    <td class="pt11blue">采购定单<br>
      <form method="post" action="" name="form1" onsubmit="return Purchase()">
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9">
<%
int i=0;  	
Vector Vector_overall= new Vector();
if ("POST".equals(request.getMethod())){
	  if("Modify".equals((String)request.getParameter("Hidden_Button"))) {
	    session.setAttribute("Current_Act","Modify");
	  }else{
	    session.setAttribute("Current_Act","New");
	  }
	  if (St_ReviewPage.equals("444_bridge.jsp")) {
	  	Vector_overall=(Vector)session.getAttribute("overall");
	  }
	  if (St_ReviewPage.equals("444477.jsp")) {
	  	Vector_overall=(Vector)session.getAttribute("overall");
	  }	  	
}	
int i_Head_Value_Length=9;  	
if (Vector_overall==null) {
		Vector_overall=new Vector();
		for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");
}
i=0;
%>        
          <tr bgcolor="#FFFFFF"> 
            <td align="right"> 
              <div align="right">制单人: </div>
            </td>
            <td align="left"> 
            <%
            		String ST_ZhiDanRen=(String)Vector_overall.elementAt(i);
            %>
            <%=ST_ZhiDanRen%>
            </td>
             <%i++;%>
            <td align="right"> 
              <div align="right">单号:</div>
            </td>
            <td align="left"> 
            <%
            		String ST_DanHao=(String)Vector_overall.elementAt(i);
            %>
            <%=ST_DanHao%>
            </td>
             <%i++;%>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right" width="16%"> 
              <div align="right">到货仓库ID:</div>
            </td>
            <td align="left" width="24%"> 
              <input type="text" name="textfield2" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i)%>">
            </td>
            <%i++;%>
            <td align="right" width="19%"> 
              <div align="right">供货商ID:</div>
            </td>
            <td align="left" width="41%"> 
              <input type="text" name="textfield3" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i)%>">
            </td>
            <%i++;%>
          </tr>
          <tr bgcolor="#FFFFFF">
            <td align="right" width="16%">到货日期:</td>
            <td align="left" width="24%"> 
              <input type="text" name="textfield4" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i)%>">
            </td>
            <%i++;%>
            <td align="right" width="19%">合同号:</td>
            <td align="left" width="41%"> 
              <input type="text" name="textfield5" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i)%>">
            </td>
            <%i++;%>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right" width="16%"> 
              <div align="right">采购总量:</div>
            </td>
            <td align="left" width="24%"> 
              <input type="text" name="textfield7" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i)%>">
            </td>
            <%i++;%>
            <td align="left" width="19%"> 
              <div align="right">采购总金额:</div>
            </td>
            <td align="left" width="41%"> 
              <input type="text" name="textfield8" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i)%>">
            </td>
            <%i++;%>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right" height="68" width="16%">其他说明:</td>
            <td align="left" colspan="3" height="68"> 
              <textarea name="textfield6" cols="65" class="pt9" onfocus="next(this)"><%=(String)Vector_overall.elementAt(i)%></textarea>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="center"> 
            <td height="28" colspan="4">日期格式为：2000-12-31 </td>
        </tr>
        </table>
        <br>
        <br>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr align="center"> 
            <td align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_next" value="下一步(F4)" class="pt11"  onClick=fNextStep("444477.jsp")>
              <input type="button" onfocus=clickbutton(this) name="b_exit" value="退出(F12)" class="pt11" onClick=href()>
              <input type="hidden" name="textfield0" value="<%=ST_ZhiDanRen%>">
              <input type="hidden" name="textfield1" value="<%=ST_DanHao%>">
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
