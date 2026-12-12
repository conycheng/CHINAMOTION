<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<form name="form1" method="post"  >
  <p>&nbsp;</p>
  <table width="480" border="0" cellspacing="0" cellpadding="0" align="center" class="pt9">
    <tr align="center" valign="middle"> 
      <td> 
        <p><font color="#000000"><b class="pt11"><font color="#0000FF">系统生成SIM卡</font></b></font></p>
        <div align="center"> 
          <table width="450" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center" class="pt9">
            <tr> 
              <td> 
                <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center" class="pt9">
                  <tr align="center" valign="middle"> 
                    <td bgcolor="#FFFFFF" class="pt9" height="32" width="22%"> 
                      <div align="center">起始卡号</div>
                    </td>
                    <td bgcolor="#FFFFFF" class="pt9" width="20%" height="32"> 
                      <input type="text" name="QUERY_NAME"  onFocus="next(this)" class="pt9" cm_ebms_cmc_check="plusnumnotnull" cm_ebms_cmc_title="起始号码" maxlength="11" size="13">
                    </td>
                    <td bgcolor="#FFFFFF" class="pt9" width="22%" height="32">终止卡号</td>
                    <td bgcolor="#FFFFFF" class="pt9" width="36%" height="32"> 
                      <div align="center"> 
                        <input type="text" name="QUERY_VALUE"  onFocus="next(this)" class="pt9" cm_ebms_cmc_check="plusnumnotnull" cm_ebms_cmc_title="终止号码" size="13" maxlength="11">
                      </div>
                    </td>
                  </tr>
                </table>
              </td>
            </tr>
          </table>
          <input type="button"  onFocus=clickbutton(this)   name="b_submit" value="确认(F2)" onClick="window.location.href='KL.010301.screen'"  class="pt11" >
          <input type="button"  onFocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onClick=parenthref("indexout.jsp") class="pt11">
        </div>
        <p align="center"> <br>
        </p>
        <p align="center"> 
          <input type='hidden' name='Hidden_Check2' value=''>
          <input type='hidden' name='Hidden_Button2' value=''>
          <input type='hidden' name='Hidden_Select_Name2' value=''>
        </p>
      </td>
    </tr>
  </table>
  <p>&nbsp;</p>
  <p>&nbsp;</p>
</form>

