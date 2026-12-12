<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<form name="form1" method="post"  >
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center"  class="pt9">
    <tr align="center"> 
      <td align="center" height="119"> <b><font color="#FF3333">调拨单录入</font></b><br>
        <p>&nbsp;</p><p>&nbsp;</p>
        <table width="429" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center" class="pt9">
          <tr> 
            <td>
              <table width="502" border="0" cellspacing="1" cellpadding="1" height="32"  class="pt9" >
                <tr bgcolor="#FFFFFF"> 
                  <td width="95"> 
                    <div align="left">调拨单编号：</div>
                  </td>
                  <td width="154">&nbsp; </td>
                  <td width="68">调拨时间： </td>
                  <td width="168"> 
                    <input type="text" name="endsim2" size="25">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="95" height="29">批准人:</td>
                  <td width="154" height="29">&nbsp;</td>
                  <td width="68" height="29">调拨地点：</td>
                  <td width="168" height="29"> 
                    <input type="text" name="bigensim2" size="25">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="95">调出地：</td>
                  <td width="154">&nbsp;</td>
                  <td width="68">入库单号：</td>
                  <td width="168">&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="95">调拨到货时间：</td>
                  <td width="154">&nbsp;</td>
                  <td width="68">调拨批次：</td>
                  <td width="168">&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="95" height="20">备注：</td>
                  <td width="154" height="20">&nbsp;</td>
                  <td width="68" height="20">&nbsp;</td>
                  <td width="168" height="20">&nbsp;</td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <p>&nbsp;</p><p>&nbsp;</p>
        <table width="429" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center" class="pt9">
          <tr> 
            <td>
              <table width="504" border="0" class="pt9" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF"> 
                  <td height="19" width="147"> 
                    <div align="center">SIM卡号</div>
                  </td>
                  <td height="19" width="183"> 
                    <div align="center">MODECODE</div>
                  </td>
                  <td height="19" width="152"> 
                    <div align="center">状态</div>
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="147" height="18">&nbsp;</td>
                  <td width="183" height="18">&nbsp;</td>
                  <td width="152" height="18">&nbsp;</td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <p>&nbsp;</p>
        <p>&nbsp;</p>
        <table width="521" border="0" cellspacing="1" cellpadding="1" height="32"  align="center" class="pt9">
          <tr bgcolor="#FFFFFF"  align="center"> 
            <td> 
              <input type="button"  onfocus=clickbutton(this)   name="b_submit" value="确定(F2)" onclick="window.location.href='KL.030102.screen'"  class="pt11" >
              <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F4)"    onclick=parenthref("indexout.jsp") class="pt11">
          </tr>
        </table>
        <p>&nbsp; </p>
        </td>
    </tr>
  </table>
</form>
