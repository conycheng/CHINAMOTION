/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
var st_title="";
function CheckAllValid(FileName){
	var frmElements=form1.elements;
	var i=0; 
	for(i=0;i<frmElements.length;i++){
	if (!ElementCheck(frmElements[i])){
		alert(st_title);
		frmElements[i].focus();
		return;
		}
	}
//	submitform(FileName); 
	submitform(FileName); 
	}

function CheckAllValid2(FileName){
	var frmElements=form1.elements;
	var i=0; 
	for(i=0;i<frmElements.length;i++){
	if (!ElementCheck(frmElements[i])){
		alert(st_title);
		frmElements[i].focus();
		return;
		}
	}
//	submitform(FileName); 
	submitform2(FileName); 
	}

function CheckAllValid3(FileName){
	var frmElements=form1.elements;
	var i=0; 
	for(i=0;i<frmElements.length;i++){
	if (!ElementCheck(frmElements[i])){
		alert(st_title);
		frmElements[i].focus();
		return;
		}
	}
//	submitform(FileName);
	form1.action=FileName;
	if (form1.b_next)	form1.b_next.disabled = true;
	if (form1.b_submit)	form1.b_submit.disabled = true;
	form1.submit();
	//submitform3(FileName); 
	}

function ElementCheck(a){
	
	var st_right_title;
	var type=a.CM_EBMS_CMC_Check;
	//onlynum----非空的数字
	//num--------可为空的数字
	//plusnum--------可为空的正整数字
	//plusnumnotnull--------不为空的正整数字
	//floatcannull--------可为空的>=0数
	//floatnonull--------不为空的>=0数
	//notnull----不能为空
	//date-------日期格式且不能为空
	//email------eMail格式且不能为空
	//datecannull-可以为空日期格式
	//emailcannull------可以为的eMail格式
	
	if (type==null) return true;
	var labels_value=type.toLowerCase();
	var display_value=a.CM_EBMS_CMC_Title;//提示信息
	if (display_value==null) display_value="此";
	var n= a.value;
	if (labels_value=="onlynum"){
	st_right_title="项一定是非空的数字!";
	if (n=="") {
	st_title=display_value+st_right_title;
	return false; 
	}
	if (isNaN(n)) {
	st_title=display_value+st_right_title;
	return false; 
	}
	else return true;
	return;
	}
	
	if (labels_value=="num"){
	st_right_title="项一定是可以为空的数字!";
	if (n=="") return true;
	if (isNaN(n)) {
	st_title=display_value+st_right_title;
	return false; 
	}
	else return true;
	}
	
	if (labels_value=="plusnum"){
	st_right_title="项一定是可以为空的正整数!";
	if (n=="") return true;
	if (isNaN(n)) {
		st_title=display_value+st_right_title;
		return false; 
		}
	else {
		var i_value = parseInt(n);
		if (i_value<=0){
			st_title = display_value+st_right_title;
			return false;
			}
		var st_value = new String(i_value);
		if (st_value == n)		return true;
		else 	{
			st_title = display_value+st_right_title;
			return false;
			}
		}
	}
	
	if (labels_value=="plusnumnotnull"){
	st_right_title="项一定是不为空的正整数!";
	if (n=="") {
		st_title=display_value+st_right_title;
		return false; 
		}
	if (isNaN(n)) {
		st_title=display_value+st_right_title;
		return false; 
		}
	else {
		var i_value = parseInt(n);
		if (i_value<=0){
			st_title = display_value+st_right_title;
			return false;
			}
		var st_value = new String(i_value);
		if (st_value == n)		return true;
		else 	{
			st_title = display_value+st_right_title;
			return false;
			}
		}
	}
	
	if (labels_value=="floatcannull"){
	st_right_title="项一定是可以为空的非负数!";
	if (n=="") return true;
	if (isNaN(n)) {
	st_title=display_value+st_right_title;
	return false; 
	}
	else{
		var f_value = parseFloat(n);
		if (f_value<0){
			st_title = display_value+st_right_title;
			return false;
			}
		}
	}

	if (labels_value=="floatnonull"){
	st_right_title="项一定是可以为空的非负数!";
	if (n=="") {
		st_title=display_value+st_right_title;
		return false;
		}
	if (isNaN(n)) {
		st_title=display_value+st_right_title;
		return false; 
		}
	else{
		var f_value = parseFloat(n);
		if (f_value<0){
			st_title = display_value+st_right_title;
			return false;
			}
		}
	}
	
	if (labels_value=="notnull"){
	st_right_title="项一定不能为空!";
	if (n=="") {
	st_title=display_value+st_right_title;
	return false; 
	}
	else return true;
	}
	
	if (labels_value=="date"){
	st_right_title="项输入日期格式不对,应该类似2000-1-1!";
	if (DateCheck(n)) return true;
	else{
	st_title=display_value+st_right_title;
	return false; 
	}
	}
	
	if (labels_value=="datecannull"){
	if (n=="") return true;
	st_right_title="项输入日期格式不对,应该类似2000-1-1!";
	if (DateCheck(n)) return true;
	else{
		st_title=display_value+st_right_title;
		return false; 
		}
	}
	
	if (labels_value=="email"){
	st_right_title="项输入eMail格式不对!";
	var st_email=n.split("@");
	if (st_email.length!=2){
		st_title=display_value+st_right_title;
		return false; 
		}
	return true;
	}
	
	if (labels_value=="emailcannull"){
		if (n=="") return true;
		st_right_title="项输入eMail格式不对!";
		var st_email=n.split("@");
		if (st_email.length!=2){
			st_title = display_value+st_right_title;
			return false; 
			}
		return true;
		}
	return true;
}

function DateCheck(d){
	loc1=d.indexOf("-");
	if (loc1>0){ 
		loc2=d.indexOf("-",loc1+1);
		if (loc2>0){
			sub1=d.substring(0,loc1);
			sub2=d.substring(loc1+1,loc2);
			sub3=d.substring(loc2+1);
			if ( !isNaN(sub1)&&!isNaN(sub2)&&!isNaN(sub3)){
				//alert ("="+parseInt(sub1)+parseInt(sub2));
				if (sub2.substring(0,1)=="0") sub2 = sub2.substring(1,2);
				if (sub3.substring(0,1)=="0") sub3 = sub3.substring(1,2);				
				NN=parseInt(sub1);
				YY=parseInt(sub2);
				DD=parseInt(sub3);
				if (NN>1900 && NN<2050 && YY>=1 && YY<=12 && DD>=1 && DD<=31)
				return true;
			}
		}
	}
	return false;
} 
