<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		周浩靓
Updated：		
Date：			2001-03-28
-->
<%@ page contentType="text/html;charset=gb2312" %>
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

<script language="javascript" src="/cms/js/quickey.js"></script> <script language="javascript" src="/cms/js/enter.js"></script><script language="javascript" src="/cms/js/CheckAll.js"></script>
 
<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
<script language="javascript">
function href0()
{
parent.location.href="indexout.jsp"
}
function aaa()
{
window.alert("You have put successfully!")
}
function href3()
{
alert("正在打印，请稍候!")
}

</script>
<script language="javascript" src="enter.js"></script>
<script language="javascript" src="/cms/js/quickey.js"></script> <script language="javascript" src="/cms/js/enter.js"></script><script language="javascript" src="/cms/js/CheckAll.js"></script>
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" onload="foc()">
<div align="center">
  <pre><b class="pt11"><font color="#0000FF"><span class="pt11">eBMS-CMC系统管理</span></font></b></pre>
</div>
<p align="center"><span class="pt11"><b>入库单</b> </span></p>
<div align="center">
  <table width="530" border="0" cellspacing="0" cellpadding="0">
    <tr align="center"> 
      <td> 
        <form method="post" action="" name="form1">
          <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt11" align="center">
          <tr> 
            <td height="30">入库单号:</td>
            <td class="pt11">入库时间:</td>
          </tr>
          <tr> 
            <td height="30"> 
              <p align="left">入库地点:</p>
            </td>
            <td>&nbsp;</td>
          </tr>
          <tr> 
            <td height="30">供 应 商:</td>
            <td>&nbsp;</td>
          </tr>
        </table>
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
            <td> 
                <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                  <tr> 
                    <td bgcolor="#FFFFFF" class="pt9" width="80" align="right" height="35"> 
                      <div align="center">批次编码</div>
                    </td>
                    <td bgcolor="#FFFFFF" class="pt9" width="139" align="center"> 
                      名称</td>
                    <td bgcolor="#FFFFFF" width="50" align="right" class="pt9"> 
                      <p align="center">商品类别 
                    </td>
                    <td bgcolor="#FFFFFF" width="41" align="center" class="pt9">单位</td>
                    <td bgcolor="#FFFFFF" width="42" align="center" class="pt9"> 
                      数量</td>
                    <td bgcolor="#FFFFFF" width="104" align="center" class="pt9"> 
                      备注 </td>
                  </tr>
                  <tr> 
                    <td bgcolor="#FFFFFF" class="pt9" align="right" height="35" width="80">&nbsp;</td>
                    <td bgcolor="#FFFFFF" class="pt9" align="center" width="139">&nbsp; 
                    </td>
                    <td bgcolor="#FFFFFF" align="right" class="pt9" width="50"> 
                      <p align="center">&nbsp;</p>
                    </td>
                    <td bgcolor="#FFFFFF" align="center" width="41">&nbsp;</td>
                    <td bgcolor="#FFFFFF" align="center" width="42">&nbsp; </td>
                    <td bgcolor="#FFFFFF" align="center" width="104"> 　 </td>
                  </tr>
                  <tr> 
                    <td bgcolor="#FFFFFF" class="pt9" align="right" height="35" width="80">&nbsp;</td>
                    <td bgcolor="#FFFFFF" class="pt9" align="center" width="139">&nbsp; 
                    </td>
                    <td bgcolor="#FFFFFF" align="right" class="pt9" width="50"> 
                      <p align="center">&nbsp;</p>
                    </td>
                    <td bgcolor="#FFFFFF" align="center" width="41">&nbsp;</td>
                    <td bgcolor="#FFFFFF" align="center" width="42">&nbsp; </td>
                    <td bgcolor="#FFFFFF" align="center" width="104"> 　 </td>
                  </tr>
                  <tr> 
                    <td bgcolor="#FFFFFF" class="pt9" align="right" height="35" colspan="3"> 
                      <p align="left">&nbsp;&nbsp;&nbsp; 合&nbsp;&nbsp;&nbsp; 计: 
                    </td>
                    <td bgcolor="#FFFFFF" align="center" width="41">&nbsp;</td>
                    <td bgcolor="#FFFFFF" align="center" width="42">&nbsp; </td>
                    <td bgcolor="#FFFFFF" align="center" width="104"> 　 </td>
                  </tr>
                </table>
            </td>
          </tr>
        </table>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr> 
            <td height="40" class="pt11">仓库验收:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
              采购:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 审核:&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; 
              制单:</td>
          </tr>
        </table>
          <br>
            
                    
                    <input type="button"  onfocus=clickbutton(this)   name="b_print" value="打印(Alt+P)"  onclick="href3()" class="pt11">
                    <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onclick="href0()" class="pt11">
        </form>
      </td>
    </tr>
  </table>
</div>
</body></html>   
