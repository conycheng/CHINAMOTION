<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		周浩靓
Updated：		李富雄
Date：			2001-03-28
-->
<%@ page contentType="text/html;charset=gb2312" %>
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
if (!LoginCheck.isTruely(request,response))  return;
%>

<script language="javascript">
 function clickthis(str1){
 document.form1.action=str1;
 document.form1.submit();
}
</script>
<%
 int i=0, j=0;
 SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
 XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
 String St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
%>

<script language="javascript" src="/cms/js/quickey.js"></script> 
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<html>
<head>
<title>Untitled Document</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<%
  Vector Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
 
 i=0;
  String ST_Stono		= (String)Vector_overall.elementAt(0);
  String ST_Time		= (String)Vector_overall.elementAt(1);
  String ST_Site		= (String)Vector_overall.elementAt(3);
  String ST_Suppier	= (String)Vector_overall.elementAt(5);

//  String ST_Stono		= (String)Vector_overall.elementAt(i++);
//  String ST_Time		= (String)Vector_overall.elementAt(i++);
//  String ST_Site		= (String)Vector_overall.elementAt(i++);
//  String ST_Suppier	= (String)Vector_overall.elementAt(i++);
 
 i=0;
	String[] ST_Main=new String[4];
	ST_Main[0] = charType.UnicodeToGB(ST_Stono);
	ST_Main[1] = charType.UnicodeToGB(ST_Time);
	ST_Main[2] = charType.UnicodeToGB(ST_Site);
	ST_Main[3] = charType.UnicodeToGB(ST_Suppier);

	
	Vector V_Temp = new Vector();;
	Hashtable Hashtable_save = new Hashtable();
	Hashtable Hashtable_org = (Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
	if (Hashtable_org==null) Hashtable_org=new Hashtable();
	
	if (Hashtable_org.size()<9) return;	////////////////////////////////////
	
	// 商品代码
	V_Temp = (Vector)Hashtable_org.get(new Integer(0));
	Hashtable_save.put(new Integer(0), V_Temp);
	
	// 商品名称
	V_Temp = (Vector)Hashtable_org.get(new Integer(1));
	Hashtable_save.put(new Integer(1), V_Temp);
	
	// 类别
	V_Temp = (Vector)Hashtable_org.get(new Integer(8));
	Hashtable_save.put(new Integer(2), V_Temp);
	
	// 单位
	V_Temp = (Vector)Hashtable_org.get(new Integer(2));
	Hashtable_save.put(new Integer(3), V_Temp);
	
	// 数量
	V_Temp = (Vector)Hashtable_org.get(new Integer(3));
	Hashtable_save.put(new Integer(4), V_Temp);
	
	// 备注
	V_Temp = (Vector)Hashtable_org.get(new Integer(6));
	Hashtable_save.put(new Integer(5), V_Temp);
	
	// 有效期
	V_Temp = (Vector)Hashtable_org.get(new Integer(5));
	Hashtable_save.put(new Integer(6), V_Temp);
	
	
	//入库价格  陈华权新增加。
	V_Temp = (Vector)Hashtable_org.get(new Integer(7));
	Hashtable_save.put(new Integer(7), V_Temp);
	
	
	Hashtable_save = Translation.Hashtable_ColToRow(Hashtable_save);
	String[][] ST_Detail = InvertFun.HashToArray(Hashtable_save);	
%>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" >
<form name="form1" method="post" action="">
  

  <!--"CONVERTED_APPLET"-->
<!-- CONVERTER VERSION 1.3 -->
<OBJECT classid="clsid:8AD9C840-044E-11D1-B3E9-00805F499D93"
WIDTH = "632" HEIGHT = "32"  codebase="http://java.sun.com/products/plugin/1.3/jinstall-13-win32.cab#Version=1,3,0,1">
<PARAM NAME = CODE VALUE = "instore.class" >

<%SystemOprate SystemOprate_Tmp2=new SystemOprate(request,session);%>
<PARAM NAME = archive VALUE = "<%=SystemOprate_Tmp2.getXiTongValue().getHttpClient()%>print/print.jar" >

<PARAM NAME="type" VALUE="application/x-java-applet;jpi-version=1.3.0_01">
<PARAM NAME="scriptable" VALUE="false">
<%
//============================开始赋值
/*
  String[] ST_Main = {
   "GZTEST1234",
  "2000.05.01",
   "001",
   "明记有限公司"
   };
   
  String[][] ST_Detail = {
    {
    "GZ2001-001",
    "马桶(抽水马桶)",
    "二类",
    "个",
    "3",
    "只限广州采购",
    "2001-01-01"
    },
    {
    "SZ2001-002",
    "坐厕",
    "二类",
    "个",
    "10",
    "只限广州采购",
    "2001-04-04"
    }
   };
*/
file://========================赋值结束  
   
  for(i=0;i<ST_Main.length;i++){
%>
 <param name = "main_<%=i%>" value = "<%=ST_Main[i]%>">
<%
   }

  for(i=0;i<ST_Detail.length;i++){
   for(j=0;j<ST_Detail[i].length;j++){
  %>
  <param name = "detail_<%=i%>_<%=j%>" value = "<%=ST_Detail[i][j]%>">
  <%
    }
   }
  %>
<COMMENT>
<EMBED type="application/x-java-applet;jpi-version=1.3.0_01"  CODE = "instore.class" WIDTH = "32" HEIGHT = "640" main =  "eee"  scriptable=false pluginspage="http://java.sun.com/products/plugin/1.3/plugin-install.html"><NOEMBED></COMMENT>

</NOEMBED></EMBED>
</OBJECT>

<!--
<APPLET CODE = "instore.class" WIDTH = "32" HEIGHT = "32">
<PARAM NAME = "main" VALUE  = "eee">


</APPLET>
-->
<!--"END_CONVERTED_APPLET"-->

<input type="button" name="b_exit" value="退出"  onclick="window.location.href='0101.jsp'">
</form>


</body>
</html>

<%
 SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
 SystemOprate_Tmp1.ResetSystemParameter();
%>
