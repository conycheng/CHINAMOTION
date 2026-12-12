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
String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
									    };

String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"RETURN_SN",//退厂单号
											"ddh",//定单号
											"tcsj",//退厂时间
											"zdr",//制单人
											"gys",//供应商
											"bz"//备注 
											};
	Vector Vector_temp;
  SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
  SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
  String[][] ST_ArrayHead=new String[1][1];
  String ST_DtdElementName="servlettrade";
  String ST_StrServlet			 = new String("Ck_010202");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_ck010202_01.dtd");//上传数据的远程DTD文件名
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
	//以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("0201.jsp")) {
		//添加一条记录到HASH表	
		Vector_Tmp1 = new Vector();
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
		Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
		//以上代码请大家照抄
	  String  ST_QueryName=request.getParameter("QUERY_NAME");
	  //System.out.println("ST_QueryName"+ST_QueryName);
	  charType charType_charType1=new charType();
	  ST_QueryName=charType_charType1.GBToUnicode(ST_QueryName);
	  String  ST_QueryCon=request.getParameter("QUERY_CONDITION");  
	  String  ST_QueryValue=request.getParameter("QUERY_VALUE");
	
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
		alert("<%=charType.UnicodeToGB(ClientTranslate_Translate.getErrorMsg())%>");
		document.location="0201.jsp";
	</script>
<%
		return;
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


<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" >
<form name="form1" method="post" action="" >
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF">入库单查询打印</font></b></font> 
        <br>
        <br>

  <%
      if (St_ReviewPage.equals("0201.jsp")){
			ST_DtdElementName="servlettrade";
			ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
			
			///////////////
			// 加入状态
			///////////////
			String[][] ST_ArrayHead2=new String[ST_ArrayHead.length][ST_ArrayHead[0].length+1];
			for (int i007=0; i007<ST_ArrayHead.length; i007++) {
				for (int j007=0; j007<ST_ArrayHead[i007].length; j007++) {
					ST_ArrayHead2[i007][j007]=ST_ArrayHead[i007][j007];
				}
				ST_ArrayHead2[i007][ST_ArrayHead[0].length]="正常";
			}
			ST_ArrayHead=ST_ArrayHead2;
			
			SplitDisplay_Tmp1.setHashtable(ST_ArrayHead);

		Vector_temp = new Vector();
		Vector_temp.add("入库单号");
		Vector_temp.add("仓库名称");
		Vector_temp.add("入库时间");
		Vector_temp.add("制单人");
		Vector_temp.add("采购单号");		
		Vector_temp.add("供应商");		
		Vector_temp.add("状态");

   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   
//以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);
   SplitDisplay_Tmp1.setRowPerPage(100);
   SplitDisplay_Tmp1.setShowButton(-1);

   //以上display的显示做准备
   SplitDisplay_Tmp1.Display();
	        }
        %>
        <input type='hidden' name='Hidden_Check' value=''>
        	</td>
          </tr>
        </table>
        <p align="center" >
          <input type="button"  onfocus=clickbutton(this)   name="b_print" value="选择打印(Alt+P)"  onclick='submitform2("0202submit.jsp")' class="pt11">
          <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onclick=parenthref("indexout.jsp")   class="pt11">          
        </p>
        </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>


