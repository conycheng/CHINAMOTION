<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<%
   response.setHeader("Pragma", "No-cache");
    response.setHeader("Cache-Control", "no-cache");
    response.setDateHeader("Expires", 0);
	client.cm.ebms.cmc.share.XiTong login_share_obj_report =(client.cm.ebms.cmc.share.XiTong) session.getAttribute("CM.EBMS.CMC.SYSTEM");
	String login_share_obj_store_id = "";
	
	if(login_share_obj_report != null){
		login_share_obj_store_id= login_share_obj_report.getDTDStoreIdValue();
																	 
	}
	if(login_share_obj_store_id==null || login_share_obj_store_id.equals("")){
		
		%>
			<script language="javascript">
				alert(" 对不起 ，你的营业点编号为空，请从首页开始登录!");
				window.close();
			</script>
		<%
	}
%>