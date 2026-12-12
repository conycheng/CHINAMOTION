<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<link rel="stylesheet" href="/ebssadfssd.css" type="text/css">
<form name="form1" method="post" action="">
  <p align="center">呆坏帐查询</p>
  <div align="center"></div>
  <table width="86%" border="0" cellspacing="1" cellpadding="1" class="bluetable">
    <tr bgcolor="#FFFFFF"> 
      <td> 
        <div align="right">请输入帐期 </div>
      </td>
      <td> 
        <input type="text" name="textfield">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td> 
        <div align="right">查询帐单种类</div>
      </td>
      <td> 
        <select name="select">
          <option>呆帐</option>
          <option>坏帐</option>
        </select>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td> 
        <div align="right">所属地区</div>
      </td>
      <td> 
        <select name="select">
          <option>深圳</option>
          <option>广州</option>
        </select>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td colspan="2"> 
        <div align="center"> 
          <input type="button" name="b_next" value="下一步" onClick="window.location.href='HS002.0202.screen'">
        </div>
      </td>
    </tr>
  </table>
</form>
