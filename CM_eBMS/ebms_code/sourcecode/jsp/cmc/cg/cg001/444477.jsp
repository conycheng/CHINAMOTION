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
				java.lang.String,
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
											"pl_desc"		           //品类描述
											};

	String ST_StrServlet			 = new String("Cg_02011301");//远程SERVLET名称
	String ST_StrServerDTDName = new String("dtd/in_cg02011301_01.dtd");//上传数据的远程DTD文件名
	int i_ErrorNo=-1;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
	String[] ST_OneArrTmp=new String[1];
	String[][] ST_TmpArray1=new String[1][1];
%>
<%
if ("POST".equals(request.getMethod())){
   if (St_ReviewPage.equals("4444.jsp")){
   		String ST_man=(String)charType.UnicodeToGB(request.getParameter("textfield0"));         //制单人
      String ST_stoc_no=(String)charType.UnicodeToGB(request.getParameter("textfield1"));         //单号
      String ST_stor_id=(String)charType.UnicodeToGB(request.getParameter("textfield2"));        //到货仓库
      String ST_supply_id=(String)charType.UnicodeToGB(request.getParameter("textfield3"));            //供货商
      String ST_stoc_date=(String)charType.UnicodeToGB(request.getParameter("textfield4"));       //到货日期
      String ST_contract_id=(String)charType.UnicodeToGB(request.getParameter("textfield5"));     //合同号
      String ST_stoc_goods_num=(String)charType.UnicodeToGB(request.getParameter("textfield7"));     //采购总量
      String ST_stoc_goods_amount=(String)charType.UnicodeToGB(request.getParameter("textfield8"));            //采购总金额
      String ST_mark=(String)charType.UnicodeToGB(request.getParameter("textfield6"));            //其他说明      
      
      if (ST_man==null) {  ST_man=new String(""); }
			if (ST_stoc_no==null) { ST_stoc_no=new String("");  }
			if (ST_stor_id==null) { ST_stor_id=new String("");  }
			if (ST_supply_id==null) { ST_supply_id=new String("");   }
			if (ST_stoc_date==null) { ST_stoc_date=new String("");   }
			if (ST_contract_id==null) { ST_contract_id=new String("");   }
			if (ST_stoc_goods_num==null) { ST_stoc_goods_num=new String(""); }
			if (ST_stoc_goods_amount==null) {  ST_stoc_goods_amount=new String("");  }
			if (ST_mark==null) { ST_mark=new String("");  }
      
      Vector Vector_temp=new Vector();
      Vector_temp.add((String)ST_man);
      Vector_temp.add((String)ST_stoc_no);
      Vector_temp.add((String)ST_stor_id);
      Vector_temp.add((String)ST_supply_id);
      Vector_temp.add((String)ST_stoc_date);
      Vector_temp.add((String)ST_contract_id);
      Vector_temp.add((String)ST_stoc_goods_num);
      Vector_temp.add((String)ST_stoc_goods_amount);
      Vector_temp.add((String)ST_mark);      
      
      session.setAttribute("overall",Vector_temp);
   }
}
%>

<%
Vector Vector_overall=(Vector)session.getAttribute("overall");
int i=0;
int i_Head_Value_Length=9;
if (Vector_overall==null){
	Vector_overall=new Vector();
	for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");
}   
i=0;
%>

<html>
<head>
<title>采购明细单</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css">
</head>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../zth2.js"></script>
<script language="javascript">
var newWindow="";

function wait_newwin() {
	if(newWindow.isChecked11) {
		newWindow.form1.class_id.value = document.form1.class_id.value;
		newWindow.isChecked11 = false;
		newWindow.form1.submit();
		}
	if(!newWindow.isChecked) 
		setTimeout("wait_newwin()",50);
	 else {
		clearTimeout();
		newWindow.old_hand=this;
		}
}


function OpenSelectWin(szhref)
{
	if (document.form1.class_id.value != "") {
      if (document.form1.class_id.value.length > 15) {
      		alert ("请确认输入的品类号编码是正确的");	   
      		return false;
      }
	}	
	
	var keyValue = window.event.keyCode;
	if (newWindow!="")
    if (!newWindow.closed) return;
	if (parseInt(keyValue)==13){
  	setTimeout("wait_newwin()",50);
		newWindow = window.open(szhref,"",
        "status=no,scrollbars=yes,edgeStyle=raised,borderSize=thin,resizeable=0,height=550,width=620,top=0,left=0,toolbar=no,menubar=no,minimize=0");
  	}
}

