/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;

import java.io.*;
import javax.servlet.*;
import javax.servlet.http.*;

public class LoginCheck{
	public static boolean isTruely(HttpServletRequest request,HttpServletResponse response){
		HttpSession mysession;
		mysession=request.getSession();
		Boolean B_CM_Login=(Boolean)mysession.getAttribute("CM.EBMS.CMC.LOGIN");
		if (B_CM_Login!=null) 
			if (B_CM_Login.booleanValue()) return true;
		response.setContentType("text/html;charset=gb2312");
		try {
			PrintWriter out=response.getWriter();
			out.println(" <script language='javascript'>      ");
			out.println("  alert('对不起，请您从起始页面登陆！');  ");
			out.println(" </script>                                 ");
			}
			catch(Exception e){
					}
		return false;
		}
}
