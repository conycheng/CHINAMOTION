/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
function checkNum(n)
{
	if (n=="") 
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
function checkNumCanEmpty(n)
{
	if (n=="") 
		return true; 
	if ( isNaN(n))
	{
		//alert ("必须输入数字");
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
function checkNumArrayCanEmpty(fieldname)
{ 
	for (var i=0;i<Form1.elements.length;i++)
	{ 
		if (Form1.elements[i].name==fieldname)
		{
			if (!checkNumCanEmpty(Form1.elements[i].value))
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
function URLEncode(str)
{
	var ms = "%25#23 20?3F<3C>3E{7B}7D[5B]5D|7C^5E~7E`60"
	var msi = 0
	var i,c,rs,ts
	while (msi < ms.length)
	{
		c = ms.charAt(msi)
		rs = ms.substring(++msi, msi +2)
		msi += 2
		i = 0
		while (true)
		{
			i = str.indexOf(c, i)
			if (i == -1) break
			ts = str.substring(0, i)
			str = ts + "%" + rs + str.substring(++i, str.length)
		}
	}
	return str
}
function WriteFlashChart(Server,FileName, Script, Width, Height)
{
	var b_navigatorTag = false
	if(navigator.appName == "Microsoft Internet Explorer" && navigator.appVersion.indexOf("Win") != -1 && parseInt(navigator.appVersion) >= 4)
	{
		b_navigatorTag = true
	}
	var str_1
	if(b_navigatorTag)
	{
		str_1 = "<OBJECT CLASSID=clsid:D27CDB6E-AE6D-11cf-96B8-444553540000" +
			" ALIGN = CENTER" +
			" WIDTH = " + Width +
			" HEIGHT = " + Height + 
			" codebase=\"http://active.macromedia.com/flash3/cabs/swflash.cab#version=3,0,0,0\" id=ShockwaveFlash1>" +
			" <PARAM NAME=MOVIE Value="
	}
	else
	{
		str_1 = "<EMBED " +
			" WIDTH=" + Width  + 
			" HEIGHT=" + Height + 
			" PLUGINSPAGE=http://www.macromedia.com/shockwave/download/index.cgi?P1_Prod_Version=ShockwaveFlash" +
			" SRC="
	}
	str_1 = str_1 + "http://"+Server+":8081/?" +
			"@_FLASH@_BGCOLORFFFFE6@_WIDTH" + Width + "@_HEIGHT" + Height +
			"@_FILE/apfiles/" + FileName + "@_PCSCRIPT" + URLEncode(Script) +">" 
    //alert(str_1)
	document.write(str_1)
	if(b_navigatorTag)
		document.write("</OBJECT>")
	else
		document.write("</EMBED>")
}
function CmcIsLetter(n) {
	var str_letter = 'Q1W2E3R4T5Y6U7I8O9P0ASDFGHJKLZXCVBNMqwertyuiopasdfghjklzxcvbnm';
  for(var i=0; i<n.length; i++) {
	 		if ( str_letter.indexOf(n.charAt(i)) < 0) {
					alert ("输入非法的字符串");
					return false;		 		 	 			  
	 		}	
 }
 return true;			
}	
function CmcIsDateALargeThanB(m,n) {  
 		if ( !checkDate(m)) { return false; }
 		if ( !checkDate(n)) { return false; }
 		
		loc1=m.indexOf("-");
		if (loc1>0)
		{ 
			loc2=m.indexOf("-",loc1+1);
			if (loc2>0)
			{
				sub1=m.substring(0,loc1);
				sub2=m.substring(loc1+1,loc2);
				sub3=m.substring(loc2+1);
				if (sub2.substring(0,1)=="0") sub2 = sub2.substring(1,2);
				if (sub3.substring(0,1)=="0") sub3 = sub3.substring(1,2);				
				NN1=parseInt(sub1);
				YY2=parseInt(sub2);
				DD3=parseInt(sub3);
			}
		} 	
		
		loc11=n.indexOf("-");
		if (loc11>0)
		{ 
			loc22=n.indexOf("-",loc11+1);
			if (loc22>0)
			{
				sub11=n.substring(0,loc11);
				sub22=n.substring(loc11+1,loc22);
				sub33=n.substring(loc22+1);
				if (sub22.substring(0,1)=="0") sub22 = sub22.substring(1,2);
				if (sub33.substring(0,1)=="0") sub33 = sub33.substring(1,2);				
				NN11=parseInt(sub11);
				YY22=parseInt(sub22);
				DD33=parseInt(sub33);
			}
		}
		
		if ( NN1>NN11) { return true; }			
		if ( NN1==NN11 && YY2>YY22) { return true; }
		if ( NN1==NN11 && YY2==YY22 && DD3>=DD33) { return true; }
		return false;
 }
function CmcIsLargeThanZero(n) {
 	if ( isNaN(n))
	{
		alert ("必须输入数字");
		return false; 
	}
	loc=n.indexOf("-");
	if ( loc>0) { return false; }
	NN=parseInt(n);	
	if ( NN>=0) { return true; }			
	return false;
}	
function CmcIsFloatALargeThanB(m,n) {
 	if ( isNaN(m))
	{
		alert ("必须输入数字");
		return false; 
	}
 	if ( isNaN(n))
	{
		alert ("必须输入数字");
		return false; 
	}
	MM=parseFloat(m);	
	NN=parseFloat(n);	
	if ( MM>=NN) { return true;}
	return false;
}	
function CmcIsFloatBetweenOneAndZero(n) {
 	if ( isNaN(n))
	{
		alert ("必须输入数字");
		return false; 
	}
	NN=parseFloat(n);	
	if ( NN>=0 && NN<=1) { return true;}
	return false;
}	
