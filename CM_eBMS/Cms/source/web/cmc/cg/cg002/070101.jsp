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
 											"query_name",	
											"query_condition",
											"query_value",
											"code_one",
											"code_two",
											"code_three",
											"code_four",
											"code_five",
											"code_six",
											"code_seven",
											"all_dianmian",
											"choosedm"
									    };

	/*									    
	String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"sale_plan_sn",    	              //销售计划编号
											"saleplan_goods_sn",				//商品序列号
											"model_code",		                 //品类编号
											"code_unit_price",					//显示单价
											"stor_id",									//营业点仓库编号
											"basic_unitprice",						//基本价格
											"account_unitprice"					//结算价格
											};
   */											
	String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"model_code",		                 //品类编号
											"model_code_name",		           //品类描述
											"stor_id",									//营业点仓库编号
											"basic_unitprice",						//基本价格
											"account_unitprice",					//结算价格	
											"isnew"													//是否是新的
											};   

	String ST_StrServlet			 = new String("cms/Cg_002_040101");//远程SERVLET名称
	tring ST_StrServerDTDName = new String("cms/dtd/in_cg002_040101.dtd");//上传数据的远程DTD文件名
	//String St_ReviewPage;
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
	//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	//XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("0701.jsp")) {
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
	  //String  ST_QueryName=request.getParameter("QUERY_NAME");
	  String  ST_QueryName="";
	  //System.out.println("ST_QueryName"+ST_QueryName);
	  charType charType_charType1=new charType();
	  ST_QueryName=charType_charType1.GBToUnicode(ST_QueryName);
	  //String  ST_QueryCon=request.getParameter("QUERY_CONDITION");  
	  String  ST_QueryCon="";
	  //String  ST_QueryValue=request.getParameter("QUERY_VALUE");
	  String  ST_QueryValue="";
	  
  		 String ST_maduan0=(String)request.getParameter("maduan0");  //码段1
		   String ST_maduan1=(String)request.getParameter("maduan1");  //码段2
		   String ST_maduan2=(String)request.getParameter("maduan2");  //码段3
		   String ST_maduan3=(String)request.getParameter("maduan3");  //码段4
		   String ST_maduan4=(String)request.getParameter("maduan4");  //码段5
		   String ST_maduan5=(String)request.getParameter("maduan5");  //码段6
		   String ST_maduan6=(String)request.getParameter("maduan6");  //码段7
		   String ST_ALL_DIAN_MIAN=(String)request.getParameter("ALL_DIAN_MIAN");               //所有店面
		   String ST_choosedm=(String)request.getParameter("choosedm");         								//店面选择
		   
		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_QueryName);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_QueryCon);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_QueryValue);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[3],ST_maduan0);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[4],ST_maduan1);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[5],ST_maduan2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[6],ST_maduan3);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[7],ST_maduan4);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[8],ST_maduan5);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[9],ST_maduan6);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[10],ST_ALL_DIAN_MIAN);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[11],ST_choosedm);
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
		document.location="0701.jsp";
	</script>
<%
    return;
		}
	}
%>

<html>
<head>
<title>销售价格查询结果</title>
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
<%
 	if (St_ReviewPage.equals("070101_bridge.jsp")) {
 		Hashtable Hashtable_save=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
 		if (Hashtable_save==null) {
%>
<form name="form1" method="post">
</form>
<script language="javascript">
  alert("售价维护更新完毕!");
	turnto("0701.jsp");
</script>
<% 			
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
	return; 			
 	}	
 		Vector  Vector_save=new Vector();
		Vector_save=(Vector)Hashtable_save.get(new Integer(0)); 		
		if (Vector_save==null) {	Vector_save=new Vector(); }
 	  if (Vector_save.size()==0) {
%>
<form name="form1" method="post">
</form>
<script language="javascript">
  alert("售价记录更新完毕");
	turnto("0701.jsp");
</script>
<% 			
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
	return; 			
 		}	
} 	  	
%>
<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">
<form name="form1" method="post" action="">
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF"> 销 售 价 格 查 询 结 果 表</font></b></font> <font color="#0000FF"><b></b></font> <br>
        <font color="#0000FF"><span class="pt9"> </span></font><br>
