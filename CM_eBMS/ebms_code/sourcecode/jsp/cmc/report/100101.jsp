<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page import="java.util.*"%>
<%@ page import="cm.*"%>
<%@ page contentType="text/html; charset=gb2312" %>
<%String report_permiss_function_id="";%>

<jsp:useBean id="report_bean" class="cm.ebms.cmc.report.OnRoadQry" scope="page" />
<%
	String from_date = request.getParameter("report_day");
	String to_date = request.getParameter("to_date");
	String store_id = request.getParameter("stor_id");
	if(store_id == null)store_id = "";
	
	String product_name = request.getParameter("product_name");
	if(product_name== null)product_name = "";
	String stor_in_id = request.getParameter("stor_in_id");
	if(stor_in_id== null)stor_in_id = "";
	

	Resultobj result = new Resultobj();
	int count = 0;
	result = report_bean.createReport(from_date,to_date,store_id,product_name,stor_in_id);
	System.out.println("-------- " + result.getStatus() );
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

            <td>调拨单号</td>
						<td>调出地点</td>
						<td>调入地点</td>
						<td>调拨日期</td>
						<td>品类编号</td>
						<td>商品名称</td>
						<td>批次编码或机身码</td>
						
				  </tr>
				  <%
				  	for(int i = 1;i<=count;i++){
				  	String goods_sn = result.getCell(5,i);
				  	if(goods_sn==null||goods_sn.equals("")){
				  		goods_sn = result.getCell(7,i);
				  	}
				  	if(goods_sn == null)goods_sn = "";
				  %>
				  <tr align="center" bgcolor="#FFFFFF"> 
				  	<td><%=result.getCell(0,i)%></td>
						<td><%=result.getCell(9,i)%></td>
						<td><%=result.getCell(10,i)%></td>
						<td><%=result.getCell(3,i)%></td>
						<td><%=result.getCell(4,i)%></td>
						<td><%=result.getCell(8,i)%></td>
						<td><%=goods_sn%></td>
						
					</tr>
				  <%
				  	}
				  	result=null;
				  %>
        </table>

        <br>

        <input type="button" name="b_print" value="打印(Alt+F5)" class="pt11" onclick=print()>

        <input type="button" name="b_exit" value="返回(F12)" class="pt11" onClick=javascript:history.back()>
        <input type="hidden" name="store_id" value="<%=store_id%>">
        <input type="hidden" name="product_name" value="<%=product_name%>">
        <input type="hidden" name="from_date" value="<%=from_date%>">
        <input type="hidden" name="to_date" value="<%=to_date%>">
				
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
		int s = Integer.parseInt(status);
		switch(s){
			case 0:
				result = "正常";
				break;
			case 3:
				result = "退货";
			  break;
		   case 4:
				result = "换货";
			  break;
		 
		}
		return result;
	}
%>  