function fillspace() {
   var class_value;
   if (document.form1.class_id.value != "") {
      if (document.form1.class_id.value.length > 15) {
      		alert ("请确认输入的品类号编码是正确的");	   
      		return false;
      }
<%       
			for(int ii=0; ii<15; ii++) {
%>			
          class_value = document.form1.class_id.value; 
	        if (document.form1.class_id.value.length!= 15) {
	     					class_value += " ";  
	        }		
	        document.form1.class_id.value = class_value;
<%			
			}
%>			
   }
   return true;
}
</script>

<%
	AprilDisplay AprilDisplay_444477 = new AprilDisplay();
	AprilDisplay_444477.Showcg001_444477(response, out);
%>

<body bgcolor="#FFFFFF" text="#000000" onload=foc()><form name="form1" method="post" action="">
<p align="center"> <font color="#0000FF">采购明细单录入</font></p>
  <table width="520" border="0" cellspacing="1" cellpadding="1" class="pt9" align="center">
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">制单人: </td>
      <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
      <td align="left" width="13%">单号:</td>
      <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">到货仓库ID:</td>
      <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
      <td align="left" width="13%">供货商ID:</td>
      <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
    </tr>
    <tr bgcolor="#FFFFFF">
      <td align="left" width="16%">到货日期:</td>
      <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
      <td align="left" width="13%">合同号:</td>
      <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">采购总量:</td>
      <td align="left" width="34%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
      <td align="left" width="13%">总金额:</td>
      <td align="left" width="37%"><%=(String)Vector_overall.elementAt(i)%></td>
      <%i++;%>
    </tr>
    <tr bgcolor="#FFFFFF"> 
      <td align="left" width="16%">其他说明: </td>
      <td align="left" colspan="3"><%=(String)Vector_overall.elementAt(i)%></td>
    </tr>
  </table>

  <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" bgcolor="#003399" align="center">
    <tr> 
      <td>
        <table width="100%" border="0" cellspacing="1" cellpadding="1" class="pt9" align="center">
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">品类号: </td>
            <td align="left" width="34%">
              <input type="text" name="class_id" size="20" class="pt9" LANGUAGE=javascript onkeypress="OpenSelectWin('0101new00.jsp')">
            </td>
            <td align="left" width="15%">数量:</td>
            <td align="left" width="35%">
              <input type="text" name="quantity" size="20" class="pt9" onfocus="next(this)">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">单价:</td>
            <td align="left" width="34%">
              <input type="text" name="sin_price" size="20" class="pt9" onfocus="next(this)">
            </td>
            <td align="left" width="15%">价格保护:</td>
            <td align="left" width="35%">
              <input type="text" name="protect_price" size="20" class="pt9" onfocus="next(this)">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td align="left" width="16%">帐期:</td>
            <td align="left" width="34%">
              <input type="text" name="account_date" size="20" class="pt9" onfocus="next(this)">
            </td>
            <td align="left" width="15%">有效期:</td>
            <td align="left" width="35%">
              <input type="text" name="validdate" size="20" class="pt9" onfocus="next(this)">
            </td>
          </tr>
        </table>
      </td>
    </tr>
  </table>

  <p align="center"> 
    <input type="button" onfocus=clickbutton(this) name="b_add" value="增加(F7)" Onclick=press_add()>
  	<input type="button" onfocus=clickbutton(this) name="b_update" value="修改(Alt+E)" Onclick=press_update()>    
    <input type="button" onfocus=clickbutton(this) name="b_delete" value="删除(F8)" Onclick=press_delete()>
  <br>  
  <br>
    <input type="button" onfocus=clickbutton(this) name="b_next" value="下一步(F4)" onClick=fNextStep("4444777.jsp")>
    <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick=fPrevStep("4444.jsp")>
    <input type="hidden" name="Hidden_Check" value="">
    <input type="hidden" name="Hidden_Button" value="">
  </p>

