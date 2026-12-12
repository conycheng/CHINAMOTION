/** 
 
       Class Name      				 :ejbInvoice.class<br>
       Parent Class    				 :CMCEjb.class<br>
       Related Class   				 :ctInvoice.class<br>
       Description    				 :这是一个销售发票管理的Bean对象，其中包括销售发票的几个处理过程<br>
       Methods        				 :manageInvoice(ctInvoice ctinvoicein).<br>
       Creator        				 :Michael<br>
       Create Date    				 :2001-05-11<br>
       Last Update    				 :<br>
       Programming Language		 :Java<br>
       compiler       				 :JDK1.3<br> 
       Version       		  		 :1.0<br>
       Package       				   :<br>
       Remarks      				   :<br>
 
       Modification History<br>
               Programmer    Date              Amendments<br>
               Michael     2001-05-11        
       Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.<br>
 */
package cm.ebms.cmc.cmcejb;

import server.cm.ebms.cmc.share.*;
import java.sql.*;
import java.util.*;
import java.lang.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import javax.ejb.*;

//==================================================================
//                                                                                           
//      Class IDCard    : ejbInvoice.class   			            
//      Parent Class    : CMCEjb	                                
//      Related Class   :                                           
//      Creator         : Michael                                                  
//      Create Date     : 2001-04-03                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel       : This Class for Storelevel Management 		                     			
//      Remarks         :                                           
//                                                                  
//      Modification History                                        
//              Programmer    Date      Amendments                  
//      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.     
//==================================================================
public class ejbInvoiceBean extends CMCEjb  implements javax.ejb.SessionBean{
	private SessionContext ctx;
	private CACheck CACheck_User;
	// ---------------------------------------------------------------
	// SessionBean interface implementation
	public void ejbActivate()
	{
		// to do: code goes here.
	}

	public void ejbPassivate()
	{
		// to do: code goes here.
	}

	public void ejbRemove()
	{
		// to do: code goes here.
	}

	public void setSessionContext(SessionContext ctx)
	{
		this.ctx = ctx;
	}

	// ---------------------------------------------------------------
	// create methods
	public void ejbCreate()
	{
		//CACheck_User=new CACheck("","","");
		this.CACheck_User=null;
	}

	public void ejbCreate(CACheck CACheck_User1)
	{
		this.CACheck_User=CACheck_User1;
	}

	public ejbInvoiceBean(){
		}
		
//==========================================================================
//Name:manageInvoice(ctInvoice ctinvoicein)<br>
//Author:	Michael<br>
//Date:		2001-04-05<br>
//Discribtion:销售发票管理<br>
//            交易类型---CM_ST_BACKCANCEL<br>
//ReturnValue:ctInvoice<br>
//			  ctInvoice.i_result : CM_OK--------successful<br>
//			  			 		          Other--------unsuccessful<br>
//==========================================================================		
	public ctInvoice manageInvoice(ctInvoice ctinvoicein){
		String s = new String("");
		ctInvoice result = new ctInvoice();
		result.i_result = CM_OK;
		Invoice invoice;
    //Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		if(result.i_result != CM_OK){
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			CM_Log("Connect the Data Pool:Error");
			data.DBRollback();
			data.DBClose();
			return result;
		}
		//Begin Trans	
		for (int i=0;i<ctinvoicein.V_Invoice.size();i++) {//begin of rotation.
			Invoice invoice_client = new Invoice();
			Invoice invoice_server = new Invoice();
			invoice_client = (Invoice)ctinvoicein.V_Invoice.elementAt(i);
			invoice_server = (Invoice)ctinvoicein.V_Invoice.elementAt(i);
			CM_Log("接受数据。");
			CM_Log(invoice_client.getInvoice_type());
			CM_Log(invoice_client.getInvoice_no());
			s = invoice_client.getRetail_tran_no().toString();
			CM_Log(s);
			s = invoice_client.getIf_delete().toString();
			CM_Log(s);
			CM_Log(invoice_client.getTran_site());
			CM_Log(invoice_client.getPrint_user());
			result.i_result= invoice_server.getSelf(data);
			if(result.i_result == CM_NOTFIND){
			  //Insert;
			  result.i_result= invoice_server.Insert(data);
  	    if(result.i_result != CM_OK){//错误
  			   result.ST_ErrorMsg = CM_getSysMsg("E49"); 
  			   data.DBRollback();
  			   data.DBClose();
  			   return result;
        }			  
			}
			else{
  	    if(result.i_result != CM_OK){//错误
  			   result.ST_ErrorMsg = CM_getSysMsg("E49"); 
  			   data.DBRollback();
  			   data.DBClose();
  			   return result;
        }
        if(invoice_server.getIf_delete() != new Integer(0) ){//发票不可用
           result.i_result= 2 ;
  			   result.ST_ErrorMsg = CM_getSysMsg("E133"); 
  			   data.DBRollback();
  			   data.DBClose();
  			   return result;
        }
        if(invoice_server.getTran_site() != invoice_client.getTran_site() ){
        	 result.i_result= 3 ;
          //发票非本网点
  			   result.ST_ErrorMsg = CM_getSysMsg("E132"); 
  			   data.DBRollback();
  			   data.DBClose();
  			   return result;
        }
        
        if(invoice_server.getRetail_tran_no() != invoice_client.getRetail_tran_no() ){
        	 result.i_result= 4 ;
          //发票非本网点
  			   result.ST_ErrorMsg = CM_getSysMsg("E134"); 
  			   data.DBRollback();
  			   data.DBClose();
  			   return result;
        }
        
        //Update;
        invoice_server.setIf_delete(new Integer(1));
        result.i_result= invoice_server.Update(data);
  	    if(result.i_result != CM_OK){//错误
  			   result.ST_ErrorMsg = CM_getSysMsg("E49"); 
  			   data.DBRollback();
  			   data.DBClose();
  			   return result;
        }
		  }
       
		}	////end of rotation.
	  data.DBCommit();
		data.DBClose();
		CM_Log("返回数据");
		return result;
	}
}