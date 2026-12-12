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
<%@ page contentType="text/html;charset=gb2312" %>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>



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
	String[] ST_StrInXMLFiledDatas_infos={
											"goods_sales_memo"															//商品销售备注
											};

	String[] ST_StrInXMLFiledDatas_goods={
											"goods_id",																			//商品的编号，即输入码（BAR_CODE)
											"goods_qty",				        										//商品的销售数量
                      "goods_sales_price",														//商品的销售单价
                      "goods_sales_plan",	        										//商品的销售计划
                      "goods_sales_amount"														//商品的销售金额
                      };

	String[] ST_StrInXMLFiledDatas_payment={
											"MoneyType",
											"PayType",
                      "Money"
                      };

  String[] ST_StrOutXMLFiledDatas={
  										"accountid",																		//交易单编号
          						"accounttime",																	//交易时间
          						"accountsite",																	//交易地点
          						"accountuser",																	//交易人员
          						"accountamount",																//交易金额
											"accountflag",																	//交易标志
											"accountmemo",																		//交易备注
											"goods_sales_result"	        									//商品的销售结果
  										};

  Hashtable Hashtable_disp = new Hashtable();													//营业员输入商品信息
	Hashtable_disp = (Hashtable)session.getAttribute("Hashtable_save_disp");

  String ST_StrServlet			 = new String("cms/Xs_001_0104");							//远程SERVLET名称,功能为查询商品的品类描述，商品序列号以及商品的销售单价
	String ST_StrServerDTDName = new String("cms/dtd/in_xs001_0104.dtd");		//定义JSP上传数据的远程IN_DTD文件名
	String ST_ReviewPage;																								//定义上一级页面的名称，以便错误返回

	Integer IN_Count=new Integer(0);																		//定义？

	int i_ErrorNo=-1,i_count;																						//定义？

	ClientTranslate ClientTranslate_Translate=new ClientTranslate();

  Vector Vector_Tmp1=new Vector();
  Vector Vector_Tmp2=new Vector();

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

	String[][] ST_ArrayValue_disp = (String[][])session.getAttribute("ST_ArrayValue_disp");

	//String ST_employeeid			 = new String("employeeid")	;						//定义营业员CM号

	//ST_employeeid = (String)session.getAttribute("ST_employeeid");

	if (ST_ReviewPage.equals(XiTong_Value.getPageName()))
	{

		Vector_Tmp1 = new Vector();

		//XmlDtdAttObj_Temp1  =new XmlDtdAttObj(ST_StrInXMLFiledDatas_infos[0],ST_employeeid);		//Vector_Tmp1复位
		//Vector_Tmp1.add(XmlDtdAttObj_Temp1);

		String  ST_sales_temp =charType.UnicodeToGB((String)request.getParameter("tran_memo"));
		XmlDtdAttObj_Temp1  =new XmlDtdAttObj(ST_StrInXMLFiledDatas_infos[0],ST_sales_temp);//Vector_Tmp1复位
		Vector_Tmp1.add(XmlDtdAttObj_Temp1);

		IN_Count=new Integer(IN_Count.intValue()+1);
		Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
		Vector_XmlDTDElementName.add("clientinfos");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

		for	(int kk=0;kk<ST_ArrayValue_disp.length;kk++)

				{
					Vector_Tmp1 = new Vector();

					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas_goods[0],ST_ArrayValue_disp[kk][0]);//Vector_Tmp1复位
					Vector_Tmp1.add(XmlDtdAttObj_Temp1);

					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas_goods[1],ST_ArrayValue_disp[kk][2]);//Vector_Tmp1复位
					Vector_Tmp1.add(XmlDtdAttObj_Temp1);

					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas_goods[2],ST_ArrayValue_disp[kk][3]);//Vector_Tmp1复位
					Vector_Tmp1.add(XmlDtdAttObj_Temp1);

					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas_goods[3],ST_ArrayValue_disp[kk][5]);//Vector_Tmp1复位
					Vector_Tmp1.add(XmlDtdAttObj_Temp1);

					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas_goods[4],ST_ArrayValue_disp[kk][6]);//Vector_Tmp1复位
					Vector_Tmp1.add(XmlDtdAttObj_Temp1);

					IN_Count=new Integer(IN_Count.intValue()+1);
					Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
					Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
				}

		for (int kk=0;kk<4;kk++)
				{
					Vector_Tmp1 = new Vector();

					String  ST_currency =charType.UnicodeToGB((String)request.getParameter("currency"));			//交易币种

					String  ST_pay_type =charType.UnicodeToGB((String)request.getParameter("pay_type"+(kk+1)));

					String  ST_pay_fee =charType.UnicodeToGB((String)request.getParameter("pay_fee"+(kk+1)));


					if (ST_pay_fee != null)
						{
							XmlDtdAttObj_Temp1  =new XmlDtdAttObj(ST_StrInXMLFiledDatas_payment[0],ST_currency);		//Vector_Tmp1复位
							Vector_Tmp1.add(XmlDtdAttObj_Temp1);

							XmlDtdAttObj_Temp1  =new XmlDtdAttObj(ST_StrInXMLFiledDatas_payment[1],ST_pay_type);		//Vector_Tmp1复位
							Vector_Tmp1.add(XmlDtdAttObj_Temp1);

							XmlDtdAttObj_Temp1  =new XmlDtdAttObj(ST_StrInXMLFiledDatas_payment[2],ST_pay_fee);		//Vector_Tmp1复位
							Vector_Tmp1.add(XmlDtdAttObj_Temp1);

							IN_Count= new Integer(IN_Count.intValue()+1);
							Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表

							Vector_XmlDTDElementName.add("clientpayment");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
						}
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

	}
	%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<script langugage="javascript">
	function href_back()
	{
		<%
		//session.removeAttribute("Hashtable_save_disp");						//清除自己定义的SESSION
		//session.removeAttribute("ST_ArrayValue_disp");
		//session.removeAttribute("ST_employeeid");
		%>
		window.location.href="0101.jsp"
	}

	function href_print()
	{
		form1.action="prn_transaction.jsp";
		form1.submit();
	}
	function href_print_inv(){
		form1.action="0105.jsp";
		form1.submit();
	}
