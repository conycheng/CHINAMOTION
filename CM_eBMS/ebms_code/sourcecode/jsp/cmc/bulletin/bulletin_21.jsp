<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!--
Function：
Designed：	深圳润迅信息技术有限公司eBMS项目组
Descript：
Parameter：
Author：		章桂华
Updated：
Date：			2002-07-2
-->
<%@ page contentType="text/html;charset=gb2312" import ="client.cm.ebms.cmc.share.*"%>

<%@
page import="
        java.io.*,
				java.util.*,
				javax.servlet.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*,
				client.cm.ebms.cmc.share.ClientTranslate,
				client.cm.ebms.cmc.share.XmlStrRepl,
				client.cm.ebms.cmc.share.charType
				"
%>

<%
String ST_SysDate = new String("");
SLWFDate SLWFDate_tmp1 = new SLWFDate();
ST_SysDate = SLWFDate_tmp1.getStrSysDate();

%>

<%
	//no cache cotroll  inc page
    response.setHeader("Pragma", "No-cache");
    response.setHeader("Cache-Control", "no-cache");
    response.setDateHeader("Expires",0); 
%>

<html>
<head>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../ebms.css">
</head>

<script language="javascript" src="../../quickey.js"></script>
<script language="javascript" src="../../enter.js"></script>
<script language="javascript" src="../../buttonshare.js"></script>
<script language="javascript" src="../../CheckAll.js"></script>

<script languge="javascript">
function href_next()
{
	var FileName="bulletin_22.jsp";
	if (form1.QUERY_NAME.value =="0"){
		CheckAllValid(FileName);
	}
	else{
		form1.QUERY_VALUE.CM_EBMS_CMC_Title=form1.QUERY_NAME.options[form1.QUERY_NAME.selectedIndex].text;
		form1.QUERY_VALUE.CM_EBMS_CMC_Check="notnull";
		CheckAllValid(FileName);
	}
}
</script>
<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="top" align="center">
      <p>&nbsp;</p>
      <p align="center">布告栏信息查询</p>
      <form name="form1" method="post" action="bulletin_1.jsp">
        <div align="center">
          <table width="100%" border="0" cellspacing="0" cellpadding="0" height="20">
            <tr>
              <td align="center">
                <p>&nbsp;</p>
                <table width="450" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399" class="pt11" align="center">
                  <tr align="center" valign="middle" bgcolor="#FFFFFF">
                    <td height="40" class="pt9">
                      <div align="center">查询条件</div>
                    </td>
                    <td height="40" class="pt9">
                      <div align="center">查询逻辑</div>
                    </td>
                    <td height="40" class="pt9">
                      <div align="center">查询内容</div>
                    </td>
                  </tr>
                  <tr align="center" valign="middle" bgcolor="#FFFFFF">
                    <td height="41" class="pt9">
                      <div align="center"> <span class="pt9"> 
                        <select name="QUERY_NAME" onFocus="next(this)" >
                          <option value="0">发布日期</option>
                          <option value="1">发布人员</option>
                          <option value="2">标题内容</option>
                        </select>
                        </span></div>
                    </td>
                    <td height="41" class="pt9">
                      <div align="center"> 
                        <select name="QUERY_CONDITION" onFocus="next(this)" >
                          <option value="&lt;=">&lt;=</option>
                          <option value="=" selected >=</option>
                          <option value="&gt;">&gt;</option>
                          <option value="&gt;=">&gt;=</option>
                          <option value="!=">!=</option>
                        </select>
                      </div>
                    </td>
                    <td height="41" class="pt9">
                      <div align="center"><font face="宋体" size="4">
                        <input type="text" name="QUERY_VALUE" maxlength="12" onFocus="next(this)" size="12" CM_EBMS_CMC_Title="交易查询时间"  CM_EBMS_CMC_Check="date" value="<%=ST_SysDate%>" >
                        </font></div>
                    </td>
                  </tr>
                </table>
                <p>
                  <input type="button" name="b_next" value="下一步(F4)" onClick="href_next()" onfocus= clickbutton(this) >
                  <input type="button" name="b_reset" value="重填(Alt+F3)" onClick="resetform()" onfocus= clickbutton(this) >
                  <input type="submit" name="b_exit" value="返回(F12)" onfocus= clickbutton(this) >
                </p>
                <p>&nbsp;</p>
              </td>
            </tr>
          </table>
        </div>
      <input type="hidden" name="b_oprate" value=<%=request.getParameter("oparete")%>>
      </form>
      <p>&nbsp;</p>
      </td>
  </tr>
</table>
</body>
</html>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	if ("POST".equals(request.getMethod()))
		if (XiTong_Value.getPageName().equals("bulletin_1.jsp")){
			session.setAttribute("cm.ebms.cmc.Bulletin.Oprate",new Integer(request.getParameter("oparete")));//2--修改；4--查询
		//out.println(XiTong_Value.getPageName());
			//out.println("\nhjshdfsdhfjsjh");
			}
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();

%>
