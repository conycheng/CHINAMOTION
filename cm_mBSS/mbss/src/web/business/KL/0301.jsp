<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<form method="post" action="" name="form1" onsubmit="return Purchase()">

<table width="520" border="0" cellspacing="0" cellpadding="0" align="center"   class="pt9">
  <tr align="center" height=40>
      <td class="pt11blue"><b><font color="#FF3333">需调拨信息查询 </font></b></td>
    </tr>
</table>

	   <br>
       <br>

  <table width=520 border="0" cellspacing="1" cellpadding="1" class="pt11"   align="center"  bgcolor="#003399"  class="pt9" >
    <tr bgcolor="#FFFFFF" align="center"> 
      <td colspan="2" height="13" >查询字段</td>
      <td width="95" height="13">逻辑条件</td>
      <td colspan="2" height="13">查询条件</td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td colspan="2" align="center"> 
        <select name="select1" class="pt9" onfocus="next(this)">
          <option value="1" selected>卡段</option>
          <option value="2">卡号</option>
          <option value="3">MODECODE</option>
          <option value="4">入库单号</option>
        </select>
      </td>
      <td width="95" align="center"> 
        <select name="select2" class="pt9" onfocus="next(this)">
          <option value="between" selected>between</option>
          <option value="&lt;=">&lt;=</option>
          <option value="=">=</option>
          <option value="&gt;">&gt;</option>
          <option value="&gt;=">&gt;=</option>
          <option value="!=">!=</option>
        </select>
      </td>
      <td colspan="2" align="center"> 
        <input type="text" name="select3" size="36" onfocus="next(this)"  CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="查询条件">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td colspan="2" align="center">调拨单序号:</td>
      <td width="95" align="center">
        <input type="text" name="textfield" size="12">
      </td>
      <td align="center" width="113">调入地点:</td>
      <td align="center" width="170">
        <input type="text" name="dr" size="18" class="pt9"   onFocus="next(this)"  cm_ebms_cmc_check="notnull" cm_ebms_cmc_title="调入地点">
      </td>
    </tr>
  </table>

        <br>
  <br>

 <table width=100% border="0" cellspacing="0" cellpadding="0" class="pt9">
     <tr align="center"> 
        <td> 
              <input type="button" name="b_next" value="下一步(F4)"  OnFocus=clickbutton(this) OnClick="window.location.href='KL.030101.screen'"  class="pt11"  >
              <input type="button" name="b_back" value="返回(Alt+R)"  OnFocus=clickbutton(this) OnClick=href("index.jsp") class="pt11" >
        </td>
     </tr>
 </table>

</form>

