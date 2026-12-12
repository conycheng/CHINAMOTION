<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %><%@page import="cm.*"%>
<%@page import="java.util.*"%>
<jsp:useBean id="report_bean" class="cm.ebms.cmc.report.Report08" scope="page" />
<%String report_permiss_function_id="bb00801";%>
<%@ include file="permiss.jsp"%>
<%
	String store_id = request.getParameter("store_id");
	String today_str = request.getParameter("report_day");
	String to_date = request.getParameter("to_date");
	System.out.println("kkkkkk "  + store_id);
	if(store_id==null||store_id.equals("")){
	%>
		 		<script language="javascript">
		 			alert("没有输入营业点编号！");
		 			window.location.href="0801.jsp";
		 		</script>
		 	<%
		 	return;
	}
	//System.out.println(today_str);
	
	
	//java.util.Hashtable allinfo  = new java.util.Hashtable();
	java.util.Hashtable allinfo  = report_bean.getAllInfo(store_id,today_str,to_date);
	Hashtable v_result = report_bean.makeReport08(store_id,today_str,to_date);
%>

<script language="javascript" src="../../quickey.js"></script>

<script language="javascript" src="../../enter.js"></script>

<html>

<head>

<title>营业点进销存报表</title>

<link rel="stylesheet" href="../../ebms.css">

</head>



<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">

  

<table border="0" cellspacing="0" cellpadding="0" align="center" width="778">

  <tr align="center" valign="middle"> 

      

    <td> 

      <p><b class="pt11"><font color="#0000FF">营业点进销存报表</font></b></p>

        

         <form name="form1" method="post" action="">

        <table width="520" border="0" cellspacing="1" cellpadding="1" class="pt9">

          <tr> 

            <td width="100" align="left"> 填报日期:</td>

            <td><%=today_str%>/<%=to_date%></td>

            <td width="100" align="center">营业点:<%=store_id%></td>

            <td align="right">单位：件．或．元</td>

          </tr>

        </table>

        <table width=100% id=Table1 border=1 cellpadding=4 cellspacing=0 bordercolorlight=#006830 bordercolordark=#FFFFFF class="pt9">

          <tr align="center" bgcolor="#FFFFFF"> 

            <td rowspan="3"><div align="center">商品名称</div></td>

            <td rowspan="3"><div align="center"> （型号）</div></td>

            <td><div align="center">昨日存货</div></td>

            <td><div align="center">今日入库</div></td>

            <td colspan="3"><div align="center">今日内部调拨</div></td>

            <td colspan="2"><div align="center">今日销售</div></td>

            <td><div align="center">今日退货</div></td>

            <td><div align="center">今日存货</div></td>

            <td rowspan="3"><div align="center">备注</div></td>

          </tr>

          <tr bgcolor="#FFFFFF"> 

            <td align="center"><div align="center">数量</div></td>

            <td align="center"><div align="center">数量</div></td>

            <td align="center"><div align="center">调入数量</div></td>

            <td align="center"><div align="center">调出数量</div></td>

            <td align="center"><div align="center">在途数量</div></td>

            <td align="center"><div align="center">数量</div></td>

            <td align="center"><div align="center">金额</div></td>

            <td align="center"><div align="center">数量</div></td>

            <td align="center"><div align="center">库存数量</div></td>

          </tr>

          <tr bgcolor="#FFFFFF"> 

            <td align="center"><div align="center">A</div></td>

            <td align="center"><div align="center">B</div></td>

            <td align="center"><div align="center">C</div></td>

            <td align="center"><div align="center">D</div></td>

            <td align="center"><div align="center">E</div></td>

            <td align="center"><div align="center">F</div></td>

            <td align="center"><div align="center">G</div></td>

            <td align="center"><div align="center">H</div></td>

            <td align="center"><div align="center">I=A+B+C-D-E-F+H</div></td>

          </tr>
			<%	
				int row_count = v_result.size();
				for(int i=0;i<row_count;i++){
					Vector a_row_data = (Vector) v_result.get(new Integer(i));
					int col_count = a_row_data.size();
			%>
					<tr bgcolor="#FFFFFF"> 
						<%for(int k=0;k<col_count;k++){%>
	            	<td align="left"><div align="center"><%=a_row_data.get(k)%></div></td>
	            	<%}%>
	          </tr>
	        <%}%>
        </table>
        
		  <%
		  		String retail_count =(String)allinfo.get("RETAIL_TRAN_COUNT");
		  		if(retail_count==null){
		  			retail_count ="0";
		  		}
		  		String cash_pay_amount =(String)allinfo.get("CASH");
		  		if(cash_pay_amount==null){
		  			cash_pay_amount ="0.00";
		  		}
		  		String check_pay_amount =(String)allinfo.get("CHECK");
		  		if(check_pay_amount==null){
		  			check_pay_amount ="0.00";
		  		}
		  		String card_pay_amount=(String)allinfo.get("CARD");
		  		if(card_pay_amount==null){
		  			card_pay_amount ="0.00";
		  		}
		  		
		  %>        

        <table width="778" border="0" cellspacing="1" cellpadding="1">

          <tr>

           <td width="200"> 
						<div>
              
              <table width=200 id=Table2 border=1 cellpadding=4 cellspacing=0 bordercolorlight=#006830 bordercolordark=#FFFFFF class="pt9">

                <tr bgcolor="#FFFFFF"> 

                  <td width="100"> 

                    <div align="center">交易量（笔数）</p>

                    </div></td>

                  <td width="100" align="right">
                  <div align="center"><%=retail_count%></div></td>

                </tr>

                <tr bgcolor="#FFFFFF"> 

                  <td>
                  <div align="center">成交金额（元）</div></td>

                  <td align="right">
                  <div align="center"><%=cash_pay_amount%></div></td>

                </tr>

                <tr bgcolor="#FFFFFF"> 

                  <td><div align="center">其中：现金</div></td>

                  <td align="right"><div align="center"><%=cash_pay_amount%></div></td>

                </tr>

                <tr bgcolor="#FFFFFF"> 

                  <td><div align="center">银行支票</div></td>

                  <td align="right"><div align="center"><%=check_pay_amount%></div></td>

                </tr>

                <tr bgcolor="#FFFFFF"> 

                  <td><div align="center">信用卡</div></div></td>

                  <td align="right"><div align="center"><%=card_pay_amount%></div></div></td>

                </tr>

              </table>
						</div>
            </td>

            <td>

              <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9">

                <tr> 

                  <td colspan="2">说明：“今日内部调拨”是指润迅概念内部之间的调拨；</td>

                </tr>

                <tr> 

                  <td colspan="2">　　　“在途数量”是指调出店填报，且调入店确认未收到的有关调拨产品数量（包括暂未发货产品）。</td>

                </tr>

                <tr> 

                  <td>店长签名：</td>

                  <td>营业员签名：</td>

                </tr>

              </table>

            </td>

          </tr>

        </table>

        <br>

        <input type="button" name="b_print" value="打印(Alt+F5)" class="pt11" onclick=print()>

        <input type="button" name="b_exit" value="退出(F12)" class="pt11" onClick=javascript:window.close()>

      </form>           

      </td>           

    </tr>           

  </table>            

</body></html>           

