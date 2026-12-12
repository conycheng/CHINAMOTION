<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<%
  java.text.SimpleDateFormat formater = new java.text.SimpleDateFormat("yyyy/MM/dd");
	String server_date = formater.format(new java.util.Date());
	
	client.cm.ebms.cmc.share.XiTong login_share_obj =(client.cm.ebms.cmc.share.XiTong) session.getAttribute("CM.EBMS.CMC.SYSTEM");
	String employee_userno= "";
	if(login_share_obj != null){
		employee_userno = login_share_obj.getDTDNameValue();
																	 
	}
	
%>