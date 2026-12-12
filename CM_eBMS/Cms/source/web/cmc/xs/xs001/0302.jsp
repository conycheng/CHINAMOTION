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

<%@ page contentType="text/html;charset=gb2312"%>

<%@
page import="
        java.io.*,
				java.util.*,
				javax.servlet.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				"
%>

<%
// if (!LoginCheck.isTruely(request,response))  return;
%>

<html>
<head>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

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
	String ST_employeeid;
	String ST_custid;

	ST_employeeid = new String("");					//定义营业员的CM工号
  ST_employeeid = charType.UnicodeToGB((String)request.getParameter("cm_id"));

	ST_custid = new String("");							//定义客户编号
  ST_custid = charType.UnicodeToGB((String)request.getParameter("cust_id"));

	session.removeAttribute("ST_employeeid");
	session.setAttribute("ST_employeeid",ST_employeeid);

	session.removeAttribute("ST_custid");
	session.setAttribute("ST_custid",ST_custid);
%>

<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
									"cust_id"
							  	};

 	String[] ST_StrOutXMLFiledDatas={ //上传的数据的DTD文档格式
									"cust_id"	,					//用户编号
									"cust_name",				//姓名
									"cust_sex",					//性别
									"cust_age",					//年龄
									"cust_tele",				//电话
									"cust_address",			//地址
									"cust_mem_date"			//入会时间
							    };

	String ST_StrServlet			 = new String("cms/Xs_001_0302");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs001_0302.dtd");//上传数据的远程DTD文件名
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
	if (St_ReviewPage.equals("0301.jsp")){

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

		//再添加一条记录到HASH表
		i=0;

		Vector_Tmp1=new Vector();//Vector_Tmp1复位

		String  ST_Temp2=(String)request.getParameter("cust_id");
		if (ST_Temp2==null) ST_Temp2="";
		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],ST_Temp2);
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
			window.location.href="0301.jsp";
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

<script languge="javascript">
function href_back()
	{
		window.location.href="0301.jsp"
	}

function href_next()
	{
		form1.action="0303.jsp";
		form1.submit();
	}
</script>

<body bgcolor="#FFFFFF"  class="bgpicture" topmargin="0" onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="top"></td>
  </tr>
  <tr align="center">
    <td class="pt11blue" valign="middle">
      <p>&nbsp;</p>
      <p align="center">营业点商品会员销售</p>
      <p align="center">会员资料预览</p>
      <form method="post" action="" name="form1">
        <table width="500" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr>
            <td align="center" valign="middle">
              <div align="center">
                <p>&nbsp;</p>
									<table width="320" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399" class="pt9" align="center">
                  <tr bgcolor="#FFFFFF" align="center" valign="middle">
                    <td class="pt9" width="156" height="27">
                      <div align="center"><font face="宋体">营业员CM号：</font></div>
                    </td>
                    <td class="pt9" width="157" height="27">
                      <p align="center"><%=ST_employeeid%></p>
                    </td>
                  </tr>
                  <tr bgcolor="#FFFFFF" align="center" valign="middle">
                    <td class="pt9" width="156" height="26">
                      <div align="center"><font face="宋体">会员 编号：</font></div>
                    </td>
                    <td class="pt9" width="157" height="26">
                      <div align="center"><font face="宋体"><%=ST_custid%></font></div>
                    </td>
                  </tr>
				   				<table width="500" border="0" cellspacing="0" cellpadding="0" class="pt9">
          			<tr>
            			<td align="center" valign="middle">
              				<div align="center">
                				<p>&nbsp;</p>
				 				<p>&nbsp;</p>
							</div>
 						</td>
					</tr>
					</table>
                  <%
  								SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
									SplitDisplay_Tmp1.ClearSession();
									SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

			  					String[][] ST_ArrayValues1=ClientTranslate_Translate.getElementRowColString("servlettrade");

									Vector Vector_temp = new Vector();

									Vector_temp.add("客户会员编号");
									Vector_temp.add("客户姓名");
									Vector_temp.add("客户性别");
									Vector_temp.add("客户年龄");
									Vector_temp.add("客户联系电话");
									Vector_temp.add("客  户  联  系  地  址");
									Vector_temp.add("客户入会时间");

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
									SplitDisplay_Tmp1.setShowCheckButton(false);
									SplitDisplay_Tmp1.setShowButton(-1);
									//以上display的显示做准备
									SplitDisplay_Tmp1.Display();
									%>

                </table>

                <p>&nbsp;</p></div>
              	<p align="center">
                <input type="button" name="b_next" value="下一步(F4)" onClick="CheckAllValid('0303.jsp')" onfocus= clickbutton(this) >
                <input type="button" name="b_back" value="返  回(F10)" onClick="href_back()" onfocus= clickbutton(this) >
                <br>
              </p>
              <div align="center"> </div>
            </td>
          </tr>
        </table>
        <br>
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