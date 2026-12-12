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
</head>

<%
	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
																	"exchid",
          												"incode",
          												"outcode",
          												"site_id"
																	};

 	String[] ST_StrOutXMLFiledDatas_1={ //上传的数据的DTD文档格式
        												 "exchid",
        												 "exchtime",
        												 "exchport",
        												 "exchuser",
        												 "exchamount",
        												 "outproductname"
			  													};

	String[] ST_StrOutXMLFiledDatas_2={ //上传的数据的DTD文档格式
        												 "modelcode_desc",
        												 "com_price",
        												 "qty",
        												 "amount",
        												 "sales_plan"
			  													};

	String ST_StrServlet			 = new String("cms/Xs_002_0202");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_0202.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;

	String ST_OUT = new String ();

	Integer IN_Count=new Integer(0);

	int i_ErrorNo=-1,i_count;

	ClientTranslate ClientTranslate_Translate=new ClientTranslate();

  Vector Vector_Tmp1=new Vector();

	Hashtable Hashtable_Tmp1=new Hashtable();

	Vector Vector_XmlDTDElementName=new Vector();

	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();

	String ST_PreviewPageName="0201.jsp";

  charType charType_charType1=new charType();

%>

<%

	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);

	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();

	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写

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
%>

<%
	i_count=0;
	if	(ST_PreviewPageName.equals(XiTong_Value.getPageName()))
	{
			Vector_Tmp1 = new Vector();

			String ST_ID     	= charType.UnicodeToGB(request.getParameter("exchid"));
			XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_ID);//Vector_Tmp1复位
			Vector_Tmp1.add(XmlDtdAttObj_Temp1);

			String ST_IN     	= charType.UnicodeToGB(request.getParameter("incode"));
			XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_IN);//Vector_Tmp1复位
			Vector_Tmp1.add(XmlDtdAttObj_Temp1);

  		ST_OUT   	= charType.UnicodeToGB(request.getParameter("outcode"));
			XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_OUT);//Vector_Tmp1复位
			Vector_Tmp1.add(XmlDtdAttObj_Temp1);

			String ST_SITE		= new String("001");
			XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_SITE);//Vector_Tmp1复位
			Vector_Tmp1.add(XmlDtdAttObj_Temp1);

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

			if (i_ErrorNo!=0)
			{
			%>
				<script language="javascript">
					alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
					window.location.href="0201.jsp";
				</script>
			<%
			return;
			}
			else
		 {
				SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
				SystemOprate_Tmp1.ResetSystemParameter();
			}
		}
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script languge="javascript">
function href_parent()
{
	window.location.href="0201.jsp"
}

function href_next()
{
	document.form1.action="0203.jsp";
	document.form1.submit();
}
</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<%

	String[][] ST_Values=ClientTranslate_Translate.getElementRowColString("servlettrade");
	String[][] ST_Values2=ClientTranslate_Translate.getElementRowColString("servlettrade2");

