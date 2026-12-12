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
%>	

<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"model_code",
											"stor_id"
									    };

				
	String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"basic_unitprice",						//基本价格
											"account_unitprice",					//结算价格	
											"start_time",									//开始时间	
											"end_time"										//结束时间
											};   

	String ST_StrServlet			 = new String("cms/Cg_002_070102");//远程SERVLET名称
	tring ST_StrServerDTDName = new String("cms/dtd/in_cg002_070102.dtd");//上传数据的远程DTD文件名
	//String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
   Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
  SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
  String  ST_QueryName = "MBLTCL001BK2000";
  String  ST_QueryCon = "0";
	Vector 	V_Values = new Vector();
	%>

<%
	//以下代码请大家照抄
	//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	//XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("070101.jsp")) {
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

		String ST_Selected = (String)request.getParameter("Hidden_Check");
		Hashtable Hahstable_Save = 	(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
		Hahstable_Save = Translation.Hashtable_ColToRow(Hahstable_Save);
	  V_Values = (Vector)Hahstable_Save.get(new Integer(ST_Selected));
	  ST_QueryName = (String)V_Values.elementAt(0);
	  charType charType_charType1=new charType();
	  ST_QueryName=charType_charType1.GBToUnicode(ST_QueryName);
		ST_QueryCon = (String)V_Values.elementAt(2);
		
		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_QueryName);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_QueryCon);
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
		alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
		document.location="070101.jsp";
	</script>
<%
    return;
		}
	}
%>

<html>
<head>
<title>历史价格查询结果</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css"></head>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="../../../zth3.js"></script>
<script language="javascript" src="../../../CheckAll.js"></script>

<%
	AprilDisplay AprilDisplay_040101 = new AprilDisplay();
	AprilDisplay_040101.Show_fNextPrevBackHref(response, out);
	AprilDisplay_040101.Show_fsCheckAllValid(response, out);
	AprilDisplay_040101.Show_Turnto(response, out);
%>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">
<form name="form1" method="post" action="">
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF"> 历 史 价 格 查 询 结 果 表</font></b></font> <font color="#0000FF"><b></b></font> <br>
        <font color="#0000FF"><span class="pt9"> </span></font><br>

<table width="520"  border="0" cellspacing="1" cellpadding="1" bgcolor="#000099" align="center">

<%
int i_Pos1 = 0;
%>
<tr height="30" >
<td class="pt11"  bgcolor="#FFFFFF"   >品类编号:<%=(String)V_Values.elementAt(i_Pos1++)%></td> 
<td class="pt11"  bgcolor="#FFFFFF"   >品类描述:<%=(String)V_Values.elementAt(i_Pos1++)%></td> 
</tr>
<tr height="30" >
<td class="pt11"  bgcolor="#FFFFFF"   >营业点仓库编号:<%=(String)V_Values.elementAt(i_Pos1++)%></td> 
<td class="pt11"  bgcolor="#FFFFFF"   >当前基本价格:<%=(String)V_Values.elementAt(i_Pos1++)%></td> 
</tr>
<tr height="30" >
<td class="pt11"  bgcolor="#FFFFFF"   >当前结算价格:<%=(String)V_Values.elementAt(i_Pos1++)%></td> 

<td class="pt11"  bgcolor="#FFFFFF"   >是否是新记录:
<%
String ST_ValueNewRec = ((String)V_Values.elementAt(i_Pos1++)).toLowerCase();
if(ST_ValueNewRec.equals("false")) ST_ValueNewRec = "否";
	else ST_ValueNewRec = "是";
out.println(ST_ValueNewRec);
%>
</td>
</tr>

</table>
<br>


<%
	if (St_ReviewPage.equals("070101.jsp")){
		String[][] ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
	   SplitDisplay_Tmp1.setHashtable(ST_TmpArray1);
 	}
   Vector Vector_temp = new Vector();
   Vector_temp.add("基本价格");
   Vector_temp.add("结算价格");
   Vector_temp.add("开始时间");
   Vector_temp.add("结束时间");
	 
	 Vector V_Input=new Vector();
	 SplitDisplay_Tmp1.setInputButton(V_Input);
	
	 
   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面 

   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setShowButton(-1);
   SplitDisplay_Tmp1.setRowPerPage(9999999);
   SplitDisplay_Tmp1.setDeletePage("010102_bridge.jsp");
   SplitDisplay_Tmp1.setAddPage("0102.jsp");
   SplitDisplay_Tmp1.setUpdatePage("0102.jsp");
   SplitDisplay_Tmp1.setReturnPage("0101.jsp");
   SplitDisplay_Tmp1.setScrollPage("010102.jsp");
   SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
   //以上display的显示做准备
   
   SplitDisplay_Tmp1.Display();
%>        
        <br>
        <font color="#0000FF"><span class="pt9">
        <br>
        <br>
       <input type="button" onfocus=clickbutton(this) name="b_exit" value="退出(F12)" onClick=back("0200.jsp") class="pt11">
  		<input type="hidden" name="Hidden_Check" value="">
  		<input type="hidden" name="Hidden_Button" value="">        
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
