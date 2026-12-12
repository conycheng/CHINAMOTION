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
boolean i_IsTrue = false;
if ("POST".equals(request.getMethod())){
	//	Boolean B_CM_Login=(Boolean)session.getAttribute("CM.EBMS.CMC.LOGIN");
	//	if ((B_CM_Login==null)||(!B_CM_Login.booleanValue())) {
	//		out.println("	<script language='javascript'>						");
	//		out.println("		alert('对不起，请您从起始页面登陆！');  ");
	//		out.println("	</script>                                 ");
	//		return;
	//	}
%>

<%
/* 	String[] ST_StrInXMLFiledDatas={ 	//上传的数据的DTD文档格式
                      "dianmian_id"	,	//仓库/店面号
                      "user_name"		,	//用户名
                      "password"			//用户密码
									    };

 	String[] ST_StrOutXMLFiledDatas={ //上传的数据的DTD文档格式
                      "dianmian_id"	,	//仓库/店面号
                      "system_id"	,		//系统标志
                      "user_name"	,		//用户名
                      "password"	,		//用户密码
                      "client_ip"	,		//本地IP
                      "server_ip"	,		//远程IP
                      "user_name_cn",		// 取得营业员中文名称
 											"store_name"  		// 取得营业点中文名称
									    };s
*/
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
		SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
		SystemOprate_Tmp1.ResetSystemParameter();
		i_IsTrue = true;
	%>
<%@ include file="dateandemp.jsp"%>

<script langugage="javascript" src="quickey.js"></script>
<script langugage="javascript" src="enter.js"></script>
<script LANGUAGE="JavaScript">
function OpenAnotherWin(szhref){
        AnotherWin = window.open(szhref,"AnotherWin", 
        "status=no,scrollbars=yes,edgeStyle=raised,borderSize=thin,resizeable=0,height=550,width=620,top=0,left=0,toolbar=no,menubar=no,minimize=0");
}
</script>
<html>
<head>
<title>mainlist</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<style type="text/css">

<!--

.pt9 {  font-family: "宋体"; font-size: 9pt; text-decoration: none}

.pt11 {  font-family: "宋体"; font-size: 11pt; text-decoration: none}

a:link {  text-decoration: none; color: #000000}

a:hover {  text-decoration: underline; color: #FF0000}

input{font-size:9pt}

a:active {  color: #00CC00; text-decoration: none}

a:visited {  color: #666666; text-decoration: none}

.pt9Copy { font-family: "宋体"; font-size: 9pt; text-decoration: none ; line-height: 15pt}

-->

</style>
</head>



<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF" onKeyPress="press()">

<table width="778" border="0" cellspacing="0" cellpadding="0">
  <tr>

    <td width="646" valign="top">
      <table width="100%" border="0" cellspacing="0" cellpadding="0">

        <tr>

          <td width="300"><img src="image/ss.gif" width="300" height="64"></td>

          <td width="346" valign="bottom">

            <table width="100%" border="0" cellspacing="0" cellpadding="0">

              <tr>

                <td colspan="2" class="pt9" height="20"><img src="image/dot.gif" width="5" height="5">
                  营业点：<%=XiTong_Value.getDTDStoreIdValue()%>　 　营业员工号：<%=employee_userno%></td>

              </tr>

              <tr>

                <td valign="top">

                  <table width="100%" border="0" cellspacing="0" cellpadding="0">

                    <tr bgcolor="#000000">

                      <td height="1"></td>

                    </tr>

                    <tr>

                      <td class="pt9" height="25" width="327"><img src="image/dot.gif" width="5" height="5">
                        当前位置：<a href="index.jsp">登录</a>-&gt;<a href="second2.jsp">基本功能列表</a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;日期：<%=server_date%></td>

                    </tr>

                  </table>

                </td>

                <td valign="top">

                  <table width="100%" border="0" cellspacing="0" cellpadding="0" height="100%">

                    <tr align="right" valign="top">

                      <td height="20" colspan="2"><img src="image/grow.gif" width="19" height="20"></td>

                    </tr>

                    <tr>

                      <td width="18"></td>

                      <td width="1" bgcolor="#E82C78"></td>

                    </tr>

                  </table>

                </td>

              </tr>

            </table>

          </td>

        </tr>

      </table>

    </td>

    <td rowspan="2" width="132" valign="top">

      <table width="100%" border="0" cellspacing="0" cellpadding="0">

        <tr>

          <td height="18">&nbsp;</td>

        </tr>

        <tr align="center">

          <td height="20" class="pt9">营业员照片：</td>

        </tr>

        <tr align="center">

          <td height="20" class="pt9"><img src="image/photo.gif" width="71" height="85"></td>

        </tr>

      </table>

      <table width="100%" border="0" cellspacing="0" cellpadding="0">

        <tr>

          <td width="5"></td>

          <td width="127">
            <table width="100%" border="0" cellspacing="0" cellpadding="0">
              <tr align="center">
                <td class="pt11" height="21"><iframe name="right" src="news.jsp" marginwidth=0 marginheight=0 frameborder=0 vspace=0 hspace=0 valign=center width=127 height=550>
                  </iframe></td>
              </tr>
            </table>
          </td>

        </tr>

      </table>

    </td>

  </tr>

  <tr>

    <td valign="top">
      <table width="100%" border="0" cellspacing="0" cellpadding="0" height="100">

        <tr>

          <td width="645" valign="top">
            <table width="100%" border="0" cellspacing="0" cellpadding="0">

              <tr>

                <td colspan="4" valign="top">

                  <table width="100%" border="0" cellspacing="0" cellpadding="0" bgcolor="#E82C78" height="22">
                    <tr bgcolor="#000000">
                      <td class="pt9" align="center" colspan="6" height="1"></td>
                    </tr>
                    <tr>
                      <td class="pt9" align="center"><a href="#cg"><font color="#FFFFFF">采购管理</font></a></td>
                      <td class="pt9" align="center"><a href="#ck"><font color="#FFFFFF">仓库管理</font></a></td>
                      <td class="pt9" align="center"><a href="#xs"><font color="#FFFFFF">销售管理</font></a></td>
                      <td class="pt9" align="center"><a href="#xt"><font color="#FFFFFF">系统维护</font></a></td>
                      <td class="pt9" align="center"><a href="#pf"><font color="#FFFFFF">批发管理</font></a></td>
                      <td class="pt9" align="center"><a href="#help"><font color="#FFFFFF">帮助</font></a></td>
                    </tr>
                  </table>

                </td>

              </tr>

              <tr>

                <td colspan="4" valign="top">
                  <table width="100%" border="0" cellspacing="0" cellpadding="0">
                    <tr>
                      <td width="30"></td>
                      <td class="pt11" width="615">
                        <div align="left"><b><font color="#0000FF"> </font></b>
                          <b><font color="#0000FF"> </font><font color="#0000FF"><br>
                          </font></b>
                          <table width="100%" border="0" cellspacing="0" cellpadding="0">
                            <tr>
                              <td align="center"><b><font color="#0000FF">-&gt;&gt;</font><a href="second.jsp"><font color="#0000FF">详细功能列表</font></a><font color="#0000FF"></font></b></td>
                            </tr>
                          </table>
                          <b><font color="#0000FF"><br>
                          <span class="pt11">采购管理</span>：</font></b> <a name="#cg"></a>
                        </div>
                        <table width="100%" border="0" cellspacing="0" cellpadding="0" class="pt11">
                          <tr align="left">
                            <td height="25" width="20"></td>
                            <td height="25" width="160"><a href="cmc/cg/cg001/indexout.jsp"><font color="#FF0000"><b>采购定单</b>(Alt+1):</font></a></td>
                            <td align="left"> <a href="cmc/cg/cg001/indexout0101.jsp" >定单输入<span class="pt9">(Alt+H)</span></a></td>
                            <td>&nbsp;</td>
                          </tr>
                          <tr align="left">
                            <td height="25"></td>
                            <td height="25"><a href="cmc/cg/cg002/indexout.jsp"><font color="#FF0000"><b>定价管理</b>(Alt+2):</font></a></td>
                            <td width="220" align="left"> <a href="cmc/cg/cg002/indexout0101.jsp" >非打包计划输入<span class="pt9">(Alt+I)</span></a></td>
                            <td> <a href="cmc/cg/cg002/indexout0201.jsp" >打包计划输入<span class="pt9">(Alt+K)</span></a></td>
                          </tr>
                        </table>
                        <table width="100%" border="0" cellspacing="0" cellpadding="0" height="8">
                          <tr>
                            <td></td>
                          </tr>
                        </table>
                        <span class="pt11"><b><font color="#0000FF">仓库管理</font></b></span><font color="#0000FF"><b>：</b><span class="pt9">
                        <a name="ck"></a> </span></font>
                        <table width="100%" border="0" cellspacing="0" cellpadding="0" class="pt11">
                          <tr align="left">
                            <td height="25" width="20">&nbsp;</td>
                            <td height="25"><a href="cmc/ck/ck001/indexout.jsp"><font color="#FF0000"><b>入库</b>(Alt+3):</font></a></td>
                            <td class="pt11" align="left"><a href="cmc/ck/ck001/indexout0101.jsp" >入库单输入<span class="pt9">(Alt+L)</span></a></td>
                            <td>&nbsp;</td>
                          </tr>
                          <tr align="left">
                            <td height="25" width="20">&nbsp;</td>
                            <td height="25" width="160" class="pt11"><a href="cmc/ck/ck002/indexout.jsp"><font color="#FF0000"><b>调拨</b>(Alt+4):</font></a></td>
                            <td width="220" class="pt11" align="left"><a href="cmc/ck/ck002/indexout0101.jsp" >调拨单录入(调出)<span class="pt9">(Alt+N)</span></a></td>
                            <td class="pt11"><a href="cmc/ck/ck002/indexout0201.jsp">调拨单确认(调入)<span class="pt9">(Alt+O)</span></a></td>
                          </tr>
                        </table>
                        <b><font color="#0000FF"> </font></b>
                        <table width="100%" border="0" cellspacing="0" cellpadding="0" height="8">
                          <tr>
                            <td></td>
                          </tr>
                        </table>
                        <b><font color="#0000FF"><span class="pt11">销售管理</span>：</font></b>
                        <a name="xs"></a>
                        <table width="100%" border="0" cellspacing="0" cellpadding="0" class="pt11">
                          <tr align="left">
                            <td height="25" width="20">&nbsp;</td>
                            <td height="25" width="160"><span class="pt11"><a href="cmc/xs/xs001/indexout.jsp"><font color="#FF0000"><b>商品销售</b>(Alt+9):</font></a></span></td>
                            <td width="220" align="left"><a href="cmc/xs/xs001/indexout0101.jsp" >营业点商品销售<span class="pt9">(Alt+Q)</span></a></td>
                            <td>&nbsp;</td>
                          </tr>
                        </table>
                        <b><font color="#0000FF"><span class="pt11"> </span></font></b>
                        <table width="100%" border="0" cellspacing="0" cellpadding="0" height="8">
                          <tr>
                            <td></td>
                          </tr>
                        </table>
                        <b><font color="#0000FF"><span class="pt11">系统维护</span>：</font></b>
                        <a name="xt"></a>
                        <table width="100%" border="0" cellspacing="0" cellpadding="0">
                          <tr>
                            <td width="20" class="pt9" height="25" align="right"></td>
                            <td width="160" class="pt11" height="25" align="left" valign="bottom"><a href="cmc/xt/xt001/indexout.jsp"><font color="#FF0000"><b>基本资料管理</b>(Alt+C):</font></a></td>
                            <td class="pt11" align="left" valign="middle" width="220"><a href="cmc/xt/xt001/indexout0701.jsp" >人员资料管理<span class="pt9">(Alt+S)</span></a></td>
                            <td class="pt11" align="left" valign="middle" colspan="4"><a href="cmc/xt/xt001/indexout0110.jsp">人员更改密码<span class="pt9">(Alt+T)</span></a></td>
                          </tr>
                          <tr>
                            <td class="pt9" height="26" align="left"></td>
                            <td class="pt11" height="26" align="left"><a href="cmc/xt/xt002/indexout.jsp"><font color="#FF0000"><b>编码管理</b>(Alt+E):</font></a></td>
                            <td class="pt11" align="left" height="26"><a href="cmc/xt/xt002/indexout0101.jsp" >商品品类码管理<span class="pt9">(Alt+U)</span></a></td>
                            <td class="pt11" align="left" colspan="4" height="26">&nbsp;</td>
                          </tr>
                          <tr>
                            <td class="pt9" height="25" align="left"></td>
                            <td class="pt11" height="25" align="left"><a href="cmc/xt/xt004/indexout.jsp"><font color="#FF0000"><b>角色管理</b>(Alt+F)</font></a><font color="#FF0000">:</font></td>
                            <td class="pt11" align="left"><a href="cmc/xt/xt004/indexout0101.jsp">角色权限管理<span class="pt9">(Alt+V)</span></a></td>
                            <td class="pt11" align="left" colspan="4">&nbsp;</td>
                          </tr>
                        </table>
                        <table width="100%" border="0" cellspacing="0" cellpadding="0" height="8">
                          <tr>
                            <td></td>
                          </tr>
                        </table>
                        <!-- <a href="cmc/bb/indexout.jsp"> -->
                        <font color="#0000FF"><b>报表管理</b>：</font> 
                        <!-- </a> -->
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
                            <td align="left"><a href="javascript:OpenAnotherWin('cmc/report/0120.jsp')">供应商结算报表<span class="pt9">(Alt+Z)</span></a>　</td>
                          </tr>
                          <tr>
                            <td class="pt9" align="left">&nbsp;</td>
                            <td height="25" align="left"><a href="javascript:OpenAnotherWin('cmc/report/0801.jsp')">营业点进销存报表<span class="pt9">(Alt+0)</span></a></td>
                            <td align="left">&nbsp;</td>
                          </tr>
                        </table>
                      </td>
                    </tr>
                  </table>
                  <b><font color="#0000FF"> </font></b></td>

              </tr>

              <tr>

                <td valign="top" colspan="4">
                  <p><br>
                  </p>

                  <table width="100%" border="0" cellpadding="0" cellspacing="0">

                    <tr valign="bottom">

                      <td height="85">

                        <div align="center"><a href="index.jsp"><img src="image/42.gif" width="80" height="75" border="0"></a></div>

                      </td>

                    </tr>

                  </table>

                  <p align="center"><font class="pt9"> </font> <font class="pt9"><br>

                    深圳润迅信息技术有限公司<br>

                    Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.<br>

                    E_mail:<a href="mailto:ebms@cm.com.cn"><font class="pt9">ebms@china-motion.com</font></a>

                    </font></p>

                </td>

              </tr>

              <tr>

                <td valign="top" colspan="4"></td>

              </tr>

              <tr>

                <td valign="top" colspan="4"></td>

              </tr>

              <tr>

                <td valign="top" colspan="4"></td>

              </tr>

              <tr>

                <td valign="top" colspan="4"></td>

              </tr>

              <tr>

                <td valign="top" colspan="4"></td>

              </tr>

            </table>

          </td>

          <td width="1" bgcolor="#E82C78"></td>

        </tr>

      </table>

    </td>

  </tr>

</table>

</body>

</html>

<%
		}
	}
if (!i_IsTrue){
%>
<script language="javascript">
	alert("用户名和密码不符！");
	window.location.href="index.jsp";
</script>
<%
	}
%>
