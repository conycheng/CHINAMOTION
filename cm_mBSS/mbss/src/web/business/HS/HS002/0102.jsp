<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<link rel="stylesheet" href="/ebssds.css" type="text/css">
<form name="form1" method="post" action="">
  <div align="center"></div>
  <table width="75%" border="0" cellspacing="1" cellpadding="1" class="bluetable">
    <tr bgcolor="#FFFFFF"> 
      <td bgcolor="#FFFFFF" colspan="8"> 
        <div align="center">呆坏帐处理</div>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td bgcolor="#FFFFFF">&nbsp;</td>
      <td bgcolor="#FFFFFF">帐单标识</td>
      <td bgcolor="#FFFFFF">客户名称</td>
      <td bgcolor="#FFFFFF">金额</td>
      <td bgcolor="#FFFFFF">帐期</td>
      <td bgcolor="#FFFFFF">帐单状态</td>
      <td bgcolor="#FFFFFF">所属地区</td>
      <td bgcolor="#FFFFFF">备注</td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td bgcolor="#FFFFFF"> 
        <div align="center"> 
          <input type="checkbox" name="checkbox2" value="checkbox">
        </div>
      </td>
      <td bgcolor="#FFFFFF">0001</td>
      <td bgcolor="#FFFFFF">张三</td>
      <td bgcolor="#FFFFFF">300</td>
      <td bgcolor="#FFFFFF">2002/09</td>
      <td bgcolor="#FFFFFF">欠费</td>
      <td bgcolor="#FFFFFF">&nbsp;</td>
      <td bgcolor="#FFFFFF">&nbsp;</td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="center" colspan="8"> 
        <input type="button" name="Button" value="转为呆帐" onClick="window.location.href='HS002.0103.screen'">
        <input type="button" name="Button2" value="转为坏帐" onClick="window.location.href='HS002.0103.screen'">
      </td>
    </tr>
  </table>
</form>
