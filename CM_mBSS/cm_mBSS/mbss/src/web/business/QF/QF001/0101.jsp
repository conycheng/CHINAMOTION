<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>


<form name="form1" method="post" action="">
  <div align="center"></div>
  <table width="75%" border="0" cellspacing="1" cellpadding="1" class="bluetable">
    <tr  bgcolor="#FFFFFF">
      <td>
        <div align="center">欠费催缴</div>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF">
      <td align="center">
        <table width="86%" border="0" cellspacing="1" cellpadding="1" class="bluetable">
          <tr bgcolor="#FFFFFF"> 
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
            <td width="26%"> 
              <div align="left">催缴信息</div>
            </td>
            <td width="74%"> 
              <select name="select2">
                <option>001</option>
                <option>002</option>
                <option>003</option>
              </select>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td width="26%"> 
              <div align="left">催缴方式</div>
            </td>
            <td width="74%"> 
              <input type="radio" name="radiobutton" value="radiobutton">
              短信 
              <input type="radio" name="radiobutton" value="radiobutton">
              电话</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td width="26%"> 
              <div align="left">催缴时间</div>
            </td>
            <td width="74%"> 
              <input type="text" name="textfield32">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td>催缴执行方式</td>
            <td>
              <input type="radio" name="radiobutton" value="radiobutton">
              立即执行
<input type="radio" name="radiobutton" value="radiobutton">
              定期后台执行
              <input type="button" name="Button2" value="时间设置">
            </td>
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
