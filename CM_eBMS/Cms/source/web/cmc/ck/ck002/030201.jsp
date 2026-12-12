<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		李富雄
Updated：		
Date：			2001-03-28
-->

<%@ page language="java" contentType="text/html; charset=gb2312" %>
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

<form name="form2" method="post" action="">
		<input type='hidden' name='form_hidden' value=''>
</form>

<script language="javascript">
 function turnto(str1){
	form2.action=str1;
	form2.submit();
}
</script>

<%

  SplitDisplay SplitDisplay_Tmp1;
  StringSplit StringSplit_Tmp1;
	String[] ST_StrInXMLFiledDatas={
		"sto_no"
		};
	
  String ST_Stono=new String("");
  String ST_Moveoutname=new String("");
  String ST_Moveinname=new String("");
  String ST_Trandate=new String("");
  String ST_Movememo=new String("");
  String ST_Username=new String("");
  

  Vector Vector_temp;
  String ST_DtdElementName="";
	String[][] ST_ArrayHead=new String[1][1];
  String ST_StrServlet	 = new String("cms/Ck_ck002_0302_02");//远程SERVLET名称
  String ST_StrServerDTDName = new String("cms/dtd/in_ck002_0302_02.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	int i,j,i_ErrorNo=-1,k,i_Count=0,i_SerialNo=0;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=null;
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
  Vector Vector_overall;

  //以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
%>

<%
if ("POST".equals(request.getMethod())){
	if ("0302.jsp".equals(St_ReviewPage)){

    SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
    String ST_hidden=(String)request.getParameter("Hidden_Check");
    System.out.println(ST_hidden);
    StringSplit_Tmp1=new StringSplit(ST_hidden,"||");
    String[] ST_Selected = StringSplit_Tmp1.toArray();
    for (i=0;i<ST_Selected.length-1;i++){
      k=Integer.valueOf(ST_Selected[i]).intValue();
      SplitDisplay_Tmp1.delete(k);
    }

    Hashtable Hashtable_Del=SplitDisplay_Tmp1.getDelHashRst();
    System.out.println(" Hashtable_Del size() is  " + Hashtable_Del.size());
    ST_ArrayHead=InvertFun.HashToArray(Hashtable_Del);
    Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
    SplitDisplay_Tmp1.ClearSession();

      Hashtable_Tmp1=new Hashtable();
      Vector_XmlDTDElementName=new Vector();
		  //添加一条记录到HASH表	
		  Vector_Tmp1 = new Vector();//系统标志
		  XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
		  Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		  XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
		  Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		  XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
		  Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
      Hashtable_Tmp1.put(new Integer(i_Count++),(Object)Vector_Tmp1);	//系统标志
		  Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
		  //以上代码请大家照抄

      for (i=0;i<ST_ArrayHead.length;i++){ //一行一行，同时处理 子表,明细 数据
        Vector_Tmp1 = new Vector();      //子表
        XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_ArrayHead[i][0]);
        //      System.out.println(ST_StrInXMLFiledDatas[0]);
        //      System.out.println(ST_ArrayHead[i][0]);

        Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
        Hashtable_Tmp1.put(new Integer(i_Count++),Vector_Tmp1);//子表
		    Vector_XmlDTDElementName.add("clientheadtrade");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
      }
		  ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
		  ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
		  ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
		  ClientTranslate_Translate.setServletFileName(ST_StrServlet);
		  ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
		  ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
		  ClientTranslate_Translate.TranslateData();
		  i_ErrorNo=ClientTranslate_Translate.getErrorNo();
		  if (i_ErrorNo!=0){
%>
	<script language="javascript">
		alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
		turnto("0302.jsp");
	</script>				
<%
			return;
		}
	}
}
%>

<script language="javascript" src="/cms/js/quickey.js"></script> 
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script> 
<script language="javascript" src="/cms/js/buttonshare.js"></script>

<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>


