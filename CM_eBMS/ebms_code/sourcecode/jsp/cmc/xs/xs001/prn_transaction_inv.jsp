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

<%
	//no cache cotroll  inc page
    response.setHeader("Pragma", "No-cache");
    response.setHeader("Cache-Control", "no-cache");
    response.setDateHeader("Expires", 0);
%>

<%@ page contentType="text/html;charset=gb2312" %>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="../../../ebms.css">
</head>

<%@
page import="
        java.io.*,
				javax.servlet.*,
				java.util.*,
				javax.servlet.http.*,
				client.cm.ebms.cmc.share.*
				cm.ebms.cmc.cmctransobj.ctQryMobileCode,
				cm.ebms.cmc.cmcejb.ejbMobileCode
				"
%>

<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

<script language="javascript" src="../../../quickey.js"></script>
<script language="javascript" src="../../../enter.js"></script>
<script language="javascript" src="../../../buttonshare.js"></script>
<script language="javascript" src="../../../CheckAll.js"></script>

<script langugage="javascript">
	function href_back()
	{
		window.location.href="0101.jsp"
	}
</script>

<%
	String[]	ST_StrInXMLFiledDatas={
						"Invoice_no",		             			//发票号
						"Retail_tran_no"			            //商品交易编号
						};

 	String[]	ST_StrOutXMLFiledDatas={
        		"Result"													//发票处理结果
        		};

  String ST_StrServlet			 = new String("Xs_001_INVOICE");						//远程SERVLET名称,功能为查询商品的品类描述，商品序列号以及商品的销售单价
	String ST_StrServerDTDName = new String("dtd/in_xs001_INVOICE.dtd");	//定义JSP上传数据的远程IN_DTD文件名
	String ST_ReviewPage;																									//定义上一级页面的名称，以便错误返回

	String[][] ST_account_base 		= (String [][])session.getAttribute("ST_account_base");
	String[][] ST_account_detail 	= (String [][])session.getAttribute("ST_account_detail");
	String[][] ST_Payment 				= (String [][])session.getAttribute("ST_Payment");
  
 	String ST_accountid 	=  (String)ST_account_base[0][0];
	//System.out.println("-------------------ST_accountid is -----------------------" + ST_accountid);
  
	String ST_accountport =  (String)ST_account_base[0][2];
	//System.out.println("-------------------ST_accountport is -----------------------" + ST_accountport);
  
	String ST_accountuser =  (String)ST_account_base[0][3];
	//System.out.println("-------------------ST_accountuser is -----------------------" + ST_accountuser);
	
	
	String ST_accountflag=  (String)ST_account_base[0][5];
	//System.out.println("-------------------ST_accountflag is -----------------------" + ST_accountflag);
	
	
	//客户名称
	String  customer_name= (String)request.getParameter("customer_name");
	if(customer_name==null)customer_name = "";
	customer_name = charType.UnicodeToGB(customer_name);
	
	
	
	
	//String ST_employeeid			 = new String("employeeid")	;							//定义营业员CM号

	//ST_employeeid = (String)session.getAttribute("ST_employeeid");

	Integer IN_Count=new Integer(0);																			//定义？
	int i_ErrorNo=-1,i_count;																							//定义？
	ClientTranslate ClientTranslate_Translate=new ClientTranslate();
  Vector Vector_Tmp1=new Vector();
	Hashtable Hashtable_Tmp1=new Hashtable();
	Vector Vector_XmlDTDElementName=new Vector();
	XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();
  charType charType_charType1=new charType();
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	
	 	String ST_SysDate = new String("");                                         
		SLWFDate SLWFDate_tmp1 = new SLWFDate();                                    
		ST_SysDate = SLWFDate_tmp1.getStrSysDate();                                 
		//XmlDtdAttObj XmlDtdAttObj_Temp1=new XmlDtdAttObj();                       
		//charType charType_charType1=new charType();                               
		                                                                             
		//SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);         
		                                                                             
		//XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();                 
		String ST_tran_site = XiTong_Value.getDTDStoreIdValue();                    

	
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
						window.location.href="0401.jsp";
						</script>
					<%
						return;
					}

					if ((XiTong_Value.getDTDStoreIdValue() == null)||(XiTong_Value.getDTDStoreIdValue().equals("")))
					{
					%>
					<script language="javascript">
						alert("用户店面编号为空，请重新登录!!!");
						window.location.href="0401.jsp";
						</script>
					<%
						return;
					}

					if (XiTong_Value.getDTDStoreIdValue().equals("0"))
					{
					%>
					<script language="javascript">
						alert("用户店面编号为0不允许，请重新登录!!!");
						window.location.href="0401.jsp";
						</script>
					<%
						return;
					}

	Hashtable_Tmp1.put(IN_Count,(Object)Vector_Tmp1);	//加到HASH表
	Vector_XmlDTDElementName.add("clientsystem");			//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

	i_count=0;

	if (ST_ReviewPage.equals(XiTong_Value.getPageName()))
	{
					Vector_Tmp1 = new Vector();

					String  ST_Temp2=charType.UnicodeToGB((String)request.getParameter("invoice_no"));
					if (ST_Temp2==null) ST_Temp2="";
					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[0],ST_Temp2);
					Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);

					ST_Temp2=charType.UnicodeToGB((String)ST_accountid);
					if (ST_Temp2==null) ST_Temp2="";
					XmlDtdAttObj_Temp1=new XmlDtdAttObj(ST_StrInXMLFiledDatas[1],ST_Temp2);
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
		window.location.href="0401.jsp";
	</script>
