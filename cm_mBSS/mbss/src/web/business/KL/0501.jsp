<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<link rel="stylesheet" href="file:///F%7C/mBSS/src/web/js_css/ebss.css">

<form name="form1" method="post"  >
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center" class="pt9">
    <tr align="center"> 
      <td align="center" height="119"> <b><font color="#FF3333">卡源回收</font></b><br>
        <table width="475" border="0" cellspacing="1" cellpadding="1" height="32"   class="bluetable">
          <tr bgcolor="#FFFFFF"> 
            <td colspan="2"> SIM卡号:</td>
            <td colspan="2" width="279"> 
              <input type="text" name="instoresn" size="28">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF">
            <td colspan="2">回收类型：</td>
            <td colspan="2" width="279"> 
              <select name="select">
                <option selected>坏卡回收</option>
                <option>销号回收</option>
                <option>其它回收</option>
              </select>
            </td>
          </tr>
        </table>
        <table width="521" border="0" cellspacing="1" cellpadding="1" height="32"  align="center" class="pt9">
          <tr bgcolor="#FFFFFF"  align="center"> 
            <td> 
              <input type="button"  onfocus=clickbutton(this)   name="b_submit" value="确定(F2)" onclick="window.location.href='KL.050101.screen'"  class="pt11" >
              <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onclick=parenthref("indexout.jsp") class="pt11">
          </tr>
        </table>
        <p>&nbsp; </p>
        </td>
    </tr>
  </table>
</form>
