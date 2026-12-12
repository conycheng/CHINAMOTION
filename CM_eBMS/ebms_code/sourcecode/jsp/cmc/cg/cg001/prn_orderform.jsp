<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="../../../commom.inc"%>
<%@ page contentType="text/html;charset=gb2312"%>
<%@
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%>  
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
<PARAM NAME = CODE VALUE = "orderform.class" >

<%SystemOprate SystemOprate_Tmp2=new SystemOprate(request,session);%>
<PARAM NAME = archive VALUE = "<%=SystemOprate_Tmp2.getXiTongValue().getHttpClient()%>print/print.jar" >
 
<PARAM NAME="type" VALUE="application/x-java-applet;jpi-version=1.3.0_01">
<PARAM NAME="scriptable" VALUE="false">
<%
//===================以下由各人提供一个Hashtable,此Hashtable是按行排列的(每个Vector为一行)!!!
//===================Vector_overall打印表单总表(包含制单人,单号,到货日期,到货仓库,供货商,其它说明,)
//===================并增加一个打印日期
//===================Hashtable里的内容为Vector,包括(品类名称,单位,单价,数量,价格保护,备注)
//以下为测试数据
//============================开始赋值
//  String[] ST_Main = {
//  	"ZXM",
//		"GZTEST1234",
//  	"2001-02-05",
//  	"001",
//  	"明记有限公司",
//  	"质量好,价格优"
//  	};

