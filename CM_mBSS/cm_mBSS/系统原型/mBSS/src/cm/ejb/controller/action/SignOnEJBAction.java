/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
 * $Id: SignOnEJBAction.java,v 1.5 2001/10/25 00:11:13 gmurray Exp $
 * Copyright 2001 Sun Microsystems, Inc. All rights reserved.
 * Copyright 2001 Sun Microsystems, Inc. Tous droits r脠serv脠s.
 */

package cm.ejb.controller.action;


import java.util.Collection;
import java.util.Iterator;
import java.util.Date;
import java.util.Locale;
import cm.util.Resultobj;
import cm.web.controller.event.*;
import cm.util.*;
import cm.exception.*;
import java.sql.*;

public class SignOnEJBAction extends EJBActionSupport {

    public Resultobj perform(Event e) throws CMException {
    	
    	  	Resultobj result = new Resultobj();		
        	SignOnEvent cue = (SignOnEvent)e;
        	String userId = cue.getUser();
        	String passwd = cue.getPasswd();
        	CMData db = new CMData();
        	try {
        		db.DBConnect();
        		System.out.println(userId + " || " + passwd);
        		String sql = "select  PERS_PASSWD from employee where PERS_USERNAME = '" + userId + "'";
        		ResultSet res = db.DBSelect(sql);
        		if(res.next()){
        			String temp_password = res.getString(1);
        			if(passwd.equals(temp_password)){
        				
        			}else{
        				throw new CMException(-1,"密码不正确");
        			}
        		}else{
        			throw new CMException(-1,"该用户不存在！");
        		}
        		
     
        		
      	}catch(Exception ee){
      		throw new CMException(-1,ee.getMessage(),ee);
      	}finally {
      		db.DBClose();
      	}
       	
         
        return result;
     }
}
