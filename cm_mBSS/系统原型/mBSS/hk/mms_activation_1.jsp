<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<%@ taglib uri="/WEB-INF/waftags.tld" prefix="waf" %>

<jsp:useBean
  id="listsourceObj"
  class="cm.mbss.view.UserClientHelper"
  scope="session"
/>



<waf:extract id="listsourceObj"
             scope="session"
             property="getUserList"
             destinationScope="request"
             destinationId="pageresults1">
   <waf:extract_parameter parameter="status" />
</waf:extract>

<waf:extract id="listsourceObj"
             scope="session"
             property="getSaleList"
             destinationScope="request"
             destinationId="pageresults2">
</waf:extract>



<SCRIPT language="JavaScript">
function validate(field) 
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
		alert("資料輸入錯誤! 請重新輸入.");
		field.focus();
		field.select();
   	}
}

function iniForm() 
{		
	with (form1) 
	{
	    rb1.value = "rb1";		
	    rb1_t1.disabled = false;
	    rb1_t2.disabled = false;
	    rb1_t3.disabled = false;
	    rb2_t1.disabled = true;
	    rb3_t1.disabled = true;	    
	    rb1_t1.focus();
	}
}

function CheckChoice(whichbox) 
{
	with (whichbox.form) 
	{
		if (whichbox.type == "radio") 
		{
			if (whichbox.value == "rb1") 
			{
				rb1_t1.disabled = false;
	    			rb1_t2.disabled = false;
	    			rb1_t3.disabled = false;
	    			rb2_t1.disabled = true;
	    			rb3_t1.disabled = true;	  
	    			rb2_t1.value = "";
	    			rb3_t1.value = "";  
	    			rb1_t1.focus();								
			}
			if (whichbox.value == "rb2") 
			{
				rb1_t1.disabled = true;
	    			rb1_t2.disabled = true;
	    			rb1_t3.disabled = true;	    			
	    			rb2_t1.disabled = false;
	    			rb3_t1.disabled = true;	 
	    			rb1_t1.value = "";
	    			rb1_t2.value = "";
	    			rb1_t3.value = "";
	    			rb3_t1.value = "";   
	    			rb2_t1.focus();								
			}
			if (whichbox.value == "rb3") 
			{
				rb1_t1.disabled = true;
	    			rb1_t2.disabled = true;
	    			rb1_t3.disabled = true;
	    			rb2_t1.disabled = true;
	    			rb3_t1.disabled = false;
	    			rb1_t1.value = "";
	    			rb1_t2.value = "";
	    			rb1_t3.value = "";
	    			rb2_t1.value = "";	    
	    			rb3_t1.focus();	
			}
		}			  
   	}
	return (true);
}
</SCRIPT>

<div align="center" bgcolor="#FFFFCC"> 
  <form name="form1" method="post" action="mms_activation_2.screen">
    <table width="390" border="1" bordercolorlight=#006830 bordercolordark=#FFFFFF>
      <tr>
        <td width="386"> 
          <table width="380" height="92" border="0">
            <tr> 
              <td width="185" height="28"> 
                <div align="right"><font face="細明體">茠珛埜</font></div>
              </td>
              <td width="185"> <font face="細明體"> 
                <select name="select">
                <waf:list collectionId="pageresults1" scope="request">
                
						<OPTION VALUE="<waf:listItem columnId="0" />"><waf:listItem columnId="0" />
						</OPTION>
					</waf:list>
        
                </select>
                </font></td>
            </tr>
            <tr>
              <td height="28">
                <div align="right">种忮俴</div>
              </td>
              <td><font face="細明體">
                <select name="select2">
                <waf:list collectionId="pageresults2" scope="request">
						<OPTION VALUE="<waf:listItem columnId="0" />"><waf:listItem columnId="0" />
						</OPTION>
					</waf:list>
                </select>
                </font></td>
            </tr>
            <tr> 
              <td height="28"> 
                <div align="right">BMS种忮俴<font face="細明體"></font></div>
              </td>
              <td> <font face="細明體"> 
                <select name="select3">
 						<waf:list collectionId="pageresults2" scope="request">
						<OPTION VALUE="<waf:listItem columnId="0" />"><waf:listItem columnId="0" />
						</OPTION>
					</waf:list>
 
                </select>
                </font></td>
            </tr>
          </table>
        </td>
      </tr>
    </table>
    <br>
    <table width="390" border="1" bordercolorlight=#006830 bordercolordark=#FFFFFF>
      <tr>
        <td width="386"> 
          <table width="380" height="80" border="0">
            <tr> 
              <td width="137" height="26"> 
                <div align="right"><font face="細明體"> 
                  <input type="radio" name="rb1" value="rb1" onClick="CheckChoice(this);" checked>
                  眅誠旯爺痐瘍鎢</font></div>
              </td>
              <td width="233"> <font face="細明體"> 
                <input name="rb1_t1" type="text" id="rb1_t1" onBlur="validate(this);" size="3" maxlength="2">
                - 
                <input name="rb1_t2" type="text" id="rb1_t2" onBlur="validate(this);" size="7" maxlength="6">
                ( 
                <input name="rb1_t3" type="text" id="rb1_t3" onBlur="validate(this);" size="2" maxlength="1">
                ) </font></td>
            </tr>
            <tr> 
              <td width="137" height="26"> 
                <div align="right"><font face="細明體"> 
                  <input type="radio" name="rb1" value="rb2" onClick="CheckChoice(this);">
                  妀珛腎暮痐瘍鎢</font></div>
              </td>
              <td width="233"> <font face="細明體"> 
                <input name="rb2_t1" type="text" id="rb2_t1" onBlur="validate(this);" size="30" maxlength="30">
                </font></td>
            </tr>
            <tr> 
              <td width="137" height="26"> 
                <div align="right"><font face="細明體"> 
                  <input type="radio" name="rb1" value="rb3" onClick="CheckChoice(this);">
                  藏蚔ワ痐麼誘桽</font></div>
              </td>
              <td width="233"> <font face="細明體"> 
                <input name="rb3_t1" type="text" id="rb3_t1" onBlur="validate(this);" size="30" maxlength="30">
                </font></td>
            </tr>
          </table>
        </td>
      </tr>
    </table>
    <p> 
      <input type="submit" name="Submit" value="狟珨祭">
      <input type="submit" name="Submit2" value="賦旰">
    </p>
    <p>&nbsp;</p>
  </form>
</div>
