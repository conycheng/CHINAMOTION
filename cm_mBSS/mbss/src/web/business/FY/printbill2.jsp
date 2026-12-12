<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<link rel="stylesheet" href="../../js_css/ebss.css" type="text/css">
 <form name="form1" method="post" action="">
        <table width="96%" border="0" cellspacing="1" cellpadding="0" align="center">
          <tr> 
      <td align="center"> 
        <p class="pt12green">打印发票</p>
        <table width="98%" border="0" align="center" cellspacing="1" cellpadding="2" class="bluetable">
          <tr bgcolor="#FCF9EB"> 
                  <td width="20%" bgcolor="#FCF9EB" align="right">服务号码：</td>
                  
            <td width="28%">13809898341</td>
                  <td width="10%">&nbsp;</td>
                  <td width="42%">&nbsp;</td>
                </tr>
                <tr bgcolor="#FCF9EB"> 
                  <td width="20%" bgcolor="#FCF9EB" align="right">用户姓名：</td>
                  
            <td width="28%">测试</td>
                  <td width="10%">&nbsp;</td>
                  <td width="42%">&nbsp; </td>
                </tr>
                <tr bgcolor="#FCF9EB"> 
                  <td width="20%" bgcolor="#FCF9EB" align="right">邮编：</td>
                  
            <td width="28%" bgcolor="#FCF9EB">518000 </td>
                  <td width="10%" align="right">地址：</td>
                  
            <td width="42%">金威</td>
                </tr>
                <tr bgcolor="#FCF9EB"> 
                  <td width="20%" bgcolor="#FCF9EB" align="right">填票日期：</td>
                  <td width="28%"> 
                    <input type="text" name="textfield">
                  </td>
                  <td width="10%" align="right">发票号：</td>
                  <td width="42%"> 
                    <input type="text" name="textfield2">
                  </td>
                </tr>
              </table>
              
        <table width="98%" border="0" align="center" cellspacing="1" cellpadding="1" class="bluetable">
          <tr bgcolor="#FCF9EB"> 
                  <td width="13%"> 
                    <div align="center">费用类型</div>
                  </td>
                  <td width="6%"> 
                    <div align="center">单价</div>
                  </td>
                  <td width="6%"> 
                    <div align="center">单位</div>
                  </td>
                  <td width="6%"> 
                    <div align="center">数量</div>
                  </td>
                  <td width="16%"> 
                    <div align="center">金额</div>
                  </td>
                  <td width="21%"> 
                    <div align="center">折扣金额</div>
                  </td>
                  <td width="18%"> 
                    <div align="center">交费月</div>
                  </td>
                  <td width="14%"> 
                    <div align="center">打印</div>
                  </td>
                </tr>
                <tr bgcolor="#FCF9EB"> 
                  <td width="13%">&nbsp;</td>
                  <td width="6%">&nbsp;</td>
                  <td width="6%">&nbsp;</td>
                  <td width="6%">&nbsp;</td>
                  <td width="16%">&nbsp;</td>
                  <td width="21%">&nbsp;</td>
                  <td width="18%">&nbsp;</td>
                  <td width="14%"> 
                    <div align="center"> 
                      <input type="checkbox" name="checkbox" value="checkbox">
                    </div>
                  </td>
                </tr>
              </table>
              <div align="center"> 
                <table width="98%" border="0" cellspacing="0" cellpadding="0">
                  <tr>
                    <td align="center"> <br>
                      <input type="submit" name="b_print" value="打印(Alt+P)" class="button">
                      <input type="button" name="b_previous" value="返回(F6)" class="button" onclick=javascript:history.back(-1)>
                      <br>
                    </td>
                  </tr>
                </table>
                <br>
              </div>
            </td>
          </tr>
        </table>
        <br>
      </form>