<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!-- 
Function：		格式：有关如何做前端的实例
Designed：		深圳润迅信息技术有限公司eBMS项目组
Parameter：	  无
Author：			章桂华
Updated：		
Date：				2002-7-20
Remark:			
-->
<%@ include file="../../commom.inc"%>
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
  String strAllContents ="";
  String strAllSenders ="";
  String strAllOpens ="";
  String strAllSubject ="";
  String strAllBDate ="";
  String strSplit="|&&|";
%>
<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage=new String("");
	St_ReviewPage = XiTong_Value.getPageName();
%>	

<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
									    };
	String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"subject",		          //发布标题
											"sender",    	          //发布人
											"b_date", 		          //发布日期
											"b_open", 		          //是否公开，原始1-公开,非1不公开，查询返回界面上用是否表示
											"content" 		          //内容 
											};

	String ST_StrServlet			 = new String("Bul_0201");//远程SERVLET名称
	String ST_StrServerDTDName = new String("dtd/in_bu2_1.dtd");//上传数据的远程DTD文件名

	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
  charType charType_charType1=new charType();
%>

<%

	Integer IOprate = (Integer) session.getAttribute("cm.ebms.cmc.Bulletin.Oprate");
	int intOprate = IOprate.intValue();
	//以下代码请大家照抄
	//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	//XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (St_ReviewPage.equals("bulletin_21.jsp")) {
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
	  String  ST_QueryName=request.getParameter("QUERY_NAME");
	  ST_QueryName=charType_charType1.UnicodeToGB(ST_QueryName);
	  String  ST_QueryCon=request.getParameter("QUERY_CONDITION");  
	  String  ST_QueryValue=charType_charType1.UnicodeToGB(request.getParameter("QUERY_VALUE"));
	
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
		Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数	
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
		alert("<%=ClientTranslate_Translate.getErrorMsg()%>");		
		window.location.href="bulletin_21.jsp";
	</script>
<%
		return;
		}
	}
%>

<html>
<head>
<title>布告栏查询结果</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../ebms.css"></head>
<script language="javascript" src="../../quickey.js"></script>
<script language="javascript" src="../../enter.js"></script>
<script language="javascript" src="../../zth3.js"></script>
<script language="javascript">

var strSplit1 =new Array(7);
strSplit1[0]="\r\n";
strSplit1[1]=" ";
strSplit1[2]="&";
strSplit1[3]="<";
strSplit1[4]=">";
strSplit1[5]="'";
strSplit1[6]="\"";

var strRepSplit1 =new Array(7);
strRepSplit1[0]="<br>";
strRepSplit1[1]="&nbsp;";
strRepSplit1[2]="&amp;";
strRepSplit1[3]="&lt;";
strRepSplit1[4]="&gt;";
strRepSplit1[5]="&apos;";
strRepSplit1[6]="&quot;";

function strReplace(strString,strSplit,strRepSplit){
	var strRtn="";
	var str1 = strString;
	var arrayStr1 = str1.split(strSplit);
	var j=0;
	for (j=0;j<arrayStr1.length-1;j++){
		strRtn+=arrayStr1[j]+strRepSplit;
		}
	strRtn+=arrayStr1[j];
	return strRtn;
	}

function CheckCanUpdate(a){
	var num=0,iSelected=-1;
	
	for(var i=0;i<form1.elements.length;i++){
	  if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")) {
	  	if (iSelected<0) iSelected = i;
	  	num+=1;
	  	}
		}
	if(num==0 || num>1)  alert("您只能选择一个进行编缉!")
	else{
		var strSplit="<%=strSplit%>";
		var all_sen = form1.hidden_all_senders.value;
		var arraySelUserName = all_sen.split(strSplit);
		if (arraySelUserName[iSelected]==form1.Login_UserName.value){
		  var all_open = form1.hidden_all_open.value;
			var arrayAllOpen = all_open.split(strSplit);
			document.form1.hidden_one_open.value = arrayAllOpen[iSelected];

		  var all_subject = form1.hidden_all_subject.value;
			var arrayAllSub = all_subject.split(strSplit);
			document.form1.hidden_one_subject.value = arrayAllSub[iSelected];

			var all_contents=form1.hidden_all_contents.value;
			var arrayContents=all_contents.split(strSplit);
			document.form1.hidden_one_content.value = arrayContents[iSelected];
			
			var all_bdates=form1.hidden_all_b_date.value;
			var arrayB_Dates=all_bdates.split(strSplit);
			document.form1.hidden_one_b_date.value = arrayB_Dates[iSelected];
			
		  document.form1.action=a;
	  	document.form1.submit();
	  	}
	  	else
	  	alert("这是’"+arraySelUserName[iSelected]+"’添加的消息，你无权修改!");
		}
	}

