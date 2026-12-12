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
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<%
	AprilDisplay AprilDisplay_0201del = new AprilDisplay();
	AprilDisplay_0201del.Show_Turnto(response, out);
%>

<form method="post" action="" name="form1"></form>
<%
	int i,j;
	String[][] ST_ArrayValues=new String[1][1];
	ST_ArrayValues=(String[][])session.getAttribute("cm.ebms.cmc.lwf.TmpValues");
	if (ST_ArrayValues!=null) {
		String ST_Tmp2=(String)request.getParameter("Hidden_Check");
		StringSplit StringSplit_Tmp1=new StringSplit(ST_Tmp2,"||");
		String[] ST_Posi=StringSplit_Tmp1.toArray();
		Hashtable Hashtable_Tmp1=InvertFun.ArrayToHash(ST_ArrayValues);//将String[][]转换为Hashtable
		int i_OldSize=Hashtable_Tmp1.size();
		Integer I_Count=new Integer(0);
	 	for (i=ST_Posi.length-1;i>-1;i--){//先从Hashtable中删除
	 		if (ST_Posi[i].length()<=0) continue;
	 		I_Count=new Integer(ST_Posi[i]);
	 		Hashtable_Tmp1.remove(I_Count);
	 		}
		j=0;
		Hashtable Hashtable_Tmp2=new Hashtable();
		for (i=0;i<i_OldSize;i++){//再调整Hashtable中的键的顺序,从0开始,生成新的Hashtable
			I_Count=new Integer(i);
			Object Object_Tmp1=Hashtable_Tmp1.get(I_Count);
			if (Object_Tmp1!=null) Hashtable_Tmp2.put(new Integer(j++),Object_Tmp1);
			}
		if (Hashtable_Tmp2.size()<=0) {
				session.removeAttribute("cm.ebms.cmc.lwf.TmpValues");
				System.out.println("Delete All");
				}
			else{
				ST_ArrayValues=InvertFun.HashToArray(Hashtable_Tmp2);//将Hashtable转换为String[][]
				session.setAttribute("cm.ebms.cmc.lwf.TmpValues",ST_ArrayValues);
			}
		}
%>
	 <script language="javascript">
			turnto("0201.jsp");
	 </script>
<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
