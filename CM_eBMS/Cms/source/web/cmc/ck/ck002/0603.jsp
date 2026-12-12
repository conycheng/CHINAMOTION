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
 	String[] ST_StrInXMLFiledDatas1={ //上传的数据的DTD文档格式（表头）
											"moveout",
											"movein",
											"userid",
											"trandate"
												    };

String[] ST_StrInXMLFiledDatas2={ //上传的数据的DTD文档格式（表内容）
											"good_no",
											"good_qty"
												    };


String[] ST_StrOutXMLFiledDatas1={ //返回的数据的DTD文档格式（表头）
											"sto_no",
											"moveoutname	",
											"moveinname",
											"trandate",
											"username"
										};

String[] ST_StrOutXMLFiledDatas2={ //返回的数据的DTD文档格式（表内容）
											"good_no",
											"good_name",
											"good_dw",
											"good_qty"
											};


	String ST_DtdElementName="servletheadtrade";
	String[][] ST_ArrayHead=new String[1][1];
	String[][] ST_ArrayTable=new String[1][1];
	int i=0, j=0;
	Vector Vector_temp;
	int i_Count=0;

/**
  String sto_no=new String("");
  String moveout=new String("");
  String moveoutname=new String("");
  String movein=new String("");
  String moveinname=new String("");
  String trandate=new String("");
  String movememo=new String("");
*/

	String ST_StrServlet			 = new String("cms/Ck_ck002_0602_02");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_ck002_0602_02.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
%>

<%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
	Vector Vector_overall = new Vector();
	Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
	int i_Head_Value_Length=5;
    if (Vector_overall==null){
   		Vector_overall=new Vector();
   		for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");
   	} 
	else{
	   	if (Vector_overall.size()<i_Head_Value_Length)
	   		for (i=Vector_overall.size();i<i_Head_Value_Length;i++) Vector_overall.add(" ");//确保长度与录入框的个数一样
   	}
//	for (int ii=0;ii<i_Head_Value_Length;ii++) System.out.println((String)Vector_overall.elementAt(ii));

	 i=0;
	  String ST_Stono				=new String("");
	  String ST_Moveout			= (String)Vector_overall.elementAt(i++);
	  String ST_Moveoutname= (String)Vector_overall.elementAt(i++);
	  String ST_Movein				= (String)Vector_overall.elementAt(i++);
	  String ST_Moveinname	= (String)Vector_overall.elementAt(i++);
	  String ST_Trandate			= (String)Vector_overall.elementAt(i++);
	  String ST_Username		=new String("");
	i=0;

	Hashtable_Tmp1=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
	if (Hashtable_Tmp1==null || Hashtable_Tmp1.size()<=0 || ((Vector)Hashtable_Tmp1.get(new Integer(0))).size() <=0 ) {
%>			
		<script language="javascript">
			alert("您必须输入数据！");
			turnto("0602.jsp");
		</script>				
<%
			return;
	}		
	Hashtable_Tmp1=Translation.Hashtable_ColToRow(Hashtable_Tmp1);
	ST_ArrayHead=InvertFun.HashToArray(Hashtable_Tmp1);
%>			

<%
	//以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写

	if (St_ReviewPage.equals("0602.jsp")) {
		//添加一条记录到HASH表	
		Vector_Tmp1 = new Vector();
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		Hashtable_Tmp1.put(new Integer(i_Count++),(Object)Vector_Tmp1);	//加到HASH表
		Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
		//以上代码请大家照抄

///////////////////////////////////////////////////////////////////////////////////////////		
		Vector_Tmp1=new Vector();
		i=0;
		XmlDtdAttObj_Temp1=new XmlDtdAttObj( ST_StrInXMLFiledDatas1[i++],  ST_Moveout );
			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj( ST_StrInXMLFiledDatas1[i++],  ST_Movein );
			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
//		XmlDtdAttObj_Temp1=new XmlDtdAttObj( ST_StrInXMLFiledDatas1[i++],  "TEST" );
		XmlDtdAttObj_Temp1=new XmlDtdAttObj( ST_StrInXMLFiledDatas1[i++], XiTong_Value.getDTDNameValue() );
			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj( ST_StrInXMLFiledDatas1[i++],  ST_Trandate );
			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		Hashtable_Tmp1.put(new Integer(i_Count++), (Object)Vector_Tmp1 );
		Vector_XmlDTDElementName.add("clientheadtrade");
		i=0;	
		//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

//out.println("ST_ArrayHead.length="+ST_ArrayHead.length);
		for (i=0;i<ST_ArrayHead.length;i++)
		{ //一行一行，同时处理子表, 明细 数据
			Vector_Tmp1 = new Vector();      //子表
			for (j=0;j<ST_ArrayHead[i].length;j++)
			{
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas2[j], ST_ArrayHead[i][j]);
				Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
			}
			Hashtable_Tmp1.put(new Integer(i_Count++), Vector_Tmp1);//子表
			Vector_XmlDTDElementName.add("clienttrade");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
			//处理完一行子表后，继续处理这一行的明细
		}
