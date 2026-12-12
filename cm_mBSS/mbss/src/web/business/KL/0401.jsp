<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<link rel="stylesheet" href="file:///D|/workproject/mBSS/src/web/js_css/ebss.css" type="text/css">
<form name="form1" method="post"  >
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center"   class="pt9">
    <tr align="center"> 
      <td align="center" height="119"> <b><font color="#FF3333">调拨单作废</font></b><br>
        <table width="475" border="0" cellspacing="1" cellpadding="1" height="32" class="bluetable" >
          <tr bgcolor="#FFFFFF"> 
            <td> 调拨单编号:</td>
            <td width="279"> 
              <input type="text" name="instoresn" size="28">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="3"> 
              <div align="center"> 
                <input type="button"  onFocus=clickbutton(this)   name="b_submit" value="确定(F2)" onClick="window.location.href='KL.040101.screen'"  class="pt11" >
                <input type="button"  onFocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onClick=parenthref("indexout.jsp") class="pt11">
              </div>
            </td>
          </tr>
        </table>
        <p>&nbsp; </p>
        </td>
    </tr>
  </table>
</form>
