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

<%
int i_MinLength=2,i,j,len1,l;
SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
Vector Vector_Tmp;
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
String ST_RtnFileName="010201.jsp";
if ("POST".equals(request.getMethod())){
	if ("add".equals(request.getParameter("Hidden_Button"))){
    String ST_class_id = (String)request.getParameter("class_id");              //品类号
    String ST_quantity = (String)request.getParameter("quantity");              //数量
    
    Vector Vector_new=new Vector();            //this Vector will be add to Hashtable
    Vector_new.add((String)ST_class_id);
    Vector_new.add((String)ST_quantity);
    SplitDisplay_Tmp1.add(Vector_new,false);
		}
	if ("delete".equals(request.getParameter("Hidden_Button"))){ 
      String ST_hidden=new String("");
      ST_hidden=(String)request.getParameter("Hidden_Check");
      Vector_Tmp=new Vector();			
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
 
      for (i=0;i<Vector_Tmp.size();i++){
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
	if ("return".equals(request.getParameter("Hidden_Button"))){
		String ST_Detail=SplitDisplay_Tmp1.getDetailsValue();
		System.out.println("retrub is "+ST_Detail);
  //System.out.println("|||||||||||||||||||||||||||||||||1");
		SplitDisplay_Tmp1.RestoreSession();
  //System.out.println("|||||||||||||||||||||||||||||||||2");
		SplitDisplay_Tmp1.SaveDetails(ST_Detail);
  //System.out.println("|||||||||||||||||||||||||||||||||3");
		ST_RtnFileName="0102.jsp";
  //System.out.println("|||||||||||||||||||||||||||||||||4");
		}
	}
%>
<script language="javascript">
	turnto("<%=ST_RtnFileName%>");
</script>
