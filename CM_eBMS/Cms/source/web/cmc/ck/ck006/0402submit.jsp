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
		"oldxlh",//旧号
    "newxlh"//新号
		};
	String[] ST_StrInXMLFiledDatas1={
		"stor_rec_no"
		};
	
int i,j;
  String stor_rec_no=new String("");
  String stor_rec_time=new String("");
  String supply_id=new String("");
  String tcyy=new String("");

  Vector Vector_temp;
  String ST_DtdElementName="";
	String[][] ST_ArrayHead=new String[1][1];
  String ST_StrServlet	 = new String("cms/Ck_060402submit");//远程SERVLET名称
  String ST_StrServerDTDName = new String("cms/dtd/in_ck060402submit_01.dtd");//上传数据的远程DTD文件名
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
	if ("0402.jsp".equals(St_ReviewPage)){
      SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
      SplitDisplay_Tmp1.BackupTextDatas();
      Hashtable_Tmp1=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
      ST_ArrayHead=InvertFun.HashToArray(Hashtable_Tmp1);

      Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
      SplitDisplay_Tmp1.ClearSession();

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
      for (i=0;i<Vector_overall.size();i++){
          XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas1[i],(String)Vector_overall.elementAt(i));
          System.out.println("Vector_overall.elementAt(i)"+Vector_overall.elementAt(i));
          Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
      }
      Hashtable_Tmp1.put(new Integer(i_Count++),Vector_Tmp1);//主表
      Vector_XmlDTDElementName.add("clientheadtrade");

      Vector_Tmp1 = new Vector(); 
      XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],(String)request.getParameter("oldxlh"));
      Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
      System.out.println("oldxlh="+(String)request.getParameter("oldxlh"));
      XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],(String)request.getParameter("newxlh"));
      Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
      System.out.println("newxlh="+(String)request.getParameter("newxlh"));

      Hashtable_Tmp1.put(new Integer(i_Count++),Vector_Tmp1);//子表
      Vector_XmlDTDElementName.add("clienttrade");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
      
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
		document.location="0401.jsp";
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
 
<script language="javascript" src="../../../buttonshare.js"></script>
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

<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" class="bgpicture"  marginwidth="0" marginheight="0" >
  
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr>
      <td> 
        <form name="form1" method="post" action="0103.jsp">

        <table width="520" border="0" cellspacing="0" cellpadding="0" align="center" class="pt11">
          <tr align="center"> 
            <td height="25" colspan="2"><b><span class="pt11blue">序列号商品修改成功</span></b></td>
          </tr>
        </table>


<%
   SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
      if (St_ReviewPage.equals("0402.jsp")){
			ST_DtdElementName="servlettrade";
			ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
			SplitDisplay_Tmp1.setHashtable(ST_ArrayHead);

		Vector_temp = new Vector();
		Vector_temp.add("旧序列号");
		Vector_temp.add("新序列号");
 

   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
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
                    <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"   onclick=parenthref("indexout.jsp") class="pt11">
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
