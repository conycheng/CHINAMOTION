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
String report_permiss_function_id="bb00303";
%>
<%@ include file="permiss.jsp"%>
<%
if (!LoginCheck.isTruely(request,response))  return;
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
%>
<%
server.cm.ebms.cmc.share.DailyReport DailyReport_Tmp = new server.cm.ebms.cmc.share.DailyReport();
String ST_now=new String("");
java.text.SimpleDateFormat formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
ST_now = formater.format(new java.util.Date());

server.cm.ebms.cmc.share.CtReportResult CtReportResult_Tmp = new server.cm.ebms.cmc.share.CtReportResult();
Hashtable Hashtable_Site = new Hashtable();
Vector Vector_Site = new Vector();
Hashtable_Site = CtReportResult_Tmp.getSite();
int i_ErrorNo=CtReportResult_Tmp.getReturnNo();
if (i_ErrorNo!=0){
%>
	<script language="javascript">
		alert("<%=CtReportResult_Tmp.getErrMsg()%>");
		javascript:history.back();
	</script>
<%
}
%>
<script language="javascript" src="../../quickey.js"></script>
<script language="javascript" src="../../enter.js"></script>
<script language="javascript" src="../../CheckAll.js"></script>

<script language="javascript">

function a()
{
window.showModalDialog("0107-0060103.jsp")
}
function aaaa(a)
{
document.all('check'+a).click()
}
</script>

<html>

<head>

<title>Untitled Document</title>

<link rel="stylesheet" href="../../ebms.css">

<link rel="stylesheet" href="ebms.css" type="text/css">
</head>
<body onload="foc()">

<table border="0" cellspacing="0" cellpadding="0" align="center" width="530">
  <tr align="center" valign="middle">
    <td>
      <p><b class="pt11"><font color="#0000FF">营业员/营业点销售明细报表<br>
        </font></b></p>
         <form name="form1" method="post" action="">
        <input type="radio" name="radio1" value="0" checked onclick=aaa() onfocus=next(this)>
        营业点
        <input type="radio" name="radio1" value="1" onclick=bbb() onfocus=next(this)>
        营业员
<table width="320" border="0" cellspacing="1" cellpadding="1" class="pt9" height="27" bgcolor="#003399">

          <tr bgcolor="#FFFFFF"> 

            <td height="20" align="right" bgcolor="#EBEBEB" width="74"> 时间：</td>

            <td height="20" colspan="2">

              <input type="text" name="textfield" class="pt9" size="10"  value="<%=ST_now%>" onfocus=next(this) CM_EBMS_CMC_Check="date" CM_EBMS_CMC_Title="时间" >

              至

              <input type="text" name="textfield2" class="pt9" size="10" value="<%=ST_now%>" onfocus=next(this) CM_EBMS_CMC_Check="date" CM_EBMS_CMC_Title="时间" >

            </td>

          </tr>

          <tr bgcolor="#FFFFFF">

            <td height="37" align="right" bgcolor="#EBEBEB" width="74">营业点名称：</td>

            <td height="37" colspan="2"> 
              <select name="textfield3" size="1" onfocus=next(this)>
              <%if (Hashtable_Site.size()>0){
              		Vector_Site=new Vector();
		              for (int i=0;i<Hashtable_Site.size();i++){
		              	Vector_Site=new Vector();
		              	Vector_Site=(Vector)Hashtable_Site.get(new Integer(i));
              %>
				            <option value="<%=Vector_Site.elementAt(0)%>"><%=Vector_Site.elementAt(1)%></option>
              <%
		              }
              }
              %>
              </select>
            </td>

          </tr>

          <tr bgcolor="#FFFFFF">

            <td height="20" align="right" bgcolor="#EBEBEB" width="74">营业员名称：</td>

            <td height="20" colspan="2">

              <input type="text" name="textfield32" class="pt9" disabled onfocus=next(this)>

            </td>

          </tr>

        </table>

        <p> 
          <input type="radio" name="radio2" value="0" checked onFocus=next(this)>
          按产品类别统计 
          <input type="radio" name="radio2" value="1" onFocus=next(this)>
          按供应商统计</p>
        <p> 
          <input type="button" name="b_submit" value="查询(F2)" class="pt11" onclick=CheckAllValid("0130_bridge.jsp")>
          <input type="button" name="b_exit" value="退出(F12)" class="pt11" onclick=window.close()>
        </p>
        </form>

      </td>

    </tr>

  </table>
<p><script language="javascript">
function aaa()
{
form1.textfield3.disabled=false
form1.textfield32.disabled=true
form1.textfield32.value=""
}
function bbb(){
form1.textfield3.disabled=true
form1.textfield32.disabled=false
form1.textfield3.value=""
}

</script>
</p>
<table width="500" border="0" align="center" cellpadding="0" cellspacing="0">
  <tr bgcolor="#EBEBEB"> 
    <td colspan="2" height="25" class="pt11"> 
      <p align="left"> <font color="#0000FF">说明：此报表反映在任意时间段内各营业点及营业员的销售明细情况。</font></p>
    </td>
  </tr>
  <tr> 
    <td width="48" height="25" class="pt11" bgcolor="#EBEBEB"><font color="#0000FF"></font></td>
    <td width="482" height="25" class="pt11" bgcolor="#EBEBEB"><font color="#0000FF">该表采用两种统计方式：</font></td>
  </tr>
  <tr> 
    <td width="48" height="25" class="pt11" bgcolor="#EBEBEB"><font color="#0000FF"></font></td>
    <td width="482" height="25" class="pt11" bgcolor="#EBEBEB"><font color="#0000FF">1、按产品类别统计。</font></td>
  </tr>
  <tr> 
    <td width="48" height="25" class="pt11" bgcolor="#EBEBEB">&nbsp;</td>
    <td width="482" height="25" class="pt11" bgcolor="#EBEBEB"><font color="#0000FF">2、按供应商统计。</font></td>
  </tr>
</table>
</body></html>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
