<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html;charset=gb2312" %>
<%@ taglib uri="/WEB-INF/tld/waftags.tld" prefix="waf" %>
<jsp:useBean id="browseSession" class="cm.util.BrowseSession" scope="session"></jsp:useBean>

<link rel="stylesheet" href="../../js_css/ebss.css" type="text/css">
 <form name="form1" method="post" action="">
        <table width="96%" border="0" cellspacing="1" cellpadding="0" align="center">
          <tr> 
            <td align="center"> 
              <div align="center">
          <p><span class="pt12green">退费</span><br>
          </p>
          <table width="70%" border="0" class="bluetable" cellspacing="1" cellpadding="1">
            <tr bgcolor="#FCF9EB"> 
              <td width="32%" align="right" bgcolor="#FCF9EB">请输入用户服务号码：</td>
              <td width="68%"> 
                <input type="text" name="custNo" mbss_Title="用户服务号码" mbss_Check="notnull" value="<%= browseSession.getAttribute("custNo")%>">
                <input type="hidden" name="type">
              </td>
            </tr>
          </table>
                <table width="70%" border="0" cellspacing="0" cellpadding="0">
                  
                </table>
              </div>
            </td>
          </tr>
     		<tr> 
                    <td align="center"> <br>
                      <input type="submit" name="b_next" value="下一步(F4)" class="button" onClick="CheckAllValid('backfee.do')">
                <input type="submit" name="b_next2" value="重填(Alt+R)" class="button">
                <br>
                    </td>
                  </tr>
        </table>
        <br>
      </form>