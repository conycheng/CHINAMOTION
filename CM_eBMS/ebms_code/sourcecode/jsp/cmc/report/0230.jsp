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
String 	report_permiss_function_id="bb00301";
%>
<%@ include file="permiss.jsp"%>
<%
if (!LoginCheck.isTruely(request,response))  return;
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
%>
<%
server.cm.ebms.cmc.share.ProfitReport ProfitReport_Tmp = new server.cm.ebms.cmc.share.ProfitReport();
//java.util.Date Date_now=new java.util.Date();
String ST_now=new String("");
java.text.SimpleDateFormat formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
ST_now = formater.format(new java.util.Date());
//ST_now=ProfitReport.DatetoString(Date_now,9);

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

</head>
<body onload="foc()">

<table border="0" cellspacing="0" cellpadding="0" align="center" width="530">
  <tr align="center" valign="middle">
    <td>
      <p><b class="pt11"><font color="#0000FF">营 业 点/营 业 员 毛 利 日/月 报 表<br>
        </font></b></p>
         <form name="form1" method="post" action="">
        <input type="radio" name="radio1" value="0" checked onclick=aaa() onfocus=next(this)>
        营业点
        <input type="radio" name="radio1" value="1" onclick=bbb() onfocus=next(this) selected >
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

            <td height="20" align="right" bgcolor="#EBEBEB" width="74">营业点名称：</td>

            <td height="20" colspan="2">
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

              <input type="text" name="textfield32" class="pt9" onfocus=next(this) disabled >

            </td>

          </tr>

        </table>

        <br>

        <input type="button" name="b_submit" value="查询(F2)" class="pt11" onclick=CheckAllValid("0230_bridge.jsp")>

        <input type="button" name="b_exit" value="退出(F12)" class="pt11" onclick=window.close()>

      </form>

      </td>

    </tr>

  </table>
<script language="javascript">
function aaa()
{
form1.textfield32.disabled=true
form1.textfield3.disabled=false
form1.textfield3.value="<%=XiTong_Value.getDTDStoreIdValue()%>"
form1.textfield3.selected=true
form1.textfield32.value=""
}
function bbb(){
form1.textfield3.disabled=true
form1.textfield32.disabled=false
form1.textfield3.value=""
form1.textfield32.value="<%=XiTong_Value.getDTDNameValue()%>"
form1.textfield32.selected=true
}

</script>

</p>
<table width="500" border="0" align="center" cellpadding="0" cellspacing="0">
  <tr bgcolor="#EBEBEB"> 
    <td colspan="2" height="25" class="pt11"> 
      <p align="left"> <font color="#0000FF">说明：此报表反映在任意时间段内各营业点及营业员的销售及毛利情况。</font></p>
    </td>
  </tr>
</table>

</body></html>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
