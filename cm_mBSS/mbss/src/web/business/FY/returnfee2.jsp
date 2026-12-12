<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html;charset=gb2312" %>
<%@ taglib uri="/WEB-INF/tld/waftags.tld" prefix="waf" %>
<jsp:useBean id="browseSession" class="cm.util.BrowseSession" scope="session"></jsp:useBean>

<%@page import="cm.util.*" %>
<%
//Resultobj result = (Resultobj)browseSession.getAttribute("resultNo");
//out.print(result.getStatus());
%>
<link rel="stylesheet" href="../../js_css/ebss.css" type="text/css">
<form name="form1" method="post" action="">
        <table width="96%" border="0" cellspacing="1" cellpadding="0" align="center">
          <tr> 
            <td align="center"> 
        <div align="center">
          <p class="pt12green">退费</p>
          <p><br>
          </p>
          <table width="90%" border="0" class="bluetable" cellspacing="1" cellpadding="1">
            <tr bgcolor="#FCF9EB"> 
                    <td width="32%"> 
                      <div align="right">用户服务号码：</div>
                    </td>
                    <td width="68%"> 
                      <%=browseSession.getAttribute("custNo")%><input type="hidden" name="type2">
                    </td>
                  </tr>
                  <tr bgcolor="#FCF9EB"> 
                    <td width="32%"> 
                      <div align="right">可退费用金额：</div>
                    </td>
                    <td width="68%"> 
                      250.12元</td>
                  </tr>
                  <tr bgcolor="#FCF9EB"> 
                    <td width="32%"> 
                      <div align="right">实际退费金额：</div>
                    </td>
                    <td width="68%"> 
                      <input type="text" name="textfield2">
                      元</td>
                  </tr>
                </table>
                <table width="90%" border="0" cellspacing="0" cellpadding="0">
                  <tr> 
                    <td align="center"> <br>
                      <input type="submit" name="b_next" value="下一步(F4)" class="button" >
                      <input type="button" name="b_previous" value="上一步(F6)" class="button" onclick=javascript:window.location.href="FY.returnfee.screen">
                      <br>
                    </td>
                  </tr>
                </table>
                <br>
              </div>
            </td>
          </tr>
        </table>
        <br>
      </form>