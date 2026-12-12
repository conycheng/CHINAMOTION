<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>


<form name="form1" method="post" action="">
  <div align="center"></div>
  <table width="75%" border="0" cellspacing="1" cellpadding="1" class="bluetable">
    <tr bgcolor="#FFFFFF">
      <td>
        <div align="center">追收欠费回收管理</div>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF">
      <td align="center" height="75"> 
        <table width="86%" border="0" cellspacing="1" cellpadding="1" class="bluetable">
          <tr bgcolor="#FFFFFF"> 
            <td colspan="6"> 
              <div align="left">客户资料</div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td width="14%">姓名： </td>
            <td width="19%">&nbsp;</td>
            <td width="14%">帐单月份</td>
            <td width="16%">&nbsp;</td>
            <td width="15%">帐单金额</td>
            <td width="22%">&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="6"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" class="bluetable" >
                <tr  bgcolor="#FFFFFF"> 
                  <td colspan="2"> 
                    <div align="center">客户服务列表</div>
                  </td>
                </tr>
                <tr  bgcolor="#FFFFFF"> 
                  <td> 
                    <div align="center">服务</div>
                  </td>
                  <td> 
                    <div align="center">开通时间</div>
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td>&nbsp;</td>
                  <td>&nbsp;</td>
                </tr>
              </table>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="6">帐单详细信息</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="6"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" class="bluetable">
                <tr  bgcolor="#FFFFFF"> 
                  <td width="21%"> 
                    <div align="center">服务类型</div>
                  </td>
                  <td width="24%"> 
                    <div align="center">费用项目</div>
                  </td>
                  <td width="17%"> 
                    <div align="right">费用金额</div>
                  </td>
                  <td width="22%"> 
                    <div align="right">减免后金额</div>
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td rowspan="3">GSM服务</td>
                  <td width="24%">本地移动话费</td>
                  <td width="17%"> 
                    <div align="right">172.80</div>
                  </td>
                  <td width="22%"> 
                    <div align="right">72.80</div>
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="24%">月服务费</td>
                  <td width="17%"> 
                    <div align="right">50.00</div>
                  </td>
                  <td width="22%"> 
                    <div align="right">50.00</div>
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="24%">功能费</td>
                  <td width="17%"> 
                    <div align="right">16.00</div>
                  </td>
                  <td width="22%"> 
                    <div align="right">16.00</div>
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="21%">合计</td>
                  <td width="24%">&nbsp;</td>
                  <td width="17%"> 
                    <div align="right">238.80</div>
                  </td>
                  <td width="22%"> 
                    <div align="right">138.80</div>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="6"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" class="bluetable">
                <tr bgcolor="#FFFFFF"> 
                  <td>录入收回金额 
                    <input type="text" name="textfield">
                  </td>
                </tr>
              </table>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="6"> 
              <div align="center"> 
                <input type="button" name="Button" value="下一步" onClick="window.location.href='QF004.0302.screen'">
              </div>
            </td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
</form>
