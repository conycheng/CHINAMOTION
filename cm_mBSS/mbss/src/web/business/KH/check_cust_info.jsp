<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="inc/topjs.inc"%>
<html>
<head>
<title>MBSS</title>
<meta name="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../js_css/ebss.css" type="text/css">
</head>
<body bgcolor="#FFFFFF" text="#000000" topmargin="0" leftmargin="0">
<%@ include file="inc/head.inc"%>
<table width="100%" border="0" cellspacing="0" cellpadding="0" height="100%">
  <tr>
    <td width="128" valign="top"> 
      <%@ include file="inc/menu.inc"%>
    </td>
    <td align="center" valign="top"> 
      <p>&nbsp;</p>
      <p><br>
        <br>
        <br>
        <br>
      </p>
      <form name="form1" method="post" action="">
        <span class="px14">身份检查</span><br>
        <br>
        <table width="90%" border="0" cellspacing="1" cellpadding="0" align="center">
          <tr> 
            <td bgcolor="E68F00" height="1"><img src="img/spacer.gif" width="1" height="1"></td>
          </tr>
          <tr> 
            <td height="80"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="3" align="center" class="px14">
                <tr> 
                  <td width="40%" bgcolor="#FCF9EB" align="right">证件类型：</td>
                  <td bgcolor="#FCF9EB"> 
                    <select name="select">
                    </select>
                  </td>
                </tr>
                <tr> 
                  <td width="40%" bgcolor="#FCF9EB" align="right" class="px14">证件号码：</td>
                  <td bgcolor="#FCF9EB" class="px14">
                    <input type="text" name="textfield">
                  </td>
                </tr>
                <tr> 
                  <td height="28" bgcolor="#FCF9EB" align="center" colspan="2"> 
                    <input type="submit" name="Submit" value="确定" class="button">
                    <input type="submit" name="Submit3" value="重填" class="button">
                    <input type="submit" name="Submit2" value="取消" class="button">
                  </td>
                </tr>
              </table>
            </td>
          </tr>
          <tr> 
            <td bgcolor="E68F00" height="1"><img src="img/spacer.gif" width="1" height="1"></td>
          </tr>
        </table>
      </form>
      
    </td>
  </tr>
</table>
<%@ include file="inc/buttomjs.inc"%>
<table width="100%" border="0" cellspacing="0" cellpadding="0" height="40" class="pt9">
  <tr>
    <td width="128" bgcolor="#990000">&nbsp;</td>
    <td align="center" width="652"> 
      <table width="90%" border="0" cellspacing="0" cellpadding="0" bgcolor="#999999">
        <tr>
          <td height="2"></td>
        </tr>
      </table>
      <br>
      Copy right 润迅移动事业部 2002<br>
      <br>
      <br>
      <br>
    </td>
  </tr>
</table>
</body>
</html>