<%
						return;
					}
		
				}
%>

<body bgcolor="#FFFFFF" text="#000000">
<form name="form1" method="post" action="">
  <!--"CONVERTED_APPLET"-->
  <!-- CONVERTER VERSION 1.3 -->
  <div align="center"></div>
  <p>&nbsp;</p><table width="120" border="0" cellspacing="0" cellpadding="0" align="center">
    <tr>
      <td align="center" valign="middle">
        <div align="center">
          <p class="pt11blue">&nbsp;</p>
          <p class="pt11blue" align="center">普通营业点商品销售</p>
          <p class="pt11blue" align="center">客户销售发票打印</p>
          <p class="pt11blue" align="center">&nbsp;</p>
        </div>
        <p align="center"><OBJECT classid="clsid:8AD9C840-044E-11D1-B3E9-00805F499D93"
				WIDTH = "120" HEIGHT = "28"  codebase="http://java.sun.com/products/plugin/1.3/jinstall-13-win32.cab#Version=1,3,0,1" align="middle">
            <PARAM NAME = CODE VALUE = "inv_sz.class" >

            <%SystemOprate SystemOprate_Tmp2=new SystemOprate(request,session);%>
						<PARAM NAME = archive VALUE = "<%=SystemOprate_Tmp2.getXiTongValue().getHttpClient()%>print/print.jar" >

            <PARAM NAME="type" VALUE="application/x-java-applet;jpi-version=1.3.0_01">
            <PARAM NAME="scriptable" VALUE="false">
						<%
							//以下2002-7-22章桂华MODIFY
							ejbMobileCode ejbMobileCode_Tmp1 = new ejbMobileCode();
							ctQryMobileCode ctQryMobileCode_Tmp1=ejbMobileCode_Tmp1.qryMobileCode(
														charType.UnicodeToGB((String)ST_accountid));
							//以上2002-7-22章桂华MODIFY

						  
						  String[][] ST_Main = new String[ST_account_detail.length][7];
							
						  for (int kk=0;kk<ST_account_detail.length;kk++)
							{
								ST_Main[kk][0] = ST_account_detail[kk][1];		//商品名称
								ST_Main[kk][1] = "1";  												//商品销售数量
								ST_Main[kk][2] = "个";												//商品销售单位
								ST_Main[kk][3] = ST_account_detail[kk][3];		//商品销售数量
								ST_Main[kk][4] = ST_account_detail[kk][2];		//商品销售单价
								ST_Main[kk][5] = ST_account_detail[kk][4];		//商品销售金额
								
								/*
								//旧的查询机身码结果，但现在不用2002-7-22
								String goods_sn = ST_account_detail[kk][0];
								//System.out.println("hhhhhhhhhhhhhkkkkkkkkkk" + goods_sn);
								if(goods_sn == null||goods_sn.equals("")){
									
									 goods_sn = "";
								}			
								if(goods_sn.length()==15 && !goods_sn.startsWith("C") && !goods_sn.startsWith("Z"))
								{
										if(ST_accountflag.equals("换货")){
											if(Float.parseFloat(ST_Main[kk][4])<0){
												goods_sn = "换入机身码(旧):" + goods_sn ;
											}else {
												goods_sn = "换出机身码(新):" + goods_sn ;
											}	
											
										}else {
											goods_sn = "机身码:" + goods_sn ;
										}
								}else{
									goods_sn = "";
								}
								ST_Main[kk][6] = goods_sn ;		//商品机身码
								*/
								
								//以下2002-7-22章桂华MODIFY
								String goods_sn = (String)ctQryMobileCode_Tmp1.V_ModelCodes.elementAt(kk);
								if (goods_sn == null) goods_sn = "";
								ST_Main[kk][6] =  goods_sn;		//商品机身码
								//以上2002-7-22章桂华MODIFY
							};
						  						  					
						  for(int i=0;i<ST_Main.length;i++){
							  for(int j=0;j<ST_Main[i].length;j++){
						  %>
						  <param name = "main_<%=i%>_<%=j%>" value = "<%=ST_Main[i][j]%>">
						  <%
						  		}
						  	}
						  %>
						  
						  <param name = "user" value = "<%=customer_name%>">
						  <param name = "account" value = "<%=ST_account_base[0][0]%>">
						  <param name = "opr" value = "<%=ST_account_base[0][3]%>">
						  <param name = "accountid" value = "<%=ST_account_base[0][0]%>">
						
						<COMMENT>
						<EMBED type="application/x-java-applet;jpi-version=1.3.0_01"  CODE = "inv_sz.class" WIDTH = "32" HEIGHT = "32" main =  "eee"  scriptable=false pluginspage="http://java.sun.com/products/plugin/1.3/plugin-install.html"><NOEMBED></COMMENT>
						
						</NOEMBED></EMBED>
						</OBJECT>
						
						<!--
						<APPLET CODE = "inv_sz.class" WIDTH = "32" HEIGHT = "32">
						<PARAM NAME = "main" VALUE  = "eee">
						
						
						</APPLET>
						-->
						<!--"END_CONVERTED_APPLET"-->
        	<p align="center">
          <input type="button" name="b_back" value="返回(Alt+R)" onclick="href_back()" onfocus= clickbutton(this) >
        </p>
        <p>&nbsp;</p>
	  </td>
    </tr>
  </table>
</form>
</body>
</html>