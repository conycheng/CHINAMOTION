<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<table width="75%" border="0" cellspacing="0" cellpadding="0" class="bluetable" >
    <tr>
      <td align="center">
        
      <table width="100%" border="0" cellspacing="1" cellpadding="1" class="bluetable">
        <tr bgcolor="#FFFFFF"> 
          <td width="29%"> 
            <div align="center">您出错了！错误原因： </div>
          </td>
          <td width="71%">&nbsp;</td>
        </tr>
        <tr bgcolor="#FFFFFF"> 
          <td colspan="2">&nbsp;&nbsp;<font color=red>
	<%= (String)request.getAttribute("ERR_MESG")%>
</font></td>
        </tr>
        <tr bgcolor="#FFFFFF"> 
          <td colspan="2"> 
            <div align="center"> 
              <input type="submit" name="b_previous" value="返回" onclick="window.history.back()">
            </div>
          </td>
        </tr>
      </table>
      </td>
    </tr>
  </table>
