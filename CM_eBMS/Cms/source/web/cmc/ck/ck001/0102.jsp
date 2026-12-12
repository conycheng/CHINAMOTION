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
  String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
									    };

  String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"stor_rec_no",    //入库单编号
											"stor_rec_time",//入库时间
											"stoc_no",//订单编号
											"stor_id",//入库地点
											"dhsj",//到货时间
											"supply_id",//供应商
											"stor_rec_mark",//其它说明
											"model_name",//商品名称
											"dw",//单位
											"jhsl",//计划数量
											"store_in_det_count",//单品数
											"sotre_batch_validdate",//有效期
											"bz",//备注
											"rklx"//入库类型
											};

	String ST_DtdElementName="servletheadtrade";
	String[][] ST_ArrayHead=new String[1][1];
	Vector Vector_temp;
  String stor_rec_no=new String("");
  String stor_rec_time=new String("");
  String stoc_no=new String("");
  String stor_id=new String("");
  String dhsj=new String("");
  String ST_tmp=new String("");
  String supply_id=new String("");
  String stor_rec_mark=new String("");
  String ST_StrServlet	 = new String("cms/Ck_010102");//远程SERVLET名称
  String ST_StrServerDTDName = new String("cms/dtd/in_ck010102_01.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
  int j=0;
  int k=0;
  int i=0;

  ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();

  //以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("0101.jsp")) {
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
	  String  ST_QueryName=new String(XiTong_Value.getDTDStoreIdValue());
    System.out.println("ST_QueryName="+ST_QueryName);
    String  ST_QueryCon=request.getParameter("RKD3_NO");
	  String  ST_QueryValue=request.getParameter("STOC_NO");
		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_QueryName);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_QueryCon);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_QueryValue);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");		
    //再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
    //	System.out.println(XiTong_Value.getHttpClient());
    //	System.out.println(XiTong_Value.getHttpServer());
		ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
		System.out.println(XiTong_Value.getHttpClient());
		ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
		System.out.println(XiTong_Value.getHttpServer());
		ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
		ClientTranslate_Translate.setServletFileName(ST_StrServlet);
		ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
		ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
		ClientTranslate_Translate.TranslateData();
		i_ErrorNo=ClientTranslate_Translate.getErrorNo();
		System.out.println(" i_ErrorNo "+i_ErrorNo);
		if (i_ErrorNo!=0){
%>
	<script language="javascript">
		alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
		document.location="0101.jsp";
	</script>
<%
		return;
		}
	}

%>


<%
if ("POST".equals(request.getMethod())){
  if (St_ReviewPage.equals("0101.jsp")){
  ST_DtdElementName="servletheadtrade";
  ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
  int len1=ClientTranslate_Translate.getRowCounts(ST_DtdElementName);
  int len2=ClientTranslate_Translate.getMaxColCounts(ST_DtdElementName);		
  for (i=0;i<len1;i++){
	j=0;
  stor_rec_no=XiTong_Value.getDTDStoreIdValue()+(String)(ST_ArrayHead[i][j++]);
  stor_rec_time=(String)(ST_ArrayHead[i][j++]);
      stoc_no=(String)(ST_ArrayHead[i][j++]);
      stor_id=(String)(ST_ArrayHead[i][j++]);
      dhsj=(String)(ST_ArrayHead[i][j++]);
      supply_id=(String)(ST_ArrayHead[i][j++]);
      stor_rec_mark=(String)(ST_ArrayHead[i][j++]);
}
      Vector_temp=new Vector();
      Vector_temp.add((String)stor_rec_no);
      Vector_temp.add((String)stor_rec_time);
      Vector_temp.add((String)stoc_no);
      Vector_temp.add((String)stor_id);
      Vector_temp.add((String)dhsj);
      Vector_temp.add((String)supply_id);
      Vector_temp.add((String)stor_rec_mark);
      
//加上一个Vector_temp.elementAt用来判断一类
			ST_DtdElementName="servlettrade";
      ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
      ST_tmp="1!=1 ";
      for (i=0;i<ST_ArrayHead.length;i++){
        if (ST_ArrayHead[i][8].equals("一类"))
          ST_tmp=ST_tmp+" || str_name=='mingxi"+Integer.toString(i)+"||9'";
        }
      System.out.println("ST_tmp="+ST_tmp);
      Vector_temp.add((String)ST_tmp);
//


      session.setAttribute("cm.ebms.cmc.overall",Vector_temp);
   }
}
%>
<%
   Vector Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
	 int i_Head_Value_Length=7;//i_Head_Value_Length的初试化数值要各个人自己设定
   if (Vector_overall==null){
   		Vector_overall=new Vector();
   		for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");//确保不空,页面调用Vector的数据不会错!
   		}   
   i=0;
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
 <script language="javascript" src="/cms/js/enter.js"></script>
 <script language="javascript" src="/cms/js/CheckAll.js"></script>
 
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript">
function a()
{
window.showModalDialog("0107-0060103.jsp")
}
</script>

<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onfocus=foc()>
  
