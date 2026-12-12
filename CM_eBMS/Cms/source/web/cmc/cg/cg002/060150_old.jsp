<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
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
											"query_name",				//中文代码
											"query_condition",	//条件
											"query_value"				//值
									    };

 	String[] ST_StrOutXMLFiledDatas={ //回传的数据的DTD文档格式
											"sale_plan_sn",    	         	//计划编号
											"sale_plan_name",           	//计划名称
											"all_dian_mian",					//所有店面
											"choosedm",						//店面选择
											"all_pin_lei",							//所有品类
											"choosepl",							//品类选择
											"all_role",								//所有角色
											"choosejs",							//角色选择
											"sale_plan_unitprice", 			//售价
											"sale_plan_start_date",		//开始时间
											"sale_plan_low_price",			//最低下限
											"sale_plan_end_date",			//结束时间
											"sale_plan_high_price",		//最高上限
											"sale_plan_desc",					//备注
											"jie_suan_jia",						//结算价
											"sale_plan_discount_money",	//折扣
											"sale_plan_discount_rate",		//折扣率
											"zui_di_zhe_kou"						//最高折扣
									    };

	String ST_StrServlet			   = new String("Cg_002_060150");//远程SERVLET名称
	tring ST_StrServerDTDName = new String("cms/dtd/in_cg002_060150.dtd");//上传数据的远程DTD文件名
	String ST_Temp2;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1,i;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
	String[][] ST_ArrayValues=new String[1][1];
%>

<%
	//以下代码请大家照抄
	//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1=new SystemOprate(request,session);
	//XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equalsIgnoreCase("060101.jsp")){
		Object Object_Tmp1=(Object)session.getAttribute("cm.ebms.cmc.lwf.TmpValues");
		if (Object_Tmp1!=null)  session.removeAttribute("cm.ebms.cmc.lwf.TmpValues");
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
	
		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		i=0;

		//ST_Temp2=(String)request.getParameter("QUERY_NAME");
		ST_Temp2="SALES_PLAN";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		
		//ST_Temp2=(String)request.getParameter("QUERY_CONDITION");
		ST_Temp2="=";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		
		//ST_Temp2=(String)request.getParameter("QUERY_VALUE");
		ST_Temp2=(String)session.getAttribute("cm.ebms.cmc.lwf.QueryValue");
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		
		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表		
		Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
		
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
		window.location.href="0200.jsp";
	</script>
<%
    return;
			}	
}			
%>

<%
if (St_ReviewPage.equalsIgnoreCase("060101.jsp")){
	ST_ArrayValues=ClientTranslate_Translate.getElementRowColString("servlettrade");
	Vector Vector_Array = new Vector();
	for(i=0; i<ST_ArrayValues[0].length; i++ ) {
		ST_Temp2=ST_ArrayValues[0][i];
		Vector_Array.add(ST_Temp2);
	}
	session.setAttribute("overall", Vector_Array);
}	
%>

<%
	Vector Vector_overall=(Vector)session.getAttribute("overall");
	//int i=0;
	i=0;
	int i_Head_Value_Length=18;//i_Head_Value_Length的初试化数值要各个人自己设定
	if (Vector_overall==null){
		Vector_overall=new Vector();
		for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");//确保不空,页面调用Vector的数据不会错!
	}   
	if ("POST".equalsIgnoreCase((String)request.getMethod())){
		if (St_ReviewPage.equals("060101.jsp")) {
			ST_Temp2="";
			String ST_Temps3=(String)request.getParameter("Hidden_AllCounts");
			for (i=0;i<=Integer.valueOf(ST_Temps3).intValue();i++){
				ST_Temp2+=(String)charType.UnicodeToGB(request.getParameter("textfield"+String.valueOf(i)))+"||";
				}
			session.setAttribute("cm.ebms.cmc.lwf.slectpl",ST_Temp2);
			}
		}

	i=0;	
%>

<html>

<head>

<title>计划管理</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>

<script language="javascript" src="/cms/js/enter.js"></script>

<script language="javascript" src="../../../zth2.js"></script>

<%
	AprilDisplay AprilDisplay2_0101 = new AprilDisplay();
	AprilDisplay2_0101.Showcg002_0101(response, out);
%>

<script language="javascript">
function href()
{
//window.location.href="0200.jsp"
form1.action="0200.jsp";
form1.submit();
}
function choose020111()
{
//角色选择
	if( chk_js() )  {
	    alert("你已经选择了所有角色!");
	} else {
   		chk_dm();
   		chk_pl();
   		chk_js();	
		document.form1.action="06015011.jsp";
		document.form1.submit();   
	}	

}
function choose020112()
{
	if( chk_dm() )  {
	    alert("你已经选择了所有店面!");
	} else {
   		chk_dm();
   		chk_pl();
   		chk_js();	
		document.form1.action="06015012.jsp";
		document.form1.submit();   
	}	
}
function choose020113()
{
//品类选择
	if( chk_pl() )  {
	    alert("你已经选择了所有品类!");
	} else {
   		chk_dm();
   		chk_pl();
   		chk_js();	
		document.form1.action="06015013.jsp";
		document.form1.submit();   
	}	
}

