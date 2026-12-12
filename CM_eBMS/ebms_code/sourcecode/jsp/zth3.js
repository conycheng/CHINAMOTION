/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
function click_special(a,b)
{
  document.form1.Hidden_Select_Name.value=b;
  document.form1.action=a;
  document.form1.submit();
}

function press_first(a)
{ 
  document.form1.Hidden_Button.value = "first";
  document.form1.action=a;
  document.form1.submit();  
}

function press_previous(a)
{ document.form1.Hidden_Button.value = "previous";
  document.form1.action=a;
  document.form1.submit();  
}

function press_next(a)
{ 
  document.form1.Hidden_Button.value = "next";
  document.form1.action=a;
  document.form1.submit();  
}

function press_last(a)
{ 
  document.form1.Hidden_Button.value = "last";
  document.form1.action=a;
  document.form1.submit();  
}

function press_return(a)
{ 
  document.form1.Hidden_Button.value = "return";
  document.form1.action=a;
  document.form1.submit();  
}

function press_add(a)
{
document.form1.Hidden_Button.value = "add";
document.form1.action=a;
document.form1.submit();
}

function press_delete(a)
{
var num=0
for(var i=0;i<form1.elements.length;i++){
   if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")){
      num+=1
   }
}
if(num==0 ){
   alert("您最少要选择一个才能删除!")
}else {
 if (confirm("您选择了删除"+num+"个记录?")){
    document.form1.Hidden_Button.value = "delete";
    document.form1.action=a;
    document.form1.submit();
 }
}
}

function press_update(a)
{
var num=0
for(var i=0;i<form1.elements.length;i++){
   if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")){
      num+=1
   }
}
if(num==0 || num>1){
   alert("您只能请选择一个进行编缉!")
}
else {
   document.form1.Hidden_Button.value = "update";
   document.form1.action=a;
   document.form1.submit();
}
}

function CheckAll(form)
{ var hidden_value='';
  for (var i=0;i<form.elements.length;i++){
    var e = form.elements[i];
    if (e.name.substring(0,5) == 'check')  e.checked = form.chkall.checked;
    if (e.name.substring(0,5) == 'check' && e.checked) hidden_value = e.value + '||' +  hidden_value;       
  }
  document.form1.Hidden_Check.value = hidden_value;
}

function check()
{ var hidden_value='';
  for (var i=0;i<form1.elements.length;i++){
    var e = form1.elements[i];
    if (e.name.substring(0,5) == 'check' && e.checked){
       hidden_value = e.value + '||' +  hidden_value;
    }
  }
  document.form1.Hidden_Check.value = hidden_value;
}
