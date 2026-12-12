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

<%
	//no cache cotroll  inc page
    response.setHeader("Pragma", "No-cache");
    response.setHeader("Cache-Control", "no-cache");
    response.setDateHeader("Expires", 0);
%>

<html>
<head>
<%@ page contentType="text/html;charset=gb2312" import ="client.cm.ebms.cmc.share.*"%>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">

<%@
page	import="
			java.io.*,
			javax.servlet.*,
			javax.servlet.http.*,
			client.cm.ebms.cmc.share.*
			"
%>

<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

</head>

<script language="javascript">
function href_exit()
{
	window.location.href="0801.jsp"
}
</script>

<%@
page	import="
			java.io.*,
			javax.servlet.*,
			javax.servlet.http.*,
			client.cm.ebms.cmc.share.ClientTranslate,
			client.cm.ebms.cmc.share.XmlStrRepl,
			client.cm.ebms.cmc.share.charType
			"
%>

<%
	String ST_providerid;
	String ST_model_code;
	String ST_serial_no;
	String ST_price;
	String ST_memo;

	ST_providerid = new String("");
  ST_providerid = charType.UnicodeToGB((String)request.getParameter("providerid"));

	ST_model_code = new String("");
  ST_model_code = charType.UnicodeToGB((String)request.getParameter("model_code"));

  ST_serial_no = new String("");
  ST_serial_no = charType.UnicodeToGB((String)request.getParameter("serial_no"));

  ST_price = new String("");
  ST_price = charType.UnicodeToGB((String)request.getParameter("price"));

  ST_memo = new String("");
  ST_memo = charType.UnicodeToGB((String)request.getParameter("memo"));

%>

<%
 	String[] ST_StrInXMLFiledDatas={ 					//上传的数据的DTD文档格式
									"providerid",							//商品供应商编号
									"model_code",							//商品的型号类型编码
									"serial_no",							//商品的编号，商品的序列号
									"price",									//商品的入库价格
									"memo"										//商品入库备注
									};

 	String[] ST_StrOutXMLFiledDatas={ 				//上传的数据的DTD文档格式
									"providername",						//商品供应商名称
									"model_name",							//商品的类型描述
									"serial_no",							//商品编号
									"price",									//商品入库价格
									"memo"										//商品入库备注
							    };

	String ST_StrServlet			 = new String("cms/Xs_001_0802");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs001_0802.dtd");//上传数据的远程DTD文件名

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

	if (St_ReviewPage.equals("0801.jsp")){

		Vector_Tmp1 = new Vector();

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDStoreIdLab(),XiTong_Value.getDTDStoreIdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		if ((XiTong_Value.getDTDNameValue() == null)||(XiTong_Value.getDTDNameValue().equals("")))
					{
					%>
					<script language="javascript">
						alert("用户用户名为空，请重新登录!!!");
						window.location.href="0801.jsp";
						</script>
					<%
						return;
					}

					if ((XiTong_Value.getDTDStoreIdValue() == null)||(XiTong_Value.getDTDStoreIdValue().equals("")))
					{
					%>
					<script language="javascript">
						alert("用户店面编号为空，请重新登录!!!");
						window.location.href="0801.jsp";
						</script>
					<%
						return;
					}

					if (XiTong_Value.getDTDStoreIdValue().equals("0"))
					{
					%>
					<script language="javascript">
						alert("用户店面编号为0不允许，请重新登录!!!");
						window.location.href="0801.jsp";
						</script>
					<%
						return;
					}

		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
		Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

		//再添加一条记录到HASH表
		i=0;

		Vector_Tmp1=new Vector();//Vector_Tmp1复位

		if (ST_providerid==null) ST_providerid="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_providerid);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		if (ST_model_code==null) ST_model_code="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_model_code);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		if (ST_serial_no==null) ST_serial_no="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_serial_no);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		if (ST_price==null) ST_price="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_price);
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		if (ST_memo==null) ST_memo="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_memo);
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
		//系统调用判断，如果错误返回上级页面
		if (i_ErrorNo!=0)
		{
		%>
		<script language="javascript">
			alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
			window.location.href="0801.jsp";
		</script>
		<%
		return;
		}
		}
		%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<body bgcolor="#FFFFFF"  class="bgpicture" topmargin="0" onload="foc()">
<script language="JavaScript">
	if (document.all)	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
    <td>
      <p>&nbsp;</p>
      <p><b class="pt11"><font color="#0000FF">商品质量仓入库交易</font></b></p>
      <form name="form1" method="post" action="">
        <table width="450" border="0" cellspacing="1" cellpadding="1" align="center" bgcolor="#003399">
          <%
					String[][] ST_ArrayValue_disp=ClientTranslate_Translate.getElementRowColString("servlettrade");
					int k=0;
					for (int j=0;j<ST_ArrayValue_disp.length;j++)
					{
     			%>
          <tr align="center" valign="middle">
            <td bgcolor="#FFFFFF" class="pt9" height="35" width="221">
              <div align="center">商品供应商编号</div>
            </td>
            <td bgcolor="#FFFFFF" class="pt9" width="222">
              <div align="center"><%=ST_ArrayValue_disp[j][0]%>
                <input type="hidden" name="providerid" value=<%=ST_providerid%>>
              </div>
            </td>
          </tr>
          <tr align="center" valign="middle">
            <td bgcolor="#FFFFFF" class="pt9" height="35" width="221">
              <div align="center">商品品类编码</div>
            </td>
            <td bgcolor="#FFFFFF" class="pt9" width="222">
              <div align="center"><%=ST_ArrayValue_disp[j][1]%>
                <input type="hidden" name="model_code" value=<%=ST_model_code%>>
              </div>
            </td>
          </tr>
          <tr align="center" valign="middle">
            <td bgcolor="#FFFFFF" class="pt9" height="35" width="221">
              <div align="center">商品编号</div>
            </td>
            <td bgcolor="#FFFFFF" class="pt9" width="222">
              <div align="center"><%=ST_ArrayValue_disp[j][2]%>
                <input type="hidden" name="serial_no" value=<%=ST_serial_no%>>
              </div>
            </td>
          </tr>
          <tr align="center" valign="middle">
            <td bgcolor="#FFFFFF" class="pt9" height="35" width="221">
              <div align="center">商品入库单价</div>
            </td>
            <td bgcolor="#FFFFFF" class="pt9" width="222">
              <div align="center"><%=ST_ArrayValue_disp[j][3]%>
                <input type="hidden" name="price" value=<%=ST_price%>>
              </div>
            </td>
          </tr>
          <tr align="center" valign="middle">
            <td bgcolor="#FFFFFF" class="pt9" height="35" width="221">
              <div align="center">商品入库备注</div>
            </td>
            <td bgcolor="#FFFFFF" class="pt9" width="222">
              <div align="center"><%=ST_ArrayValue_disp[j][4]%>
                <input type="hidden" name="memo" value=<%=ST_memo%>>
              </div>
            </td>
          </tr>
          <%
					}
					%>
        </table>
        <p>
          <input type="button" name="b_submit" value="确认(F2)" onClick = "CheckAllValid('0803.jsp')"  onfocus= clickbutton(this) >
          <input type="button" name="b_exit" value="退  出(F12)" onClick = "href_exit()" onfocus= clickbutton(this) >
          <br>
          <br>
        </p>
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