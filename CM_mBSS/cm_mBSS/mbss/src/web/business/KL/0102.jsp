<%--
  Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
--%>
<form name="form1" enctype="multipart/form-data">
  <p>
    <input type="file"   name="file_name">
  </p>
  <p>
    <input type="button" name="b_next" value="下一步(F4)" onClick="window.location.href='KL.010201.screen'"  onfocus= clickbutton(this) >
    <input type="button" value="退出(F12)" onfocus= clickbutton(this) name="b_exit" onClick="parenthref('indexout.jsp');">
    <input type='hidden' name='Hidden_Check' value=''>
    <input type='hidden' name='Hidden_Button' value=''>
    <input type='hidden' name='Hidden_Select_Name' value=''>
  </p>
</form>