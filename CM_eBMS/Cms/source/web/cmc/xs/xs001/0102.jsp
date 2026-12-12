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
			java.util.*,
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
		alert("输入的商品为空，请重新输入!");
		window.location.href="0101.jsp";
	</script>
	<%
	return;
	}

	if (Hashtable_disp.size() <=0 )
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
	String[] ST_StrInXMLFiledDatas={
				"goods_id",																							//商品的编号，即商品的输入码（BAR_CODE)
				"goods_qty"																							//商品销售数量
				};

 	String[] ST_StrOutXMLFiledDatas={
        "goods_id",
        "goods_qty",
        "goods_model_desc",                                    //商品的品类描述
        "goods_com_price"                                      //商品的销售单价
        };

  String ST_StrServlet			 = new String("cms/Xs_001_0102");						//远程SERVLET名称,功能为查询商品的品类描述，商品序列号以及商品的销售单价
	String ST_StrServerDTDName = new String("cms/dtd/in_xs001_0102.dtd");	//定义JSP上传数据的远程IN_DTD文件名
	String ST_ReviewPage;																							//定义上一级页面的名称，以便错误返回

	//String ST_employeeid			 = new String("employeeid")	;						//定义营业员CM号

	//ST_employeeid = (String)session.getAttribute("ST_employeeid");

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

	if (ST_ReviewPage.equals(XiTong_Value.getPageName()))
	{
		for (int kk=0;kk<Hashtable_disp.size();kk++)
				{
					Vector_Tmp1 = new Vector();

					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_input_temp[kk][0]);//Vector_Tmp1复位
					Vector_Tmp1.add(XmlDtdAttObj_Temp1);

					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_input_temp[kk][1]);//Vector_Tmp1复位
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
		window.location.href="0101.jsp";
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
function href_forward()
{
	form1.action="0101.jsp";
	form1.submit();
}
function href_exit()
{
	window.location.href = "0101.jsp"
}
</script>

<html>
<head>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<body bgcolor="#FFFFFF"  class="bgpicture"  topmargin="0" onload="foc()" background="/cms/image/iframe_bg.jpg">
<script language="JavaScript">
	if (document.all)
	document.body.onmousedown=new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
    <td>
      <p align="center">&nbsp;</p>
      <p align="center"><b class="pt11"><font color="#0000FF">普通营业点商品销售</font></b></p>
      <p align="center"><b class="pt11"><font color="#0000FF">销售清单</font></b></p>
      <form name="form1" method="post" action="0103.jsp">
      <div align="center">
		  <p>&nbsp;</p>
        </div>
        <div align="center">
<table width="480" border="0" cellspacing="1" cellpadding="1" align="center" bgcolor="#003399">
            <tr align="center" valign="middle">
              <td bgcolor="#FFFFFF" class="pt9" height="34" width="19">
                <div align="center">编号</div>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" width="77" height="34">
                <div align="center">商品编码</div>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" width="155" height="34">
                <div align="center">商品品类描述</div>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" width="31" height="34">
                <div align="center">数量</div>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" width="51" height="34">
                <div align="center">参考价格</div>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" width="66" height="34">
                <div align="center">销售价格</div>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" width="59" height="34">
                <div align="center">销售计划</div>
              </td>
            </tr>
            <%
					String[][] ST_ArrayValue_disp=ClientTranslate_Translate.getElementRowColString("servlettrade");
					int k=0;
					for (int i=0;i<Hashtable_disp.size();i++)
					{
     			%>
            <tr align="center" valign="middle">
              <td bgcolor="#FFFFFF" class="pt9" height="32" width="19"><%=(i+1)%>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" width="77" height="32"><%=ST_ArrayValue_disp[i][0]%>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" width="155" height="32"> <%=ST_ArrayValue_disp[i][2]%>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" width="31" height="32"><%=ST_input_temp[i][1]%>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" width="51" height="32"> <%=ST_ArrayValue_disp[i][3]%>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" width="66" height="32">
                <div align="center">
                  <input type="text" name="sale_price<%=(i)%>" size="8" maxlength="8" onFocus="next(this)" >
                </div>
              </td>
              <td bgcolor="#FFFFFF" class="pt9" width="59" height="32">
                <div align="center">
                  <input type="text" name="sale_plan<%=(i)%>" size="20" maxlength="20" onFocus="next(this)" value="0" CM_EBMS_CMC_Title="商品销售计划"  CM_EBMS_CMC_Check="notnull">
                </div>
              </td>
            </tr>
            <%
					}
					%>
          </table>
        </div>
        <p align="center"><br>
          <span class="pt9">
          <input type="button" name="b_submit" value="付  款(F2)" onclick="CheckAllValid('0103.jsp')" onfocus= clickbutton(this) >
          <input type="button" name="b_previous" value="上一步(F6)" onClick="href_forward()" onfocus= clickbutton(this) >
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