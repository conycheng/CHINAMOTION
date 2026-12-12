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
<link rel="stylesheet" href="../../../ebms.css">
</head>

<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../buttonshare.js"></script>
<script language="javascript" src="../../../CheckAll.js"></script>

<%@
page	import="
		java.io.*,
		java.util.*,
		javax.servlet.*,
		javax.servlet.http.*,
		client.cm.ebms.cmc.share.ClientTranslate,
		client.cm.ebms.cmc.share.XmlStrRepl,
		client.cm.ebms.cmc.share.charType,
		cm.ebms.cmc.cmcejb.ejbMobileCode
		"
%>

<%
	String ST_accountid  ="";
	boolean bHadPrint = true;
	String[] ST_StrInXMLFiledDatas={ 						//上传的数据的DTD文档格式
							"query_name",										//查询关键字段
							"query_condi",									//查询逻辑
							"query_value"										//查询关键字段值
							};

 	String[] ST_StrOutXMLFiledDatas_base={			//返回的DTD文档格式
							"accountid",										//交易单编号
          		"accounttime",									//交易时间
          		"accountsite",									//交易地点
          		"accountuser",									//交易人员
          		"accountamount",								//交易金额
							"accountflag",									//交易标志
							"accountmemo"										//交易备注
							};

 	String[] ST_StrOutXMLFiledDatas_payment={		//返回的DTD文档格式
							"MoneyType",										//商品交易付款币种
							"PayType",											//商品交易付款类型
    					"Money"													//商品交易付款金额
          		};

 	String[] ST_StrOutXMLFiledDatas={						//返回的DTD文档格式
							"goods_sn",
							"modelcode_desc",
          		"com_price",
          		"qty",
          		"amount",
          		"sales_plan"
							};
%>

<%
  int i_del;
	String ST_hidden=(String)request.getParameter("Hidden_Check");

  SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
  StringSplit StringSplit_Tmp1=new StringSplit(ST_hidden,"||");

  String[] ST_Selected = StringSplit_Tmp1.toArray();

  for (i_del=0;i_del<ST_Selected.length-1;i_del++)
  {
  	int k=Integer.valueOf(ST_Selected[i_del]).intValue();
  	SplitDisplay_Tmp1.delete(k);
  }

	Hashtable Hashtable_Del=SplitDisplay_Tmp1.getDelHashRst();//得到删除的记录,提交到数据库
	if ((Hashtable_Del.size() <=0) || (Hashtable_Del == null ))
	{
	%>
	<script language="javascript">
		alert("选择查询商品交易为空，请重新查询!");
		window.location.href="0401.jsp";
	</script>
	<%
	return;
	}
	String[][] ST_ArrayValues_choose=InvertFun.HashToArray(Hashtable_Del);
	%>

	<%
	String ST_StrServlet       = new String("Xs_001_0403");		//远程SERVLET名称
	String ST_StrServerDTDName = new String("dtd/in_xs001_0403.dtd");	//上传数据的远程DTD文件名
	String St_ReviewPage;

	Integer IN_Count=new Integer(0);

	int i_ErrorNo=-1,i_count;

	ClientTranslate ClientTranslate_Translate=new ClientTranslate();

  Vector Vector_Tmp1=new Vector();

	Hashtable Hashtable_Tmp1=new Hashtable();

	Vector Vector_XmlDTDElementName=new Vector();

	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();

	String ST_PreviewPageName="0402.jsp";

  charType charType_charType1=new charType();

	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();		//上一个页面名，全部小写

	//添加一条记录到HASH表
	Vector_Tmp1 = new Vector();

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
	Vector_XmlDTDElementName.add("clientsystem");		//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
%>

<%
i_count=0;

if	(ST_PreviewPageName.equals(XiTong_Value.getPageName()))
	{
	Vector_Tmp1 = new Vector();

	String ST_querytype    	= charType.UnicodeToGB((String)("1"));
	XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_querytype);//Vector_Tmp1复位
	Vector_Tmp1.add(XmlDtdAttObj_Temp1);

	String ST_querycondi    = charType.UnicodeToGB((String)"=");
	XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_querycondi);//Vector_Tmp1复位
	Vector_Tmp1.add(XmlDtdAttObj_Temp1);

	ST_accountid    	= charType.UnicodeToGB((String)ST_ArrayValues_choose[0][0]);
	XmlDtdAttObj_Temp1=new    XmlDtdAttObj(ST_StrInXMLFiledDatas[i_count++],ST_accountid);//Vector_Tmp1复位
	Vector_Tmp1.add(XmlDtdAttObj_Temp1);

	IN_Count=new Integer(IN_Count.intValue()+1);
	Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);		//再加到HASH表
	Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

	ejbMobileCode ejbMobileCode_Tmp1 = new ejbMobileCode();
	bHadPrint = ejbMobileCode_Tmp1.qryInvoicePrintState(ST_accountid);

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
		href("0401.jsp");
	</script>
	<%
		return;
	}
	}
	%>

