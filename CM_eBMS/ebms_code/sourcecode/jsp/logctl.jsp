<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@page import="cm.*"%>
<%
	String logFlag = request.getParameter("logFlag");
	if(logFlag==null)logFlag="-1";
	int flag=Integer.parseInt(logFlag);
	if(flag==0){
		CMObj.DEBUG=false;
		out.println("<center>关闭日志成功!!!</center>");
	}else if(flag==1){
		CMObj.DEBUG=true;
		out.println("<center>开启日志成功!!!</center>");
	}
%>
<center>
<form name="form1" method="post">

  <input type=button name="Button1" value="关闭日志" onclick="doLog(0);">
  <input type=button name="Button2" value = "开启日志" onclick="doLog(1);">
  <input type="hidden" name="logFlag" >
</form>
</center>
<script language="javascript">
	  function doLog(logFlag){
	  	form1.logFlag.value=logFlag;
	  	this.form1.submit();
	  }
</script>