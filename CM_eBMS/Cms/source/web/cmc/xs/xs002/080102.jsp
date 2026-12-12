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
 	String[] ST_StrInXMLFiledDatas={ 				//上传的数据的DTD文档格式
											"bar_code"					//备机商品编码
											};

 	String[] ST_StrOutXMLFiledDatas={		 		//返回的数据的DTD文档格式
											"goods_id",					//商品编码
											"goods_site",				//商品库存点
											"goods_model_desc", //商品规格型号
											"goods_status",	    //商品状态
											"goods_if_bak",			//商品是否备机
											"goods_desc",       //商品说明
											"goods_memo"		    //商品备注
											};

	String ST_StrServlet			 = new String("cms/Xs_002_080102");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_080102.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1,i;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
%>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);

	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();

	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写

	if (St_ReviewPage.equals("080101.jsp")) {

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
		Vector_Tmp1=new Vector();//Vector_Tmp1复位

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],charType.UnicodeToGB((String)request.getParameter("goods_id")));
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
		window.location.href="080101.jsp";
	</script>
<%
		return;
		}
		String[][] ST_ArrayValue1=ClientTranslate_Translate.getElementRowColString("servlettrade");
		session.removeAttribute("cm.ebms.cmc.InfoData");
		session.setAttribute("cm.ebms.cmc.InfoData",ST_ArrayValue1[0]);
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script languge="javascript">
function href_next()
{
	form1.action="080103.jsp";
	form1.submit();
}

function href_back()
{
	window.location.href="0801.jsp"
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
      <p align="center">备机管理登记表--增加</p>
      <form method="post" action="" name="form1">
        <div align="center"><br>
          <table width="480" border="0" cellspacing="0" cellpadding="0">
            <tr align="center">
              <td valign="middle">
                <div align="center">
                  <table width="480" border="0" cellspacing="1" cellpadding="1" align="center" bgcolor="#003399">
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="132" height="30" class="pt9">
                        <div align="center">商品编号：</div>
                      </td>
                      <td width="132" height="30" class="pt9"><%=ST_ArrayValue1[0][0]%>
                        <div align="center"></div>
                      </td>
                      <td colspan="2" class="pt9">
                        <div align="center"></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="132" height="30" class="pt9">
                        <div align="center">营业点编号：</div>
                      </td>
                      <td width="132" height="30" class="pt9"><%=ST_ArrayValue1[0][1]%>
                        <div align="center"></div>
                      </td>
                      <td width="132" class="pt9">
                        <div align="center">商品名称：</div>
                      </td>
                      <td width="132" class="pt9"><%=ST_ArrayValue1[0][2]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="132" height="30" class="pt9">
                        <div align="center">状态：</div>
                      </td>
                      <td width="132" height="30" class="pt9"><%=ST_ArrayValue1[0][3]%>
                        <div align="center"></div>
                      </td>
                      <td width="132" class="pt9">
                        <div align="center">是否备机：</div>
                      </td>
                      <td width="132" class="pt9"><%=ST_ArrayValue1[0][4]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td width="132" height="27" class="pt9">
                        <div align="center">说明：</div>
                      </td>
                      <td colspan="3" height="27" class="pt9"><%=ST_ArrayValue1[0][5]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td height="30" class="pt9">
                        <div align="center">管理人：</div>
                      </td>
                      <td colspan="3" class="pt9" height="30">
                        <div align="center">
                          <input type="text" name="manager" maxlength="30" size="30"  onFocus="next(this)"  CM_EBMS_CMC_TITLE="管理人"  CM_EBMS_CMC_CHECK="notnull"  >
                        </div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td class="pt9">
                        <div align="center">备注：</div>
                      </td>
                      <td colspan="3" class="pt9"><%=ST_ArrayValue1[0][6]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                  </table>
                  <p>
                    <input type="button" name="b_submit" value="确认(F2)" onClick="CheckAllValid('080103.jsp')" clickbutton(this)  >
                    <input type="button" name="b_back" value="返回(Alt+R)" onClick="href_back()" clickbutton(this) >
                  </p>
                </div>
              </td>
            </tr>
          </table>

        <p>&nbsp;</p></div>
        <p>&nbsp;</p>
        </form>
    </td>
  </tr>
</table>
</body>
</html>

<%
	}
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>