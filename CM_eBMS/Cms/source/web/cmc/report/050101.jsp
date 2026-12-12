<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %><%@page import="cm.*"%>
<jsp:useBean id="query_bean" class="cm.ebms.cmc.report.StoreReport" scope="page" />
<%String report_permiss_function_id="bb00501";%>
<%@ include file="permiss.jsp"%>
<%
	
	String store_id = request.getParameter("store_id");
	
	String product_name = request.getParameter("product_name");
	product_name=client.cm.ebms.cmc.share.charType.UnicodeToGB(product_name);
	if(product_name==null)product_name="";
	product_name=product_name.trim();
	String from_date = request.getParameter("from_date");
	String to_date = request.getParameter("to_date");
	String se_type = request.getParameter("se_type");
	
	String supply_id = request.getParameter("supply_id");
	if(supply_id == null)supply_id = "";
	
	if(se_type==null)se_type="";
	se_type=client.cm.ebms.cmc.share.charType.UnicodeToGB(se_type);
	
	java.text.SimpleDateFormat dateform = new java.text.SimpleDateFormat("yyyy-MM-dd");
		     
	if(from_date==null||from_date.equals("")){
		 from_date = dateform.format(new java.util.Date());
  }
  if(to_date==null||to_date.equals("")){
 		 to_date = dateform.format(new java.util.Date());
  }
	
	Vector res_vec = new Vector();
	
	if(supply_id.equals("")){	
		res_vec = query_bean.getProductInfo(store_id,product_name,from_date,to_date,se_type);
	}else{
		res_vec = query_bean.getProductInfo(store_id,product_name,from_date,to_date,se_type,supply_id);
	}
	
	int all_count =0;
		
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
        <tr align="center" bgcolor="#FFFFFF"><td>你可选择类别：>><select name="se_type" onchange="this.form.submit();">
        	<option value="">全部</option>
        	<option value="入库">入库</option>
        	<option value="调入">调入</option>
        	<option value="调出">调出</option>
        	<option value="销售交易">销售交易</option>
        	<option value="退厂">退厂</option>
        	<option value="损益">损益</option>
        	
        </select>
        </td>
        </tr>
        </table>
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9" bgcolor="#003399" align="center">

          <tr align="center" bgcolor="#FFFFFF"> 

            <td>类别</td>
						<td>商品名</td>
						<td>数量</td>
						<td>单号</td>
						<td>日期</td>
						<td>操作员</td>
						<td>状态</td>
						<td>调入（出）店面</td>
						
				  </tr>
				  <%
				  	int vec_size = res_vec.size();
				  	for(int k=0;k<vec_size;k++){
						Resultobj result = new Resultobj();
						result = (Resultobj)res_vec.get(k);
						int count = 0;
						
						if(result.getStatus()==0){
							count = result.getRows()-1;
						}
						  	
				  	for(int i = 1;i<=count;i++){
				  		String temp = result.getCell(2,i);
				  		if(temp==null)temp="0";
				  		all_count += Integer.parseInt(temp);
				  		
				  %>
				  <tr align="center" bgcolor="#FFFFFF"> 
				  	<td><%=result.getCell(0,i)%></td>
						<td><%=result.getCell(1,i)%></td>
						<td><%=temp%></td>
						<td><%=result.getCell(3,i)%></td>
						<td><%=result.getCell(4,i)%></td>
						<td><%=result.getCell(5,i)%></td>
						<td><%=getStatus(result.getCell(0,i),result.getCell(6,i))%></td>
						<td><%=result.getCell(7,i)%></td>
						</tr>
				  <%
				  	}
				  	result=null;
				  	}
				  %>
        
        <%if(!se_type.equals("")){
        %>
        	<tr align="center" bgcolor="#FFFFFF"> 
				  	<td>&nbsp;</td>
						<td><font color="blue"><b>合计:</b></font></td>
						<td><%=all_count%></td>
						<td>&nbsp;</td>
						<td>&nbsp;</td>
						<td>&nbsp;</td>
						<td>&nbsp;</td>
						<td>&nbsp;</td>
						</tr>
        <%
        }
        %>
				</table>
        <br>

        <input type="button" name="b_print" value="打印(Alt+F5)" class="pt11" onclick=print()>

        <input type="button" name="b_exit" value="返回(F12)" class="pt11" onClick=javascript:history.back()>
        <input type="hidden" name="store_id" value="<%=store_id%>">
        <input type="hidden" name="product_name" value="<%=product_name%>">
        <input type="hidden" name="from_date" value="<%=from_date%>">
        <input type="hidden" name="to_date" value="<%=to_date%>">
				<input type="hidden" name="supply_id" value="<%=supply_id%>">
      </form>           

      </td>           

    </tr>           

  </table>            
  <script language="javascript">
  	this.form1.se_type.value="<%=se_type%>";
  </script>
	
</body></html>         
<%!
	public String getStatus(String tr_type,String status){
		String result = "";
		
		if(status==null)status="0";
		int real_type = 0;
		if(tr_type.equals("调入")||tr_type.equals("调出")){
			real_type=1;
		}
		int s = Integer.parseInt(status);
		switch(s){
			case 0:
				if(real_type==0)
					result = "正常";
				else if(real_type==1){
					result = "已确认";
				}
				break;
			case 3:
				result = "退货";
			  break;
		   case 4:
				result = "换货";
			  break;
		   case 6:
		   	if(real_type==1)
				result = "在途";
		   	break;
		 
		}
		return result;
	}
%>  

