/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
function checkNum(n)
{
	if (n=="")
		n = 0;
	if ( isNaN(n))
	{
		alert ("必须输入数字");
		return false; 
	}
	else 
		return true;
}
function checkNumAndNotEmpty(n)
{
	if(n=="")
	{
		alert ("必须输入数字");
		return false;
	}
	if ( isNaN(n))
	{
		alert ("必须输入数字");
		return false; 
	}
	else 
		return true;
}
function checkDate(d)
{
	loc1=d.indexOf("-");
	if (loc1>0)
	{ 
		loc2=d.indexOf("-",loc1+1);
		if (loc2>0)
		{
			sub1=d.substring(0,loc1);
			sub2=d.substring(loc1+1,loc2);
			sub3=d.substring(loc2+1);
			if ( !isNaN(sub1)&&!isNaN(sub2)&&!isNaN(sub3) )
				{
				//alert ("="+parseInt(sub1)+parseInt(sub2));
				NN=parseInt(sub1);
				YY=parseInt(sub2);
				DD=parseInt(sub3);
				if (NN>1900 && NN<2050 && YY>=1 && YY<=12 && DD>=1 && DD<=31)
				return true;
			}
		}
	}
	alert ("输入日期格式错误，应该类似2000-1-1");
	return false;
} 
function checkNumArray(fieldname)
{ 
	for (var i=0;i<Form1.elements.length;i++)
	{ 
		if (Form1.elements[i].name==fieldname)
		{
			if (!checkNum(Form1.elements[i].value))
			{
				Form1.elements[i].select();
				return false;
			}	
		}
	}
	return true;
}
function checkNumArrayAndNotEmpty(fieldname)
{ 
	for (var i=0;i<Form1.elements.length;i++)
	{ 
		if (Form1.elements[i].name==fieldname)
		{
			if (!checkNumAndNotEmpty(Form1.elements[i].value))
			{
				Form1.elements[i].select();
				return false;
			}	
		}
	}
	return true;
}
function checkDateArray(fieldname)
{ 
	for (var i=0;i<Form1.elements.length;i++)
	{
		if (Form1.elements[i].name==fieldname)
		{
			if (!checkDate(Form1.elements[i].value))
			{
				Form1.elements[i].select();
				return false;
			}
		}
	}
	return true;
}
function checkString(str)
{
	if(str == "")
	{
		alert("不能为空");
		return false;
	}
	return true;
}
function checkStringArray(fieldname)
{
	for (var i=0;i<Form1.elements.length;i++)
	{ 
		if (Form1.elements[i].name==fieldname)
		{
			if (!checkString(Form1.elements[i].value))
			{
				Form1.elements[i].select();
				return false;
			}	
		}
	}
	return true;
}
function getCurrentDate()
{
	var d = new Date();
	return d.getYear() + "年" + (d.getMonth() + 1) + "月" + d.getDate() + "日";
}
function PrintPage()
{
//	var str = "<P align=left><input type=button name=print value=打印 onclick=\"window.print()\">打印时间:" + getCurrentDate();
	var str = "<P align=left><input type=button name=print value=打印 onclick=\"window.print()\">";
	document.writeln(str);
}
function Delete_Row(rowTag)
{
	var i = Table1.rows(rowTag).rowIndex;
	Table1.deleteRow(i);
}
