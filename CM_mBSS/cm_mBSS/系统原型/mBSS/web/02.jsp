<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>


<%@ taglib uri="/WEB-INF/waftags.tld" prefix="waf" %>

<jsp:useBean
  id="listFeeObj"
  class="cm.mbss.view.PaymentHelper"
  scope="request"
/>

<p class="petstore_title">客户的费用清单:</p>

<waf:extract id="listFeeObj"
             scope="request"
             property="getUserList"
             destinationScope="request"
             destinationId="pageresults">
   <waf:extract_parameter parameter="gsm_no" />
   <waf:extract_parameter parameter="start" default="0" type="int"/>
   <waf:extract_parameter parameter="count" default="7" type="int"/>
   <waf:extract_parameter arg="en_US" type="java.lang.String"/>
</waf:extract>

<waf:extract id="pageresults" scope="request" property="getList"
destinationScope="request" destinationId="extractedCollection" />

<waf:extract id="pageresults" scope="request" property="hasNextPage"
destinationScope="request" destinationId="hasNext" />

<waf:extract id="pageresults" scope="request"
property="hasPreviousPage" destinationScope="request"
destinationId="hasPrevious" />
<form name="form1" action="01.do">
<table border="0"
       width="100%"
       cellpadding="1"
       cellspacing="0">
<tr>
<td bgcolor="#808080">

<table width="100%"
       cellspacing="0" 
       cellpadding="2" 
       border="1" 
       bgcolor="#FFFFFF">
       <tr><td>费用项目</td><td> 金额 </td><td>实际交纳金额</td></tr>
<waf:list collectionId="extractedCollection" 
          scope="request"><tr><td class="petstore_listing">
          <input type="checkbox" name="fee_type" value="<waf:listItem property="user" />">
          <waf:listItem property="user" />
          </td><td>
			<waf:listItem property="passwd" />
			</td>
			<td>
			<input type="text" name=<waf:listItem property="user" /> value=<waf:listItem property="passwd" /> >
			</td>
			</tr></waf:list>
</table>
<div align="center">
	<input type="submit" name="submit11" value="确认》">
</div>
</td>
</tr>
</table>
</form>

<div align="right">
<p class="petstore_listing"><waf:bool id="hasPrevious" scope="request">
  <waf:true>
    <waf:link href="product.screen">
      <waf:queryParameter name="category_id"><waf:parameter name="category_id" /></waf:queryParameter>

      <waf:queryParameter name="start"><jsp:getProperty
name="pageresults" property="startOfPreviousPage" /></waf:queryParameter>

      <waf:queryParameter name="count"><jsp:getProperty
name="pageresults" property="size" /></waf:queryParameter>

      <waf:linkContent>Previous</waf:linkContent>
    </waf:link>
  </waf:true>
</waf:bool>

<waf:bool id="hasNext" scope="request">
  <waf:true>
    <waf:link href="product.screen">
      <waf:queryParameter name="category_id">
      <waf:parameter name="category_id" />
      </waf:queryParameter>

      <waf:queryParameter name="start"><jsp:getProperty
name="pageresults" property="startOfNextPage" /></waf:queryParameter>

      <waf:queryParameter name="count"><jsp:getProperty
name="pageresults" property="size" /></waf:queryParameter>

      <waf:linkContent>Next</waf:linkContent>
    </waf:link>
  </waf:true>
</waf:bool></p>
</div>
