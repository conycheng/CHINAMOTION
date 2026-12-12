<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="/inc/myinc.inc"%><form name="form1" method="post" action="">
  <p><span class="pt12green">补换卡功能: 客户需缴纳的费用</span></p>
  <table width="68%" border="0" cellspacing="1" cellpadding="3" class="bluetable" >
    <tr bgcolor="#FFFFFF"> 
      <td colspan="6"> 
        <div align="left">客户资料</div>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="11%">姓 名</td>
      <td width="17%">&nbsp;</td>
      <td width="16%">产品类型</td>
      <td width="15%">&nbsp;</td>
      <td width="15%">服务号码</td>
      <td width="26%">&nbsp;</td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td colspan="6">费用详细信息</td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td colspan="6"> 
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="bluetable" bgcolor="#FFFFFF">
          <tr bgcolor="#FFFFFF"> 
            <td width="15%" height="17" nowrap> 
              <div align="center">服务类型</div>
            </td>
            <td width="14%" height="17" nowrap> 
              <div align="center">费用项目</div>
            </td>
            <td width="14%" height="17" nowrap> 
              <div align="center">费用金额</div>
            </td>
            <td width="15%" height="17" nowrap> 
              <div align="center">折扣金额</div>
            </td>
            <td width="18%" height="17" nowrap> 
              <div align="center">折扣人 </div>
            </td>
            <td width="24%" height="17" nowrap> 
              <div align="right">实际金额</div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td rowspan="3" width="15%" nowrap>GSM服务</td>
            <td width="14%" nowrap>SIM卡费</td>
            <td width="14%" nowrap> 
              <div align="right">500.00</div>
            </td>
            <td width="15%" nowrap> 
              <div align="right"> 
                <input type="text" name="textfield24" size="12" value="100">
              </div>
            </td>
            <td width="18%" nowrap> 
              <div align="center"> 
                <select name="select4">
                </select>
              </div>
            </td>
            <td width="24%" nowrap> 
              <div align="right">400.00</div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td width="14%" nowrap>月服务费</td>
            <td width="14%" nowrap> 
              <div align="right">50.00</div>
            </td>
            <td width="15%" nowrap> 
              <div align="right"> 
                <input type="text" name="textfield222" size="12" value="0">
              </div>
            </td>
            <td width="18%" nowrap> 
              <div align="center"> 
                <select name="select4">
                </select>
              </div>
            </td>
            <td width="24%" nowrap> 
              <div align="right">50.00</div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td width="14%" nowrap>功能费</td>
            <td width="14%" nowrap> 
              <div align="right">16.00</div>
            </td>
            <td width="15%" nowrap> 
              <div align="right"> 
                <input type="text" name="textfield232" size="12" value="0">
              </div>
            </td>
            <td width="18%" nowrap> 
              <div align="center"> 
                <select name="select4">
                </select>
              </div>
            </td>
            <td width="24%" nowrap> 
              <div align="right">16.00</div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td width="15%" nowrap>合计</td>
            <td width="14%" nowrap>&nbsp;</td>
            <td width="14%" nowrap> 
              <div align="right">566.00</div>
            </td>
            <td width="15%" nowrap> 
              <div align="right">100</div>
            </td>
            <td width="18%" nowrap>&nbsp;</td>
            <td width="24%" nowrap> 
              <div align="right">466.00</div>
            </td>
          </tr>
        </table>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td colspan="6"> 
        <div align="center"> 
          <input type="button" name="b_next2" value="下一步(F4)" class="button">
          <input type="reset" name="Reset" value="重填(Alt+R)" class="button">
        </div>
      </td>
    </tr>
  </table>
</form>


