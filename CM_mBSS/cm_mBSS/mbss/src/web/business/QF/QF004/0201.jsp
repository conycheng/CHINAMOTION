<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>


<form name="form1" method="post" action="">
  <div align="center"></div>
  <table width="75%"  border="0" cellspacing="1" cellpadding="1" class="bluetable">
    <tr bgcolor="#FFFFFF">
      <td>
        <div align="center">追收帐单管理</div>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF">
      <td align="center" height="75"> 
        <table width="86%" border="0" cellspacing="1" cellpadding="1" class="bluetable">
          <tr bgcolor="#FFFFFF"> 
            <td colspan="3">欠费帐单列表</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="3"> 
              <table width="100%"  border="0" cellspacing="1" cellpadding="1" class="bluetable">
                <tr bgcolor="#FFFFFF"> 
                  <td width="5%">&nbsp;</td>
                  <td width="28%"> 
                    <div align="center">帐单标识</div>
                  </td>
                  <td width="26%"> 
                    <div align="center">客户姓名</div>
                  </td>
                  <td width="10%"> 
                    <div align="center">金额</div>
                  </td>
                  <td width="14%"> 
                    <div align="center">欠费帐期</div>
                  </td>
                  <td width="17%"> 
                    <div align="center">联系办法</div>
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="5%"> 
                    <input type="checkbox" name="checkbox" value="checkbox">
                  </td>
                  <td width="28%"> a0001</td>
                  <td width="26%">张三</td>
                  <td width="10%">900</td>
                  <td width="14%">2002/09 </td>
                  <td width="17%">1390233232</td>
                </tr>
              </table>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="3">追收人员列表</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="3"> 
              <table width="100%"  border="0" cellspacing="1" cellpadding="1" class="bluetable">
                <tr bgcolor="#FFFFFF"> 
                  <td width="6%">&nbsp;</td>
                  <td width="16%"> 
                    <div align="center">员工姓名</div>
                  </td>
                  <td width="31%"> 
                    <div align="center">所属公司</div>
                  </td>
                  <td width="16%"> 
                    <div align="center">现有追收金额</div>
                  </td>
                  <td width="14%"> 
                    <div align="center">现有追收单数目</div>
                  </td>
                  <td width="17%"> 
                    <div align="center">联系办法</div>
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="6%"> 
                    <input type="checkbox" name="checkbox" value="checkbox">
                  </td>
                  <td width="16%"> 梁二</td>
                  <td width="31%">深圳公司</td>
                  <td width="16%">900</td>
                  <td width="14%">2002/09 </td>
                  <td width="17%">1390233232</td>
                </tr>
              </table>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="3">派单说明</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="3">
              <textarea name="textfield" cols="80"></textarea>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="3"> 
              <div align="center"> 
                <input type="button" name="Button" value="派单">
              </div>
            </td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
</form>