</script>

<body topmargin="0"  class="bgpicture" leftmargin="0" background="/cms/image/iframe_bg.jpg" bgcolor="#FFFFFF" marginwidth="0" marginheight="0" onload=foc()>
<script language="JavaScript">
	if (document.all)	document.body.onmousedown=new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
      <td>
      <form name="form1" method="post" action="">
        <p class="pt11blue">&nbsp;</p>
        <p class="pt11blue"><span class="pt11blue">普通营业点商品销售</span></p>
        <p class="pt11blue"><span class="pt11blue"><b>客户</b>交易收据打印</span></p>
        <table width="520" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">

					<%
  					SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
						SplitDisplay_Tmp1.ClearSession();
						SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

			  		String[][] ST_ArrayValues1=ClientTranslate_Translate.getElementRowColString("servlettrade");

						Vector Vector_temp = new Vector();

						Vector_temp.add("交易单编号");
						Vector_temp.add("交易时间");
						Vector_temp.add("交易地点");
						Vector_temp.add("交易员");
						Vector_temp.add("交易金额");
						Vector_temp.add("标志");
						Vector_temp.add("交易备注");

						Vector Vector_LinkFileName = new Vector();						//一定要与Vector_temp的长度一样

						Vector_LinkFileName.add("");													//空时就不需要加入明细
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");

						//以下display的显示做准备
						SplitDisplay_Tmp1.setTableHeader(Vector_temp);
						SplitDisplay_Tmp1.setHashtable(ST_ArrayValues1);
						SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
						//SplitDisplay_Tmp1.setShowCheckButton(false);
						SplitDisplay_Tmp1.setShowButton(-1);
						//以上display的显示做准备
						SplitDisplay_Tmp1.Display();
						%>

        </table>
        <p class="pt11blue">
          <input type="button" name="b_print" value="打印收据(Alt+P)"  onClick="href_print()" onfocus= clickbutton(this) >
          
          <input type="button" name="b_back" value="返回(Alt+R)" onclick="href_back()" onfocus= clickbutton(this) >
        </p>
        <p class="pt11blue" align="center"> 
         输入客户名称：
          <input type="text" name="customer_name"><br>
          <!--<input type="hidden" name="customer_name" value = "">-->
        	输入发票号码：
          <input type="text" name="invoice_no"><br>
          <input type="button" name="b_print" value="打印发票"  onClick="href_print_inv()" onfocus= clickbutton(this) >
         </p>
				<%
				out.println("<input type='hidden' name='accountid' value = '" + ST_ArrayValues1[0][0] +"'>\r\n");
				int i_Counts = 1 ;
				String ST_Currency = (String)request.getParameter("currency");
				if (ST_Currency.toLowerCase().equals("r"))  ST_Currency = "人民币";
				if (ST_Currency.toLowerCase().equals("h"))  ST_Currency = "港币";
				ST_Currency = charType.UnicodeToGB(ST_Currency);
				out.println("<input type='hidden' name='currency' value = '" + ST_Currency +"'>\r\n");
				for (int i_hidden=0;i_hidden<4;i_hidden++){
					String ST_Values = charType.UnicodeToGB((String)request.getParameter("pay_fee"+(i_hidden+1)));
					if (ST_Values == null) continue;
					if (ST_Values.trim().equals("")) continue;
					if (Float.valueOf(ST_Values).floatValue()<=0.000000000001) continue;
					String ST_Type = (String)request.getParameter("pay_type"+(i_hidden+1));
					if (ST_Type.toLowerCase().equals("c"))  ST_Type = "现金";
					if (ST_Type.toLowerCase().equals("q"))  ST_Type = "支票";
					ST_Type = charType.UnicodeToGB(ST_Type);
					out.println("<input type='hidden' name='pay_type"+i_Counts +"' value='"+ ST_Type +"'>\r\n");
					out.println("<input type='hidden' name='pay_fee"+ i_Counts +"' value='"+ ST_Values +"'>\r\n");
					i_Counts++;
					}
				%>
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