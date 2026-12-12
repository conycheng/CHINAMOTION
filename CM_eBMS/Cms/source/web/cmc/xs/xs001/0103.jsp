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
<%@ page contentType="text/html; charset=gb2312" %>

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
	//no cache cotroll  inc page
    response.setHeader("Pragma", "No-cache");
    response.setHeader("Cache-Control", "no-cache");
    response.setDateHeader("Expires", 0);
 %>

<html>
<head>

<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>


<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

<%
	//String[] ST_StrInXMLFiledDatas_infos={
	//										"sales_employeeid"
	//										};

	String[] ST_StrInXMLFiledDatas_goods={
											"goods_id",													//商品的编号，即输入码（BAR_CODE)
											"goods_qty",				        				//商品的销售数量
                      "goods_sales_price",								//商品的销售单价
                      "goods_sales_plan"	        				//商品的销售计划
                      };

  String[] ST_StrOutXMLFiledDatas={
  										"goods_id",
											"goods_model_desc",									//商品品类描述
											"goods_qty",
											"goods_input_price",								//商品录入价格
											"goods_sales_price",								//商品的销售单价
                      "goods_sales_plan",	        				//商品的销售计划
  										"goods_sales_amount"								//商品的销售金额
  										};

	Hashtable Hashtable_disp = new Hashtable();

	Hashtable_disp = (Hashtable)session.getAttribute("Hashtable_save_disp");

	String[][] ST_input_temp = new String[Hashtable_disp.size()][2];
	String[][] ST_ArrayValue_disp = new String[Hashtable_disp.size()][6];

		for (int kk=0;kk<Hashtable_disp.size();kk++)
			{
			Vector Vector_Tmp1=new Vector();
			Vector_Tmp1=(Vector)Hashtable_disp.get(new Integer(kk));
			ST_input_temp[kk][0]=(String)Vector_Tmp1.elementAt(0);
			ST_input_temp[kk][1]=(String)Vector_Tmp1.elementAt(1);
			}

  String ST_sales_price			 = new String("1.00");
  String ST_sales_plan			 = new String("A");

  String ST_StrServlet			 = new String("cms/Xs_001_0103");						//远程SERVLET名称,功能为查询商品的品类描述，商品序列号以及商品的销售单价
	String ST_StrServerDTDName = new String("cms/dtd/in_xs001_0103.dtd");	//定义JSP上传数据的远程IN_DTD文件名
	String ST_ReviewPage;																							//定义上一级页面的名称，以便错误返回

	Integer IN_Count=new Integer(0);																	//定义？
	int i_ErrorNo=-1,i_count;																					//定义？

	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
  charType charType_charType1=new charType();
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	ST_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写

	//添加一条记录到HASH表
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
						window.location.href="0101.jsp";
						</script>
					<%
						return;
					}

	if ((XiTong_Value.getDTDStoreIdValue() == null)||(XiTong_Value.getDTDStoreIdValue().equals("")))
	{
	%>
	<script language="javascript">
		alert("用户店面编号为空，请重新登录!!!");
		window.location.href="0101.jsp";
		</script>
	<%
		return;
	}

	if (XiTong_Value.getDTDStoreIdValue().equals("0"))
	{
	%>
	<script language="javascript">
		alert("用户店面编号为0不允许，请重新登录!!!");
		window.location.href="0101.jsp";
		</script>
	<%
		return;
	}


	Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
	Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

	i_count=0;

	for	(int kk=0;kk<Hashtable_disp.size();kk++)
			{
				String st_price_temp = new String();
				st_price_temp =  "sale_price" + kk;
				ST_sales_price = charType.UnicodeToGB((String)request.getParameter(st_price_temp));

				String st_plan_temp = new String();
				st_plan_temp =  "sale_plan" + kk;
				ST_sales_plan = charType.UnicodeToGB((String)request.getParameter(st_plan_temp));
			}

