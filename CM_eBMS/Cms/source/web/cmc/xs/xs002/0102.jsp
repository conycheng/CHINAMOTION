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

<%@ page language="java" contentType="text/html;charset=gb2312" %>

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
	Hashtable Hashtable_disp = new Hashtable();
	Hashtable_disp = (Hashtable)session.getAttribute("Hashtable_save_disp");

	if (Hashtable_disp == null )
	{
	%>
	<script language="javascript">
		alert("输入的商品为空，请重新输入!");
		window.location.href="0101.jsp";
	</script>
	<%
	return;
	}

	String[][] ST_input_temp = new String[Hashtable_disp.size()][2];

	for (int kk=0;kk<Hashtable_disp.size();kk++)
		{
		Vector Vector_Tmp1=new Vector();
		Vector_Tmp1=(Vector)Hashtable_disp.get(new Integer(kk));
		ST_input_temp[kk][0]=(String)Vector_Tmp1.elementAt(0);
		ST_input_temp[kk][1]=(String)Vector_Tmp1.elementAt(1);
		}
%>

<%
	String[] ST_StrInXMLFiledDatas_1={ //上传的数据的DTD文档格式
							"TradeCode"
							};

	String[] ST_StrInXMLFiledDatas_2={ //上传的数据的DTD文档格式
							"InBarCode",
							};

 	String[] ST_StrOutXMLFiledDatas_1={ //上传的数据的DTD文档格式
        			"id",
        			"trantime",
        			"port",
        			"user",
        			"amount"
			  			};

	String[] ST_StrOutXMLFiledDatas_2={ //上传的数据的DTD文档格式
        			"modelcode_desc",
        			"com_price",
        			"qty",
        			"amount",
        			"sales_plan"
			  			};

	String ST_StrServlet			 = new String("cms/Xs_002_0102");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_0102.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1,i_count,i_count_2;
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
	String ST_PreviewPageName="0101.jsp";
  charType charType_charType1=new charType();
%>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);

	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();

	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写

	Vector_Tmp1 = new Vector();

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDNameLab(),XiTong_Value.getDTDNameValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDPasswdLab(),XiTong_Value.getDTDPasswdValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDSystemIdLab(),XiTong_Value.getDTDSystemIdValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	XmlDtdAttObj_Temp1=new XmlDtdAttObj(XiTong_Value.getDTDStoreIdLab(),XiTong_Value.getDTDStoreIdValue());
	Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

	Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
	Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数
%>

<%
	i_count=0;

	if	(ST_PreviewPageName.equals(St_ReviewPage))
			{
				Vector_Tmp1 = new Vector();
				String ST_SN     	= (String)session.getAttribute("query_sn");

				XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas_1[i_count++],ST_SN);//Vector_Tmp1复位
				Vector_Tmp1.add(XmlDtdAttObj_Temp1);

				IN_Count=new Integer(IN_Count.intValue()+1);
				Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
				Vector_XmlDTDElementName.add("clienttrade");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

				for (int kk=0;kk<Hashtable_disp.size();kk++)
				{
					Vector Vector_Temp_get = new Vector();

					Vector_Tmp1 = new Vector();

					Vector_Temp_get=(Vector)Hashtable_disp.get(new Integer(kk));

					String ST_Goods_id	= charType.UnicodeToGB((String)Vector_Temp_get.elementAt(0));
					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas_2[0],ST_Goods_id);//Vector_Tmp1复位

					Vector_Tmp1.add(XmlDtdAttObj_Temp1);
				}

				IN_Count= new Integer(IN_Count.intValue()+1);
				Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//再加到HASH表
				Vector_XmlDTDElementName.add("clienttrade2");			//再加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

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
					window.location.href="0101.jsp";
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

<html>
<head>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<script language="javascript">
function href_parent()
{
	window.location.href="0101.jsp"
}

</script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload=foc()>
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<%
	String[][] ST_Values=ClientTranslate_Translate.getElementRowColString("servlettrade");
	String[][] ST_Values2=ClientTranslate_Translate.getElementRowColString("servlettrade2");
%>