<%
if ("POST".equals(request.getMethod())){
  if (St_ReviewPage.equals("0302.jsp")){
  ST_DtdElementName="servletheadtrade";
  ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
  int len1=ClientTranslate_Translate.getRowCounts(ST_DtdElementName);
  int len2=ClientTranslate_Translate.getMaxColCounts(ST_DtdElementName);

  for (i=0;i<len1;i++){
		j=0;
		ST_Stono					= (String)(ST_ArrayHead[i][j++]);
		ST_Moveoutname	= (String)(ST_ArrayHead[i][j++]);
		ST_Moveinname		= (String)(ST_ArrayHead[i][j++]);
		ST_Trandate			= (String)(ST_ArrayHead[i][j++]);
		ST_Movememo		= (String)(ST_ArrayHead[i][j++]);
		ST_Username			= (String)(ST_ArrayHead[i][j++]);
  }
	  Vector_temp=new Vector();
      Vector_temp.add((String)ST_Stono);
      Vector_temp.add((String)ST_Moveoutname);
      Vector_temp.add((String)ST_Moveinname);
      Vector_temp.add((String)ST_Username);
      Vector_temp.add((String)ST_Trandate);      
      Vector_temp.add((String)ST_Movememo);
      session.setAttribute("cm.ebms.cmc.overall",Vector_temp);
  }
}
%>

<%
  Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
	i=0;
  ST_Stono 				= (String)Vector_overall.elementAt(i++);
  ST_Moveoutname	= (String)Vector_overall.elementAt(i++);
  ST_Moveinname		= (String)Vector_overall.elementAt(i++);
  ST_Username			= (String)Vector_overall.elementAt(i++);
  ST_Trandate			= (String)Vector_overall.elementAt(i++);
  ST_Movememo			= (String)Vector_overall.elementAt(i++);
 	i=0;
%>

<body bgcolor="#FFFFFF" class="bgpicture"  topmargin="0"  onload="foc()">
<form name="form1" method="post" action="">
  
 		<table width=100%  border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF" align="center">
			<tr align=center><td><b class="pt11"><font color="#0000FF">商品调拨(调出)单</font></b> </td></tr>
			<tr><td  height=35></td></tr>
		</table>
	   <table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099" align="center">
        <tr height="30" > 
          <td class="pt11"  bgcolor="#FFFFFF"   ><%="调拨单号:　"+ST_Stono%></td>
          <td class="pt11"  bgcolor="#FFFFFF"   ><%="调出时间:　"+ST_Trandate%></td>
        </tr>
        <tr height="30" > 
          <td class="pt11"  bgcolor="#FFFFFF"   ><%="调出地点:　"+charType.UnicodeToGB(ST_Moveoutname)%></td>
          <td class="pt11"  bgcolor="#FFFFFF"   ><%="调入地点:　"+charType.UnicodeToGB(ST_Moveinname)%></td>
        </tr>
        <tr height="30" > 
          <td class="pt11"  bgcolor="#FFFFFF"  colspan=2 ><%="调拨原因:　"+charType.UnicodeToGB(ST_Movememo)%></td>
        </tr>
      </table>
<br>

<%
      SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
      if (St_ReviewPage.equals("0302.jsp")){
				ST_DtdElementName="servlettrade";
				ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
				SplitDisplay_Tmp1.setHashtable(ST_ArrayHead);
      }

		Vector_temp = new Vector();
		Vector_temp = new Vector();
		Vector_temp.add("条码");
		Vector_temp.add("商品名称");
		Vector_temp.add("单位");
		Vector_temp.add("调拨数量");

   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");

   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);
   SplitDisplay_Tmp1.setRowPerPage(500);
   SplitDisplay_Tmp1.setShowButton(-1);

		Vector Vector_Position=new Vector();
		SplitDisplay_Tmp1.setInputButton(Vector_Position);

	   SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮		

   //以上display的显示做准备
   SplitDisplay_Tmp1.Display();
%>

     <br>
	 <table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
       <tr> 
          <td align=center>
			    <input type="button" name="b_print" value="打印(Alt+P)" class="pt11" OnFocus=clickbutton(this) OnClick=submitform("prn_move.jsp")>          
	        <input type="button" name="b_back" value="返回(Alt+R)" class="pt11" OnFocus=clickbutton(this) OnClick=submitform("0302.jsp")>
		 </td>
		</tr>
	</table>

		<input type='hidden' name='Hidden_Check' value=''>
		<input type='hidden' name='Hidden_Button' value=''>
		<input type='hidden' name='Hidden_Select_Name' value=''>

</form>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
