<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：	
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	无
Author：		周浩靓
Updated：		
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

  SplitDisplay SplitDisplay_Tmp1;
  StringSplit StringSplit_Tmp1;
 String[] ST_StrInXMLFiledDatas={
  "stor_rec_no"//退厂单 
  };
 
  String stor_rec_no=new String("");
  String stor_rec_time=new String("");
  String supply_id=new String("");

  Vector Vector_temp;
  String ST_DtdElementName="";
 String[][] ST_Detail=new String[1][1];
  String ST_StrServlet  = new String("Ck_010202submit");//远程SERVLET名称
  String ST_StrServerDTDName = new String("cms/dtd/in_ck010202submit_01.dtd");//上传数据的远程DTD文件名
 String St_ReviewPage;
 int i,j,i_ErrorNo=-1,k,i_Count=0,i_SerialNo=0;
 ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
 Hashtable Hashtable_Tmp1=new Hashtable();
 Vector Vector_XmlDTDElementName=null;
 XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
  Vector Vector_overall;

 SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
 XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
 St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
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
  Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
 i=0;
%>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture" >
<form name="form1" method="post" action="">
  
  
          <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" class="pt11">
          <tr align="center"> 
            
          <td height="25" colspan="2"><b class="pt11blue">入库单查询打印完毕</b></td>
          </tr>
          <tr align="center"> 
            
          <td height="25" colspan="2">&nbsp;</td>
          </tr>
          <tr> 
            <td height="25">入库单号: <%=(String)Vector_overall.elementAt(i++)%></td>
            <td height="25">入库时间: <%=(String)Vector_overall.elementAt(i++)%></td>
          </tr>
          <tr> 
            <td height="25">入库地点: <%=(String)Vector_overall.elementAt(i++)%></td>
            <td height="25">供 应 商 :<%=(String)Vector_overall.elementAt(i++)%></td>
          </tr>
        </table>

<%
i=0;
String[] ST_Main=new String[4];
ST_Main[0] = charType.UnicodeToGB((String)Vector_overall.elementAt(i++));
ST_Main[1] = charType.UnicodeToGB((String)Vector_overall.elementAt(i++));
ST_Main[2] = charType.UnicodeToGB((String)Vector_overall.elementAt(i++));
ST_Main[3] = charType.UnicodeToGB((String)Vector_overall.elementAt(i++));
%>  
  
  
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF"></font></b></font> 
        <br>
        <br>
  <%
   Hashtable Hashtable_save=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
      Hashtable_save=Translation.Hashtable_ColToRow(Hashtable_save);
      ST_Detail =  InvertFun.HashToArray(Hashtable_save);
      for (int kkkk1=0;kkkk1<ST_Detail.length;kkkk1++)
          for (int kkkk2=0;kkkk2<ST_Detail[kkkk1].length;kkkk2++)
            System.out.println(kkkk1+"_"+kkkk2+ "  value is "+ ST_Detail[kkkk1][kkkk2]);
  %>
        <input type='hidden' name='Hidden_Check' value=''>
         </td>
          </tr>
        </table>
        <p align="center" >

        </p>

        <p align="center" >
                    <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)" onclick=parenthref("indexout.jsp")  class="pt11">
        </p>
        </td>
    </tr>
  </table>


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

</form>


</body>
</html>

<%
 SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
 SystemOprate_Tmp1.ResetSystemParameter();
%>
