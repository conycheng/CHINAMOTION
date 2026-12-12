<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ taglib uri="/WEB-INF/tld/waftags.tld" prefix="waf" %>
<%@ page import="cm.util.*"%>
<%
	String []head = (String [])request.getAttribute("HEAD_DATA");
	Resultobj result = (Resultobj)request.getAttribute("SERVICE_DATA");
	System.out.println("kkkkkkkkkk== " + result.get(0));
	String selectValue = "CDMA服务";
	String country = "HK";
	
	
%>
<link rel="stylesheet" href="file:///D|/workproject/mBSS/src/web/js_css/ebss.css" type="text/css">


<form name="form1" method="post" action="">
  <div align="center"></div>
  <table width="75%" border="0" cellspacing="0">
    <tr>
      <td>
        <div align="center">帐务减免</div>
      </td>
    </tr>
    <tr>
      <td align="center">
        <table width="86%" border="0" cellspacing="1" cellpadding="1" class="bluetable" >
          <tr bgcolor="#FFFFFF"> 
            <td colspan="7"> 
              <div align="left">客户资料</div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td width="14%">姓名： </td>
            <td width="11%"><%=head[0]%></td>
            <td width="19%">帐单月份</td>
            <td width="18%"><%=head[1]%></td>
            <td width="15%">帐单金额</td>
            <td width="23%" colspan="2"><%=head[2]%></td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="7">客户服务资料</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="7"> 
              <select name="select1">
                <waf:list collectionId="SERVICE_DATA" scope="request"> 
                <option vlaue="<waf:listItem columnId="0"/>"><waf:listItem columnId="0" /></option>
                </waf:list> 
              </select>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="7">帐单详细信息</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="2"> 
              <div align="center">服务类型</div>
            </td>
            <td width="19%"> 
              <div align="center">费用项目</div>
            </td>
            <td width="18%"> 
              <div align="center">费用金额</div>
            </td>
            <td width="15%"> 
              <div align="center">折扣/减免</div>
            </td>
            <td width="11%"> 
              <div align="center">减免后金额</div>
            </td>
            <td width="12%"> 
              <div align="center">折扣人</div>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="2" height="10">&nbsp; </td>
            <td width="19%" height="10">&nbsp;</td>
            <td width="18%" height="10">&nbsp; </td>
            <td width="15%" height="10">&nbsp;</td>
            <td width="11%" height="10">&nbsp;</td>
            <td width="12%" height="10">&nbsp;</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="7">减免原因</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="7"> </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="7"> 
              <textarea name="textfield" cols="70"></textarea>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td colspan="7"> 
              <div align="center"> 
                <input type="button" name="b_next" value="下一步" onclick="window.location.href='HS001.0103.screen'">
              </div>
            </td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  
</form>