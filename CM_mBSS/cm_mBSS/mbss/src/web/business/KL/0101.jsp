<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<table width="480" border="0" cellspacing="0" cellpadding="0" align="center" class="pt9">
  <tr align="center" valign="middle">
		<td>
      <p>&nbsp;</p>
      <p align="center"><b class="pt11"><font color="#FF3333">手工录入SIM卡</font></b> 
      </p>
      <form name="form1" method="post" >
        <div align="center">
          <table width="450" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center" class="pt9">
            <tr>
              <td>
                <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center" class="pt9">
                  <tr align="center" valign="middle"> 
                    <td bgcolor="#FFFFFF" class="pt9" height="35" width="13%"> 
                      <div align="center">品类编码</div>
                    </td>
                    <td bgcolor="#FFFFFF" class="pt9" width="35%"></td>
                    <td bgcolor="#FFFFFF" class="pt9" width="11%">供应商</td>
                    <td bgcolor="#FFFFFF" class="pt9" width="41%"> 
                      <div align="center">
                        <input type="hidden" name="saler" >
                      </div>
                    </td>
                  </tr>
                  <tr align="center" valign="middle"> 
                    <td bgcolor="#FFFFFF" class="pt9" height="35" width="13%">SIM卡号</td>
                    <td bgcolor="#FFFFFF" class="pt9" width="35%"> 
                      <input type="text" name="mobilenumber" size="11" onFocus="next(this)" cm_ebms_cmc_check ="plusnumnotnull" cm_ebms_cmc_title="手机号码" maxlength="11" >
                    </td>
                    <td bgcolor="#FFFFFF" class="pt9" width="11%">状态</td>
                    <td bgcolor="#FFFFFF" class="pt9" width="41%"> 
                      <input type="text" name="mobilenumber2" size="11" onFocus="next(this)" cm_ebms_cmc_check ="plusnumnotnull" cm_ebms_cmc_title="手机号码" maxlength="11" >
                    </td>
                  </tr>
                  <tr align="center" valign="middle"> 
                    <td bgcolor="#FFFFFF" class="pt9" height="35" width="13%">PUK码</td>
                    <td bgcolor="#FFFFFF" class="pt9" width="35%"> 
                      <input type="text" name="mobilenumber3" size="11" onFocus="next(this)" cm_ebms_cmc_check ="plusnumnotnull" cm_ebms_cmc_title="手机号码" maxlength="11" >
                    </td>
                    <td bgcolor="#FFFFFF" class="pt9" width="11%">IMSI码</td>
                    <td bgcolor="#FFFFFF" class="pt9" width="41%"> 
                      <input type="text" name="mobilenumber22" size="11" onFocus="next(this)" cm_ebms_cmc_check ="plusnumnotnull" cm_ebms_cmc_title="手机号码" maxlength="11" >
                    </td>
                  </tr>
                  <tr align="center" valign="middle"> 
                    <td bgcolor="#FFFFFF" class="pt9" height="35" width="13%">UIM码</td>
                    <td bgcolor="#FFFFFF" class="pt9" width="35%"> 
                      <input type="text" name="mobilenumber32" size="11" onFocus="next(this)" cm_ebms_cmc_check ="plusnumnotnull" cm_ebms_cmc_title="手机号码" maxlength="11" >
                    </td>
                    <td bgcolor="#FFFFFF" class="pt9" width="11%">PUK2码</td>
                    <td bgcolor="#FFFFFF" class="pt9" width="41%"> 
                      <input type="text" name="mobilenumber322" size="11" onFocus="next(this)" cm_ebms_cmc_check ="plusnumnotnull" cm_ebms_cmc_title="手机号码" maxlength="11" >
                    </td>
                  </tr>
                  <tr align="center" valign="middle"> 
                    <td bgcolor="#FFFFFF" class="pt9" height="35" width="13%">PIN1</td>
                    <td bgcolor="#FFFFFF" class="pt9" width="35%"> 
                      <input type="text" name="mobilenumber323" size="11" onFocus="next(this)" cm_ebms_cmc_check ="plusnumnotnull" cm_ebms_cmc_title="手机号码" maxlength="11" >
                    </td>
                    <td bgcolor="#FFFFFF" class="pt9" width="11%">PIN2</td>
                    <td bgcolor="#FFFFFF" class="pt9" width="41%"> 
                      <input type="text" name="mobilenumber3232" size="11" onFocus="next(this)" cm_ebms_cmc_check ="plusnumnotnull" cm_ebms_cmc_title="手机号码" maxlength="11" >
                    </td>
                  </tr>
                  <tr align="center" valign="middle"> 
                    <td bgcolor="#FFFFFF" class="pt9" height="35" width="13%">数量</td>
                    <td bgcolor="#FFFFFF" class="pt9" width="35%"> 
                      <input type="text" name="quantity" size="11" value="1">
                    </td>
                    <td bgcolor="#FFFFFF" class="pt9" width="11%">备注</td>
                    <td bgcolor="#FFFFFF" class="pt9" width="41%"> 
                      <input type="text" name="numbercomment" size="20">
                    </td>
                  </tr>
                </table>
              </td>
            </tr>
          </table>
        </div>
        <p align="center"> <br>
          <input type="button" name="b_add" value="增 加(F7)" onclick="window.location.href='KL.010101.screen'" onfocus= clickbutton(this) >
          <input type="button" name="b_delete" value="删 除(F8)" onclick="press_delete('0101.jsp')" onfocus= clickbutton(this) >
          <input type="button" name="b_next" value="下一步(F4)" onClick="window.location.href='KL.010101.screen'" onfocus= clickbutton(this) >
          <input type="button" name="b_exit" value="退出(F12)" onClick="href_back()" onFocus= clickbutton(this) >
        </p>
        <p align="center"> 
          <input type='hidden' name='Hidden_Check' value=''>
          <input type='hidden' name='Hidden_Button' value=''>
          <input type='hidden' name='Hidden_Select_Name' value=''>
        </p>
      </form>
		</td>
	</tr>
</table>
