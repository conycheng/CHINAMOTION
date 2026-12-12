/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

//document.onmousedown=click
document.onkeydown=press
//function click() {
//if (event.button==2) {alert('对不起，该功能被隐藏！ ') }}
function press(a){
	var instring=""
	var instring2=""
	var ebmstitle=""
  var titletag=0
	instring=window.event.keyCode
	instring2+=String.fromCharCode(instring)
	//document.write(window.event.keyCode)
	//alert(instring2)
	ebmsform=selectform()
	//alert(ebms.name)
	ebmstitle=document.title
	if (ebmstitle=="mainlist"||ebmstitle=="detaillist")
	titletag=1
//	if(window.event.ctrlKey)
//	{
//	alert('不好意思，你不能用Ctrl键！')
//	}
	if(window.event.altKey)
	{
						switch(instring2){
						case '1':
						    if (titletag)
								window.location.href="cmc/cg/cg001/indexout.jsp"
								break
						case '2':
						    if (titletag)
								window.location.href="cmc/cg/cg002/indexout.jsp"
								break
						case '3':
								if (titletag)
								window.location.href="cmc/ck/ck001/indexout.jsp"
								break	
						case '4':
						    if (titletag)
								window.location.href="cmc/ck/ck002/indexout.jsp"
								break
						case '5':
								if (titletag)
								window.location.href="cmc/ck/ck003/indexout.jsp"
								break
						case '6':
								if (titletag)
								window.location.href="cmc/ck/ck004/indexout.jsp"
								break
						case '7':
								if (titletag)
								window.location.href="cmc/ck/ck005/indexout.jsp"
								break
						case '8':
								if (titletag)
								window.location.href="cmc/ck/ck006/indexout.jsp"
								break
						case '9':
								if (titletag)
								window.location.href="cmc/xs/xs001/indexout.jsp"
								break
						case 'A':
								if (titletag)
								window.location.href="cmc/xs/xs002/indexout.jsp"
								break
						case 'B':
								if (titletag)
								window.location.href="cmc/xs/xs004/indexout.jsp"
								break
						case 'C':
								if (titletag)
								window.location.href="cmc/xt/xt001/indexout.jsp"
								break		
						case 'E':
								if (titletag)
								window.location.href="cmc/xt/xt002/indexout.jsp"
								break		
						case 'F':
								if (titletag)
								window.location.href="cmc/xt/xt004/indexout.jsp"
								break
						case 'G':
								if (titletag)
								window.location.href="cmc/bb/indexout.jsp"
								break
						case 'H':
								if (titletag)
								window.location.href="cmc/cg/cg001/indexout0101.jsp"
								break
						case 'I':
								if (titletag)
								window.location.href="cmc/cg/cg002/indexout0101.jsp"
								break
						case 'K':
								if (titletag)
								window.location.href="cmc/cg/cg002/indexout0201.jsp"
								break
						case 'L':
								if (titletag)
								window.location.href="cmc/ck/ck001/indexout0101.jsp"
								break
						case 'N':
								if (titletag)
								window.location.href="cmc/ck/ck002/indexout0101.jsp"
								break
						case 'O':
								if (titletag)
								window.location.href="cmc/ck/ck002/indexout0201.jsp"
								break
						case 'Q':
								if (titletag)
								window.location.href="cmc/xs/xs001/indexout0101.jsp"
								break
						case 'S':
								if (titletag)
								window.location.href="cmc/xs/xt001/indexout0701.jsp"
								break
						case 'T':
								if (titletag)
								window.location.href="cmc/xt/xt001/indexout0110.jsp"
								break
						case 'U':
								if (titletag)
								window.location.href="cmc/xt/xt002/indexout0101.jsp"
								break
						case 'V':
								if (titletag)
								window.location.href="cmc/xt/xt004/indexout0101.jsp"
								break
						case 'W':
								if (titletag)
								window.location.href="javascript:OpenAnotherWin('cmc/report/0101.jsp')"
								break
						case 'X':
								if (titletag)
								window.location.href="javascript:OpenAnotherWin('cmc/report/0601.jsp')"
								break
						case 'Y':
								if (titletag)
								window.location.href="javascript:OpenAnotherWin('cmc/report/0110.jsp')"
								break
						case 'Z':
								if (titletag)
								window.location.href="javascript:OpenAnotherWin('cmc/report/0120.jsp')"
								break
						case '0':
								if (titletag)
								window.location.href="javascript:OpenAnotherWin('cmc/report/0801.jsp')"
								break
						case 'D':
								if(ebmsform.b_choosedm)
								ebmsform.b_choosedm.click()
								else return;
								break;
						case 'M':
								if(ebmsform.b_choosepl)
								ebmsform.b_choosepl.click()
								else return;
								break;
						case 'J':
								if(ebmsform.b_choosejs)
								ebmsform.b_choosejs.click()
								else return;
								break;
						case 'P':
								if(ebmsform.b_print)
								ebmsform.b_print.click()
								else return;
								break;
						case 'E':
								if(ebmsform.b_update)
								ebmsform.b_update.click()
								else return;
								break;		
						case 'R':
								if(ebmsform.b_back)
								ebmsform.b_back.click()
								else return;
								break;		
						default :
								break
						}
					
					
					
						if(instring=="83")
						{
								if(ebmsform.b_save)
									ebmsform.b_save.click()
									else return
							}
						if(instring=="112")
						{
							if(ebmsform.b_selectall)
								ebmsform.b_selectall.click()
								else return;
						}
						if(instring=="114")
						{
						ebmsform.reset()
						ebmsform.elements[0].focus()
						}
					
					}



	if(instring==113)
	{
		if(ebmsform.b_submit)
		{
		//alert("f2out")
		//alert(ebmsform)
		ebmsform.b_submit.click()
		}
		else return;
	}
	if(instring==115)
	{ 
		if(ebmsform.b_next)
		{
			//alert('F4')
		//	alert(parent.center.name)
		ebmsform.b_next.click()
		}
		else return;
		}
	if(instring==117)
	{ 
		if(ebmsform.b_previous)
		ebmsform.b_previous.click() 
		else return;
		}
	if(instring==118)
	{ 
		if(ebmsform.b_add)
		ebmsform.b_add.click() 
		else return;
		}
	if(instring==119)
	{ 
		if(ebmsform.b_delete)
		ebmsform.b_delete.click() 
		else return;
		}
	if(instring==120)
	{ 
		if(ebmsform.b_preview)
		ebmsform.b_preview.click() 
		else return;
	}
	
	if(instring==123)
	{ 
		if(ebmsform.b_exit)
		ebmsform.b_exit.click() 
		else return;
		}
	if(instring==33)
	{ 
		if(ebmsform.previous)
		ebmsform.previous.click() 
		else return;
		}
	if(instring==34)
	{ 
		if(ebmsform.next)
		ebmsform.next.click() 
		else return;
		}
	if(instring==35)
	{ 
		if(ebmsform.last)
		ebmsform.last.click() 
		else return;
		}
	if(instring==36)
	{ 
		if(ebmsform.first)
		ebmsform.first.click() 
		else return;
	}


}

