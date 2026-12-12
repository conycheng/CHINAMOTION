<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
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
 if (!LoginCheck.isTruely(request,response))  return;
%>
<%
 	String[] ST_StrInXMLFiledDatas={ //上传的数据的DTD文档格式
											"model_code"		   //商品编号
									    };

 	String[] ST_StrOutXMLFiledDatas={ //回传的数据的DTD文档格式
											"model_code"		   ,//商品编号
											"model_name"		    //商品名称
									    };
	String ST_StrServlet			 = new String("cms/Cg_002_020173");//远程SERVLET名称
	tring ST_StrServerDTDName = new String("cms/dtd/in_cg002_020173.dtd");//上传数据的远程DTD文件名
	String St_ReviewPage,ST_Temp2;
	Integer IN_Count=new Integer(0);
	int i_ErrorNo=-1,i,j;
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
	if (St_ReviewPage.equals("020172.jsp")){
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
		//以上代码请大家照抄
	
		//再添加一条记录到HASH表
		Vector_Tmp1=new Vector();//Vector_Tmp1复位
		i=0;

		ST_Temp2=(String)request.getParameter("Hidden_Check");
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
		if (i_ErrorNo!=0){
%>
	<script language="javascript">
		alert("<%=ClientTranslate_Translate.getErrorMsg()%>");
		window.location.href=St_ReviewPage;
	</script>
<%
    return;
	}
	else{
	String[][] ST_ArrayValues=ClientTranslate_Translate.getElementRowColString("servlettrade");
%>
<html>
<head>
<title>商品打包</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">
<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center"> 
    <td><b><font color="#0000FF">品类选择</font></b><br>
      <form method="post" action="020173.jsp" name="form1">
        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr> 
            <td class="pt9">&nbsp;</td>
          </tr>
        </table>

        <br>
        <br>
        <table width="520" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt9">品类</td>
            <td class="pt9" align="center">商品描述</td>
          </tr>
          	<%
          		for(i=0;i<ST_ArrayValues.length;i++){
          			j=0;
          	%>          
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9"><%=ST_ArrayValues[i][j++]%></td>
            <td class="pt9" align="center"><%=ST_ArrayValues[i][j++]%></td>
          </tr>
          	<%
          			}
          	%>	
          </table>
        <br>

        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr align="center"> 
          <td> 
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt11" onClick=submitform("020171.jsp")>
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="重置(Alt+F3)" class="pt11" onClick=submitform("020172.jsp")>
            </td>
        </tr>
        </table>
<!--
        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr> 
            <td align="center" height="40">
              <input type="button" onfocus=clickbutton(this) name="b_previous" value="上页(F4)" class="pt11"  onClick="href4()">
              <input type="button" onfocus=clickbutton(this) name="b_next" value="下页(F6)" class="pt11" onClick="href6()">
            </td>
          </tr>
        </table>
-->       
      <input type='hidden' name='Hidden_Value' value='<%=(String)request.getParameter("Hidden_Check")%>'>
      </form>
    </td>
  </tr>
</table>
</body>
</html>
<%
		}
		SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
		SystemOprate_Tmp1.ResetSystemParameter();
	}
%>