function chk_dm() {
    document.form1.ALL_DIAN_MIAN.value="0";
	for(var i=0;i<form1.elements.length;i++){
	   if ((document.form1.elements[i].checked) && (document.form1.elements[i].name != "chkall") && (document.form1.elements[i].name =="checkbox1")){
	        document.form1.ALL_DIAN_MIAN.value="1";
	   }
	}   
	if (document.form1.ALL_DIAN_MIAN.value=="1") {
   	    document.form1.choosedm.value="";  
	    return true;
	} else {
	    return false;
	}
}

function chk_pl() {
    document.form1.ALL_PIN_LEI.value="0";
	for(var i=0;i<form1.elements.length;i++){
	   if ((document.form1.elements[i].checked) && (document.form1.elements[i].name != "chkall") && (document.form1.elements[i].name =="checkbox2")){
	        document.form1.ALL_PIN_LEI.value="1";
	   }
	}
	if (document.form1.ALL_PIN_LEI.value=="1") {
   	  document.form1.choosepl.value="               ";  
	    return true;
	} else {
	    return false;
	}	
}

function chk_js() {
    document.form1.ALL_ROLE.value="0";
	for(var i=0;i<form1.elements.length;i++){
	   if ((document.form1.elements[i].checked) && (document.form1.elements[i].name != "chkall") && (document.form1.elements[i].name =="checkbox3")){
	        document.form1.ALL_ROLE.value="1";
	   }
	}   
	if (document.form1.ALL_ROLE.value=="1") {
   	    document.form1.choosejs.value="";  
	    return true;
	} else {
	    return false;
	}	
}

function chk_choosedm() {
   		if (( document.form1.ALL_DIAN_MIAN.value=="0")  && (document.form1.choosedm.value=="")) {
   			document.form1.checkbox1.focus();
   			alert("请确认店面选择!");
   			return false;
   		} else {
   		   return true;
   		}
}

function chk_choosepl() {
   		if (( document.form1.ALL_PIN_LEI.value=="0")  && (document.form1.choosepl.value=="")) {
   			document.form1.checkbox2.focus();
   			alert("请确认品类选择!");
   			return false;
   		} else {
   		   return true;
   		}
}

function chk_choosejs() {
   		if (( document.form1.ALL_ROLE.value=="0")  && (document.form1.choosejs.value=="")) {
   			document.form1.checkbox3.focus();
   			alert("请确认角色选择!");
   			return false;
   		} else {
   		   return true;
   		}
}


function ftijiao(a) {
   if ( Purchase() ) {
   		chk_dm();
   		chk_js();
   		if ( !chk_choosedm() ) return;
   		if ( !chk_choosejs() ) return;
		document.form1.action=a;
		document.form1.submit();   
	}	
}


