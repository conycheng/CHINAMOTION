<%@ page contentType="text/html;charset=gb2312" import ="client.cm.ebms.cmc.share.*"%>
<%
int i_next=1;
%>
<html>

<head>
<script language="javascript" src="quickey.js"></script>
<script language="javascript" src="enter.js"></script>
<script langugage="javascript">
function bbb(){
form1.submit();
}
</script>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<style type="text/css">

<!--

.pt9 {  font-family: "宋体"; font-size: 9pt; text-decoration: none}

.pt11 {  font-family: "宋体"; font-size: 11pt; text-decoration: none}

a:link {  text-decoration: none}

a:hover {  text-decoration: underline}

input{font-size:9pt}

table{}

-->

</style>
</head>



<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF"   onload="foc()">

<table width="616" border="0" cellspacing="0" cellpadding="0" height="100%" align="center" background="image/red.gif">

  <tr valign="top"> 

    <td width="2" bgcolor="#FFFFFF"></td>

    <td width="1" bgcolor="#000000"></td>

    <td width="610" align="center"> 
      <table width="100%" border="0" cellspacing="0" cellpadding="0">

        <tr> 

          <td bgcolor="#FFFFFF" colspan="2"> 

            <div align="right"><img src="image/top3.gif" width="610" height="83"></div>

          </td>

        </tr>

      </table>

      <br>

            <br>
      <br>
      <b><font color="#FF3366">欢迎使用CMC正式版<a href="mailto:shi.liang@china-motion.com"><br>
      <br>
      </a></font></b><br>
      <br>

            

      <form method="post" name="form1" action="second2.jsp">
        <table width="50%" cellspacing="0" cellpadding="0" align="center" border="0">
          <tr> 
            <td background="image/little.gif"></td>
          </tr>
          <tr align="center"> 
            <td class="pt11" height="40"><font color="#DF0B7A"><img src="image/an.gif" width="8" height="8"> 
              仓库/店面号:
<input type="text" name="textbox3" size="21" onfocus=next(this)>
              </font></td>
          </tr>
          <tr align="center"> 
            <td height="1" background="image/little.gif"></td>
          </tr>
          
          <tr align="center"> 
            <td class="pt11" height="40"> 
              <p><font color="#DF0B7A"><img src="image/an.gif" WIDTH="8" HEIGHT="8"> 
                用户编号:</font>
<input type="text" name="textbox" size="25" onfocus=next(this)>
              </p>
            </td>
          </tr>
          
          <tr align="center"> 
            <td height="1" background="image/little.gif"></td>
          </tr>
          <tr align="center"> 
            <td class="pt11" height="40"><font color="#DF0B7A"><img src="image/an.gif" WIDTH="8" HEIGHT="8"> 
              用户密码:</font> 
              <input type="password" name="textbox2" size="25"  onfocus=next(this)>
            </td>
          </tr>
          <tr> 
            <td align="center" height="1" background="image/little.gif"></td>
          </tr>
          <tr align="center" valign="middle"> 
            <td colspan="2" height="60"> 
          
              <input type="button" name="b_submit" value="用户登陆(F2)" class="pt9" onclick=bbb()>
              <input type="button" name="b_reset" value="用户重录(Alt+F3)" class="pt9" 	onclick=reset()>
            </td>
          </tr>
        </table>
     <br>
      </form>

            <div align="center"> 

              <p><font class="pt9"> <br>

                <br>

                </font> </p>

              
        <p><font class="pt9"><br>
          <br>
          <br>
          <br>
          <br>
          </font> <font class="pt9"><br>
          深圳润迅信息技术有限公司<br>
          Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.<br>
          E_mail:<a href="mailto:ebms@cm.com.cn"><font class="pt9">ebms@cm.com.cn</font></a> 
          </font></p>

            </div>

          

    </td>

    <td width="1" bgcolor="#000000"> </td>

    <td width="2" bgcolor="#FFFFFF"> </td>

  </tr>

</table>

</body>

</html>

<%
	Boolean B_CM_Login=new Boolean(false);
	session.setAttribute("CM.EBMS.CMC.LOGIN",B_CM_Login);
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1.ResetSystemParameter("http://localhost:7001/");
%>
