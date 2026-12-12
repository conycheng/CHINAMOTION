<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
<%@ 
		page import="client.cm.ebms.cmc.share.*"	
%>
<%
if (!LoginCheck.isTruely(request,response))  return;
%>

<%
SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
String St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
int i_MinLength,i,i_row=1,j,len;
SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

//find the Vector which contain the roleid and rolename from session
String ST_Roleid=new String("");
String ST_Rolename=new String("");
Vector Vector_Roleid=new Vector();
Vector Vector_Rolename=new Vector();

if ("POST".equals(request.getMethod())){
	if ("0101.jsp".equals(St_ReviewPage)){
			Hashtable Hashtable_old=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
			Vector_Roleid=(Vector)Hashtable_old.get(new Integer(0));
			Vector_Rolename=(Vector)Hashtable_old.get(new Integer(2));
	}
}
%>

<%
if ("POST".equals(request.getMethod())){
	charType charType_charType1=new charType();
	if (!"0101.jsp".equals(St_ReviewPage)){
		ST_Roleid=charType_charType1.UnicodeToGB((String)request.getParameter("Hidden_Roleid"));
		ST_Rolename=charType_charType1.UnicodeToGB((String)request.getParameter("Hidden_Rolename"));
	}
	if ("0101.jsp".equals(St_ReviewPage)){
		SplitDisplay_Tmp1.BackupTextDatas();
		SplitDisplay_Tmp1.BakupSession();
		SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
		String ST_SelectName=charType_charType1.UnicodeToGB((String)request.getParameter("Hidden_Select_Name"));
		String St_DetailValue=charType_charType1.UnicodeToGB((String)request.getParameter(ST_SelectName));//得到上一个页面的详细信息,记录之间以北&&隔开,字段之间以||隔开
		session.setAttribute("cm.ebms.cmc.Save.Detail.RowCol",ST_SelectName);
		StringSplit StringSplit_Tmp1=new StringSplit();
		StringSplit_Tmp1.ResetString(St_DetailValue,"&&");
		String[] ST_Rst1=StringSplit_Tmp1.toArray();
		if (ST_Rst1.length>0) i_row=ST_Rst1.length;
		StringSplit_Tmp1.ResetString(ST_Rst1[0],"||");
		String[] ST_RstValues1=StringSplit_Tmp1.toArray();
		i_MinLength=ST_RstValues1.length;

		if (St_DetailValue.length()>0) {
			String[][] ST_Hash=new String[i_row][i_MinLength];
			for (i=0;i<i_row;i++){
				StringSplit_Tmp1.ResetString(ST_Rst1[i],"||");
				String[] ST_Rst2=StringSplit_Tmp1.toArray();
				len=i_MinLength;
				if (ST_Rst2.length<i_MinLength) len=ST_Rst2.length;
				for (j=0;j<len;j++)	ST_Hash[i][j]=ST_Rst2[j];
				for (j=len;j<i_MinLength;j++) ST_Hash[i][j]="";
				}
			SplitDisplay_Tmp1.setHashtable(ST_Hash);
			}

//to find the role_id and role_name from Vector
	     int m,count=0,i_location;
	     Integer Int_count=new Integer(count);
	     String ST_Rowid=new String("");
	     m=ST_SelectName.indexOf("||",0);
	     ST_Rowid=ST_SelectName.substring(0,m);
		   Integer Int_Rowid=new Integer(ST_Rowid);
		   int i_rowid=Int_Rowid.intValue();	
			 ST_Roleid=(String)Vector_Roleid.elementAt(i_rowid);
			 ST_Rolename=(String)Vector_Rolename.elementAt(i_rowid);
		}
	}
%>
<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css">
</head>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../buttonshare.js"></script>
<script language="javascript" src="../../../CheckAll.js"></script>

<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<form name="form1" method="post" action="">
  <table width="531" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF"> 
        角色--(<%=ST_Rolename%>)拥有的功能列表</font></b></font> <br>
        <br>
<%
//   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
   Vector Vector_temp = new Vector();
   Vector_temp.add("功能编码 ");
   Vector_temp.add("功能组");
   Vector_temp.add("功能描述");
   Vector_temp.add("级别");
   
   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setShowButton(-1);
   //SplitDisplay_Tmp1.setRowPerPage(10);
   //SplitDisplay_Tmp1.setDeletePage("010102_bridge.jsp");
   //SplitDisplay_Tmp1.setAddPage("0102.jsp");
   //SplitDisplay_Tmp1.setUpdatePage("0102.jsp");
   //SplitDisplay_Tmp1.setReturnPage("0101.jsp");
   //SplitDisplay_Tmp1.setScrollPage("010102.jsp");
   //SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
   //以上display的显示做准备
   SplitDisplay_Tmp1.Display();
%>
      </td>
    </tr>
  </table>
<p align="center"> 
    <input type="button" name="b_add" value="增加(F7)" onfocus=clickbutton(this) Onclick=press_add("0102_bridge.jsp") class="pt11">
    <input type="button" name="b_delete" value="删除(F8)" onfocus=clickbutton(this) Onclick=press_delete("0102_bridge.jsp") class="pt11">
    <input type="button" name="b_back" value="返回(Alt+R)" onfocus=clickbutton(this) Onclick=press_return("0102_bridge.jsp") class="pt11">
    <input type="hidden" name="Hidden_Check" value="">
    <input type="hidden" name="Hidden_Button" value="">
    <input type="hidden" name="Hidden_Roleid" value="<%=ST_Roleid%>">
    <input type="hidden" name="Hidden_Rolename" value="<%=ST_Rolename%>">
  </p>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>