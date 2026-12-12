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
			javax.servlet.*,
			javax.servlet.http.*,
			client.cm.ebms.cmc.share.ClientTranslate,
			client.cm.ebms.cmc.share.XmlStrRepl,
			client.cm.ebms.cmc.share.charType
			"
%>

<%
	Hashtable Hashtable_disp = new Hashtable();
	Hashtable_disp = (Hashtable)session.getAttribute("Hashtable_save_disp");
	String[][] ST_disp_temp = new String[Hashtable_disp.size()][5];
%>

</head>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>

<script languge="javascript">
function href_exit()
{
	////history.back();
	window.location.href="index.jsp"
}

function href_print()
{
	alert('成功打印!')
}
</script>

<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
					"goods_model_code",
					"goods_set_price",
					"goods_high_price",
					"goods_low_price",
					"goods_set_site"
				  };

 	String[] ST_StrOutXMLFiledDatas={ //上传的数据的DTD文档格式
					"result"
					};

	String ST_StrServlet	   = new String("Xs_004_01012");//远程SERVLET名称
	String ST_StrServerDTDName = new String("dtd/in_xs004_01012.dtd");//上传数据的远程DTD文件名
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
	if (St_ReviewPage.equals("01011.jsp"))
	{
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

		//再添加一条记录到HASH表
		i=0;
		Vector Vector_Temp1=new Vector();
		for (int j=0;j<Hashtable_disp.size();j++)
			{
				Vector Vector_Tmp2=new Vector();
				Vector_Temp1=(Vector)Hashtable_disp.get(new Integer(j));
				for (int k=0;k<Vector_Temp1.size();k++)
					{
						String  ST_Temp_2=(String)Vector_Temp1.elementAt(k);
						if (ST_Temp_2==null) ST_Temp_2="";
						else ST_Temp_2=charType.UnicodeToGB(ST_Temp_2);
						XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[k],ST_Temp_2);
						Vector_Tmp2.add((Object)XmlDtdAttObj_Temp1);
					}
				IN_Count=new Integer(IN_Count.intValue()+1);
				Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp2);	//再加到HASH表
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

		if (i_ErrorNo!=0)
		{
%>
	<script language="javascript">
		alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
		window.location.href="index.jsp";
	</script>
<%
		return;
		}
		String[][] ST_ArrayValue1=ClientTranslate_Translate.getElementRowColString("servlettrade");

		i=0;
	}
%>


<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center" height="450">
  <tr align="center">
    <td class="pt11blue" valign="top">询价登记表--<font face="宋体">增加</font><br>
      <form method="post" action="" name="form1">
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr align="center">
            <td>&nbsp; </td>
          </tr>
        </table>
        <table width="520" border="0" cellspacing="0" cellpadding="0" bgcolor="#003399" align="center">
          <tr>
            <td>
              <table width="520" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr bgcolor="#FFFFFF" align="center">
                  <td width="112" height="30" class="pt9">品 类 码</td>
                  <td width="73" class="pt9">实际价格 </td>
                  <td width="73" class="pt9">最高价位</td>
                  <td width="78" class="pt9">最低价位</td>
                  <td width="168" class="pt9">登记地点</td>
                </tr>
                 <%
								for (int ii=0;ii<Hashtable_disp.size();ii++)
								{
     							Vector Vector_Tmp2=new Vector();
     							Vector_Tmp2=(Vector)Hashtable_disp.get(new Integer(ii));
     							ST_disp_temp[ii][0]=(String)Vector_Tmp2.elementAt(0);
     							ST_disp_temp[ii][1]=(String)Vector_Tmp2.elementAt(1);
     							ST_disp_temp[ii][2]=(String)Vector_Tmp2.elementAt(2);
     							ST_disp_temp[ii][3]=(String)Vector_Tmp2.elementAt(3);
     							ST_disp_temp[ii][4]=(String)Vector_Tmp2.elementAt(4);
     							%>
          				<tr bgcolor="#FFFFFF" align="center">
          				  <td width="112" class="pt9" height="25"><%=ST_disp_temp[ii][0]%></td>
          				  <td width="73" class="pt9" height="25"><%=ST_disp_temp[ii][1]%></td>
          				  <td width="73" class="pt9" height="25"><%=ST_disp_temp[ii][2]%></td>
          				  <td width="78" class="pt9" height="25"><%=ST_disp_temp[ii][3]%></td>
          				  <td width="168" class="pt9" height="25"><%=ST_disp_temp[ii][4]%></td>
          				</tr>
          				 <%
									}
									%>
               </table>
            </td>
          </tr>
        </table>
        <p>
          <input type="button" name="b_print" value="打印(Alt+F5)" onClick="href_print()" >
          <input type="button" name="b_exit" value="退出(F12)" onClick="href_exit()" >
        </p>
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
