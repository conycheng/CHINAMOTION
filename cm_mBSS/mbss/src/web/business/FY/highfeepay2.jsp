<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<link rel="stylesheet" href="../../js_css/ebss.css" type="text/css">
<form name="form1" method="post" action="">
        <table width="96%" border="0" cellspacing="1" cellpadding="0" align="center">
          <tr> 
            <td align="center"> <br>
        <p align="center"><span class="px14"><font color="#333333" class="pt12green">交高额话费</font></span><br>
                  <br>
                </p>
                <div align="center">
                  
          <table width="90%" border="0" align="center" cellspacing="1" cellpadding="3" class="bluetable">
            <tr bgcolor="#FCF9EB"> 
                      <td width="22%" align="right">客户编号：</td>
                      
              <td width="31%"> C0377</td>
                      <td width="20%" align="right">产品序号：</td>
                      
              <td width="27%"> X937</td>
                    </tr>
                    <tr bgcolor="#FCF9EB"> 
                      <td width="22%" height="24" align="right">付款类型：</td>
                      <td width="31%" height="24"> 
                        <select name="payType">
                  <option value="cash" selected>现金</option>
                  <option value="check">支票</option>
                </select>
                      </td>
                      <td width="20%" height="24" align="right">支票号码：</td>
                      <td width="27%" height="24"> 
                        <input type="text" name="checkNo">
                      </td>
                    </tr>
                    <tr bgcolor="#FCF9EB"> 
                      <td width="22%" bgcolor="#FCF9EB" align="right">应付款金额：</td>
                      <td width="31%">103.00元
                      </td>
                      <td width="20%" align="right">实收款金额：</td>
                      <td width="27%"> 
                        <input type="text" name="accountNum">
                      </td>
                    </tr>
                   
                  </table>                
                <br>
              </div>
			</td>
          </tr>
			<tr align="center">           
              <td colspan="4" > 
                      <input type="submit" name="b_submit" value="确定(F2)" class="button">
                        <input type="button" name="b_previous" value="上一步(F6)" class="button" onClick=javascript:history.back(-1)>
                      <br>
              </td>
          </tr>
        </table>
        <br>
      </form>