<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html;charset=gb2312" %>

<form action="search.screen">
<table bgcolor="#FFFFFF" width="100%" cellpadding="0" 
cellspacing="0" border="0">
<tr>
<td width="60%" align="right">

<applet Code=apTabMenu Archive=apTabMenu.jar Width=100% Height=25>
<param name="Copyright" value="Apycom Software - www.apycom.com">
<param name="bottomLine" value="false">
<param name="pressedItem" value="6">
<param name="tabType" value="4"> 
<param name="backColor" value="ccff99">
<param name="tabColor" value="eeffdd">
<param name="tabHighColor" value="77aa88">
<param name="borderColor" value="336644">
<param name="fontColor" value="444422">
<param name="fontHighColor" value="fffff0">
<param name="shadowColor" value="e0e0e0"> 
<param name="shadowHighColor" value="222266"> 
<param name="font" value="Arial,12,1">
<param name="menuItems" value="
    {Home,main.screen,_self}
    {Payment,01.screen,_self}
    {Query,query.screen,_self}
    {Report,product.screen,_self}
    
">
</applet>
</td>
        <td width="40%" align="right">
       <waf:bool id="j_signon" scope="session">
  	<waf:true><a href="signoff.do">ÍË³ö</a></waf:true>
  	<waf:false><a href="signon.screen">µÇÂ¼</a></waf:false>
	</waf:bool>
        ||
        <a href="changelocale.do?locale=zh_CN">´óÂ½</a>
        &nbsp;<a href="changelocale.do?locale=zh_HK">Ïã¸Û</a>
</td>
</tr>

</table>
</form>