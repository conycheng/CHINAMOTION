<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%--
 % $Id: mylist.jsp,v 1.5 2001/10/25 03:52:30 ro89390 Exp $
 % Copyright 2001 Sun Microsystems, Inc. All rights reserved.
 % Copyright 2001 Sun Microsystems, Inc. Tous droits r้งธerv้งธ.
--%>

<%--
 %   Displays the pet favorites of the user. The favorites list
 %   can be included in any web page. Currently it is included in
 %   the cart screen, when the customer has the opportunity to
 %   add more items just before checkout.
--%>


<%@ page contentType="text/html;charset=gb2312" %>
<%@ taglib uri="/WEB-INF/tld/waftags.tld" prefix="waf" %>



<table border="0"
       width="100%"
       cellpadding="1"
       cellspacing="0">
<tr>
<td bgcolor="#336666" class="petstore_title" align="center">
<font color="#FFFFFF">ธ๖ะิปฏะลฯข</font>
</td>
</tr>
<tr>
<td bgcolor="#336666">

<table border="0" 
       width="100%" 
       cellpadding="5" 
       cellspacing="1">
<tr>
<td bgcolor="#FFFFFF" class="petstore">

<waf:bool id="j_signon" scope="session">
  <waf:true>
  
  ฤใบรฃบ<%=session.getAttribute("j_signon_username")%>
  	
  </waf:true>
</waf:bool>
</td>
</tr>
</table>
</td>
</tr>
</table>
