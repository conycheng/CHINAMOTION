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
	String ST_choosepl;

  String ST_Model = new String("");
  String ST_SALE_PLAN_SN = new String("");
	if ("POST".equals(request.getMethod())){	
		if (St_ReviewPage.equals("02040113.jsp")) {
		    ST_Model = (String)request.getParameter("Hidden_Model");   //品类编码
		}
	}
	if (ST_Model==null) { ST_Model = ""; }
	session.setAttribute("lwf_maduan", ST_Model);
	//session.setAttribute("lwf_choosepl",ST_Model);		
	//System.out.println("0204011301.jsp--------------*" + ST_Model + "*");
	//System.out.println("Hidden_Model");
%>		

<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
 											"sale_plan_sn"	,
											"code1",
											"code2",
											"code3",
											"code4",
											"code5",
											"code6",
											"code7"
									    };
	String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"pl_id",    	               //品类ID
											"pl_desc",		           //品类描述
											"pl_price"		           //价格 
											};

	String ST_StrServlet			 = new String("cms/Cg_0204011301");//远程SERVLET名称
	tring ST_StrServerDTDName = new String("cms/dtd/in_cg0204011301_01.dtd");//上传数据的远程DTD文件名
	String ST_TmpValue;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
   Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
	String[] ST_OneArrTmp=new String[1];
	String[][] ST_TmpArray1=new String[1][1];
%>

<%
	//以下代码请大家照抄
	//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	//XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("02040113.jsp")) {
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
	   // String  ST_QueryName=request.getParameter("QUERY_NAME");
	   String  ST_QueryName= "品类选择";
	  //System.out.println("ST_QueryName"+ST_QueryName);
	  charType charType_charType1=new charType();
	  ST_QueryName=charType_charType1.GBToUnicode(ST_QueryName);
	  //String  ST_QueryCon=request.getParameter("QUERY_CONDITION");  
	  String  ST_QueryCon="=";
	  //String  ST_QueryValue=request.getParameter("QUERY_VALUE");
	  String  ST_QueryValue=ST_Model;
	
		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		int i_CountsTmps1=0;
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_CountsTmps1++],(String)request.getParameter("Hidden_Sale_Plan_Sn"));
		ST_SALE_PLAN_SN = (String)request.getParameter("Hidden_Sale_Plan_Sn");
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_CountsTmps1++],(String)request.getParameter("maduan0"));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_CountsTmps1++],(String)request.getParameter("maduan1"));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_CountsTmps1++],(String)request.getParameter("maduan2"));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_CountsTmps1++],(String)request.getParameter("maduan3"));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_CountsTmps1++],(String)request.getParameter("maduan4"));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_CountsTmps1++],(String)request.getParameter("maduan5"));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_CountsTmps1++],(String)request.getParameter("maduan6"));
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
		window.location.href="02040113.jsp";	
	</script>
<%
		return;
		}
	}
%>

<html>
<head>
<title>店面查询结果</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css"></head>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="../../../zth3.js"></script>
<script language="javascript" src="../../../CheckAll.js"></script>

<%
	AprilDisplay AprilDisplay_02040113 = new AprilDisplay();
	AprilDisplay_02040113.Show_fNextPrevBackHref(response, out);
	AprilDisplay_02040113.Show_fChkNextStep(response, out);
	AprilDisplay_02040113.Show_fCheckAllValid(response, out);
%>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">
<form name="form1" method="post" action="">
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF">品
       类 选 择 查 询 结 果</font></b></font> <font color="#0000FF"><b>表</b></font> <br>
        <font color="#0000FF"><span class="pt9"> </span></font><br>
