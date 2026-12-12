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
											"query_name",
											"query_condition",
											"query_value"
									    };

String[] ST_StrOutXMLFiledDatas={ //返回的数据的DTD文档格式
											"spbm",//商品编码
											"ppxh",//品牌及型号
											"dw",//单位 
											"sl",//数量
											"ddbh",//定单编号
											"bz"//备注
											};
	
String return_sn=new String("");
String tcsj=new String("");
String gys=new String("");
  
  Vector Vector_temp;
  SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);   
  String[][] ST_ArrayHead=new String[1][1];
  String ST_DtdElementName="servlettrade";
  String ST_StrServlet			 = new String("cms/Ck_030502");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_ck030502_01.dtd");//上传数据的远程DTD文件名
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
	if (St_ReviewPage.equals("0501.jsp")) {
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
	  String  ST_QueryName=new String("1");
	  String  ST_QueryCon=new String("=");
	  String  ST_QueryValue=request.getParameter("RETURN_SN");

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
		document.location="0501.jsp";
	</script>
<%
		return;
		}
	}
%>
<script language="javascript" src="/cms/js/quickey.js"></script> 
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>
 
<script language="javascript" src="../../../buttonshare.js"></script>


<html>
<head>
<title>Untitled Document</title>
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body topmargin="0" leftmargin="0" class="bgpicture"  bgcolor="" marginwidth="0" marginheight="0"  onload="foc()">

<%
if ("POST".equals(request.getMethod())){
  if (St_ReviewPage.equals("0501.jsp")){
  ST_DtdElementName="servletheadtrade";
  ST_ArrayHead=ClientTranslate_Translate.getElementRowColString(ST_DtdElementName);
	int len1=ClientTranslate_Translate.getRowCounts(ST_DtdElementName);
  int len2=ClientTranslate_Translate.getMaxColCounts(ST_DtdElementName);		
  int j=0;
  for (int i=0;i<len1;i++){
	j=0;
  return_sn	=(String)(ST_ArrayHead[i][j++]);
  }
      Vector_temp=new Vector();
      Vector_temp.add((String)return_sn);
  
      session.setAttribute("cm.ebms.cmc.overall",Vector_temp);
  }
}
%>
<%
  Vector Vector_overall=(Vector)session.getAttribute("cm.ebms.cmc.overall");
int i=0;
%>

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center" >
  <tr align="center" valign="middle"> 
      <td> 
        
      <p><b class="pt11"><font color="#0000FF">退 厂 换 入 输 入</font></b></p>
        
         <form name="form1" method="post" action="">   
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9" height="27">
          <tr> 
            <td height="22" width="100"> 
              <p align="right">退厂单号：</p>
            </td>
            <td height="22" colspan="3"> 
             <%=charType.UnicodeToGB((String)Vector_overall.elementAt(i++))%>
            </td>
          </tr>
        </table>
        　<%
   int  i_Input_Value_Length=3;
   Vector Vector_Update=(Vector)session.getAttribute("cm.ebms.cmc.UpdateOldValue");//存放待修改记录的数据
   if (Vector_Update==null) {
		  Vector_Update=new Vector();
   		for (i=0;i<i_Input_Value_Length;i++) 
     {
        if (i==1)
            Vector_Update.add("1");//确保不空,页面调用Vector的数据不会错!   		  
        else
            Vector_Update.add("");//确保不空,页面调用Vector的数据不会错!   		
     }
  }
   else{
	   	if (Vector_Update.size()<i_Input_Value_Length)
	   		for (i=Vector_Update.size();i<i_Input_Value_Length;i++) Vector_Update.add(" ");//确保长度与录入框的个数一样
   		}
   i=0;
%>

        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr> 
            <td> 
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" width="134" align="center" height="20"> 
                    <p>品类号/商品号/批次号</p>
                  </td>
                  <td bgcolor="#FFFFFF" width="88" align="center" class="pt9">数量</td>
                  <td bgcolor="#FFFFFF" width="87" align="center" class="pt9">备注</td>
                </tr>
                <tr> 
                  <td bgcolor="#FFFFFF" class="pt9" align="center" height="20" width="134"> 
                    <input CM_EBMS_CMC_Check="notnull" CM_EBMS_CMC_Title="品类号商品号批次号" onfocus="next(this)"  type="text" name="SN"  value=<%=charType.UnicodeToGB((String)Vector_Update.elementAt(i++))%> >
                  </td>
                  <td bgcolor="#FFFFFF" align="center" width="88"> 
                    <input CM_EBMS_CMC_Check="onlynum" CM_EBMS_CMC_Title="数量"  onfocus="next(this)" type="text" name="RETURN_GOODS_COUNT"  value=<%=charType.UnicodeToGB((String)Vector_Update.elementAt(i++))%>>
                  </td>
                  <td bgcolor="#FFFFFF" align="center" width="118"> 
                      <input onfocus="next(this)"  type="text" name="memo"   value=<%=charType.UnicodeToGB((String)Vector_Update.elementAt(i++))%>>
                  </td>
                </tr>
              </table>        
            </td>        
          </tr>        
        </table>
        
     </td>        
    </tr>        
  </table>        
<%
   SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
   Vector_temp = new Vector();
   Vector_temp.add("品类号");
   Vector_temp.add("数量");
   Vector_temp.add("备注");

   Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
   Vector_LinkFileName.add("");//空时就不需要加入明细
   Vector_LinkFileName.add("");
   Vector_LinkFileName.add("");
   
   //以下display的显示做准备
   SplitDisplay_Tmp1.setTableHeader(Vector_temp);
   SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
   SplitDisplay_Tmp1.setRowPerPage(500);
   SplitDisplay_Tmp1.setShowButton(0);
   SplitDisplay_Tmp1.setDeletePage("0502bridge.jsp");
   SplitDisplay_Tmp1.setAddPage("0502bridge.jsp");
   SplitDisplay_Tmp1.setUpdatePage("0502bridge.jsp");
   SplitDisplay_Tmp1.setReturnPage("0502bridge.jsp");
   SplitDisplay_Tmp1.setScrollPage("0502.jsp");
   //SplitDisplay_Tmp1.setShowCheckButton(false);//setShowCheckButton的目的是可以不显示标志和Check按钮
   //以上display的显示做准备
   
   SplitDisplay_Tmp1.Display();
%>

<TABLE  align="center">
                <tr align="center"> 
                  <td bgcolor="#FFFFFF" class="pt11" colspan="6" height="35"> 
                    <input type="button"  onfocus=clickbutton(this)   name="b_next" value="下一步(F4)" 
<%
			Hashtable Hashtable_save=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
      if ((Hashtable_save==null) || (Translation.Hashtable_ColToRow(Hashtable_save).size()<=0)){
        System.out.println(" disabled=true ");
        out.print(" disabled=true ");
  		  }
%>                    
                    
                    
                     onclick=submitform("0502submit.jsp") class="pt11">
                    <input type="button"  onfocus=clickbutton(this)   name="b_exit" value="退出(F12)"  onclick=parenthref("indexout.jsp")  class="pt11">
                  </td>
                </tr>

</TABLE>
</form>
</body>
</html>
<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);//
	SystemOprate_Tmp1.ResetSystemParameter();//href("0701.jsp")
%>
