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

<title>商品打包</title>

<meta http-equiv="Content-Type" content="text/html; charset=gb2312">

<link rel="stylesheet" href="/cms/ebms.css">

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>

<script language="javascript" src="/cms/js/enter.js"></script>

<script language="javascript">
function href()
{
//window.location.href="0101.jsp"
window.returnValue="No selection"
window.close()
}
function submit2()
{
var restr=""
for(var i=0;i<form1.elements.length;i++){
if ((form1.elements[i].type=="checkbox") && (form1.elements[i].checked) && (form1.elements[i].value!="")){
restr+=form1.elements[i].value+" "
//document.write(restr)
}
}
window.returnValue=restr
window.close()
}
</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center"> 

    <td><span class="pt11blue">角 色 选 择</span><br>

      <form method="post" action="0101.jsp" name="form1">
        <table width="490" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt11">序列</td>
            <td class="pt11" align="center">选择</td>
            <td class="pt11">角色名称</td>
            <td class="pt11">选择</td>
            <td class="pt11">角色名称</td>
            <td class="pt11">选择</td>
            <td class="pt11">角色名称</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">1</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check1" value="总经理">
            </td>
            <td class="pt9">总经理</td>
            <td class="pt9"> 
              <input type="checkbox" name="check111" value="总经理">
            </td>
            <td class="pt9">总经理</td>
            <td class="pt9"> 
              <input type="checkbox" name="check112" value="总经理">
            </td>
            <td class="pt9">总经理</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">2</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check12" value="经理">
            </td>
            <td class="pt9">经理</td>
            <td class="pt9"> 
              <input type="checkbox" name="check122" value="经理">
            </td>
            <td class="pt9">理</td>
            <td class="pt9"> 
              <input type="checkbox" name="check123" value="经理">
            </td>
            <td class="pt9">经理</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">3</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check13" value="区域经理">
            </td>
            <td class="pt9">区域经理</td>
            <td class="pt9"> 
              <input type="checkbox" name="check132" value="区域经理">
            </td>
            <td class="pt9">区域经理</td>
            <td class="pt9"> 
              <input type="checkbox" name="check133" value="区域经理">
            </td>
            <td class="pt9">区域经理</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">4</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check14" value="店长">
            </td>
            <td class="pt9">店长</td>
            <td class="pt9"> 
              <input type="checkbox" name="check142" value="店长">
            </td>
            <td class="pt9">店长</td>
            <td class="pt9"> 
              <input type="checkbox" name="check143" value="店长">
            </td>
            <td class="pt9">店长</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">5</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check15" value="营业员">
            </td>
            <td class="pt9">营业员</td>
            <td class="pt9"> 
              <input type="checkbox" name="check152" value="营业员">
            </td>
            <td class="pt9">营业员</td>
            <td class="pt9"> 
              <input type="checkbox" name="check153" value="营业员">
            </td>
            <td class="pt9">营业员</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">6</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check16" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="checkbox" name="check116" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="checkbox" name="check1117" value="checkbox">
            </td>
            <td class="pt9">.. </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">7</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check17" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="checkbox" name="check117" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="checkbox" name="check1118" value="checkbox">
            </td>
            <td class="pt9">.. </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">8</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check18" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="checkbox" name="check118" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="checkbox" name="check1119" value="checkbox">
            </td>
            <td class="pt9">&nbsp; </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">9</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check19" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="checkbox" name="check119" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="checkbox" name="check11110" value="checkbox">
            </td>
            <td class="pt9">&nbsp; </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">10</td>
            <td class="pt9" align="center"> 
              <input type="checkbox" name="check110" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9"> 
              <input type="checkbox" name="check120" value="checkbox">
            </td>
            <td class="pt9">&nbsp;</td>
            <td class="pt9">
              <input type="checkbox" name="check11111" value="checkbox">
            </td>
            <td class="pt9">&nbsp; </td>
          </tr>
        </table>
        <br>

        <table border="0" cellspacing="0" cellpadding="0">
          <tr align="center"> 

            <td class="pt11"> 
              <input type="button" onfocus=clickbutton(this) name="b_selectall" value="全选(Alt+F1)" class="pt9" onClick="selectall()">
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt9" onClick="submit2()">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt9" onClick="reset()">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt9" onClick="href()">
            </td>

          </tr>

        </table>

        </form>

    </td>

  </tr>

</table>

</body>

</html>