<%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
	if (St_ReviewPage.equals("02040113.jsp")){
		//Hashtable_Tmp1=ClientTranslate_Translate.getAllColStringHash();//列
	   //SplitDisplay_Tmp1.setHashtable(Hashtable_Tmp1,false);//fasle---列，true---行
		//Hashtable_Tmp1=ClientTranslate_Translate.getElementRowColString("servlettrade");	//行
	   //SplitDisplay_Tmp1.setHashtable(Hashtable_Tmp1);
	   //String[][] ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
	   ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
/*	   String[][] ST_TmpArray2=new String[ST_TmpArray1.length][ST_TmpArray1[0].length+1];
	   for (int i=0;i<ST_TmpArray1.length;i++){
	   		int j=0;
	   		for (j=0;j<ST_TmpArray1[i].length;j++)  ST_TmpArray2[i][j]=ST_TmpArray1[i][j];
	   		ST_TmpArray2[i][j]="";
	   	}
*/
	   SplitDisplay_Tmp1.setHashtable(ST_TmpArray1);
 	}
 	 
   Vector Vector_temp = new Vector();
   Vector_temp.add("品类ID");
   Vector_temp.add("品类描述");
	 Vector_temp.add("价格");
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);

	 Vector_temp = new Vector();
	 Vector_temp.add(new Integer(2));
	 SplitDisplay_Tmp1.setInputButton(Vector_temp);
	
		//onlynum----非空的数字
		//num--------可为空的数字
		//notnull----不能为空
		//date-------日期格式且不能为空
		//email------eMail格式且不能为空
		//datecannull-可以为空日期格式
		//emailcannull------可以为的eMail格式	
		Vector_temp = new Vector();
		Vector_temp.add("");
		Vector_temp.add("");
		Vector_temp.add("num");
   SplitDisplay_Tmp1.setJustfyInput(Vector_temp);   
	
   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");
	 Vector_LinkFileName.add("");
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面 
   
   //以下display的显示做准备
   SplitDisplay_Tmp1.setShowButton(-1);
   SplitDisplay_Tmp1.setRowPerPage(9999999);
   SplitDisplay_Tmp1.setDeletePage("010102_bridge.jsp");
   SplitDisplay_Tmp1.setAddPage("0102.jsp");
   SplitDisplay_Tmp1.setUpdatePage("0102.jsp");
   SplitDisplay_Tmp1.setReturnPage("02040113.jsp");
   SplitDisplay_Tmp1.setScrollPage("010102.jsp");
   //SplitDisplay_Tmp1.setShowCheckButton(false);
   //SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
   //以上display的显示做准备
   
   SplitDisplay_Tmp1.Display();
%>        
        <br>
        <font color="#0000FF"><span class="pt9">
<!--        
        <input type="checkbox" name="chkall" value="checkbox" Onclick="CheckAll(this.form)"> 全选</span></font><br>
//-->               
        <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" Onclick=fCheckAllValid("0204011301_bridge.jsp")  class="pt11">
        <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" onClick=back("02040113.jsp") class="pt11">
  		<input type="hidden" name="Hidden_Check" value="">
  		<input type="hidden" name="Hidden_Button" value="">    
  		<input type="hidden" name="Hidden_Sale_Plan_Sn" value="<%=ST_SALE_PLAN_SN%>">    
      </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>
<%
if (St_ReviewPage.equals("02040113.jsp")) {
	ST_choosepl=(String)request.getParameter("choosepl");	
	StringSplit StringSplit_Tmp1=new StringSplit(ST_choosepl,"||");
	ST_OneArrTmp=StringSplit_Tmp1.toArray();
	String[] ST_ResultOneArray=new String[ST_OneArrTmp.length];
	int i_Count=0;
	for (int i=0;i<ST_TmpArray1.length;i++){
		ST_choosepl=ST_TmpArray1[i][0];
		for (int j=0;j<ST_OneArrTmp.length;j++)
			if (ST_choosepl.equals(ST_OneArrTmp[j])) {
				ST_ResultOneArray[i_Count++]=Integer.toString(i);
				break;
				}
		}
	if (i_Count>0){
		ST_choosepl="||";
		ST_TmpValue="";
		for (int i=0;i<i_Count;i++) ST_TmpValue+=ST_ResultOneArray[i]+ST_choosepl;
		if (ST_TmpValue.length()>ST_choosepl.length()) ST_TmpValue=ST_TmpValue.substring(0,ST_TmpValue.length()-ST_choosepl.length());
%>
<script language="javascript">
	var strArrayValue1="<%=ST_TmpValue%>";
	var splitParaters="||";
	var strValue1=strArrayValue1.split(splitParaters);
	var len1;
	var values;
  for (var i=0;i<strValue1.length;i++){
		var element=eval("form1.check"+strValue1[i]);
		if (element!=null) element.checked=true;
		}
</script>
<%		
	}
}	
%>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>

