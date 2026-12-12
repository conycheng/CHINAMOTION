<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ include file="dateandemp.jsp"%>
<%@
	page language="java" contentType="text/html;charset=gb2312"
%>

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

	String ST_StrServlet			 = new String("cms/Login_Servlet");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_login.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1,i_count,i;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
	String ST_PreviewPageName="";
  charType charType_charType1=new charType();

	//以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	ST_PreviewPageName = XiTong_Value.getPageName();//上一个页面名，全部小写
	if (ST_PreviewPageName.equals("index.jsp")){
		//添加一条记录到HASH表
		Vector_Tmp1 = new Vector();
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDStoreIdLab(),(String)request.getParameter("textbox3"));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
//		SYstem.out.println(" 3 is "+(String)request.getParameter("textbox3"));
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),(String)request.getParameter("textbox"));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
//		SYstem.out.println(" 2 is "+(String)request.getParameter("textbox2"));
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),(String)request.getParameter("textbox2"));
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
//		SYstem.out.println(" 2 is "+(String)request.getParameter("textbox"));

		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
		Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

		ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
		ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
		ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
		ClientTranslate_Translate.setServletFileName(ST_StrServlet);
		ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
		ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
	  ClientTranslate_Translate.setLogin(true);

		ClientTranslate_Translate.TranslateData();
		i_ErrorNo=ClientTranslate_Translate.getErrorNo();
		if (i_ErrorNo!=0){
	%>
	<script language="javascript">
		alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
		window.location.href="<%=ST_PreviewPageName%>";
	</script>
	<%
			return;
			}
		String[][] ST_ArrayValues1=ClientTranslate_Translate.getElementRowColString("servertrade");
		i=0;
		XiTong_Value.setDTDStoreIdValue(ST_ArrayValues1[0][i++]);
		XiTong_Value.setDTDSystemIdValue(ST_ArrayValues1[0][i++]);
		XiTong_Value.setDTDNameValue(ST_ArrayValues1[0][i++]);
		XiTong_Value.setDTDPasswdValue(ST_ArrayValues1[0][i++]);
		XiTong_Value.setHttpClient(ST_ArrayValues1[0][i++]);
		XiTong_Value.setHttpServer(ST_ArrayValues1[0][i++]);
		XiTong_Value.setUserNameCN(ST_ArrayValues1[0][i++]);
		XiTong_Value.setStoreName(ST_ArrayValues1[0][i++]);
		Boolean B_CM_Login=new Boolean(true);
		session.setAttribute("CM.EBMS.CMC.LOGIN",B_CM_Login);

		}
	%>


<script LANGUAGE="JavaScript">
function OpenAnotherWin(szhref){
        AnotherWin = window.open(szhref,"AnotherWin",
        "status=no,scrollbars=yes,edgeStyle=raised,borderSize=thin,resizeable=0,height=550,width=620,top=0,left=0,toolbar=no,menubar=no,minimize=0");
}
</script>

<%@include file="/incl/common.inc" %>

<html>

<!--head -->

