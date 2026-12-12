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

<%@ page contentType="text/html;charset=gb2312" import ="client.cm.ebms.cmc.share.*"%>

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
 if (!LoginCheck.isTruely(request,response))  return;
%>

	<%
	Hashtable Hashtable_disp = new Hashtable();

	Hashtable_disp = (Hashtable)session.getAttribute("Hashtable_save_disp");

	if (Hashtable_disp == null )
	{
	%>
	<script language="javascript">
		alert("商品交易查询条件为空，请重新输入!");
		window.location.href="0901.jsp";
	</script>
	<%
	return;
	}

	if (Hashtable_disp.size() <=0 )
	{
	%>
	<script language="javascript">
		alert("商品交易查询条件为空，请重新输入!");
		window.location.href="0901.jsp";
	</script>
	<%
	return;
	}

	String[][] ST_input_temp = new String[Hashtable_disp.size()][3];
	
	for (int kk=0;kk<Hashtable_disp.size();kk++)
		{
			Vector Vector_Tmp1=new Vector();

			Vector_Tmp1=(Vector)Hashtable_disp.get(new Integer(kk));

			ST_input_temp[kk][0]=(String)Vector_Tmp1.elementAt(0);
			ST_input_temp[kk][1]=(String)Vector_Tmp1.elementAt(1);
			ST_input_temp[kk][2]=(String)Vector_Tmp1.elementAt(2);
		}
	%>

	<%
	String[]	ST_StrInXMLFiledDatas=
						{
							"query_name",											//查询关键字段
							"query_condi",										//查询逻辑
							"query_value"	
						};

 	String[]	ST_StrOutXMLFiledDatas_base=
 						{
							"accountid",											//交易单编号
          		"accounttime",										//交易时间
          		"accountsite",										//交易地点
          		"accountuser",										//交易人员
          		"accountamount",									//交易金额
							"accountflag",										//交易标志
							"accountmemo",										//交易备注
							"goods_sn",												//商品编号
							"modelcode_desc",									//商品品类描述
          		"com_price",											//商品销售单价
          		"qty",														//商品销售数量
          		"sales_plan"											//商品销售计划
						};

 	String ST_StrServlet			 = new String("cms/Xs_001_0901");						//远程SERVLET名称,功能为查询商品的品类描述，商品序列号以及商品的销售单价

	String ST_StrServerDTDName = new String("cms/dtd/in_xs001_0901.dtd");	//定义JSP上传数据的远程IN_DTD文件名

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

	Vector_Tmp1 = new Vector();
	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
	Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

	i_count=0;

	if (ST_ReviewPage.equals(XiTong_Value.getPageName()))
	{
		for (int kk=0;kk<Hashtable_disp.size();kk++)
				{
					Vector_Tmp1 = new Vector();
					
					String ST_temp_condi = new String();
					
					if (ST_input_temp[kk][0].equals("销售单单号"))
					{
						ST_temp_condi = "1";
					}else if (ST_input_temp[kk][0].equals("店面编号"))
					{
						ST_temp_condi = "2";
					}else if (ST_input_temp[kk][0].equals("交易时间"))
					{
						ST_temp_condi = "3";
					}else if (ST_input_temp[kk][0].equals("销售操作员"))
					{
						ST_temp_condi = "4";
					}else if (ST_input_temp[kk][0].equals("商品销售计划"))
					{
						ST_temp_condi = "5";
					}
					
										
					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_temp_condi);//Vector_Tmp1复位
					Vector_Tmp1.add(XmlDtdAttObj_Temp1);

					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_input_temp[kk][1]);//Vector_Tmp1复位
					Vector_Tmp1.add(XmlDtdAttObj_Temp1);

					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[2],ST_input_temp[kk][2]);//Vector_Tmp1复位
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
		window.location.href="0901.jsp";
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

<script language="javascript">
function href_exit()
{
	window.location.href = "0901.jsp"
}
</script>

<html>
<head>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body bgcolor="#FFFFFF"  class="bgpicture" topmargin="0" onload="foc()">
<script language="JavaScript">
	if (document.all)
	document.body.onmousedown=new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="100%" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
    <td>
      <p align="center">&nbsp;</p>
      <p align="center"><b class="pt11"><font color="#0000FF">商品销售复合查询</font></b></p>
      <p align="center"><b class="pt11"><font color="#0000FF">查询结果</font></b></p>
      <form name="form1" method="post" action="">
        <p align="center">&nbsp;</p>
        <div align="center">
          <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center" bgcolor="#003399">
            <tr align="center" valign="middle"> 
              <%
  					SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
						SplitDisplay_Tmp1.ClearSession();
						SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

			  		String[][] ST_ArrayValues1=ClientTranslate_Translate.getElementRowColString("servlettrade");
						
						float f_amount_temp=0;
						int f_amount_qty=0;
						int f_goods_qty=0;
						
						for (int j=0;j<ST_ArrayValues1.length;j++)
						{
							f_amount_temp += 	(((new Float(ST_ArrayValues1[j][9])).floatValue())*(Math.abs((new Float(ST_ArrayValues1[j][10])).floatValue())));
							System.out.println("=========================" + f_amount_temp);
						
							f_goods_qty += (new Integer(ST_ArrayValues1[j][10])).intValue();
						
						}
						
						f_amount_qty = ST_ArrayValues1.length;
						
						Vector Vector_temp = new Vector();

						Vector_temp.add("交易单编号");
						Vector_temp.add("交易时间");
						Vector_temp.add("交易地点");
						Vector_temp.add("交易员");
						Vector_temp.add("交易金额");
						Vector_temp.add("标志");
						Vector_temp.add("交易备注");
						Vector_temp.add("商品编号");
						Vector_temp.add("商品名称");
						Vector_temp.add("商品单价");
						Vector_temp.add("商品数量");
						Vector_temp.add("销售计划");
						
						Vector Vector_LinkFileName = new Vector();						//一定要与Vector_temp的长度一样

						Vector_LinkFileName.add("");													//空时就不需要加入明细
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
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
						SplitDisplay_Tmp1.setShowCheckButton(false);
						SplitDisplay_Tmp1.setShowButton(-1);
						//以上display的显示做准备
						SplitDisplay_Tmp1.Display();
						%>
            </tr>
          </table>
        </div>
        <p align="center"><b class="pt11"><font color="#0000FF">交易总金额为：<%=((f_amount_temp==0)?"":""+f_amount_temp+"")%></font></b> 
        <p align="center"><b class="pt11"><font color="#0000FF">交易单细目数量为：<%=((f_amount_qty==0)?"":""+f_amount_qty+"")%></font></b> 
        <p align="center"><b class="pt11"><font color="#0000FF">商品交易数量为：<%=((f_goods_qty==0)?"":""+f_goods_qty+"")%></font></b> 
        </p>
        <p align="center"> <span class="pt9"> 
          <input type="button" name="b_print" value="打印(Alt+P)" class="pt11" onclick=print() onfocus= clickbutton(this) >
          <input type="button" name="b_exit" value="退  出(F12)" onClick="href_exit()" onfocus= clickbutton(this) >
          </span></p>
        <p align="center">&nbsp;</p>
      </form>
    </td>
  </tr>
</table>
</body>
</html>

<%
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>