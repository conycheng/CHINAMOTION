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
	
	if ("POST".equals(request.getMethod())){	
		if (St_ReviewPage.equals("060150.jsp")) {
      		String ST_SALE_PLAN_SN=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_SN"));                 //计划编号
      		String ST_SALE_PLAN_NAME=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_NAME"));         //计划名称
          String ST_ALL_DIAN_MIAN=(String)charType.UnicodeToGB(request.getParameter("ALL_DIAN_MIAN"));               //所有店面
          String ST_choosedm=(String)charType.UnicodeToGB(request.getParameter("choosedm"));         								//店面选择
          String ST_ALL_PIN_LEI=(String)charType.UnicodeToGB(request.getParameter("ALL_PIN_LEI"));         //所有品类
          String ST_choosepl=(String)charType.UnicodeToGB(request.getParameter("choosepl"));         //品类选择
          String ST_ALL_ROLE=(String)charType.UnicodeToGB(request.getParameter("ALL_ROLE"));         //所有角色
          String ST_choosejs=(String)charType.UnicodeToGB(request.getParameter("choosejs"));         //角色选择
          String ST_SALE_PLAN_UNITPRICE=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_UNITPRICE"));         //售价
          String ST_SALE_PLAN_START_DATE=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_START_DATE"));         //开始时间
          String ST_SALE_PLAN_LOW_PRICE=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_LOW_PRICE"));         //最低下限
          String ST_SALE_PLAN_END_DATE=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_END_DATE"));         //结束时间
          String ST_SALE_PLAN_HIGH_PRICE=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_HIGH_PRICE"));         //最高上限
          String ST_SALE_PLAN_DESC=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_DESC"));         //备注      
          String ST_JIE_SUAN_JIA=(String)charType.UnicodeToGB(request.getParameter("JIE_SUAN_JIA"));         //结算价
          String ST_SALE_PLAN_DISCOUNT_MONEY=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_DISCOUNT_MONEY"));         //折扣
          String ST_SALE_PLAN_DISCOUNT_RATE=(String)charType.UnicodeToGB(request.getParameter("SALE_PLAN_DISCOUNT_RATE"));         //折扣率
          String ST_ZUI_DI_ZHE_KOU=(String)charType.UnicodeToGB(request.getParameter("ZUI_DI_ZHE_KOU"));         //最高折扣
      
					if (ST_SALE_PLAN_SN==null ) {                ST_SALE_PLAN_SN=new String(""); } 
					if (ST_SALE_PLAN_NAME==null ) {              ST_SALE_PLAN_NAME=new String(""); }
					if (ST_ALL_DIAN_MIAN==null ) {               ST_ALL_DIAN_MIAN=new String(""); }
					if (ST_choosedm==null ) {                    ST_choosedm=new String(""); }
					if (ST_ALL_PIN_LEI==null ) {                 ST_ALL_PIN_LEI=new String(""); }
					if (ST_choosepl==null ) {                    ST_choosepl=new String(""); }
					if (ST_ALL_ROLE==null ) {                    ST_ALL_ROLE=new String(""); }
					if (ST_choosejs==null ) {                    ST_choosejs=new String(""); }
					if (ST_SALE_PLAN_UNITPRICE==null ) {         ST_SALE_PLAN_UNITPRICE=new String(""); }
					if (ST_SALE_PLAN_START_DATE==null ) {        ST_SALE_PLAN_START_DATE=new String(""); }
					if (ST_SALE_PLAN_LOW_PRICE==null ) {         ST_SALE_PLAN_LOW_PRICE=new String(""); }
					if (ST_SALE_PLAN_END_DATE==null ) {          ST_SALE_PLAN_END_DATE=new String(""); }
					if (ST_SALE_PLAN_HIGH_PRICE==null ) {        ST_SALE_PLAN_HIGH_PRICE=new String(""); }
					if (ST_SALE_PLAN_DESC==null ) {              ST_SALE_PLAN_DESC=new String(""); }
					if (ST_JIE_SUAN_JIA==null ) {                ST_JIE_SUAN_JIA=new String(""); }
					if (ST_SALE_PLAN_DISCOUNT_MONEY==null ) {    ST_SALE_PLAN_DISCOUNT_MONEY=new String(""); }
					if (ST_SALE_PLAN_DISCOUNT_RATE==null ) {     ST_SALE_PLAN_DISCOUNT_RATE=new String(""); }
					if (ST_ZUI_DI_ZHE_KOU==null ) {              ST_ZUI_DI_ZHE_KOU=new String(""); }      
      
      		Vector Vector_temp=new Vector();
      		Vector_temp.add((String)ST_SALE_PLAN_SN);
      		Vector_temp.add((String)ST_SALE_PLAN_NAME);
      		Vector_temp.add((String)ST_ALL_DIAN_MIAN);
      		Vector_temp.add((String)ST_choosedm);
      		Vector_temp.add((String)ST_ALL_PIN_LEI);
      		Vector_temp.add((String)ST_choosepl);
      		Vector_temp.add((String)ST_ALL_ROLE);
      		Vector_temp.add((String)ST_choosejs);
      		Vector_temp.add((String)ST_SALE_PLAN_UNITPRICE);
      		Vector_temp.add((String)ST_SALE_PLAN_START_DATE);
      		Vector_temp.add((String)ST_SALE_PLAN_LOW_PRICE);
      		Vector_temp.add((String)ST_SALE_PLAN_END_DATE);
      		Vector_temp.add((String)ST_SALE_PLAN_HIGH_PRICE);
      		Vector_temp.add((String)ST_SALE_PLAN_DESC);
      		Vector_temp.add((String)ST_JIE_SUAN_JIA);
      		Vector_temp.add((String)ST_SALE_PLAN_DISCOUNT_MONEY);
      		Vector_temp.add((String)ST_SALE_PLAN_DISCOUNT_RATE);
      		Vector_temp.add((String)ST_ZUI_DI_ZHE_KOU);
      
      		session.setAttribute("overall",Vector_temp);		
		}
	}
