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
    <input type="hidden" name="Hidden_Button" value="<%=(String)request.getParameter("Hidden_Button")%>">
</form>
<%
if ("POST".equals(request.getMethod())){
    SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
		if ("delete".equals(request.getParameter("Hidden_Button"))){       //É¾³ý²Ù×÷
			  String ST_hidden=new String("");
			  ST_hidden=(String)request.getParameter("Hidden_Check");
			
			  int l,i,j,len1;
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
			  
			  VectorOprate VectorOprate_Tmp1=new VectorOprate(request);
			
			  for (i=0;i<Vector_Tmp.size();i++){
			      String ST_location=new String("");
			      ST_location=(String)Vector_Tmp.elementAt(i);
			      //Integer Int_location=new Integer(Integer.parseInt(ST_slocation));
			      Integer Int_location=new Integer(ST_location);
			      int i_location=Int_location.intValue();
			   
			      VectorOprate_Tmp1.delete(i_location); 
			  }      
			
	  }
		if ("return".equals(request.getParameter("Hidden_Button"))){       //·µ»Ø²Ù×÷
		  	SplitDisplay_Tmp1.ClearSession();
		}	  
}
%>  
<script language="javascript">
	turnto("010402.jsp");
</script>
