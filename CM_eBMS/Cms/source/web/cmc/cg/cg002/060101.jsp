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
											"model_code"		    //商品编号
									    };

 	String[] ST_StrAllOutXMLFiledDatas={ //回传的数据的DTD文档格式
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

	String ST_StrServlet			   = new String("Cg_002_020171");//远程SERVLET名称
	tring ST_StrServerDTDName = new String("cms/dtd/in_cg002_020171.dtd");//上传数据的远程DTD文件名
	String ST_Temp2;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1,i;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
	String[][] ST_ArrayValues=new String[1][1];
	int i_AllCounts=-1;
%>

<%
	//以下代码请大家照抄
	//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1=new SystemOprate(request,session);
	//XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equalsIgnoreCase("060102_bridge.jsp")){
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
		//ST_Temp2="SALES_PLAN";
		ST_Temp2="1";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		
		//ST_Temp2=(String)request.getParameter("QUERY_CONDITION");
		ST_Temp2="=";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp2);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		
		//ST_Temp2=(String)charType.UnicodeToGB(request.getParameter("QUERY_VALUE"));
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
	//String ST_Temp2;
	//String[][] ST_ArrayValues=new String[1][1];
	if (St_ReviewPage.equalsIgnoreCase("060102_bridge.jsp")){
			ST_ArrayValues=ClientTranslate_Translate.getElementRowColString("servletheadtrade");
			Vector Vector_Array = new Vector();
			for(i=0; i<ST_ArrayValues[0].length; i++ ) {
				ST_Temp2=ST_ArrayValues[0][i];
				Vector_Array.add(ST_Temp2);
			}
			session.setAttribute("overall", Vector_Array);
			ST_ArrayValues=ClientTranslate_Translate.getElementRowColString("servlettrade");
	} else {
			ST_ArrayValues=(String[][])session.getAttribute("cm.ebms.cmc.lwf.TmpValues");
	}
	//ST_ArrayValues=(String[][])session.getAttribute("cm.ebms.cmc.lwf.TmpValues");
	if (ST_ArrayValues==null) {
			ST_ArrayValues=new String[1][1];
			ST_ArrayValues[0][0]=new String("");
	} else{
			session.setAttribute("cm.ebms.cmc.lwf.TmpValues",ST_ArrayValues);
	}	
		 
	
	i=0;
%>

<%
	if (St_ReviewPage.equals("06011301.jsp")){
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
	if (St_ReviewPage.equals("060101del.jsp")){
	   //System.out.println("060101del.jsp");  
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
<script language="javascript" src="../../../zth3.js"></script>

<%
	AprilDisplay AprilDisplay_060101 = new AprilDisplay();
	AprilDisplay_060101.Show_fNextPrevBackHref(response, out);
%>

<script language="javascript">

function Press_Add(){
	if (form1.textfield0.value.length>0)//肯定有记录
		form1.Hidden_Check.value="<%=ST_ArrayValues.length%>";
	else 				//空记录,相当于修改空值
		form1.Hidden_Check.value="0";
	submitform("060113.jsp");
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
	form1.action="060113.jsp";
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
	form1.action="060101del.jsp";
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
      <p><font color="#0000CC"><b><font color="#0000FF">销售打包</font></b></font><font color="#0000CC"><b><font color="#0000FF">管理</font></b></font><br>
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
          <tr align="center">
            <td>
              <input type="checkbox" name="chkall" value="全选(Alt+F1)"  class="pt9" Onclick="CheckAll(this.form)"><font class="pt9"> 全选(Alt+F1)</font>
            </td>
          </tr>
          <tr align="center"> 
            <td>&nbsp;</td>
          </tr>
          <tr align="center"> 
            <td> 
              <input type="button" onfocus=clickbutton(this) name="b_add" value="增加(F7)" class="pt11" onClick=Press_Add()>
              <input type="button" onfocus=clickbutton(this) name="b_delete" value="删除(F8)" class="pt11" onClick=Press_Delete()>
              <input type="button" onfocus=clickbutton(this) name="b_next" value="下一步(F4)" class="pt11" onClick=ftijiao("060150.jsp")>
              <input type="button" onfocus=clickbutton(this) name="b_exit" value="退出(F12)" class="pt11" onClick=back("0200.jsp")>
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
