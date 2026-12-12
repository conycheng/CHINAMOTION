<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<div align="center" bordercolorlight=#006830 bordercolordark=#FFFFFF> 
  <form name="form1" method="post" action="mms_activation_5.screen">
    <table width="390" border="1" bordercolorlight=#006830 bordercolordark=#FFFFFF>
      <tr>
        <td width="386">
          <table width="380" border="0">
            <tr> 
              <td colspan="4">信用卡资料</td>
            </tr>
            <tr> 
              <td width="94"> 
                <div align="right">持卡人姓名</div>
              </td>
              <td colspan="3"> 
                <input type="text" name="textfield" size="40" maxlength="40">
              </td>
            </tr>
            <tr> 
              <td width="94"> 
                <div align="right">信用卡号</div>
              </td>
              <td colspan="2"> 
                <input type="text" name="textfield4" size="30" maxlength="30">
              </td>
              <td width="74">&nbsp;</td>
            </tr>
            <tr> 
              <td width="94"> 
                <div align="right">信用卡到期日</div>
              </td>
              <td> 
                <input type="text" name="textfield3" size="20" maxlength="20">
              </td>
              <td width="71">&nbsp;</td>
              <td width="74">&nbsp;</td>
            </tr>
            <tr> 
              <td width="94"> 
                <div align="right">IDD按金</div>
              </td>
              <td> 
                <input type="text" name="textfield2" size="20" maxlength="20">
              </td>
              <td width="71"> 
                <div align="right">豁免IDD按金</div>
              </td>
              <td width="74"> 
                <select name="select" size="1">
                  <option value="yes">是</option>
                  <option value="no">否</option>
                </select>
              </td>
            </tr>
          </table>
        </td>
      </tr>
    </table>
    <br>
    <table width="390" border="1" bordercolorlight=#006830 bordercolordark=#FFFFFF>
      <tr>
        <td width="386"> 
          <table width="380" height="80" border="0">
            <tr> 
              <td colspan="3" height="26">长途电话CLI输入</td>
            </tr>
            <tr> 
              <td width="91" height="26"> 
                <div align="right">CLI号码</div>
              </td>
              <td width="92" height="26"> 
                <input type="text" name="textfield5">
              </td>
              <td width="185"> 
                <input type="submit" onMouseOver="this.style.cursor='hand';" name="Submit3" value="增加">
              </td>
            </tr>
            <tr> 
              <td width="91" height="26">&nbsp;</td>
              <td height="26"> 
                <select name="select2">
                </select>
              </td>
              <td height="26">
                <input type="submit" onMouseOver="this.style.cursor='hand';" name="Submit4" value="删除">
              </td>
            </tr>
          </table>
        </td>
      </tr>
    </table>
    <p> 
      <input type="submit" onMouseOver="this.style.cursor='hand';" name="Submit5" value="上一步">
      <input type="submit" onMouseOver="this.style.cursor='hand';" name="Submit6" value="下一步">
      <input type="submit" onMouseOver="this.style.cursor='hand';" name="Submit7" value="结束">
          </p>
    <p>&nbsp;</p>
  </form>
</div>
