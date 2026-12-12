<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<%
	
	client.cm.ebms.cmc.share.XiTong huaquan_login_share_obj =(client.cm.ebms.cmc.share.XiTong) session.getAttribute("CM.EBMS.CMC.SYSTEM");
	String report_error_msg = "";
	String login_share_obj_store_id = "";
	String login_share_obj_store_name = "";
	String login_share_obj_user_name = "";
	if(huaquan_login_share_obj != null){
		String huaqaun_employee_userno = huaquan_login_share_obj.getDTDNameValue();
		String huaqaun_employee_passwd = huaquan_login_share_obj.getDTDPasswdValue();
		String huaqaun_sys_id = huaquan_login_share_obj.getDTDSystemIdValue();
		login_share_obj_store_id= huaquan_login_share_obj.getDTDStoreIdValue();
		
		login_share_obj_user_name = huaquan_login_share_obj.getUserNameCN();
		login_share_obj_store_name = huaquan_login_share_obj.getStoreName();
		cm.PowerCheck huaquan_power_check= new cm.PowerCheck();
		cm.ebms.cmc.cmctransobj.ctResult has_permission = huaquan_power_check.checkPrivilege(huaqaun_employee_userno,huaqaun_employee_passwd,report_permiss_function_id,huaqaun_sys_id);
		if(has_permission.i_result !=0){
			report_error_msg = has_permission.ST_ErrorMsg;
			%>
				<script language= "javascript">
					alert("<%=report_error_msg%>");
					history.back();
				</script>
			<%
			return ;
		}
	}else{
	%>
		<script language= "javascript">
				alert(" 对不起，请重新首页登录 ");
				//window.location.href="../../index.jsp";
				window.close();
		</script>
	<%
		return;
	}

%>