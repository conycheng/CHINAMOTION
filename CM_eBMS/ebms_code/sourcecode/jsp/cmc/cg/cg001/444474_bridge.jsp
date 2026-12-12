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
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage=new String("");
	St_ReviewPage = XiTong_Value.getPageName();
%>	

<%
	AprilDisplay AprilDisplay_444474bridge = new AprilDisplay();
	AprilDisplay_444474bridge.Show_Turnto(response, out);
%>

<form name="form1" method="post">
</form>
<%
if ("POST".equals(request.getMethod())){
		String ST_11 = (String)charType.UnicodeToGB(request.getParameter("class_id"));        //品类号
		String ST_10 = (String)charType.UnicodeToGB(request.getParameter("class_id_name"));        //品类名称
		String ST_12 = (String)charType.UnicodeToGB(request.getParameter("quantity"));        //数量
		String ST_13 = (String)charType.UnicodeToGB(request.getParameter("sin_price"));        //单价
		String ST_14 = (String)charType.UnicodeToGB(request.getParameter("protect_price"));        //价格保护
		String ST_15 = (String)charType.UnicodeToGB(request.getParameter("account_date"));        //帐期
		String ST_16 = (String)charType.UnicodeToGB(request.getParameter("validdate"));        //有效期
		if (ST_11==null) { ST_11 = new String(""); }
		if (ST_11!=null) { ST_11 = ST_11.trim();  }
		if (ST_10==null) { ST_10 = new String(""); }
		if (ST_12==null) { ST_12 = new String(""); }				
		if (ST_13==null) { ST_13 = new String(""); }				
		if (ST_14==null) { ST_14 = new String(""); }
		if (ST_15==null) { ST_15 = new String(""); }
		if (ST_16==null) { ST_16 = new String(""); }		
		if (ST_14.length()==0) { ST_14 = new String(""); }
		if (ST_15.length()==0) { ST_15 = new String(""); }
		if (ST_16.length()==0) { ST_16 = new String(""); }
	  		
		Vector Vector_new=new Vector();            //this Vector will be add to Hashtable
		Vector_new.add((String)ST_11);
		Vector_new.add((String)ST_10);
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
		   Hashtable Hashtable_old=(Hashtable)session.getAttribute("Hashtable_save");
		   AprilVector VectorOprate_Tmp1=new AprilVector();
 		   Hashtable Hashtable_new=(Hashtable)VectorOprate_Tmp1.update(Hashtable_old, i_rowid, Vector_new);
 		   session.setAttribute("Hashtable_save",Hashtable_new);
		}	      
}		
%>
			<script language="javascript">
				turnto("444477.jsp");
			</script>
<% 
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>			
