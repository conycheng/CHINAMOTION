<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!--
Function：
Designed：	深圳润迅信息技术有限公司eBMS项目组
Descript：
Parameter：
Author：		陈玮
Updated：
Date：			2001-03-20
-->

<html>
<head>
<%@ page contentType="text/html;charset=gb2312" %>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css">
</head>

<%@
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%>

<%@ page contentType="text/html; charset=gb2312" %>

<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../buttonshare.js"></script>
<script language="javascript" src="../../../CheckAll.js"></script>

<script langugage="javascript">
	function href_back()
	{
		window.location.href="0401.jsp"
	}
</script>

<body bgcolor="#FFFFFF" text="#000000">
<form name="form1" method="post" action="">
  <!--"CONVERTED_APPLET"-->
  <!-- CONVERTER VERSION 1.3 -->
  <div align="center"></div>
  <p>&nbsp;</p><table width="120" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr>
      <td align="center" valign="middle">
        <div align="center">
          <p class="pt11blue">&nbsp;</p>
          <p class="pt11blue" align="center">普通营业点商品销售</p>
          <p class="pt11blue" align="center">客户销售收据打印</p>
          <p class="pt11blue" align="center">&nbsp;</p>
        </div>
        <p align="center"><OBJECT classid="clsid:8AD9C840-044E-11D1-B3E9-00805F499D93"
					WIDTH = "120" HEIGHT = "28"  codebase="http://java.sun.com/products/plugin/1.3/jinstall-13-win32.cab#Version=1,3,0,1" align="middle">
            <PARAM NAME = CODE VALUE = "transaction.class" >

            <%SystemOprate SystemOprate_Tmp2=new SystemOprate(request,session);%>
						<PARAM NAME = archive VALUE = "<%=SystemOprate_Tmp2.getXiTongValue().getHttpClient()%>print/print.jar" >

            <PARAM NAME="type" VALUE="application/x-java-applet;jpi-version=1.3.0_01">
            <PARAM NAME="scriptable" VALUE="false">

<%
String ST_SysDate = new String("");
SLWFDate SLWFDate_tmp1 = new SLWFDate();
ST_SysDate = SLWFDate_tmp1.getStrSysDate();
XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
charType charType_charType1=new charType();

SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);

XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
String ST_tran_site = XiTong_Value.getDTDStoreIdValue();

	String[][] ST_account_base 		= (String [][])session.getAttribute("ST_account_base");
	String[][] ST_account_detail 	= (String [][])session.getAttribute("ST_account_detail");
	String[][] ST_Payment 				= (String [][])session.getAttribute("ST_Payment");

	String ST_accountid 	=  (String)ST_account_base[0][0];
	System.out.println("-------------------ST_accountid is -----------------------" + ST_accountid);

	String ST_accountport =  (String)ST_account_base[0][2];
	System.out.println("-------------------ST_accountport is -----------------------" + ST_accountport);

	String ST_accountuser =  (String)ST_account_base[0][3];
	System.out.println("-------------------ST_accountuser is -----------------------" + ST_accountuser);

  String[] ST_Main =
  	{
  		ST_accountid,
  		ST_SysDate,
			ST_accountuser,
  		ST_accountport
  	};

  String[][] ST_Detail = new String[ST_account_detail.length][7];

  for (int kk=0;kk<ST_account_detail.length;kk++)
			{
					ST_Detail[kk][0] = ST_account_detail[kk][0];
					ST_Detail[kk][1] = ST_account_detail[kk][1];
					ST_Detail[kk][2] = "个";
					ST_Detail[kk][3] = ST_account_detail[kk][3];
					ST_Detail[kk][4] = ST_account_detail[kk][2];
					ST_Detail[kk][5] = ST_account_detail[kk][4];
					ST_Detail[kk][6] = ST_Payment[0][0];
  		};

		String[][] ST_PayType = new String[4][2];
		System.out.println("-------------------ST_PayType-----------------------" + ST_PayType);
		int i_Counts = 0;
		System.out.println("-------------------ST_Payment.length---------------" + ST_Payment.length);
		for (int i_hidden=0;i_hidden<ST_Payment.length;i_hidden++)
		{
			if (ST_Payment[i_hidden][1]==null) System.out.println(i_hidden+"  ST_Payment[i_hidden][1] is null");
				System.out.println("-------------------ST_Payment[i_hidden][1]---------------" + ST_Payment[i_hidden][1] );
				System.out.println("-------------------ST_Payment[i_hidden][2]---------------" + ST_Payment[i_hidden][2] );
				ST_PayType[i_hidden][0] = ST_Payment[i_hidden][1];
			if (ST_Payment[i_hidden][2]==null) System.out.println("ST_Payment[i_hidden][2] is null");
				ST_PayType[i_hidden][1] = ST_Payment[i_hidden][2];
				i_Counts++;
  	};

 					for(int i=0;i<ST_Main.length;i++){
					%>
          <param name = "main_<%=i%>" value = "<%=ST_Main[i]%>">
          <%
  				}
  				for(int i=0;i<ST_Detail.length;i++){
	  				for(int j=0;j<ST_Detail[i].length;j++){
	  				
	  					//Add by Chen.Huaquan at 2002-07-08
	  					String str_temp = ST_Detail[i][j];
	  					if(j==5){
	  						str_temp = Math.abs(Integer.parseInt(ST_Detail[i][3])) * Float.parseFloat(ST_Detail[i][4]) + "";
	  					}
  					%>
            <param name = "detail_<%=i%>_<%=j%>" value = "<%=str_temp%>">
            <%
  						}
  					}
  					for(int i=0;i<i_Counts;i++){
	  					for(int j=0;j<ST_PayType[i].length;j++){
  						%>
            	<param name = "paytype_<%=i%>_<%=j%>" value = "<%=ST_PayType[i][j]%>">
            	<%
  							}
  						}
  						%><COMMENT>
            	<EMBED type="application/x-java-applet;jpi-version=1.3.0_01"  CODE = "transaction.class" WIDTH = "120" HEIGHT = "28" main =  "eee"  scriptable=false pluginspage="http://java.sun.com/products/plugin/1.3/plugin-install.html" align="middle">
              <NOEMBED></COMMENT> </NOEMBED>
            </EMBED>
          </OBJECT>
          <!--
					<APPLET CODE = "transaction.class" WIDTH = "120" HEIGHT = "28">
					<PARAM NAME = "main" VALUE  = "eee">
					</APPLET>
					-->
          <!--"END_CONVERTED_APPLET"-->
        	<p align="center">
          <input type="button" name="b_back" value="返回(Alt+R)" onclick="href_back()" onfocus= clickbutton(this) >
        </p>
        <p>&nbsp;</p>
	  </td>
    </tr>
  </table>
</form>
</body>
</html>