%>

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt9" valign="top" align="center">
      <p align="center"><font face="宋体" class="pt11blue">营业点商品交易</font></p>
      <p align="center"><font face="宋体" class="pt11blue">换货处理</font></p>
      <form name="form1" method="post" action="">
        <div align="center">
          <table width="101%" border="0" cellspacing="0" cellpadding="0" height="20" align="center">
            <tr>
              <td align="center">
                <p class="pt11blue" align="center">客户交易总表以及相关细目</p>
                <div align="center">
                  <table width="480" border="0" cellspacing="1" cellpadding="1" class="pt9" bgcolor="#003399">
                    <tr align="center" bgcolor="#FFFFFF" valign="middle">
                      <td width="25%" height="30" class="pt9">
                        <div align="center">交易单号</div>
                      </td>
                      <td width="17%" height="30" class="pt9">
                        <div align="center">交易时间</div>
                      </td>
                      <td width="27%" class="pt9">
                        <div align="center">交易地点</div>
                      </td>
                      <td width="16%" class="pt9">
                        <div align="center">交易员</div>
                      </td>
                      <td width="15%" class="pt9">
                        <div align="center">交易总金额</div>
                      </td>
                    </tr>
                    <tr align="center" bgcolor="#FFFFFF" valign="middle">
                      <td width="25%" class="pt9"> <%=ST_Values[0][0]%>
                        <div align="center"></div>
                      </td>
                      <td width="17%" class="pt9"> <%=ST_Values[0][1]%>
                        <div align="center"></div>
                      </td>
                      <td width="27%" height="31" class="pt9"> <%=ST_Values[0][2]%>
                        <div align="center"></div>
                      </td>
                      <td width="16%" height="31" class="pt9"> <%=ST_Values[0][3]%>
                        <div align="center"></div>
                      </td>
                      <td width="15%" height="31" class="pt9"> <%=ST_Values[0][4]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                  </table>
                </div>
                <div align="center">
                  <table width="480" border="0" cellspacing="1" cellpadding="1" class="pt9" bgcolor="#003399">
                    <tr align="center" bgcolor="#FFFFFF" valign="middle">
                      <td height="30" width="42%" class="pt9">
                        <div align="center">商品名称</div>
                      </td>
                      <td height="30" width="13%" class="pt9">
                        <div align="center">交易单价</div>
                      </td>
                      <td height="30" width="13%" class="pt9">
                        <div align="center">交易数量</div>
                      </td>
                      <td height="30" width="17%" class="pt9">
                        <div align="center">实际金额</div>
                      </td>
                      <td height="30" width="15%" class="pt9">
                        <div align="center">销售计划</div>
                      </td>
                    </tr>
                    <%
                 int x;
                for (x=0;x<ST_Values2.length;x++)
                {
				         %>
                    <tr align="center" bgcolor="#FFFFFF" valign="middle">
                      <td class="pt9" width="42%" height="23"><%=ST_Values2[x][0]%>
                        <div align="center"></div>
                      </td>
                      <td class="pt9" width="13%" height="23"><%=ST_Values2[x][1]%>
                        <div align="center"></div>
                      </td>
                      <td class="pt9" width="13%"><%=ST_Values2[x][2]%>
                        <div align="center"></div>
                      </td>
                      <td class="pt9" width="17%" height="23"><%=ST_Values2[x][3]%>
                        <div align="center"></div>
                      </td>
                      <td class="pt9" width="15%" bgcolor="#FFFFFF" height="23"><%=ST_Values2[x][4]%>
                        <div align="center"></div>
                      </td>
                    </tr>
                    <%
                }
                %>
                  </table>
                </div>
                <p class="pt11blue" align="center">客户换出商品信息以及细目</p>
                <div align="center">
                  <table width="500" border="0" cellspacing="0" cellpadding="0" bgcolor="#FFFFFF">
                    <tr>
                      <td>
                        <table width="480" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
                          <tr align="center" bgcolor="#FFFFFF" valign="middle">
                            <td width="130" class="pt9" height="22">
                              <div align="center">商品编号</div>
                            </td>
                            <td class="pt9" height="22" width="130">
                              <div align="center">商品名称</div>
                            </td>
                            <td width="130" class="pt9" height="22">
                              <div align="center">补交金额</div>
                            </td>
                          </tr>
                          <tr align="center" bgcolor="#FFFFFF" valign="middle">
                            <td class="pt9">
                              <div align="center"><%=ST_OUT%></div>
                            </td>
                            <td class="pt9">
                              <div align="center"><%=ST_Values[0][5]%> </div>
                            </td>
                            <td class="pt9">
                              <div align="center">
                                <input type="text" name="elsemoney" size="15"  onFocus="next(this)" value="0.00" >
                              </div>
                            </td>
                          </tr>
                          <tr align="center" bgcolor="#FFFFFF" valign="middle">
                            <td height="30" class="pt9">
                              <div align="center">换货原因：</div>
                            </td>
                            <td colspan="2" height="30" class="pt9">
                              <div align="center">
                                <textarea name="why" cols="50" onFocus="next(this)" ></textarea>
                              </div>
                            </td>
                          </tr>
                        </table>
                      </td>
                    </tr>
                  </table>
                </div>
                <p align="center" class="pt9">交易币种
                  <select name="select" onFocus="next(this)" >
                    <option value="R" selected>人民币</option>
                    <option value="H">港 币</option>
                  </select>
                </p>
                <div align="center">
                  <table width="276" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399" class="pt9">
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td height="29" class="pt9">
                        <div align="center">付款方式</div>
                      </td>
                      <td height="29" class="pt9">
                        <div align="center">金额</div>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td class="pt9">
                        <p align="center">
                          <select name="select1" onFocus="next(this)" class="pt9" >
                            <option value="C" selected>现 金 </option>
                            <option value="Q">支 票</option>
                          </select>
                        </p>
                      </td>
                      <td class="pt9">
                        <p align="center">
                          <input type="text" name="pay_fee1" size="8"  onFocus="next(this)" class="pt9" onBlur="checkMe1()" >
                        </p>
                      </td>
                    </tr>
                    <tr bgcolor="#FFFFFF" align="center" valign="middle">
                      <td class="pt9">
                        <p align="center">
                          <select name="select2" onFocus="next(this)" class="pt9">
                            <option value="C" selected>现 金 </option>
                            <option value="Q">支 票</option>
                          </select>
                        </p>
                      </td>
                      <td class="pt9">
                        <p align="center">
                          <input type="text" name="pay_fee2" size="8" onFocus="next(this)" class="pt9" onBlur="checkMe2()">
                        </p>
                      </td>
                    </tr>
                  </table>
                </div>
                <p class="pt9" align="center">
                  <input type="button" name="b_submit" value="提交(F2)" onClick="href_submit()" onfocus= clickbutton(this) >
                  <input type="button" name="b_reset" value="取消(Alt+F3)" onClick="resetform()" onfocus= clickbutton(this) >
                  <input type="button" name="b_back" value="返回(F10)" onClick="href_parent()" onfocus= clickbutton(this) >
                  <input type="hidden" name="exchid" size="15" value=<%=request.getParameter("exchid")%>>
                  <input type="hidden" name="incode" size="15" value=<%=request.getParameter("incode")%>>
                  <input type="hidden" name="outcode" size="15" value=<%=request.getParameter("outcode")%>>
                </p>
                <p class="pt11blue" align="center">&nbsp; </p>
              </td>
            </tr>
          </table>
        </div>
      </form>
      <p align="center">&nbsp;</p>
    </td>
  </tr>