if (ST_ReviewPage.equals(XiTong_Value.getPageName()))
	{
		Vector_Tmp1 = new Vector();

		//String ST_sales_employeeid			 = new String("employeeid")	;						//定义营业员CM号
		//ST_sales_employeeid = (String)session.getAttribute("ST_employeeid");

		//XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas_infos[0],ST_sales_employeeid);//Vector_Tmp1复位
		//Vector_Tmp1.add(XmlDtdAttObj_Temp1);

		//IN_Count=new Integer(IN_Count.intValue()+1);
		//Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
		//Vector_XmlDTDElementName.add("clientinfos");			//

		for (int kk=0;kk<Hashtable_disp.size();kk++)
				{
					Vector_Tmp1 = new Vector();

					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas_goods[0],ST_input_temp[kk][0]);//Vector_Tmp1复位
					Vector_Tmp1.add(XmlDtdAttObj_Temp1);

					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas_goods[1],ST_input_temp[kk][1]);//Vector_Tmp1复位
					Vector_Tmp1.add(XmlDtdAttObj_Temp1);

					String st_price_temp = new String();
					st_price_temp =  "sale_price" + kk;
					ST_sales_price = (String)request.getParameter(st_price_temp);
					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas_goods[2],ST_sales_price);//Vector_Tmp1复位
					Vector_Tmp1.add(XmlDtdAttObj_Temp1);

					String st_plan_temp = new String();
					st_plan_temp =  "sale_plan" + kk;
					ST_sales_plan = (String)request.getParameter(st_plan_temp);
					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas_goods[3],ST_sales_plan);//Vector_Tmp1复位
					Vector_Tmp1.add(XmlDtdAttObj_Temp1);

					IN_Count=new Integer(IN_Count.intValue()+1);
					Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
					Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
				}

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
					window.location.href="0102.jsp";
				</script>
				<%
				return;
				}
					ST_ArrayValue_disp=ClientTranslate_Translate.getElementRowColString("servlettrade");
					session.removeAttribute("ST_ArrayValue_disp");
					session.setAttribute("ST_ArrayValue_disp",ST_ArrayValue_disp);
				}
				%>

<script langugage="javascript">

	function href_exit()
	{
		window.location.href="0101.jsp"
	}

