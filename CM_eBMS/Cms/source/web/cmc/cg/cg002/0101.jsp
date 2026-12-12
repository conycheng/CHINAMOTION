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
	String ST_SysDate = new String("");
	String ST_After1Year = new String("");
	if (St_ReviewPage.equals("0200.jsp")) { 
	   AprilDisplay AprilDisplayCao = new AprilDisplay(request,response);
		 AprilDisplayCao.ClearSession();
	   SplitDisplay SplitDisplayCao = new SplitDisplay(request,response,out);
	   SplitDisplayCao.ClearSession();		
   	 SLWFDate SLWFDate_tmp1=new SLWFDate();
   	 ST_SysDate=SLWFDate_tmp1.getStrSysDate();	   	
   	 ST_After1Year=SLWFDate_tmp1.getStrAfterOneYear();
	}	
	if (St_ReviewPage.equals("0101_bridge.jsp")) { 
   	 SLWFDate SLWFDate_tmp1=new SLWFDate();
   	 ST_SysDate=SLWFDate_tmp1.getStrSysDate();	   	
   	 ST_After1Year=SLWFDate_tmp1.getStrAfterOneYear();		
	}		
  if (ST_SysDate==null) { ST_SysDate=new String("");  } 
  if (ST_After1Year==null) { ST_After1Year=new String("");  } 
  
	Vector Vector_overall=(Vector)session.getAttribute("overall");
	/*
	if ("POST".equalsIgnoreCase((String)request.getMethod())){	
		if (St_ReviewPage.equals("020110.jsp")) {
			Vector_overall=(Vector)session.getAttribute("overall");
		}
	}
	*/
	int i=0;
	int i_Head_Value_Length=18;//i_Head_Value_Length的初试化数值要各个人自己设定
	if (Vector_overall==null){
		Vector_overall=new Vector();
		for (i=0;i<i_Head_Value_Length;i++) {
			  Vector_overall.add("");//确保不空,页面调用Vector的数据不会错! 	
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
//window.location.href="020111.jsp"
//document.form1.choosejs.value=window.showModalDialog("020111.jsp")
//角色选择
	if( chk_js() )  {
	    alert("你已经选择了所有角色!");
	} else {
   		chk_dm();
   		chk_pl();
   		chk_js();	
		document.form1.action="020111.jsp";
		document.form1.submit();   
	}	

}
function choose020112()
{
//window.location.href="020112.jsp"
//document.form1.choosedm.value=window.showModalDialog("020112.jsp")
	if( chk_dm() )  {
	    alert("你已经选择了所有店面!");
	} else {
   		chk_dm();
   		chk_pl();
   		chk_js();
		document.form1.action="020112.jsp";
		document.form1.submit();   
	}	
}
function choose020113()
{
//window.location.href="020113.jsp"
//document.form1.choosepl.value=window.showModalDialog("020113.jsp")
//品类选择
	if( chk_pl() )  {
	    alert("你已经选择了所有品类!");
	} else {
   		chk_dm();
   		chk_pl();
   		chk_js();	
		document.form1.action="020113.jsp";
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
   		chk_pl();
   		chk_js();
   		if ( !chk_choosedm() ) return;
   		if ( !chk_choosepl() ) return;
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

    <td class="pt11blue">销售计划管理--非打包计划输入<br>

      <form method="post" action="" name="form1"> <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF" bordercolor="#CCCCCC">
          <tr> 
            <td class="pt9" bgcolor="#003399"> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right">计划编号:</td>
                  <td class="pt11"> 
                    <input type="text" name="SALE_PLAN_SN" size="15" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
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
                         if (St_ReviewPage.equalsIgnoreCase("020112_bridge.jsp")) {
                         		ST_choosedm = (String)session.getAttribute("lwf_choosedm");
                         }		
                         if (ST_choosedm == null) {
                             	ST_choosedm = "";
                         }
                    %>
                    <input type="text" name="choosedm" size="20" class="pt9"  readonly=true  value="<%=ST_choosedm%>" onfocus="next(this)">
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
                    <input type="checkbox" name="checkbox2" class="pt9" onfocus="next(this)" onclick=chk_pl()  <%=ST_Var2%>>
                  </td>
                  <td class="pt9" height="26" align="right">品类选择:</td>
                  <td class="pt11" height="26"> 
                    <%
                         String ST_choosepl = new String("");
                         ST_choosepl = (String)Vector_overall.elementAt(i++);
                         if (St_ReviewPage.equalsIgnoreCase("02011301_bridge.jsp")) {
                         		ST_choosepl = (String)session.getAttribute("lwf_choosepl");
                         }		
                         if (ST_choosepl == null) {
                             	ST_choosepl = "";
                         }
                    %>
                    <input type="text" name="choosepl" size="20" class="pt9" readonly=true value="<%=ST_choosepl%>" onfocus="next(this)">
                    <input type="button" onfocus=clickbutton(this) name="b_choosepl" value="选择(Alt+M)" class="pt11" onClick="choose020113()" onfocus="next(this)">                                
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
                         if (St_ReviewPage.equalsIgnoreCase("020111_bridge.jsp")) {
                         		ST_choosejs = (String)session.getAttribute("lwf_choosejs");
                         }		
                         if (ST_choosejs == null) {
                             	ST_choosejs = "";
                         }
                    %>
                    <input type="text" name="choosejs" size="20" class="pt9" readonly=true value="<%=ST_choosejs%>" onfocus="next(this)">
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
                    <%if (St_ReviewPage.equals("0200.jsp")||St_ReviewPage.equals("0101_bridge.jsp")) { %>
                       <input type="text" name="SALE_PLAN_START_DATE" size="20" class="pt9" onfocus="next(this)" value="<%=ST_SysDate%>">
                    <% i++; } else { %>   
                       <input type="text" name="SALE_PLAN_START_DATE" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
                    <% } %>
                  </td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td class="pt9" align="right" width="74">最低下限:</td>
                  <td class="pt11"> 
                    <input type="text" name="SALE_PLAN_LOW_PRICE" size="15" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
                  </td>
                  <td class="pt9" align="right">结束时间:</td>
                  <td class="pt11"> 
                  <%if (St_ReviewPage.equals("0200.jsp")||St_ReviewPage.equals("0101_bridge.jsp")) { %>
                    <input type="text" name="SALE_PLAN_END_DATE" size="20" class="pt9" onfocus="next(this)" value="<%=ST_After1Year%>">
                  <% i++; } else { %> 
                    <input type="text" name="SALE_PLAN_END_DATE" size="20" class="pt9" onfocus="next(this)" value="<%=(String)Vector_overall.elementAt(i++)%>">
                  <% } %>  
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
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" onClick=ftijiao("020110.jsp") class="pt11">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt11"  onClick=freset("0101_bridge.jsp")>
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11"  onClick="href()">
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