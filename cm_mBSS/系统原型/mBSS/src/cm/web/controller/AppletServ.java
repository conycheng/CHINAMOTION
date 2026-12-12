/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.web.controller;
import javax.servlet.*;
import java.util.*;
import javax.servlet.http.*;
import java.io.*;
import cm.util.Resultobj ;
import cm.mbss.view.CustomerFeeHelper;

public class AppletServ extends HttpServlet{
  

	public void init(ServletConfig config) throws ServletException
	{
		super.init(config);
  	}

 
	public void service(HttpServletRequest req, HttpServletResponse resp) 
		throws ServletException, IOException
	{
	
	
  
  	
		try{
			BufferedReader buf_in = new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312"));
			String buf_line = buf_in.readLine();
			System.out.println(buf_line);
			while(buf_line==null){
				buf_line = buf_in.readLine();
				System.out.println(buf_line);
			}
			
			String gsm_no = buf_line;
			CustomerFeeHelper customer = new CustomerFeeHelper();
			
		  	//resp.setContentType("text/xml;charset=gb2312");
			
			Resultobj result = customer.getCustomerInfo(gsm_no);
			//result.setErrMessage("Hello ,are you see it? ");
			
			//System.out.println(St_RtnResonps);
			
			//PrintWriter responseWriter = resp.getWriter();
			ObjectOutputStream obj_out = new ObjectOutputStream(resp.getOutputStream());
			obj_out.writeObject(result);
			obj_out.flush();
			obj_out.close();
			//responseWriter.println(St_RtnResonps);
			
		}catch (Exception e){
			e.printStackTrace();	
		
		}
	}
}