//  String[][] ST_Detail = {
//  		{
//  		"马桶(抽水马桶)",
//  		"个",
//  		"50",
//  		"3",
//  		"45",
//  		"只限广州地区采购"
//  		},
//  		{
//  		"坐厕",
//  		"个",
//  		"30.5",
//  		"2",
//  		"30",
//  		"只限广州地区采购"
//  		}
//  	};  	
//========================赋值结束 
  String[] ST_TmpArray1=(String[])session.getAttribute("cmc.ebms.lwf.master.result");
  //ST_TmpArray1[0]  //制单人
  //ST_TmpArray1[1]  //单号
  //ST_TmpArray1[2]  //到货仓库
  //ST_TmpArray1[3]  //供货商
  //ST_TmpArray1[4]  //到货日期
  //ST_TmpArray1[5]  //合同号
  //ST_TmpArray1[6]  //采购总量
  //ST_TmpArray1[7]  //总金额
  //ST_TmpArray1[8]  //其他说明
  System.out.println("制单人: " + ST_TmpArray1[0]);
  System.out.println("单号: " + ST_TmpArray1[1]);
  System.out.println("到货日期: " + ST_TmpArray1[4]);
  System.out.println("到货仓库: " + ST_TmpArray1[2]);
  System.out.println("供货商: " + ST_TmpArray1[3]);
  System.out.println("其它说明: " + ST_TmpArray1[8]);  
    
  String[] ST_Main = new String[6];
  ST_Main[0] = ST_TmpArray1[0];   //制单人
  ST_Main[1] = ST_TmpArray1[1];   //单号
  ST_Main[2] = ST_TmpArray1[4];   //到货日期
  ST_Main[3] = ST_TmpArray1[2];   //到货仓库
  ST_Main[4] = ST_TmpArray1[3];   //供货商
  ST_Main[5] = ST_TmpArray1[8];   //其它说明
  
  for(int loop=0; loop<6; loop++) {
  	if (ST_Main[loop]==null ||ST_Main[loop].equals("")) { ST_Main[loop]= new String(" "); }
  }	
  
  Hashtable Hashtable_Tmp1=(Hashtable)session.getAttribute("cmc.ebms.lwf.detail.result");
  String[][] ST_Value = InvertFun.HashToArray(Translation.Hashtable_ColToRow(Hashtable_Tmp1)); 
  System.out.println("ST_Value.length: " + ST_Value.length);
  System.out.println("序列号: " + ST_Value[ST_Value.length-1][0]);
  System.out.println("品类: " + ST_Value[ST_Value.length-1][1]);
  System.out.println("品类名称: " + ST_Value[ST_Value.length-1][2]);
  System.out.println("数量: " + ST_Value[ST_Value.length-1][3]);
  System.out.println("单价: " + ST_Value[ST_Value.length-1][4]);
  System.out.println("价格保护: " + ST_Value[ST_Value.length-1][5]);
  System.out.println("帐期: " + ST_Value[ST_Value.length-1][6]);
  System.out.println("有效期: " + ST_Value[ST_Value.length-1][7]);
  //ST_Value[][0] //序列号    
  //ST_Value[][1] //品类     
  //ST_Value[][2] //品类名称  
  //ST_Value[][3] //数量      
  //ST_Value[][4] //单价      
  //ST_Value[][5] //价格保护  
  //ST_Value[][6] //帐期      
  //ST_Value[][7] //有效期    
  //(品类名称,单位,单价,数量,价格保护,备注)
  String[][] ST_Detail = new String[ST_Value.length][6];
  for (int loop=0;loop<ST_Value.length;loop++) {
  		if (ST_Value[loop][2]==null||ST_Value[loop][2].equals("")) {
  			  ST_Detail[loop][0] = new String(" "); 
  		} else {
  				ST_Detail[loop][0] = ST_Value[loop][2];  //品类名称 
  		}  	
  		ST_Detail[loop][1] = new String("个");   //单位
  		if (ST_Value[loop][4]==null||ST_Value[loop][4].equals("")) {
  			  ST_Detail[loop][2] = new String(" "); 
  		} else {
  				ST_Detail[loop][2] = ST_Value[loop][4];  //单价 
  		}  	  		
  		if (ST_Value[loop][3]==null||ST_Value[loop][3].equals("")) {
  			  ST_Detail[loop][3] = new String(" "); 
  		} else {
  				ST_Detail[loop][3] = ST_Value[loop][3];  //数量
  		}  	  		
  		if (ST_Value[loop][5]==null||ST_Value[loop][5].equals("")) {
  			  ST_Detail[loop][4] = new String(" "); 
  		} else {
  				ST_Detail[loop][4] = ST_Value[loop][3];  //价格保护
  		}  	   		
  		String ST_tmp = new String("");    
  		ST_tmp=ST_tmp.concat("帐期");
  		if (ST_Value[loop][6]==null||ST_Value[loop][6].equals("")) {
  			 ST_tmp=ST_tmp.concat(" ");
  		} else {
  				ST_tmp=ST_tmp.concat(ST_Value[loop][6]);
  		}	
  		ST_tmp=ST_tmp.concat("有效期");
  		if (ST_Value[loop][7]==null||ST_Value[loop][7].equals("")) {
  			 ST_tmp=ST_tmp.concat(" ");
  		} else {
  				ST_tmp=ST_tmp.concat(ST_Value[loop][7]);
  		}	

  		ST_Detail[loop][5] = ST_tmp;  //备注
  }
  for (int loop=0;loop<ST_Value.length;loop++) {
  	System.out.println(loop + " 品类名称: " + ST_Detail[loop][0]);
  	System.out.println(loop + " 单位: " + ST_Detail[loop][1]);
  	System.out.println(loop + " 单价: " + ST_Detail[loop][2]);
  	System.out.println(loop + " 数量: " + ST_Detail[loop][3]);
  	System.out.println(loop + " 价格保护: " + ST_Detail[loop][4]);
  	System.out.println(loop + " 备注: " + ST_Detail[loop][5]);
  }	
	//end build report data by lwf
	//2001.5.23
  for(int i=0;i<ST_Main.length;i++){
%>
<param name = "main_<%=i%>" value = "<%=ST_Main[i]%>">
<%
  	}

  for(int i=0;i<ST_Detail.length;i++){
	  for(int j=0;j<ST_Detail[i].length;j++){
  %>
  <param name = "detail_<%=i%>_<%=j%>" value = "<%=ST_Detail[i][j]%>">
  <%
  		}
  	}
  %>
<COMMENT>
<EMBED type="application/x-java-applet;jpi-version=1.3.0_01"  CODE = "orderform.class" WIDTH = "32" HEIGHT = "32" main =  "eee"  scriptable=false pluginspage="http://java.sun.com/products/plugin/1.3/plugin-install.html"><NOEMBED></COMMENT>

</NOEMBED></EMBED>
</OBJECT>

<!--
<APPLET CODE = "orderform.class" WIDTH = "32" HEIGHT = "32">
<PARAM NAME = "main" VALUE  = "eee">


</APPLET>
-->
<!--"END_CONVERTED_APPLET"-->

</form>
</body>
</html>
