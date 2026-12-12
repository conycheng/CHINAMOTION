<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ taglib uri="/WEB-INF/waftags.tld" prefix="waf" %>


<table border="0"
       width="100%"
       cellpadding="1"
       cellspacing="0">

<tr>
<td bgcolor="#336666" class="petstore_title" align="center">
<font color="#FFFFFF">公司新闻</font>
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
		<a href=#>新闻一</a>
	</td>
	</tr>
	</table>
</td>
</tr>

<tr>
<td bgcolor="#336666" class="petstore_title" align="center">
<font color="#FFFFFF">营业点信息</font>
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
		<a href=#>本点号码</a>
	</td>
	</tr>
	</table>
</td>
</tr>
<waf:bool id="j_signon" scope="session">
  <waf:true>
<tr>
<td bgcolor="#336666" class="petstore_title" align="center">
<font color="#FFFFFF">个人信息</font>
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
		<%=session.getAttribute("j_signon_username")%>
	</td>
	</tr>
	</table>
</td>
</tr>
  </waf:true>
</waf:bool>

</table>
