<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ page contentType="text/html;charset=gb2312"%>  
<html>
<head>
<title>Untitled Document</title>
</head>
<body bgcolor="#FFFFFF" text="#000000">
<form name="form1" method="post" action="">
  <!--"CONVERTED_APPLET"-->
<!-- CONVERTER VERSION 1.3 -->
<OBJECT classid="clsid:8AD9C840-044E-11D1-B3E9-00805F499D93"
WIDTH = "632" HEIGHT = "32"  codebase="http://java.sun.com/products/plugin/1.3/jinstall-13-win32.cab#Version=1,3,0,1">
<PARAM NAME = CODE VALUE = "move.class" >

<%SystemOprate SystemOprate_Tmp2=new SystemOprate(request,session);%>
<PARAM NAME = archive VALUE = "<%=SystemOprate_Tmp2.getXiTongValue().getHttpClient()%>print/print.jar" >

<PARAM NAME="type" VALUE="application/x-java-applet;jpi-version=1.3.0_01">
<PARAM NAME="scriptable" VALUE="false">

<%@
page import="
        java.io.*,
        javax.servlet.*,
        java.util.*,
        javax.servlet.http.*,
        client.cm.ebms.cmc.share.*,
        java.awt.image.*,
        java.awt.print.*,
        java.awt.*,
        com.sun.image.codec.jpeg.*
        "
%>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage = XiTong_Value.getPageName();
	int i=0;
%>

<%
	Vector Vector_overall_org = new Vector();
	Vector_overall_org=(Vector)session.getAttribute("cm.ebms.cmc.overall");
	int i_Head_Value_Length=8;
    if (Vector_overall_org==null){
   		Vector_overall_org=new Vector();
   		for (i=0;i<i_Head_Value_Length;i++) Vector_overall_org.add("");
   	} 
	else{
	   	if (Vector_overall_org.size()<i_Head_Value_Length)
	   		for (i=Vector_overall_org.size();i<i_Head_Value_Length;i++) Vector_overall_org.add(" ");//确保长度与录入框的个数一样
   	}

	 i=0;
	 String	ST_Stono				= (String)Vector_overall_org.elementAt(i++);
	 String	ST_MoveOutName	= (String)Vector_overall_org.elementAt(i++);
	 String	ST_MoveInName	= (String)Vector_overall_org.elementAt(i++);
	 String	ST_User					= (String)Vector_overall_org.elementAt(i++);
	 String	ST_Trandate			= (String)Vector_overall_org.elementAt(i++);
	 String	ST_MoveMemo		= (String)Vector_overall_org.elementAt(i++);
	 String	ST_MoveOutID		= (String)Vector_overall_org.elementAt(i++);
	 String	ST_MoveInID			= (String)Vector_overall_org.elementAt(i++);
	 i=0;

	 String [] ST_Main = {
	 		ST_Stono, ST_Trandate, ST_MoveOutName, ST_MoveInName, ST_MoveMemo, ST_User, ""
	 };
	 
	Hashtable Hashtable_save = (Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
	if (Hashtable_save==null) Hashtable_save=new Hashtable();
	Hashtable_save = Translation.Hashtable_ColToRow(Hashtable_save);
	String[][] ST_Value = InvertFun.HashToArray(Hashtable_save);
	  //ST_Value[][0] //条码   
	  //ST_Value[][1] //品类名称  
	  //ST_Value[][2] //单位
	  //ST_Value[][3] //数量      
	  //(条码，品类名称，单位,，数量，备注)
	
	String[][] ST_Detail = new String[ST_Value.length][5];
  for (int loop=0;loop<ST_Value.length;loop++) {
  		ST_Detail[loop][0] = ST_Value[loop][0];  //条码      
  		ST_Detail[loop][1] = ST_Value[loop][1];  //品类名称 
  		ST_Detail[loop][2] = ST_Value[loop][2];  //单位     
  		ST_Detail[loop][3] = ST_Value[loop][3];  //数量     
  		ST_Detail[loop][4] = ""; 								 //备注
	}
%>


<%
/*
//============================开始赋值
  String[] ST_Main = {
  	"GZTEST1234",
		"2000.05.01",
  	"001",
  	"002",
  	"缺货",
  	"ZXM",
  	"明记"
  	};

  String[][] ST_Detail = {
  		{
  		"MT001-200",
  		"马桶(抽水马桶)",
  		"个",
  		"3",
  		"只限广州地区销售"
  		},
  		{
  		"ZC001-200",
  		"坐厕",
  		"个",
  		"2",
  		"只限广州地区销售"
  		}
  	};  	
//========================赋值结束 
*/
  	
  for(int ii=0;ii<ST_Main.length;ii++){
%>
<param name = "main_<%=ii%>" value = "<%=ST_Main[ii]%>">
<%
  	}

  for(int ii=0;ii<ST_Detail.length;ii++){
	  for(int j=0;j<ST_Detail[ii].length;j++){
  %>
  <param name = "detail_<%=ii%>_<%=j%>" value = "<%=ST_Detail[ii][j]%>">
  <%
  		}
  	}
  %>
<COMMENT>
<EMBED type="application/x-java-applet;jpi-version=1.3.0_01"  CODE = "move.class" WIDTH = "32" HEIGHT = "32" main =  "eee"  scriptable=false pluginspage="http://java.sun.com/products/plugin/1.3/plugin-install.html"><NOEMBED></COMMENT>

</NOEMBED></EMBED>
</OBJECT>

<APPLET CODE = "move.class" WIDTH = "32" HEIGHT = "32">
<PARAM NAME = "main" VALUE  = "eee">

</APPLET>


</form>
</body>
</html>


<%	
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%> 