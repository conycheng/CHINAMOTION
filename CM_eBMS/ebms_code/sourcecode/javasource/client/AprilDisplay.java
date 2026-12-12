/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;
/**
 * Function：      	公共页面上添加、删除、修改、查询等按钮处理数据时的共用模块
 * Parameter:         无
 * Origina Author:   李富雄
 * Origina Date:       2001/3/19
 * Update Author:	刘文锋
 * Update Date:		2001/4/2
 * Return Value：   无
 * Remark：				无
 **/

import client.cm.ebms.cmc.share.*;
import client.cm.*;

import java.util.*;
import java.net.*;
import java.io.*;
import java.lang.*;
import javax.servlet.*;
import javax.servlet.http.*;
import javax.servlet.jsp.JspWriter;

public class AprilDisplay extends CMCFraObj implements Serializable {
	
    public HttpSession mysession;
	private HttpServletRequest 	request;
	private HttpServletResponse response;    
    
	public AprilDisplay() { }
	
	public AprilDisplay(HttpServletRequest request1,HttpServletResponse response1) {
		init(request1,response1);
	}	

	public void init(HttpServletRequest request1,HttpServletResponse response1) {
			this.request= request1;
			this.mysession=this.request.getSession();		
			this.response=response1;
	}		
	
	public void Showcg001_0100(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function menu1() { form1.action=\"0101.jsp\"; form1.submit(); } ";
			sHtml += " function menu2() { form1.action=\"0201.jsp\"; form1.submit(); } ";
			sHtml += " function menu3() { form1.action=\"0301.jsp\"; form1.submit(); } ";
			sHtml += " function menu4() {	if (document.form1.Hidden_Button.value == \"TMD\" ) {		form1.action=\"444.jsp\";		form1.submit();	}	else {		form1.action=\"0401.jsp\"; form1.submit(); 	} } ";
			sHtml += " function tmd() {	if (document.form1.Hidden_Button.value == \"TMD\" ) {		form1.action=\"444.jsp\";		form1.submit();	}	else {		form1.action=\"0401.jsp\"; form1.submit(); 	} } ";
			sHtml += " function menu5() { parent.location.href=\"../../../second.jsp\"  } ";
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}

	public void Showcg001_0101(HttpServletResponse response, JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function menu1() { form1.action=\"0101.jsp\"; form1.submit(); } ";
			sHtml += " function href() {  document.form1.action=\"0100.jsp\";  document.form1.submit(); } ";
			sHtml += " function Purchase() { ";
			sHtml += " if(document.form1.textfield1.value == \"\" ) {  alert (\"必须输入单号\");  document.form1.textfield1.focus(); 	return false; } ";
			sHtml += " if(!CmcIsLetter(document.form1.textfield1.value)) {  document.form1.textfield1.focus(); 	return false; } ";
			//sHtml += " if(checkNumCanEmpty(document.form1.textfield1.value)==false) {  alert (\"单号必须输入数字\");  document.form1.textfield1.focus(); 	return false;	}";
			sHtml += " if(document.form1.textfield2.value == \"\" ) {	   alert (\"必须输入到货仓库\");	   document.form1.textfield2.focus();		return false;	}	";
			sHtml += " if(document.form1.textfield3.value == \"\" ) {	   alert (\"必须输入供货商\");	   document.form1.textfield3.focus();		return false;	}	";
			sHtml += " if(document.form1.textfield4.value == \"\" ) {	   alert (\"必须输入到货日期\");	   document.form1.textfield4.focus();		return false;	}	";
			sHtml += " if(!checkDate(document.form1.textfield4.value)){		document.form1.textfield4.focus();			return false;		}	";
			//sHtml += " if(document.form1.textfield5.value == \"\" ) {	   alert (\"必须输入合同号\");	   document.form1.textfield5.focus();		return false;	} ";
			sHtml += " if(document.form1.textfield7.value == \"\" ) {	   alert (\"必须输入采购总量\");	   document.form1.textfield7.focus();		return false;	}";
			sHtml += " if(checkNumCanEmpty(document.form1.textfield7.value)==false) {	   alert (\"采购总量必须输入数字\");	   document.form1.textfield7.focus();		return false; }	 ";
			sHtml += " if(!CmcIsLargeThanZero(document.form1.textfield7.value)) {	   alert (\"采购总量不可以为负数\");	   document.form1.textfield7.focus();		return false;	}";
			sHtml += " if(document.form1.textfield8.value == \"\" ) {   alert (\"必须输入采购总金额\");	   document.form1.textfield8.focus();		return false;	}";
			sHtml += " if(checkNumCanEmpty(document.form1.textfield8.value)==false) {	   alert (\"采购总金额必须输入数字\");	   document.form1.textfield8.focus();		return false;	}	 ";
			sHtml += " if(!CmcIsLargeThanZero(document.form1.textfield8.value)) {   alert (\"采购总金额不可以为负数\");	   document.form1.textfield8.focus();		return false;	}";
			sHtml += " return true; }";
			sHtml += " function fNextStep(a) {   if ( Purchase() ) {      submitform(a);      }      }";
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}	
	
	public void Showcg001_4444(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function menu1() { form1.action=\"4444.jsp\"; form1.submit(); } ";
			sHtml += " function href() {  document.form1.action=\"0100.jsp\";  document.form1.submit(); } ";
			sHtml += " function Purchase() { ";
			sHtml += " if(document.form1.textfield1.value == \"\" ) {  alert (\"必须输入单号\");  document.form1.textfield1.focus(); 	return false; } ";
			sHtml += " if(!CmcIsLetter(document.form1.textfield1.value)) {  document.form1.textfield1.focus(); 	return false; } ";
			//sHtml += " if(checkNumCanEmpty(document.form1.textfield1.value)==false) {  alert (\"单号必须输入数字\");  document.form1.textfield1.focus(); 	return false;	}";
			sHtml += " if(document.form1.textfield2.value == \"\" ) {	   alert (\"必须输入到货仓库\");	   document.form1.textfield2.focus();		return false;	}	";
			sHtml += " if(document.form1.textfield3.value == \"\" ) {	   alert (\"必须输入供货商\");	   document.form1.textfield3.focus();		return false;	}	";
			sHtml += " if(document.form1.textfield4.value == \"\" ) {	   alert (\"必须输入到货日期\");	   document.form1.textfield4.focus();		return false;	}	";
			sHtml += " if(!checkDate(document.form1.textfield4.value)){		document.form1.textfield4.focus();			return false;		}	";
			//sHtml += " if(document.form1.textfield5.value == \"\" ) {	   alert (\"必须输入合同号\");	   document.form1.textfield5.focus();		return false;	} ";
			sHtml += " if(document.form1.textfield7.value == \"\" ) {	   alert (\"必须输入采购总量\");	   document.form1.textfield7.focus();		return false;	}";
			sHtml += " if(checkNumCanEmpty(document.form1.textfield7.value)==false) {	   alert (\"采购总量必须输入数字\");	   document.form1.textfield7.focus();		return false; }	 ";
			sHtml += " if(!CmcIsLargeThanZero(document.form1.textfield7.value)) {	   alert (\"采购总量不可以为负数\");	   document.form1.textfield7.focus();		return false;	}";
			sHtml += " if(document.form1.textfield8.value == \"\" ) {   alert (\"必须输入采购总金额\");	   document.form1.textfield8.focus();		return false;	}";
			sHtml += " if(checkNumCanEmpty(document.form1.textfield8.value)==false) {	   alert (\"采购总金额必须输入数字\");	   document.form1.textfield8.focus();		return false;	}	 ";
			sHtml += " if(!CmcIsLargeThanZero(document.form1.textfield8.value)) {   alert (\"采购总金额不可以为负数\");	   document.form1.textfield8.focus();		return false;	}";
			sHtml += " return true; }";
			sHtml += " function fNextStep(a) {   if ( Purchase() ) {      submitform(a);      }      }";
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}		
	
	public void Showcg001_0201(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function fNextStep(a) {    document.form1.action=a;    document.form1.submit(); } ";
			sHtml += " function back(a) { document.form1.action=a; document.form1.submit(); } ";
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}	
	
	public void Showcg001_01010324(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function Purchase() { ";
			sHtml += " if(document.form1.class_id.value == \"\" ) {	   alert (\"必须输入品类号\");	   document.form1.class_id.focus();		return false;	} ";
			//sHtml += " if(!fillspace()) {	 document.form1.class_id.focus();		return false;	} ";
			sHtml += " if(document.form1.class_id.value.length != 15 ) {  alert (\"非法的品类号\");	   document.form1.class_id.focus();		return false;	} ";
			sHtml += " if(document.form1.quantity.value == \"\" ) {	   alert (\"必须输入数量\");	   document.form1.quantity.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.quantity.value)==false) {	   alert (\"数量必须输入数字\");	   document.form1.quantity.focus();		return false;	}	 ";
			sHtml += " if(!CmcIsLargeThanZero(document.form1.quantity.value)) {	   alert (\"数量不可以为负数\");	   document.form1.quantity.focus();		return false;	}	 ";
			sHtml += " if(document.form1.sin_price.value == \"\" ) {	   alert (\"必须输入单价\");	   document.form1.sin_price.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.sin_price.value)==false) {	   alert (\"单价必须输入数字\");	   document.form1.sin_price.focus();		return false;	}		 ";
			sHtml += " if(!CmcIsLargeThanZero(document.form1.sin_price.value)) {	   alert (\"单价不可以为负数\");	   document.form1.sin_price.focus();		return false;	}		 ";
			//sHtml += " if(document.form1.protect_price.value == \"\" ) {	   alert (\"必须输入价格保护\");	   document.form1.protect_price.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.protect_price.value)==false) {	   alert (\"价格保护必须输入数字\");	   document.form1.protect_price.focus();		return false;	}			 ";
			sHtml += " if(document.form1.protect_price.value!=\"\" && !CmcIsLargeThanZero(document.form1.protect_price.value)) {	   alert (\"价格保护不可以为负数\");	   document.form1.protect_price.focus();		return false;	}			 ";
			//sHtml += " if(document.form1.account_date.value == \"\" ) {	   alert (\"必须输入帐期\");	   document.form1.account_date.focus();		return false;	}  ";
			//sHtml += " if(document.form1.account_date.value != \"\" && !checkDate(document.form1.account_date.value)){		document.form1.account_date.focus();			return false;		}  ";			
			sHtml += " if(checkNumCanEmpty(document.form1.account_date.value)==false) {	   alert (\"帐期必须输入天数\");	   document.form1.account_date.focus();		return false;	}			 ";
			sHtml += " if(document.form1.account_date.value!=\"\" && !CmcIsLargeThanZero(document.form1.account_date.value)) {	   alert (\"帐期不可以为负数\");	   document.form1.account_date.focus();		return false;	}			 ";
			//sHtml += " if(document.form1.validdate.value == \"\" ) {	   alert (\"必须输入有效期\");	   document.form1.validdate.focus();		return false;	} ";
			//sHtml += " if(document.form1.validdate.value != \"\" && !checkDate(document.form1.validdate.value)){		document.form1.validdate.focus();			return false;		}  ";			
			sHtml += " if(checkNumCanEmpty(document.form1.validdate.value)==false) {	   alert (\"有效期必须输入天数\");	   document.form1.validdate.focus();		return false;	}				 ";
			sHtml += " if(document.form1.validdate.value!= \"\" && !CmcIsLargeThanZero(document.form1.validdate.value)) {	   alert (\"有效期不可以为负数\");	   document.form1.validdate.focus();		return false;	}				 ";
			sHtml += " return true; } function CheckAll(form) { var hidden_value=\'\';  for (var i=0;i<form.elements.length;i++) {    var e = form.elements[i];";
			sHtml += " if (e.name.substring(0,5) == \'check\') {  e.checked = form.chkall.checked; }   if (e.name.substring(0,5) == \'check\' && e.checked) { hidden_value = e.value + \'||\' +  hidden_value;  }    ";
			sHtml += "   }  document.form1.Hidden_Check.value = hidden_value; } ";
			sHtml += " function check() { var hidden_value=\'\';  for (var i=0;i<form1.elements.length;i++){    var e = form1.elements[i]; ";
			sHtml += " if (e.name.substring(0,5) == \'check\' && e.checked){       hidden_value = e.value + \'||\' +  hidden_value;    } ";
			sHtml += "  }  document.form1.Hidden_Check.value = hidden_value; } ";
			sHtml += " function press_add() {   if ( Purchase() ) {		document.form1.Hidden_Button.value = \"add\";		document.form1.action=\"01010324.jsp\";		document.form1.submit();   }      } ";
			sHtml += " function press_delete() { var num=0;   for(var i=0;i<form1.elements.length;i++) {    if ((form1.elements[i].checked) && (form1.elements[i].name != \"chkall\")){      num+=1;   }} ";
			sHtml += " if(num==0 ){   alert(\"您最少要选择一个才能删除!\") }else {  if (confirm(\"您选择了删除\"+num+\"个记录?\")) { ";
			sHtml += " document.form1.Hidden_Button.value = \"delete\";    document.form1.action=\"01010324.jsp\";    document.form1.submit(); }}} ";
			sHtml += " function fNextStep(a) {    document.form1.action=a;    document.form1.submit(); } ";
			sHtml += " function fPrevStep(a) {    document.form1.Hidden_Button.value = \"Modify\";    document.form1.action=a;    document.form1.submit();} ";
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}	
		
	public void Showcg001_444477(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function Purchase() { ";
			sHtml += " if(document.form1.class_id.value == \"\" ) {	   alert (\"必须输入品类号\");	   document.form1.class_id.focus();		return false;	} ";
			//sHtml += " if(!fillspace()) {	 document.form1.class_id.focus();		return false;	} ";
			sHtml += " if(document.form1.class_id.value.length != 15 ) {  alert (\"非法的品类号\");	   document.form1.class_id.focus();		return false;	} ";
			sHtml += " if(document.form1.quantity.value == \"\" ) {	   alert (\"必须输入数量\");	   document.form1.quantity.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.quantity.value)==false) {	   alert (\"数量必须输入数字\");	   document.form1.quantity.focus();		return false;	}	 ";
			sHtml += " if(!CmcIsLargeThanZero(document.form1.quantity.value)) {	   alert (\"数量不可以为负数\");	   document.form1.quantity.focus();		return false;	}	 ";
			sHtml += " if(document.form1.sin_price.value == \"\" ) {	   alert (\"必须输入单价\");	   document.form1.sin_price.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.sin_price.value)==false) {	   alert (\"单价必须输入数字\");	   document.form1.sin_price.focus();		return false;	}		 ";
			sHtml += " if(!CmcIsLargeThanZero(document.form1.sin_price.value)) {	   alert (\"单价不可以为负数\");	   document.form1.sin_price.focus();		return false;	}		 ";
			//sHtml += " if(document.form1.protect_price.value == \"\" ) {	   alert (\"必须输入价格保护\");	   document.form1.protect_price.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.protect_price.value)==false) {	   alert (\"价格保护必须输入数字\");	   document.form1.protect_price.focus();		return false;	}			 ";
			sHtml += " if(document.form1.protect_price.value!=\"\" && !CmcIsLargeThanZero(document.form1.protect_price.value)) {	   alert (\"价格保护不可以为负数\");	   document.form1.protect_price.focus();		return false;	}			 ";
			//sHtml += " if(document.form1.account_date.value == \"\" ) {	   alert (\"必须输入帐期\");	   document.form1.account_date.focus();		return false;	}  ";
			//sHtml += " if(document.form1.account_date.value != \"\" && !checkDate(document.form1.account_date.value)){		document.form1.account_date.focus();			return false;		}  ";			
			sHtml += " if(checkNumCanEmpty(document.form1.account_date.value)==false) {	   alert (\"帐期必须输入天数\");	   document.form1.account_date.focus();		return false;	}			 ";
			sHtml += " if(document.form1.account_date.value!=\"\" && !CmcIsLargeThanZero(document.form1.account_date.value)) {	   alert (\"帐期不可以为负数\");	   document.form1.account_date.focus();		return false;	}			 ";
			//sHtml += " if(document.form1.validdate.value == \"\" ) {	   alert (\"必须输入有效期\");	   document.form1.validdate.focus();		return false;	} ";
			//sHtml += " if(document.form1.validdate.value != \"\" && !checkDate(document.form1.validdate.value)){		document.form1.validdate.focus();			return false;		}  ";			
			sHtml += " if(checkNumCanEmpty(document.form1.validdate.value)==false) {	   alert (\"有效期必须输入天数\");	   document.form1.validdate.focus();		return false;	}				 ";
			sHtml += " if(document.form1.validdate.value!= \"\" && !CmcIsLargeThanZero(document.form1.validdate.value)) {	   alert (\"有效期不可以为负数\");	   document.form1.validdate.focus();		return false;	}				 ";
			sHtml += " return true; } function CheckAll(form) { var hidden_value=\'\';  for (var i=0;i<form.elements.length;i++) {    var e = form.elements[i];";
			sHtml += " if (e.name.substring(0,5) == \'check\') {  e.checked = form.chkall.checked; }   if (e.name.substring(0,5) == \'check\' && e.checked) { hidden_value = e.value + \'||\' +  hidden_value;  }    ";
			sHtml += "   }  document.form1.Hidden_Check.value = hidden_value; } ";
			sHtml += " function check() { var hidden_value=\'\';  for (var i=0;i<form1.elements.length;i++){    var e = form1.elements[i]; ";
			sHtml += " if (e.name.substring(0,5) == \'check\' && e.checked){       hidden_value = e.value + \'||\' +  hidden_value;    } ";
			sHtml += "  }  document.form1.Hidden_Check.value = hidden_value; } ";
			sHtml += " function press_add() {   if ( Purchase() ) {		document.form1.Hidden_Button.value = \"add\";		document.form1.action=\"444477.jsp\";		document.form1.submit();   }      } ";
			sHtml += " function press_delete() { var num=0;   for(var i=0;i<form1.elements.length;i++) {    if ((form1.elements[i].checked) && (form1.elements[i].name != \"chkall\")){      num+=1;   }} ";
			sHtml += " if(num==0 ){   alert(\"您最少要选择一个才能删除!\") }else {  if (confirm(\"您选择了删除\"+num+\"个记录?\")) { ";
			sHtml += " document.form1.Hidden_Button.value = \"delete\";    document.form1.action=\"444477.jsp\";    document.form1.submit(); }}} ";
			sHtml += " function press_update(){ var num=0; for(var i=0;i<form1.elements.length;i++){    if ((form1.elements[i].checked) && (form1.elements[i].name != \"chkall\")){      num+=1;   } } if(num==0 || num>1){   alert(\"您只能请选择一个进行编缉!\"); } else {   document.form1.Hidden_Button.value = \"update\";   document.form1.action=\"444474.jsp\";   document.form1.submit();}} ";			
			sHtml += " function fNextStep(a) {    document.form1.action=a;    document.form1.submit(); } ";
			sHtml += " function fPrevStep(a) {    document.form1.Hidden_Button.value = \"Modify\";    document.form1.action=a;    document.form1.submit();} ";
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}	
		
	public void Show_fNextPrevBackHref(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function fNextStep(a) {    document.form1.action=a;    document.form1.submit(); } ";
			sHtml += " function fPrevStep(a) {    document.form1.action=a;    document.form1.submit();  } ";
			sHtml += " function back(a) { document.form1.action=a;  document.form1.submit(); } ";
			sHtml += " function href(a) {  document.form1.action=a;  document.form1.submit(); } ";
			sHtml += " function fChkNextStep(a) {    document.form1.action=a;    document.form1.submit(); } ";			
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}			
	
	public void Show_fChkNextStep(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";
			
			sHtml = "<script language=javascript>";
			sHtml += " function fChkNextStep(a) {   check();  document.form1.action=a;    document.form1.submit(); } ";			
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}				

	public void Show_fCheckAllValid(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";
			
			sHtml = "<script language=javascript>";
			sHtml += " function fCheckAllValid(a) {   check();  CheckAllValid2(a);  } ";		
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}				

	public void Show_fsCheckAllValid(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";
			
			sHtml = "<script language=javascript>";
			sHtml += " function fsCheckAllValid(a) {	var num=0;	for(var i=0;i<form1.elements.length;i++){  	 if ((form1.elements[i].checked) && (form1.elements[i].name != \"chkall\")){    	  num+=1;  	}	}	if(num==0 ){  	 alert(\"您最少要选择一个才能更新!\");	}else { 	if (confirm(\"您选择了更新\"+num+\"个记录?\")){  	  document.form1.Hidden_Button.value = \"myupdate\";  	  check();    	  CheckAllValid(a); 	}	}}	 ";		
			//sHtml += " function fsCheckAllValid(a) {	var num=0;	for(var i=0;i<form1.elements.length;i++){  	 if ((form1.elements[i].checked) && (form1.elements[i].name != \"chkall\")){    	  num+=1;  	}	}	if(num==0 || num>1 ){  	 alert(\"您只能选择一个才能更新!\");	}else { 	if (confirm(\"您选择了更新\"+num+\"个记录?\")){  	  document.form1.Hidden_Button.value = \"myupdate\";  	  check();    	  CheckAllValid(a); 	}	}}	 ";
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}		

	public void Showcg001_010401(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function fNextStep(a) {    document.form1.action=a;    document.form1.submit(); } ";
			sHtml += " function back(a) { document.form1.action=a; document.form1.submit(); } ";
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}		
	
	public void Show_Turnto(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function turnto(a) { document.form1.action=a; 	document.form1.submit(); } ";
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}			

	public void Showcg001_010403(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function Purchase() { ";
			sHtml += " if(document.form1.class_id.value == \"\" ) {	   alert (\"必须输入品类号\");	   document.form1.class_id.focus();		return false;	} ";
			sHtml += " if(document.form1.quantity.value == \"\" ) {	   alert (\"必须输入数量\");	   document.form1.quantity.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.quantity.value)==false) {	   alert (\"数量必须输入数字\");	   document.form1.quantity.focus();		return false;	}	 ";
			sHtml += " if(document.form1.sin_price.value == \"\" ) {	   alert (\"必须输入单价\");	   document.form1.sin_price.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.sin_price.value)==false) {	   alert (\"单价必须输入数字\");	   document.form1.sin_price.focus();		return false;	}		 ";
			sHtml += " if(document.form1.protect_price.value == \"\" ) {	   alert (\"必须输入价格保护\");	   document.form1.protect_price.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.protect_price.value)==false) {	   alert (\"价格保护必须输入数字\");	   document.form1.protect_price.focus();		return false;	}			 ";
			sHtml += " if(document.form1.account_date.value == \"\" ) {	   alert (\"必须输入帐期\");	   document.form1.account_date.focus();		return false;	}  ";
			sHtml += " if(!checkDate(document.form1.account_date.value)){		document.form1.account_date.focus();			return false;		}  ";
			sHtml += " if(document.form1.validdate.value == \"\" ) {	   alert (\"必须输入有效期\");	   document.form1.validdate.focus();		return false;	} ";
			sHtml += " if(!checkDate(document.form1.validdate.value)){		document.form1.validdate.focus();			return false;		}  ";			
			sHtml += " return true; }";
			sHtml += " function fNextStep(a) {   if ( Purchase() ) {      submitform(a);      }      }";			
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}		

	public void Showcg001_444474(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function Purchase() { ";
			//sHtml += " if(document.form1.class_id.value == \"\" ) {	   alert (\"必须输入品类号\");	   document.form1.class_id.focus();		return false;	} ";
			//sHtml += " if(document.form1.quantity.value == \"\" ) {	   alert (\"必须输入数量\");	   document.form1.quantity.focus();		return false;	}	 ";
			//sHtml += " if(checkNumCanEmpty(document.form1.quantity.value)==false) {	   alert (\"数量必须输入数字\");	   document.form1.quantity.focus();		return false;	}	 ";
			//sHtml += " if(document.form1.sin_price.value == \"\" ) {	   alert (\"必须输入单价\");	   document.form1.sin_price.focus();		return false;	}	 ";
			//sHtml += " if(checkNumCanEmpty(document.form1.sin_price.value)==false) {	   alert (\"单价必须输入数字\");	   document.form1.sin_price.focus();		return false;	}		 ";
			//sHtml += " if(document.form1.protect_price.value == \"\" ) {	   alert (\"必须输入价格保护\");	   document.form1.protect_price.focus();		return false;	}	 ";
			//sHtml += " if(checkNumCanEmpty(document.form1.protect_price.value)==false) {	   alert (\"价格保护必须输入数字\");	   document.form1.protect_price.focus();		return false;	}			 ";
			//sHtml += " if(document.form1.account_date.value == \"\" ) {	   alert (\"必须输入帐期\");	   document.form1.account_date.focus();		return false;	}  ";
			//sHtml += " if(!checkDate(document.form1.account_date.value)){		document.form1.account_date.focus();			return false;		}  ";
			//sHtml += " if(document.form1.validdate.value == \"\" ) {	   alert (\"必须输入有效期\");	   document.form1.validdate.focus();		return false;	} ";
			//sHtml += " if(!checkDate(document.form1.validdate.value)){		document.form1.validdate.focus();			return false;		}  ";			
			sHtml += " if(document.form1.class_id.value == \"\" ) {	   alert (\"必须输入品类号\");	   document.form1.class_id.focus();		return false;	} ";
			sHtml += " if(document.form1.class_id.value.length != 15 ) {  alert (\"非法的品类号\");	   document.form1.class_id.focus();		return false;	} ";
			sHtml += " if(document.form1.quantity.value == \"\" ) {	   alert (\"必须输入数量\");	   document.form1.quantity.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.quantity.value)==false) {	   alert (\"数量必须输入数字\");	   document.form1.quantity.focus();		return false;	}	 ";
			sHtml += " if(!CmcIsLargeThanZero(document.form1.quantity.value)) {	   alert (\"数量不可以为负数\");	   document.form1.quantity.focus();		return false;	}	 ";
			sHtml += " if(document.form1.sin_price.value == \"\" ) {	   alert (\"必须输入单价\");	   document.form1.sin_price.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.sin_price.value)==false) {	   alert (\"单价必须输入数字\");	   document.form1.sin_price.focus();		return false;	}		 ";
			sHtml += " if(!CmcIsLargeThanZero(document.form1.sin_price.value)) {	   alert (\"单价不可以为负数\");	   document.form1.sin_price.focus();		return false;	}		 ";
			//sHtml += " if(document.form1.protect_price.value == \"\" ) {	   alert (\"必须输入价格保护\");	   document.form1.protect_price.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.protect_price.value)==false) {	   alert (\"价格保护必须输入数字\");	   document.form1.protect_price.focus();		return false;	}			 ";
			//sHtml += " if(document.form1.account_date.value == \"\" ) {	   alert (\"必须输入帐期\");	   document.form1.account_date.focus();		return false;	}  ";
			//sHtml += " if(document.form1.account_date.value != \"\" && !checkDate(document.form1.account_date.value)){		document.form1.account_date.focus();			return false;		}  ";			
			sHtml += " if(checkNumCanEmpty(document.form1.account_date.value)==false) {	   alert (\"帐期必须输入天数\");	   document.form1.account_date.focus();		return false;	}			 ";
			//sHtml += " if(document.form1.validdate.value == \"\" ) {	   alert (\"必须输入有效期\");	   document.form1.validdate.focus();		return false;	} ";
			//sHtml += " if(document.form1.validdate.value != \"\" && !checkDate(document.form1.validdate.value)){		document.form1.validdate.focus();			return false;		}  ";			
			sHtml += " if(checkNumCanEmpty(document.form1.validdate.value)==false) {	   alert (\"有效期必须输入天数\");	   document.form1.validdate.focus();		return false;	}				 ";			
			sHtml += " return true; }";
			sHtml += " function fNextStep(a) {   if ( Purchase() ) {      submitform(a);      }      }";			
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}		
	
	public void Showcg002_0101(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function Purchase() { ";
			sHtml += " if(document.form1.SALE_PLAN_SN.value == \"\" ) {  alert (\"必须输入计划编号\");  document.form1.SALE_PLAN_SN.focus(); 	return false; } ";
			sHtml += " if(!CmcIsLetter(document.form1.SALE_PLAN_SN.value)) {  document.form1.SALE_PLAN_SN.focus(); 	return false; } ";
			//sHtml += " if(document.form1.SALE_PLAN_UNITPRICE.value == \"\" ) {	   alert (\"必须输入售价\");	   document.form1.SALE_PLAN_UNITPRICE.focus();		return false;	}	";
			sHtml += " if(document.form1.SALE_PLAN_UNITPRICE.value != \"\" && checkNumCanEmpty(document.form1.SALE_PLAN_UNITPRICE.value)==false) {  alert (\"售价必须输入数字\");  document.form1.SALE_PLAN_UNITPRICE.focus(); 	return false;	}";
		  sHtml += " if(document.form1.SALE_PLAN_UNITPRICE.value != \"\" && !CmcIsLargeThanZero(document.form1.SALE_PLAN_UNITPRICE.value)) {	   alert (\"售价不可以为负数\");	   document.form1.SALE_PLAN_UNITPRICE.focus();		return false;	}	";
			sHtml += " if(document.form1.SALE_PLAN_START_DATE.value == \"\" ) {	   alert (\"必须输入开始时间\");	   document.form1.SALE_PLAN_START_DATE.focus();		return false;	}	";
			sHtml += " if(!checkDate(document.form1.SALE_PLAN_START_DATE.value)){		document.form1.SALE_PLAN_START_DATE.focus();			return false;		}	";
			sHtml += " if(document.form1.SALE_PLAN_END_DATE.value != \"\" ) {  if(!checkDate(document.form1.SALE_PLAN_END_DATE.value)){		document.form1.SALE_PLAN_END_DATE.focus();			return false;		} }	";
			sHtml += " if(document.form1.SALE_PLAN_END_DATE.value != \"\" ) {  if(!CmcIsDateALargeThanB(document.form1.SALE_PLAN_END_DATE.value, document.form1.SALE_PLAN_START_DATE.value)){		alert (\"结束时间不可以比开始时间早\");	 document.form1.SALE_PLAN_END_DATE.focus();			return false;		} }	";			
			//sHtml += " if(document.form1.SALE_PLAN_LOW_PRICE.value == \"\" ) {	   alert (\"必须输入最低下限\");	   document.form1.SALE_PLAN_LOW_PRICE.focus();		return false;	}	";
			sHtml += " if(document.form1.SALE_PLAN_LOW_PRICE.value != \"\" && checkNumCanEmpty(document.form1.SALE_PLAN_LOW_PRICE.value)==false) {  alert (\"最低下限必须输入数字\");  document.form1.SALE_PLAN_LOW_PRICE.focus(); 	return false;	}";			
      sHtml += " if(document.form1.SALE_PLAN_LOW_PRICE.value != \"\" && !CmcIsLargeThanZero(document.form1.SALE_PLAN_LOW_PRICE.value)) {  alert (\"最低下限不可以为负数\");  document.form1.SALE_PLAN_LOW_PRICE.focus(); 	return false;	}";			
			//sHtml += " if(document.form1.SALE_PLAN_HIGH_PRICE.value == \"\" ) {	   alert (\"必须输入最高上限\");	   document.form1.SALE_PLAN_HIGH_PRICE.focus();		return false;	}	";
			sHtml += " if(document.form1.SALE_PLAN_HIGH_PRICE.value != \"\" && checkNumCanEmpty(document.form1.SALE_PLAN_HIGH_PRICE.value)==false) {  alert (\"最高上限必须输入数字\");  document.form1.SALE_PLAN_HIGH_PRICE.focus(); 	return false;	}";						
			sHtml += " if(document.form1.SALE_PLAN_HIGH_PRICE.value != \"\" && !CmcIsLargeThanZero(document.form1.SALE_PLAN_HIGH_PRICE.value)) {  alert (\"最高上限不可以为负数\");  document.form1.SALE_PLAN_HIGH_PRICE.focus(); 	return false;	}";						
			sHtml += " if(document.form1.SALE_PLAN_LOW_PRICE.value != \"\" && document.form1.SALE_PLAN_HIGH_PRICE.value != \"\" && !CmcIsFloatALargeThanB(document.form1.SALE_PLAN_HIGH_PRICE.value, document.form1.SALE_PLAN_LOW_PRICE.value)) {  alert (\"最高上限不可以小于最低下限\");  document.form1.SALE_PLAN_HIGH_PRICE.focus(); 	return false;	}";						
			sHtml += " if(document.form1.SALE_PLAN_UNITPRICE.value != \"\" && document.form1.SALE_PLAN_HIGH_PRICE.value != \"\" && !CmcIsFloatALargeThanB(document.form1.SALE_PLAN_HIGH_PRICE.value, document.form1.SALE_PLAN_UNITPRICE.value)) {  alert (\"最高上限不可以小于售价\");  document.form1.SALE_PLAN_HIGH_PRICE.focus(); 	return false;	}";						
			sHtml += " if(document.form1.SALE_PLAN_UNITPRICE.value != \"\" && document.form1.SALE_PLAN_LOW_PRICE.value != \"\" && !CmcIsFloatALargeThanB(document.form1.SALE_PLAN_UNITPRICE.value, document.form1.SALE_PLAN_LOW_PRICE.value)) {  alert (\"售价不可以小于最低下限\");  document.form1.SALE_PLAN_UNITPRICE.focus(); 	return false;	}";						
			sHtml += " if(checkNumCanEmpty(document.form1.JIE_SUAN_JIA.value)==false) {  alert (\"结算价必须输入数字\");  document.form1.JIE_SUAN_JIA.focus(); 	return false;	}";
			sHtml += " if(document.form1.JIE_SUAN_JIA.value!= \"\" ){ if(!CmcIsLargeThanZero(document.form1.JIE_SUAN_JIA.value)) {  alert (\"结算价不可以为负数\");  document.form1.JIE_SUAN_JIA.focus(); 	return false;	} }";
			sHtml += " if(document.form1.JIE_SUAN_JIA.value!= \"\" && document.form1.SALE_PLAN_UNITPRICE.value != \"\") { if(!CmcIsFloatALargeThanB(document.form1.SALE_PLAN_UNITPRICE.value, document.form1.JIE_SUAN_JIA.value)) {  alert (\"结算价不可以大于售价\");  document.form1.JIE_SUAN_JIA.focus(); 	return false;	} }";
			sHtml += " if(checkNumCanEmpty(document.form1.SALE_PLAN_DISCOUNT_MONEY.value)==false) {  alert (\"折扣必须输入数字\");  document.form1.SALE_PLAN_DISCOUNT_MONEY.focus(); 	return false;	}";
			sHtml += " if(document.form1.SALE_PLAN_DISCOUNT_MONEY.value!= \"\" ) { if(!CmcIsLargeThanZero(document.form1.SALE_PLAN_DISCOUNT_MONEY.value)) {  alert (\"折扣不可以为负数\");  document.form1.SALE_PLAN_DISCOUNT_MONEY.focus(); 	return false;	} }";
			sHtml += " if(document.form1.SALE_PLAN_DISCOUNT_MONEY.value!= \"\" && document.form1.SALE_PLAN_UNITPRICE.value != \"\") { if(!CmcIsFloatALargeThanB(document.form1.SALE_PLAN_UNITPRICE.value, document.form1.SALE_PLAN_DISCOUNT_MONEY.value)) {  alert (\"折扣不可以大于售价\");  document.form1.SALE_PLAN_DISCOUNT_MONEY.focus(); 	return false;	} }";
			sHtml += " if(checkNumCanEmpty(document.form1.SALE_PLAN_DISCOUNT_RATE.value)==false) {  alert (\"折扣率必须输入数字\");  document.form1.SALE_PLAN_DISCOUNT_RATE.focus(); 	return false;	}";
			sHtml += " if(document.form1.SALE_PLAN_DISCOUNT_RATE.value!= \"\" ) { if(!CmcIsLargeThanZero(document.form1.SALE_PLAN_DISCOUNT_RATE.value)) {  alert (\"折扣率不可以为负数\");  document.form1.SALE_PLAN_DISCOUNT_RATE.focus(); 	return false;	} }";
			sHtml += " if(document.form1.SALE_PLAN_DISCOUNT_RATE.value!= \"\") { if(!CmcIsFloatBetweenOneAndZero(document.form1.SALE_PLAN_DISCOUNT_RATE.value)) {  alert (\"折扣率必须输入小数\");  document.form1.SALE_PLAN_DISCOUNT_RATE.focus(); 	return false;	} }";
			sHtml += " if(checkNumCanEmpty(document.form1.ZUI_DI_ZHE_KOU.value)==false) {  alert (\"最高折扣必须输入数字\");  document.form1.ZUI_DI_ZHE_KOU.focus(); 	return false;	}";
      sHtml += " if(document.form1.ZUI_DI_ZHE_KOU.value!= \"\") { if(!CmcIsLargeThanZero(document.form1.ZUI_DI_ZHE_KOU.value)) {  alert (\"最高折扣不可以为负数\");  document.form1.ZUI_DI_ZHE_KOU.focus(); 	return false;	} }";
      sHtml += " if(document.form1.ZUI_DI_ZHE_KOU.value!= \"\") { if(!CmcIsFloatBetweenOneAndZero(document.form1.ZUI_DI_ZHE_KOU.value)) {  alert (\"最高折扣必须输入小数\");  document.form1.ZUI_DI_ZHE_KOU.focus(); 	return false;	} }";
      sHtml += " if(document.form1.ZUI_DI_ZHE_KOU.value!= \"\" && document.form1.SALE_PLAN_DISCOUNT_RATE.value!= \"\") { if(!CmcIsFloatALargeThanB(document.form1.SALE_PLAN_DISCOUNT_RATE.value, document.form1.ZUI_DI_ZHE_KOU.value)) {  alert (\"折扣率不可以小于最高折扣\");  document.form1.ZUI_DI_ZHE_KOU.focus(); 	return false;	} }";			
      sHtml += " return true; }";			
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}		
	
	public void Showcg002_0202(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function Purchase() { ";
			sHtml += " if(document.form1.SALE_PLAN_SN.value == \"\" ) {  alert (\"必须输入计划编号\");  document.form1.SALE_PLAN_SN.focus(); 	return false; } ";
			sHtml += " if(!CmcIsLetter(document.form1.SALE_PLAN_SN.value)) {  document.form1.SALE_PLAN_SN.focus(); 	return false; } ";
			//sHtml += " if(document.form1.SALE_PLAN_UNITPRICE.value == \"\" ) {	   alert (\"必须输入售价\");	   document.form1.SALE_PLAN_UNITPRICE.focus();		return false;	}	";
			sHtml += " if(document.form1.SALE_PLAN_UNITPRICE.value != \"\" && checkNumCanEmpty(document.form1.SALE_PLAN_UNITPRICE.value)==false) {  alert (\"售价必须输入数字\");  document.form1.SALE_PLAN_UNITPRICE.focus(); 	return false;	}";
		  sHtml += " if(document.form1.SALE_PLAN_UNITPRICE.value != \"\" && !CmcIsLargeThanZero(document.form1.SALE_PLAN_UNITPRICE.value)) {	   alert (\"售价不可以为负数\");	   document.form1.SALE_PLAN_UNITPRICE.focus();		return false;	}	";
			sHtml += " if(document.form1.SALE_PLAN_START_DATE.value == \"\" ) {	   alert (\"必须输入开始时间\");	   document.form1.SALE_PLAN_START_DATE.focus();		return false;	}	";
			sHtml += " if(!checkDate(document.form1.SALE_PLAN_START_DATE.value)){		document.form1.SALE_PLAN_START_DATE.focus();			return false;		}	";
			sHtml += " if(document.form1.SALE_PLAN_END_DATE.value != \"\" ) {  if(!checkDate(document.form1.SALE_PLAN_END_DATE.value)){		document.form1.SALE_PLAN_END_DATE.focus();			return false;		} }	";
			sHtml += " if(document.form1.SALE_PLAN_END_DATE.value != \"\" ) {  if(!CmcIsDateALargeThanB(document.form1.SALE_PLAN_END_DATE.value, document.form1.SALE_PLAN_START_DATE.value)){		alert (\"结束时间不可以比开始时间早\");	 document.form1.SALE_PLAN_END_DATE.focus();			return false;		} }	";			
			//sHtml += " if(document.form1.SALE_PLAN_LOW_PRICE.value == \"\" ) {	   alert (\"必须输入最低下限\");	   document.form1.SALE_PLAN_LOW_PRICE.focus();		return false;	}	";
			sHtml += " if(document.form1.SALE_PLAN_LOW_PRICE.value != \"\" && checkNumCanEmpty(document.form1.SALE_PLAN_LOW_PRICE.value)==false) {  alert (\"最低下限必须输入数字\");  document.form1.SALE_PLAN_LOW_PRICE.focus(); 	return false;	}";			
      sHtml += " if(document.form1.SALE_PLAN_LOW_PRICE.value != \"\" && !CmcIsLargeThanZero(document.form1.SALE_PLAN_LOW_PRICE.value)) {  alert (\"最低下限不可以为负数\");  document.form1.SALE_PLAN_LOW_PRICE.focus(); 	return false;	}";			
			//sHtml += " if(document.form1.SALE_PLAN_HIGH_PRICE.value == \"\" ) {	   alert (\"必须输入最高上限\");	   document.form1.SALE_PLAN_HIGH_PRICE.focus();		return false;	}	";
			sHtml += " if(document.form1.SALE_PLAN_HIGH_PRICE.value != \"\" && checkNumCanEmpty(document.form1.SALE_PLAN_HIGH_PRICE.value)==false) {  alert (\"最高上限必须输入数字\");  document.form1.SALE_PLAN_HIGH_PRICE.focus(); 	return false;	}";						
			sHtml += " if(document.form1.SALE_PLAN_HIGH_PRICE.value != \"\" && !CmcIsLargeThanZero(document.form1.SALE_PLAN_HIGH_PRICE.value)) {  alert (\"最高上限不可以为负数\");  document.form1.SALE_PLAN_HIGH_PRICE.focus(); 	return false;	}";						
			sHtml += " if(document.form1.SALE_PLAN_LOW_PRICE.value != \"\" && document.form1.SALE_PLAN_HIGH_PRICE.value != \"\" && !CmcIsFloatALargeThanB(document.form1.SALE_PLAN_HIGH_PRICE.value, document.form1.SALE_PLAN_LOW_PRICE.value)) {  alert (\"最高上限不可以小于最低下限\");  document.form1.SALE_PLAN_HIGH_PRICE.focus(); 	return false;	}";						
			sHtml += " if(document.form1.SALE_PLAN_UNITPRICE.value != \"\" && document.form1.SALE_PLAN_HIGH_PRICE.value != \"\" && !CmcIsFloatALargeThanB(document.form1.SALE_PLAN_HIGH_PRICE.value, document.form1.SALE_PLAN_UNITPRICE.value)) {  alert (\"最高上限不可以小于售价\");  document.form1.SALE_PLAN_HIGH_PRICE.focus(); 	return false;	}";						
			sHtml += " if(document.form1.SALE_PLAN_UNITPRICE.value != \"\" && document.form1.SALE_PLAN_LOW_PRICE.value != \"\" && !CmcIsFloatALargeThanB(document.form1.SALE_PLAN_UNITPRICE.value, document.form1.SALE_PLAN_LOW_PRICE.value)) {  alert (\"售价不可以小于最低下限\");  document.form1.SALE_PLAN_UNITPRICE.focus(); 	return false;	}";						
			sHtml += " if(checkNumCanEmpty(document.form1.JIE_SUAN_JIA.value)==false) {  alert (\"结算价必须输入数字\");  document.form1.JIE_SUAN_JIA.focus(); 	return false;	}";
			sHtml += " if(document.form1.JIE_SUAN_JIA.value!= \"\" ){ if(!CmcIsLargeThanZero(document.form1.JIE_SUAN_JIA.value)) {  alert (\"结算价不可以为负数\");  document.form1.JIE_SUAN_JIA.focus(); 	return false;	} }";
			sHtml += " if(document.form1.JIE_SUAN_JIA.value!= \"\" && document.form1.SALE_PLAN_UNITPRICE.value != \"\") { if(!CmcIsFloatALargeThanB(document.form1.SALE_PLAN_UNITPRICE.value, document.form1.JIE_SUAN_JIA.value)) {  alert (\"结算价不可以大于售价\");  document.form1.JIE_SUAN_JIA.focus(); 	return false;	} }";
			sHtml += " if(checkNumCanEmpty(document.form1.SALE_PLAN_DISCOUNT_MONEY.value)==false) {  alert (\"折扣必须输入数字\");  document.form1.SALE_PLAN_DISCOUNT_MONEY.focus(); 	return false;	}";
			sHtml += " if(document.form1.SALE_PLAN_DISCOUNT_MONEY.value!= \"\" ) { if(!CmcIsLargeThanZero(document.form1.SALE_PLAN_DISCOUNT_MONEY.value)) {  alert (\"折扣不可以为负数\");  document.form1.SALE_PLAN_DISCOUNT_MONEY.focus(); 	return false;	} }";
			sHtml += " if(document.form1.SALE_PLAN_DISCOUNT_MONEY.value!= \"\" && document.form1.SALE_PLAN_UNITPRICE.value != \"\") { if(!CmcIsFloatALargeThanB(document.form1.SALE_PLAN_UNITPRICE.value, document.form1.SALE_PLAN_DISCOUNT_MONEY.value)) {  alert (\"折扣不可以大于售价\");  document.form1.SALE_PLAN_DISCOUNT_MONEY.focus(); 	return false;	} }";
			sHtml += " if(checkNumCanEmpty(document.form1.SALE_PLAN_DISCOUNT_RATE.value)==false) {  alert (\"折扣率必须输入数字\");  document.form1.SALE_PLAN_DISCOUNT_RATE.focus(); 	return false;	}";
			sHtml += " if(document.form1.SALE_PLAN_DISCOUNT_RATE.value!= \"\" ) { if(!CmcIsLargeThanZero(document.form1.SALE_PLAN_DISCOUNT_RATE.value)) {  alert (\"折扣率不可以为负数\");  document.form1.SALE_PLAN_DISCOUNT_RATE.focus(); 	return false;	} }";
			sHtml += " if(document.form1.SALE_PLAN_DISCOUNT_RATE.value!= \"\") { if(!CmcIsFloatBetweenOneAndZero(document.form1.SALE_PLAN_DISCOUNT_RATE.value)) {  alert (\"折扣率必须输入小数\");  document.form1.SALE_PLAN_DISCOUNT_RATE.focus(); 	return false;	} }";
			sHtml += " if(checkNumCanEmpty(document.form1.ZUI_DI_ZHE_KOU.value)==false) {  alert (\"最高折扣必须输入数字\");  document.form1.ZUI_DI_ZHE_KOU.focus(); 	return false;	}";
      sHtml += " if(document.form1.ZUI_DI_ZHE_KOU.value!= \"\") { if(!CmcIsLargeThanZero(document.form1.ZUI_DI_ZHE_KOU.value)) {  alert (\"最高折扣不可以为负数\");  document.form1.ZUI_DI_ZHE_KOU.focus(); 	return false;	} }";
      sHtml += " if(document.form1.ZUI_DI_ZHE_KOU.value!= \"\") { if(!CmcIsFloatBetweenOneAndZero(document.form1.ZUI_DI_ZHE_KOU.value)) {  alert (\"最高折扣必须输入小数\");  document.form1.ZUI_DI_ZHE_KOU.focus(); 	return false;	} }";
      sHtml += " if(document.form1.ZUI_DI_ZHE_KOU.value!= \"\" && document.form1.SALE_PLAN_DISCOUNT_RATE.value!= \"\") { if(!CmcIsFloatALargeThanB(document.form1.SALE_PLAN_DISCOUNT_RATE.value, document.form1.ZUI_DI_ZHE_KOU.value)) {  alert (\"折扣率不可以小于最高折扣\");  document.form1.ZUI_DI_ZHE_KOU.focus(); 	return false;	} }";			
      sHtml += " return true; }";			
			sHtml += "</script> ";

			//sHtml = "<script language=javascript>";
			//sHtml += " function Purchase() { ";
			//sHtml += " if(document.form1.SALE_PLAN_SN.value == \"\" ) {  alert (\"必须输入计划编号\");  document.form1.SALE_PLAN_SN.focus(); 	return false; } ";
			//sHtml += " if(!CmcIsLetter(document.form1.SALE_PLAN_SN.value)) {  document.form1.SALE_PLAN_SN.focus(); 	return false; } ";
			//sHtml += " if(document.form1.SALE_PLAN_UNITPRICE.value == \"\" ) {	   alert (\"必须输入售价\");	   document.form1.SALE_PLAN_UNITPRICE.focus();		return false;	}	";
			//sHtml += " if(checkNumCanEmpty(document.form1.SALE_PLAN_UNITPRICE.value)==false) {  alert (\"售价必须输入数字\");  document.form1.SALE_PLAN_UNITPRICE.focus(); 	return false;	}";
		  //sHtml += " if(!CmcIsLargeThanZero(document.form1.SALE_PLAN_UNITPRICE.value)) {	   alert (\"售价不可以为负数\");	   document.form1.SALE_PLAN_UNITPRICE.focus();		return false;	}	";
			//sHtml += " if(document.form1.SALE_PLAN_START_DATE.value == \"\" ) {	   alert (\"必须输入开始时间\");	   document.form1.SALE_PLAN_START_DATE.focus();		return false;	}	";
			//sHtml += " if(!checkDate(document.form1.SALE_PLAN_START_DATE.value)){		document.form1.SALE_PLAN_START_DATE.focus();			return false;		}	";
			//sHtml += " if(document.form1.SALE_PLAN_END_DATE.value != \"\" ) {  if(!checkDate(document.form1.SALE_PLAN_END_DATE.value)){		document.form1.SALE_PLAN_END_DATE.focus();			return false;		} }	";
			//sHtml += " if(document.form1.SALE_PLAN_END_DATE.value != \"\" ) {  if(!CmcIsDateALargeThanB(document.form1.SALE_PLAN_END_DATE.value, document.form1.SALE_PLAN_START_DATE.value)){		alert (\"结束时间不可以比开始时间早\");	 document.form1.SALE_PLAN_END_DATE.focus();			return false;		} }	";			
			//sHtml += " if(document.form1.SALE_PLAN_LOW_PRICE.value == \"\" ) {	   alert (\"必须输入最低下限\");	   document.form1.SALE_PLAN_LOW_PRICE.focus();		return false;	}	";
			//sHtml += " if(checkNumCanEmpty(document.form1.SALE_PLAN_LOW_PRICE.value)==false) {  alert (\"最低下限必须输入数字\");  document.form1.SALE_PLAN_LOW_PRICE.focus(); 	return false;	}";			
      //sHtml += " if(!CmcIsLargeThanZero(document.form1.SALE_PLAN_LOW_PRICE.value)) {  alert (\"最低下限不可以为负数\");  document.form1.SALE_PLAN_LOW_PRICE.focus(); 	return false;	}";			
			//sHtml += " if(document.form1.SALE_PLAN_HIGH_PRICE.value == \"\" ) {	   alert (\"必须输入最高上限\");	   document.form1.SALE_PLAN_HIGH_PRICE.focus();		return false;	}	";
			//sHtml += " if(checkNumCanEmpty(document.form1.SALE_PLAN_HIGH_PRICE.value)==false) {  alert (\"最高上限必须输入数字\");  document.form1.SALE_PLAN_HIGH_PRICE.focus(); 	return false;	}";						
			//sHtml += " if(!CmcIsLargeThanZero(document.form1.SALE_PLAN_HIGH_PRICE.value)) {  alert (\"最高上限不可以为负数\");  document.form1.SALE_PLAN_HIGH_PRICE.focus(); 	return false;	}";						
			//sHtml += " if(!CmcIsFloatALargeThanB(document.form1.SALE_PLAN_HIGH_PRICE.value, document.form1.SALE_PLAN_LOW_PRICE.value)) {  alert (\"最高上限不可以小于最低下限\");  document.form1.SALE_PLAN_HIGH_PRICE.focus(); 	return false;	}";						
			//sHtml += " if(!CmcIsFloatALargeThanB(document.form1.SALE_PLAN_HIGH_PRICE.value, document.form1.SALE_PLAN_UNITPRICE.value)) {  alert (\"最高上限不可以小于售价\");  document.form1.SALE_PLAN_HIGH_PRICE.focus(); 	return false;	}";						
			//sHtml += " if(!CmcIsFloatALargeThanB(document.form1.SALE_PLAN_UNITPRICE.value, document.form1.SALE_PLAN_LOW_PRICE.value)) {  alert (\"售价不可以小于最低下限\");  document.form1.SALE_PLAN_UNITPRICE.focus(); 	return false;	}";						
			//sHtml += " if(checkNumCanEmpty(document.form1.JIE_SUAN_JIA.value)==false) {  alert (\"结算价必须输入数字\");  document.form1.JIE_SUAN_JIA.focus(); 	return false;	}";
			//sHtml += " if(document.form1.JIE_SUAN_JIA.value!= \"\" ){ if(!CmcIsLargeThanZero(document.form1.JIE_SUAN_JIA.value)) {  alert (\"结算价不可以为负数\");  document.form1.JIE_SUAN_JIA.focus(); 	return false;	} }";
			//sHtml += " if(document.form1.JIE_SUAN_JIA.value!= \"\" && document.form1.SALE_PLAN_UNITPRICE.value != \"\") { if(!CmcIsFloatALargeThanB(document.form1.SALE_PLAN_UNITPRICE.value, document.form1.JIE_SUAN_JIA.value)) {  alert (\"结算价不可以大于售价\");  document.form1.JIE_SUAN_JIA.focus(); 	return false;	} }";
			//sHtml += " if(checkNumCanEmpty(document.form1.SALE_PLAN_DISCOUNT_MONEY.value)==false) {  alert (\"折扣必须输入数字\");  document.form1.SALE_PLAN_DISCOUNT_MONEY.focus(); 	return false;	}";
			//sHtml += " if(document.form1.SALE_PLAN_DISCOUNT_MONEY.value!= \"\" ) { if(!CmcIsLargeThanZero(document.form1.SALE_PLAN_DISCOUNT_MONEY.value)) {  alert (\"折扣不可以为负数\");  document.form1.SALE_PLAN_DISCOUNT_MONEY.focus(); 	return false;	} }";
			//sHtml += " if(document.form1.SALE_PLAN_DISCOUNT_MONEY.value!= \"\" && document.form1.SALE_PLAN_UNITPRICE.value != \"\") { if(!CmcIsFloatALargeThanB(document.form1.SALE_PLAN_UNITPRICE.value, document.form1.SALE_PLAN_DISCOUNT_MONEY.value)) {  alert (\"折扣不可以大于售价\");  document.form1.SALE_PLAN_DISCOUNT_MONEY.focus(); 	return false;	} }";
			//sHtml += " if(checkNumCanEmpty(document.form1.SALE_PLAN_DISCOUNT_RATE.value)==false) {  alert (\"折扣率必须输入数字\");  document.form1.SALE_PLAN_DISCOUNT_RATE.focus(); 	return false;	}";
			//sHtml += " if(document.form1.SALE_PLAN_DISCOUNT_RATE.value!= \"\" ) { if(!CmcIsLargeThanZero(document.form1.SALE_PLAN_DISCOUNT_RATE.value)) {  alert (\"折扣率不可以为负数\");  document.form1.SALE_PLAN_DISCOUNT_RATE.focus(); 	return false;	} }";
			//sHtml += " if(document.form1.SALE_PLAN_DISCOUNT_RATE.value!= \"\") { if(!CmcIsFloatBetweenOneAndZero(document.form1.SALE_PLAN_DISCOUNT_RATE.value)) {  alert (\"折扣率必须输入小数\");  document.form1.SALE_PLAN_DISCOUNT_RATE.focus(); 	return false;	} }";
			//sHtml += " if(checkNumCanEmpty(document.form1.ZUI_DI_ZHE_KOU.value)==false) {  alert (\"最高折扣必须输入数字\");  document.form1.ZUI_DI_ZHE_KOU.focus(); 	return false;	}";
      //sHtml += " if(document.form1.ZUI_DI_ZHE_KOU.value!= \"\") { if(!CmcIsLargeThanZero(document.form1.ZUI_DI_ZHE_KOU.value)) {  alert (\"最高折扣不可以为负数\");  document.form1.ZUI_DI_ZHE_KOU.focus(); 	return false;	} }";
      //sHtml += " if(document.form1.ZUI_DI_ZHE_KOU.value!= \"\") { if(!CmcIsFloatBetweenOneAndZero(document.form1.ZUI_DI_ZHE_KOU.value)) {  alert (\"最高折扣必须输入小数\");  document.form1.ZUI_DI_ZHE_KOU.focus(); 	return false;	} }";
      //sHtml += " if(document.form1.ZUI_DI_ZHE_KOU.value!= \"\" && document.form1.SALE_PLAN_DISCOUNT_RATE.value!= \"\") { if(!CmcIsFloatALargeThanB(document.form1.SALE_PLAN_DISCOUNT_RATE.value, document.form1.ZUI_DI_ZHE_KOU.value)) {  alert (\"折扣率不可以小于最高折扣\");  document.form1.ZUI_DI_ZHE_KOU.focus(); 	return false;	} }";			
      //sHtml += " return true; }";			
			//sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}			
	
	public void Showcg002_0200(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function menu1() { form1.action=\"0101.jsp\"; form1.submit(); } ";
			sHtml += " function menu2() { form1.action=\"0201.jsp\"; form1.submit(); } ";
			sHtml += " function menu3() { form1.action=\"0301.jsp\"; form1.submit(); } ";
			sHtml += " function menu4() { form1.action=\"0401.jsp\"; form1.submit(); } ";
			sHtml += " function menu5() { parent.location.href=\"../../../second.jsp\"  } ";
			sHtml += " function menu6() { form1.action=\"0501.jsp\"; form1.submit(); } ";
			sHtml += " function menu7() { form1.action=\"0601.jsp\"; form1.submit(); } ";
			sHtml += " function menu8() { form1.action=\"0701.jsp\"; form1.submit(); } ";
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}

	public void Showcg002_040102(HttpServletResponse response,JspWriter pw)	{
		try {
			response.setContentType("text/html;charset=gb2312");
			//PrintWriter pw = response.getWriter();
			String sHtml = "";

			sHtml = "<script language=javascript>";
			sHtml += " function Purchase() { ";
			sHtml += " if(document.form1.model_code.value == \"\" ) {	   alert (\"必须输入品类编号\");	   document.form1.model_code.focus();		return false;	} ";
			sHtml += " if(document.form1.code_unit_price.value == \"\" ) {	   alert (\"必须输入显示单价\");	   document.form1.code_unit_price.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.code_unit_price.value)==false) {	   alert (\"显示单价必须输入数字\");	   document.form1.code_unit_price.focus();		return false;	}	 ";
			sHtml += " if(document.form1.stor_id.value == \"\" ) {	   alert (\"必须输入营业点编号\");	   document.form1.stor_id.focus();		return false;	}	 ";
			sHtml += " if(document.form1.basic_unitprice.value == \"\" ) {	   alert (\"必须输入基本价格\");	   document.form1.basic_unitprice.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.basic_unitprice.value)==false) {	   alert (\"基本价格必须输入数字\");	   document.form1.basic_unitprice.focus();		return false;	}	 ";
			sHtml += " if(document.form1.account_unitprice.value == \"\" ) {	   alert (\"必须输入结算价格\");	   document.form1.account_unitprice.focus();		return false;	}	 ";
			sHtml += " if(checkNumCanEmpty(document.form1.account_unitprice.value)==false) {	   alert (\"结算价格必须输入数字\");	   document.form1.account_unitprice.focus();		return false;	}	 ";
			sHtml += " return true; }";
			sHtml += " function fNextStep(a) {   if ( Purchase() ) {      submitform(a);      }      }";			
			sHtml += "</script> ";
			
			pw.println(sHtml);
			//System.out.println("==============================================================" + sHtml);
		}	catch (Exception e) 	{     System.out.println(e.toString());    }
	}		
	
	 public void ClearSession(){
			Object Object_Tmp1;
			
			Object_Tmp1=this.mysession.getAttribute("Hashtable_save");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("Hashtable_save");
				
			Object_Tmp1=this.mysession.getAttribute("overall");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("overall");				
				
			Object_Tmp1=this.mysession.getAttribute("Current_Act");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("Current_Act");			
				
			Object_Tmp1=this.mysession.getAttribute("lwf_choosedm");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("lwf_choosedm");			

			Object_Tmp1=this.mysession.getAttribute("lwf_choosejs");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("lwf_choosejs");				

			Object_Tmp1=this.mysession.getAttribute("lwf_choosepl");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("lwf_choosepl");				

			Object_Tmp1=this.mysession.getAttribute("lwf_maduan");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("lwf_maduan");			

			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.lwf.selected");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("cm.ebms.cmc.lwf.selected");			

			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.lwf.CheckValues");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("cm.ebms.cmc.lwf.CheckValues");				

			Object_Tmp1=this.mysession.getAttribute("cm.ebms.cmc.lwf.TmpValues");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("cm.ebms.cmc.lwf.TmpValues");			
				
			Object_Tmp1=this.mysession.getAttribute("cmc.ebms.lwf.query.value");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("cmc.ebms.lwf.query.value");			
				
			Object_Tmp1=this.mysession.getAttribute("cmc.ebms.lwf.memo");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("cmc.ebms.lwf.memo");		

			Object_Tmp1=this.mysession.getAttribute("cmc.ebms.lwf.master.result");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("cmc.ebms.lwf.master.result");		

				Object_Tmp1=this.mysession.getAttribute("cmc.ebms.lwf.detail.result");
			if (Object_Tmp1!=null) 
				this.mysession.removeAttribute("cmc.ebms.lwf.detail.result");		
				
		}	
		
}