<table border="0" cellspacing="0" cellpadding="0" align="center" >
  <tr align="center" valign="middle"> 
      
    <td> 
      <p><b class="pt11"><font color="#0000FF">入 库 单 输 入</font></b></p>
        
         <form name="form1" method="post" action=""> 
         
        <table width="551" border="0" cellspacing="0" cellpadding="0" class="pt9" height="27">
          <tr> 
            <td height="20" width="100"> 
              <p align="right">入库单编号：</p>
            </td>
            <td height="20" width="160"><%=charType.UnicodeToGB((String)Vector_overall.elementAt(i))%></td>
    <%i++;%>
            <td height="20" width="100"> 
              <p align="right">&nbsp;入库时间：</p>
            </td>
            <td height="20" width="180"><%=charType.UnicodeToGB((String)Vector_overall.elementAt(i))%></td>
    <%i++;%>
          </tr>
          <tr> 
            <td height="25" width="100" align="right">订单编号：</td>
            <td height="25" width="160"> <%=charType.UnicodeToGB((String)Vector_overall.elementAt(i))%></td>
    <%i++;%>
            <td height="25" width="100" align="right">入库地点：</td>
            <td height="25" width="180"><%=charType.UnicodeToGB((String)Vector_overall.elementAt(i))%></td>
    <%i++;%>
          </tr>
          <tr> 
            <td height="20" align="right" width="100">到货时间：</td>
            <td height="20" width="160"> <%=charType.UnicodeToGB((String)Vector_overall.elementAt(i))%></td>
    <%i++;%>
            <td align="right" height="20" width="100">供应商：</td>
            <td height="20" width="180"> <%=charType.UnicodeToGB((String)Vector_overall.elementAt(i))%></td>
    <%i++;%>
          </tr>
          <tr> 
            <td height="20" align="right" width="100">其它说明：</td>
            <td height="20" width="160"> </td>
            <td align="right" height="20" width="100"><%=charType.UnicodeToGB((String)Vector_overall.elementAt(i))%></td>
    <%
    i++;
    k=i;
    %>
            <td height="20" width="180"> </td>
          </tr>

        </table>



<%
   SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
	if ("POST".equals(request.getMethod())){
	   if (St_ReviewPage.equals("0101.jsp")){
			ST_DtdElementName="servlettrade";
//<明细处理
      ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
      ST_DtdElementName="servlettradedetail";
    String[][] ST_ArrayDetail=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);      
/*      if (ST_ArrayDetail==null) {
		System.out.println("!+++");
       	ST_ArrayDetail=new String[1][1];
      	ST_ArrayDetail[0][0]="";
      	}
		*/
	if (ST_ArrayHead==null)	 System.out.println("1+++");
	ST_ArrayHead=DetailReplace.ArrayRepl(ST_ArrayHead,ST_ArrayDetail);
//>明细处理   
      SplitDisplay_Tmp1.setHashtable(ST_ArrayHead);

			}
		}
		Vector_temp = new Vector();
		Vector_temp.add("商品代码");
		Vector_temp.add("商品名称");
		Vector_temp.add("单位");
		Vector_temp.add("计划数量");
		Vector_temp.add("单品数");
		Vector_temp.add("有效期");
		Vector_temp.add("备注");
		Vector_temp.add("入库单价");		
		Vector_temp.add("商品类型");		
   //<!--**重要:有明细才有以下-->
   Vector_temp.add("明细");
  //<!--**重要:有明细才有以上-->

 	Vector Vector_Justfy=new Vector();
															//onlynum----非空的数字
															//num--------可为空的数字
															//notnull----不能为空
															//date-------日期格式且不能为空
															//email------eMail格式且不能为空
															//datecannull-可以为空日期格式
															//emailcannull------可以为的eMail格式
	Vector_Justfy.add("");
	Vector_Justfy.add("");
	Vector_Justfy.add("");
	Vector_Justfy.add("");
	Vector_Justfy.add("");
	Vector_Justfy.add("num");
	SplitDisplay_Tmp1.setJustfyInput(Vector_Justfy);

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
   Vector_LinkFileName.add("010201.jsp");

   Vector Vector_Position=new Vector();
   Vector_Position.add(new Integer(5));
   Vector_Position.add(new Integer(6));
   SplitDisplay_Tmp1.setInputButton(Vector_Position);

   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);
   SplitDisplay_Tmp1.setRowPerPage(100);
   SplitDisplay_Tmp1.setShowButton(-1);
   SplitDisplay_Tmp1.setCHNMsgPosition(1);
   SplitDisplay_Tmp1.setDeletePage("0102bridge.jsp");
   SplitDisplay_Tmp1.setAddPage("0102bridge.jsp");
   SplitDisplay_Tmp1.setUpdatePage("0102bridge.jsp");
   SplitDisplay_Tmp1.setReturnPage("0102bridge.jsp");
   SplitDisplay_Tmp1.setScrollPage("0102.jsp");
SplitDisplay_Tmp1.setShowCheckButton(false);
   //以上display的显示做准备
   SplitDisplay_Tmp1.Display();%>


 <input type="button"  onfocus=clickbutton(this)   name="b_next" value="预览(F4)"  onclick=CheckAllValid('0102submit.jsp') class="pt11">
 <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onclick=parenthref("indexout.jsp") class="pt11">
<input type='hidden' name='Hidden_Check' value=''>
<input type='hidden' name='Hidden_Select_Name' value=''>
<!--**重要:有明细才有以下--><!--**重要:以下的要各个人自己加入到页面中-->
<input type="hidden" name="Hidden_Select_Detail" class="pt9" value=''>
<!--**重要:有明细才有以上--><!--**重要:以上的要各个人自己加入到页面中-->
<!-- 一类 -->
<input type="hidden" name="Hidden_One" class="pt9" value="<%=Vector_overall.elementAt(k)%>">
<!-- 一类 -->
</form>
</body>
<%

%>



</html>
<SCRIPT LANGUAGE="JavaScript">
 var obj;
 var i=0;
 var str_name="";
 for (i=0;i<document.form1.elements.length;i++){
      obj=document.form1.elements[i];
      str_name=obj.name;
   if ( (!(<%=Vector_overall.elementAt(k)%>)) && (str_name.substring(0,6)=="mingxi") )
   {
         obj.disabled=true;
    }
}
</SCRIPT>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