%>		

<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
									    };
	String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"dm_id",    	               //店面ID
											"dm_desc"		           //店面描述
											};

	String ST_StrServlet			 = new String("cms/Cg_020112");//远程SERVLET名称
	tring ST_StrServerDTDName = new String("cms/dtd/in_cg020112_01.dtd");//上传数据的远程DTD文件名
	//String St_ReviewPage;
	String ST_TmpValue;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
   Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
	String[] ST_OneArrTmp=new String[1];
 	//String ST_QueryName= "";
 	String  ST_choosedm = "";
	String[][] ST_TmpArray1=new String[1][1];	
%>

<%
	//以下代码请大家照抄
	//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	//XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("060150.jsp")) {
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
	   String  ST_QueryName= "店面选择";
	  // ST_QueryName= "店面选择";
	  //System.out.println("ST_QueryName"+ST_QueryName);
	  charType charType_charType1=new charType();
	  ST_QueryName=charType_charType1.GBToUnicode(ST_QueryName);
	  //String  ST_QueryCon=request.getParameter("QUERY_CONDITION");  
	  String  ST_QueryCon="=";
	  //String  ST_QueryValue=request.getParameter("QUERY_VALUE");
	  String  ST_QueryValue="ALL";
	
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
		alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
		document.location="060150.jsp";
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
<%
	AprilDisplay AprilDisplay_020112 = new AprilDisplay();
	AprilDisplay_020112.Show_fNextPrevBackHref(response, out);
	AprilDisplay_020112.Show_fChkNextStep(response, out);
%>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">
<form name="form1" method="post" action="">
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF">店  
        面 查 询 结 果</font></b></font> <font color="#0000FF"><b>表</b></font> <br>
        <font color="#0000FF"><span class="pt9"> </span></font><br>
<%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
	if (St_ReviewPage.equals("060150.jsp")){
		//Hashtable_Tmp1=ClientTranslate_Translate.getAllColStringHash();//列
	   //SplitDisplay_Tmp1.setHashtable(Hashtable_Tmp1,false);//fasle---列，true---行
		//Hashtable_Tmp1=ClientTranslate_Translate.getElementRowColString("servlettrade");	//行
	   //SplitDisplay_Tmp1.setHashtable(Hashtable_Tmp1);
	   //String[][] ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
	   ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
	   SplitDisplay_Tmp1.setHashtable(ST_TmpArray1);
 	}
 	 
   Vector Vector_temp = new Vector();
   Vector_temp.add("店面ID");
   Vector_temp.add("店面描述");
	
   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");

   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面 
   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setShowButton(-1);
   SplitDisplay_Tmp1.setRowPerPage(9999999);
   SplitDisplay_Tmp1.setDeletePage("010102_bridge.jsp");
   SplitDisplay_Tmp1.setAddPage("0102.jsp");
   SplitDisplay_Tmp1.setUpdatePage("0102.jsp");
   SplitDisplay_Tmp1.setReturnPage("060150.jsp");
   SplitDisplay_Tmp1.setScrollPage("010102.jsp");
   //SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
   //以上display的显示做准备
   
   SplitDisplay_Tmp1.Display();
%>        
        <br>
        <font color="#0000FF"><span class="pt9">
<!--        
        <input type="checkbox" name="chkall" value="checkbox" Onclick="CheckAll(this.form)"> 全选</span></font><br>
//-->               
        <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" Onclick=fChkNextStep("06015012_bridge.jsp")  class="pt11">
        <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" onClick=back("060150.jsp") class="pt11">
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
if (St_ReviewPage.equals("060150.jsp")) {
	ST_choosedm=(String)request.getParameter("choosedm");	
	StringSplit StringSplit_Tmp1=new StringSplit(ST_choosedm,"||");
	ST_OneArrTmp=StringSplit_Tmp1.toArray();
	String[] ST_ResultOneArray=new String[ST_OneArrTmp.length];
	int i_Count=0;
	for (int i=0;i<ST_TmpArray1.length;i++){
		ST_choosedm=ST_TmpArray1[i][0];
		for (int j=0;j<ST_OneArrTmp.length;j++)
			if (ST_choosedm.equals(ST_OneArrTmp[j])) {
				ST_ResultOneArray[i_Count++]=Integer.toString(i);
				break;
				}
		}
	if (i_Count>0){
		ST_choosedm="||";
		ST_TmpValue="";
		for (int i=0;i<i_Count;i++) ST_TmpValue+=ST_ResultOneArray[i]+ST_choosedm;
		if (ST_TmpValue.length()>ST_choosedm.length()) ST_TmpValue=ST_TmpValue.substring(0,ST_TmpValue.length()-ST_choosedm.length());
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
