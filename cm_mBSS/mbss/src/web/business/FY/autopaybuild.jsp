<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<link rel="stylesheet" href="../../js_css/ebss.css" type="text/css">
<form name="form1" method="post" action="">
        <table width="96%" border="0" cellspacing="1" cellpadding="0" align="center">
          <tr> 
      	<td height="80" align="center"> 
        <p class="pt12green">倒出托收文件</p>
        <p><br>
        </p>
        <table width="90%" border="0" align="center" cellspacing="1" cellpadding="1" class="bluetable">
          <tr> 
            <td width="30%" align="right" bgcolor="FCF9EB" height="26">请选择托收银行:</td>
            <td colspan="3" bgcolor="#FCF9EB" height="26"> 
              <select name="bankId">
                    </select>
                  </td>
                </tr>
                <tr> 
                  <td width="30%" bgcolor="FCF9EB" height="26"> 
                    <div align="right">金额拆分：</div>
                  </td>
                  <td bgcolor="#FCF9EB"> 
                    <input type="radio" name="split_rule" value="split_rule" checked>
                    全额</td>
                  <td bgcolor="#FCF9EB"> 
                    <input type="radio" name="split_rule" value="split_rule">
                    1/2</td>
                  <td bgcolor="#FCF9EB"> 
                    <input type="radio" name="split_rule" value="split_rule">
                    1/4</td>
                </tr>
                <tr> 
                  <td width="30%" bgcolor="FCF9EB"> 
                    <div align="right">倒出文件名：</div>
                  </td>
                  <td colspan="3" bgcolor="#FCF9EB"> 
                    <input type="file" name="outFile" value="">
                  </td>
                </tr>
              </table>
              <br>
              <input type="button" name="list" value="读用户" class="button" onClick=javascript:window.location.href="FY.autopaylist.screen">
              <input type="button" name="saveAs" value="存文件" onClick=javascript:window.location.href="" class="button">
              <br>
              <br>
            </td>
          </tr>
        </table>
        <br>
      </form>