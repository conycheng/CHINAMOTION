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
page		import="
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
  document.form1.action="0902.jsp";
 
  document.form1.submit();
  
}

function href_back()
{
	window.location.href = "index.jsp"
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
	String ST_query_type;
	String ST_query_condi;
	String ST_query_text;
%>

<%
	SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	ST_ReviewPage = XiTong_Value.getPageName();																	//上一个页面名，全部小写
%>

<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>
<script language="javascript" src="/cms/js/buttonshare.js"></script>
<script language="javascript" src="/cms/js/CheckAll.js"></script>

<body bgcolor="#FFFFFF"  class="bgpicture" topmargin="0" onload="foc()">
<script language="JavaScript">
if (document.all)
	document.body.onmousedown = new Function("if (event.button==2||event.button==3)alert('右键被禁止使用！')")
</script>

<table width="480" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr align="center" valign="middle">
		<td>
      <p>&nbsp;</p>
      <p align="center"><b class="pt11"><font color="#0000FF">商品销售复合查询</font></b></p>
      <p align="center"><b><font color="#0000FF">查询条件信息录入</font></b></p>
      <form name="form1" method="post" >
        <div align="center">
          <table width="300" border="0" cellspacing="0" cellpadding="0" bgcolor="#000099" align="center">
            <tr>
              <td>
                <table width="100%" border="0" cellspacing="1" cellpadding="1" align="center">
                  <tr align="center" valign="middle">
                    <td bgcolor="#FFFFFF" class="pt9" height="35">
                      <div align="center">查询条件：</div>
                    </td>
                    <td bgcolor="#FFFFFF" class="pt9">
                      <div align="center">
                        <select name="query_type" onFocus="next(this)" >
                          <option value="销售单单号" selected>销售单单号</option>
                          <option value="店面编号">店面 编号</option>
                          <option value="交易时间">商品交易时间</option>
                          <option value="销售操作员">销售操作员</option>
                          <option value="商品销售计划">商品销售计划</option>
                        </select>
                      </div>
                    </td>
                  </tr>
                  <tr align="center" valign="middle">
                    <td bgcolor="#FFFFFF" class="pt9" height="35">查询逻辑：</td>
                    <td bgcolor="#FFFFFF" class="pt9">
                      <select name="query_condi" onFocus="next(this)" >
                        <option value="=" selected>等 于</option>
                        <option value="&gt;=">大于等于</option>
                        <option value="&lt;=">小于等于</option>
                        <option value="&lt;&gt;">不 等于</option>
                      </select>
                    </td>
                  </tr>
                  <tr align="center" valign="middle">
                    <td bgcolor="#FFFFFF" class="pt9" height="35">
                      <div align="center">查询内容：</div>
                    </td>
                    <td bgcolor="#FFFFFF" class="pt9">
                      <div align="center">
                        <input type="text" name="query_text" size="20" onFocus="next(this)" class="pt9" CM_EBMS_CMC_Title='查询内容' CM_EBMS_CMC_Check='notnull' maxlength="20">
                      </div>
                    </td>
                  </tr>
                </table>
              </td>
            </tr>
          </table>
        </div>
        <p align="center"> <br>
          <input type="button" name="b_add" value="增 加(F7)" onclick="press_add('0901.jsp')" onfocus= clickbutton(this) >
          <input type="button" name="b_delete" value="删 除(F8)" onclick="press_delete('0901.jsp')" onfocus= clickbutton(this) >
          <input type="button" name="b_next" value="下一步(F4)" onClick="href_next()" onfocus= clickbutton(this) >
          <!--<input type="button" name="b_exit" value="退出(F12)" onClick="href_back()" onfocus= clickbutton(this) >-->
        </p>
        <p align="center">
        <%
  			SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

				//begin all if
    		if	(ST_ReviewPage.equals("0901.jsp"))
    				{
						//begin add if
    				if	("add".equals(request.getParameter("Hidden_Button")))
    				{
    		  				ST_query_type = charType.UnicodeToGB((String)request.getParameter("query_type"));
    		  				ST_query_condi= charType.UnicodeToGB((String)request.getParameter("query_condi"));
    		  				ST_query_text = charType.UnicodeToGB((String)request.getParameter("query_text"));
    		  				
    		  				Vector_new = new Vector();            //this Vector will be add to Hashtable

    		   				Vector_new.add((String)ST_query_type);
    		  				Vector_new.add((String)ST_query_condi);
									Vector_new.add((String)ST_query_text);
									
    		  				SplitDisplay_Tmp1.add(Vector_new,true);

									Hashtable Hashtable_save = new Hashtable();

									Hashtable_save=(Hashtable)session.getAttribute("cm.ebms.cmc.Hashtable_save");

   								Hashtable_save=Translation.Hashtable_ColToRow(Hashtable_save);

   								session.removeAttribute("Hashtable_save_disp");

   								session.setAttribute("Hashtable_save_disp",(Hashtable)Hashtable_save);
	    			}
						else
						{
									//begin delete if
    	    				if	("delete".equals(request.getParameter("Hidden_Button")))
    	    						{
    	    			  			ST_hidden = new String("");
    	    			  			ST_hidden = (String)request.getParameter("Hidden_Check");

    	    			  			Vector_Tmp = new Vector();

    	    							//l=0;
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

   		   										session.removeAttribute("Hashtable_save_disp");

   		   										session.setAttribute("Hashtable_save_disp",(Hashtable)Hashtable_save);
	    	    						  }
									}
									else
									{
											  SplitDisplay_Tmp1.ClearSession();
									}
									//end delete if
							//SplitDisplay_Tmp1.ClearSession();
							}
						}
						//end add if
						else
						{
							session.removeAttribute("Hashtable_save_disp");
							SplitDisplay_Tmp1.ClearSession();
						}
						//end all if

						//删除以及增加按钮判断完毕
						SplitDisplay_Tmp1=new SplitDisplay(request,response,out);

	  				Vector Vector_temp = new Vector();
						Vector_temp.add("查询条件");
						Vector_temp.add("查询逻辑");
						Vector_temp.add("查询内容");

						Vector Vector_LinkFileName = new Vector();//一定要与Vector_temp的长度一样
						Vector_LinkFileName.add("");//空时就不需要加入明细
						Vector_LinkFileName.add("");
						Vector_LinkFileName.add("");

						//以下display的显示做准备
						SplitDisplay_Tmp1.setTableHeader(Vector_temp);
						SplitDisplay_Tmp1.setSubHtmlLink(Vector_LinkFileName);//设置你的可能要执行超连接到的子页面
						SplitDisplay_Tmp1.setRowPerPage(500);
						//SplitDisplay_Tmp1.setShowCheckButton(false);
						SplitDisplay_Tmp1.setShowButton(-1);
						//以上display的显示做准备
						SplitDisplay_Tmp1.Display();
				%>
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