<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html;charset=gb2312" %>
<%@ taglib uri="/WEB-INF/tld/waftags.tld" prefix="waf" %>
<jsp:useBean id="browseSession" class="cm.util.BrowseSession" scope="session"></jsp:useBean>

<jsp:useBean id="GeneralHelper" class="cm.web.view.GeneralHelper" scope="session"></jsp:useBean>

<waf:extract id="GeneralHelper"
             scope="session"
             property="perform"
             destinationScope="request"
             destinationId="companyIdList">
	<waf:extract_parameter arg="select company_id, company_name from company" />
	<waf:extract_parameter arg="cm.mbss.business.action.fee.FeePackageAction" />
	<waf:extract_parameter arg="getObjectList" />
</waf:extract>

<waf:extract id="GeneralHelper"
             scope="session"
             property="perform"
             destinationScope="request"
             destinationId="packIdList">
	<waf:extract_parameter arg="select pack_id, pack_name from service_pack" />
	<waf:extract_parameter arg="cm.mbss.business.action.fee.FeePackageAction" />
	<waf:extract_parameter arg="getObjectList" />
</waf:extract>

<waf:extract id="GeneralHelper"
             scope="session"
             property="perform"
             destinationScope="request"
             destinationId="feeTypeList">
	<waf:extract_parameter arg="select fee_type from fee_items" />
	<waf:extract_parameter arg="cm.mbss.business.action.fee.FeePackageAction" />
	<waf:extract_parameter arg="getObjectList" />
</waf:extract>

<body bgcolor="#FFFFFF" text="#000000">
<form method="post" action="" name="form1">
   资费套餐管理<br>
    <br>
    
  <table width="77%" border="0" cellspacing="1" cellpadding="1" class=bluetable>
    <tr bgcolor="#FFFFFF"> 
      <td nowrap>公司编号:</td>
      <td nowrap> 
        <select name="companyId" size="1">
          <waf:list collectionId="companyIdList" scope="request"> 
          <option value="<waf:listItem columnId="0" />"><waf:listItem columnId="1" /></option>
          </waf:list> 
        </select>
      </td>
      <td nowrap>服务包编号:</td>
      <td nowrap> 
        <select name="packId" size="1">
          <waf:list collectionId="packIdList" scope="request"> 
          <option value="<waf:listItem columnId="0" />"><waf:listItem columnId="1" /></option>
          </waf:list> 
        </select>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td nowrap>套餐价格:</td>
      <td nowrap> 
        <input type="text" name="packPrice" size="10" mbss_Title='套餐价格' mbss_Check='floatcannull' value="<%= browseSession.getAttribute("packPrice") %>">
      </td>
      <td nowrap>费用类型:</td>
      <td nowrap> 
        <select name="feeType" size="1">
          <waf:list collectionId="feeTypeList" scope="request"> 
          <option value=""><waf:listItem columnId="0" /></option>
          </waf:list> 
        </select>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td nowrap>单价:</td>
      <td nowrap> 
        <input type="text" name="unitPrice" size="10" mbss_Title='单价' mbss_Check='floatcannull' value="<%= browseSession.getAttribute("unitPrice") %>">
      </td>
      <td nowrap>开始时间:</td>
      <td nowrap> 
        <input type="text" name="packBeginDate" size="10" mbss_Title='开始时间' mbss_Check='date' value="<%= browseSession.getAttribute("packBeginDate") %>">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td nowrap>起始数量:</td>
      <td nowrap> 
        <input type="text" name="beginQuantity" size="10" mbss_Title='起始数量' mbss_Check='plusnum' value="<%= browseSession.getAttribute("beginQuantity") %>">
      </td>
      <td nowrap>结束时间:</td>
      <td nowrap> 
        <input type="text" name="packEndDate" size="10" mbss_Title='结束时间' mbss_Check='date' value="<%= browseSession.getAttribute("packEndDate") %>">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td nowrap>结束数量:</td>
      <td nowrap> 
        <input type="text" name="endQuantity" size="10" mbss_Title='结束数量' mbss_Check='plusnum' value="<%= browseSession.getAttribute("endQuantity") %>">
      </td>
      <td nowrap>组号:</td>
      <td nowrap> 
        <input type="text" name="groupId" size="10" value="<%= browseSession.getAttribute("groupId") %>">
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td nowrap>数量单位:</td>
      <td nowrap> 
	    <input type="radio" name="quantityUnit" value="F" 
			<%
				if (browseSession.getAttribute("quantityUnit").equals("F"))
					out.print("checked");
			%> 
		>分钟
		<input type="radio" name="quantityUnit" value="J" 
			<%
				if (browseSession.getAttribute("quantityUnit").equals("J"))
					out.print("checked");
			%> 
		>金额
		<input type="radio" name="quantityUnit" value="C" 
			<%
				if (browseSession.getAttribute("quantityUnit").equals("C"))
					out.print("checked");
			%> 
		>次数	
       </td>
      <td rowspan="2" nowrap> 备注: </td>
      <td rowspan="2" nowrap> 
        <textarea name="memo" cols="30" class="pt9" rows="2" onFocus="next(this)"><%= browseSession.getAttribute("groupId") %></textarea>
      </td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td nowrap>单价标志:</td>
      <td nowrap> 
		<input type="radio" name="priceFlag" value="D" 
			<%
				if (browseSession.getAttribute("priceFlag").equals("D"))
					out.print("checked");
			%> 
		>折扣
		<input type="radio" name="priceFlag" value="M" 
			<%
				if (browseSession.getAttribute("priceFlag").equals("M"))
					out.print("checked");
			%> 
		>金额
	  </td>
    </tr>
    
    <tr bgcolor="#FFFFFF"> 
      <td nowrap>&nbsp;</td>
      <td nowrap>&nbsp;</td>
      <td nowrap>&nbsp;</td>
      <td nowrap>&nbsp;</td>
    </tr>
  </table>
    <br>
    <br>
    
  <table width="602" border="0" cellspacing="0" cellpadding="0">
    <tr align="center"> 
        <td> 
          <input type="button" name="b_submit" value="确定(F2)" onClick=CheckAllValid("ZL.zftc4.do")>
          <input type="reset" name="b_reset" value="重填(Alt+R)" >
        </td>
      </tr>
    </table>
    <br>
    <br>
</form>

<SCRIPT language="JavaScript">
	function selectCompanyId() 
	{
		for(var i=0;i< form1.companyId.options.length;i++)
		{
			if (form1.companyId.options[i].value == "<%= browseSession.getAttribute("companyId") %>")
			{
				form1.companyId.options[i].selected = true;
				return;
			}
		}
	}
	
	function selectPackId() 
	{
		for(var i=0;i< form1.packId.options.length;i++)
		{
			if (form1.packId.options[i].value == "<%= browseSession.getAttribute("packId") %>")
			{
				form1.packId.options[i].selected = true;
				return;
			}
		}
	}
	
	function selectFeeType() 
	{
		for(var i=0;i< form1.feeType.options.length;i++)
		{
			if (form1.feeType.options[i].value == "<%= browseSession.getAttribute("feeType") %>")
			{
				form1.feeType.options[i].selected = true;
				return;
			}
		}
	}
	
	
	selectCompanyId();
	selectPackId();
	selectFeeType();
 </SCRIPT>

</body>