<p>&nbsp;</p><table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" bgcolor="#003399" align="center">
  <tr> 
    <td>
        <table width="100%" border="0" cellspacing="1" cellpadding="1">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9" width="20">&nbsp;</td>
            <td class="pt9" width="70">品类号 </td>
            <td class="pt9" width="70">品类名称</td>
            <td class="pt9" width="70">数量</td>
            <td class="pt9" width="70">单价</td>
            <td class="pt9" width="70">价格保护</td>
            <td class="pt9" width="70">帐期</td>
            <td class="pt9" width="70">有效期</td>
        </tr>

<%
if (("POST".equals(request.getMethod())) && (St_ReviewPage.equals("4444.jsp"))){
   Hashtable Hashtable_new4=(Hashtable)session.getAttribute("Hashtable_save");
   if (Hashtable_new4!=null) {
   		Vector Vector_Tmp1=new Vector();
   		Integer Int_j=new Integer(0);
   		Vector_Tmp1=(Vector)Hashtable_new4.get((Integer)Int_j);
   		for (int j=0;j<Vector_Tmp1.size();j++){  
      		int count=0;
      		Integer IN_Count=new Integer(count);   
%>

        <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9"> 
              <input type="checkbox" name="check<%=j%>" value="<%=j%>" Onclick="check()">
          </td>
            <td class="pt9"><%=(String)((Vector)Hashtable_new4.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new4.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>          
            <td class="pt9"><%=(String)((Vector)Hashtable_new4.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new4.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new4.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new4.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new4.get(IN_Count)).elementAt(j)%> 
            </td>
        </tr>

<%
			}
   }
}   
%>
<%
if ("POST".equals(request.getMethod())){
   if (St_ReviewPage.equals("444477.jsp")){   
      Hashtable Hashtable_old=(Hashtable)session.getAttribute("Hashtable_save");
      Hashtable Hashtable_new=new Hashtable();
	
	    if (Hashtable_old==null) Hashtable_old=new Hashtable();
	       
      if ("add".equals(request.getParameter("Hidden_Button"))){     
            String ST_class_id = (String)charType.UnicodeToGB(request.getParameter("class_id"));              //品类号
            if (ST_class_id != null ) { ST_class_id = ST_class_id.trim();  }
            String ST_quantity = (String)charType.UnicodeToGB(request.getParameter("quantity"));              //数量
	          String ST_sin_price = (String)charType.UnicodeToGB(request.getParameter("sin_price"));            //单价
	          String ST_protect_price = (String)charType.UnicodeToGB(request.getParameter("protect_price"));    //保护价格
	          if (ST_protect_price==null) { ST_protect_price = new String(""); }
 	          if (ST_protect_price.length()==0) { ST_protect_price = new String(""); }
	          //SLWFDate SLWFDate_tmp = new SLWFDate(); 
	          //String ST_After1Year = SLWFDate_tmp.getStrAfterOneYear();
	          String ST_account_date = (String)charType.UnicodeToGB(request.getParameter("account_date"));	                //帐期
	          if (ST_account_date==null) { ST_account_date = new String(""); }	          
	          if (ST_account_date.length()==0) { ST_account_date = new String(""); }	          
	          String ST_validdate = (String)charType.UnicodeToGB(request.getParameter("validdate"));      //有效期
	          if (ST_validdate==null) { ST_validdate = new String(""); }	          
	          if (ST_validdate.length()==0) { ST_validdate = new String(""); }	          
	          
      //2001.5.20 add by lwf getModelName();    
							String ST_choosepl= new String("");
						  String ST_Model2 = new String("");
						  String ST_Model  = new String("               ");
							ST_Model = (String)request.getParameter("class_id");   //品类编码
							if (ST_Model==null) { ST_Model = new String("               "); }
							session.setAttribute("lwf_maduan", ST_Model);
							session.setAttribute("lwf_choosepl",ST_choosepl);
							//System.out.println(ST_Model.substring(0,3));
							//System.out.println(ST_Model.substring(3,6));
							//System.out.println(ST_Model.substring(6,9));
							//System.out.println(ST_Model.substring(9,12));
							//System.out.println(ST_Model.substring(12,15));
							//session.setAttribute("lwf_choosepl",ST_Model);		
							//System.out.println(ST_Model);


	  //以下代码请大家照抄
	  Integer IN_Count=new Integer(0);
		//添加一条记录到HASH表	
		Hashtable Hashtable_Tmp1=new Hashtable();
		Vector Vector_Tmp1 = new Vector();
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
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_Model.substring(0,3));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_Model.substring(3,6));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_Model.substring(6,9));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[3],ST_Model.substring(9,12));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[4],ST_Model.substring(12,15));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[5],ST_Model2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[6],ST_Model2);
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
				alert("请确认输入的品类号是正确的!");		
			</script>