function freset(a) {
	document.form1.action=a;
	document.form1.submit();   
}
</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td class="pt11blue">销售计划管理<br>

      <form method="post" action="" name="form1"> <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF" bordercolor="#CCCCCC">
          <tr> 
            <td class="pt9" bgcolor="#003399"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right">计划编号:</td>
                  <td class="pt11"> 
                    <input type="text" name="SALE_PLAN_SN" size="15" class="pt9"  readonly=true onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
                  </td>
                  <td class="pt9" align="right">计划名称:</td>
                  <td class="pt11"> 
                    <input type="text" name="SALE_PLAN_NAME" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" height="14" width="74">所有店面:</td>
                  <td class="pt11" height="14"> 
                  <%
	                  String ST_Var1=(String)Vector_overall.elementAt(i++);
	                  if (ST_Var1.equals("1")) {
	                  	ST_Var1="checked";
	                 	} else {
	                 		ST_Var1="";
	                 	}	
                  %>
                    <input type="checkbox" name="checkbox1"  class="pt9" onfocus="next(this)" onclick=chk_dm()  <%=ST_Var1%> >
                  </td>
                  <td class="pt9" height="14" align="right">店面选择:</td>
                  <td class="pt11" height="14"> 
                    <%
                         String ST_choosedm = new String("");
                         ST_choosedm = (String)Vector_overall.elementAt(i++);
                         if (St_ReviewPage.equalsIgnoreCase("06015012_bridge.jsp")) {
                         		ST_choosedm = (String)session.getAttribute("lwf_choosedm");
                         }		
                         if (ST_choosedm == null) {
                             	ST_choosedm = "";
                         }
                    %>
                    <input type="text" name="choosedm" size="20" class="pt9"  readonly=true  value="<%=ST_choosedm%>">
                    <input type="button" onfocus=clickbutton(this) name="b_choosedm" value="选择(Alt+D)" class="pt11" onClick="choose020112()" onfocus="next(this)">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" height="26" width="74">所有品类:</td>
                  <td class="pt11" height="26"> 
                  <%
	                  String ST_Var2=(String)Vector_overall.elementAt(i++);
	                  if (ST_Var2.equals("1")) {
	                  	ST_Var2="checked";
	                 	} else {
	                 		ST_Var2="";
	                 	}	
                  %>
                    <input type="hidden" name="checkbox2" class="pt9" onfocus="next(this)" onclick=chk_pl()  <%=ST_Var2%>>
                  </td>
                  <td class="pt9" height="26" align="right">品类选择:</td>
                  <td class="pt11" height="26"> 
                    <%
                         String ST_choosepl = new String("");
                         ST_choosepl = (String)Vector_overall.elementAt(i++);
                         if (St_ReviewPage.equalsIgnoreCase("0601501301.jsp")) {
                         		ST_choosepl = (String)session.getAttribute("lwf_choosepl");
                         }		
                         if (ST_choosepl == null) {
                             	ST_choosepl = "";
                         }
                    %>
                    <input type="text" name="choosepl" size="20" class="pt9" value="<%=(String)session.getAttribute("cm.ebms.cmc.lwf.slectpl")%>" readonly >
                    <input type="hidden" name="b_choosepl" value="选择(Alt+M)" class="pt11" onClick="choose020113()" onfocus="next(this)">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" width="74">所有角色:</td>
                  <td class="pt11"> 
                  <%
	                  String ST_Var3=(String)Vector_overall.elementAt(i++);
	                  if (ST_Var3.equals("1")) {
	                  	ST_Var3="checked";
	                 	} else {
	                 		ST_Var3="";
	                 	}	
                  %>                  
                    <input type="checkbox" name="checkbox3"  class="pt9" onfocus="next(this)" onclick=chk_js()  <%=ST_Var3%>>
                  </td>
                  <td class="pt9" align="right">角色选择:</td>
                  <td class="pt11"> 
                    <%
                         String ST_choosejs = new String("");
                         ST_choosejs = (String)Vector_overall.elementAt(i++);
                         if (St_ReviewPage.equalsIgnoreCase("06015011_bridge.jsp")) {
                         		ST_choosejs = (String)session.getAttribute("lwf_choosejs");
                         }		
                         if (ST_choosejs == null) {
                             	ST_choosejs = "";
                         }
                    %>
                    <input type="text" name="choosejs" size="20" class="pt9" readonly=true value="<%=ST_choosejs%>">
                    <input type="button" onfocus=clickbutton(this) name="b_choosejs" value="选择(Alt+J)" class="pt11" onClick="choose020111()" onfocus="next(this)">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" width="74">售价:</td>
                  <td class="pt11"> 
                    <input type="text" name="SALE_PLAN_UNITPRICE" size="15" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
                  </td>
                  <td class="pt9" align="right">开始时间:</td>
                  <td class="pt11"> 
                    <input type="text" name="SALE_PLAN_START_DATE" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" width="74">最低下限:</td>
                  <td class="pt11"> 
                    <input type="text" name="SALE_PLAN_LOW_PRICE" size="15" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
                  </td>
                  <td class="pt9" align="right">结束时间:</td>
                  <td class="pt11"> 
                    <input type="text" name="SALE_PLAN_END_DATE" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" width="74">最高上限:</td>
                  <td class="pt11"> 
                    <input type="text" name="SALE_PLAN_HIGH_PRICE" size="15" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
                  </td>
                  <td class="pt9" rowspan="5" align="right">备注:</td>
                  <td class="pt11" rowspan="5"> 
                    <textarea name="SALE_PLAN_DESC" cols="30" class="pt9" rows="5" onfocus="next(this)"><%=(String)Vector_overall.elementAt(i++)%></textarea>
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" width="74">结算价:</td>
                  <td class="pt11"> 
                    <input type="text" name="JIE_SUAN_JIA" size="15" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" width="74">折扣金额:</td>
                  <td class="pt11"> 
                    <input type="text" name="SALE_PLAN_DISCOUNT_MONEY" size="15" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" width="74">折扣率:</td>
                  <td class="pt11"> 
                    <input type="text" name="SALE_PLAN_DISCOUNT_RATE" size="15" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" width="74">最高折扣:</td>
                  <td class="pt11"> 
                    <input type="text" name="ZUI_DI_ZHE_KOU" size="15" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF" align="center"> 
                <td height="28" colspan="4" class="pt9">日期格式为：2000-12-31 </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>

      <br>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">

          <tr align="center"> 

            <td> 
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" onClick=ftijiao("06015010.jsp") class="pt11">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11"  onClick="href()">
              <input type="hidden" name="b_reset" value="重置(Alt+F3)" class="pt11"  onClick=freset("060150_bridge.jsp")>              
  				<input type="hidden" name="Hidden_Check" value="">
  				<input type="hidden" name="Hidden_Button" value="">                      
  				<input type="hidden" name="ALL_DIAN_MIAN" value="">
  				<input type="hidden" name="ALL_PIN_LEI" value="">                      
  				<input type="hidden" name="ALL_ROLE" value="">                        				
            </td>
          </tr>
        </table>
      </form>
    </td>
  </tr>
</table>
</body>
</html>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>