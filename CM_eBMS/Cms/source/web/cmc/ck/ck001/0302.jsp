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

<%
String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"stor_rec_no",
											"ifvalid"
									    };

String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"stor_rec_no",    //入库单号
											"stor_name",// 入库地点
											"stor_rec_time",//入库时间
											"supply_name",//供应商
											"store_batch_code",//批次码
											 "model_name",//商品名称
											"dw",//单位
											"rkhj",//入库合计
											"store_in_det_count",//数量
											"remark",//备注  
											};
String stor_rec_no=new String("");
String stor_name=new String("");
String stor_rec_time=new String("");
String supply_name=new String("");
String ifvalid=new String("");
  
  Vector Vector_temp;
  SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
  SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
  String[][] ST_ArrayHead=new String[1][1];
  String ST_DtdElementName="servlettrade";
  String ST_StrServlet			 = new String("Ck_010302");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_ck010302_01.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
%>

<%
	//以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("0301.jsp")) {
		//添加一条记录到HASH表	
		Vector_Tmp1 = new Vector();
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
		Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
		//以上代码请大家照抄
	  String  ST_stor_rec_no=charType.UnicodeToGB((String)request.getParameter("stor_rec_no"));
	  String  ST_ifvalid=charType.UnicodeToGB((String)request.getParameter("ifvalid"));

		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_stor_rec_no);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_ifvalid);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
	//	System.out.println(XiTong_Value.getHttpClient());
	//	System.out.println(XiTong_Value.getHttpServer());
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
		document.location="0301.jsp";
	</script>
<%
		return;
		}
	}
%>

<%@ page contentType="text/html; charset=gb2312" %>
<%
// if (!LoginCheck.isTruely(request,response))  return;
%><script language="javascript">

function href0(){
alert("您已经成功删除!")
}

</script>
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

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" >
<%
if ("POST".equals(request.getMethod())){
  if (St_ReviewPage.equals("0301.jsp")){
  ST_DtdElementName="servletheadtrade";
  ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
	int len1=ClientTranslate_Translate.getRowCounts(ST_DtdElementName);
  int len2=ClientTranslate_Translate.getMaxColCounts(ST_DtdElementName);		
  int j=0;
  for (int i=0;i<len1;i++){
	j=0;
  	stor_rec_no =(String)(ST_ArrayHead[i][j++]);
    stor_name =(String)(ST_ArrayHead[i][j++]);
  	stor_rec_time=(String)(ST_ArrayHead[i][j++]);
    supply_name=(String)(ST_ArrayHead[i][j++]);
    ifvalid=(String)request.getParameter("ifvalid");
  }
      Vector_temp=new Vector();
      Vector_temp.add((String)stor_rec_no);
      Vector_temp.add((String)stor_name);
      Vector_temp.add((String)stor_rec_time);
      Vector_temp.add((String)supply_name);
      Vector_temp.add((String)ifvalid);
      session.setAttribute("cm.ebms.cmc.overall",Vector_temp);
  }
}
%>
<%
  Vector Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
int i=0;
%>

<div align="center" class="pt11"> 
  <form method="post" action="" name="form1">
    <pre><b class="pt11"><font color="#0000FF">入库单作废</font></b></pre>
  <table width="530" border="0" cellspacing="0" cellpadding="0">
    <tr> 
      <td> 
        
           
          <table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
            <tr> 
              <td class="pt9" height="30" align="left" width="255">入库单号:<%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
              <td class="pt9" align="left" width="265">入库地点: <%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
            </tr>
            <tr> 
              <td class="pt9" height="30" align="left" width="255">入库时间: <%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
              <td align="center" class="pt9" width="265">&nbsp;</td>
            </tr>
            <tr> 
              <td class="pt9" height="30" align="left" width="255">供 应 商:<%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
              <td align="center" class="pt9" width="265"> 
                <div align="left">作废原因: <%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></div>
              </td>
            </tr>
          </table>


      <%
      if (St_ReviewPage.equalsIgnoreCase("0301.jsp")){
			ST_DtdElementName="servlettrade";
			ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
			SplitDisplay_Tmp1.setHashtable(ST_ArrayHead);


   Vector_temp = new Vector();

   Vector_temp.add("批次码");
   Vector_temp.add("商品名称");
   Vector_temp.add("单位");
   Vector_temp.add("数量");
   Vector_temp.add("备注");

   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");

   //以下display的显示做准备   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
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


        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr> 
            <td height="30" class="pt11" width="260">仓库验收:</td>
            <td class="pt11">采购:</td>
          </tr>
          <tr> 
            <td height="30" class="pt11">审核:</td>
            <td class="pt11">制单:</td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  <br>
    
    
          <input type="button"  onfocus=clickbutton(this)   name="b_submit" value="提交(F2)"  onclick=submitform("0302submit.jsp") class="pt11">
    <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"   onclick=parenthref("indexout.jsp") class="pt11">
  </form>
</div>
</body></html>    

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
