<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<%@ taglib uri="/WEB-INF/waftags.tld" prefix="waf" %>

<jsp:useBean
  id="listsourceObj"
  class="cm.mbss.view.UserClientHelper"
  scope="session"
/>
<html>
<head>
<title>穝秨</title>
<meta http-equiv="Content-Type" content="text/html; charset=gb2312">
<link rel="stylesheet" href="prototype.css" type="text/css">
</head>
<SCRIPT language="JavaScript">
function validate_1(field) 
{
	var valid = "0123456789"
	var ok = "yes";
	var temp;
	for (var i=0; i<field.value.length; i++) 
	{
		temp = "" + field.value.substring(i, i+1);
		if (valid.indexOf(temp) == "-1") ok = "no";
	}
	if (ok == "no") 
	{
		alert("戈块岿粇! 叫穝块.");
		field.focus();
		field.select();
   	}
}
function validate_2(field) 
{	
	var invalid = "'\"";
	var ok = "yes";
	var temp;
	for (var i=0; i<field.value.length; i++) 
	{
		temp = "" + field.value.substring(i, i+1);
		if (invalid.indexOf(temp) != "-1") ok = "no";
	}
	if (ok == "no") 
	{
		alert("戈块岿粇! 叫穝块.");
		field.focus();
		field.select();
   	}
}
</SCRIPT>

<body bgcolor="#FFFFFF" OnLoad="setOption(document.form1,0)" leftMargin=0 topMargin=0 marginwidth="0"; marginheight="0" text="#000000">
<form name="form1" method="get" action="mms_activation_4.screen" target="_parent">
<table width="650" border="0" align="center">
  <tr>
    <td width="626"><applet code=apTabMenu archive=apTabMenu.jar width=300 height=25>
        <param name="isHorizontal" value="true">
        <param name="bottomLine" value="true">
        <param name="pressedItem" value="<%=request.getParameter("pressedItem")%>">
        <param name="tabType" value="0">
        <param name="status" value="link">
        <param name="alignText" value="left">
        <param name="bottomLine" value="true">
        <param name="backColor" value="FFFFFF">
        <param name="tabColor" value="CCCCCC">
        <param name="tabHighColor" value="A0A0A0">
        <param name="borderColor" value="0000ff">
        <param name="fontColor" value="000000">
        <param name="fontHighColor" value="333333">
        <param name="menuItems" value="
<%
      String OptionString="";
      String v_ser_type  = request.getParameter("ser_type");         
      String v_serv_mob  = request.getParameter("serv_mob");
      String v_serv_gmcc = request.getParameter("serv_gmcc");
      String v_serv_ss   = request.getParameter("serv_ss");
      String v_serv_chf  = request.getParameter("serv_chf");      

      int v_pressedItem_mob  = Integer.parseInt(v_serv_mob);
      int v_pressedItem_gmcc = Integer.parseInt(v_serv_mob) + Integer.parseInt(v_serv_gmcc);
      int v_pressedItem_ss   = Integer.parseInt(v_serv_mob) + Integer.parseInt(v_serv_gmcc) + Integer.parseInt(v_serv_ss);
      int v_pressedItem_chf  = Integer.parseInt(v_serv_mob) + Integer.parseInt(v_serv_gmcc) + Integer.parseInt(v_serv_ss) + Integer.parseInt(v_serv_chf); 

      if (Integer.parseInt(v_serv_mob)==1)  OptionString=OptionString + "{流动电话,mms_activation_3_2_1.jsp?pressedItem="+v_pressedItem_mob+"&serv_mob="+v_serv_mob+"&serv_gmcc="+v_serv_gmcc+"&serv_ss="+v_serv_ss+"&serv_chf="+v_serv_chf+"&ser_type="+ v_ser_type+",frame2}";
      if (Integer.parseInt(v_serv_gmcc)==1) OptionString=OptionString + "{中国移动138卡,mms_activation_3_2_2.jsp?pressedItem="+v_pressedItem_gmcc+"&serv_mob="+v_serv_mob+"&serv_gmcc="+v_serv_gmcc+"&serv_ss="+v_serv_ss+"&serv_chf="+v_serv_chf+"&ser_type="+ v_ser_type+",frame2}";
      if (Integer.parseInt(v_serv_ss)==1)   OptionString=OptionString + "{超级秘书,mms_activation_3_2_3.jsp?pressedItem="+v_pressedItem_ss+"&serv_mob="+v_serv_mob+"&serv_gmcc="+v_serv_gmcc+"&serv_ss="+v_serv_ss+"&serv_chf="+v_serv_chf+"&ser_type="+ v_ser_type+",frame2}";
      if (Integer.parseInt(v_serv_chf)==1)  OptionString=OptionString + "{中国飞线,mms_activation_3_2_4.jsp?pressedItem="+v_pressedItem_chf+"&serv_mob="+v_serv_mob+"&serv_gmcc="+v_serv_gmcc+"&serv_ss="+v_serv_ss+"&serv_chf="+v_serv_chf+"&ser_type="+ v_ser_type+",frame2}";
      out.println(OptionString);