<%
	} else {
		  
	 	//Hashtable_Tmp1=ClientTranslate_Translate.getAllColStringHash();//列
  	 //SplitDisplay_Tmp1.setHashtable(Hashtable_Tmp1,false);//fasle---列，true---行
		//Hashtable_Tmp1=ClientTranslate_Translate.getElementRowColString("servlettrade");	//行
	   //SplitDisplay_Tmp1.setHashtable(Hashtable_Tmp1);
	   //String[][] ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
	   ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
	   //System.out.println(ST_TmpArray1[0][0]);
	   //System.out.println(ST_TmpArray1[0][1]);
	   ST_Model=ST_TmpArray1[0][0];
	   ST_choosepl=ST_TmpArray1[0][1];
		 session.setAttribute("lwf_maduan", ST_Model);
		 session.setAttribute("lwf_choosepl",ST_choosepl);			
		 
	          //Origial Source Function "add"
		        Vector Vector_new=new Vector();            //this Vector will be add to Hashtable
	          Vector_new.add((String)ST_class_id);
	          Vector_new.add((String)ST_choosepl);       //2001.5.20     
	          Vector_new.add((String)ST_quantity);
	          Vector_new.add((String)ST_sin_price);
	          Vector_new.add((String)ST_protect_price);
	          Vector_new.add((String)ST_account_date);
	          Vector_new.add((String)ST_validdate);
	          
	          AprilVector VectorOprate_Tmp1=new AprilVector();
	          Hashtable_new=(Hashtable)VectorOprate_Tmp1.add(Hashtable_old,Vector_new,false);
	          session.setAttribute("Hashtable_save",Hashtable_new);	   		
		}
    //add end 2001.5.20 by lwf
    }
	          
      if ("delete".equals(request.getParameter("Hidden_Button"))){  
          String ST_hidden=new String("");
          ST_hidden=(String)request.getParameter("Hidden_Check");
   
       	  int l,j,len1;
	        Vector Vector_Tmp=new Vector();			
					l=0;
					if (ST_hidden.length()>0){
				    j=0;
					  for (len1=0;ST_hidden.length()>0;len1++) {
						    j=ST_hidden.indexOf("||",0);
						    if (j==-1) break;
						    else {
				           Vector_Tmp.addElement(ST_hidden.substring(0,j));
						       ST_hidden=ST_hidden.substring(j+2,ST_hidden.length());
						    }
				    }
				  }
		      
		      AprilVector VectorOprate_Tmp1=new AprilVector();
       
          for (i=0;i<Vector_Tmp.size();i++){
              String ST_location=new String("");
              ST_location=(String)Vector_Tmp.elementAt(i);
              //Integer Int_location=new Integer(Integer.parseInt(ST_slocation));
              Integer Int_location=new Integer(ST_location);
              int i_location=Int_location.intValue();
           
              Hashtable_new=(Hashtable)VectorOprate_Tmp1.delete(Hashtable_old,i_location); 
		      }      
	        session.setAttribute("Hashtable_save",Hashtable_new);      
      }
   }
}
%>

<%
if (("POST".equals(request.getMethod())) && (St_ReviewPage.equals("444477.jsp"))){
   Hashtable Hashtable_new=(Hashtable)session.getAttribute("Hashtable_save");
   if (Hashtable_new!=null) {
   Vector Vector_Tmp1=new Vector();
   Integer Int_j=new Integer(0);
   Vector_Tmp1=(Vector)Hashtable_new.get((Integer)Int_j);
   for (int j=0;j<Vector_Tmp1.size();j++){  
      int count=0;
      Integer IN_Count=new Integer(count);   
%>

        <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9"> 
              <input type="checkbox" name="check<%=j%>" value="<%=j%>" Onclick="check()">
          </td>
            <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>          
            <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
            </td>
          <%count++;IN_Count=new Integer(count);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new.get(IN_Count)).elementAt(j)%> 
            </td>
        </tr>

<%
     }
   }
}   
%>