</script>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<body topmargin="0" leftmargin="0"  class="bgpicture" background="/cms/image/iframe_bg.jpg" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload=foc()>
<script language="JavaScript">
	if (document.all)
		document.body.onmousedown=new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
      <td>
      <form name="form1" method="post" action="0103.jsp">
        <p class="pt11blue" align="center">&nbsp;</p>
        <p class="pt11blue" align="center">普通营业点商品销售</p>
        <p class="pt11blue" align="center"><b class="pt11"><font color="#0000FF">客户付款清单</font></b></p>
        <div align="center">
          <table width="480" border="0" cellspacing="1" cellpadding="1" align="center" class="pt9" bgcolor="#003399">
            <tr>
              <td bgcolor="#FFFFFF" class="pt9" width="92" align="center" height="35">商品编码</td>
              <td bgcolor="#FFFFFF" class="pt9" width="189" align="center" height="35">商品品类描述</td>
              <td bgcolor="#FFFFFF" class="pt9" width="40" align="center" height="35">数量</td>
              <td bgcolor="#FFFFFF" class="pt9" width="51" align="center">销售价格</td>
              <td bgcolor="#FFFFFF" width="51" align="center" class="pt9">销售计划</td>
              <td bgcolor="#FFFFFF" width="48" align="center" class="pt9">交易金额</td>
            </tr>
            <%

					float f_TempValue1=0;
					for (int i=0;i<ST_ArrayValue_disp.length;i++)
					{

     			%>
            <tr align="center">
              <td bgcolor="#FFFFFF" class="pt9" height="35" width="92"><%=ST_ArrayValue_disp[i][0]%></td>
              <td bgcolor="#FFFFFF" class="pt9" height="35" width="189"><%=ST_ArrayValue_disp[i][1]%>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" height="35" width="40"><%=ST_ArrayValue_disp[i][2]%>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" width="51"><%=ST_ArrayValue_disp[i][4]%></td>
              <td bgcolor="#FFFFFF" class="pt9" width="51"><%=ST_ArrayValue_disp[i][5]%></td>
              <td bgcolor="#FFFFFF" width="48"><%=ST_ArrayValue_disp[i][6]%> </td>
              <%
					if ((ST_ArrayValue_disp[i][6] == null) ||  (ST_ArrayValue_disp[i][6].equals ("")))
					{
						ST_ArrayValue_disp[i][6] = "0.00";
					}
					Float FL_TempValue1=new Float(ST_ArrayValue_disp[i][6]);
	  			f_TempValue1+=FL_TempValue1.floatValue();
					System.out.println(" f_TempValue1 is " + f_TempValue1);
					}
					%>
          </table>
          <table width="480" border="0" cellspacing="0" cellpadding="0" height="8">
            <tr>
              <td bgcolor="#FFFFFF" class="pt9" align="center" height="25" colspan="2" valign="middle">
                <div align="center"><span class="pt11blue">交易备注：</span>
                  <textarea name="tran_memo" cols="30" onFocus="next(this)"></textarea>
                </div>
                </td>
            </tr>
            <tr>
              <td bgcolor="#FFFFFF" class="pt9" align="center" height="25" width="248" valign="middle">
                <div align="center">币种：
                  <select name="currency" onFocus="next(this)">
                    <option value="R" selected>人民币</option>
                    <option value="H">港 币</option>
                  </select>
                </div>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" align="center" width="237" valign="middle">
                <div align="center">合计：<%=f_TempValue1%> </div>
              </td>
            </tr>
          </table>
          <table width="375" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
            <tr bgcolor="#FFFFFF" align="center">
              <td class="pt11" width="187" height="28">付款方式</td>
              <td class="pt11" width="181" height="28" valign="middle">金额</td>
            </tr>
            <tr bgcolor="#FFFFFF" align="center">
              <td class="pt9" height="30" width="187">
                <select name="pay_type1" onFocus="next(this)">
                  <option value="C" selected>现 金</option>
                  <option value="Q">支 票</option>
                </select>
              </td>
              <td class="pt9" width="181">
                <input type="text" name="pay_fee1" size="16" class="pt9" onFocus="next(this)" onBlur="checkMe1()" value=<%=f_TempValue1%> CM_EBMS_CMC_Title="交易金额"  CM_EBMS_CMC_CHECK="floatcannull">
              </td>
            </tr>
            <tr bgcolor="#FFFFFF" align="center">
              <td class="pt9" height="30" width="187">
                <select name="pay_type2" onFocus="next(this)">
                  <option value="C" selected>现 金</option>
                  <option value="Q">支 票</option>
                </select>
              </td>
              <td class="pt9" width="181">
                <input type="text" name="pay_fee2" size="16" onFocus="next(this)" class="pt9" onBlur="checkMe2()" value="0.00" CM_EBMS_CMC_Title="交易金额"  CM_EBMS_CMC_CHECK="floatcannull">
              </td>
            </tr>
            <tr bgcolor="#FFFFFF" align="center">
              <td class="pt9" height="30" width="187">
                <select name="pay_type3" onFocus="next(this)">
                  <option value="C" selected>现 金</option>
                  <option value="Q">支 票</option>
                </select>
              </td>
              <td class="pt9" width="181">
                <input type="text" name="pay_fee3" size="16" onFocus="next(this)" class="pt9" onBlur="checkMe3()" value="0.00" CM_EBMS_CMC_Title="交易金额"  CM_EBMS_CMC_CHECK="floatcannull">
              </td>
            </tr>
            <tr bgcolor="#FFFFFF" align="center">
              <td class="pt9" height="30" width="187">
                <select name="pay_type4" onFocus="next(this)">
                  <option value="C" selected>现 金</option>
                  <option value="Q">支 票</option>
                </select>
              </td>
              <td class="pt9" width="181">
                <input type="text" name="pay_fee4" size="16" onFocus="next(this)" class="pt9" onBlur="checkMe4()" value="0.00" CM_EBMS_CMC_Title="交易金额"  CM_EBMS_CMC_CHECK="floatcannull">
              </td>
            </tr>
          </table>
        </div>
        <p align="center">
          <input type="button" name="b_submit" value="提  交(F2)"  onClick="href_submit()" onfocus= clickbutton(this)  >
          <input type="button" name="b_back" value="返  回(Alt+R)" onclick="href_exit()" onfocus= clickbutton(this) >
        </p>
      </form>
    </td>
    </tr>
  </table>

  <%
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
	%>

