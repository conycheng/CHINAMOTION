<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<%@ page contentType="text/html; charset=gb2312" %>

<%@
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%>
<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

<%
	AprilDisplay AprilDisplay_010403bridge = new AprilDisplay();
	AprilDisplay_010403bridge.Show_Turnto(response, out);
%>

<form name="form1" method="post">
</form>
<%
if ("POST".equals(request.getMethod())){
		//String ST_01 = (String)request.getParameter("sale_plan_sn");          //销售计划编号
		//String ST_02 = (String)request.getParameter("saleplan_goods_sn");          //商品序列号	
		String ST_11 = (String)request.getParameter("model_code");        //品类编号
		//String ST_12 = (String)request.getParameter("code_unit_price");        //显示单价
		String ST_13 = (String)request.getParameter("stor_id");        //营业点编号
		String ST_14 = (String)request.getParameter("basic_unitprice");        //基本价格
		String ST_15 = (String)request.getParameter("account_unitprice");        //结算价格
	  		
		Vector Vector_new=new Vector();            //this Vector will be add to Hashtable
		//Vector_new.add((String)ST_01);
		//Vector_new.add((String)ST_02);
		Vector_new.add((String)ST_11);
		//Vector_new.add((String)ST_12);
		Vector_new.add((String)ST_13);
		Vector_new.add((String)ST_14);
		Vector_new.add((String)ST_15);

		if ("update".equalsIgnoreCase(request.getParameter("Hidden_Button"))){        //修改操作
		   String ST_Rowid=(String)request.getParameter("Hidden_Check");
	      
	     int i,count=0,i_location;
	     Integer Int_count=new Integer(count);
	     i=ST_Rowid.indexOf("||",0);
	     ST_Rowid=ST_Rowid.substring(0,i);
	      
		   Integer Int_Rowid=new Integer(ST_Rowid);
		   int i_rowid=Int_Rowid.intValue();
		   VectorOprate VectorOprate_Tmp1=new VectorOprate(request);
		   VectorOprate_Tmp1.update(i_rowid,Vector_new);
		}
		else{			//增加操作
		  VectorOprate VectorOprate_Tmp1=new VectorOprate(request);
		  VectorOprate_Tmp1.add(Vector_new,false);
		}
}

%>	
<script language="javascript">
	turnto("040101.jsp");
</script>
