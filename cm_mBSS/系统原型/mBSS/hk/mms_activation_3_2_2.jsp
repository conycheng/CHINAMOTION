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
<table width="650" height="25" border="0" align="center">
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
          <param name="font" value="灿砰,12,0">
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
  <table width="650" border="1" align="center"  bordercolorlight=#006830 bordercolordark=#FFFFFF>
    <tr>
      <td width="545"> 
        <table width="639" border="0">
          <SCRIPT LANGUAGE="JavaScript">
	  function formHandler1(form)
	  {
	    var URL="servlet/mms_check_input?sp_name=sp_chk_gmcc_no&flag=1&location=CMKD&no="+document.form1.v_gmcc_no.value+"";
	    window.open(URL,'newWin','width=300,height=100');
          }
	  function formHandler2(form)
	  {
	    var URL="servlet/mms_check_input?sp_name=sp_chk_serial&location=WHSE&serial="+document.form1.v_gmcc_sim_no.value+"";
	    window.open(URL,'newWin','width=300,height=100');
          }
	  	  </SCRIPT>
          <tr> 
            <td width="79"> 
              <div align="right">GMCC号码</div>
            </td>
            <td colspan="6"> 
              <input type="text" name="v_gmcc_no" onBlur="validate_1(this);" size="20" maxlength="15">
              <input type="button" name="v_chk_gmcc_no" onMouseOver="this.style.cursor='hand';" value="查询" onClick="javascript:formHandler1(this)">
            </td>
          </tr>
          <tr> 
            <td width="79"> 
              <div align="right">卡号</div>
            </td>
            <td colspan="6"> 
              <input type="text" name="v_gmcc_sim_no" onBlur="validate_1(this);" size="30" maxlength="25">
              <input type="button" name="v_chk_serial_no" onMouseOver="this.style.cursor='hand';" value="查询" onClick="javascript:formHandler2(this)">
            </td>
          </tr>
          <tr> 
            <td width="79"> 
              <div align="right">服务计划</div>
            </td>
            <td colspan="6"> <waf:extract id="listsourceObj"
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
            <td width="79"> 
              <div align="right">销售计划</div>
            </td>
            <td colspan="6"> 
              <select name="List2">
	      <%
	        for (int x=0;x<y;x++)
	          out.println("<option>");
	      %>	              
              </select>
            </td>
          </tr>
          <tr> 
            <td width="79"> 
              <div align="right">短信语言</div>
            </td>
            <td width="79"> 
              <select name="select4" size="1">
                <option value="chinese" selected>中文</option>
                <option value="english">英文</option>
              </select>
            </td>
            <td width="80"> 
              <div align="right">密码</div>
            </td>
            <td width="78"> 
              <div align="left">
                <input type="text" name="textfield422" onBlur="validate_1(this);" size="10" maxlength="10">
              </div>
            </td>
            <td width="94"> 
              <div align="right">CM IDD 1683</div>
            </td>
            <td width="115"> 
              <div align="left">
                <select name="select7" size="1">
                  <option value="yes">琌</option>
                  <option value="no" selected></option>
                </select>
              </div>
            </td>
            <td width="84">&nbsp; </td>
          </tr>
          <tr> 
            <td width="79">
              <div align="right">问候语</div>
            </td>
            <td colspan="6"> 
              <input type="text" name="textfield24" onBlur="validate_2(this);" size="75" maxlength="75">
            </td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
  <table width="650" border="1" align="center"  bordercolorlight=#006830 bordercolordark=#FFFFFF>
    <tr> 
      <td width="632"> <table width="640" border="0">
          <tr> 
            <td colspan="3">增值服务组合计划输入</td>
          </tr>
          <tr> 
            <td width="155">
              <div align="right">增值服务组合计划</div>
            </td>
            <td><select name="select2">
              </select></td>
            <td width="157">
              <input type="submit" name="Submit" value="增加">
            </td>
          </tr>
          <tr> 
            <td>&nbsp;</td>
            <td><select name="select3">
              </select></td>
            <td>
              <input type="submit" name="Submit2" value="删除">
            </td>
          </tr>
        </table></td>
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
