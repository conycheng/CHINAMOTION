<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<form name="form1" method="post" action="">
  <p><span class="pt12green">前台开户功能:  请输入客户资料</span></p>

  <table width="70%" border="0" cellspacing="1" cellpadding="3" align="center" class="bluetable" bgcolor="#FFFFFF">
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>姓　　名</td>
      <td width="25%" nowrap> 
        <input type="text" name="textfield">
      </td>
      <td width="15%" align="right" nowrap>性　　别</td>
      <td width="25%" nowrap> 
        <select name="select2">
          <option value="0">男 </option>
          <option value="1">女 </option>
        </select>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>出生日期<br>
      </td>
      <td width="25%" nowrap> 
        <input type="text" name="textfield2">
      </td>
      <td width="15%" align="right" nowrap>所在地区</td>
      <td width="25%" nowrap> 
        <input type="text" name="textfield3">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>证件类型</td>
      <td width="25%" nowrap> 
        <select name="select">
          <option value="0">身份证 </option>
          <option value="1">军人证 </option>
        </select>
      </td>
      <td width="15%" align="right" nowrap>证件号码</td>
      <td width="25%" nowrap> 
        <input type="text" name="textfield27">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>证件地址</td>
      <td width="25%" nowrap> 
        <input type="text" name="textfield22">
      </td>
      <td width="15%" align="right" nowrap>联系人</td>
      <td width="25%" nowrap> 
        <input type="text" name="textfield28">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>联系电话</td>
      <td width="25%" nowrap> 
        <input type="text" name="textfield23">
      </td>
      <td width="15%" align="right" nowrap>联系方式</td>
      <td width="25%" nowrap> 
        <select name="select3">
        </select>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>联系时段</td>
      <td width="25%" nowrap> 
        <input type="text" name="textfield24">
      </td>
      <td width="15%" align="right" nowrap>传真号码</td>
      <td width="25%" nowrap> 
        <input type="text" name="textfield29">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>邮　　编</td>
      <td width="25%" nowrap> 
        <input type="text" name="textfield25">
      </td>
      <td width="15%" align="right" nowrap>通讯地址</td>
      <td width="25%" nowrap> 
        <input type="text" name="textfield210">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>电子邮件</td>
      <td width="25%" nowrap> 
        <input type="text" name="textfield26">
      </td>
      <td width="15%" align="right" nowrap>行　　业</td>
      <td width="25%" nowrap> 
        <select name="select6">
          <option value="0"></option>
          <option value="1">服务业</option>
          <option value="2">餐饮业</option>
          <option value="3">娱乐业</option>
          <option>IT业</option>
          <option>艺术家</option>
        </select>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>职　　业</td>
      <td width="25%" nowrap> 
        <select name="select5">
          <option value="0"></option>
          <option value="1">推销员</option>
          <option value="2">裁判</option>
          <option value="3">教师</option>
          <option value="4">清洁工</option>
          <option value="5">美容师</option>
          <option value="6">运动员</option>
        </select>
      </td>
      <td width="15%" align="right" nowrap>头　　衔</td>
      <td width="25%" nowrap> 
        <input type="text" name="textfield211">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td width="15%" align="right" nowrap>兴　　趣</td>
      <td width="25%" nowrap> 
        <select name="select4" size="5" multiple>
          <option value="0">体育运动</option>
          <option value="1">歌曲音乐</option>
          <option value="2">旅游</option>
          <option value="3">文学作品</option>
          <option value="4">摄影</option>
          <option value="5">打猎</option>
          <option value="6">不知道</option>
          <option value="7">其他</option>
        </select>
      </td>
      <td width="15%" align="right" nowrap>备　　注</td>
      <td width="25%" nowrap> 
        <textarea name="textfield212"></textarea>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="center" colspan="4" nowrap> 
        <input type="button" name="button" value="确定(F2)" class="button" onClick="window.location.href='KH.input_service_pack_info.screen'">
        <input type="reset" name="button3" value="重填(Alt+R)" class="button">
        <input type="button" name="button2" value="退出(F6)" class="button" onClick="Javascript:history.back()">
      </td>
    </tr>
  </table>
  <br>
</form>


