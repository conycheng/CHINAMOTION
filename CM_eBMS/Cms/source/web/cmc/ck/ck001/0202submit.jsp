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
				client.cm.ebms.cmc.share.*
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
  String stor_in_id=new String("");

  Vector Vector_temp;
  String ST_DtdElementName="";
	String[][] ST_ArrayHead=new String[1][1];
  String ST_StrServlet	 = new String("cms/Ck_010202submit");//远程SERVLET名称
  String ST_StrServerDTDName = new String("cms/dtd/in_ck010202submit_01.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	int i,j,i_ErrorNo=-1,k,i_Count=0,i_SerialNo=0;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=null;
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
  Vector Vector_overall;

  //以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
%>

<%
if ("POST".equals(request.getMethod())){
	if ("0202.jsp".equals(St_ReviewPage)){

    SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
    String ST_hidden=(String)request.getParameter("Hidden_Check");
    System.out.println(ST_hidden);
    StringSplit_Tmp1=new StringSplit(ST_hidden,"||");
    String[] ST_Selected = StringSplit_Tmp1.toArray();
    for (i=0;i<ST_Selected.length-1;i++){
      k=Integer.valueOf(ST_Selected[i]).intValue();
      SplitDisplay_Tmp1.getSelectRow(k);
    }
    Hashtable Hashtable_Del=SplitDisplay_Tmp1.getSelectHash();
    System.out.println(" Hashtable_Del size() is  " + Hashtable_Del.size());
    ST_ArrayHead=InvertFun.HashToArray(Hashtable_Del);
    Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
    SplitDisplay_Tmp1.ClearSession();

      Hashtable_Tmp1=new Hashtable();
      Vector_XmlDTDElementName=new Vector();
		  //添加一条记录到HASH表	
		  Vector_Tmp1 = new Vector();//系统标志
		  XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
		  Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		  XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
		  Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		  XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
		  Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
      Hashtable_Tmp1.put(new Integer(i_Count++),(Object)Vector_Tmp1);	//系统标志
		  Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
		  //以上代码请大家照抄

      for (i=0;i<ST_ArrayHead.length;i++){ //一行一行，同时处理 子表,明细 数据
        Vector_Tmp1 = new Vector();      //子表
        XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_ArrayHead[i][0]);
        //      System.out.println(ST_StrInXMLFiledDatas[0]);
        //      System.out.println(ST_ArrayHead[i][0]);

        Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
        Hashtable_Tmp1.put(new Integer(i_Count++),Vector_Tmp1);//子表
		    Vector_XmlDTDElementName.add("clienttrade");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
      }
		  ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
		  ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
		  ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
		  ClientTranslate_Translate.setServletFileName(ST_StrServlet);
		  ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
		  ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
		  ClientTranslate_Translate.TranslateData();
		  i_ErrorNo=ClientTranslate_Translate.getErrorNo();
		  if (i_ErrorNo!=0){
%>
	<script language="javascript">
		alert("<%=charType.UnicodeToGB(ClientTranslate_Translate.getErrorMsg())%>");
		document.location="0201.jsp";
	</script>
<%
		return;
		}
  }
}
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
if ("POST".equals(request.getMethod())){
  if (St_ReviewPage.equals("0202.jsp")){
  ST_DtdElementName="servletheadtrade";
  ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
	int len1=ClientTranslate_Translate.getRowCounts(ST_DtdElementName);
  int len2=ClientTranslate_Translate.getMaxColCounts(ST_DtdElementName);		
  for (i=0;i<len1;i++){
	j=0;



  stor_rec_no	=(String)(ST_ArrayHead[i][j++]);
  stor_rec_time	=(String)(ST_ArrayHead[i][j++]);
  stor_in_id=(String)(ST_ArrayHead[i][j++]);
  supply_id	=(String)(ST_ArrayHead[i][j++]);
  }
      Vector_temp=new Vector();
      Vector_temp.add((String)stor_rec_no);
      Vector_temp.add((String)stor_rec_time);
      Vector_temp.add((String)stor_in_id);
      Vector_temp.add((String)supply_id);
      session.setAttribute("cm.ebms.cmc.overall",Vector_temp);
  }
}
%>
<%
  Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
 i=0;
%>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" >
<form name="form1" method="post" action="">
  
  
          <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" class="pt11">
          <tr align="center"> 
            
          <td height="25" colspan="2"><b class="pt11blue">入库单查询打印</b></td>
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

  
  
  
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF"></font></b></font> 
        <br>
        <br>
  <%
      SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
      if (St_ReviewPage.equals("0202.jsp")){
			ST_DtdElementName="servlettrade";
			ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
			SplitDisplay_Tmp1.setHashtable(ST_ArrayHead);

		Vector_temp = new Vector();
		Vector_temp.add("批次码编码"); 
		Vector_temp.add("商品名称");
		Vector_temp.add("商品类别");
		Vector_temp.add("单位");
		Vector_temp.add("数量");
		Vector_temp.add("备注"); 
		Vector_temp.add("有效期"); 
		Vector_temp.add("入库价"); 

   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
	 Vector_LinkFileName.add("");	
   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);
   SplitDisplay_Tmp1.setRowPerPage(500);
   SplitDisplay_Tmp1.setShowButton(-1);
SplitDisplay_Tmp1.setShowCheckButton(false);
   //以上display的显示做准备
   SplitDisplay_Tmp1.Display();
	        }
        %>
        <input type='hidden' name='Hidden_Check' value=''>
        	</td>
          </tr>
        </table>
        <p align="center" >

       仓库验收: 　　　采购:　　　审核： 　　　制单： 
        </p>

        <p align="center" >
                    <input type="button"  onfocus=clickbutton(this)   name="b_print" value="打印(Alt+P)" onclick=submitform("02prn.jsp") class="pt11">
                    <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)" onclick=href("0201.jsp")  class="pt11">
        </p>
        </td>
    </tr>
  </table>
</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
