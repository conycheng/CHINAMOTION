<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		李富雄
Updated：		
Date：			2001-03-28
-->

<%@ page language="java" contentType="text/html; charset=gb2312" %>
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
	SystemOprate SystemOprate_login=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_login.getXiTongValue();
	String ST_MoveOut=XiTong_Value.getDTDStoreIdValue();
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<html>
<head>
<title>商品调拨(调出)单</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle"> 
      
    <td> 
      <p><b class="pt11"><font color="#0000FF">商品调拨（调往分仓）</font></b> <br>
      </p>
      <form method="post" action="" name="form1">
                        <table width="300" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" height="35">调拨单号最后3位：</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="left">
                    <input type="text" name="sto_no" size="3" maxlength=3 onFocus="next(this)"   CM_EBMS_CMC_Check="onlynum" CM_EBMS_CMC_Title="调拨单号">
                  </td>
                </tr>
				<tr> 
                  <td bgcolor="#FFFFFF" class="pt9" width="100" align="right" height="35">调出地点：</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="left" width="200">
                  	<%=ST_MoveOut%>
                    <input type="hidden" name="dc" size="20"  value=<%=ST_MoveOut%> onFocus="next(this)"  CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="调出地点">
                  </td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="right" height="35">调入地点：</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="left">
                    <input type="text" name="dr" size="20" class=bigfont onFocus="next(this)" CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="调入地点">
                  </td>
                </tr>
                <tr>
                  <td bgcolor="#FFFFFF" class="pt9" align="right" height="35">调拨原因：</td>
                  <td bgcolor="#FFFFFF" class="pt9" align="left"> 
                    <textarea name="dy" cols="20"  onFocus="next(this)"></textarea>
                  </td>
                </tr>

              </table>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_next" value="下一步(F4)"  OnFocus=clickbutton(this) OnClick=CheckAllValid("0902.jsp") class="pt11">
        <input type="button" name="b_back" value="返回(Alt+R)"  class="pt11" OnFocus=clickbutton(this) OnClick=href("index.jsp")>
      </form>
      <p>&nbsp; </p>
      </td>
    </tr>
  </table>
</body></html>
<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
	SplitDisplay SplitDisplay_tmp1 = new SplitDisplay (request, response);
	SplitDisplay_tmp1.ClearSession();
%>
