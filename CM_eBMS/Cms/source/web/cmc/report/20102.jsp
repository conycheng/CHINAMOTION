<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
<%@page import="cm.*"%>
<jsp:useBean id="query_bean" class="cm.ebms.cmc.report.ReportComm" scope="page" />
<%String report_permiss_function_id="bb00501";%>
<%@ include file="permiss.jsp"%>
<%
	
	String store_id = request.getParameter("store_id");
	
	String retail_tran_sn = request.getParameter("retail_tran_sn");
	
	String from_date = request.getParameter("from_date");
	String to_date = request.getParameter("to_date");
	String inv_no = request.getParameter("inv_no");
	
	
	java.text.SimpleDateFormat dateform = new java.text.SimpleDateFormat("yyyy-MM-dd");
		     
	if(from_date!=null&&!from_date.equals("")){
		 from_date = dateform.format(new java.util.Date());
  }
  if(to_date!=null&&!to_date.equals("")){
 		 to_date = dateform.format(new java.util.Date());
  }
	
	Resultobj result = new Resultobj();
	if(store_id.equals("0")) store_id = "";
	
	result = query_bean.getInvInfo(store_id,retail_tran_sn,inv_no,from_date,to_date);
	int count = 0;
	
	if(result.getStatus()==0){
		count = result.getRows()-1;
	}
		
%>

<script language="javascript" src="../../quickey.js"></script>

<script language="javascript" src="../../enter.js"></script>

<html>

<head>



<link rel="stylesheet" href="../../ebms.css">

</head>



<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">

  

<table border="0" cellspacing="0" cellpadding="0" align="center" width="778">

  <tr align="center" valign="middle"> 

      

    <td> 

      <p><b class="pt11"><font color="#0000FF"></font></b></p>

        

         <form name="form1" method="post" action="">
				
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9" bgcolor="#003399" align="center">

          <tr align="center" bgcolor="#FFFFFF"> 

            <td>发票号</td>
						<td>交易号</td>
						<td>交易地点</td>
						<td>交易人员</td>
						<td>打印发票人员</td>
						<td>交易时间</td>
						<td>发票状态</td>
												
				  </tr>
				  <%
				  	
						for(int i =1;i<=count;i++){
						  	
				  		
				  %>
				  <tr align="center" bgcolor="#FFFFFF"> 
				  	<td><%=result.getCell(8,i)%></td>
						<td><%=result.getCell(2,i)%></td>
						<td><%=result.getCell(1,i)%></td>
						<td><%=result.getCell(6,i)%></td>
						<td><%=result.getCell(5,i)%></td>
						<td><%=result.getCell(7,i)%></td>
						<td><%=getStatus(result.getCell(4,i))%></td>
						</tr>
				  <%
				  	}
				  	result=null;
				  	
				  %>
        
        
				</table>
        <br>

        <input type="button" name="b_print" value="打印(Alt+F5)" class="pt11" onclick=print()>

        <input type="button" name="b_exit" value="返回(F12)" class="pt11" onClick=javascript:history.back()>
        
      </form>           

      </td>           

    </tr>           

  </table>            
  <script language="javascript">

  </script>
	
</body></html>         
<%!
	public String getStatus(String status){
		String result = "";
		
		if(status==null)status="0";
		int real_type = 0;
		
		int s = Integer.parseInt(status);
		switch(s){
			case 0:
				result = "未使用";
				break;
			case 1:
				result = "已经使用";
			  break;
			case -1:
				result = "发票已作废";
			  break;
			
		 
		}
		return result;
	}
%>  

