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
 if (!LoginCheck.isTruely(request,response))  return;
%>

<html>
<head>
<title>欢迎使用EBMS_CMC系统试用版本</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<script language="javascript">
function href_next()
{
  document.form1.action="0102.jsp";
  document.form1.submit();
}

function href_exit()
{
	window.location.href = "0100.jsp"
}
</script>

<%
  int l,j,len1;
	SplitDisplay SplitDisplay_Tmp1;																							//实例化显示的对象调用
	SystemOprate SystemOprate_Tmp1;																							//系统对象的操作的实例化
	XiTong XiTong_Value;																												//系统对象，包含用户名，用户密码等等
	String ST_ReviewPage;																												//定义调用页面对象
	String ST_hidden;																														//定义页面操作按钮隐藏对象
	Vector Vector_Tmp;																													//定义
	Vector Vector_new;																													//
	String ST_Goods_Id;																													//界面定义输入商品的编号
	String ST_Goods_Qty;																												//界面定义输入商品交易的数量
	String query_sn;
%>

<%
	SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	ST_ReviewPage = XiTong_Value.getPageName();																	//上一个页面名，全部小写
%>

<%
	SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

	if	(ST_ReviewPage.equals("0100.jsp"))

  		{
  			query_sn = new String("");					//定义商品交易编号
  			query_sn = charType.UnicodeToGB((String)request.getParameter("query_sn"));
				session.removeAttribute("query_sn");
				session.setAttribute("query_sn",query_sn);
				SplitDisplay_Tmp1.ClearSession();
  		}
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="500" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
		<td>
      <p>&nbsp;</p>
      <p align="center"><b class="pt11"><font color="#0000FF">营业点商品零售</font></b></p>
      <p align="center"><b><font color="#0000FF">商品退货处理</font></b> </p>
      <form name="form1" method="post" >
				<table width="300" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
          <tr>
            <td>
              <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                <tr align="center" valign="middle">
                  <td bgcolor="#FFFFFF" class="pt9" height="35">
                    <div align="center">商品交易编号 </div>
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9">
                    <div align="center"><%=session.getAttribute("query_sn")%></div>
                  </td>
                </tr>
                <tr align="center" valign="middle">
                  <td bgcolor="#FFFFFF" class="pt9" height="35">
                    <div align="center">商品编号：</div>
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9">
                    <div align="center">
										<input type="text" name="goods_id" size="20" onFocus="next(this)" class="pt9" CM_EBMS_CMC_Title='商品编号' CM_EBMS_CMC_Check='notnull' >
                    </div>
                  </td>
                </tr>
                <tr align="center" valign="middle">
                  <td bgcolor="#FFFFFF" class="pt9" height="35">
                    <div align="center">商品数量：</div>
                  </td>
                  <td bgcolor="#FFFFFF" class="pt9">
                    <div align="center">
                      <input type="text" name="goods_qty" size="20" value="1" onFocus="next(this)" class="pt9" CM_EBMS_CMC_Title='商品数量' CM_EBMS_CMC_Check='onlynum' >
                    </div>
                  </td>
                </tr>
              </table>
            </td>
          </tr>
        </table>

        <p class="pt9"> <br>
          <input type="button" name="b_submit" value="增 加(F7)" onclick=press_add("0101.jsp") onfocus= clickbutton(this) >
          <input type="button" name="b_delete" value="删 除(F8)" onclick='press_delete("0101.jsp")' onfocus= clickbutton(this) >
          <input type="button" name="b_next" value="下一步(F4)" onClick="href_next()" onfocus= clickbutton(this) >
          <input type="button" name="b_exit" value="退  出(F12)" onClick="href_exit()" onfocus= clickbutton(this) >
        </p>

        <p>
          <%

    		if	(ST_ReviewPage.equals("0101.jsp"))
    				{
    				if	("add".equals(request.getParameter("Hidden_Button")))
    						{
    		  			ST_Goods_Id = charType.UnicodeToGB((String)request.getParameter("goods_id"));
    		  			ST_Goods_Qty = charType.UnicodeToGB((String)request.getParameter("goods_qty"));

    		  			Vector_new = new Vector();            //this Vector will be add to Hashtable

    		   			Vector_new.add((String)ST_Goods_Id);
    		  			Vector_new.add((String)ST_Goods_Qty);

    		  			SplitDisplay_Tmp1.add(Vector_new,true);

								Hashtable Hashtable_save = new Hashtable();

								Hashtable_save=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
   							Hashtable_save=Translation.Hashtable_ColToRow(Hashtable_save);
   							session.setAttribute("Hashtable_save_disp",(Hashtable)Hashtable_save);

	    					}

    				if	("delete".equals(request.getParameter("Hidden_Button")))
    						{
    			  		ST_hidden = new String("");
    			  		ST_hidden = (String)request.getParameter("Hidden_Check");
    			  		Vector_Tmp = new Vector();
    						l=0;
    						if	(ST_hidden.length()>0)
    								{
    		    				j=0;
    			  					for (len1=0;ST_hidden.length()>0;len1++)
    			  					{
    				    				j=ST_hidden.indexOf("||",0);
    				    				if (j==-1)
    		    							break;
    				    				else
    				    				{
    		        					Vector_Tmp.addElement(ST_hidden.substring(0,j));
    				    					ST_hidden=ST_hidden.substring(j+2,ST_hidden.length());
    				    				}
    		    					}
    		  					}
    		  				for	(int i = 0;i<Vector_Tmp.size();i++)
    		  				{
    		      			String ST_location = new String("");
    		      			ST_location = (String)Vector_Tmp.elementAt(i);
    		      			Integer Int_location = new Integer(ST_location);
    		      			int i_location = Int_location.intValue();
    		      			SplitDisplay_Tmp1.delete(i_location);
    		      			Hashtable Hashtable_save = new Hashtable();
										Hashtable_save=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");
   									Hashtable_save=Translation.Hashtable_ColToRow(Hashtable_save);
   									session.setAttribute("Hashtable_save_disp",(Hashtable)Hashtable_save);
	    						}
								}
						}
						//删除以及增加按钮判断完毕
						SplitDisplay_Tmp1=new SplitDisplay(request,response,out);
	  				Vector Vector_temp = new Vector();
						Vector_temp.add("商品编号");
						Vector_temp.add("商品数量");
						Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
						Vector_LinkFileName.add("");//空时就不需要加入明细
						Vector_LinkFileName.add("");
						//以下display的显示做准备
						SplitDisplay_Tmp1.setTableHeader(Vector_temp);
						SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
						SplitDisplay_Tmp1.setRowPerPage(500);
						SplitDisplay_Tmp1.setShowButton(-1);
						//以上display的显示做准备
						SplitDisplay_Tmp1.Display();
					%>
        </p>
        <p>
          <input type='hidden' name='Hidden_Check' value=''>
          <input type='hidden' name='Hidden_Button' value=''>
          <input type='hidden' name='Hidden_Select_Name' value=''>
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