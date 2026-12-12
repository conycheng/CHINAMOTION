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
	AprilDisplay AprilDisplay_0101 = new AprilDisplay();
	AprilDisplay_0101.Showcg001_0101(response, out);
%>
<%
String ST_SysDate = new String("");
SLWFDate SLWFDate_tmp1 = new SLWFDate();
ST_SysDate = SLWFDate_tmp1.getStrSysDate();   
if (("POST".equals(request.getMethod())) && ("0100.jsp".equals((String)session.getAttribute("Submit_Page")))){
   AprilDisplay AprilDisplayCao = new AprilDisplay(request,response);
	 AprilDisplayCao.ClearSession();
   SplitDisplay SplitDisplayCao = new SplitDisplay(request,response,out);
   SplitDisplayCao.ClearSession();	
}	
if (St_ReviewPage.equals("indexout.jsp")||St_ReviewPage.equals("0101.jsp")||!(request.getMethod()).equals("POST")) 
{
   AprilDisplay AprilDisplayCao = new AprilDisplay(request,response);
	 AprilDisplayCao.ClearSession();
   SplitDisplay SplitDisplayCao = new SplitDisplay(request,response,out);
   SplitDisplayCao.ClearSession();	
}	
if (ST_SysDate==null) { ST_SysDate = new String("");  } 
%>

<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td class="pt11blue">采购定单<br>

      <form method="post" action="" name="form1" onsubmit="return Purchase()">
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9">
<%
if (("POST".equals(request.getMethod())) && ("01010324.jsp".equals((String)session.getAttribute("Submit_Page")))){
	  if("Modify".equals((String)request.getParameter("Hidden_Button"))) {
	    session.setAttribute("Current_Act","Modify");
	  }else{
	    session.setAttribute("Current_Act","New");
	  }
	  
	  Vector Vector_overall=(Vector)session.getAttribute("overall");
	  int i=0;  
	  	  
%>
          <tr bgcolor="#FFFFFF"> 
            <td align="right"> 
              <div align="right">制单人: </div>
            </td>
            <td align="left">&nbsp; </td>
            <td align="right"> 
              <div align="right">单号:</div>
            </td>
            <td align="left"> 
              <input type="text" name="textfield1" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i)%>">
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
<%
}
else{
%>     
          <tr bgcolor="#FFFFFF"> 
            <td align="right"> 
              <div align="right">制单人: </div>
            </td>
            <td align="left">&nbsp; </td>
            <td align="right"> 
              <div align="right">单号:</div>
            </td>
            <td align="left"> 
              <input type="text" name="textfield1" size="20" class="pt9" onfocus="next(this)">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right" width="16%"> 
              <div align="right">到货仓库ID:</div>
            </td>
            <td align="left" width="24%"> 
              <input type="text" name="textfield2" size="20" class="pt9" onfocus="next(this)">
            </td>
            <td align="right" width="19%"> 
              <div align="right">供货商ID:</div>
            </td>
            <td align="left" width="41%"> 
              <input type="text" name="textfield3" size="20" class="pt9" onfocus="next(this)">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF">
            <td align="right" width="16%">到货日期:</td>
            <td align="left" width="24%"> 
              <input type="text" name="textfield4" size="20" class="pt9" onfocus="next(this)" value="<%=ST_SysDate%>">
            </td>
            <td align="right" width="19%">合同号:</td>
            <td align="left" width="41%"> 
              <input type="text" name="textfield5" size="20" class="pt9" onfocus="next(this)">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right" width="16%"> 
              <div align="right">采购总量:</div>
            </td>
            <td align="left" width="24%"> 
              <input type="text" name="textfield7" size="20" class="pt9" onfocus="next(this)">
            </td>
            <td align="left" width="19%"> 
              <div align="right">采购总金额:</div>
            </td>
            <td align="left" width="41%"> 
              <input type="text" name="textfield8" size="20" class="pt9" onfocus="next(this)">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align='center' colspan=2>
              <input type=radio name="sale_type" value="0" onfocus="next(this)" checked>
              代销
              <input type=radio name="sale_type" value="1" onfocus="next(this)">购销
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="right" height="68" width="16%">其他说明:</td>
            <td align="left" colspan="3" height="68"> 
              <textarea name="textfield6" cols="65" class="pt9" onfocus="next(this)"></textarea>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="center"> 
            <td height="28" colspan="4">日期格式为：2000-12-31 </td>
<%
}
%>            
          </tr>
        </table>
        <br>
        <br>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr align="center"> 
            <td align="center"> 
              <input type="button" onfocus=clickbutton(this) name="b_next" value="下一步(F4)" class="pt11"  onClick=fNextStep("01010324.jsp")>
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick=href()>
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
<%
	session.setAttribute("Submit_Page","0101.jsp");
%>
