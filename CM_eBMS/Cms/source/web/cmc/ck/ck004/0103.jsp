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
	String[] ST_StrInXMLFiledDatas={
				"sn",
				"return_goods_count",
				"memo"
		};
	
	String[] ST_StrInXMLFiledHeadDatas={
    "sn",
    "pers_userid",
    "jzsj",
    "lrsj",
    "jydd"
		};

int i,j;
      String ST_sn=new String("");
      String ST_pers_userid=new String("");
      String ST_jzsj=new String("");
      String ST_lrsj=new String("");
      String ST_jydd=new String("");

  Vector Vector_temp;
  String ST_DtdElementName="";
	String[][] ST_ArrayHead=new String[1][1];
  String ST_StrServlet	 = new String("cms/Ck_040103");//远程SERVLET名称
  String ST_StrServerDTDName = new String("cms/dtd/in_ck040103_01.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	int i_ErrorNo=-1,k,i_Count=0,i_SerialNo=0;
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
	if ("0102submit.jsp".equals(St_ReviewPage)){
      SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
      SplitDisplay_Tmp1.BackupTextDatas();
      Hashtable_Tmp1=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
      ST_ArrayHead=InvertFun.HashToArray(Hashtable_Tmp1);

      Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");

      Hashtable_Tmp1=Translation.Hashtable_ColToRow(Hashtable_Tmp1);
      ST_ArrayHead=InvertFun.HashToArray(Hashtable_Tmp1);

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

      Vector_Tmp1 = new Vector();     
      XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledHeadDatas[0],(String)Vector_overall.elementAt(0));
      Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
  	  XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledHeadDatas[1],(String)Vector_overall.elementAt(1));
	    Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
  	  XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledHeadDatas[2],(String)Vector_overall.elementAt(2));
	    Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
  	  XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledHeadDatas[3],(String)Vector_overall.elementAt(3));
	    Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
  	  XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledHeadDatas[4],(String)Vector_overall.elementAt(4));
	    Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
      Hashtable_Tmp1.put(new Integer(i_Count++),Vector_Tmp1);//主表
      Vector_XmlDTDElementName.add("clientheadtrade");			



      for (i=0;i<ST_ArrayHead.length;i++){ //一行一行，同时处理 子表,明细 数据
          Vector_Tmp1 = new Vector();      //子表

		  XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_ArrayHead[i][0]);
          Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		  XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_ArrayHead[i][3]);
          Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		  XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_ArrayHead[i][4]);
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
      SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
      SplitDisplay_Tmp1.RestoreSession();
%>
	<script language="javascript">
		alert("<%=charType.UnicodeToGB(ClientTranslate_Translate.getErrorMsg())%>");
		javascript:history.go(-2);
	</script>
<%
		return;
		}
          //SplitDisplay_Tmp1.ClearSession();

  }
}
%>


<%
System.out.println("OK2!!!!!!!!!!!!!!!!!!!!!!!!!!!");

if ("POST".equals(request.getMethod())){
	if ("0102submit.jsp".equals(St_ReviewPage)){
  ST_DtdElementName="servletheadtrade";
  ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
  int len1=ClientTranslate_Translate.getRowCounts(ST_DtdElementName);
  int len2=ClientTranslate_Translate.getMaxColCounts(ST_DtdElementName);		
  j=0;
  for (i=0;i<len1;i++){
	j=0;
ST_sn=(String)(ST_ArrayHead[i][j++]);
ST_pers_userid=(String)(ST_ArrayHead[i][j++]);
ST_jzsj=(String)(ST_ArrayHead[i][j++]);
ST_lrsj=(String)(ST_ArrayHead[i][j++]);
ST_jydd=(String)(ST_ArrayHead[i][j++]);
}

      Vector_temp=new Vector();
      Vector_temp.add((String)ST_sn);
      Vector_temp.add((String)ST_pers_userid);
      Vector_temp.add((String)ST_jzsj);
      Vector_temp.add((String)ST_lrsj);
      Vector_temp.add((String)ST_jydd);
      
      session.setAttribute("cm.ebms.cmc.overall",Vector_temp);
  
  }
}
%>
<%
   Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
   i=0;
	 int i_Head_Value_Length=5;//i_Head_Value_Length的初试化数值要各个人自己设定
   if (Vector_overall==null){
   		Vector_overall=new Vector();
   		for (i=0;i<i_Head_Value_Length;i++) Vector_overall.add("");//确保不空,页面调用Vector的数据不会错!
   		}   
   i=0;
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
 <script language="javascript" src="/cms/js/enter.js"></script>
 <script language="javascript" src="/cms/js/CheckAll.js"></script>
 
<script language="javascript" src="/cms/js/buttonshar.js"></script>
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

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="#FFFFFF" marginwidth="0" marginheight="0" >
  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr>
      <td> 
        <form name="form1" method="post" action="0103.jsp">

        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" class="pt11">
          <tr align="center"> 
            <td height="25" colspan="2"><b><span class="pt11blue">损 益 单</span></b> 
              <span class="pt11blue"><b class="pt11">录 入 成 功</b></span></td>
          </tr>
          <tr> 
            <td height="25">损益单号:<%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
            <td height="25">制单人: <%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
          </tr>
          <tr> 
            <td height="25">录入时间：<%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
            <td height="25">记帐时间：<%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
          </tr>
          <tr> 
            <td height="25">交易地点：<%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%></td>
            <td height="25"></td>
          </tr>

        </table>


<%
System.out.println("OK3!!!!!!!!!!!!!!!!!!!!!!!!!!!");

   SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
      if (St_ReviewPage.equals("0102submit.jsp")){
			ST_DtdElementName="servlettrade";
			ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
			SplitDisplay_Tmp1.setHashtable(ST_ArrayHead);

		Vector_temp = new Vector();
		Vector_temp.add("品类号/批次码");
		Vector_temp.add("品牌及型号");
		Vector_temp.add("单位");
		Vector_temp.add("数量");
		//Vector_temp.add("定单编号");
		Vector_temp.add("备注");
 

   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
//   Vector_LinkFileName.add("");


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



              </table>
            </td>
          </tr>
        </table>
        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center">
          <tr>
            
            <td height="40" class="pt11"> 损益部门签字: 　　　　　　　　财务部签字:　　　　　　　　　制单人:
 
</td>
          </tr>
          <tr align="center"> 
            
          <td class="pt9"> 
                    <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"    onclick=parenthref("indexout.jsp") class="pt11">
            </td>
          </tr>
        </table></form>
      </td>
    </tr></table>
 </body></html>         

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>
