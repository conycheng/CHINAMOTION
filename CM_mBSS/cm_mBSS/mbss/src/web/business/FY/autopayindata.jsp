<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>

<link rel="stylesheet" href="../../js_css/ebss.css" type="text/css">
<form name="form1" method="post" action="">
        <table width="96%" border="0" cellspacing="1" cellpadding="0" align="center">
          <tr> 
            <td align="center"> 
        <p class="pt12green">倒入话费资料</p>
        <p><br>
        </p>
        <table width="90%" border="0" align="center" cellspacing="1" cellpadding="1" class="bluetable">
          <tr bgcolor="#FCF9EB"> 
                  <td width="40%"> 
                    <div align="right">请输入倒入文件：</div>
                  </td>
                  <td> 
                    <div align="left"> 
                      <input type="file" name="outfile">
                    </div>
                  </td>
                </tr>
                <tr bgcolor="#FCF9EB"> 
                  <td width="40%"> 
                    <div align="right">倒入文件编号：</div>
                  </td>
                  <td bgcolor="#FCF9EB"> 
                    <input type="text" name="fileId">
                  </td>
                </tr>
                
              </table>
              <br>
              <div align="center"> </div>
</td>
          </tr>
         <tr align="center"> 
           <td colspan="2"> 
            <input type="submit" name="b_submit" value="确定(F2)" class="button">
            <input type="reset" name="b_reset" value="重填(Alt+R)" class="button">
           </td>
          </tr>
        </table>
        <br>
      </form>