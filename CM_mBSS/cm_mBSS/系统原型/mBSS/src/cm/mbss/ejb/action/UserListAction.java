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

public class UserListAction extends EJBActionSupport {

    public Resultobj perform(Event e) throws CMException {
    	
    	  	Resultobj result = new Resultobj();		
        	
        	CMData db = new CMData();
        	try {
        		db.DBConnect("MSMVNO");
        		String sql = "";
        		if(e instanceof  cm.mbss.web.event.UserListEvent ){
        			
        			sql = "SELECT code FROM bms_user";
        		}else if(e instanceof  cm.mbss.web.event.SaleListEvent){
        			sql = "SELECT sacode FROM sales";
        		}else if(e instanceof  cm.mbss.web.event.CustomerTypeListEvent){
        			sql = "SELECT cust_type,description FROM mvno_customer_type order by cust_type";
        		}else if (e instanceof  cm.mbss.web.event.SalesPackageEvent ){
        			SalesPackageEvent evn = (SalesPackageEvent)e;
        			String model = evn.getModel();
        			if(model.equals("1")){
        				sql = "SELECT * FROM mvno_mno_master order by mno";
        			}else if (model.equals("2")){
        				sql = " SELECT * FROM mvno_deposit_type order by deposit_type " ;
        			}else if (model.equals("4")){
        				sql = " SELECT * FROM mvno_ser_type order by ser_desc " ;
        			}else if(model.equals("3")){
        		
        			
        				String query = "{call sp_get_mobile_plan (?,?,?,?)}";

	   				CallableStatement stmt1 = db.Callproc(query);
	   				int para_level = 8 ; 
	   				String para_type = evn.getSer_type();
	
	   				// set the in param
				   	stmt1.setInt(1, para_level);
				   	stmt1.setString(2,para_type);   
				
				   	// register the type of the out param - an Oracle specific type
				   	stmt1.registerOutParameter(3, java.sql.Types.VARCHAR );
				   	stmt1.registerOutParameter(4, java.sql.Types.VARCHAR );
				  
				   	// execute and retrieve the result set
				   	stmt1.execute();
				   	String para_string = stmt1.getString(3);
				   	String para_out = stmt1.getString(4);
				   	stmt1.close();  
				          
				        //char c2 = ' ';
				        //c2 = (char) 2;
				          
				       String OptionString="";
				       int index = 0;
				       String v_string1 = "";
				       String v_string2 = "";
				       String[] v_array_string={"","","","","","","","","","","","","","","","","","","",""};
				       String[] v_array_out={"","","","","","","","","","","","","","","","","","","",""};
				       int i = 0;
				        
				       while ((index = para_string.indexOf('|'))!=-1)
						 {
					  			v_string1   = para_string.substring(0,index); 
				
				    	  		query = "{call sp_get_sales_package_new (?,?,?,?,?)}";
				          	CallableStatement stmt2 = db.Callproc(query);
				          
					          // set the in param
					   	  stmt2.setInt(1, para_level);
					   	  stmt2.setString(2, para_type);   
					   	  stmt2.setString(3, v_string1);
					
					   	  // register the type of the out param - an Oracle specific type
					   	  stmt2.registerOutParameter(4, java.sql.Types.VARCHAR );
					   	  stmt2.registerOutParameter(5, java.sql.Types.VARCHAR );
					  
					   	  // execute and retrieve the result set
					   	  stmt2.execute();
					   	  v_array_string[i] = stmt2.getString(4);
					   	  v_array_out[i] = stmt2.getString(5);
					   	  stmt2.close();  
					
							  para_string = para_string.substring(index+1,para_string.length());	  
							  index       = para_string.indexOf('|');
							  if (index==-1) v_string2 = para_string.substring(0,para_string.length());
							  else v_string2 = para_string.substring(0,index); 
							  
							  OptionString = OptionString + "<OPTION VALUE=" + v_string1 + ">" + v_string1 + " - " + v_string2 + "</OPTION>";    
							  
							  para_string  = para_string.substring(index+1,para_string.length());
							  
							  i++;
						}
						result.setUserString1(OptionString);
						
						result.setRows(i);
						result.setUserArray1(v_array_string);
						
						return result; 
					}
					
        		}
        		
        		
        		result = db.DBSelect(sql,1);
      	}catch(Exception ee){
      		throw new CMException(-1,ee.getMessage(),ee);
      	}finally {
      		db.DBClose();
      	}
       	
         
        return result;
     }
}
