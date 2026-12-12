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
	int i;
	//分段编码长度限制
	int i_EveryUnitCount[] =	{
					3,
					3,
					3,
					3,
					3,
					0,
					0
					};
				
	int i_count=0,k;
	String ST_Temp2="";
	String[][] ST_ArrayValues=new String[1][1];
	String[] ST_Value=new String[1];
	boolean b_error;
	SystemOprate SystemOprate_Tmp1=new SystemOprate(request,session);
	XiTong XiTong_Value = SystemOprate_Tmp1.getXiTongValue();
	String St_ReviewPage = XiTong_Value.getPageName();//上一个页面名，全部小写
%>

<%
	for (i=0;i<i_EveryUnitCount.length;i++) i_count+=i_EveryUnitCount[i];
	ST_Value=new String[i_EveryUnitCount.length];
	for (i=0;i<ST_Value.length;i++)	ST_Value[i]="";
	b_error=false;
	if (St_ReviewPage.equals("020171.jsp")){
		ST_Temp2=(String)request.getParameter("Hidden_Check");
		ST_ArrayValues=(String[][])session.getAttribute("cm.ebms.cmc.lwf.TmpValues");
		if (ST_ArrayValues==null) {//新增第一次可能是空指针
			ST_ArrayValues=new String[1][1];
			i=0;
			ST_ArrayValues[i][0]="";
			ST_Temp2="0";
			}
		else{
			i=Integer.valueOf(ST_Temp2).intValue();
			if (i>=ST_ArrayValues.length) {//新增操作时新的位置
				String[][] ST_ArrayValues2=new String[ST_ArrayValues.length+1][ST_ArrayValues[0].length];
				for (i=0;i<ST_ArrayValues.length;i++)	ST_ArrayValues2[i]=ST_ArrayValues[i];
				for (i=i;i<ST_ArrayValues2.length;i++){
					for (k=0;k<ST_ArrayValues2[i].length;k++) ST_ArrayValues2[i][k]="";
					}
				ST_ArrayValues=ST_ArrayValues2;
				i=Integer.valueOf(ST_Temp2).intValue();
				}
			ST_Temp2=ST_ArrayValues[i][0].trim();
			}
			session.setAttribute("cm.ebms.cmc.lwf.CheckValues",(String)request.getParameter("Hidden_Check"));
		}
	if (St_ReviewPage.equals("020173.jsp")){
		ST_Temp2=(String)request.getParameter("Hidden_Value");
		}
	if (ST_Temp2.length()>0){
		if (ST_Temp2.length()!=i_count) b_error=true;
		if (!b_error){
			k=0;
			for (i=0;i<ST_Value.length;i++)	{
				ST_Value[i]=ST_Temp2.substring(k,k+i_EveryUnitCount[i]);
				k+=i_EveryUnitCount[i];
				}
			}
		}
%>
<html>
<head>
<title>商品打包</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="/cms/ebms.css">
</head>
<script language="javascript" src="/cms/js/quickey.js"></script>
<script language="javascript" src="/cms/js/enter.js"></script>

<script language="javascript">
function href(){
//window.location.href="020171.jsp"
	form1.action="020171.jsp";
	form1.submit();
	}

function NumsCheck(n)
{
	if (n=="") return false; 
	if ( isNaN(n))	return false; 
	else 		return true;
}

function submitit(){
	var element_value;
	var hidden_value="";
	var count=0;
	<%	
	for (i=0;i<i_EveryUnitCount.length;i++){
	%>
	//JS..........
		element_value=form1.name<%=i%>.value;
		hidden_value+=element_value;
		if (!NumsCheck(element_value)) {
			alert("码段<%=i+1%>应该输入数字!");
			form1.name<%=i%>.focus();
			return;
			}
		count+=element_value.length;
		if (element_value.length!=<%=i_EveryUnitCount[i]%>){
			alert("码段<%=i+1%>的位置应该输入<%=i_EveryUnitCount[i]%>位数字!");
			form1.name<%=i%>.focus();
			return;
			}		
	//JS..........
	<%
		}
		i=0;
	%>
	if (count==eval(<%=i_count%>)){
		//此处加入你的检查程序
		form1.Hidden_Check.value=hidden_value;
		form1.action="020173.jsp";
		form1.submit();
		}
	else{
		alert("位数不是<%=i_count%>!");
		}
	}
</script>

<body bgcolor="#FFFFFF" class="bgpicture" topmargin="0" onload="foc()">

<table width="530" border="0" cellspacing="0" cellpadding="0" align="center">

  <tr align="center"> 

    <td><span class="pt11blue">品 类 选 择</span><br>

      <form method="post" action="020173.jsp" name="form1">

        <table width="520" border="0" cellspacing="0" cellpadding="0" class="pt9">
          <tr> 
            <td class="pt9">&nbsp;</td>
          </tr>
        </table>

        <br>
        <br>
        <table width="374" border="0" cellspacing="1" cellpadding="1" bgcolor="#003399">
          <tr bgcolor="#FFFFFF" align="center"> 
            <td class="pt11" width="39">序列</td>
            <td class="pt11" width="130">商品编码位段名称</td>
            <td class="pt11" width="80">代码</td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">1</td>
            <td class="pt9">码段1</td>
            <td class="pt9" align="center"> 
              <input type="text" name="name<%=i%>" class="pt9" size="6" value=<%=ST_Value[i++]%>>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">2</td>
            <td class="pt9">码段2</td>
            <td class="pt9" align="center"> 
              <input type="text" name="name<%=i%>" class="pt9" size="6" value=<%=ST_Value[i++]%>>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">3</td>
            <td class="pt9">码段3</td>
            <td class="pt9" align="center"> 
              <input type="text" name="name<%=i%>" class="pt9" size="6" value=<%=ST_Value[i++]%>>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">4</td>
            <td class="pt9">码段4</td>
            <td class="pt9" align="center"> 
              <input type="text" name="name<%=i%>" class="pt9" size="6" value=<%=ST_Value[i++]%>>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">5</td>
            <td class="pt9">码段5</td>
            <td class="pt9" align="center"> 
              <input type="text" name="name<%=i%>" class="pt9" size="6" value=<%=ST_Value[i++]%>>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">6</td>
            <td class="pt9">码段6</td>
            <td class="pt9" align="center"> 
              <input type="text" name="name<%=i%>" class="pt9" size="6" value=<%=ST_Value[i++]%>>
            </td>
          </tr>
          <tr bgcolor="#FFFFFF"> 
            <td class="pt9" align="center">7</td>
            <td class="pt9">码段7</td>
            <td class="pt9" align="center"> 
              <input type="text" name="name<%=i%>" class="pt9" size="6" value=<%=ST_Value[i++]%>>
            </td>
          </tr>
        </table>
        <br>
        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr align="center"> 
            <td class="pt11"> 
              <input type="button" onfocus=clickbutton(this) name="b_submit" value="提交(F2)" class="pt11" onClick="submitit()">
              <input type="button" onfocus=clickbutton(this) name="b_reset" value="清空(Alt+F3)" class="pt11" onClick="reset()">
              <input type="button" onfocus=clickbutton(this) name="b_back" value="返回(Alt+R)" class="pt11" onClick="href()">
            </td>
          </tr>
        </table>
        <table width="520" border="0" cellspacing="0" cellpadding="0">
          <tr> 
            <td align="center" height="40">&nbsp; </td>
          </tr>
        </table>
        <input type='hidden' name='Hidden_Check' value=''>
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