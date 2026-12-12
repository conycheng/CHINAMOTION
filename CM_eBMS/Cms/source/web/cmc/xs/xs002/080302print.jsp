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

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<table width="520" border="0" cellspacing="0" cellpadding="1" align="center">
  <tr>
    <td height="50" align="center" valign="middle">
      <div align="center">
        <form name="form1" method="post" action="">
          <p class="pt11blue" align="center">&nbsp;</p>
  				<p class="pt11blue" align="center">&nbsp;</p>
  				<table width="520" border="0" cellspacing="0" cellpadding="1" bgcolor="#000000" align="center" height="67">
    			<tr align="center" valign="middle" bgcolor="#FFFFFF">
				     <td height="46">
				       <div align="center">
				         <p class="pt11blue" align="center">&nbsp;</p>
				         <p class="pt11blue" align="center">备机管理登记</p>
				         <p class="pt11blue" align="center">备机查询</p>
				         <p class="pt11blue" align="center">&nbsp;</p>
				 			</div>
				       <div align="center"></div>
				     </td>
				   </tr>
				   	<%
						int i;
						String ST_hidden=(String)request.getParameter("Hidden_Check");
				 		SplitDisplay SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
				 		StringSplit StringSplit_Tmp1=new StringSplit(ST_hidden,"||");
				 		String[] ST_Selected = StringSplit_Tmp1.toArray();
				 		for (i=0;i<ST_Selected.length-1;i++){
				 				int k=Integer.valueOf(ST_Selected[i]).intValue();
				 		    SplitDisplay_Tmp1.delete(k);
				 		    }
						Hashtable Hashtable_Del=SplitDisplay_Tmp1.getDelHashRst();//得到删除的记录,提交到数据库

						Vector Vector_temp=new Vector();
						Vector_temp.add("商品编号");
						Vector_temp.add("备机编号");
						Vector_temp.add("品类名称");
						Vector_temp.add("备用人  ");
						Vector_temp.add("备用日期");
						Vector_temp.add("状态    ");
						Vector_temp.add("是否删除");

						Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
						Vector_LinkFileName.add("");//空时就不需要加入明细
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");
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
				 </table>
				 <p>&nbsp;</p>
				 <div align="center"> </div>
				       </form>
				     </div>
				   </td>
				 </tr>
</table>
<p>&nbsp;</p>
<p>&nbsp;</p>
<p>&nbsp;</p>
<p>
  <script language="JavaScript">
if (document.all)
document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<script language="javascript">
	  alert("完成打印任务!");
		submitform("080301.jsp");
</script>

</body>

<%
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	SystemOprate_Tmp1.setXiTongValue(XiTong_Value);
	SystemOprate_Tmp1.ResetSystemParameter();
%>

</html>