<%
for (int kk=0;kk<Hashtable_disp.size();kk++)
				{
					Vector Vector_Temp_get = new Vector();

					Vector_Temp_get=(Vector)Hashtable_disp.get(new Integer(kk));

					String ST_Goods_qty	= charType.UnicodeToGB((String)Vector_Temp_get.elementAt(1));

					System.out.print("ST_Goods_qty is "+ ST_Goods_qty);

					System.out.print("ST_Values2[kk][2] "+ ST_Values2[kk][2]);

					if (!(ST_Goods_qty.equals(ST_Values2[kk][2])))

							{

								%>
								<script language="javascript">
									alert("您输入的第<%=(kk+1)%>"+"个商品数量错误，请重新输入！");
									window.location.href="0101.jsp";
								</script>
								<%
								return;
							}
				}

%>

<p>&nbsp;</p>
<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
    <td>
      <p class="pt11blue" align="center">商品退货处理</p>
      <p align="center"><b class="pt11blue">客户交易</b><b class="pt11blue">单号: <font color="#FF0000"><%=session.getAttribute("query_sn")%></font></b><br>
      </p>
      <form name="form1" method="post" action="">
        <div align="center"><b class="pt11blue">客户交易总表</b> <br>
          <table width="480" border="0" cellspacing="1" cellpadding="1" align="center" bgcolor="#003399">
            <%
  					SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
						SplitDisplay_Tmp1.ClearSession();
						SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

			  		String[][] ST_ArrayValues1=ClientTranslate_Translate.getElementRowColString("servlettrade");
						session.setAttribute("account_id",ST_ArrayValues1[0][0]);

						Vector Vector_temp = new Vector();

						Vector_temp.add("交易单编号");
						Vector_temp.add("交易时间");
						Vector_temp.add("交易地点");
						Vector_temp.add("交易员");
						Vector_temp.add("交易金额");

						Vector Vector_LinkFileName = new Vector();						//一定要与Vector_temp的长度一样

						Vector_LinkFileName.add("");													//空时就不需要加入明细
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
            <p align="center"><font face="宋体" class="pt11blue">客户交易单明细</font></p>
            <%

						String[][] ST_ArrayValues2=ClientTranslate_Translate.getElementRowColString("servlettrade2");

						Vector Vector_temp_2 = new Vector();

						Vector_temp_2.add("交易单商品名称");
						Vector_temp_2.add("交易单价");
						Vector_temp_2.add("数量");
						Vector_temp_2.add("交易金额");
						Vector_temp_2.add("销售计划");

						Vector Vector_LinkFileName_2 = new Vector();						//一定要与Vector_temp的长度一样

						Vector_LinkFileName_2.add("");													//空时就不需要加入明细
						Vector_LinkFileName_2.add("");
						Vector_LinkFileName_2.add("");
						Vector_LinkFileName_2.add("");
						Vector_LinkFileName_2.add("");

						//以下display的显示做准备
						SplitDisplay_Tmp1.setTableHeader(Vector_temp_2);
						SplitDisplay_Tmp1.setHashtable(ST_ArrayValues2);
						SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName_2);//设置你的可能要执行超连接到的子页面
						SplitDisplay_Tmp1.setShowButton(-1);
						SplitDisplay_Tmp1.setShowCheckButton(false);
						//以上display的显示做准备
						SplitDisplay_Tmp1.Display();

						%>
          </table>
        </div>
        <p align="center">&nbsp;</p>
        <div align="center">
          <table width="400" border="0" cellspacing="1" cellpadding="1" class="pt9" bgcolor="#003399">
            <tr bgcolor="#FFFFFF" align="center" valign="middle">
              <td width="89">
                <div align="center">退款总金额：</div>
              </td>
              <td width="304">
                <div align="center">
                  <input type="text" name="allpay" onfocus=next(this)>
                </div>
              </td>
            </tr>
            <tr bgcolor="#FFFFFF" align="center" valign="middle">
              <td width="89">
                <div align="center">退货原因：</div>
              </td>
              <td width="304">
                <div align="center">
                  <textarea name="query_why" cols="40" rows="3" onfocus=next(this) CM_EBMS_CMC_Title="交易金额"  CM_EBMS_CMC_CHECK="notnull" ></textarea>
                </div>
              </td>
            </tr>
          </table>
        </div>
        <p align="center">
          <input type="button" name="b_submit" value="提交(F2)" onClick="CheckAllValid('0103.jsp')" onfocus= clickbutton(this) >
          <input type="button" name="b_exit" value="退出(F12)" onClick=href("0100.jsp") onfocus= clickbutton(this)  >
        </p>
        <p> <br>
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