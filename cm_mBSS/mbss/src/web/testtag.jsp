<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html;charset=gb2312" %>
<%@ taglib uri="/WEB-INF/tld/waftags.tld" prefix="waf" %>
<jsp:useBean id="GeneralHelper" class="cm.mbss.util.TestBean" scope="request"></jsp:useBean>

<waf:extract id="GeneralHelper"
             scope="request"
             property="perform"
             destinationScope="request"
             destinationId="companyIdList">
	<waf:extract_parameter arg="select company_id, company_name from company" />
	<waf:extract_parameter arg="getObjectList" />
</waf:extract>

<waf:extract id="GeneralHelper"
             scope="request"
             property="perform"
             destinationScope="request"
             destinationId="packIdList">
	<waf:extract_parameter arg="select pack_id, pack_name from service_pack" />
	<waf:extract_parameter arg="getObjectList" />
</waf:extract>

<waf:extract id="GeneralHelper"
             scope="request"
             property="perform"
             destinationScope="request"
             destinationId="feeTypeList">
	<waf:extract_parameter arg="select fee_type from fee_items" />
	<waf:extract_parameter arg="getObjectList" />
</waf:extract>