/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */


package cm.bmss.ejb.action;
import cm.ejb.controller.action.*;


import java.util.Collection;
import java.util.Iterator;
import java.util.Date;
import java.util.Locale;
import cm.util.Resultobj;
import cm.web.controller.event.*;
import cm.util.*;
import cm.exception.*;
import java.sql.*;
import cm.mbss.web.event.*;

public class TestEncEJBAction extends EJBActionSupport {

    public Resultobj perform(Event e) throws CMException {
    	
    	  	Resultobj result = new Resultobj();		
        	
        	CMData db = new CMData();
        	try {
        		db.DBConnect();
        		String sql = "select pers_name,pers_passwd from employee";
        		result = db.DBSelect(sql,1);
        	}catch(Exception ee) {
        		ee.printStackTrace();
        		throw new CMException(-1,ee.getMessage(),ee);
      	} finally {
      		db.DBClose();
      	}
        	
         
        return result;
     }
}
