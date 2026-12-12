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
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
%>

<script language="javascript">
function turnto(){
	form1.action="0402.jsp";
	form1.submit();
}
</script>
<form name="form1" method="post" action="0402.jsp">
    <input type="hidden" name="Hidden_Button" value="<%=(String)request.getParameter("Hidden_Button")%>">
</form>
<%
if ("POST".equals(request.getMethod())){
  SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
  VectorOprate VectorOprate_Tmp1=new VectorOprate();
  if ("add".equals(request.getParameter("Hidden_Button"))){     
      String stor_rec_no = (String)request.getParameter("stor_rec_no");              //品类号
      String stor_rec_time = (String)request.getParameter("stor_rec_time");              //数量
      String stoc_no = (String)request.getParameter("stoc_no");            //单价
      String stor_id = (String)request.getParameter("stor_id");    //保护价格
      String dhsj = (String)request.getParameter("dhsj");      //帐期
      String supply_id = (String)request.getParameter("supply_id");                      //备注         
      String stor_rec_mark = (String)request.getParameter("stor_rec_mark");                      //备注         
      //<!--**重要:有明细才有以下-->
      String ST_detail =(String)request.getParameter("Hidden_Select_Detail");			//对应明细的框,初试化一律为空
      //<!--**重要:有明细才有以上-->

      Vector Vector_new=new Vector();            //this Vector will be add to Hashtable
      Vector_new.add((String)stor_rec_no);
      Vector_new.add((String)stor_rec_time);
      Vector_new.add((String)stoc_no);
      Vector_new.add((String)stor_id);
      Vector_new.add((String)dhsj);
      Vector_new.add((String)supply_id);
      Vector_new.add((String)stor_rec_mark);

      //<!--**重要:有明细才有以下-->
      Vector_new.add((String)ST_detail);
      //<!--**重要:有明细才有以上-->

      System.out.println(stor_rec_no);
      SplitDisplay_Tmp1.add(Vector_new,false);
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
//删除时用于后台
      for (int i=0;i<Hashtable_Del.size();i++){
        Vector_Tmp=(Vector)Hashtable_Del.get(new Integer(i));
        j=0;
        String stor_rec_no = (String)Vector_Tmp.elementAt(j++);              //品类号
        String stor_rec_time =(String)Vector_Tmp.elementAt(j++);              //数量
        String stoc_no = (String)Vector_Tmp.elementAt(j++);           //单价
        String stor_id = (String)Vector_Tmp.elementAt(j++);      //保护价格
        String dhsj = (String)Vector_Tmp.elementAt(j++);       //帐期
        String supply_id = (String)Vector_Tmp.elementAt(j++);                      //备注         
        String stor_rec_mark = (String)Vector_Tmp.elementAt(j++);                       //备注         
        System.out.println(stor_rec_no);    
      }
    
    
    }

	if ("update".equals(request.getParameter("Hidden_Button"))){
      SplitDisplay_Tmp1.setModifyRecord();
		}
	}
%>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>

<script language="javascript">
	turnto("0402.jsp");
</script>
