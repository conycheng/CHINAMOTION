<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<!--
Function：
Designed：	深圳润迅信息技术有限公司eBMS项目组
Descript：
Parameter：
Author：		陈玮
Updated：
Date：			2001-03-20
-->

<html>
<head>
<%@ page contentType="text/html;charset=gb2312" import ="client.cm.ebms.cmc.share.*"%>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">

<%@
page	import="
			java.io.*,
			java.util.*,
			javax.servlet.*,
			javax.servlet.http.*,
			client.cm.ebms.cmc.share.ClientTranslate,
			client.cm.ebms.cmc.share.XmlStrRepl,
			client.cm.ebms.cmc.share.charType
			"
%>

<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

</head>

<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
									"query_name",
									"query_condi",
									"query_value"
							  	};

 	String[] ST_StrOutXMLFiledDatas={ //上传的数据的DTD文档格式
									"bak_mac_sn"		,//备机编号
									"model_desc"		,//品类描述
									"explain"				,//借出原因
									"type"					,//类型
									"out_date"			,//借用日期
									"back_date"			,//归还期
									"deposit"				,//押金
									"debit_man"			,//借用人
									"agree_man"			,//批借人
									"credit_man"		,//借出人
									"flag"					//标志
							    };

	String ST_StrServlet			 = new String("cms/Xs_002_06031");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_06031.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1,i,j;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
  Vector Vector_Tmp2=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
%>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写

	if (St_ReviewPage.equals("0602.jsp"))

		{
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

		//再添加一条记录到HASH表
		i=0;

		Vector_Tmp2=new Vector();//Vector_Tmp1复位

		String  ST_Temp2=charType.UnicodeToGB((String)request.getParameter("querytype"));
		if (ST_Temp2==null) ST_Temp2="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_Temp2);
		Vector_Tmp2.add((Object)XmlDtdAttObj_Temp1);

		ST_Temp2=charType.UnicodeToGB((String)request.getParameter("querycondi"));
		if (ST_Temp2==null) ST_Temp2="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_Temp2);
		Vector_Tmp2.add((Object)XmlDtdAttObj_Temp1);

		ST_Temp2=charType.UnicodeToGB((String)request.getParameter("querytext"));
		if (ST_Temp2==null) ST_Temp2="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_Temp2);
		Vector_Tmp2.add((Object)XmlDtdAttObj_Temp1);

		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp2);	//再加到HASH表
		Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

		ClientTranslate_Translate.setServerURL(XiTong_Value.getHttpClient());
		ClientTranslate_Translate.setClientURL(XiTong_Value.getHttpServer());
		ClientTranslate_Translate.setDealHashtable(Hashtable_Tmp1);
		ClientTranslate_Translate.setServletFileName(ST_StrServlet);
		ClientTranslate_Translate.setDTDFileName(ST_StrServerDTDName);
		ClientTranslate_Translate.setXmlDTDElementName(Vector_XmlDTDElementName);
		ClientTranslate_Translate.TranslateData();

		i_ErrorNo=ClientTranslate_Translate.getErrorNo();

		if (i_ErrorNo!=0)
		{
		%>
		<script language="javascript">
			alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
			window.location.href="0602.jsp";
		</script>
		<%
		return;
		}
		}
		String[][] ST_ArrayValues=ClientTranslate_Translate.getElementRowColString("servlettrade");

		session.removeAttribute("ST");

		session.setAttribute("ST",ST_ArrayValues);
		%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script languge="javascript">
