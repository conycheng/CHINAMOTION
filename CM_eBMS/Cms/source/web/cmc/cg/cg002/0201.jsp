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

	if (St_ReviewPage.equals("0200.jsp")) {
	   AprilDisplay AprilDisplayCao = new AprilDisplay(request,response);
		 AprilDisplayCao.ClearSession();
	   SplitDisplay SplitDisplayCao = new SplitDisplay(request,response,out);
	   SplitDisplayCao.ClearSession();	
	}	
%>
<%
	int i_AllCounts=-1;
	String ST_Temp2;
	String[][] ST_ArrayValues=new String[1][1];
	ST_ArrayValues=(String[][])session.getAttribute("cm.ebms.cmc.lwf.TmpValues");
	if (ST_ArrayValues==null) {
			ST_ArrayValues=new String[1][1];
			ST_ArrayValues[0][0]=new String("");
	} else{
			session.setAttribute("cm.ebms.cmc.lwf.TmpValues",ST_ArrayValues);
	}	
	int i=0;
%>

<%
	if (St_ReviewPage.equals("02071301.jsp")){
		ST_Temp2=(String)session.getAttribute("cm.ebms.cmc.lwf.CheckValues");
		i=Integer.valueOf(ST_Temp2).intValue();
		ST_Temp2=(String)request.getParameter("Hidden_Value");
		ST_ArrayValues=(String[][])session.getAttribute("cm.ebms.cmc.lwf.TmpValues");
		if (ST_ArrayValues==null) {
			ST_ArrayValues=new String[1][1];
			ST_ArrayValues[0][0]=ST_Temp2;
			}
		else{
			if (i>=ST_ArrayValues.length){//增加
				String[][] ST_ArrayValues2=new String[ST_ArrayValues.length+1][ST_ArrayValues[0].length];
				for (i=0;i<ST_ArrayValues.length;i++)	ST_ArrayValues2[i]=ST_ArrayValues[i];
				ST_ArrayValues2[ST_ArrayValues.length][0]=ST_Temp2;
				ST_ArrayValues=ST_ArrayValues2;
				}
			else//修改
				ST_ArrayValues[i][0]=ST_Temp2;
			}
		session.setAttribute("cm.ebms.cmc.lwf.TmpValues",ST_ArrayValues);
		}
	if (St_ReviewPage.equals("0201del.jsp")){
	   System.out.println("0201del.jsp");  
		ST_ArrayValues=(String[][])session.getAttribute("cm.ebms.cmc.lwf.TmpValues");
		if (ST_ArrayValues==null) {
			ST_ArrayValues=new String[1][1];
			ST_ArrayValues[0][0]="";
			}		
		}
	i=0;		
%>
<html>

<head>

<title>商品打包</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>

<script language="javascript" src="/cms/js/enter.js"></script>

<%
	AprilDisplay AprilDisplay_0201 = new AprilDisplay();
	AprilDisplay_0201.Show_fNextPrevBackHref(response, out);
%>

<script language="javascript">
function href()
{
//window.location.href="0200.jsp"
form1.action="0200.jsp";
form1.submit();
}
function c1()
{
//window.location.href="020105.jsp"
//form1.action="020105.jsp";
//form1.submit();
document.form1.choose1.value=window.showModalDialog("020105.jsp")
//window.open("020105.jsp",null,"status=no,scrollbars=yes,edgeStyle=raised,borderSize=thin,resizeable=0,height=400,width=600,top=0,left=0,toolbar=no,menubar=no,minimize=0")
}

function Press_Add(){
	if (form1.textfield0.value.length>0)//肯定有记录
		form1.Hidden_Check.value="<%=ST_ArrayValues.length%>";
	else 				//空记录,相当于修改空值
		form1.Hidden_Check.value="0";
	submitform("020713.jsp");
	}

function Press_Update(para){
  var i_selected=para;
	if (para==-1){
	  var num=0;
	  for(var i=0;i<form1.elements.length;i++)
	    if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")) {
	    	num+=1;
	    	i_selected=form1.elements[i].value;
	    	}
	  if(num<1) {
	  	alert("您必须选择一个进行修改!");
	  	return;
	  	}
	  if(num>1) {
	  	alert("您必须只能选择一个进行修改!")
	  	return;
	  	}
		}
	form1.Hidden_Check.value=i_selected;
	form1.action="020713.jsp";
	form1.submit();
	}

function Press_Delete(){
	  var num=0;
	  var i_selected="";
	  for(var i=0;i<form1.elements.length;i++)
	    if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")) {
    		i_selected+=form1.elements[i].value + "||";
    		num+=1;
	    	}
	  if(num<1) {
	  	alert("您必须只能选择一个进行删除!")
	  	return;
	  	}
	form1.Hidden_Check.value=i_selected;
	form1.action="0201del.jsp";
	form1.submit();
	}
	
function Purchase() {
	if (form1.textfield0.value.length>0) {
		return true;
	} else {
		alert("您必须选择至少一个品类!")
		return false;
	}
}	

function ftijiao(a) {
   if ( Purchase() ) {
		document.form1.action=a;
		document.form1.submit();   
	}	
}
		
</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td>
      <p><font color="#0000CC"><b><font color="#0000FF">销售打包--打包计划输入</font></b></font><font color="#0000CC"><b><font color="#0000FF">管理</font></b></font><br>
      </p>
      <form method="post" action="" name="form1">
               
        <table width="520" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9" width="30" height="35">序列</td>
            <td class="pt9" align="center">&nbsp;</td>
            <td class="pt9" width="273">品类</td>
            <td class="pt9" width="170" align="center">选择</td>
          </tr>
          <%
          	i_AllCounts=ST_ArrayValues.length-1;
          	for (i=0;i<ST_ArrayValues.length;i++)
          	{
          %>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center" height="35"><%=i+1%></td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check<%=i%>" value="<%=i%>">
            </td>
            <td class="pt9"> 
              <input type="text" readonly=true name="textfield<%=i%>" class="pt9" size="40" value="<%=ST_ArrayValues[i][0]%>">
            </td>
            <td class="pt9" align="center"> 
              <input type="button" onfocus=clickbutton(this) name="<%=i%>" value="选 择" class="pt11" onClick=Press_Update("<%=i%>")>
            </td>
          </tr>
					<%
						}
					%>
        </table>        
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
<!--
          <tr align="center">
            <td>
              <input type="checkbox" name="chkall" value="全选(Alt+F1)"  class="pt9" onClick="selectall()"><font class="pt9"> 全选(Alt+F1)</font>
            </td>
          </tr>
-->
          <tr align="center"> 
            <td>&nbsp;</td>
          </tr>
          <tr align="center"> 
            <td> 
              <input type="button" onfocus=clickbutton(this) name="b_add" value="增加(F7)" class="pt11" onClick=Press_Add()>
              <input type="button" onfocus=clickbutton(this) name="b_delete" value="删除(F8)" class="pt11" onClick=Press_Delete()>
              <input type="button" onfocus=clickbutton(this) name="b_next" value="下一步(F4)" class="pt11" onClick=ftijiao("020150.jsp")>
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick=back("0200.jsp")>
  				<input type="hidden" name="Hidden_Check" value="">
  				<input type="hidden" name="Hidden_Button" value="">                
  				<input type="hidden" name="Hidden_maduan" value="">               
  				<input type="hidden" name="Hidden_AllCounts" value="<%=i_AllCounts%>">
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
