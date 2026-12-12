<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<link rel="stylesheet" href="../../js_css/ebss.css" type="text/css">
<form name="form1" method="post" action="payfee.do">
        <table width="96%" border="0" cellspacing="1" cellpadding="0" align="center">
          <tr> 
            <td align="center"> 
        <p align="center"><br>
          <span class="pt12green">前台交费</span></p>
        <table width="98%" border="0" align="center" cellspacing="1" cellpadding="1" class="bluetable">
          <tr bgcolor="#FCF9EB"> 
            <td colspan="6" bgcolor="#FCF9EB" align="right"> 
              <div align="left">客户信息</div>
            </td>
          </tr>
          <tr bgcolor="#FCF9EB"> 
            <td width="12%" bgcolor="#FCF9EB" align="right">用户姓名：</td>
            <td width="13%"> test</td>
            <td width="14%" align="right">客户编号：</td>
            <td width="24%"> cs01930</td>
            <td width="12%" align="right">用户状态：</td>
            <td width="25%"> 暂停</td>
          </tr>
          <tr bgcolor="#FCF9EB"> 
            <td width="12%" bgcolor="#FCF9EB" align="right">帐户余额：</td>
            <td width="13%"> 0.00元</td>
            <td width="14%" align="right">未付款金额：</td>
            <td width="24%"> 125.26元</td>
            <td colspan="2"> 
              <input type="hidden" name="packageId" size="10" >
            </td>
          </tr>
          <tr> 
            <td colspan="6" bgcolor="#FCF9EB" align="right"> 
              <div align="left">付款操作</div>
            </td>
          </tr>
          <tr bgcolor="#FCF9EB"> 
            <td width="12%" bgcolor="#FCF9EB" align="right">付款类型：</td>
            <td width="13%"> 
              <select name="payType">
                <option value="cash">现金</option>
                <option value="check">支票</option>
              </select>
            </td>
            <td width="14%" align="right">支票号码：</td>
            <td width="24%"> 
              <input type="text" name="checkNo">
            </td>
            <td width="12%"> 
              <div align="right">实收款金额： </div>
            </td>
            <td width="25%"> 
              <input type="text" name="accountNum">
            </td>
          </tr>
        </table>
              
        <p class="pt12green">未付款明细</p>
              <div align="center"> 
                <table width="98%" border="0" cellspacing="1" cellpadding="1" class="bluetable">
                  <tr align="center" bgcolor="#FCF9EB"> 
                    
              <td width="11%">服务号码</td>
                    <td width="18%">费用类型</td>
                    <td width="9%">单位</td>
                    <td width="9%">数量</td>
                    <td width="13%">折扣金额</td>
                    <td width="16%">实际金额</td>
                    <td width="24%">话费月</td>
                  </tr>
                  <tr bgcolor="#FCF9EB"> 
                    <td width="11%">&nbsp;</td>
                    <td width="18%">&nbsp;</td>
                    <td width="9%">&nbsp;</td>
                    <td width="9%">&nbsp;</td>
                    <td width="13%">&nbsp;</td>
                    <td width="16%">&nbsp;</td>
                    <td width="24%">&nbsp;</td>
                  </tr>
                </table>
                <table width="98%" border="0" cellspacing="0" cellpadding="0">
                  <tr>
                    <td height="13" align="center"> 
                      
                <p>&nbsp;</p>
                <p> 
                  <input type="button" name="b_print" value="打印发票(Alt+P)" class="button" onClick=javascript:window.location.href="FY.printbill2.screen">
                  <input type="button" name="b_othfee" value="继续交费" class="button" onClick=javascript:window.location.href="FY.payfee3.screen">
                  <input type="reset" name="reset" value="重填(Alt+R)" class="button">
                  <input type="button" name="b_previous" value="上一步(F6)" class="button" onClick=javascript:window.location.href="FY.payfee1.screen">
                </p>
              </td>
                  </tr>
                </table>
                <p>&nbsp;</p>
                </div>
            </td>
          </tr>
          
        </table>
        <br>
      </form>