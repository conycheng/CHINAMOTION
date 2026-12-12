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
			case 'R':
			ebmsform.reset()
			case 'P':
			ebmsform.b_print.click()
			default :
			break
		}
	}
	
	if(instring==113)
	{
		//F2 确定
		if(form1.b_submit)
		{
		//alert("f2out")
		//alert(ebmsform)
		form1.b_submit.click()
		}
		else return;
	}
	if(instring==115)
	{ 
		//F4 下一步
		if(form1.b_next)
		{
			//alert('F4')
		//	alert(parent.center.name)
		form1.b_next.click()
		}
		else return;
		}
	if(instring==117)
	{ 
		//F6 上一步/返回
		if(form1.b_previous)
		form1.b_previous.click() 
		else return;
		}
	if(instring==118)
	{ 
		//F7 增加/录入
		if(form1.b_add)
		form1.b_add.click() 
		else return;
		}
	if(instring==119)
	{ 
		//F8 删除
		if(form1.b_delete)
		form1.b_delete.click() 
		else return;
		}
	if(instring==120)
	{ 
		//F9 修改/编辑 
		if(form1.b_update)
		form1.b_update.click() 
		else return;
	}
	
	if(instring==123)
	{ 
		//F11 取消
		if(form1.b_exit)
		form1.b_exit.click() 
		else return;
		}
	if(instring==33)
	{ 
		if(form1.previous)
		form1.previous.click() 
		else return;
		}
	if(instring==34)
	{ 
		if(form1.next)
		form1.next.click() 
		else return;
		}
	if(instring==35)
	{ 
		if(form1.last)
		form1.last.click() 
		else return;
		}
	if(instring==36)
	{ 
		if(form1.first)
		form1.first.click() 
		else return;
	}


}

function selectform()
{
	if  (parent.center)
	return parent.center.document.form1
	else 
	return document.form1
	}
function resetform()
{
	form1.reset()	
	}