<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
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
	AprilDisplay AprilDisplay_010402bridge = new AprilDisplay();
	AprilDisplay_010402bridge.Show_Turnto(response, out);
%>

<form name="form1" method="post">
</form>
<%
if ("POST".equals(request.getMethod())){
		String ST_01 = (String)charType.UnicodeToGB(request.getParameter("dan_hao"));          //单号
		String ST_02 = (String)charType.UnicodeToGB(request.getParameter("textfield2"));        //到货仓库
		String ST_03 = (String)charType.UnicodeToGB(request.getParameter("textfield3"));        //供货商
		String ST_04 = (String)charType.UnicodeToGB(request.getParameter("textfield4"));        //到货日期
		String ST_05 = (String)charType.UnicodeToGB(request.getParameter("textfield5"));        //合同号
		String ST_07 = (String)charType.UnicodeToGB(request.getParameter("textfield7"));         //采购总量
		String ST_08 = (String)charType.UnicodeToGB(request.getParameter("textfield8"));         //采购总金额
		String ST_06 = (String)charType.UnicodeToGB(request.getParameter("textfield6"));         //其他说明
		String ST_09 = (String)charType.UnicodeToGB(request.getParameter("zuo_fei_fou"));      //作废否
		String ST_10 = (String)charType.UnicodeToGB(request.getParameter("zhi_dan_ren"));         //制单人
		String ST_11 = (String)charType.UnicodeToGB(request.getParameter("class_id"));        //品类号
		String ST_12 = (String)charType.UnicodeToGB(request.getParameter("quantity"));        //数量
		String ST_13 = (String)charType.UnicodeToGB(request.getParameter("sin_price"));        //单价
		String ST_14 = (String)charType.UnicodeToGB(request.getParameter("protect_price"));        //价格保护
		String ST_15 = (String)charType.UnicodeToGB(request.getParameter("account_date"));        //帐期
		String ST_16 = (String)charType.UnicodeToGB(request.getParameter("validdate"));        //有效期

		if (ST_01==null ) { ST_01 = new String(""); }
		if (ST_02==null ) { ST_02 = new String(""); }
		if (ST_03==null ) { ST_03 = new String(""); }
		if (ST_04==null ) { ST_04 = new String(""); }
		if (ST_05==null ) { ST_05 = new String(""); }
		if (ST_07==null ) { ST_07 = new String(""); }
		if (ST_08==null ) { ST_08 = new String(""); }
		if (ST_06==null ) { ST_06 = new String(""); }
		if (ST_09==null ) { ST_09 = new String(""); }
		if (ST_10==null ) { ST_10 = new String(""); }
		if (ST_11==null ) { ST_11 = new String(""); }
		if (ST_12==null ) { ST_12 = new String(""); }
		if (ST_13==null ) { ST_13 = new String(""); }
		if (ST_14==null ) { ST_14 = new String(""); }
		if (ST_15==null ) { ST_15 = new String(""); }
		if (ST_16==null ) { ST_16 = new String(""); }
	  		
		Vector Vector_new=new Vector();            //this Vector will be add to Hashtable
		Vector_new.add((String)ST_01);
		Vector_new.add((String)ST_02);
		Vector_new.add((String)ST_03);
		Vector_new.add((String)ST_04);
		Vector_new.add((String)ST_05);
		Vector_new.add((String)ST_07);
		Vector_new.add((String)ST_08);
		Vector_new.add((String)ST_06);		
		Vector_new.add((String)ST_09);
		Vector_new.add((String)ST_10);
		Vector_new.add((String)ST_11);
		Vector_new.add((String)ST_12);
		Vector_new.add((String)ST_13);
		Vector_new.add((String)ST_14);
		Vector_new.add((String)ST_15);
		Vector_new.add((String)ST_16);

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
	turnto("010402.jsp");
</script>