function press_print(a){
	var strSplit="<%=strSplit%>";
	var iSelected=-1;
	var num=0;
	for(var i=0;i<form1.elements.length;i++){
	  if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")) {
	  	if (iSelected<0) iSelected = i;
	  	num+=1;
	  	}
		}
	if (num==0 || num>1) {
		alert("您只能选择一个进行查看详细内容!")
		return;
		}
	var all_open = form1.hidden_all_open.value;
	var arrayAllOpen = all_open.split(strSplit);
	var bCanSee = 1;

	var all_sen = form1.hidden_all_senders.value;
	var arraySelUserName = all_sen.split(strSplit);
	var strOwnerUser = arraySelUserName[iSelected];

	if (arrayAllOpen[iSelected]=="否")
		if (arraySelUserName[iSelected]!=form1.Login_UserName.value) bCanSee = 0;
	if (bCanSee == 1){
		  var all_open = form1.hidden_all_open.value;
			var arrayAllOpen = all_open.split(strSplit);
			document.form1.hidden_one_open.value =  arrayAllOpen[iSelected];

		  var all_subject = form1.hidden_all_subject.value;
			var arrayAllSub = all_subject.split(strSplit);
			document.form1.hidden_one_subject.value = arrayAllSub[iSelected];

			var all_contents=form1.hidden_all_contents.value;
			var arrayContents=all_contents.split(strSplit);
			document.form1.hidden_one_content.value = arrayContents[iSelected];
			
			var all_bdates=form1.hidden_all_b_date.value;
			var arrayB_Dates=all_bdates.split(strSplit);
			document.form1.hidden_one_b_date.value = arrayB_Dates[iSelected];
			document.form1.BulletinOwner.value = strOwnerUser;
			document.form1.action=a;
	  	document.form1.submit();
		}
		else
		alert("很抱歉，此消息目前还没有公开，您不能打印本消息的具体内容!");
	}

function press_detail(){
	var strSplit="<%=strSplit%>";
	var iSelected=-1;
	for(var i=0;i<form1.elements.length;i++){
	  if ((form1.elements[i].checked) && (form1.elements[i].name != "chkall")) {
	  	if (iSelected<0) iSelected = i;
	  	break;
	  	}
		}
	if (iSelected<0) {
		alert("您必须选择一个进行查看详细内容!")
		return;
		}
	var all_open = form1.hidden_all_open.value;
	var arrayAllOpen = all_open.split(strSplit);
	var bCanSee = 1;
	if (arrayAllOpen[iSelected]=="否"){
		var all_sen = form1.hidden_all_senders.value;
		var arraySelUserName = all_sen.split(strSplit);
		if (arraySelUserName[iSelected]!=form1.Login_UserName.value) bCanSee = 0;
		}
	if (bCanSee == 1){
		var all_contents=form1.hidden_all_contents.value;
		var arrayContents=all_contents.split(strSplit);
		var strContent=arrayContents[iSelected];
		for (var count1=0;count1<strSplit1.length;count1++){
			strContent=strReplace(strContent,strRepSplit1[count1],strSplit1[count1]);
			}
		form1.context.value=strContent;
		}
		else
		alert("很抱歉，此消息目前还没有公开，您不能看到具体内容!");
	}

</script>

<body bgcolor="#FFFFFF" topmargin="0" onload="foc()">
<form name="form1" method="post" action="">
  <table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr align="center"> 
      <td align="center"> <font color="#000000"><b class="pt11"><font color="#0000FF">布 
        告 查 询 结 果 表</font></b></font> <br>
        <font color="#0000FF"><span class="pt9"> </span></font><br>