<%
if (("POST".equals(request.getMethod())) && (St_ReviewPage.equals("444474.jsp"))){
   Hashtable Hashtable_new6=(Hashtable)session.getAttribute("Hashtable_save");
   Vector Vector_Tmp6=new Vector();
   Integer Int_j6=new Integer(0);
   Vector_Tmp6=(Vector)Hashtable_new6.get((Integer)Int_j6);
   for (int j6=0;j6<Vector_Tmp6.size();j6++){  
      int count6=0;
      Integer IN_Count6=new Integer(count6);   
%>

        <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9"> 
              <input type="checkbox" name="check<%=j6%>" value="<%=j6%>" Onclick="check()">
          </td>
            <td class="pt9"><%=(String)((Vector)Hashtable_new6.get(IN_Count6)).elementAt(j6)%> 
            </td>
          <%count6++;IN_Count6=new Integer(count6);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new6.get(IN_Count6)).elementAt(j6)%> 
            </td>
          <%count6++;IN_Count6=new Integer(count6);%>          
            <td class="pt9"><%=(String)((Vector)Hashtable_new6.get(IN_Count6)).elementAt(j6)%> 
            </td>
          <%count6++;IN_Count6=new Integer(count6);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new6.get(IN_Count6)).elementAt(j6)%> 
            </td>
          <%count6++;IN_Count6=new Integer(count6);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new6.get(IN_Count6)).elementAt(j6)%> 
            </td>
          <%count6++;IN_Count6=new Integer(count6);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new6.get(IN_Count6)).elementAt(j6)%> 
            </td>
          <%count6++;IN_Count6=new Integer(count6);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new6.get(IN_Count6)).elementAt(j6)%> 
            </td>
        </tr>

<%
   }
}   
%>


<%
if (("POST".equals(request.getMethod())) && (St_ReviewPage.equals("444474_bridge.jsp"))){
   Hashtable Hashtable_new5=(Hashtable)session.getAttribute("Hashtable_save");
   Vector Vector_Tmp5=new Vector();
   Integer Int_j5=new Integer(0);
   Vector_Tmp5=(Vector)Hashtable_new5.get((Integer)Int_j5);
   for (int j5=0;j5<Vector_Tmp5.size();j5++){  
      int count5=0;
      Integer IN_Count5=new Integer(count5);   
%>

        <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9"> 
              <input type="checkbox" name="check<%=j5%>" value="<%=j5%>" Onclick="check()">
          </td>
            <td class="pt9"><%=(String)((Vector)Hashtable_new5.get(IN_Count5)).elementAt(j5)%> 
            </td>
          <%count5++;IN_Count5=new Integer(count5);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new5.get(IN_Count5)).elementAt(j5)%> 
            </td>
          <%count5++;IN_Count5=new Integer(count5);%>          
            <td class="pt9"><%=(String)((Vector)Hashtable_new5.get(IN_Count5)).elementAt(j5)%> 
            </td>
          <%count5++;IN_Count5=new Integer(count5);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new5.get(IN_Count5)).elementAt(j5)%> 
            </td>
          <%count5++;IN_Count5=new Integer(count5);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new5.get(IN_Count5)).elementAt(j5)%> 
            </td>
          <%count5++;IN_Count5=new Integer(count5);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new5.get(IN_Count5)).elementAt(j5)%> 
            </td>
          <%count5++;IN_Count5=new Integer(count5);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new5.get(IN_Count5)).elementAt(j5)%> 
            </td>
        </tr>

<%
   }
}   
%>

