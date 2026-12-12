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
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage=new String("");
	St_ReviewPage = XiTong_Value.getPageName();
%>	

<%
	AprilDisplay AprilDisplay_02040112bridge = new AprilDisplay();
	AprilDisplay_02040112bridge.Show_Turnto(response, out);
%>

<form name="form1" method="post">
</form>

<%
if ("POST".equals(request.getMethod())){
       String ST_Hidden = (String)request.getParameter("Hidden_Check");
       Hashtable Hashtable_old = (Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
		if (Hashtable_old==null){
			 Hashtable_old = new Hashtable();
		}     
   	   int l,i,j,len1;
	   Vector Vector_Tmp=new Vector();			
		l=0;
		if (ST_Hidden.length()>0){
			   j=0;
				for (len1=0;ST_Hidden.length()>0;len1++) {
		    			j=ST_Hidden.indexOf("||",0);
		    			if (j==-1) {  
			    					break;
		    			}  else {
	          				Vector_Tmp.addElement(ST_Hidden.substring(0,j));
		       			ST_Hidden=ST_Hidden.substring(j+2,ST_Hidden.length());
	      			   }
 			   }
	  }

     Vector Vector_hash=new Vector();		
     Integer Int_0 = new Integer(0);	
     Vector_hash=(Vector)Hashtable_old.get((Integer)Int_0);	   	  
     String ST_Select = new String("");
     for (i=0;i<Vector_Tmp.size();i++){
    	   String ST_location=new String("");       
	      ST_location=(String)Vector_Tmp.elementAt(i);
	      Integer Int_location=new Integer(ST_location);
	      int i_location=Int_location.intValue();
	      String ST_temphash = (String)Vector_hash.elementAt( i_location);
	     ST_temphash = ST_temphash.concat("||");
	     ST_temphash = ST_temphash.concat(ST_Select);
	     ST_Select = ST_temphash; 
	 }	 
    session.setAttribute("lwf_choosedm",ST_Select);

%> 
	 <script language="javascript">
			turnto("020403.jsp");
	 </script>
<%
} //end if ("POST".equals(request.getMethod()))
%>	
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
