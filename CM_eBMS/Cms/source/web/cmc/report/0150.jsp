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
String 	report_permiss_function_id="bb00305";
%>
<%@ include file="permiss.jsp"%>
<%
if (!LoginCheck.isTruely(request,response))  return;
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
%>
<%
session.removeAttribute("cm.ebms.cmc.Hashtable_save");
server.cm.ebms.cmc.share.CtReportResult CtReportResult_Tmp = new server.cm.ebms.cmc.share.CtReportResult();
String ST_now=new String("");
java.text.SimpleDateFormat formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
ST_now = formater.format(new java.util.Date());

cm.CMData dbObj=new cm.CMData();
if(dbObj.DBConnect()!=0)
{
 	dbObj.DBClose();
%>
	<script language="javascript">
  	alert("读营业点代码错误！！！");
  </script>
<%
}
ResultSet res ;
String ST_sql=new String("");
ST_sql="select stor_id,stor_name from store order by stor_id";		
res = dbObj.DBSelect(ST_sql);
if(res==null)
{
 	dbObj.DBClose();
%>
	<script language="javascript">
  	alert("营业点代码为空！！！");
  </script>
<%
}
Hashtable Hashtable_store=new Hashtable();
Vector Vector_store=new Vector();
String ST_store_id=new String("");
String ST_store_name=new String("");
int count=0;
try
{
	while(res.next()){
		Vector_store=new Vector();
		ST_store_id=new String("");
		ST_store_name=new String("");
		ST_store_id=res.getString("stor_id");
		ST_store_name=res.getString("stor_name");
		Vector_store.add(ST_store_id);
		Vector_store.add(ST_store_id+" "+ST_store_name);
		Hashtable_store.put(new Integer(count++),Vector_store);
	}
}
catch(Exception e){
	  dbObj.DBClose();
%>
	<script language="javascript">
  	alert("读营业点数据时错误！！！");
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
      <p><b class="pt11"><font color="#0000FF">营业点收发报表</font></b></p>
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
            <td height="20" align="right" bgcolor="#EBEBEB" width="74">营业点：</td>
            <td height="20" colspan="2">
              <select name="TranSite" size="1" onfocus=next(this)>
              <%if (Hashtable_store.size()>0){
              		Vector_store=new Vector();
		              for (int i=0;i<Hashtable_store.size();i++){
		              	Vector_store=new Vector();
		              	Vector_store=(Vector)Hashtable_store.get(new Integer(i));
              %>
				            <option value="<%=Vector_store.elementAt(0)%>"><%=Vector_store.elementAt(1)%></option>
              <%
		              }
              }
              %>
              </select>
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_submit" value="查询(F2)" class="pt11" onclick=CheckAllValid("0150_bridge.jsp")>
        <input type="button" name="b_exit" value="退出(F12)" class="pt11" onclick=window.close()>
      </form>           
      </td>           
    </tr>           
  </table>            
  

</p>
<table width="500" border="0" align="center" cellpadding="0" cellspacing="0">
  <tr bgcolor="#EBEBEB"> 
    <td width="50" height="25" class="pt11"><font color="#0000FF">说明：</font></td>
    <td width="450" height="25" class="pt11"><font color="#0000FF">此报表反映在任意时间段内各营业点的商品的销售及库存收支情况。</font></td>
  </tr>
  <tr bgcolor="#EBEBEB">
    <td colspan="2" height="25" class="pt11"><font color="#0000FF">1、库存发出数 = 销售数（含销售、退货、换货）</font></td>
  </tr>
  <tr bgcolor="#EBEBEB"> 
    <td colspan="2" height="25" class="pt11"> 
      <p align="left"><font color="#0000FF">2、库存收入数 = 调入数-调出数+入库数-退厂数</font></p>
    </td>
  </tr>
</table>

</body>
</html>           
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>