/////////////////////////////////////////////////////////////////////////////////////////////////
		
		ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
		ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
		ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
		ClientTranslate_Translate.setServletFileName(ST_StrServlet);
		ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
		ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
		ClientTranslate_Translate.TranslateData();
		i_ErrorNo=ClientTranslate_Translate.getErrorNo();
		if (i_ErrorNo!=0){
out.println(i_ErrorNo);			
%>

	<script language="javascript">
		alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
		turnto("0602.jsp");
	</script>				
<%
			return;
		}
	}
%>

<%
	if ("POST".equals(request.getMethod())){
	   if (St_ReviewPage.equals("0602.jsp")){
			ST_DtdElementName="servletheadtrade";
			ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);

			int i_maxheadcount=5;
			Vector_temp=new Vector();	
			if (i_maxheadcount<=ST_ArrayHead[0].length)
				for (i=0; i<i_maxheadcount; i++)
					  Vector_temp.add((String)ST_ArrayHead[0][i]);
			else
		   {
				for (i=0; i<ST_ArrayHead[0].length; i++)
					Vector_temp.add((String)ST_ArrayHead[0][i]);
				for (i=ST_ArrayHead[0].length; i<i_maxheadcount; i++)
					Vector_temp.add("");
		   }
		  session.setAttribute("cm.ebms.cmc.overall", Vector_temp);

		ST_DtdElementName="servlettrade";
		ST_ArrayTable=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
		Hashtable Hashtable_table = InvertFun.ArrayToHash(ST_ArrayTable);		
		session.setAttribute("cm.ebms.cmc.printdetail", Hashtable_table);

//	for(int kk=0; kk<ST_ArrayTable.length; kk++)
//		for(int ll=0; ll<ST_ArrayTable[kk].length; ll++)
//			System.out.println("    ST_ArrayTable["+kk+"]["+ll+"]="+ST_ArrayTable[kk][ll]);
	   }
	}
%>


<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0"  onload="foc()">  
 <form name="form1" method="post" action="" >
	<table width=100%  border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF" align="center">
		<tr align=center><td><b class="pt11"><font color="#0000FF">调拨申请单</font></b> </td></tr>
		<tr><td  height=35></td></tr>
	</table>

<%
	if ("POST".equals(request.getMethod())){
	   if (St_ReviewPage.equals("0602.jsp")){
		   i=0;
		   Vector_temp				= (Vector)session.getAttribute("cm.ebms.cmc.overall");
			ST_Stono					= (String)Vector_temp.elementAt(i++);
			ST_Moveoutname	= (String)Vector_temp.elementAt(i++);
			ST_Moveinname		= (String)Vector_temp.elementAt(i++);
			ST_Trandate			= (String)Vector_temp.elementAt(i++);
			ST_Username			= (String)Vector_temp.elementAt(i++);
			i=0;
%>

			<table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099" align="center">
			<tr>
				<td align=left width=260  height=35 bgcolor="#FFFFFF" class="pt11" ><%="申请单号:　"+ST_Stono%></td>
			  <td align=left width=260 height=35  bgcolor="#FFFFFF" class="pt11"><%="到货时间: "+ST_Trandate%></td>
			</tr>	
			<tr> 
			  <td align=left width=260  height=35 bgcolor="#FFFFFF" class="pt11"><%="调出地点:　"+charType.UnicodeToGB(ST_Moveoutname)%></td>
			  <td align=left width=260 bgcolor="#FFFFFF" class="pt11"><%="调入地点:　"+charType.UnicodeToGB(ST_Moveinname)%></td>
			</tr>
		</table>
		
		<br>		

<%
		SplitDisplay_Tmp1.setHashtable(ST_ArrayTable);
		Vector_temp = new Vector();
		Vector_temp.add("品类码");
		Vector_temp.add("商品名称");
		Vector_temp.add("单位");
		Vector_temp.add("调拨数量");

		Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
		Vector_LinkFileName.add("");//空时就不需要加入明细
		Vector_LinkFileName.add("");
		Vector_LinkFileName.add("");
		Vector_LinkFileName.add("");

		Vector Vector_Position=new Vector();
		SplitDisplay_Tmp1.setInputButton(Vector_Position);

		//以下display的显示做准备
	   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
	   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);
	   SplitDisplay_Tmp1.setRowPerPage(500);
	   SplitDisplay_Tmp1.setShowButton(-1);
		SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮		
		SplitDisplay_Tmp1.Display();
%>

    <br>
    
     <table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
       <tr> 
          <td height="40" class="pt9"><%="调出部门签字:　　　　　　调入部门签字:　　　　　　制表人:"+charType.UnicodeToGB(ST_Username)%></td>
       </tr>
     </table>

     <table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
       <tr> 
          <td align=center>
			<input type="button" name="b_print" value="打印(Alt+P)"  class="pt11" OnFocus=clickbutton(this) OnClick="print()">
	        <input type="button" name="b_back" value="返回(Alt+R)"  class="pt11" OnFocus=clickbutton(this) OnClick=href("index.jsp")>
		 </td>
		</tr>
	</table>

<%
	   }
	}
%>
		<input type='hidden' name='Hidden_Check' value=''>
		<input type='hidden' name='Hidden_Button' value=''>
		<input type='hidden' name='Hidden_Select_Name' value=''>

 </form>
</body></html>

<%	
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%> 