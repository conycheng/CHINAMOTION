<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<form name="form1" method="post" action="">
<p><span class="pt12screen">请选择客户产品类型进行更改</span></p>
  <table width="60%" border="0" cellspacing="1" cellpadding="3" align="center" class="bluetable" bgcolor="#FFFFFF">
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>客户姓名</td>
      <td width="25%" nowrap>&nbsp;</td>
      <td width="15%" align="right" nowrap>产 品 类 型</td>
      <td width="25%" nowrap> 
        <select name="select">
        </select>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>服务号码</td>
      <td width="25%" nowrap>&nbsp;</td>
      <td width="15%" align="right" nowrap>服 务 状 态</td>
      <td width="25%" nowrap>&nbsp;</td>
    </tr>
    <tr align="center" class="pt9color" bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>资费套餐</td>
      <td width="25%" nowrap><font color="E68F00"> 
        <input type="password" name="textfield282">
        </font></td>
      <td width="15%" align="right" nowrap>套餐限制时间</td>
      <td width="25%" nowrap> 
        <input type="password" name="textfield222">
      </td>
    </tr>
    <tr align="center" class="pt9color" bgcolor="#FFFFFF">
      <td width="15%" align="right" nowrap>优惠计划</td>
      <td width="25%" nowrap><font color="E68F00">
        <input type="text" name="textfield283">
        </font></td>
      <td width="15%" align="right" nowrap>优惠限制时间</td>
      <td width="25%" nowrap>
        <input type="text" name="textfield223">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td height="28" align="center" colspan="4" nowrap> 
        <input type="button" name="b_submit" value="确定(F2)" class="button" onClick=CheckAllValid("ggjbzl.do")>
        <input type="button" name="button32" value="重填(Alt+R)" class="button">
        <input type="button" name="Submit2" value="返回(F6)" class="button" onClick="Javascript:history.back()">
      </td>
    </tr>
  </table>
  </form>

