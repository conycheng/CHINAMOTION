<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<link rel="stylesheet" href="file:///F%7C/mBSS/src/web/js_css/ebss.css">
<form name="form1" method="post"  >
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center"   class="pt9">
    <tr align="center"> 
      <td align="center" height="119"> <b><font color="#FF3333">SIM卡状态修改</font></b><br>
        <table width="475" border="0" cellspacing="1" cellpadding="1" height="32"  class="bluetable">
          <tr bgcolor="#FFFFFF"> 
            <td width="82" height="30"> 
              <div align="left"> 
                <p>起始卡号 </p>
              </div>
            </td>
            <td width="160" height="30"> 
              <input type="text" name="bigensim" size="25">
            </td>
            <td width="64" height="30">结束卡号 </td>
            <td width="162" height="30"> 
              <input type="text" name="endsim" size="25">
            </td>
          </tr>
        </table>
        <table width="521" border="0" cellspacing="1" cellpadding="1" height="32"  align="center" class="pt9">
          <tr bgcolor="#FFFFFF"  align="center"> 
            <td height="29"> 
              <input type="button"  onfocus=clickbutton(this)   name="b_submit" value="确定(F2)" onclick="window.location.href='KL.060101.screen'"  class="pt11" >
              <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onclick=parenthref("indexout.jsp") class="pt11">
          </tr>
        </table>
        <p>&nbsp; </p>
        </td>
    </tr>
  </table>
</form>
