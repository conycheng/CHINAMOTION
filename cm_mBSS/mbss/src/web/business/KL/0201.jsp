<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<form name="form1" method="post"  >
  <p>&nbsp;</p>
  <p align="center"><b><font color="#FF3333">SIM卡入库</font></b></p>
  <table width="450" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center" class="pt9">
    <tr> 
      <td> 
        <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center" class="pt9">
          <tr align="center" valign="middle"> 
            <td bgcolor="#FFFFFF" class="pt9" height="32" width="15%"> 
              <div align="center">起始卡号 </div>
            </td>
            <td bgcolor="#FFFFFF" class="pt9" width="35%" height="32"> 
              <input type="text" name="bigensim" size="25">
            </td>
            <td bgcolor="#FFFFFF" class="pt9" width="15%" height="32">结束卡号</td>
            <td bgcolor="#FFFFFF" class="pt9" width="35%" height="32"> 
              <div align="center"> 
                <input type="text" name="endsim" size="25">
              </div>
            </td>
          </tr>
          <tr align="center" valign="middle"> 
            <td bgcolor="#FFFFFF" class="pt9" height="35" width="15%">入库单号 </td>
            <td bgcolor="#FFFFFF" class="pt9" height="35" colspan="3">
              <input type="text" name="instoresn" size="28">
            </td>
          </tr>
          <tr align="center" valign="middle"> 
            <td bgcolor="#FFFFFF" class="pt9" height="35" colspan="4"> 
              <input type="button"  onFocus=clickbutton(this)   name="b_submit" value="确定(F2)" onClick="window.location.href='KL.020101.screen'" class="pt11" >
              <input type="button"  onFocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onClick=parenthref("indexout.jsp") class="pt11">
            </td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  <p>&nbsp;</p>
</form>
