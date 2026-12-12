<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="/inc/myinc.inc"%>
<form name="form1" method="post" action="">
  <p><span class="pt12green">更改客户基本资料</span></p>
  <table border="0" cellspacing="1" cellpadding="3" class="bluetable" bgcolor="#FFFFFF">
    <tr bgcolor="#FFFFFF">
      <td height="26" width="75" align="right" nowrap>姓　　名</td>
      <td height="26" width="200" nowrap>
        <div align="left"><%= browseSession.getAttribute("user_name") %></div>
      </td>
      <td height="26" width="75" align="right" nowrap>手机号码</td>
      <td height="26" width="200" nowrap>
        <div align="left"><%= browseSession.getAttribute("mobile_no") %></div>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF">
      <td width="75" height="26" align="right" nowrap>证件类型</td>
      <td width="200" height="26" nowrap>
        <div align="left"><%= browseSession.getAttribute("cert_type") %></div>
      </td>
      <td width="75" height="26" align="right" nowrap>证件号码</td>
      <td width="200" height="26" nowrap>
        <div align="left"><%= browseSession.getAttribute("cert_no") %></div>
      </td>
    </tr>
  </table>
  <br>
  <table border="0" cellspacing="1" cellpadding="3" class="bluetable" bgcolor="#FFFFFF">
    <tr>
      <td align="right" width="75" bgcolor="#FFFFFF" nowrap>出生日期</td>
      <td width="200" bgcolor="#FFFFFF" nowrap>
        <input type="text" name="birthdate" value="<%= browseSession.getAttribute("birthdate") %>"  mbss_title='出生日期' mbss_check='datecannull'>
      </td>
      <td align="right" width="75" bgcolor="#FFFFFF" nowrap>性　　别</td>
      <td width="200" bgcolor="#FFFFFF" nowrap>
        <select name="gender">
          <option value="F">男</option>
          <option value="M">女</option>
        </select>
      </td>
    </tr>
    <tr>
      <td align="right" width="75" bgcolor="#FFFFFF" nowrap>行　　业</td>
      <td width="200" bgcolor="#FFFFFF" nowrap>
        <select name="trade">
          <option value=""> </option>
          <option value=""> </option>
        </select>
      </td>
      <td align="right" width="75" bgcolor="#FFFFFF" nowrap>职　　业</td>
      <td width="200" bgcolor="#FFFFFF" nowrap>
        <select name="business">
          <option value=""> </option>
          <option value=""></option>
        </select>
      </td>
    </tr>
    <tr>
      <td align="right" width="75" bgcolor="#FFFFFF" nowrap>头　　衔</td>
      <td width="200" bgcolor="#FFFFFF" nowrap>
        <select name="title">
          <option value=""> </option>
          <option value=""></option>
        </select>
      </td>
      <td align="right" width="75" bgcolor="#FFFFFF" nowrap>客户类型</td>
      <td width="200" bgcolor="#FFFFFF" nowrap>
        <select name="cust_type">
          <option value=""> </option>
        </select>
      </td>
    </tr>
    <tr>
      <td align="right" width="75" height="29" bgcolor="#FFFFFF" nowrap>客户兴趣</td>
      <td width="200" height="29" bgcolor="#FFFFFF" nowrap>
        <select name="cust_interest" multiple size="1" >
          <option value=""> </option>
        </select>
      </td>
      <td align="right" width="75" height="29" bgcolor="#FFFFFF" nowrap>联 系 人</td>
      <td width="200" height="29" bgcolor="#FFFFFF" nowrap>
        <input type="text" name="linkman" value="<%= browseSession.getAttribute("linkman") %>" mbss_title='联系人' mbss_check='notnull' size="10">
      </td>
    </tr>
    <tr>
      <td align="right" width="75" height="30" bgcolor="#FFFFFF" nowrap>所在地区</td>
      <td width="200" height="30" bgcolor="#FFFFFF" nowrap>
        <select name="zone">
          <option value=""> </option>
          <option value=""> </option>
        </select>
      </td>
      <td align="right" width="75" height="30" bgcolor="#FFFFFF" nowrap>
        <p>邮　　编</p>
      </td>
      <td width="200" height="30" bgcolor="#FFFFFF" nowrap>
        <input type="text" class="pt9"  name="zipcode" size="8" maxlength="6" value="<%= browseSession.getAttribute("zipcode") %>" mbss_title='邮编' mbss_check='notnullint'>
      </td>
    </tr>
    <tr>
      <td align="right" width="75" height="30" bgcolor="#FFFFFF" nowrap>联系方式</td>
      <td width="200" height="30" bgcolor="#FFFFFF" nowrap>
        <select name="cone_mode">
          <option value=""> </option>
          <option value=""> </option>
        </select>
      </td>
      <td align="right" width="75" height="30" bgcolor="#FFFFFF" nowrap>联系时段</td>
      <td width="200" height="30" bgcolor="#FFFFFF" nowrap>
        <input type="text" name="time" value="<%= browseSession.getAttribute("time") %>" mbss_Title='联系时段' mbss_Check='time' size="10">
      </td>
    </tr>
    <tr>
      <td align="right" width="75" bgcolor="#FFFFFF" nowrap>传真号码</td>
      <td width="200" bgcolor="#FFFFFF" nowrap>
        <input type="text" class="pt9"  name="fax_no" size="15" value="<%= browseSession.getAttribute("fax_no") %>" >
      </td>
      <td align="right" width="75" bgcolor="#FFFFFF" nowrap>联系电话</td>
      <td width="200" bgcolor="#FFFFFF" nowrap>
        <input type="text" class="pt9"  name="cont_tele" size="15" value="<%= browseSession.getAttribute("cone_tele") %>">
      </td>
    </tr>
    <tr>
      <td align="right" width="75" bgcolor="#FFFFFF" nowrap>EMAIL</td>
      <td width="200" bgcolor="#FFFFFF" nowrap>
        <input type="text" class="pt9"  name="email" size="25" value="<%= browseSession.getAttribute("emai") %>" mbss_title='Email' mbss_check='emailcannull'>
      </td>
      <td align="right" width="75" bgcolor="#FFFFFF" nowrap>&nbsp;</td>
      <td width="200" bgcolor="#FFFFFF" nowrap>&nbsp;</td>
    </tr>
    <tr>
      <td align="right" width="75" bgcolor="#FFFFFF" nowrap>通讯地址</td>
      <td width="200" bgcolor="#FFFFFF">
        <textarea name="address" cols="25" wrap="OFF" ><%= browseSession.getAttribute("address") %></textarea>
      </td>
      <td align="right" width="75" bgcolor="#FFFFFF" nowrap>备　　注</td>
      <td width="200" bgcolor="#FFFFFF">
        <textarea name="memo" wrap="PHYSICAL" cols="25"><%= browseSession.getAttribute("memo") %></textarea>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td colspan="6" nowrap> 
        <div align="center"> 
          <input type="button" name="b_submit" value="确定(F2)" class="button" onClick=CheckAllValid("ggjbzl.do")>
          <input type="reset" name="Reset2" value="重填(Alt+R)" class="button">
          <input type="button" name="Submit2" value="返回(F6)" class="button" onClick="Javascript:history.back()">
        </div>
      </td>
    </tr>
  </table>
  <p>&nbsp; </p>
</form>