<%@include file="/incl/head.jsp" %>


 
<body bgcolor="#FFFFFF" text="#000000" leftmargin="0" topmargin="0" marginwidth="0" marginheight="0" class=bgpic>
<%@include file="/incl/menu.jsp" %>
<table width="772" border="0" cellspacing="0" cellpadding="0">
	
  <%@include file="/incl/top.jsp" %>
  <tr valign="top"> 
    <td height="46"> 
      <table width="772" border="0" cellspacing="0" cellpadding="0" height="49" background="/cms/image/top_02.gif">
        <tr> 
          <td valign="top" height="31"> 
          	
      		<%@include file="/incl/popmenu.jsp" %>

      		<%@include file="/incl/navigator.jsp" %>
            
          </td>
        </tr>
      </table>
    </td>
  </tr>
  <tr> 
    <td valign="top"> 
      <table width="772" border="0" cellspacing="0" cellpadding="0">
        <tr> 
          	
      
            <%@include file="/incl/left.jsp" %>
          <td width="542" valign="top">
            <table width="542" border="0" cellspacing="0" cellpadding="0">
              <tr> 
                <td height="383" valign="top"> 
                  <table width="542" border="0" cellspacing="5" cellpadding="5">
                    <tr> 
                      <td align="center" height="368">
                      
                      <font color="#FF0000">
                      <b><font size="5">欢迎进入润迅通信产品营销管理系统！</font></b></font> 
                     

                        <div align="left"><b><font color="#0000FF"> </font></b>
                          <b><font color="#0000FF"> </font><font color="#0000FF"><br>
                          </font></b>
                          <table width="100%" border="0" cellspacing="0" cellpadding="0">
                            <tr>
                              <td align="center"><b><font color="#0000FF">-&gt;&gt;</font><a href="second.jsp"><font color="#0000FF">详细功能列表</font></a><font color="#0000FF"></font></b></td>
                            </tr>
                          </table>
                          <b><font color="#0000FF"><br>
                          
                        </div>
                        <table width="100%" border="0" cellspacing="0" cellpadding="0" class="pt11">
                          <tr align="center">
                            
                            <td height="25"><a href="cmc/cg/cg001/indexout.jsp"><font color="#FF0000"><b>采购定单</b>(Alt+1):</font></a></td>
                          </tr>
                          <tr align="center">
                            <td height="25"><a href="cmc/cg/cg002/indexout.jsp"><font color="#FF0000"><b>定价管理</b>(Alt+2):</font></a></td>
                          </tr>
                          <tr align="center">
                            <td height="25"><a href="cmc/ck/ck001/indexout.jsp"><font color="#FF0000"><b>入库</b>(Alt+3):</font></a></td>
                          </tr>
                          <tr align="center">
                          		<td height="25"><a href="cmc/ck/ck002/indexout.jsp"><font color="#FF0000"><b>调拨</b>(Alt+4):</font></a></td>
								  </tr>	
								  <tr align="center">
								  		<td height="25"><span class="pt11"><a href="cmc/xs/xs001/indexout.jsp"><font color="#FF0000"><b>商品销售</b>(Alt+9):</font></a></span></td>
								  </tr>	
								  <tr align="center">
								  		<td height="25" ><a href="cmc/xt/xt001/indexout.jsp"><font color="#FF0000"><b>基本资料管理</b>(Alt+C):</font></a></td>
								  </tr>	
								  <tr align="center">
								  		<td class="pt11" height="26" ><a href="cmc/xt/xt002/indexout.jsp"><font color="#FF0000"><b>编码管理</b>(Alt+E):</font></a></td>
								  </tr>	
								  <tr align="center">
								  		<td class="pt11" height="25"><a href="cmc/xt/xt004/indexout.jsp"><font color="#FF0000"><b>角色管理</b>(Alt+F)</font></a><font color="#FF0000">:</font></td>
								  </tr>	
                        </table>
                        
                        
                        <!--<table>
                        	<tr>
                        	</tr>
                        </table>
                        
                        <font color="#0000FF"><b>报表管理</b>：</font> 
                        
                        <a name="bb"></a> <br>
                        <table width="100%" border="0" cellspacing="0" cellpadding="0" class="pt11">
                          <tr> 
                            <td class="pt9" height="25" align="left" width="180">　</td>
                            <td height="25" align="left" width="220"><a href="javascript:OpenAnotherWin('cmc/report/0101.jsp')" >库存查询报表<span class="pt9">(Alt+W)</span></a></td>
                            <td align="left"><a href="javascript:OpenAnotherWin('cmc/report/0601.jsp')">商品收入/支出报表<span class="pt9">(Alt+X)</span></a></td>
                          </tr>
                          <tr> 
                            <td class="pt9" align="left">&nbsp;</td>
                            <td height="25" align="left"><a href="javascript:OpenAnotherWin('cmc/report/0110.jsp')">营业员/营业点销售报表<span class="pt9">(Alt+Y)</span></a></td>
                            <td align="center"><a href="javascript:OpenAnotherWin('cmc/report/0120.jsp')">供应商结算报表<span class="pt9">(Alt+Z)</span></a>　</td>
                          </tr>
                          <tr>
                            <td class="pt9" align="left">&nbsp;</td>
                            <td height="25" align="left"><a href="javascript:OpenAnotherWin('cmc/report/0801.jsp')">营业点进销存报表<span class="pt9">(Alt+0)</span></a></td>
                            <td align="left">&nbsp;</td>
                          </tr>
                        </table>-->
                      </td>
                    </tr>
                  </table>
                  </td>
              </tr>
            </table>
          </td>
          
          <%@include file="/incl/right.jsp" %>
        </tr>
      </table>
    </td>
  </tr>
</table>

<%@include file="/incl/bottom.jsp" %>
</body>
<!-- #EndTemplate --></html>
