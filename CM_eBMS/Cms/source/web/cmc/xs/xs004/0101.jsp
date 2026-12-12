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
<%@ page contentType="text/html;charset=gb2312" %>

<%@
page	import="
			java.io.*,
			java.util.*,
			javax.servlet.*,
			javax.servlet.http.*,
			client.cm.ebms.cmc.share.*
			client.cm.ebms.cmc.share.ClientTranslate,
			client.cm.ebms.cmc.share.XmlStrRepl,
			client.cm.ebms.cmc.share.charType
			"
%>

<title>欢迎使用EBMS_CMC连锁销售系统</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>

<script languge="javascript">
function href_next()
{
  document.form1.action="01011.jsp";
  document.form1.submit();
}

function href_exit()
{
	////history.back();
	window.location.href = "index.jsp"
}
</script>

<%
  int l,j,len1;
	SplitDisplay SplitDisplay_Tmp1;		//实例化显示的对象调用
	SystemOprate SystemOprate_Tmp1;		//系统对象的操作的实例化
	XiTong XiTong_Value;							//系统对象，包含用户名，用户密码等等
	String ST_ReviewPage;							//定义调用页面对象
	String ST_hidden;									//定义页面操作按钮隐藏对象
	Vector Vector_Tmp;								//定义
	Vector Vector_new;								//
	String ST_Goods_Model_Code;				//界面定义输入商品的品类码
	String ST_Goods_Set_Price;				//界面定义输入商品实际价格
	String ST_Goods_High_Price;				//界面定义输入商品最高价格
	String ST_Goods_Low_Price;				//界面定义输入商品最低价格
	String ST_Goods_Set_Site;					//界面定义输入商品询价登记地点
%>

<%
	SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	ST_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
%>

<body bgcolor="#FFFFFF" topmargin="0" class="bgpicture"  onload="foc()">
<script language="JavaScript">
if (document.all)
document.body.onmousedown=new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center" height="450">
  <tr align="center">
    <td class="pt11blue" valign="top" bordercolor="#003399">
      <p>&nbsp;</p>
      <p>询价登记表<font face="宋体">--增加</font></p>
      <form method="post" action="" name="form1">
        <table width="57%" border="0" cellpadding="1" cellspacing="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center" valign="middle">
            <td class="pt9" width="60%" align="center">商品品类码</td>
            <td width="40%">
              <input type="text" name="goods_model_code" onFocus="next(1)" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="center" valign="middle">
            <td width="60%" class="pt9">商品实际价格</td>
            <td width="40%">
              <input type="text" name="goods_set_price" onFocus="next(2)" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="center" valign="middle">
            <td width="60%" class="pt9">商品最高价位</td>
            <td width="40%">
              <input type="text" name="goods_high_price" onFocus="next(3)" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="center" valign="middle">
            <td width="60%" class="pt9">商品最低价位</td>
            <td width="40%">
              <input type="text" name="goods_low_price" onFocus="next(4)" class="pt9">
            </td>
          </tr>
          <tr bgcolor="#FFFFFF" align="center" valign="middle">
            <td width="60%" class="pt9">商品登记地点</td>
            <td width="40%">
              <input type="text" name="goods_set_site" onFocus="next(5)" class="pt9">
            </td>
          </tr>
        </table>
        <p>
          <input type='hidden' name='Hidden_Check' value=''>
          <input type='hidden' name='Hidden_Button' value=''>
          <input type='hidden' name='Hidden_Select_Name' value=''>
        <br>
          <input type="button" name="b_submit" value="增 加(F7)" onclick=press_add("0101.jsp")>
          <input type="button" name="b_delete" value="删 除(F8)" onclick='press_delete("0101.jsp")'>
          <input type="button" name="b_back" value="下一步(F10)" onClick=href("01011.jsp") >
          <input type="button" name="b_exit" value="返回(F10)" onClick=href("index.jsp") >
        </p>
        <p>
				<%
    		SplitDisplay_Tmp1=new SplitDisplay(request,response);
    		if (ST_ReviewPage.equals("index.jsp"))
    		{
    			SplitDisplay_Tmp1.ClearSession();
    		}
    		if	(ST_ReviewPage.equals("0101.jsp"))
    		{
    			if	("add".equals(request.getParameter("Hidden_Button")))
    					{
    					ST_Goods_Model_Code = (String)request.getParameter("goods_model_code");
    					ST_Goods_Set_Price = (String)request.getParameter("goods_set_price");
    					ST_Goods_High_Price = (String)request.getParameter("goods_high_price");
    					ST_Goods_Low_Price = (String)request.getParameter("goods_low_price");
    					ST_Goods_Set_Site = (String)request.getParameter("goods_set_site");
    					Vector_new = new Vector();            //this Vector will be add to Hashtable
    					Vector_new.add((String)ST_Goods_Model_Code);
    					Vector_new.add((String)ST_Goods_Set_Price);
    					Vector_new.add((String)ST_Goods_High_Price);
    					Vector_new.add((String)ST_Goods_Low_Price);
    					Vector_new.add((String)ST_Goods_Set_Site);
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
				SplitDisplay_Tmp1=new SplitDisplay(request,response);
				Vector Vector_temp = new Vector();
				Vector_temp.add("商品品类码");
				Vector_temp.add("商品实际价格");
				Vector_temp.add("商品最高价格");
				Vector_temp.add("商品最低价格");
				Vector_temp.add("商品登记地点");
				Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
				Vector_LinkFileName.add("");//空时就不需要加入明细
				Vector_LinkFileName.add("");
				Vector_LinkFileName.add("");
				Vector_LinkFileName.add("");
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