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

<%
 if (!LoginCheck.isTruely(request,response))  return;
%>

</head>

<script languge="javascript">
function href_exit()
{
	window.location.href="0301.jsp"
}
</script>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center">
    <td class="pt11blue" valign="top" height="286">
      <p align="center">&nbsp;</p>
      <p class="pt11blue" align="center">商品销售售后管理</p>
      <p class="pt11blue" align="center">维修养护登记_取货</p>
      <form method="post" action="" name="form1">
        <p align="center">&nbsp;</p>
        <div align="center">
          <table width="480" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
            <tr bgcolor="#FFFFFF" align="center" valign="middle">
              <%
						  int i;

							String ST_hidden=(String)request.getParameter("Hidden_Check");

						  SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

						  StringSplit StringSplit_Tmp1=new StringSplit(ST_hidden,"||");

						  String[] ST_Selected = StringSplit_Tmp1.toArray();

						  for (i=0;i<ST_Selected.length-1;i++)
						  {
						  int k=Integer.valueOf(ST_Selected[i]).intValue();
						  SplitDisplay_Tmp1.delete(k);
						  }

							Hashtable Hashtable_Del=SplitDisplay_Tmp1.getDelHashRst();//得到删除的记录,提交到数据库

							String[][] ST_ArrayValues=InvertFun.HashToArray(Hashtable_Del);

							if ( !(ST_ArrayValues[0][6].equals("-1") ))
							{
							System.out.println("--------------length----------" + ST_ArrayValues[0][6].length());
							%>
							<script language="javascript">
								alert("此维修养护单客户已经取货，不允许操作!");
								window.location.href="0302.jsp";
							</script>
							<%
							return;
							}

							Vector Vector_temp=new Vector();
							Vector_temp.add("投诉单编号");
							Vector_temp.add("客户姓名");
							Vector_temp.add("客户联系地址");
							Vector_temp.add("投诉商品品牌");
							Vector_temp.add("客户投诉细目");
							Vector_temp.add("处理标志");

							Vector Vector_LinkFileName = new Vector();						//一定要与Vector_temp的长度一样
							Vector_LinkFileName.add("");													//空时就不需要加入明细
							Vector_LinkFileName.add("");
							Vector_LinkFileName.add("");
							Vector_LinkFileName.add("");
							Vector_LinkFileName.add("");
							Vector_LinkFileName.add("");

							//以下display的显示做准备
							SplitDisplay_Tmp1.setTableHeader(Vector_temp);
							SplitDisplay_Tmp1.setHashtable(ST_ArrayValues);
							SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
							SplitDisplay_Tmp1.setShowButton(-1);
							SplitDisplay_Tmp1.setShowCheckButton(false);

							//以上display的显示做准备
							//SplitDisplay_Tmp1.Display();

							SplitDisplay_Tmp1.setHashtable(ST_ArrayValues);

							session.setAttribute("ST",ST_ArrayValues);

							%>
            </tr>
            <table width="480" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
              <tr bgcolor="#FFFFFF" align="center" valign="middle">
                <td height="41" class="pt9">
                  <div align="center">维修养护单号:</div>
                </td>
                <td height="41" class="pt9" valign="middle" align="center"><%=ST_ArrayValues[0][0]%>
                  <div align="center"></div>
                </td>
                <td width="130" class="pt9" height="41" valign="middle" align="center">
                  <div align="center">商品序列号:</div>
                </td>
                <td width="130" class="pt9" height="41" valign="middle" align="center"><%=ST_ArrayValues[0][1]%>
                  <div align="center"></div>
                </td>
              </tr>
              <tr bgcolor="#FFFFFF" align="center" valign="middle">
                <td height="39" class="pt9">
                  <div align="center">商品名称:</div>
                </td>
                <td height="39" class="pt9" colspan="3" valign="middle" align="center">
                  <%=ST_ArrayValues[0][2]%>
                  <div align="center"></div>
                </td>
              </tr>
              <tr bgcolor="#FFFFFF" align="center" valign="middle">
                <td width="130" class="pt9" height="39">
                  <div align="center">故障原因:</div>
                </td>
                <td colspan="3" class="pt9" height="39" valign="middle" align="center"><%=ST_ArrayValues[0][3]%>
                  <div align="center"></div>
                </td>
              </tr>
              <tr bgcolor="#FFFFFF" align="center" valign="middle">
                <td width="130" class="pt9" height="39">
                  <div align="center">维修估算：</div>
                </td>
                <td colspan="3" class="pt9" height="39" valign="middle" align="center"><%=ST_ArrayValues[0][4]%>
                  <div align="center"></div>
                </td>
              </tr>
              <tr bgcolor="#FFFFFF" align="center" valign="middle">
                <td width="130" class="pt9" height="41">
                  <div align="center">维修类型:</div>
                </td>
                <td width="119" class="pt9" height="41" valign="middle" align="center"><%=ST_ArrayValues[0][5]%>
                  <div align="center"></div>
                </td>
                <td width="130" class="pt9" height="41" valign="middle" align="center">
                  <div align="center">维修状态:</div>
                </td>
                <td width="130" class="pt9" height="41" valign="middle" align="center"><%=ST_ArrayValues[0][6]%>
                  <div align="center"></div>
                </td>
              </tr>
              <tr bgcolor="#FFFFFF" align="center" valign="middle">
                <td class="pt9" height="39">
                  <div align="center">客户名称:</div>
                </td>
                <td class="pt9" colspan="3" height="39" valign="middle" align="center">
                  <%=ST_ArrayValues[0][7]%>
                  <div align="center"></div>
                </td>
              </tr>
              <tr bgcolor="#FFFFFF" align="center" valign="middle">
                <td height="37" class="pt9">
                  <div align="center">付维修费币种:</div>
                </td>
                <td height="37" class="pt9" valign="middle" align="center">
                  <div align="center">
                    <select name="currency"  onFocus="next(this)">
                      <option value="R" selected>人民币</option>
                      <option value="H">港 币</option>
                    </select>
                  </div>
                </td>
                <td height="37" class="pt9" valign="middle" align="center">
                  <div align="center">付维修费方式:</div>
                </td>
                <td height="37" class="pt9" valign="middle" align="center">
                  <div align="center">
                    <select name="pay_type"  onFocus="next(this)">
                      <option value="C" selected>现金</option>
                      <option value="Q">支票</option>
                    </select>
                  </div>
                </td>
              </tr>
              <tr bgcolor="#FFFFFF" align="center" valign="middle">
                <td class="pt9" height="33">
                  <div align="center">维修费用:</div>
                </td>
                <td class="pt9" colspan="3" valign="middle" align="center" height="33">
                  <div align="center">
                    <input type="text" name="repair_fee" size="8" onFocus="next(this)" value="0.00" >
                  </div>
                </td>
              </tr>
            </table>
          </table>
        </div>
        <p align="center">
          <input type="button" name="b_submit" value="付款(F2)" onClick="CheckAllValid('030203.jsp')" onfocus= clickbutton(this) >
          <input type="button" name="b_exit" value="退出(F12)" onClick="href_exit()") onfocus= clickbutton(this) >
        </p>
        </form>
    </td>
  </tr>
</table>
</body>
</html>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	SystemOprate_Tmp1.setXiTongValue(SystemOprate_Tmp1.getXiTongValue());
	SystemOprate_Tmp1.ResetSystemParameter();
%>