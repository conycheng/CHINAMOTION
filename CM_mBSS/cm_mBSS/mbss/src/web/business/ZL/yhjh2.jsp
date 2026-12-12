<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
</head>

<body text="#000000">
<form method="post" action="" name="form1">
  <span class=pt12green>优惠计划</span><br>
  <br>
  <table width="70%" border="0" cellspacing="1" cellpadding="1" class=bluetable>
    <tr bgcolor="#FFFFFF"> 
      <td>优惠计划编号:</td>
      <td>
        <input type="text" name="textfield" size="10">
      </td>
      <td>服务包编号:</td>
      <td>
        <input type="text" name="textfield2" size="10">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td>所有角色:</td>
      <td> 
        <input type="checkbox" name="checkbox3"  class="pt9" onFocus="next(this)" onClick=chk_js()  >
      </td>
      <td>角色选择:</td>
      <td>
        <input type="text" name="textfield3" size="10">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td>单价:</td>
      <td>
        <input type="text" name="textfield5" size="10">
      </td>
      <td>开始时间:</td>
      <td>
        <input type="text" name="textfield4" size="10">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td>起始数量:</td>
      <td>
        <input type="text" name="textfield6" size="10">
      </td>
      <td>结束时间:</td>
      <td>
        <input type="text" name="textfield12" size="10">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td>结束数量:</td>
      <td>
        <input type="text" name="textfield7" size="10">
      </td>
      <td>组号:</td>
      <td>
        <input type="text" name="textfield13" size="10">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td>数量单位:</td>
      <td>
        <input type="text" name="textfield8" size="10">
      </td>
      <td rowspan="4"> 备注: </td>
      <td rowspan="4"> 
        <textarea name="SALE_PLAN_DESC" cols="30" class="pt9" rows="5" onFocus="next(this)"></textarea>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td>折扣金额:</td>
      <td>
        <input type="text" name="textfield9" size="10">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td>折扣率:</td>
      <td>
        <input type="text" name="textfield10" size="10">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td>最高折扣:</td>
      <td>
        <input type="text" name="textfield11" size="10">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td>&nbsp;</td>
      <td>&nbsp;</td>
      <td>&nbsp;</td>
      <td>&nbsp;</td>
    </tr>
  </table>
    <br>
    <br>
  <table width="520" border="0" cellspacing="0" cellpadding="0">

          <tr align="center"> 

            
      <td> 
        <input type="button" name="b_submit" value="确定(F2)" onClick=CheckAllValid("ZL.yhjh4.screen")>
        <input type="reset" name="b_reset" value="重填(Alt+R)" >
      </td>
          </tr>
        </table>
      </form>

</body>
</html>