<%
  SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
  if (St_ReviewPage.equals("bulletin_23.jsp")||St_ReviewPage.equals("bulletin_print.jsp")){
	  strAllContents =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_contents"));
	  //System.out.println("strAllContents is ....:"+strAllContents);
	  strAllSenders =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_senders"));
	  strAllOpens =charType_charType1.UnicodeToGB(request.getParameter("hidden_all_open"));
  	strAllBDate = charType_charType1.UnicodeToGB(request.getParameter("hidden_all_b_date"));
	  strAllSubject = charType_charType1.UnicodeToGB(request.getParameter("hidden_all_subject"));
  	}
	if (St_ReviewPage.equals("bulletin_21.jsp")){
		String[][] ST_TmpArray1=ClientTranslate_Translate.getElementRowColString("servlettrade");//二维数组
		String[][] ST_TmpArray2= new String[ST_TmpArray1.length][ST_TmpArray1[0].length-1];
		for (int i=0;i<ST_TmpArray1.length;i++){
				int j;
				for (j=0;j<ST_TmpArray2[0].length;j++)	ST_TmpArray2[i][j]=ST_TmpArray1[i][j];
				strAllSubject+=ST_TmpArray1[i][0]+strSplit;//如果是标题，则将他记录下来
				strAllSenders+=ST_TmpArray1[i][1]+strSplit;//如果是发送人，则将他记录下来
				strAllBDate+=ST_TmpArray1[i][2]+strSplit;//如果是发送人，则将他记录下来
				strAllOpens  +=ST_TmpArray1[i][3]+strSplit;//如果是开放标志，则将他记录下来
				strAllContents +=ST_TmpArray1[i][j]+strSplit;
				}
	  SplitDisplay_Tmp1.setBulletin(1);
	  SplitDisplay_Tmp1.setHashtable(ST_TmpArray2);
	  SplitDisplay_Tmp1.setBulletin(0);
 		}
   Vector Vector_temp = new Vector();
   Vector_temp.add("发布标题");
   Vector_temp.add("发布人");
   Vector_temp.add("发布日期");
   Vector_temp.add("是否公开");
	
   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
	 Vector_LinkFileName.add(""); 
   
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面 
   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setShowCheckButton(true);
   SplitDisplay_Tmp1.setRowPerPage(9999999);
   SplitDisplay_Tmp1.setShowButton(-1);
   SplitDisplay_Tmp1.setShowCheckButton(true);
   //以上display的显示做准备
	 
   if (St_ReviewPage.equals("bulletin_23.jsp")||St_ReviewPage.equals("bulletin_print.jsp")) SplitDisplay_Tmp1.setBulletin(1);
   SplitDisplay_Tmp1.Display();
   if (St_ReviewPage.equals("bulletin_23.jsp")||St_ReviewPage.equals("bulletin_print.jsp")) SplitDisplay_Tmp1.setBulletin(0);
%>

<div align='center'>
<%
if (intOprate==2){
%>
<input type='button' name='b_add' onfocus=clickbutton(this) class='pt9' value='增加(F7)' Onclick='press_add("bulletin_11.jsp")'>
<input type='button' name='b_update' onfocus=clickbutton(this) class='pt9' value='修改(Alt+F11)' Onclick='CheckCanUpdate("bulletin_23.jsp")'>
<%
}
%>
<input type="button" name="b_print" value="打印(Alt+F5)" class="pt9" onclick=press_print("bulletin_print.jsp")>
<input type='button' name='b_conent' onfocus=clickbutton(this) class='pt9' value='详细信息' Onclick='press_detail()'>
<input type='button' name='b_exit' onfocus=clickbutton(this) class='pt9' value='返回(F12)' Onclick='press_return("bulletin_21.jsp")'>

</div>
		<div align='center'>
			<textarea name="context" cols="80" rows="8" readonly=false style="visibility:visible"></textarea>
		</div>

      </td>
    </tr>
  </table>
<input type='hidden' name='Login_UserName' value='<%=XiTong_Value.getDTDNameValue()%>'>
<input type='hidden' name='Hidden_Check' value=''>
<input type='hidden' name='Hidden_Button' value=''>
<input type='hidden' name='Hidden_Select_Name' value=''>
<input type='hidden' name='hidden_all_subject' value='<%=strAllSubject%>'>
<input type='hidden' name='hidden_all_open' value='<%=strAllOpens%>'>
<input type='hidden' name='hidden_all_b_date' value='<%=strAllBDate%>'>
<input type='hidden' name='hidden_all_contents' value='<%=strAllContents%>'>
<input type='hidden' name='hidden_all_senders' value='<%=strAllSenders%>'>
<input type='hidden' name='hidden_one_open' value=''>
<input type='hidden' name='hidden_one_b_date' value=''>
<input type='hidden' name='hidden_one_subject' value=''>
<input type='hidden' name='hidden_one_content' value=''>

<input type='hidden' name='BulletinOwner' value=''>

</form>
<p align="center" class="pt9"> <font size="+6"> </font></p>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
