<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
</head>
<form name="form1" method="post" >
  <p class="pt12green"><span class="pt12green">公司资料查询</span></p>
  <table width="500" border="0" cellspacing="1" cellpadding="1" class="bluetable" >
    <tr bgcolor="#FFFFFF"> 
      <td height="20" width="100" align="center">查询字段</td>
      <td align="center">逻辑条件</td>
      <td align="center">查询条件</td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td height="20" width="100" align="center"> 
        <select name="select" class="pt9">
          <option value="1">人员编号</option>
          <option value="2">人员姓名</option>
          <option value="3">身份证号</option>
        </select>
      </td>
      <td align="center"> 
        <select name="select4" class="pt9" >
          <option value="=">=</option>
          <option value="&gt;">&gt;</option>
          <option value="&gt;=">&gt;=</option>
          <option value="&lt;=">&lt;=</option>
          <option value="!=">!=</option>
        </select>
      </td>
      <td align="center"> 
        <input type="text" name="textfield3" size="36" onFocus="next(this)">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF" align="center"> 
      <td colspan="3"> 
        <input type="button" name="b_add" value="新增(F7)"  onClick=CheckAllValid("RY.gsgl2.screen")>
        <input type="button" name="b_submit2" value="确定(F2)" onClick=CheckAllValid("RY.gsgl3.screen")>
        <input type="submit" name="Submit2" value="重填(Alt+R)">
      </td>
    </tr>
  </table>
  <p class="pt12green"><br>
  </p>
</form>
</body>
</html>


