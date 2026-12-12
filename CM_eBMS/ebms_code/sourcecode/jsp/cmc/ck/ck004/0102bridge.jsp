<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		周浩靓
Updated：		
Date：			2001-03-28
-->
<%@ page contentType="text/html;charset=gb2312" %>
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


<script language="javascript">
function turnto(a){
	form1.action=a;
	form1.submit();
}
</script>
<form name="form1" method="post" action="0102.jsp">
    <input type="hidden" name="Hidden_Button" value="<%=(String)request.getParameter("Hidden_Button")%>">
</form>
<%
String ST_ReturnFileName="0102.jsp";
Hashtable Hashtable_old_kkkkk = (Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
if (Hashtable_old_kkkkk!=null)		
		System.out.println("------------------------------------------- Hashtable_old_kkkkk.size(1)====="+Hashtable_old_kkkkk.size());

if ("POST".equals(request.getMethod())){
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
   if ("add".equals(request.getParameter("Hidden_Button"))){
      String ST_plm=(String)request.getParameter("plm");
      String ST_sl=(String)request.getParameter("sl");
      String ST_yy=charType.UnicodeToGB((String)request.getParameter("yy"));
      System.out.println("OK1!!!!!!!!!!!!!!!!!!!!!!!!!!");
      Vector Vector_new=new Vector();
      Vector_new.add((String)ST_plm);
      System.out.println("ST_plm is+++"+ST_plm+"+++++++");
      Vector_new.add((String)ST_sl);
      System.out.println("ST_sl is+++"+ST_sl+"++++++++");
      Vector_new.add((String)ST_yy);
      System.out.println("ST_yy is++"+ST_yy+"++++++++");
      System.out.println("OK2!!!!!!!!!!!!!!!!!!!!!!!!!!");


      SplitDisplay_Tmp1.add(Vector_new,false);
      System.out.println("OK3!!!!!!!!!!!!!!!!!!!!!!!!!!");
  	}
      
  if ("return".equals(request.getParameter("Hidden_Button"))){
  		SplitDisplay_Tmp1.ClearSession();
  	}

  if ("delete".equals(request.getParameter("Hidden_Button"))){ 
      String ST_hidden=new String("");
      ST_hidden=(String)request.getParameter("Hidden_Check");

   	  int l,j,len1;
      Vector Vector_Tmp=new Vector();			
			l=0;
			if (ST_hidden.length()>0){
		    j=0;
			  for (len1=0;ST_hidden.length()>0;len1++) {
				    j=ST_hidden.indexOf("||",0);
				    if (j==-1) break;
				    else {
		           Vector_Tmp.addElement(ST_hidden.substring(0,j));
				       ST_hidden=ST_hidden.substring(j+2,ST_hidden.length());
				    	}
		    	}
		  	}
 
      for (int i=0;i<Vector_Tmp.size();i++){
          String ST_location=new String("");
          ST_location=(String)Vector_Tmp.elementAt(i);
          Integer Int_location=new Integer(ST_location);
          int i_location=Int_location.intValue();
SplitDisplay_Tmp1.delete(i_location);
}
Hashtable Hashtable_Del=SplitDisplay_Tmp1.getDelHashRst();//得到删除的记录,提交到数据库  	
}
	if ("update".equals(request.getParameter("Hidden_Button"))){
			SplitDisplay_Tmp1.setModifyRecord();
		}
	}
%>
<script language="javascript">
	turnto("<%=ST_ReturnFileName%>");
</script>
