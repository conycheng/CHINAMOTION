<%@ page contentType="text/html; charset=gb2312" %>
<%@ include file="../../../dateandemp.jsp"%>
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

	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);

	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
 if (!LoginCheck.isTruely(request,response))  return;
%>

<script language="javascript" src="../../../enter.js"></script>



<html>



<head>



<title>Untitled Document</title>



<meta http-equiv="Content-Type" content="text/html; charset=gb2312">



<style type="text/css">



<!--



.pt9 {  font-family: "宋体"; font-size: 9pt; text-decoration: none}



.pt11 {  font-family: "宋体"; font-size: 11pt; text-decoration: none; border-style: none}



a:link {  text-decoration: underline}



a:hover {  text-decoration: underline; color: #FF0000}



input{font-size:9pt;background-color:#ffffff}



table {  }



a:active {  color: #00CC00; text-decoration: none}



a:visited {  color: #000000; text-decoration: none}



.pt9Copy { font-family: "宋体"; font-size: 9pt; text-decoration: none ; line-height: 15pt}



-->



</style>



</head>







<body topmargin="0" leftmargin="0" bgcolor="#FFFFFF">



<table width="100%" border="0" cellspacing="0" cellpadding="0">



  <tr> 



    <td width="646"> 



      <table width="100%" border="0" cellspacing="0" cellpadding="0">



        <tr> 



          <td width="300"><img src="../../../image/ss.gif" width="300" height="64"></td>



          <td width="346" valign="bottom"> 



            <table width="100%" border="0" cellspacing="0" cellpadding="0">



              <tr> 



                <td colspan="2" class="pt9" height="20"><img src="IMAGE/dot.gif" width="5" height="5"> 



                  营业点：<%=XiTong_Value.getDTDStoreIdValue()%>　 　营业员工号：<%=employee_userno%></td>



              </tr>



              <tr> 



                <td valign="top"> 



                  <table width="100%" border="0" cellspacing="0" cellpadding="0">



                    <tr bgcolor="#000000"> 



                      <td height="1"></td>



                    </tr>



                    <tr> 



                      <td class="pt9" height="25" width="327"><img src="IMAGE/dot.gif" width="5" height="5"> 
                        当前位置：<a href="../../../index.jsp">登录</a>-&gt;<a href="../../../second.jsp" target="_top">采购管理</a>-&gt;<a href="0200.jsp" target="center">定价管理</a>&nbsp;&nbsp;日期：<%=server_date%></td>



                    </tr>



                  </table>



                </td>



                <td valign="top"> 



                  <table width="100%" border="0" cellspacing="0" cellpadding="0" height="100%">



                    <tr align="right" valign="top"> 



                      <td height="20" colspan="2"><img src="../../../image/grow.gif" width="19" height="20"></td>



                    </tr>



                    <tr> 



                      <td width="18"></td>



                      <td width="1" bgcolor="#E82C78"></td>



                    </tr>



                  </table>



                </td>



              </tr>



            </table>



          </td>



        </tr>



      </table>



    </td>



    <td rowspan="2" width="132" valign="top">



      <table width="100%" border="0" cellspacing="0" cellpadding="0">



        <tr> 



          <td height="18">&nbsp;</td>



        </tr>



        <tr align="center"> 



          <td height="20" class="pt9">营业员照片：</td>



        </tr>



        <tr align="center">



          <td height="20" class="pt9"><img src="../../../image/photo.gif" width="71" height="85"></td>



        </tr>



      </table>



      <table width="100%" border="0" cellspacing="0" cellpadding="0">



        <tr>



          <td width="5"></td>



          <td width="127">
          <table width="100%" border="0" cellspacing="0" cellpadding="0">

              <tr align="center"> 

                <td class="pt11" height="21"><iframe name="right" src="../../../news.jsp" marginwidth=0 marginheight=0 frameborder=0 vspace=0 hspace=0 valign=center width=127 height=600> 

                  </iframe></td>

              </tr>

            </table>
          </td>



        </tr>



      </table>



    </td>



  </tr>



  <tr> 



    <td> 



      <table width="100%" border="0" cellspacing="0" cellpadding="0" height="100">



        <tr> 



          <td width="645"> 



            <table width="100%" border="0" cellspacing="0" cellpadding="0">



              <tr> 



                <td colspan="4" valign="top"> 



                  <table width="100%" border="0" cellspacing="0" cellpadding="0" bgcolor="#E82C78" height="22">
                    <tr bgcolor="#000000"> 
                      <td class="pt9" align="center" colspan="6" height="1"></td>
                    </tr>
                    <tr> 
                      <td class="pt9" align="center"><a href="../../../second.jsp#cg"><font color="#FFFFFF">采购管理</font></a></td>
                      <td class="pt9" align="center"><a href="../../../second.jsp#ck"><font color="#FFFFFF">仓库管理</font></a></td>
                      <td class="pt9" align="center"><a href="../../../second.jsp#xs"><font color="#FFFFFF">销售管理</font></a></td>
                      <td class="pt9" align="center"><a href="../../../second.jsp#xt"><font color="#FFFFFF">系统维护</font></a></td>
                      <td class="pt9" align="center"><a href="../../../second.jsp#pf"><font color="#FFFFFF">批发管理</font></a></td>
                      <td class="pt9" align="center"><a href="../../../second.jsp#help"><font color="#FFFFFF">帮助</font></a></td>
                    </tr>
                  </table>



                </td>



              </tr>



              <tr> 



                <td width="109" valign="top"> 



                  <table width="100%" border="0" cellspacing="0" cellpadding="0" height="10">



                    <tr> 



                      <td></td>



                    </tr>



                  </table>



                  <table width="100%" border="0" cellspacing="0" cellpadding="0">

                    <tr align="left"> 

                      <td class="pt9" height="25"> <img src="IMAGE/dot.gif" width="5" height="5"> 
                        <a href="0101.jsp" target="center">非打包计划输入</a></td>

                    </tr>

                    <tr> 

                      <td class="pt9" height="1" bgcolor="#999999"></td>

                    </tr>

                    <tr align="left"> 

                      <td class="pt9" height="25"><img src="IMAGE/dot.gif" width="5" height="5"> 
                        <a href="0201.jsp" target="center">打包计划输入</a></td>

                    </tr>

                    <tr> 

                      <td class="pt9" height="1" bgcolor="#999999"></td>

                    </tr>

                    <tr align="left"> 

                      <td class="pt9" height="25"><img src="IMAGE/dot.gif" width="5" height="5"> 
                        <a href="0301.jsp" target="center">非打包计划维护</a></td>

                    </tr>

                    <tr> 

                      <td class="pt9" height="1" bgcolor="#999999"></td>

                    </tr>

                    <tr align="left">

                      <td class="pt9" height="25"><img src="IMAGE/dot.gif" width="5" height="5"> 
                        <a href="0601.jsp" target="center">打包计划维护</a> </td>

                    </tr>

					<tr> 

                      <td class="pt9" height="1" bgcolor="#999999"></td>

                    </tr>

                    <tr align="left"> 

                      <td class="pt9" height="25"><img src="IMAGE/dot.gif" width="5" height="5"> 
                        <a href="0401.jsp" target="center">销售价格维护</a> </td>

                    </tr>

					<tr> 

                      <td class="pt9" height="1" bgcolor="#999999"></td>

                    </tr>

                    <tr align="left"> 

                      <td class="pt9" height="25"><img src="IMAGE/dot.gif" width="5" height="5"> 
                        <!--a href="0801.jsp" target="center">销售价格查询</a> </td-->
                        <a href="1001.jsp" target="center">销售价格查询</a> </td>
                    </tr>
					<tr>

                      <td class="pt9" height="1" bgcolor="#999999"></td>

                    <tr align="left"> 

                      <td class="pt9" height="25"><img src="IMAGE/dot.gif" width="5" height="5"> 
                        <!--a href="0701.jsp" target="center">历史价格查询</a> </td-->
                        <a href="1101.jsp" target="center">历史价格查询</a> </td>
                    </tr>
					<tr>

                      <td class="pt9" height="1" bgcolor="#999999"></td>

                    </tr>

                  </table>



                </td>



                <td width="5" valign="top"></td>



                <td width="1" valign="top" bgcolor="#E82C78"></td>



                <td width="530" valign="top" align="center"><br>



                  <%
								String ST_ClientURL = new HttpUtils().getRequestURL(request).toString().toLowerCase();
								String ST_Index1="indexout";							
								int pos1;   							
								ST_Index1=ST_Index1.toLowerCase();							
								pos1=ST_ClientURL.indexOf(ST_Index1);							
								String src=ST_ClientURL.substring(pos1+ST_Index1.length());
								if(src.equals(".jsp"))
								src="0200.jsp";
								%>
                  <iframe name="center" src="<%=src%>" marginwidth=0 marginheight=0 frameborder=0 vspace=0 hspace=0 valign=center width=530 height=445> 



                  </iframe></td>



              </tr>



              <tr> 



                <td valign="top"></td>



                <td valign="top"></td>



                <td valign="top" bgcolor="#E82C78"></td>



                <td valign="top"> 



                  <p><font class="pt9"> </font></p>



                  <table width="100%" border="0" cellpadding="0" cellspacing="0">



                    <tr valign="bottom"> 



                      <td height="120"> 



                        <div align="center"><a href="index.htm"><img src="../../../image/42.gif" width="80" height="75" border="0"></a></div>



                      </td>



                    </tr>



                  </table>



                  <p align="center"><font class="pt9"><br>



                    </font> <font class="pt9"><br>



                    深圳润迅信息技术有限公司<br>



                    Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.<br>



                    E_mail:<a href="mailto:ebms@cm.com.cn"><font class="pt9">ebms@cm.com.cn</font></a> 



                    </font></p>



                </td>



              </tr>



            </table>



          </td>



          <td width="1" bgcolor="#E82C78"></td>



        </tr>



      </table>



    </td>



  </tr>



</table>



</body>



</html>
<%


	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);

	SystemOprate_Tmp1.ResetSystemParameter();

%>