<%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
	if (St_ReviewPage.equals("0701.jsp")){
		//Hashtable_Tmp1=ClientTranslate_Translate.getAllColStringHash();//列
	   //SplitDisplay_Tmp1.setHashtable(Hashtable_Tmp1,false);//fasle---列，true---行
		//Hashtable_Tmp1=ClientTranslate_Translate.getElementRowColString("servlettrade");	//行
	   //SplitDisplay_Tmp1.setHashtable(Hashtable_Tmp1);
		String[][] ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
	   SplitDisplay_Tmp1.setHashtable(ST_TmpArray1);
 	}
   Vector Vector_temp = new Vector();
   //Vector_temp.add("销售计划编号");
   //Vector_temp.add("商品序列号");
   Vector_temp.add("品类编号");
   //2001.5.20
   Vector_temp.add("品类描述");
   //Vector_temp.add("显示单价");
   Vector_temp.add("营业点仓库编号");
   Vector_temp.add("基本价格");
   Vector_temp.add("结算价格");
   Vector_temp.add("新记录否");
	 
	 Vector V_Input=new Vector();
	 //V_Input.add(new Integer(3));
	 //V_Input.add(new Integer(4)); 
	 SplitDisplay_Tmp1.setInputButton(V_Input);
	
	//onlynum----非空的数字
	//num--------可为空的数字
	//notnull----不能为空
	//date-------日期格式且不能为空
	//email------eMail格式且不能为空
	//datecannull-可以为空日期格式
	//emailcannull------可以为的eMail格式		 
	 
	 //Vector Vector_Jusfy=new Vector();
	 //Vector_Jusfy.add("");
	 //Vector_Jusfy.add("");
	 //Vector_Jusfy.add("");
	 //Vector_Jusfy.add("num");
	 //Vector_Jusfy.add("num");
	 //SplitDisplay_Tmp1.setJustfyInput(Vector_Jusfy);
	 
   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   //Vector_LinkFileName.add("");
   //Vector_LinkFileName.add("");   
   //Vector_LinkFileName.add("");  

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
   //SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
   //以上display的显示做准备
   
   SplitDisplay_Tmp1.Display();
%>        
        <br>
        <font color="#0000FF"><span class="pt9">
<!--        
        <input type="checkbox" name="chkall" value="checkbox" Onclick="CheckAll(this.form)"> 全选</span></font><br>
//-->               
        <input type="hidden" name="b_update" value="修改(Alt+E)" Onclick=press_update("070102.jsp")  class="pt11">
        <input type="hidden" onfocus=clickbutton(this) name="b_print" value="打印(Alt+P)" onClick="print()"  class="pt11">
        <br>
        <br>
				<input type="button" onfocus=clickbutton(this) name="b_submit" value="继续查询(F2)" onClick = CheckAllValid111("070102.jsp") class="pt11">
       <input type="button" onfocus=clickbutton(this) name="b_exit" value="退出(F12)" onClick=back("0200.jsp") class="pt11">
       <input type="hidden" name="b_delete" value="删除(F8)" Onclick=press_delete("070101_bridge.jsp")  class="pt11">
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
	<script language="javascript">
	function CheckAllValid111(a){
		var v1 = form1.Hidden_Check.value;
		var v2 = v1.split("||");
		if (v2.length > 2)	alert("只能选择一个进行查询！");
		else{
			if (v2.length>1){
				form1.Hidden_Check.value = v2[0];
			  submitform(a);
			  }
		 	else
		 		alert("请选择一个进行查询！");
		 	}
		}
	</script>