function next(a)
{
	document.onkeydown=press2
  function press2(e){
	var instring=""
  instring+=window.event.keyCode
	  ebmsform=selectform()
	 
  	 	if(instring=="13"){
  		//alert(a.name)
  		
	   // alert(a.type)
			var j=0;
			var ArrayElements = ebmsform.elements;
			var b_label = 0;
			var i;
			for(i=0;i<ArrayElements.length;i++){
				if (b_label == 0){
					if (ebmsform.elements[i]==a)	b_label = 1;
					}
				else{
					if (ArrayElements[i].type=="hidden") continue;
					if (ArrayElements[i].disabled==true) continue;
					if (ArrayElements[i].readOnly==true) continue;
					ebmsform.elements[i].focus();
					j=1;
					break;
					}
				}
			if (j==0){
				for(i=0;i<ArrayElements.length;i++){
						if (ArrayElements[i].type=="hidden") continue;
						if (ArrayElements[i].disabled==true) continue;
						if (ArrayElements[i].readOnly==true) continue;		
						ebmsform.elements[i].focus();
						break;
					}
				}
			}
   else press(a);
}
}

function foc()
{
	ebmsform=selectform()
	ArrayElements =ebmsform.elements;
	for(i=0;i<ArrayElements.length;i++){
						if (ArrayElements[i].type=="hidden") continue;			
						if (ArrayElements[i].disabled==true) continue;
						if (ArrayElements[i].readOnly==true) continue;
						ebmsform.elements[i].focus();
						break;
					}
					press()
		}
		


function submitform(a)
{
var num=0
var m=0
ebmsform=selectform()
for(var i=0;i<ebmsform.elements.length;i++){
	
		if  (ebmsform.elements[i].type=="select-one"){
		m+=1
		num+=1
		}
			
		if (ebmsform.elements[i].type=="text" ){
			m+=1
			if (ebmsform.elements[i].value != ""){
				num+=1
		}
	}
	
}

//document.write(m)
if ((m!=0) && (num==0))
	{
	alert("请选择或填写!")
	ebmsform.elements[0].focus()
	}
	else {
	if (a!=""){
	ebmsform.action=a
	if (ebmsform.b_next)	ebmsform.b_next.disabled = true;
	if (ebmsform.b_submit)	ebmsform.b_submit.disabled = true;
	ebmsform.submit() 
	}
	else {alert("提交成功！")
	}
 }
}


function submitform2(a)
{
var num=0
var m=0
ebmsform=selectform()
for(var i=0;i<ebmsform.elements.length;i++){
	
		if  (ebmsform.elements[i].type=="select-one"){
		m+=1
		num+=1
		}
	
		if (form1.elements[i].type=="checkbox"){
			m+=1
			 if (form1.elements[i].checked){
			 	num+=1
			}
		}
		
		if (ebmsform.elements[i].type=="text" ){
			m+=1
			if (ebmsform.elements[i].value != ""){
				num+=1
		}
	}
	
}

//document.write(m)
if ((m!=0) && (num==0))
	{
	alert("请选择或填写!")
	ebmsform.elements[0].focus()
	}
	else {
	if (a!=""){
	ebmsform.action=a
	if (ebmsform.b_next)	ebmsform.b_next.disabled = true;
	if (ebmsform.b_submit)	ebmsform.b_submit.disabled = true;
	ebmsform.submit() 
	}
	else {
		alert("提交成功！")
		}
 }
}

function resetform()
{
	ebmsform=selectform()
	ebmsform.reset()
	ebmsform.elements[0].focus()
}
function selectall()
{
	ebmsform=selectform()
	for(var i=0;i<ebmsform.elements.length;i++){
	if (ebmsform.elements[i].type=="checkbox"){
	ebmsform.elements[i].click()
	}
	}
}

function href(a)
{
	window.location.href=a
}

function parenthref(a)
{
	parent.location.href=a
}		
		
		

function selectform()
{
	if  (parent.center)
	return parent.center.document.form1
	else 
	return document.form1
	}


function clickbutton(a)
{
	document.onkeydown=press3
  function press3(e){
			var instring=""
 			instring+=window.event.keyCode	 
  	 	if(instring=="13")
  	  a.click()
  	  else press(a)
  	}
  	return;
	}
