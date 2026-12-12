/*﻿/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
import java.net.*;
import java.io.*;
import cm.util.Resultobj;

public class AppletClient{
	public Resultobj doTranslate(String data) throws Exception {
	    Resultobj res = null;
		URL url = new URL("http://[REDACTED_IP]:8080/mbss/server.app");
		
		URLConnection urlc = url.openConnection();
		urlc.setDoOutput(true);
		urlc.setDoInput(true);
		PrintWriter pw = new PrintWriter(new OutputStreamWriter(urlc.getOutputStream()), true);
		pw.println(data);
		ObjectInputStream obj_in = new ObjectInputStream(urlc.getInputStream());
		Object aObj = obj_in.readObject();
		if(aObj instanceof cm.util.Resultobj){
			res = (Resultobj) aObj;
			System.out.println("llllld:" + res.getErrMessage());
		}
		obj_in.close();
		pw.close();
			
		return res; 
	}
	AppletClient(){
		}
	
}