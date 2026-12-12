<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<%@ taglib uri="/WEB-INF/waftags.tld" prefix="waf" %>

<jsp:useBean
  id="listCustomerFeeObj"
  class="cm.mbss.view.CustomerFeeHelper"
  scope="session"
/>

<p class="petstore_title"><b>客户付费</b></p>

<waf:extract id="listCustomerFeeObj"
             scope="session"
             property="getCustomerInfo"
             destinationScope="request"
             destinationId="pageresults1">
	<waf:extract_parameter parameter="gsm_no" />
</waf:extract>

<waf:extract id="listCustomerFeeObj"
             scope="session"
             property="getCustomerPaymentNo"
             destinationScope="request"
             destinationId="pageresults2">
</waf:extract>

<waf:extract id="listCustomerFeeObj"
             scope="session"
             property="getCustomerFeeList"
             destinationScope="request"
             destinationId="pageresults3">
	<waf:extract_parameter parameter="gsm_no" />
</waf:extract>

<%
	cm.util.Resultobj result1 = (cm.util.Resultobj)request.getAttribute("pageresults1");
	cm.util.Resultobj result2 = (cm.util.Resultobj)request.getAttribute("pageresults2");
	cm.util.Resultobj result3 = (cm.util.Resultobj)request.getAttribute("pageresults3");

	String userName = (String) result1.getCell(0,1);
	userName = new String(userName.getBytes("GB2312"), "ISO-8859-1");

	String unFeeValue = (String) result3.getUserString1();
	if(unFeeValue==null || unFeeValue=="null") unFeeValue="0";
%>
             
<table width="79%" border="1">
  <tr>
    <td width="19%" >用户姓名：</td>
    <td width="17%"><%=userName%></td>
    <td width="19%" >未付款额：</td>
    <td width="14%"><%=unFeeValue%></td>
    <td width="19%" >帐户余额：</td>
    <td width="11%"><%=result1.getCell(2,1)%></td>
  </tr>
</table>
<p>&nbsp;</p>
<table width="79%" border="1" >
  <tr>
    <td width="18%"> 
      <div align="center">客户编号</div>
    </td>
    <td width="20%"> 
      <div align="center">付款序号</div>
    </td>
    <td width="19%">
      <div align="center">付款类型</div>
    </td>
    <td width="20%">
      <div align="center">付款余额</div>
    </td>
    <td width="23%">
      <div align="center">支票号码</div>
    </td>
  </tr>
</table>
<table width="79%" border="1">
  <tr> 
    <td width="18%"> 
      <div align="center"><%=result1.getCell(1,1)%></div>
    </td>
    <td width="20%"> 
      <div align="center"><%=result2.getCell(0,1)%></div>
    </td>
    <td width="19%"> 
      <div align="center">现金</div>
    </td>
    <td width="20%"> 
      <div align="center"><%=unFeeValue%></div>
    </td>
    <td width="23%"> 
      <div align="center">&nbsp;</div>
    </td>
  </tr>
</table>
<p><b>未付款项细目</b></p>
<table width="79%" border="1" >
  <tr> 
    <td width="15%"> 
      <div align="center">费用类型</div>
    </td>
    <td width="13%"> 
      <div align="center">单价</div>
    </td>
    <td width="13%"> 
      <div align="center">单位</div>
    </td>
    <td width="14%"> 
      <div align="center">数量</div>
    </td>
    <td width="15%"> 
      <div align="center">折扣金额</div>
    </td>
    <td width="15%"> 
      <div align="center">实际金额</div>
    </td>
    <td width="15%"> 
      <div align="center">话费金额</div>
    </td>
  </tr>
</table>
<table width="79%" border="1">
  <waf:list collectionId="pageresults3" scope="request"> 
  <tr> 
    <td> 
      <div align="center"><waf:listItem columnId="0" /></div>
    </td>
    <td> 
      <div align="center"><waf:listItem columnId="1" /></div>
    </td>
    <td> 
      <div align="center"><waf:listItem columnId="2" /></div>
    </td>
    <td> 
      <div align="center"><waf:listItem columnId="3" /></div>
    </td>
    <td> 
      <div align="center"><waf:listItem columnId="4" /></div>
    </td>
    <td> 
      <div align="center"><waf:listItem columnId="5" /></div>
    </td>
    <td> 
      <div align="center"><waf:listItem columnId="6" /></div>
    </td>
  </tr>
  </waf:list>
  <tr>
  
  <td colspan="7">
  <form name="form1" action="customer_fee_3.screen" method="post">
  <div align="right">客户缴费: 
          <input type="text" name="fee_value" value="0">
          <input type="submit" name="Submit" value="下一步&gt;&gt;">
        </div>
  </form>
  </td>
  </tr>
  
</table>
