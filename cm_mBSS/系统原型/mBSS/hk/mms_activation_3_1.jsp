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
             property="getSalesPackage"
             destinationScope="request"
             destinationId="pageresults4">
<waf:extract_parameter parameter="ser_type" />             
<waf:extract_parameter arg="4" type="java.lang.String"/>
</waf:extract>


<SCRIPT LANGUAGE="JavaScript">
<!-- Begin
function leapto(form) {
var myindex=form.dest.selectedIndex
parent.frame2.location.href=(form.dest.options[myindex].value);
}
// End -->
</SCRIPT>

<body bgcolor="#FFFFCC" leftMargin=0 topMargin=5 marginwidth="0"; marginheight="0" text="#000000">
<form name="form1" method="post" action="">
  <table width="650" border="0" align="center">
    <tr> 
      <td width="650"> 
        <table width="100%" border="0">
          <tr> 
            <td width="18%"> 
              <div align="right">ÇëÑ¡Ôñ·þÎñ</div>
            </td>
            <td width="82%"> 
              <select name="dest" SIZE=1 onChange="leapto(this.form)">
              
<%   
		cm.util.Resultobj result = (cm.util.Resultobj) request.getAttribute("pageresults4");
   
      String OptionString="";
      int row = result.getRows();
      for(int i=1;i<row;i++)
      {
         String v_ser_type  = result.getCell("ser_type",i);         
         String v_ser_desc  = result.getCell("ser_desc",i);
         v_ser_desc = new String(v_ser_desc.getBytes("BIG5"), "ISO-8859-1");
         String v_serv_mob  = result.getCell("serv_mob",i);        
         String v_serv_gmcc = result.getCell("serv_gmcc",i);
         String v_serv_ss   = result.getCell("serv_ss",i);
         String v_serv_chf  = result.getCell("serv_chf",i);        
         if (Integer.parseInt(v_serv_mob)==1)
         {               
           OptionString = OptionString + "<OPTION VALUE=" + 
             "mms_activation_3_2_1.jsp?pressedItem=1&serv_mob=" + v_serv_mob + 
             "&serv_gmcc=" + v_serv_gmcc + "&serv_ss=" + v_serv_ss +              
             "&serv_chf=" + v_serv_chf + "&ser_type="+ v_ser_type+">" + v_ser_desc + "</OPTION>";
         }
         else
           if (Integer.parseInt(v_serv_gmcc)==1)
           {               
             OptionString = OptionString + "<OPTION VALUE=" + 
               "mms_activation_3_2_2.jsp?pressedItem=1&serv_mob=" + v_serv_mob + 
               "&serv_gmcc=" + v_serv_gmcc + "&serv_ss=" + v_serv_ss + 
               "&serv_chf=" + v_serv_chf + "&ser_type="+ v_ser_type+">" + v_ser_desc + "</OPTION>";
           }
           else
             if (Integer.parseInt(v_serv_ss)==1)
             {               
               OptionString = OptionString + "<OPTION VALUE=" + 
                 "mms_activation_3_2_3.jsp?pressedItem=1&serv_mob=" + v_serv_mob + 
                 "&serv_gmcc=" + v_serv_gmcc + "&serv_ss=" + v_serv_ss + 
                 "&serv_chf=" + v_serv_chf + "&ser_type="+ v_ser_type+">" + v_ser_desc + "</OPTION>";
             }
             else
               if (Integer.parseInt(v_serv_chf)==1)
               {               
                 OptionString = OptionString + "<OPTION VALUE=" + 
                   "mms_activation_3_2_4.jsp?pressedItem=1&serv_mob=" + v_serv_mob + 
                   "&serv_gmcc=" + v_serv_gmcc + "&serv_ss=" + v_serv_ss + 
                   "&serv_chf=" + v_serv_chf + "&ser_type="+ v_ser_type+">" + v_ser_desc + "</OPTION>";
               }
                    
      }
      out.println(OptionString);

   %>                             
              </select>
            </td>
          </tr>
        </table>
      </td>
    </tr>
  </table>
</form>
<p>&nbsp;</p>
</body>
</html>
