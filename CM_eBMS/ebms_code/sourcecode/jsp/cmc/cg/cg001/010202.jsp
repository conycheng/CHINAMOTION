<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：		格式：有关如何做前端的实例
Designed：		深圳润迅信息技术有限公司eBMS项目组
Parameter：	   无
Author：			刘文锋
Updated：		
Date：				2001-3-20
Remark:			第一阶段注意套用格式,并把页面调通,有一些需要各个人自己去修改,在第二阶段需要各
						个人自己添加XML的DTD文档资料和一些SERVLET文件,在第三阶段需要各个人与EJB联调
-->
<%@ include file="../../../commom.inc"%>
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
	String St_ReviewPage=new String("");
	St_ReviewPage = XiTong_Value.getPageName();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();	
%>	
<html>
<head>
<title>作废定单确认</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css">
</head>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>

<%
	AprilDisplay AprilDisplay_010202 = new AprilDisplay();
	AprilDisplay_010202.Show_fNextPrevBackHref(response, out);
%>
<body bgcolor="#FFFFFF" topmargin="0" >
<form name="form1" method="post" action="" enctype="multipart/form-data">
  <div align="center"><font color="#000000"><b class="pt11"><font color="#0000FF">作 
    废 定 单 确 认 </font></b></font> <font color="#0000FF"><b>表</b></font> <br>
  </div>
<%
if (St_ReviewPage.equals("010201_bridge.jsp")){
	int i_CountsTemp=0;
	String[] ST_TmpArray1=(String[])session.getAttribute("cmc.ebms.lwf.master.result");
%>

  <table width="520" border="0" cellspacing="1" cellpadding="1" class="pt9" align="center">
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">制单人: </td>
      <td align="left" width="34%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
      <td align="left" width="13%">单号:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">到货仓库ID:</td>
      <td align="left" width="34%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
      <td align="left" width="13%">供货商ID:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
    </tr>
    <tr bgcolor="#FFFFFF">
      <td align="left" width="16%">到货日期:</td>
      <td align="left" width="34%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
      <td align="left" width="13%">合同号:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">采购总量:</td>
      <td align="left" width="34%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
      <td align="left" width="13%">总金额:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">其他说明: </td>
      <td align="left" width="34%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
      <td align="left" width="13%">是否删除:</td>
      <td align="left" width="37%"><%=ST_TmpArray1[i_CountsTemp++]%></td>
    </tr>
  </table>

  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center">
        <font color="#0000FF"><span class="pt9"> </span></font><br>
        <%
        	//Hashtable_Tmp1=ClientTranslate_Translate.getAllColStringHash();
        	Hashtable_Tmp1=(Hashtable)session.getAttribute("cmc.ebms.lwf.detail.result");

					DisplayModuleParm TableHeader_Tmp;
					Vector_Tmp1=new Vector();
					if (Hashtable_Tmp1==null) System.out.println("i===null");
					System.out.println("i==="+Hashtable_Tmp1.size());
/*					TableHeader_Tmp=new DisplayModuleParm("单号");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("到货仓库");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("供货商"	);
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("到货日期");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("合同号");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("采购总量" );
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("总金额" );
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("其他说明");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("作废否");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("制单人");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
*/
					TableHeader_Tmp=new DisplayModuleParm("序列号");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("品类号");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("数量");
					Vector_Tmp1.add((Object)TableHeader_Tmp);				
					TableHeader_Tmp=new DisplayModuleParm("单价");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("价格保护");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("帐期"	);
					Vector_Tmp1.add((Object)TableHeader_Tmp);
					TableHeader_Tmp=new DisplayModuleParm("有效期");
					Vector_Tmp1.add((Object)TableHeader_Tmp);
			        DisplayModule Subsection_Tmp1=new DisplayModule(Vector_Tmp1,Hashtable_Tmp1, out);
			        Subsection_Tmp1.setShowCheck(0);
			        Subsection_Tmp1.FirstSection(response);
	        }
        %>
        <br>
        <font color="#0000FF"><span class="pt9">
        <input type="button" onfocus=clickbutton(this) name="b_print" value="打印(Alt+P)" class="pt11"  onClick="print()">
        <input type="button" onfocus=clickbutton(this) name="b_exit" value="退出(F12)" class="pt11" onClick=back("0100.jsp")>        
      </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>

<%
  session.setAttribute("Hashtable_save", Hashtable_Tmp1);	   
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