</table>
</body>
</html>

<script langugage="javascript">
function checkMe1()
{
var value_all 	= parseFloat(document.form1.elsemoney.value)
var value_temp	= 0
var value1 	= parseFloat(document.form1.pay_fee1.value)
value_temp	=	value_all - value1

	if	( value_temp != 0 )
			{
				document.form1.pay_fee2.value = value_all - value1
				document.form1.select2.focus()
			}
			else
			{
				if (value1 != value_all)
				{
					alert("输入的金额不符合!请重新输入!");
					document.form1.pay_fee1.value = "0.00"
					document.form1.pay_fee1.focus()
				}
				else
				{
					document.form1.b_submit.focus()
				}
			}
}

function checkMe2()
{
	var value_all 	= parseFloat(document.form1.elsemoney.value)
	var value1 	= parseFloat(document.form1.pay_fee1.value)
	document.form1.pay_fee2.value = value_all - value1
	document.form1.b_submit.focus()
}

function href_submit()
	{
		var value_all 	= parseFloat(document.form1.elsemoney.value)
		var value_temp	= 0
		var value1 	= parseFloat(document.form1.pay_fee1.value)
		var value2 	= parseFloat(document.form1.pay_fee2.value)
		var value_temp = value1 + value2

		if	( (value_all - value_temp) != 0 )
			{
				alert("输入的金额非法!请重新输入!");
				document.form1.pay_fee1.value = value_all
				document.form1.pay_fee1.focus()
				return false
			}
		else
			{
				this.form1.b_submit.disabled = true;
				CheckAllValid('0203.jsp')
			}
	}

</script>

<%
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>