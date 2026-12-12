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

function submitform(a){
form1.action=a
form1.submit()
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
	//notnullint ------不能为空的数字
	//time      -------- 联系时间段的格式
	//pwd_密码确认的text名
	var st_right_title;
	var type=a.mbss_Check;
	var len = a.mbss_Length;
	if (type==null && len ==null) return true;
	if(type != null)	var labels_value=type.toLowerCase();
		var display_value=a.mbss_Title;//提示信息
	if (display_value==null) display_value="此";
		var n= a.value;

//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO
	if (len != null){
		st_right_title="项不能超过" + len + "个字节！";
		if(getByte(n)>len){
			st_title=display_value+st_right_title;
			return false;
		}
	}

if(type != null){
//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO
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

//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO
	if (labels_value.substring(0,3)=="pwd"){
		st_right_title="项的两次输入必须相同且不能为空！"
		if(form1.all(labels_value.substring(4)).value != n || n=="" || isnull(n)){
		st_title=display_value+st_right_title;
		return false;
		}
	}


//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO
	if (labels_value=="num"){
		st_right_title="项一定是可以为空的数字!";
		if (n=="") return true;
		if (isNaN(n)) {
			st_title=display_value+st_right_title;
			return false;
		}
		else return true;
	}
//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO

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
//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO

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
//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO

	if (labels_value=="notnullint"){
		st_right_title="项一定是不为空的数字!";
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
			if (i_value<0){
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
//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO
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
//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO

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

//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO
	if (labels_value=="notnull"){
		//alert (n)
		st_right_title="项一定不能为空!";
		if (n=="" || isnull(n)) {
		st_title=display_value+st_right_title;
		return false;
		}
		else return true;
	}
//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO

	if (labels_value=="date"){
		st_right_title="项输入日期格式不对,应该类似20020611!";
		if (DateCheck(n)) return true;
		else{
		st_title=display_value+st_right_title;
		return false;
		}
	}
//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO

	if (labels_value=="datecannull"){
		if (n=="") return true;
		st_right_title="项输入日期格式不对,应该类似20020611!";
		if (DateCheck(n)) return true;
		else{
			st_title=display_value+st_right_title;
			return false;
			}
	}
//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO

	if (labels_value=="email"){
		st_right_title="项输入eMail格式不对!";
		var st_email=n.split("@");
		if (st_email.length!=2){
			st_title=display_value+st_right_title;
			return false;
			}
		return true;
	}
//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO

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
//OOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOOO
	if (labels_value=="time")
	 {
	  if (n=="") return true;
	  st_right_title="项输入时间格式不对,应该类似1030!";
	  if (TimeCheck(n))
	   return true;
	  else
	  {
	   st_title=display_value+st_right_title;
	   return false;
	  }
	 }
}

	return true;
}

//-------------------------------------------------------------------

	function TimeCheck(d)
	{
	 sub1=d.substring(0,2);
	 sub2=d.substring(2,4);

	 if (!isNaN(sub1)&&!isNaN(sub2))
	 {
	  if (sub1.substring(0,1)=="0") sub2 = sub2.substring(1,2);
	  if (sub2.substring(0,1)=="0") sub2 = sub2.substring(1,2);
	  hh=parseInt(sub1);
	  mm=parseInt(sub2);
	  if(hh<=23 && hh>=0 && mm>=0 && mm<=59)
	   return true;
	   else return false;
	 }
	 return false;
	}

//-------------------------------------------------------------------

function DateCheck1(d){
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
//-------------------------------------------------------------------

function DateCheck(d){
	sub1=d.substring(0,4);
	sub2=d.substring(4,6);
	sub3=d.substring(6);
	if ( !isNaN(sub1)&&!isNaN(sub2)&&!isNaN(sub3)){
		if (sub2.substring(0,1)=="0") sub2 = sub2.substring(1,2);
		if (sub3.substring(0,1)=="0") sub3 = sub3.substring(1,2);
		NN=parseInt(sub1);
		YY=parseInt(sub2);
		DD=parseInt(sub3);
		if(YY==1||YY==3||YY==5||YY==7||YY==8||YY==10||YY==12)
			if(DD<=31)
			return true;
			else return false;
		if(YY==2||YY==4||YY==6||YY==9){
			if(DD<=30)
			return true;
			else return false;
			}
		//if (NN>1900 && NN<2050 && YY>=1 && YY<=12 && DD>=1 && DD<=31)
		if (NN>1900 && NN<2050)
				return true;
		}
	return false;
	}
//-------------------------------------------------------------------
function isnull(n){
	for(i=0;i<n.length;i++){
		if(n.substring(i,i+1)!=" ")
		return false;
	}
	return true;
}
//-------------------------------------------------------------------
function getByte(a)
{
        var intCount = 0;
        for(var i = 0;i < a.length;i ++)
        {
                // Ascii码大于255是双字节的字符
                if(a.charCodeAt(i) > 255)intCount += 2;
                else intCount += 1;
        }
		//alert(intCount)
        return intCount;
}