<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ taglib uri="/WEB-INF/waftags.tld" prefix="waf" %>

<jsp:useBean
  id="listsourceObj1"
  class="cm.mbss.view.ListHelp"
  scope="request"
/>



<waf:extract id="listsourceObj1"
             scope="request"
             property="getUserList"
             destinationScope="request"
             destinationId="pageresults">
   <waf:extract_parameter parameter="category_id" />
   <waf:extract_parameter parameter="start" default="0" type="int"/>
   <waf:extract_parameter parameter="count" default="7" type="int"/>
   <waf:extract_parameter arg="en_US" type="java.lang.String"/>
</waf:extract>

<waf:list collectionId="pageresults" scope="request">
   <waf:listItem columnId="0" />-- <waf:listItem columnId="1" /><br>
</waf:list>
	
<!--
<APPLET code=com.objectplanet.gui.Table height=200 
	id=Table_Dispatch1 width=400 VIEWASTEXT 
	archive="com.objectplanet.gui.Table.jar">
	<PARAM NAME="columnwidth" VALUE="200,180">
	<PARAM NAME="columnalignment" VALUE="left, left">
	<PARAM NAME="columntype" VALUE="text, number">
	<PARAM NAME="filterwildcard" VALUE="">
	<PARAM NAME="" VALUE="">
	
	
	<PARAM NAME="columncount" VALUE="2">
	<PARAM NAME="header" VALUE="ÓÃ»§Ãû , ÃÜÂë">
	<PARAM NAME="selectionmode" VALUE="single">
	<PARAM NAME="filterbaron" VALUE="true">
	<PARAM NAME="totalrowon" VALUE="true">
	<PARAM NAME="progressivefilteron" VALUE="true">
	<param name=locale value="zh, cn">

	</APPLET>-->