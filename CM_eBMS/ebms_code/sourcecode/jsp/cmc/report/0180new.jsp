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
				java.sql.*,
				client.cm.ebms.cmc.share.*
				"
%>
<%
String 	report_permiss_function_id="bb00306";
%>
<%@ include file="permiss.jsp"%>
<%
if (!LoginCheck.isTruely(request,response))  return;
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
%>
<%
session.removeAttribute("cm.ebms.cmc.Hashtable_save");
server.cm.ebms.cmc.share.DailyReport DailyReport_Tmp = new server.cm.ebms.cmc.share.DailyReport();
String ST_now=new String("");
java.text.SimpleDateFormat formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
ST_now = formater.format(new java.util.Date());

cm.CMData dbObj=new cm.CMData();
if(dbObj.DBConnect()!=0)
{
 	dbObj.DBClose();
%>
	<script language="javascript">
  	alert("手机品牌为空！！！");
  </script>
<%
}
ResultSet res ;
String ST_sql=new String("");
ST_sql="select code,descript from mobile_kind order by code";		
res = dbObj.DBSelect(ST_sql);
if(res==null)
{
 	dbObj.DBClose();
%>
	<script language="javascript">
  	alert("读手机品牌错误1！！！");
  </script>
<%
}
Hashtable Hashtable_mobile=new Hashtable();
Vector Vector_mobile=new Vector();
String ST_code=new String("");
String ST_descript=new String("");
int count=0;
try
{
	while(res.next()){
		Vector_mobile=new Vector();
		ST_code=new String("");
		ST_descript=new String("");
		ST_code=res.getString("code");
		ST_descript=res.getString("descript");
		Vector_mobile.add(ST_code);
		Vector_mobile.add(ST_code+" "+ST_descript);
		Hashtable_mobile.put(new Integer(count++),Vector_mobile);
	}   
}
catch(Exception e){
	  dbObj.DBClose();
%>
	<script language="javascript">
  	alert("读手机品牌错误2！！！");
  </script>
<%
}
%>
<script language="javascript" src="../../quickey.js"></script>
<script language="javascript" src="../../enter.js"></script>
<script language="javascript" src="../../CheckAll.js"></script>
<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="../../ebms.css">
</head>
<body onload="foc()">
<table border="0" cellspacing="0" cellpadding="0" align="center" width="530">
  <tr align="center" valign="middle"> 
    <td> 
      <p><b class="pt11"><font color="#0000FF">营业点手机进、销、存报表</font></b></p>
         <form name="form1" method="post" action=""> 
        <table width="320" border="0" cellspacing="1" cellpadding="1" class="pt9" height="27" bgcolor="#003399">
          <tr bgcolor="#FFFFFF"> 
            <td height="20" align="right" bgcolor="#EBEBEB" width="74"> 时间：</td>
            <td height="20" colspan="2"> 
              <input type="text" name="textfield" class="pt9" size="10" value="<%=ST_now%>" onfocus=next(this) CM_EBMS_CMC_Check="date" CM_EBMS_CMC_Title="时间">
              至 
              <input type="text" name="textfield2" class="pt9" size="10" value="<%=ST_now%>" onfocus=next(this) CM_EBMS_CMC_Check="date" CM_EBMS_CMC_Title="时间">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF">
            <td height="20" align="right" bgcolor="#EBEBEB" width="74">手机品牌:</td>
            <td height="20" colspan="2">
              <select name="mobile" size="1" onfocus=next(this)>
              <%if (Hashtable_mobile.size()>0){
              		Vector_mobile=new Vector();
		              for (int i=0;i<Hashtable_mobile.size();i++){
		              	Vector_mobile=new Vector();
		              	Vector_mobile=(Vector)Hashtable_mobile.get(new Integer(i));
              %>
				            <option value="<%=Vector_mobile.elementAt(0)%>"><%=Vector_mobile.elementAt(1)%></option>
              <%
		              }
              }
              %>
              </select>
            </td>
          </tr>
        </table>
        <p>
          <input type="radio" name="radio2" value="0" checked onclick=bbb() onFocus=next(this)>
          销售查询
          <input type="radio" name="radio2" value="1" onclick=aaa() onFocus=next(this)>
          库存查询
					<input type="radio" name="radio2" value="2" onclick=bbb() onFocus=next(this)>
          收入查询<br>
          <input type="button" name="b_submit" value="查询(F2)" class="pt11" onclick=CheckAllValid("0180new_bridge.jsp")>
          <input type="button" name="b_exit" value="退出(F12)" class="pt11" onclick=window.close()>
        </p>
        </form>           
      </td>           
    </tr>           
  </table>    
  
  </p>
<table width="500" border="0" align="center" cellpadding="0" cellspacing="0">
  <tr bgcolor="#EBEBEB"> 
    <td width="52" height="39" class="pt11"><font color="#0000FF">说明：</font></td>
    <td colspan="2" height="39" class="pt11"> 
      <p align="left"> <font color="#0000FF">此报表反映任意时间段内各类手机的销售及库存情况（可提供某一品牌或所有品手机的销售及库存情况）。</font></p>
    </td>
  </tr>
  <tr bgcolor="#EBEBEB"> 
    <td width="52" height="25" class="pt11">&nbsp;</td>
    <td class="pt11" width="108"><font color="#0000FF">1、销售数——</font></td>
    <td class="pt11" width="340"><font color="#0000FF">指营业点的销售数量。</font></td>
  </tr>
  <tr bgcolor="#EBEBEB"> 
    <td width="52" height="25" class="pt11">&nbsp;</td>
    <td class="pt11"><font color="#0000FF">2、库存数——</font></td>
    <td class="pt11"><font color="#0000FF">指营业点的即时库存数。</font></td>
  </tr>
  <tr bgcolor="#EBEBEB"> 
    <td width="52" height="25" class="pt11">&nbsp;</td>
    <td class="pt11"><font color="#0000FF">3、收入数——</font></td>
    <td class="pt11"><font color="#0000FF">指营业点（含总仓）间的互调数。（调入为正；调出为负）</font></td>
  </tr>
</table>        

<script language="javascript">
function aaa()
{
form1.textfield.value="<%=ST_now%>"
form1.textfield2.value="<%=ST_now%>"
form1.textfield.disabled=true
form1.textfield2.disabled=true
form1.mobile.focus()
}
function bbb(){
form1.textfield.value="<%=ST_now%>"
form1.textfield2.value="<%=ST_now%>"
form1.textfield.disabled=false
form1.textfield2.disabled=false
form1.textfield.focus()
form1.textfield.select()
}
</script>

</body>
</html>           
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>

