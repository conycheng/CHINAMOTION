/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */


package cm.mbss.ejb.action;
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

public class CustomerAction extends EJBActionSupport {

    public Resultobj perform(Event e) throws CMException {
    	
    	  	Resultobj result = new Resultobj();
    	  	result.setStatus(-1);		
        	
        	CMData db = new CMData();
        	try {
        		db.DBConnect("SZGSM");
        		String sql = "";
        		if(e instanceof  cm.mbss.web.event.CustomerInfoEvent ){
        			CustomerInfoEvent cie = (CustomerInfoEvent)e;
        			String gsm_no = cie.getGsm_no();
        			sql = "SELECT user_name,cust_id,unuse_amount FROM mvno_cust WHERE gsm_no = '" + gsm_no + "'";
        			result = db.DBSelect(sql,1);
        		}else if(e instanceof  cm.mbss.web.event.CustomerPaymentNoEvent){
        			sql = "SELECT gsm_receipt_no_seq.nextval FROM dual";
        			result = db.DBSelect(sql,1);
        		}else if(e instanceof  cm.mbss.web.event.CustomerFeeListEvent){
        			CustomerFeeListEvent cfe = (CustomerFeeListEvent)e;
        			String gsm_no = cfe.getGsm_no();
        			sql = "SELECT B.FEE_TYPE, B.UNIT_FEE, B.UNIT, B.QTY, B.DISC_FEE, B.FEE, TO_CHAR(A.DEBIT_DATE,'YYYY.MM') FROM DEBIT_NOTE A, DEBIT_NOTE_DET B WHERE ( A.DEBIT_ID = B.DEBIT_ID ) AND ( ( A.SETTLE_FLAG = 'N' ) AND ( A.CUST_ID = (SELECT cust_id FROM mvno_cust WHERE gsm_no = '" + gsm_no + "') ) )";
        			result = db.DBSelect(sql,1);
        			
        			result.setUserString1("0");
        			if (result.getStatus()==0)
        			{
	        			float temp=0;
	        			for (int i=1; i<result.getRows(); i++)
	        			{
	        				temp +=Float.parseFloat(result.getCell(5,i));
	        			}
	        			result.setUserString1(Float.toString(temp));
	        		}
        		}
      	}catch(Exception ee){
      		throw new CMException(-1,ee.getMessage(),ee);
      	}finally {
      		db.DBClose();
      	}
       	
         
        return result;
     }
}
