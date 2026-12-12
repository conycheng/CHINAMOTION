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
	int i_MAXROW = 20, i=0, j=0;
 	String[] ST_StrInXMLFiledDatas1={ //上传的数据的DTD文档格式（表头）
											"tran_site",
											"tran_date"
												    };

String[] ST_StrInXMLFiledDatas2={ //上传的数据的DTD文档格式（表内容）
											"good_no",
											"good_name",
											"good_dw",
											"good_qty",
											"good_qty2",
											"good_memo"
												    };

	String[][] ST_ArrayHead=new String[1][1];
	String[][] ST_ArrayTable=new String[1][1];

	String ST_StrServlet			 = new String("cms/Ck_ck005_0402_02");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_ck005_0402_02.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_Count=0;	
	int i_ErrorNo=-1;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
    Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();

	String ST_DtdElementName="";
	Vector Vector_temp = new Vector();
	SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
	String ST_Transite=new String("");
	String ST_Trandate=new String("");
	String ST_Sitename=new String("");
%>

<%
	//以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("0402.jsp")) {
		//添加一条记录到HASH表	
	    Vector_Tmp1 = new Vector();
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		
		Hashtable_Tmp1.put(new Integer(i_Count++), (Object)Vector_Tmp1);	//加到HASH表
		Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
		//以上代码请大家照抄

///////////////////////////////////////////////////////////////////////////////////////////		
		Vector_Tmp1=(Vector)session.getAttribute("cm.ebms.cmc.overall");
		ST_Transite = (String)Vector_Tmp1.elementAt(i++);
		ST_Trandate = (String)Vector_Tmp1.elementAt(i++);
		ST_Sitename = (String)Vector_Tmp1.elementAt(i++);

		i=0;
		Vector_Tmp1=new Vector();
		XmlDtdAttObj_Temp1=new XmlDtdAttObj( ST_StrInXMLFiledDatas1[i++],  ST_Transite );
			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj( ST_StrInXMLFiledDatas1[i++],  ST_Trandate );
			Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		Hashtable_Tmp1.put(new Integer(i_Count++), (Object)Vector_Tmp1 );
		Vector_XmlDTDElementName.add("clientheadtrade");
		i=0;	
		//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

//out.println("ST_ArrayHead.length="+ST_ArrayHead.length);

	    SplitDisplay_Tmp1.BackupTextDatas();		
		Hashtable Hashtable_Tmp2=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
		Hashtable_Tmp2=Translation.Hashtable_ColToRow(Hashtable_Tmp2);
		ST_ArrayHead=InvertFun.HashToArray(Hashtable_Tmp2);

		// 加入数量
		Vector Vector_Save = (Vector)session.getAttribute("cm.ebms.cmc.stocksave01");
		String[][] ST_ArrayToBack=new String[ST_ArrayHead.length][ST_ArrayHead[0].length+1];
		for (int k=0; k<ST_ArrayHead.length; k++) {
			ST_ArrayToBack[k][0] = ST_ArrayHead[k][0];
			ST_ArrayToBack[k][1] = ST_ArrayHead[k][1];
			ST_ArrayToBack[k][2] = ST_ArrayHead[k][2];
			ST_ArrayToBack[k][3] = (String)Vector_Save.elementAt(k);
			ST_ArrayToBack[k][4] = ST_ArrayHead[k][3];
			ST_ArrayToBack[k][5] = ST_ArrayHead[k][4];
		}

		// 输入的实际数量必须为数字
		try {
			for (int k=0; k<ST_ArrayHead.length; k++) {
				Integer I_test = Integer.valueOf(ST_ArrayToBack[k][4]);
				if (I_test.intValue()< 0) {
%>
					<script language="javascript">
						alert("实际数量必须全部为正数。");
						turnto("0202.jsp");
					</script>
<%				
					return;
				}				
			}
		}	
		catch (Exception e) {
%>
	<script language="javascript">
		alert("实际数量必须全部为数字。");
		turnto("0202.jsp");
	</script>				
<%
			return;
		}

		for (i=0;i<ST_ArrayToBack.length;i++)
		{ //一行一行，同时处理子表, 明细 数据
			Vector_Tmp1 = new Vector();      //子表
			for (j=0;j<ST_ArrayToBack[i].length;j++)
			{
				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas2[j], ST_ArrayToBack[i][j]);
				Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
			}
			Hashtable_Tmp1.put(new Integer(i_Count++), Vector_Tmp1);//子表
			Vector_XmlDTDElementName.add("clienttrade");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
			//处理完一行子表后，继续处理这一行的明细
		}
/////////////////////////////////////////////////////////////////////////////////////////////////
		

/**		
	  String  ST_QueryName=new String("1");
	  String  ST_QueryCon=new String("=");
	  String  ST_QueryValue=new String("ALL");
	
		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_QueryName);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_QueryCon);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_QueryValue);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
	//	System.out.println(XiTong_Value.getHttpClient());
	//	System.out.println(XiTong_Value.getHttpServer());
*/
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
		turnto("0402.jsp");
	</script>				
<%
			return;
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

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0"  onload="foc()" >  
 <form name="form1" method="post" action="" >

<table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr align="center" valign="middle"> 
		<td class="pt11blue"  height=40>盘 点 表</td>
	</tr>
</table>

<table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099" align="center">
	  <tr>
		<td height="30" width="250" bgcolor="#FFFFFF" class="pt11"><%="营业点编号："+ST_Transite%></td>
		<td height="30" width="250" bgcolor="#FFFFFF" class="pt11"><%="打印时间："+ ST_Trandate%></td>
	  </tr>
	  <tr>
		<td height="30" width="520" colspan=2 bgcolor="#FFFFFF" class="pt11"><%="营业点名称："+ST_Sitename%></td>
	  </tr>
 </table>
 <br>

<%
   SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
	SplitDisplay_Tmp1.setHashtable(ST_ArrayHead);
	Vector_temp = new Vector();
   Vector_temp.add("品类码");
   Vector_temp.add("商品名称");
   Vector_temp.add("单位");
//   Vector_temp.add("数量");
   Vector_temp.add("实际数量");
   Vector_temp.add("备注");


   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
//   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");

   Vector Vector_Position=new Vector();
   SplitDisplay_Tmp1.setInputButton(Vector_Position);

   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
   SplitDisplay_Tmp1.setRowPerPage(500);
   SplitDisplay_Tmp1.setShowButton(-1);
   SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
   //以上display的显示做准备
   
   SplitDisplay_Tmp1.Display();
%>

<br>
<table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
	<tr>
	   <td  align="center">
			<input type="button" name="b_print" value="打印(Alt+P)"  class="pt11" OnFocus=clickbutton(this) OnClick="print()">
	        <input type="button" name="b_back" value="返回(Alt+R)"  class="pt11" OnFocus=clickbutton(this) OnClick=href("index.jsp")>
 		</td>
	</tr>
</table>

		<input type='hidden' name='Hidden_Check' value=''>
		<input type='hidden' name='Hidden_Button' value=''>
		<input type='hidden' name='Hidden_Select_Name' value=''>

</form>
</body></html>


<%	
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>