<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>


<%@ taglib uri="/WEB-INF/waftags.tld" prefix="waf" %>

<jsp:useBean
  id="listsourceObj"
  class="cm.mbss.view.UserClientHelper"
  scope="session"
/>

<p class="petstore_title">User List:</p>

<waf:extract id="listsourceObj"
             scope="session"
             property="getCustomerType"
             destinationScope="request"
             destinationId="pageresults">
   
</waf:extract>
<table border="0"
       width="100%"
       cellpadding="1"
       cellspacing="0">
<tr>
<td bgcolor="#808080">
<table width="100%"
       cellspacing="0" 
       cellpadding="2" 
       border="0" 
       bgcolor="#FFFFFF">
<waf:list collectionId="pageresults" 
          scope="request"><tr><td class="petstore_listing">
<waf:listItem columnId="0" /><waf:listItem columnId="1" />
</td></tr></waf:list>
</table>
</td>
</tr>
</table>

