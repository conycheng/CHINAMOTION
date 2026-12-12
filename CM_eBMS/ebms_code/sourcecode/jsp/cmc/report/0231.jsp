<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html; charset=gb2312" %>
<%@
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				java.sql.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%>
<%
if (!LoginCheck.isTruely(request,response))  return;
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
%>

<%
String ST_now=new String("");
java.text.SimpleDateFormat formater = new java.text.SimpleDateFormat("yyyy-MM-dd");
ST_now = formater.format(new java.util.Date());

//String ST_tran_site=XiTong_Value.getDTDStoreIdValue();
String ST_opr_id=XiTong_Value.getDTDNameValue();
String ST_user_id=(String)request.getParameter("user_id");
String ST_tran_site=(String)request.getParameter("tran_site");
cm.CMData dbObj=new cm.CMData();
if(dbObj.DBConnect()!=0)
{
 	dbObj.DBClose();
%>
	<script language="javascript">
  	alert("从数据库读营业点、制单人错误！！！");
  </script>
<%
}
ResultSet res ;
String ST_sql=new String("");
ST_sql="select pers_name from employee where pers_username='"+ST_opr_id+"'";		
res = dbObj.DBSelect(ST_sql);
if(res==null)
{
 	dbObj.DBClose();
%>
	<script language="javascript">
  	alert("制单人为空！！！");
  </script>
<%
}
String ST_opr_name=new String("");
String ST_user_name=new String("");
String ST_site_name=new String("");
try
{
	while(res.next()){
		ST_opr_name=res.getString("pers_name");
	}
}
catch(Exception e){
	  dbObj.DBClose();
%>
	<script language="javascript">
  	alert("读制单人时错误！！！");
  </script>
<%
}
if (ST_tran_site.equals("")){
		if (ST_user_id.equals("ALL")){
		  	ST_user_name="所有营业员";
		}
		else{
		    //清除临时数据
		    ST_sql="delete from sale_report_temp where user_id='"+ST_user_id+"'";
		    dbObj.DBExecute(ST_sql);
		    dbObj.DBCommit();
		    //完成清除
		    
				ST_sql="select pers_name from employee where pers_username='"+ST_user_id+"'";		
				res = dbObj.DBSelect(ST_sql);
				if(res==null)
				{
				 	dbObj.DBClose();
				%>
					<script language="javascript">
				  	alert("营业员为空！！！");
				  </script>
				<%
				}
				
				try
				{
					while(res.next()){
						ST_user_name=res.getString("pers_name");
					}
				}
				catch(Exception e){
					  dbObj.DBClose();
				%>
					<script language="javascript">
				  	alert("读营业员时错误！！！");
				  </script>
<%
				}
		}
}
else{
		if (ST_tran_site.equals("ALL")){
		  	ST_site_name="所有营业点";
		}
		else{
				//清除临时数据
		    ST_sql="delete from sale_report_temp where tran_site='"+ST_tran_site+"'";
		    dbObj.DBExecute(ST_sql);
		    dbObj.DBCommit();
		    //完成清除
		    
				ST_sql="select stor_name from store where stor_id='"+ST_tran_site+"'";		
				res = dbObj.DBSelect(ST_sql);
				if(res==null)
				{
				 	dbObj.DBClose();
				%>
					<script language="javascript">
				  	alert("营业点为空！！！");
				  </script>
				<%
				}
				
				try
				{
					while(res.next()){
						ST_site_name=res.getString("stor_name");
					}
				}
				catch(Exception e){
					  dbObj.DBClose();
				%>
					<script language="javascript">
				  	alert("读营业点时错误！！！");
				  </script>
<%
				}
	 }
}
%>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="../../ebms.css">
</head>
<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../buttonshare.js"></script>
<script language="javascript" src="../../../CheckAll.js"></script>
<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload="foc()">
<table border="0" cellspacing="0" cellpadding="0" align="center" width="530">
  <tr align="center" valign="middle">
    <td class="pt9">
      <p><b class="pt11"><font color="#0000FF">营 业 点/营 业 员 毛 利 日/月 报 表</font></b></p>
        <form name="form1" method="post" action="">
        <table width="520" border="0" cellspacing="1" cellpadding="1" class="pt9">
          <tr>
            <td>统计时间：<%=(String)request.getParameter("b_date")%>---<%=request.getParameter("e_date")%></td>
          </tr>
          <tr>
          <%
          if (ST_tran_site.equals("")){
          %>
            <td>营业员名称：<%=ST_user_name%></td>
          <%
          }
          else{
          %>
            <td>营业点名称：<%=ST_site_name%></td>
          <%
          }
          %>
          </tr>
          <tr>
            <td>制单人：<%=ST_opr_name%></td>
          </tr>
          <tr>
            <td>制表时间：<%=ST_now%></td>
          </tr>
        </table>
        <div align="left"><br>
        </div>
<%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

   Vector Vector_temp = new Vector();
   Vector_temp.add("商品代码");
   Vector_temp.add("商品名称");
   Vector_temp.add("销售数量");
   Vector_temp.add("销售金额");
   Vector_temp.add("销售毛利金额");
   Vector_temp.add("退货数量");
   Vector_temp.add("退货金额");
   Vector_temp.add("换货数量");
   Vector_temp.add("换货金额");
   Vector_temp.add("实际数量");
   Vector_temp.add("实际金额");
   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setShowButton(-1);
   SplitDisplay_Tmp1.setShowCheckButton(false);
   SplitDisplay_Tmp1.setPrint(true);
   //以上display的显示做准备
   SplitDisplay_Tmp1.Display();
%>

        <br>

        <input type="button" name="b_print" value="打印(Alt+F5)" class="pt11" onclick=print()>

        <input type="button" name="b_exit" value="退出(F12)" class="pt11" onclick=href("0230.jsp")>

      </form>

      </td>

    </tr>

  </table>

</body>

</html>
<Script language="javascript">
  	alert("报表已完成!");
</script>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>