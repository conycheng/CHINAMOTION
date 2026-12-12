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
<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="../../../enter1.js"></script>
<script language="javascript">
function href1()
{
//window.location.href="020121.jsp"
form1.action="020121.jsp";
form1.submit();
}
function add()
{
//window.location.href="020100.jsp"
form1.action="020100.jsp";
form1.submit();
}
function CheckAll(form)
  {
  for (var i=0;i<form.elements.length;i++)
    {
    var e = form.elements[i];
    if (e.name != 'chkall')
       e.checked = form.chkall.checked;
    }
  }
function submit1(){
var num=0
for(var i=0;i<form1.elements.length;i++){
if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")){
num+=1
}
}
if(num==0 || num>1)
{alert("您只能请选择一个进行编缉!")
}
else {
document.form1.submit() }
}  
function submit2(){
var num=0
for(var i=0;i<form1.elements.length;i++){
if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")){
num+=1
}
}
if(num==0 )
{alert("您最少要选择一个才能删除!")
}else {
 if (confirm("您选择了删除"+num+"个记录?"))
     {document.write("hello") }
}
}
</script>
<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">
<form name="form1" method="post" action="020100.jsp" enctype="multipart/form-data">
  <p>&nbsp;</p>
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF">销 
        售 计 划 查 询 结 果</font></b></font> <font color="#0000FF"><b>表</b></font> 
        <br>
        <font color="#0000FF"><span class="pt9"> </span></font><br>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" bgcolor="#330099">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1">
                <tr bgcolor="#FFFFFF" align="center"> 
                  <td class="pt9" width="24">标志</td>
                  <td class="pt9" width="59">计划编号</td>
                  <td class="pt9" width="115">打包</td>
                  <td class="pt9" width="115">地点</td>
                  <td class="pt9" width="115">品类编号</td>
                  <td class="pt9" width="72">人员角色</td>
                  <td class="pt9" width="72">起日期</td>
                  <td class="pt9" width="72">止日期</td>
                  <td class="pt9" width="51">备注</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="24"> 
                    <input type="checkbox" name="checkbox" value="checkbox">
                  </td>
                  <td width="59">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="51">&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="24"> 
                    <input type="checkbox" name="checkbox2" value="checkbox">
                  </td>
                  <td width="59">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="51">&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="24"> 
                    <input type="checkbox" name="checkbox3" value="checkbox">
                  </td>
                  <td width="59">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="51">&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="24"> 
                    <input type="checkbox" name="checkbox4" value="checkbox">
                  </td>
                  <td width="59">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="51">&nbsp;</td>
                </tr>
                <tr bgcolor="#FFFFFF"> 
                  <td width="24"> 
                    <input type="checkbox" name="checkbox5" value="checkbox">
                  </td>
                  <td width="59">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="115">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="72">&nbsp;</td>
                  <td width="51">&nbsp;</td>
                </tr>
              </table>
            </td>
          </tr>
        </table>
        <font color="#0000FF"><span class="pt9">
        <input type="checkbox" name="chkall" value="checkbox" Onclick="CheckAll(this.form)">
        全选</span></font><br>
        <input type="button" onfocus=clickbutton(this) name="b_add" value="新增(F7)" onClick="add()">
        <input type="button" onfocus=clickbutton(this) name="b_edit" value="编辑(F5)" Onclick="submit1()">
        <input type="button" onfocus=clickbutton(this) name="b_delete" value="删除(F8)" Onclick="submit2()">
        <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" Onclick="href1()">
      </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>
