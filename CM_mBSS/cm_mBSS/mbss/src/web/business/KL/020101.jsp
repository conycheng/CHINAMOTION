<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<form name="form1" method="post"  >
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center" class="pt9">
    <tr align="center"> 
      <td align="center" height="119"> <b><font color="#FF3333">入库单录入</font></b><br>
        <table width="429" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center" class="pt9">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center" class="pt9">
                <tr align="center" valign="middle"> 
                  <td bgcolor="#FFFFFF" class="pt9" height="35" width="20%"> 
                    <div align="center">入库单编号：</div>
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" width="32%"> 
                    <input type="text" name="bigensim" size="20">
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" width="16%">入库时间：</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="32%"> 
                    <div align="center"> 
                      <input type="text" name="endsim" size="20">
                    </div>
                  </td>
                </tr>
                <tr align="center" valign="middle"> 
                  <td bgcolor="#FFFFFF" class="pt9" height="35" width="20%">入库批次：</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="32%"> 
                    <input type="text" name="mobilenumber" size="11" onFocus="next(this)" cm_ebms_cmc_check ="plusnumnotnull" cm_ebms_cmc_title="手机号码" maxlength="11" >
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" width="16%">入库地点：</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="32%"> 
                    <input type="text" name="mobilenumber2" size="11" onFocus="next(this)" cm_ebms_cmc_check ="plusnumnotnull" cm_ebms_cmc_title="手机号码" maxlength="11" >
                  </td>
                </tr>
                <tr align="center" valign="middle"> 
                  <td bgcolor="#FFFFFF" class="pt9" height="35" width="20%">到货时间：</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="32%"> 
                    <input type="text" name="mobilenumber3" size="11" onFocus="next(this)" cm_ebms_cmc_check ="plusnumnotnull" cm_ebms_cmc_title="手机号码" maxlength="11" >
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" width="16%">供应商：</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="32%"> 
                    <input type="text" name="mobilenumber22" size="11" onFocus="next(this)" cm_ebms_cmc_check ="plusnumnotnull" cm_ebms_cmc_title="手机号码" maxlength="11" >
                  </td>
                </tr>
                <tr align="center" valign="middle"> 
                  <td bgcolor="#FFFFFF" class="pt9" height="35" width="20%">其它说明：</td>
                  <td bgcolor="#FFFFFF" class="pt9" colspan="3">
                    <input type="text" name="bigensim2" size="60">
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <p>&nbsp;</p>
        <table width="450" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center" class="pt9">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center" class="pt9">
                <tr align="center" valign="middle"> 
                  <td bgcolor="#FFFFFF" class="pt9" height="32" width="19%"> 
                    <div align="center">SIM卡号</div>
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" width="16%" height="32">MODECODE 
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9" width="25%" height="32">状态</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="11%" height="32">单价</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="29%" height="32"> 
                    <div align="center">数量 </div>
                  </td>
                </tr>
                <tr align="center" valign="middle"> 
                  <td bgcolor="#FFFFFF" class="pt9" height="32" width="19%">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="16%" height="32">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="25%" height="32">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="11%" height="32">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="29%" height="32">&nbsp;</td>
                </tr>
                <tr align="center" valign="middle">
                  <td bgcolor="#FFFFFF" class="pt9" height="32" width="19%">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="16%" height="32">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="25%" height="32">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="11%" height="32">&nbsp;</td>
                  <td bgcolor="#FFFFFF" class="pt9" width="29%" height="32">&nbsp;</td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <p>&nbsp;</p>
        <table width="521" border="0" cellspacing="1" cellpadding="1" height="32"  align="center" class="pt9">
          <tr bgcolor="#FFFFFF"  align="center"> 
            <td> 
              <input type="button"  onfocus=clickbutton(this)   name="b_submit" value="确定(F2)" onclick="window.location.href='KL.020102.screen'"  class="pt11" >
              <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F4)"    onclick=parenthref("indexout.jsp") class="pt11">
          </tr>
        </table>
        <p>&nbsp; </p>
        </td>
    </tr>
  </table>
</form>