<%
if (("POST".equals(request.getMethod())) && (St_ReviewPage.equals("444477.jsp")) && ("Modify".equals((String)session.getAttribute("Current_Act")))){
   Hashtable Hashtable_new2=(Hashtable)session.getAttribute("Hashtable_save");
   if (Hashtable_new2==null) {
   %>
   <%  
   } else {
   Vector Vector_Tmp12=new Vector();
   Integer Int_j2=new Integer(0);
   Vector_Tmp12=(Vector)Hashtable_new2.get((Integer)Int_j2);
   for (int j2=0;j2<Vector_Tmp12.size();j2++){  
      int count2=0;
      Integer IN_Count2=new Integer(count2);   
%>

        <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9"> 
              <input type="checkbox" name="check<%=j2%>" value="<%=j2%>" Onclick="check()">
          </td>
            <td class="pt9"><%=(String)((Vector)Hashtable_new2.get(IN_Count2)).elementAt(j2)%> 
            </td>
          <%count2++;IN_Count2=new Integer(count2);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new2.get(IN_Count2)).elementAt(j2)%> 
            </td>
          <%count2++;IN_Count2=new Integer(count2);%>          
            <td class="pt9"><%=(String)((Vector)Hashtable_new2.get(IN_Count2)).elementAt(j2)%> 
            </td>
          <%count2++;IN_Count2=new Integer(count2);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new2.get(IN_Count2)).elementAt(j2)%> 
            </td>
          <%count2++;IN_Count2=new Integer(count2);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new2.get(IN_Count2)).elementAt(j2)%> 
            </td>
          <%count2++;IN_Count2=new Integer(count2);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new2.get(IN_Count2)).elementAt(j2)%> 
            </td>
          <%count2++;IN_Count2=new Integer(count2);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new2.get(IN_Count2)).elementAt(j2)%> 
            </td>
        </tr>

<%
     }
   }
}   
%>

<%
if (("POST".equals(request.getMethod())) && (St_ReviewPage.equals("4444777.jsp"))){
   Hashtable Hashtable_new3=(Hashtable)session.getAttribute("Hashtable_save");
   if (Hashtable_new3!=null) {
		   Vector Vector_Tmp13=new Vector();
		   Integer Int_j3=new Integer(0);
		   Vector_Tmp13=(Vector)Hashtable_new3.get((Integer)Int_j3);
		   for (int j3=0;j3<Vector_Tmp13.size();j3++){  
		      int count3=0;
		      Integer IN_Count3=new Integer(count3);   
%>

        <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9"> 
              <input type="checkbox" name="check<%=j3%>" value="<%=j3%>" Onclick="check()">
          </td>
            <td class="pt9"><%=(String)((Vector)Hashtable_new3.get(IN_Count3)).elementAt(j3)%> 
            </td>
          <%count3++;IN_Count3=new Integer(count3);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new3.get(IN_Count3)).elementAt(j3)%> 
            </td>
          <%count3++;IN_Count3=new Integer(count3);%>          
            <td class="pt9"><%=(String)((Vector)Hashtable_new3.get(IN_Count3)).elementAt(j3)%> 
            </td>
          <%count3++;IN_Count3=new Integer(count3);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new3.get(IN_Count3)).elementAt(j3)%> 
            </td>
          <%count3++;IN_Count3=new Integer(count3);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new3.get(IN_Count3)).elementAt(j3)%> 
            </td>
          <%count3++;IN_Count3=new Integer(count3);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new3.get(IN_Count3)).elementAt(j3)%> 
            </td>
          <%count3++;IN_Count3=new Integer(count3);%>
            <td class="pt9"><%=(String)((Vector)Hashtable_new3.get(IN_Count3)).elementAt(j3)%> 
            </td>
        </tr>

<%
			}
   }
}   
%>
        
      </table>
    </td>
  </tr>
</table>
  <p align="center"><font color="#0000FF"><span class="pt9"> 
    <input type="checkbox" name="chkall" value="checkbox" onClick="CheckAll(this.form)">
    全选</span></font></p>
</form>
</body>
</html>
<%
if (("POST".equals(request.getMethod())) && (St_ReviewPage.equals("444477.jsp")) && ("Modify".equals((String)session.getAttribute("Current_Act")))){
   Hashtable Hashtable_new3=(Hashtable)session.getAttribute("Hashtable_save");
   if (Hashtable_new3==null) {
   %>
	<script language="javascript">
		alert("请输入采购明细单");		
	</script>
   <%  
   }
}
session.setAttribute("Current_Act", "TMD");
%>   
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>