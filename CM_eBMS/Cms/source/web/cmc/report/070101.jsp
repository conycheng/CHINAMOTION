<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %><%@page import="cm.*"%>
<jsp:useBean id="query_bean" class="cm.ebms.cmc.report.StoreReport" scope="page" />
<%String report_permiss_function_id="bb00701";%>
<%@ include file="permiss.jsp"%>
<%
	
	String goods_sn = request.getParameter("goods_sn");
	goods_sn = goods_sn.trim();
	String supply_name = query_bean.getProductSupplyName(goods_sn);
	if(supply_name.equals("-1")){
	%>
		 		<script language="javascript">
		 			alert("没有找到该机身码的信息！");
		 			window.location.href="0701.jsp";
		 		</script>
		 	<%
		 	return;
	}
	Resultobj result = new Resultobj();
	
	int count = 0;
	
	result = query_bean.qryGoodsFirstDetailByGoodSN(goods_sn);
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

      <p><b class="pt11"><font color="#0000FF"><%=supply_name%></font></b></p>

        

         <form name="form1" method="post" action="">

        
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9" bgcolor="#003399" align="center">

          <tr align="center" bgcolor="#FFFFFF"> 

            <td>类别</td>
						<td>单号</td>
						<td>营业点</td>
						<td>日期</td>
						<td>备注</td>
				  </tr>
				  <%
				  	for(int i = 1;i<=count;i++){
				  %>
				  <tr align="center" bgcolor="#FFFFFF"> 
				  	<td><%=result.getCell(0,i)%></td>
						<td><%=result.getCell(1,i)%></td>
						<td><%=result.getCell(2,i)%></td>
						<td><%=result.getCell(3,i)%></td>
						<td></td>
						</tr>
				  <%
				  	}
				  %>
        </table>

        <br>

        <input type="button" name="b_print" value="打印(Alt+F5)" class="pt11" onclick=print()>

        <input type="button" name="b_exit" value="退出(F12)" class="pt11" onClick=javascript:window.close()>

      </form>           

      </td>           

    </tr>           

  </table>            

</body></html>           

