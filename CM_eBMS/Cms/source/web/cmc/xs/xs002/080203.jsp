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
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<%
 	String[] ST_StrInXMLFiledDatas={ 			//上传的数据的DTD文档格式
											"query_name",			//查询条件
											"query_condi",		//查询逻辑
											"query_value"			//查询内容
											};

 	String[] ST_StrOutXMLFiledDatas={ 		//返回的数据的DTD文档格式
											"result"			 		//备机登记标志
											};

	String ST_StrServlet			 = new String("cms/Xs_002_080203");//远程SERVLET名称
	String ST_StrServerDTDName = new String("cms/dtd/in_xs002_080203.dtd");//上传数据的远程DTD文件名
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
	//以下代码请大家照抄
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写

	if (St_ReviewPage.equals("080202.jsp"))

	{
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

		String[] ST_string_session = (String[])session.getAttribute("cm.ebms.cmc.InfoData");

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],"1");
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],"=");
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

		XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[i++],(String)ST_string_session[0]);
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

		if (i_ErrorNo!=0)
		{
		%>
		<script language="javascript">
			alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
			window.location.href="080201.jsp";
		</script>
		<%
			return;
		}
		String[][] ST_ArrayValue1=ClientTranslate_Translate.getElementRowColString("servlettrade");
		%>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="1" align="center">
  <tr>
    <td align="center" valign="middle">
      <div align="center">
       <form name="form1" method="post" action="">
          <p>&nbsp;</p>
          <p class="pt11blue" align="center">商品销售售后管理</p>
          <p class="pt11blue" align="center">备机管理_备机删除</p>

          <p class="pt11blue" align="center">&nbsp;</p>
          <table width="480" border="0" cellspacing="0" cellpadding="1">
            <tr>
              <td align="center" valign="middle">
                <div align="center">
                <%
								int i_temp;
								String ST_hidden=(String)request.getParameter("Hidden_Check");
  							SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
  							StringSplit StringSplit_Tmp1=new StringSplit(ST_hidden,"||");
  							String[] ST_Selected = StringSplit_Tmp1.toArray();

  							for (i_temp=0;i_temp<ST_Selected.length-1;i_temp++)
  								{
  									int k=Integer.valueOf(ST_Selected[i_temp]).intValue();
  							    SplitDisplay_Tmp1.delete(k);
  							   }

								Hashtable Hashtable_Del=SplitDisplay_Tmp1.getDelHashRst();//得到删除的记录,提交到数据库

								Vector Vector_temp=new Vector();
								Vector_temp.add("备机编号");
								Vector_temp.add("品类名称");
								Vector_temp.add("备用人  ");
								Vector_temp.add("备用日期");
								Vector_temp.add("状态    ");

								Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
								Vector_LinkFileName.add("");//空时就不需要加入明细
								Vector_LinkFileName.add("");
								Vector_LinkFileName.add("");
								Vector_LinkFileName.add("");
								Vector_LinkFileName.add("");

								//以下display的显示做准备
								SplitDisplay_Tmp1.setTableHeader(Vector_temp);
								SplitDisplay_Tmp1.setHashtable(Hashtable_Del);
								SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
								SplitDisplay_Tmp1.setShowButton(-1);
								SplitDisplay_Tmp1.setShowCheckButton(false);
								//以上display的显示做准备
								SplitDisplay_Tmp1.Display();
								SplitDisplay_Tmp1.ClearSession();
								%>

                </div>
              </td>
            </tr>
          </table>
          <p>&nbsp;</p>
          <p>&nbsp;</p>
        </form>
        <p>&nbsp;</p>
        <p>&nbsp;</p>
      </div>
    </td>
  </tr>
</table>

</body>

<%
	}
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>

<script language="javascript">
	  alert("完成删除任务!");
		submitform("080201.jsp");
</script>

</html>