<script language="javascript">
function href_parent()
	{
		window.location.href="0401.jsp"
	}

function href_print()
	{
		form1.action="prn_transaction_re.jsp";
		form1.submit();
	}

function href_printinvo()
	{
		if(this.form1.customer_name.value==""){
			alert("请输入客户名称！");
			return;
		}
		if(this.form1.invoice_no.value==""){
			alert("请输入发票号！");
			return;
		}
		form1.action="prn_transinvo.jsp";
		form1.submit();
	}

</script>

<body bgcolor="#FFFFFF" topmargin="0" >
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
      <td>
      <form name="form1" method="post" action="">
        <p class="pt11blue">&nbsp;</p>
        <p class="pt11blue" align="center"><span class="pt11blue">营业点商品交易查询</span></p>
        <p class="pt11blue" align="center"><span class="pt11blue">商品交易明细查询</span></p>
        <div align="center">
          <table width="520" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
            <%
  					//SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
						SplitDisplay_Tmp1.ClearSession();

						String[][] ST_ArrayValues_base=ClientTranslate_Translate.getElementRowColString("servlettrade_base");
						String[][] ST_ArrayValues_memo=ClientTranslate_Translate.getElementRowColString("servlettrade");
			  		String[][] ST_ArrayValues_payment=ClientTranslate_Translate.getElementRowColString("servlettrade_payment");

						session.removeAttribute("ST_account_base");
						session.setAttribute("ST_account_base",ST_ArrayValues_base);

						session.removeAttribute("ST_account_detail");
						session.setAttribute("ST_account_detail",ST_ArrayValues_memo);

						session.removeAttribute("ST_Payment");
						session.setAttribute("ST_Payment",ST_ArrayValues_payment);

						Vector Vector_temp = new Vector();

						Vector_temp.add("商品编号");
						Vector_temp.add("交 易 单 商 品 名 称");
						Vector_temp.add("交易单价");
						Vector_temp.add("数量");
						Vector_temp.add("交易金额");
						Vector_temp.add("销售计划");

						Vector Vector_LinkFileName = new Vector();						//一定要与Vector_temp的长度一样

						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");													//空时就不需要加入明细
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");

						//以下display的显示做准备
						SplitDisplay_Tmp1.setTableHeader(Vector_temp);
						SplitDisplay_Tmp1.setHashtable(ST_ArrayValues_memo);
						SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
						SplitDisplay_Tmp1.setShowCheckButton(false);
						SplitDisplay_Tmp1.setShowButton(-1);
						//以上display的显示做准备
						SplitDisplay_Tmp1.Display();
						%>
          </table>
        </div>
        <p class="pt11blue" align="center">
          <input type="button" name="b_print" value="收据打印(Alt+P)" onClick="href_print()" onfocus= clickbutton(this) >
          <input type="button" name="b_back" value="返    回(Alt+R)" onClick="href_parent()" onfocus= clickbutton(this) >
        </p>
        
<%
	if (bHadPrint){
%>
        <p class="pt11blue" align="center"> 
         输入客户名称：
          <input type="text" name="customer_name"><br>
        	输入发票号码：
          <input type="text" name="invoice_no"><br>
          <input type="button" name="b_print" value="发票打印(Alt+P)" onClick="href_printinvo()" onFocus= clickbutton(this) >
<%
}
%>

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

<%
	out.println("<input type='hidden' name='accountid' value = '" + ST_ArrayValues_base[0][0] +"'>\r\n");
	out.println("<input type='hidden' name='accountport' value = '" + ST_ArrayValues_base[0][2] +"'>\r\n");
	out.println("<input type='hidden' name='accountuser' value = '" + ST_ArrayValues_base[0][3] +"'>\r\n");
	if (!bHadPrint){ 
%>
<script language="JavaScript">
	//form1.b_print.style.visibility = "hidden";
	//form1.b_print.disabled = true;
	//form1.b_print.readonly = true;
	alert("请注意，此交易已打印过发票！");
</script>
<%
	}
%>