%>                             
	
	">
      </applet></td>
  </tr>
</table>

  <table width="650" border="1" align="center" bordercolorlight=#006830 bordercolordark=#FFFFFF>
    <tr>
      <td width="545"> 
        <table width="640" border="0">
          <tr> 
            <td width="28"> 
              <div align="right">1.</div>
            </td>
            <SCRIPT LANGUAGE="JavaScript">
	  function formHandler1(form)
	  {
	    var URL="servlet/mms_check_input?sp_name=sp_chk_superss_no&flag=1&location=CMKD&no="+document.form1.v_superss_no.value+"";
	    window.open(URL,'newWin','width=300,height=100');
          }
	  </SCRIPT>
            <td width="221"> 
              <div align="center">超级秘书号码</div>
            </td>
            <td colspan="4"> 
              <input type="text" name="v_superss_no" onBlur="validate_1(this);" size="20" maxlength="15">
              <input type="button" name="v_chk_superss_no" onMouseOver="this.style.cursor='hand';" value="查询" onClick="javascript:formHandler1(this)">
            </td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221"> 
              <div align="center">服务计划</div>
            </td>
            <td colspan="4"> 
            
            <waf:extract id="listsourceObj"
	scope="session"
   property="getSalesPackage"
   destinationScope="request"
   destinationId="pageresults3">
  <waf:extract_parameter parameter="ser_type" />
  <waf:extract_parameter arg="3" type="java.lang.String"/>
</waf:extract>
<%
	cm.util.Resultobj result = (cm.util.Resultobj) request.getAttribute("pageresults3");
	String[] v_array_string = result.getUserArray1();
	int i = result.getRows();
%>
              <select name="List1" OnChange="setOption(this.form, this.selectedIndex)">
              <%=result.getUserString1()%>
              </select>
            </td>
          </tr>