function href_exit()
{
	window.location.href="0601.jsp"
}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="top">
      <p>&nbsp;</p>
      <p align="center">商品销售售后管理</p>
      <p align="center">备机借用还机</p>
      <form method="post" action="" name="form1">
        <div align="center">
          <table width="480" border="0" cellspacing="0" cellpadding="0" class="pt9">
            <tr>
              <td align="center" valign="middle">
                <div align="center">
                  <table width="480" border="0" cellspacing="1" cellpadding="1" align="center" bgcolor="#003399">
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="121" height="30" class="pt9">备机使用单编号</td>
                      <td colspan="3" height="30" class="pt9">
                        <input type="text" name="backup_use_sn" onFocus="next(this)" size="40" maxlength="40" CM_EBMS_CMC_Title="备机使用单编号"  CM_EBMS_CMC_Check="notnull" >
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="121" height="30" class="pt9">
                        <div align="center">商品编号:</div>
                      </td>
                      <td width="110" height="30" class="pt9">
                        <div align="center"><%=ST_ArrayValues[0][0]%></div>
                      </td>
                      <td width="112" class="pt9">
                        <div align="center">借出类型:</div>
                      </td>
                      <td width="124" class="pt9">
                        <div align="center"><%=ST_ArrayValues[0][0]%></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="121" height="30" class="pt9">
                        <div align="center">原因:</div>
                      </td>
                      <td width="110" height="30" class="pt9">
                        <div align="center"><%=ST_ArrayValues[0][0]%></div>
                      </td>
                      <td width="112" class="pt9">
                        <div align="center">借出人:</div>
                      </td>
                      <td width="124" class="pt9">
                        <div align="center"><%=ST_ArrayValues[0][0]%></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="121" height="28" class="pt9">
                        <div align="center">商品名称:</div>
                      </td>
                      <td colspan="3" height="28" class="pt9">
                        <div align="center"><%=ST_ArrayValues[0][0]%></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td class="pt9" height="31" width="121">
                        <div align="center">押金:</div>
                      </td>
                      <td colspan="3" class="pt9" height="31">
                        <div align="center"><%=ST_ArrayValues[0][0]%></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="121" class="pt9" height="27">
                        <div align="center">借用日期:</div>
                      </td>
                      <td width="110" class="pt9" height="27">
                        <div align="center"><%=ST_ArrayValues[0][0]%></div>
                      </td>
                      <td width="112" class="pt9" height="27">
                        <div align="center">归还期:</div>
                      </td>
                      <td width="124" class="pt9" height="27">
                        <div align="center"><%=ST_ArrayValues[0][0]%></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="121" class="pt9" height="26">
                        <div align="center">借用人:</div>
                      </td>
                      <td width="110" class="pt9" height="26">
                        <div align="center"><%=ST_ArrayValues[0][0]%></div>
                      </td>
                      <td width="112" class="pt9" height="26">
                        <div align="center">批借人:</div>
                      </td>
                      <td width="124" class="pt9" height="26">
                        <div align="center"><%=ST_ArrayValues[0][0]%></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td class="pt9" height="34" width="121">
                        <div align="center">还机情况:</div>
                      </td>
                      <td class="pt9" height="34" width="110">
                        <div align="center">
                          <select name="select" onFocus="next(this)">
                            <option value="良好" selected>良好</option>
                            <option value="好">好</option>
                            <option value="损坏">损坏</option>
                          </select>
                        </div>
                      </td>
                      <td class="pt9" height="34" width="112">
                        <div align="center">付款种类:</div>
                      </td>
                      <td class="pt9" height="34" width="124">
                        <div align="center">
                          <select name="currency"  onFocus="next(this)">
                            <option value="R" selected>人民币</option>
                            <option value="H">港币</option>
                          </select>
                        </div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td class="pt9" width="121">
                        <div align="center">付款方式:</div>
                      </td>
                      <td class="pt9" width="110">
                        <div align="center">
                          <select name="paytype"  onFocus="next(this)">
                            <option value="C" selected>现金</option>
                            <option value="Q">支票</option>
                          </select>
                        </div>
                      </td>
                      <td class="pt9" width="112">
                        <div align="center">付款金额:</div>
                      </td>
                      <td class="pt9" width="124">
                        <div align="center">
                          <input type="text" name="paymoney" value="0.00" onFocus="next(this)" size="10" maxlength="10" CM_EBMS_CMC_Title="付款金额"  CM_EBMS_CMC_Check="onlynum" >
                        </div>
                      </td>
                    </tr>
                  </table>
                  <div align="center"> </div>
                  <p align="center">
                    <input type="button" name="b_submit" value="提交(F2)" onClick="CheckAllValid('06022.jsp')" onfocus= clickbutton(this) >
                    <input type="button" name="b_back" value="返回(Alt+R)" onClick=href("0601.jsp") onfocus= clickbutton(this) >
                  </p>
                </div>
              </td>
            </tr>
          </table>
          <br>
        </div>
        </form>
    </td>
  </tr>
</table>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>