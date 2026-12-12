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
String 	report_permiss_function_id="bb00304";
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
  	alert("读供应商代码错误！！！");
  </script>
<%
}
ResultSet res ;
String ST_sql=new String("");
ST_sql="select supply_id,supply_name from supplier order by supply_id";		
res = dbObj.DBSelect(ST_sql);
if(res==null)
{
 	dbObj.DBClose();
%>
	<script language="javascript">
  	alert("供应商代码为空！！！");
  </script>
<%
}
Hashtable Hashtable_supply=new Hashtable();
Vector Vector_supply=new Vector();
String ST_supply_id=new String("");
String ST_supply_name=new String("");
int count=0;
try
{
	while(res.next()){
		Vector_supply=new Vector();
		ST_supply_id=new String("");
		ST_supply_name=new String("");
		ST_supply_id=res.getString("supply_id");
		ST_supply_name=res.getString("supply_name");
		Vector_supply.add(ST_supply_id);
		Vector_supply.add(ST_supply_id+" "+ST_supply_name);
		Hashtable_supply.put(new Integer(count++),Vector_supply);
	}
}
catch(Exception e){
	  dbObj.DBClose();
%>
	<script language="javascript">
  	alert("读供应商数据时错误！！！");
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
      <p><b class="pt11"><font color="#0000FF">供应商产品销售报表</font></b></p>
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
            <td height="20" align="right" bgcolor="#EBEBEB" width="74">供应商：</td>
            <td height="20" colspan="2">
              <select name="supply" size="1" onfocus=next(this)>
              <%if (Hashtable_supply.size()>0){
              		Vector_supply=new Vector();
		              for (int i=0;i<Hashtable_supply.size();i++){
		              	Vector_supply=new Vector();
		              	Vector_supply=(Vector)Hashtable_supply.get(new Integer(i));
              %>
				            <option value="<%=Vector_supply.elementAt(0)%>"><%=Vector_supply.elementAt(1)%></option>
              <%
		              }
              }
              %>
              </select>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_submit" value="查询(F2)" class="pt11" onclick=CheckAllValid("0140_bridge.jsp")>
        <input type="button" name="b_exit" value="退出(F12)" class="pt11" onclick=window.close()>
      </form>           
      </td>           
    </tr>           
  </table>  
  
</p>
<table width="500" border="0" align="center" cellpadding="0" cellspacing="0">
  <tr bgcolor="#EBEBEB"> 
    <td colspan="2" height="25" class="pt11"> 
      <p align="left"> <font color="#0000FF">说明：此报表按供应商、营业点、商品型号、零售价进行统计各种产品的销售情况。</font></p>
    </td>
  </tr>
</table>

</body>
</html>           
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>