<script language="javascript">
<!--
function setOption(form, index) {
  for (var i = 0; i < form.List2.length; i++) {
    form.List2.options[i].text = "";
    form.List2.options[i].value = "";
  }

<%
    int index = 0;
    int y=0;
    int j=0;
    String v_string1 = "";
    String v_string2 = "";
    i--;    
    while (i!=-1)
    {
      out.println("if(index=="+i+"){");
      while ((index = v_array_string[i].indexOf('|'))!=-1)
      {
        v_string1   = v_array_string[i].substring(0,index); 
        //out.println("form.List2.options["+j+"].text=\""+v_string1+"\";");
        v_array_string[i] = v_array_string[i].substring(index+1,v_array_string[i].length());	  
        index       = v_array_string[i].indexOf('|');
        if (index==-1) v_string2 = v_array_string[i].substring(0,v_array_string[i].length());
        else v_string2 = v_array_string[i].substring(0,index); 
        out.println("form.List2.options["+j+"].text=\""+v_string1+" - "+v_string2+"\";");
        out.println("form.List2.options["+j+"].value=\""+v_string2+"\";");
        v_array_string[i]  = v_array_string[i].substring(index+1,v_array_string[i].length());
        j++;
      }     
      if (j>y) y=j;
      out.println("}"); 
      i--;
      j=0;
    }  
  %>  
  form.List2.selectedIndex = 0;  
}
//-->
</script>           
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221"> 
              <div align="center">销售计划</div>
            </td>
            <td colspan="4"> 
              <select name="List2">
	      <%
	        for (int x=0;x<y;x++)
	          out.println("<option>");
	      %>	              
              </select>
            </td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221"> 
              <div align="center">问候语</div>
            </td>
            <td colspan="4"> 
              <input type="text" name="textfield2">
            </td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221"> 
              <div align="center">短信语言</div>
            </td>
            <td colspan="4"> 
              <select name="select3" size="1">
                <option value="chinese" selected>中文</option>
                <option value="english">英文</option>
              </select>
            </td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221">&nbsp;</td>
            <td width="91">&nbsp;</td>
            <td width="91">&nbsp;</td>
            <td width="91">&nbsp;</td>
            <td width="92">&nbsp;</td>
          </tr>
          <tr> 
            <td width="28"> 
              <div align="right">2.</div>
            </td>
            <td width="221"> 
              <div align="center">秘书覆台密码</div>
            </td>
            <td colspan="4"> 
              <input type="text" name="textfield3">
            </td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221"> 
              <div align="center">话易通密码</div>
            </td>
            <td colspan="4"> 
              <input type="text" name="textfield4">
            </td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221"> 
              <div align="center"></div>
            </td>
            <td width="91">&nbsp;</td>
            <td width="91">&nbsp;</td>
            <td width="91">&nbsp;</td>
            <td width="92">&nbsp;</td>
          </tr>
          <tr> 
            <td width="28"> 
              <div align="right">3.</div>
            </td>
            <td width="221"> 
              <div align="center">香港手提电话接收短信标志</div>
            </td>
            <td colspan="4"> 
              <select name="select4" size="1">
                <option value="yes">琌</option>
                <option value="no" selected></option>
              </select>
            </td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221"> 
              <div align="center">香港手提电话号码</div>
            </td>
            <td colspan="4"> 
              <input type="text" name="textfield42">
            </td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221"> 
              <div align="center">中国移动电话接收短信标志</div>
            </td>
            <td colspan="4"> 
              <select name="select5" size="1">
                <option value="yes">琌</option>
                <option value="no" selected></option>
              </select>
            </td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221"> 
              <div align="center">中国移动电话号码</div>
            </td>
            <td colspan="4"> 
              <input type="text" name="textfield43">
            </td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221">&nbsp;</td>
            <td width="91">&nbsp;</td>
            <td width="91">&nbsp;</td>
            <td width="91">&nbsp;</td>
            <td width="92">&nbsp;</td>
          </tr>
          <tr> 
            <td width="28"> 
              <div align="right">4.</div>
            </td>
            <td width="221"> 
              <div align="center">转驳至国际长途电话（区号+密码）</div>
            </td>
            <td colspan="4"> 
              <input type="text" name="textfield432">
            </td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221"> 
              <div align="center">转驳至香港本地电话密码</div>
            </td>
            <td colspan="4"> 
              <input type="text" name="textfield433">
            </td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221">&nbsp;</td>
            <td width="91">&nbsp;</td>
            <td width="91">&nbsp;</td>
            <td width="91">&nbsp;</td>
            <td width="92">&nbsp;</td>
          </tr>
          <tr> 
            <td width="28"> 
              <div align="right">5.</div>
            </td>
            <td width="221"> 
              <div align="center">转驳路径</div>
            </td>
            <td colspan="4"> 
              <input type="radio" name="radiobutton" value="radiobutton" checked>
              秘书台
<input type="radio" name="radiobutton" value="radiobutton">
              香港本地电话
<input type="radio" name="radiobutton" value="radiobutton">
              国际电话</td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221"> 
              <div align="center">使用时限标志</div>
            </td>
            <td colspan="4"> 
              <select name="select6" size="1">
                <option value="yes" selected>是</option>
                <option value="no">否</option>
              </select>
            </td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221"> 
              <div align="center">语音来电提示</div>
            </td>
            <td colspan="4"> 
              <select name="select8" size="1">
                <option value="no">没有提示</option>
                <option value="big5">广东话</option>
                <option value="gb2312">普通话</option>
                <option value="eng">英文</option>
              </select>
            </td>
          </tr>
          <tr> 
            <td width="28">&nbsp;</td>
            <td width="221"> 
              <div align="center">使用本地铃声</div>
            </td>
            <td colspan="4"> 
              <select name="select7" size="1">
                <option value="yes">是</option>
                <option value="no">否</option>
              </select>
            </td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  <br>
  <div align="center"> 
    <input type="submit" onMouseOver="this.style.cursor='hand';" name="Submit5" value="上一步">
    <input type="submit" onMouseOver="this.style.cursor='hand';" name="Submit6" value="下一步">
    <input type="submit" onMouseOver="this.style.cursor='hand';" name="Submit7" value="结束">
      </div>
</form>
</body>
</html>