<script langugage="javascript">
function checkMe1()
{
var value_all 	= <%=f_TempValue1%>;
var value_temp	= 0

var value1 	= parseFloat(document.form1.pay_fee1.value)

value_temp	=	value_all - value1

	if	( value_temp < 0 )
			{
				alert("输入的金额太大!请重新输入!");
				document.form1.pay_fee1.value = "0.00"
				document.form1.pay_fee1.focus()
			}
	else
	{
	if	( value_temp > 0 )
			{
				document.form1.pay_fee2.value = value_all - value1
				document.form1.pay_type2.focus()
			}
			else
			{
				document.form1.b_submit.focus()
			}
	}
}

function checkMe2()
{
var value_all 	= <%=f_TempValue1%>;
var value_temp	= 0

var value1 	= parseFloat(document.form1.pay_fee1.value)
var value2 	= parseFloat(document.form1.pay_fee2.value)

value_temp	=	value_all - value1 - value2

	if	( value_temp < 0 )
			{
				alert("输入的金额太大!请重新输入!");
				document.form1.pay_fee2.value = "0.00"
				document.form1.pay_fee2.focus()
			}
	else
	{
	if	( value_temp > 0 )
			{
				document.form1.pay_fee3.value = value_all - value1 - value2
				document.form1.pay_type3.focus()
			}
			else
			{
				document.form1.b_submit.focus()
			}
	}
}

function checkMe3()
{
var value_all 	= <%=f_TempValue1%>;
var value_temp	= 0

var value1 	= parseFloat(document.form1.pay_fee1.value)
var value2 	= parseFloat(document.form1.pay_fee2.value)
var value3 	= parseFloat(document.form1.pay_fee3.value)

value_temp	=	value_all - value1 - value2 - value3

	if	( value_temp < 0 )
			{
				alert("输入的金额太大!请重新输入!");
				document.form1.pay_fee3.value = "0.00"
				document.form1.pay_fee3.focus()
			}
	else
	{
	if	( value_temp > 0 )
			{
				document.form1.pay_fee4.value = value_all - value1 - value2 - value3
				document.form1.pay_type4.focus()
			}
			else
			{
				document.form1.b_submit.focus()
			}
	}
}

function checkMe4()
{
var value_all 	= <%=f_TempValue1%>;
var value_temp	= 0

var value1 	= parseFloat(document.form1.pay_fee1.value)
var value2 	= parseFloat(document.form1.pay_fee2.value)
var value3 	= parseFloat(document.form1.pay_fee3.value)
var value4 	= parseFloat(document.form1.pay_fee4.value)

document.form1.pay_fee4.value = value_all - value1 - value2 - value3

document.form1.b_submit.focus()

}

function href_submit()
	{
		var value_all 	= <%=f_TempValue1%>;

		var value_temp	= 0

		var value1 	= parseFloat(document.form1.pay_fee1.value)

		var value2 	= parseFloat(document.form1.pay_fee2.value)

		var value3 	= parseFloat(document.form1.pay_fee3.value)

		var value4 	= parseFloat(document.form1.pay_fee4.value)

		var value_temp = value1 + value2 + value3 + value4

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
				CheckAllValid('0104.jsp')

		}

	}

</script>

</body></html>

<%
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>