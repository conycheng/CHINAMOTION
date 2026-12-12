<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>


<form name="form1" method="post" action="">
  <div align="center"></div>
  <table width="75%" border="0" cellspacing="1" cellpadding="1" class="bluetable">
    <tr bgcolor="#FFFFFF">
      <td>
        <div align="center">欠费服务限制</div>
      </td>
    </tr>
    <tr  bgcolor="#FFFFFF">
      <td align="center">
        <table width="86%" border="0" cellspacing="1" cellpadding="1" class="bluetable">
          <tr  bgcolor="#FFFFFF"> 
            <td width="26%"> 
              <div align="left">地区</div>
            </td>
            <td width="74%"> 
              <select name="select">
                <option>深圳</option>
                <option>广州</option>
                <option>东莞</option>
              </select>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td width="26%"> 
              <div align="left">欠费时间</div>
            </td>
            <td width="74%"> 
              <input type="text" name="textfield">
              到 
              <input type="text" name="textfield2">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td width="26%"> 
              <div align="left">欠费金额</div>
            </td>
            <td width="74%"> 
              <input type="text" name="textfield3">
              到 
              <input type="text" name="textfield22">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td>服务限制方式</td>
            <td>
              <input type="radio" name="radiobutton" value="radiobutton">
              预销户
<input type="radio" name="radiobutton" value="radiobutton">
              销户
              <input type="radio" name="radiobutton" value="radiobutton">
              删除交换机资料</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="2"> 
              <div align="center"> 
                <input type="button" name="Button" value="提交">
              </div>
            </td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
</form>
