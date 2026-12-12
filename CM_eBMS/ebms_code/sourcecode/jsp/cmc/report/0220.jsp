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

cm.CMData dbObj=new cm.CMData();
if(dbObj.DBConnect()!=0)
{
 	dbObj.DBClose();
%>
	<script language="javascript">
  	alert("连接数据库失败！！！");
  </script>
<%
}
ResultSet res ;
String ST_sql=new String("");
ST_sql="select distinct kind,descript from model_kind order by kind";		
res = dbObj.DBSelect(ST_sql);
if(res==null)
{
 	dbObj.DBClose();
%>
	<script language="javascript">
  	alert("读商品类别错误1！！！");
  </script>
<%
}
Hashtable Hashtable_kind=new Hashtable();
Vector Vector_kind=new Vector();
String ST_kind=new String("");
String ST_descript=new String("");
int count=0;
try
{
	while(res.next()){
		Vector_kind=new Vector();
		ST_kind=new String("");
		ST_descript=new String("");
		ST_kind=res.getString("kind");
		ST_descript=res.getString("descript");
		Vector_kind.add(ST_kind);
		Vector_kind.add(ST_kind+" "+ST_descript);
		Hashtable_kind.put(new Integer(count++),Vector_kind);
	}   
}
catch(Exception e){
	  dbObj.DBClose();
%>
	<script language="javascript">
  	alert("读商品类别错误2！！！");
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
      <p><b class="pt11"><font color="#0000FF">统计分析报表</font></b></p>
         <form name="form1" method="post" action=""> 
        <table width="320" border="0" cellspacing="1" cellpadding="1" class="pt9" height="27" bgcolor="#003399">
          <tr bgcolor="#FFFFFF"> 
            <td height="20" align="right" bgcolor="#EBEBEB" width="74">营业点:</td>
            <td height="20" colspan="2"> 
              <select name="select" size="1" onFocus=next(this)>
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
            <td height="20" align="right" bgcolor="#EBEBEB" width="74">商品类别:</td>
            <td height="20" colspan="2"> 
              <select name="mobile" size="1" onFocus=next(this)>
                <%if (Hashtable_kind.size()>0){
              		Vector_kind=new Vector();
		              for (int i=0;i<Hashtable_kind.size();i++){
		              	Vector_kind=new Vector();
		              	Vector_kind=(Vector)Hashtable_kind.get(new Integer(i));
              %>
                <option value="<%=Vector_kind.elementAt(0)%>"><%=Vector_kind.elementAt(1)%></option>
                <%
		              }
              }
              %>
              </select>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td height="20" align="right" bgcolor="#EBEBEB" width="74"> 时间：</td>
            <td height="20" colspan="2"> 
              <input type="text" name="textfield" class="pt9" size="10" value="<%=ST_now%>" onfocus=next(this) CM_EBMS_CMC_Check="date" CM_EBMS_CMC_Title="时间">
              至 
              <input type="text" name="textfield2" class="pt9" size="10" value="<%=ST_now%>" onfocus=next(this) CM_EBMS_CMC_Check="date" CM_EBMS_CMC_Title="时间">
            </td>
          </tr>
        </table>
        <br>
        <input type="button" name="b_submit" value="查询(F2)" class="pt11" onclick=CheckAllValid("0180_bridge.jsp")>
        <input type="button" name="b_exit" value="退出(F12)" class="pt11" onclick=window.close()>
      </form>           
      </td>           
    </tr>           
  </table>            
</body>
</html>           
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>

