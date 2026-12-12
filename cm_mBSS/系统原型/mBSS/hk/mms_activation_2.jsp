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
             property="getCustomerType"
             destinationScope="request"
             destinationId="pageresults1">
   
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
</SCRIPT>


<div align="center" bgcolor="#FFFFCC"> 
  <form name="form1" method="post" action="register.do">
    <table width="610" border="1" bordercolorlight=#006830 bordercolordark=#FFFFFF>
      <tr> 
        <td width="606">
          <table width="600" border="0">
            <tr> 
              <td colspan="2" bgcolor="#FFFFCC"> 
                <div align="right"><font face="細明體">鼠侗測鎢</font></div>
              </td>
              <td colspan="2" bgcolor="#FFFFCC"><font face="細明體"> 
                <input type="text" name="textfield1532" onBlur="validate(this);" size="15" maxlength="15">
                </font></td>
              <td bgcolor="#FFFFCC" width="89"> 
                <div align="right">客諦誧濬梗別</div>
              </td>
              <td colspan="5" bgcolor="#FFFFCC"> 
                <div align="left"><font face="細明體"> 
                  <select name="select7">
                    <waf:list collectionId="pageresults1" scope="request">
						<OPTION VALUE="<waf:listItem columnId="0" />">
						<waf:listItem columnId="0" />--<waf:listItem columnId="1" />
						</OPTION>
					</waf:list>
                  </select>
                  </font></div>
              </td>
            </tr>
            <tr> 
              <td colspan="2"> 
                <div align="right"><font face="細明體">笢恅俷靡</font></div>
              </td>
              <td colspan="6"><font face="細明體"> 
                <input type="text" name="textfield15233" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
              <td width="62"> 
                <div align="right">俶梗</div>
              </td>
              <td width="71"> 
                <select name="select3" size="1">
                  <option value="company">鼠侗</option>
                  <option value="female">躓</option>
                  <option value="male" selected>鹹</option>
                </select>
              </td>
            </tr>
            <tr> 
              <td colspan="2"> <font face="細明體">荎恅</font><font face="細明體">俷靡名</font></td>
              <td colspan="8"><font face="細明體"> 
                <input type="text" name="textfield1523" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
            </tr>
            <tr> 
              <td colspan="2"> <font face="細明體">薊釐萇趕(1)</font></td>
              <td colspan="2"><font face="細明體"> 
                <input type="text" name="textfield15322" onBlur="validate(this);" size="20" maxlength="20">
                </font></td>
              <td colspan="2"> 
                <div align="right"><font face="細明體">薊釐萇趕(2)</font></div>
              </td>
              <td colspan="3"><font face="細明體"> 
                <input type="text" name="textfield15223" onBlur="validate(this);" size="20" maxlength="20">
                </font></td>
              <td width="71">&nbsp;</td>
            </tr>
            <tr> 
              <td colspan="2"> 
                <div align="right"><font face="細明體">萇蚘華硊址</font></div>
              </td>
              <td colspan="8"><font face="細明體"> 
                <input type="text" name="textfield15232" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
            </tr>
            <tr> 
              <td colspan="2"> 
                <div align="right"><font face="細明體">腎暮華硊址</font></div>
              </td>
              <td colspan="8"><font face="細明體"> 
                <input type="text" name="textfield152322" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
            </tr>
            <tr> 
              <td width="35">&nbsp;</td>
              <td width="45">&nbsp;</td>
              <td colspan="8"><font face="細明體"> 
                <input type="text" name="textfield152323" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
            </tr>
            <tr> 
              <td width="35">&nbsp;</td>
              <td width="45">&nbsp;</td>
              <td colspan="8"><font face="細明體"> 
                <input type="text" name="textfield152324" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
            </tr>
            <tr> 
              <td width="35">&nbsp;</td>
              <td width="45">&nbsp;</td>
              <td colspan="8"><font face="細明體"> 
                <input type="text" name="textfield1523242" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
            </tr>
            <tr> 
              <td width="35">&nbsp;</td>
              <td width="45">&nbsp;</td>
              <td colspan="8"><font face="細明體"> 
                <input type="text" name="textfield1523243" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
            </tr>
            <tr> 
              <td width="35">&nbsp;</td>
              <td width="45">&nbsp;</td>
              <td colspan="8"><font face="細明體"> 
                <input type="text" name="textfield1523244" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
            </tr>
            <tr> 
              <td colspan="2"> 
                <div align="right"><font face="細明體">蚘敵華硊址</font></div>
              </td>
              <td colspan="8"><font face="細明體"> 
                <input type="text" name="textfield15232442" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
            </tr>
            <tr> 
              <td width="35">&nbsp;</td>
              <td width="45">&nbsp;</td>
              <td colspan="8"><font face="細明體"> 
                <input type="text" name="textfield15232443" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
            </tr>
            <tr> 
              <td width="35">&nbsp;</td>
              <td width="45">&nbsp;</td>
              <td colspan="8"><font face="細明體"> 
                <input type="text" name="textfield15232444" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
            </tr>
            <tr> 
              <td width="35">&nbsp;</td>
              <td width="45">&nbsp;</td>
              <td colspan="8"><font face="細明體"> 
                <input type="text" name="textfield15232445" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
            </tr>
            <tr> 
              <td width="35">&nbsp;</td>
              <td width="45">&nbsp;</td>
              <td colspan="8"><font face="細明體"> 
                <input type="text" name="textfield15232446" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
            </tr>
            <tr> 
              <td colspan="2"> 
                <div align="right"><font face="細明體">堤等逄晟</font></div>
              </td>
              <td width="64"><font face="細明體"> 
                <select name="select" size="1">
                  <option value="chinese" selected>笢恅</option>
                  <option value="english">荎恅</option>
                </select>
                </font></td>
              <td width="67"> 
                <div align="right">堤等耀宒</div>
              </td>
              <td width="89"> 
                <input type="text" name="textfield192" size="5" maxlength="5" readonly >
              </td>
              <td width="31"> 
                <div align="right"></div>
              </td>
              <td width="49"> 
                <div align="right">哫換訧蹋料 </div>
              </td>
              <td width="45"> 
                <div align="left"> 
                  <select name="select2" size="1">
                    <option value="yes" selected>岆</option>
                    <option value="no">瘁</option>
                  </select>
                </div>
              </td>
              <td width="62"> 
                <div align="right">萇趕薊釐</div>
              </td>
              <td width="71"> 
                <select name="select8" size="1">
                  <option value="yes">岆</option>
                  <option value="no" selected>瘁</option>
                </select>
              </td>
            </tr>
            <tr> 
              <td colspan="2"> 
                <div align="right"><font face="細明體">掘蛁戲</font></div>
              </td>
              <td colspan="8"><font face="細明體"> 
                <input type="text" name="textfield152324462" onBlur="validate(this);" size="50" maxlength="50">
                </font></td>
            </tr>
          </table>
        </td>
      </tr>
    </table>
    <p>
      <input type="submit" name="Submit" value="奻珨祭">
      <input type="submit" name="Submit2" value="狟珨祭">
      <input type="submit" name="Submit3" value="賦旰">
    </p>
    </form>
</div>
