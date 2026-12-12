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
	AprilDisplay AprilDisplay_060102bridge = new AprilDisplay();
	AprilDisplay_060102bridge.Show_Turnto(response, out);
%>

<form name="form1" method="post">
</form>

<%
if ("POST".equals(request.getMethod())){
		if ("delete".equals(request.getParameter("Hidden_Button"))){       //删除操作
		/*
       	  String ST_hidden=new String("");
			  ST_hidden=(String)request.getParameter("Hidden_Check");
			
			  int l,i,j,len1;
			  Vector Vector_Tmp=new Vector();			
				l=0;
				if (ST_hidden.length()>0){
						   j=0;
			  				for (len1=0;ST_hidden.length()>0;len1++) {
					    			j=ST_hidden.indexOf("||",0);
					    			if (j==-1) {  
					    					break;
					    			}  else {
			           				Vector_Tmp.addElement(ST_hidden.substring(0,j));
					       			ST_hidden=ST_hidden.substring(j+2,ST_hidden.length());
					    			}
			 			   }
			  }
			  */
			  //从hashtable列中找到要删除的记录生成
			  //vector
			  //传送删除的vector给servlet
			  %>
			  <script language="javascript">
						turnto("060102.jsp");
			  </script>
			  <%
       } //end if ("delete".equals(request.getParameter("Hidden_Button")))       //删除操作
       
		if ("update".equalsIgnoreCase(request.getParameter("Hidden_Button"))){        //修改操作
		    /*
			 String ST_Rowid=(String)request.getParameter("Hidden_Check");
	      
	    	 int ii=-1,count=0,i_location;
	     	Integer Int_count=new Integer(count);
	     	ii=ST_Rowid.indexOf("||",0);
	     	ST_Rowid=ST_Rowid.substring(0,ii);
	      
		   Integer Int_Rowid=new Integer(ST_Rowid);
		   int i_rowid=Int_Rowid.intValue();
		   VectorOprate VectorOprate_Tmp1=new VectorOprate(request);
		   VectorOprate_Tmp1.update(i_rowid,Vector_new);
		   */
		   //从hashtable列中找到要修改的记录生成
		   //vector，关键字查找
		   //传送要修改的vector给servlet
		   //传回要修改的明细
		   String  ST_QueryValue=request.getParameter("Hidden_Check");
			 Hashtable Hashtable_old = (Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
		   Hashtable_old=Translation.Hashtable_ColToRow(Hashtable_old);
		   int i_Selected=ST_QueryValue.indexOf("||");
		   if (i_Selected == -1) {
%>
	<script language="javascript">
		alert("请选择要编辑的内容!");		
		window.location.href="060102.jsp";
	</script>
<%			
			   return;
	    	}			   
	     ST_QueryValue=ST_QueryValue.substring(0,i_Selected);
	     Vector Vector_Tmps1=(Vector)Hashtable_old.get(new Integer(ST_QueryValue));
	     ST_QueryValue=(String)Vector_Tmps1.elementAt(0); 
		   session.setAttribute("cm.ebms.cmc.lwf.QueryValue", ST_QueryValue);
%>
	 <script language="javascript">
			turnto("060101.jsp");
	 </script>
<%
		}
}		
%>	 
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
