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
	AprilDisplay AprilDisplay_02011301bridge = new AprilDisplay();
	AprilDisplay_02011301bridge.Show_Turnto(response, out);
%>

<form name="form1" method="post">
</form>

<%
if ("POST".equals(request.getMethod())){
		SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
	 	SplitDisplay_Tmp1.BackupTextDatas();

    String ST_Hidden = (String)request.getParameter("Hidden_Check");
    if (ST_Hidden==null) {   
    		System.out.println("Hidden_Check is null.");
%>
	 <script language="javascript">
			turnto("0101.jsp");
	 </script>							
<%       
		return;
		}
		int i_chk;
		i_chk = ST_Hidden.indexOf("||",0);
    if (i_chk==-1) {   
    		System.out.println("Hidden_Check is empty.");
%>
	 <script language="javascript">
			turnto("0101.jsp");
	 </script>							
<%       
		return;
		}

    System.out.println("Hidden_Check"+ST_Hidden);
    Hashtable Hashtable_old = (Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
		if (Hashtable_old==null){
			 Hashtable_old = new Hashtable();
		}     
   	   int l,i,j,len1;
	   Vector Vector_Tmp=new Vector();			
		l=0;
		String ST_Hidden2=ST_Hidden;
		if (ST_Hidden.length()>0){
			   j=0;
				for (len1=0;ST_Hidden.length()>0;len1++) {
		    			j=ST_Hidden.indexOf("||",0);
		    			if (j==-1) {  
			    					break;
		    			}  else {
		    				String ST_Hidden1=ST_Hidden.substring(0,j);
	          		Vector_Tmp.addElement(ST_Hidden1);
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
	 System.out.println("lwf_choosepl"+ST_Select);
   session.setAttribute("lwf_choosepl",ST_Select);
  	
	 ST_Hidden=ST_Hidden2;
	 StringSplit StringSplit_Tmp1=new StringSplit(ST_Hidden2,"||");
	 String[] St_ArrayStrTmp1=StringSplit_Tmp1.toArray();
	 for (len1=0;len1<St_ArrayStrTmp1.length-1;len1++) 
		SplitDisplay_Tmp1.delete(Integer.valueOf(St_ArrayStrTmp1[len1]).intValue());
 	 	Hashtable Hashtable_Select = SplitDisplay_Tmp1.getDelHashRst();
 	 	session.setAttribute("cm.ebms.cmc.lwf.selected",Hashtable_Select);
%> 
	 <script language="javascript">
			turnto("0101.jsp");
	 </script>
<%
} //end if ("POST".equals(request.getMethod()))
%>	
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
