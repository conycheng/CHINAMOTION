/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcejb;

import javax.ejb.*;
import java.util.*;
import javax.naming.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.customer.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.gsm.*;

import java.sql.*;
import javax.sql.*;
import java.rmi.RemoteException;

/**
 
 * @stereotype SessionBean
 * @remoteInterface cm.ebms.cmc.cmcejb.ejbGSMService
 * @homeInterface cm.ebms.cmc.cmcejb.ejbGSMServiceHome
 * @null 
 * @null 
 * @null 
 * @null 
 * @statemode Stateless
 */

    
 
public class ejbGSMServiceEJB extends GSM implements javax.ejb.SessionBean
{
	public ejbGSMServiceEJB()
	{
	}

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

		// to do: code goes here.

	}

	// ---------------------------------------------------------------
	// create methods
	public void ejbCreate()
	{
		// to do: code goes here.

	}

	// ---------------------------------------------------------------
	// business methods
	public String sayHello(String model)
	{
		// to do: code goes here.

		return "Hello World!!";
	}
	/**
	    描述：取得客户资料信息。
	    @param obj - ctGsmTranobj
	    @return ctGsmTranobj
	    @exception RemoteException 
	    @since 2001-12-10
	 */
	public  ctGsmTranobj getGsmCustInfo(ctGsmTranobj obj) 
	    throws RemoteException
	{
	    ctGsmTranobj returnValue = new ctGsmTranobj();
	    Connection con = null;
	    try {
	        con = this.getConnection();
	        
    	    Vector v_Customer = getCustInfo(obj,con); 
	       
	        int v_size = v_Customer.size();
	       
	        if(v_size <=0){
	          returnValue.i_result = CM_ERROR;
	          //returnValue.ST_ErrorMsg = "ErROR:没有找到该客户！！";
	          returnValue.ST_ErrorMsg= CM_getSysMsg("GSM09");
	          return returnValue;
	        }
	        
	        GsmCust customer = (GsmCust)v_Customer.get(0);
	        
	        returnValue.V_GsmCust.add(customer);
	        
	        returnValue.i_result = CM_OK;
	        
	    }catch(Exception e) {
	        e.printStackTrace();
	        returnValue.i_result = CM_ERROR;
	        //returnValue.ST_ErrorMsg = "发生异常！！！";
	        returnValue.ST_ErrorMsg= CM_getSysMsg("GSM10");
	        
	    } finally {
	        try {
	            if(con!=null){
	                con.close();
	                con = null;
	              }
	            }catch(Exception e) { }
	    }
	    return returnValue;
	}
	
	/**
	   描述：新增或修改客户资料。
	   @param obj -- ctGsmTranobj <br>
	          model -- int 0 -- 增加 1 -- 修改
	   @return ctGsmTranobj 
	   @exception RemoteException 
	   @since 2001-12-10
	 */
	public  ctGsmTranobj updateGsmCustInfo(ctGsmTranobj obj,int model) // model=0 add .model=1 update
	    throws RemoteException
	{
	    ctGsmTranobj temp_obj = obj;
	    
	    Vector v_temp = new Vector();
	    v_temp = obj.V_GsmCust;
	    
	    Vector v_Gsm_fee = obj.V_GsmFee;
    
      log("Customer size = " + v_temp.size() + " Gsm Fee Size =  " + v_Gsm_fee.size()) ;
	    
	    Connection con = null;	   
	    int i_return = -1;
	   
	    try {
	        con = this.getConnection();
	        
	        int v_size = v_temp.size();
	        
	        for(int i = 0 ;i < v_size ; i++){
	            Object obj_temp = (Object) v_temp.get(i);
	            
	            if( obj_temp instanceof GsmCust ){
	                GsmCust aCustomer = (GsmCust) obj_temp;	                
	                i_return = this.updateTempTable(con,aCustomer,v_Gsm_fee);
	                log("updateTempTable  updateTempTable result   = " + i_return );
	                if(i_return !=CM_OK){
	                    break;
	                }
	            }
	        }
    	    
	        if(i_return ==CM_OK){
	            con.commit();
	            temp_obj.i_result =CM_OK ;
	        }else {
	            con.rollback();
	            temp_obj.i_result = CM_ERROR;
	            temp_obj.ST_ErrorMsg = this.ST_Error_Msg;
	        }
	        
	    }catch(Exception e) {
	        e.printStackTrace();
	        
	    }finally {
	     try{
	            if(con != null) con.close();
	        }catch(Exception e) {
	        }
	        
	    }
	    return temp_obj;
	}
	/**
	    描述：取得客户信息。
	    @param obj ctGsmTranobj <br>
	           con Connection 数据库连接对象。
	    @return GsmCust 对象结果集
	    @exception SQLException
	    @since 2001-12-10
	 */
	private Vector getCustInfo(ctGsmTranobj obj,Connection con)
	    throws SQLException
	{
	    Vector v_Return = new Vector();
	    Vector V_Customer = obj.V_GsmCust;	    
	    int v_size = V_Customer.size();
	   	/*GsmCust gsm_Customer = (GsmCust) V_Customer.get(0);
	    
	    int gsm_cust_type = super.getGSM_Type(gsm_Customer.Gsm_no);
	    if(gsm_cust_type != super.GSM_CM){
	        if(gsm_cust_type == super.GSM_CHINA_MOBILE){
	    	    gsm_Customer.User_name = "中国移动用户";    
	    	}else if(gsm_cust_type == super.GSM_UNION){
	    	    gsm_Customer.User_name = "中国联通用户";
	    	}
	    	gsm_Customer.Sim_id = "00";
	    	gsm_Customer.Serial_no = "DD";
	    	v_Return.addElement(gsm_Customer);
	    	
	    }*/
	    String sql = "";
	    for(int i = 0 ;i<v_size;i++){
	        Object obj_temp = V_Customer.get(i);
	        if(obj_temp instanceof GsmCust ) {
	            GsmCust customer11 = (GsmCust) obj_temp ;
	            String gsm_no = customer11.Gsm_no ; 
	            
                sql = " SELECT 															";
                sql += " a.Cust_id   ,                      ";
                sql += " b.Gsm_no     ,      								";
                sql += " b.Serial_no   ,       							";
                sql += " b.Sim_id       ,      							";
                sql += " b.Hold_card_id  ,     							";
                sql += " b.Idd            ,    							";	
                sql += " b.Roaming         ,   							";
                sql += " Password           ,								";	
                sql += " b.Status           ,  							";
                					      
                sql += " to_char(b.Join_date,'yyyy-mm-dd'),  ";
                sql += " a.User_name        ,                ";
                sql += " b.User_type        ,                ";
                sql += " b.Cust_type        ,                ";
                sql += " a.Location_type    ,                ";
                sql += " b.Open_type        ,                ";
                sql += " a.Zipcode          ,                ";
                sql += " a.Address          ,                ";
                sql += " a.Cert_no          ,                ";
                sql += " a.Cert_add         ,                ";
                                   
                sql += " a.Tele             ,  							 ";	
                sql += " a.Contactor        ,  		   				 ";
                sql += " b.Club_card_no     ,          ";
                sql += " a.Guarantor        ,  				 ";
                sql += " a.Grt_cert_no      ,          ";
                sql += " a.Grt_address      ,          ";
                sql += " a.Grt_tele         ,          ";
                sql += " a.Autopay_bank     ,          ";
                sql += "  a.Autopay_bank_account ,		 ";
                sql += " a.Autopay_com       ,         ";
                                  
                sql += " a.Autopay_code	    ,  				 ";
                sql += " b.Ensure_com_id    ,          ";
                sql += " to_char(b.Ensure_date,'yyyy-mm-dd')      ,          ";
                sql += " b.Open_opr         ,          ";
                sql += " b.Open_site        ,          ";
                sql += " to_char(b.Open_date,'yyyy-mm-dd')        ,          ";
                sql += " b.Modi_opr         ,          ";
                sql += " to_char(b.Modi_date,'yyyy-mm-dd')        ,          ";
                sql += " a.Limit_amount     ,          ";
                sql += " a.Balance          ,          ";
                                   
                sql += " a.Assure_amount    ,  				 ";
                sql += " a.Unuse_amount     ,          ";
                sql += " a.Ext_day          ,          ";
                sql += " to_char(b.Stop_date,'yyyy-mm-dd')        ,          ";
                sql += " b.Call_display     ,          ";
                sql += " b.Call_confine     ,          ";
                sql += " b.Call_forward     ,          ";
                sql += " b.Call_wait        ,          ";
                sql += " b.Call_three       ,          ";
                sql += " b.Call_meeting     ,          ";
                                   
                sql += " b.Call_cal        ,   				 ";
                sql += " b.Call_data       ,           ";
                sql += " b.Call_shortnews   ,          ";
                sql += " b.Call_fax         ,          ";
                sql += " b.Call_voice       ,          ";
                sql += " b.Memo             ,          ";
                sql += " a.Autopay_flag     ,          ";
                sql += " a.Guarant_amount   ,          ";
                sql += " a.Vms_flag         ,          ";
                sql += " b.Call_wap         ,          ";
                                   
                sql += " b.Call_broadcast    , 				 ";
                sql += " a.Agreement_no      ,         ";
                sql += " to_char(a.ACCOUNT_DUE_DATE,'yyyy-mm-dd')";

                sql += " FROM MVNO_CUST a,GSM_CUST b	";

                sql += " WHERE a.cust_id = b.cust_id 	  ";
                sql += " and b.gsm_no = '" + gsm_no + "'";
	            
	            GsmCust customer = new GsmCust();                                                                              
	            ResultSet result = this.DBSelect(con, sql);
	            
	            if(result.next()){
	            	
                    customer.Cust_id    = 	result.getString(1);
                    customer.Gsm_no     = 	result.getString(2);
                    customer.Serial_no  = 	result.getString(3);
                    customer.Sim_id     = 	result.getString(4);
                    customer.Hold_card_id = result.getString(5);
                    customer.Idd        = 	result.getString(6);
                    customer.Roaming    = 	result.getString(7);
                    customer.Password   = 	result.getString(8);
                    customer.Status     = 	result.getString(9);
                    		     						        
                    customer.Join_date  = 			result.getString(10);
                    customer.User_name  = 			result.getString(11);
                    customer.User_type  = 			result.getString(12);
                    customer.Cust_type  = 			result.getString(13);
                    customer.Location_type = 		result.getString(14);
                    customer.Open_type  = 			result.getString(15);
                    customer.Zipcode    = 			result.getString(16);
                    customer.Address    = 			result.getString(17);
                    customer.Cert_no    = 			result.getString(18);
                    customer.Cert_add   = 			result.getString(19);
                                                       
                    customer.Tele       = 				result.getString(20);
                    customer.Contactor  = 			   result.getString(21);
                    customer.Club_card_no = 		   result.getString(22);
                    customer.Guarantor    = 		   result.getString(23);
                    customer.Grt_cert_no  = 		   result.getString(24);
                    customer.Grt_address  = 		   result.getString(25);
                    customer.Grt_tele     = 		   result.getString(26);
                    customer.Autopay_bank = 		   result.getString(27);
                    customer.Autopay_bank_account = 	result.getString(28);
                    customer.Autopay_com    = 			result.getString(29);
                                                            
                    customer.Autopay_code	=       result.getString(30);
                    customer.Ensure_com_id  =       result.getString(31);
                    customer.Ensure_date   =        result.getString(32);
                    customer.Open_opr    =          result.getString(33);
                    customer.Open_site   =          result.getString(34);
                    customer.Open_date   =          result.getString(35);
                    customer.Modi_opr    =          result.getString(36);
                    customer.Modi_date   =          result.getString(37);
                    customer.Limit_amount   =       result.getString(38);
                    customer.Balance        =       result.getString(39);
                                                              
                    customer.Assure_amount  = result.getString(40);
                    customer.Unuse_amount   = result.getString(41);
                    customer.Ext_day      =   result.getString(42);
                    customer.Stop_date      = result.getString(43);
                    customer.Call_display   = result.getString(44);
                    customer.Call_confine   = result.getString(45);
                    customer.Call_forward   = result.getString(46);
                    customer.Call_wait      = result.getString(47);
                    customer.Call_three     = result.getString(48);
                    customer.Call_meeting   = result.getString(49);
                                                        
                    customer.Call_cal       = 		result.getString(50);
                    customer.Call_date      =     result.getString(51);
                    customer.Call_shortnews =     result.getString(52);
                    customer.Call_fax      =      result.getString(53);
                    customer.Call_voice    =      result.getString(54);
                    customer.Memo      =          result.getString(55);
                    customer.Autopay_flag =       result.getString(56);
                    customer.Guarant_amount  =    result.getString(57);
                    customer.Vms_flag        =    result.getString(58);
                    customer.Call_wap        =    result.getString(59);
                                              
                    customer.Call_broadcast   = result.getString(60);
                    customer.Agreement_no     = result.getString(61);
                    customer.Account_due_date = result.getString(62);
                    
                    v_Return.addElement(customer);
	            }  
	            if(result != null){
	                result.close();
	                result = null;
	            }
	            
	                                                      
	        }                                             
	                                                      
	                                                      
	    }                                                 
	        
		return v_Return;
	}
	
	
	
	
	
	
	
	/**
	    描述：取得交费的客户信息。
	    @param obj ctGsmTranobj <br>
	           con Connection 数据库连接对象。
	    @return GsmCust 对象结果集
	    @exception SQLException
	    @since 2001-12-10
	 */
	public ctGsmTranobj getFeeCust(ctGsmTranobj obj)
	    throws RemoteException
	{
	     
	    Connection con = null;	   
	   
	    ctGsmTranobj returnValue = new ctGsmTranobj();
	    
	    	    
	    Vector V_Customer = obj.V_GsmCust;
	    int v_size = V_Customer.size();
	    
	    /*GsmCust gsm_Customer = (GsmCust) V_Customer.get(0);
	    GsmFee gsm_fee = new GsmFee(); 
	    
	    int gsm_cust_type = super.getGSM_Type(gsm_Customer.Gsm_no);
	    
	    if(gsm_cust_type != super.GSM_CM){
	      if(gsm_cust_type == super.GSM_CHINA_MOBILE){
	    	    gsm_Customer.User_name = "中国移动用户";
	    	    gsm_fee.fee_type="中国移动话费";
	    	}else if(gsm_cust_type == super.GSM_UNION){
	    	    gsm_Customer.User_name = "中国联通用户";
	    	    gsm_fee.fee_type="中国联通话费";
	    	}
	    	gsm_fee.fee_amount="0";
	    	gsm_Customer.Sim_id = "00";
	    	gsm_Customer.Serial_no = "DD";
	    	returnValue.V_GsmCust.add(gsm_Customer);
	    	returnValue.V_GsmFee.add(gsm_fee);	    	
        returnValue.i_result = CM_OK;
        return returnValue;
	    }*/
	    
	  try{ 
	    con = this.getConnection();	      
	    for(int i = 0 ;i<v_size;i++){
	      
	        Object obj_temp = V_Customer.get(i);
	       
	        if(obj_temp instanceof GsmCust ) {
	           GsmCust customer11 = (GsmCust) obj_temp ;	           
	           String gsm_no = customer11.Gsm_no ; 
	           //String ifreal=customer11.Memo;
	                 
	        
	           String sql="select sum(nvl(d.amount,0)),m.cust_id,nvl(m.unuse_amount,0) from mvno_cust m, debit_note d"
	           +" where m.cust_id=d.cust_id and d.settle_flag='N' "   // and m.gsm_no='13809898341'
	           +"  and m.gsm_no='" + gsm_no + "'"
	           +"  group by m.cust_id,m.unuse_amount" ;
                        
             log("the getFeecust sql is  "+sql); 
	            
	            GsmCust customer = new GsmCust();  
	            
	            ResultSet result = this.DBSelect(con, sql);
	         
	            if(result == null){
	                result.close();
	                con.rollback();
	                returnValue.i_result = CM_ERROR;
                  returnValue.ST_ErrorMsg= CM_getSysMsg("GSM09");	
                  return returnValue;
	            }
	            
	            
	            while(result.next()){
            
                    customer.Cust_id        = 	result.getString(2);
                    log("111111"+customer.Cust_id);
                    customer.Gsm_no         =   gsm_no;
                    log("222222"+customer.Gsm_no );                    
                    customer.Unuse_amount   = 	result.getString(1);
                    log("333333"+customer.Unuse_amount );
                    
                    customer.Balance        =   result.getString(3);
                    log("444444"+customer.Balance );
           	        returnValue.V_GsmCust.add(customer);
           	        returnValue.i_result = CM_OK;
           	   }
           	   
   	   
           	 String sql8="select amount,to_char(d.debit_date,'yyyy.mm') from debit_note d"
	           +" where   d.settle_flag = 'N'  "   // and m.gsm_no='13809898341'
	           +"  and  d.cust_id ='" + customer.Cust_id + "'"
	           +"  order by d.debit_date";
             
             
             log("the getFeecust sql8 is  "+sql8);    
	            
	            ResultSet result8 = this.DBSelect(con, sql8);
	         
	            if(result8 == null){
	                result8.close();
	                con.rollback();
	                returnValue.i_result = CM_ERROR;
                  returnValue.ST_ErrorMsg= CM_getSysMsg("GSM09");	
                  return returnValue;
	            }
	            
	            
	            while(result8.next()){
	                  GsmFee gsmfee = new GsmFee(); 
                    gsmfee.fee_type      = 	result8.getString(2);
                    log("111111 fee_type   = "+gsmfee.fee_type);
                    gsmfee.fee_amount     =  result8.getString(1);
                    log("222222 fee_amount = "+ gsmfee.fee_amount );                    
                    
           	        returnValue.V_GsmFee.add(gsmfee);
           	        returnValue.i_result = CM_OK;
           	   }  
           	   
           	   
           	   
	        }                                             
	    }
	  }
	catch(SQLException e)
			{
	     e.printStackTrace();
			 returnValue.i_result = CM_ERROR;
       returnValue.ST_ErrorMsg= CM_getSysMsg("GSM09");	
       return returnValue;
			}finally {
	        try {
	            if(con!=null){
	                con.close();
	                con = null;
	              }
	            }catch(Exception e) { }
	    }
	    log("===============AAAAAAA");
		return returnValue;
}	
		
	
	
	
	
	
	
	
	
	
	/**
	    描述：取得实时交费的客户信息。
	    @param obj ctGsmTranobj <br>
	           con Connection 数据库连接对象。
	    @return GsmCust 对象结果集
	    @exception SQLException
	    @since 2001-12-10
	 */
	public ctGsmTranobj getRealFeeCust(ctGsmTranobj obj,String fee_month)
	    throws RemoteException
	{
	     
	    Connection con = null;	   
	   
	    ctGsmTranobj returnValue = new ctGsmTranobj();
	    
	    	    
	    Vector V_Customer = obj.V_GsmCust;
	    int v_size = V_Customer.size();
	    
	    /*GsmCust gsm_Customer = (GsmCust) V_Customer.get(0);
	    GsmFee gsm_fee = new GsmFee(); 
	    int gsm_cust_type = super.getGSM_Type(gsm_Customer.Gsm_no);
	    
	    if(gsm_cust_type != super.GSM_CM){
	      if(gsm_cust_type == super.GSM_CHINA_MOBILE){
	    	    gsm_Customer.User_name = "中国移动用户";
	    	    gsm_fee.fee_type="中国移动实时话费";	    	    
	    	}else if(gsm_cust_type == super.GSM_UNION){
	    	    gsm_Customer.User_name = "中国联通用户";
	    	    gsm_fee.fee_type="中国联通实时话费";	 
	    	}
	   	 gsm_fee.fee_amount="0";
	    	gsm_Customer.Sim_id = "00";
	    	gsm_Customer.Serial_no = "DD";
	    	returnValue.V_GsmCust.add(gsm_Customer);
	     	returnValue.V_GsmFee.add(gsm_fee);
        returnValue.i_result = CM_OK;
        return returnValue;
	    }*/
	    
	  try{ 
	    con = this.getConnection();	      
	    for(int i = 0 ;i<v_size;i++){
	      
	        Object obj_temp = V_Customer.get(i);
	       
	        if(obj_temp instanceof GsmCust ) {
	           GsmCust customer11 = (GsmCust) obj_temp ;	           
	           String gsm_no = customer11.Gsm_no ; 
	           
	           String sql="select cust_id,user_name  from mvno_cust "
	           +"where gsm_no='"+gsm_no+"'";  
	           
             log("the getRealFeecust sql is  "+sql); 
	          
	            ResultSet result = this.DBSelect(con, sql);
	         
	            if(result == null){
	                result.close();
	                con.rollback();
	                returnValue.i_result = CM_ERROR;
                  returnValue.ST_ErrorMsg= CM_getSysMsg("GSM09");	
                  return returnValue;
	            }
	            
	            
	            
	            
	            
	            GsmCust customer = new GsmCust();         
	            GsmFee gsmfee = new GsmFee(); 	            
	            while(result.next()){
            
                    customer.Cust_id        = 	result.getString(1);
                    log("111111"+customer.Cust_id);
                    customer.Gsm_no         =   gsm_no;
                    log("222222"+customer.Gsm_no );  
                    
                    customer.User_name   = 	result.getString(2);
                    log("333333"+customer.User_name );                                      
           	      
           	   }
           	   
                 
              String sql88="SELECT (nvl(sum(fee),0) - nvl(sum(pay_fee),0)),assure_amount "
	            + "FROM temp_larfee "
              + "WHERE cust_id ='"+ customer.Cust_id+"'"
              + " AND fee_month ='"+ fee_month+"'"
              + " AND  NVL(settle_flag,' ') <> 'Y'"
              + " group by assure_amount "; 
     
	           
              log("the getRealFeecust sql88 is  "+sql88); 
	          
	            ResultSet result88 = this.DBSelect(con, sql88);
	         
	            if(result88 == null){
	                result88.close();
	                con.rollback();
	                returnValue.i_result = CM_ERROR;
                  returnValue.ST_ErrorMsg= CM_getSysMsg("GSM09");	
                  return returnValue;
	            }
                    
                   
                   
               while(result88.next()){     
                    customer.Limit_amount =   result88.getString(2);
                    log("444444"+ customer.Limit_amount );
                    
                    
                    gsmfee.fee_type      = 	"实时话费";
                    log("111111 fee_type   = "+gsmfee.fee_type);
                    
                    gsmfee.fee_amount     =  result88.getString(1);
                    log("222222 fee_amount = "+ gsmfee.fee_amount );                    	   
           	        
           	        returnValue.V_GsmFee.add(gsmfee);
           	        returnValue.V_GsmCust.add(customer);
           	        returnValue.i_result = CM_OK;           	   
           	   
           	   } 
           	   
           	   
	        }                                             
	    }
	  }
	catch(SQLException e)
			{
	     e.printStackTrace();
			 returnValue.i_result = CM_ERROR;
       returnValue.ST_ErrorMsg= CM_getSysMsg("GSM09");	
       return returnValue;
			}finally {
	        try {
	            if(con!=null){
	                con.close();
	                con = null;
	              }
	            }catch(Exception e) { }
	    }
	    log("===============AAAAAAA");
		return returnValue;
}	
	
	
	
	
	
	
	
	
	
	/**
	    描述：设置交费的客户信息。
	    @param obj ctGsmTranobj <br>
	           con Connection 数据库连接对象。
	    @return GsmCust 对象结果集
	    @exception SQLException
	    @since 2001-12-10
	 */
	public ctGsmTranobj setFeeCust(ctGsmTranobj obj)
	    throws RemoteException
	{
	     
	    Connection con = null;	   
	   
	    ctGsmTranobj returnValue = new ctGsmTranobj();
	    
	    	    
	    Vector V_Customer = obj.V_GsmCust;
	    Vector V_Fee=obj.V_GsmFee;
	    
	    int v_size = V_Customer.size();
	    //此处判断无效
	    GsmCust gsm_Customer = (GsmCust) V_Customer.get(0);	    
	    int gsm_cust_type = super.getGSM_Type(gsm_Customer.Gsm_no);
	    
	    if(gsm_cust_type != super.GSM_CM){
	      if(gsm_cust_type == super.GSM_CHINA_MOBILE){
	    	    gsm_Customer.User_name = "中国移动用户";    
	    	}else if(gsm_cust_type == super.GSM_UNION){
	    	    gsm_Customer.User_name = "中国联通用户";
	    	}
	    	gsm_Customer.Sim_id = "00";
	    	gsm_Customer.Serial_no = "DD";
	    	returnValue.V_GsmCust.add(gsm_Customer);
        returnValue.i_result = CM_OK;
        return returnValue;
	    }
	    
	  try{ 
	    con = this.getConnection();	      
	    for(int i = 0 ;i<v_size;i++){
	      
	       Object obj_temp = V_Customer.get(i);
	       Float F_tmp=new Float(0.00);
	       float fee_sum=F_tmp.floatValue();      
	       
	       for(int j = 0 ;j<V_Fee.size();j++){
	           GsmFee fee11=new GsmFee();	          
	           fee11 = (GsmFee)V_Fee.get(j);
	           String ST_Fdata1=fee11.fee_amount;
	           String ST_Fdata2=fee11.fee_discount;
	           log("fee amount="+ST_Fdata1+"||fee_discount="+ST_Fdata2);
	           Float s1=(ST_Fdata1 != null) ? new Float(ST_Fdata1) : new Float(0.00);
	           Float s2=(ST_Fdata2 != null) ? new Float(ST_Fdata2) : new Float(0.00);
	           log("ST_Fdata1 ="+ST_Fdata1+"||ST_Fdata2="+ST_Fdata2);
	           fee_sum=fee_sum+(s1.floatValue()-s2.floatValue());	          
	          }
	       	
	       	
	       	
	       	
	        if(obj_temp instanceof GsmCust ) {
	           GsmCust customer11 = (GsmCust) obj_temp ;          

	           String gsm_no = customer11.Gsm_no ; 
	           String cust_id= customer11.Cust_id ;
	           Float F_fee=new Float(fee_sum);
	           String fee_amount=F_fee.toString();
	           
             log("the fee_amount  is   "+fee_amount); 
	           
	           
	           String sql="insert into tmp_receipt(receipt_no,cust_id,pay_type,amount,flag,tran_date,tran_site,opr) "
	           +" values(gsm_receipt_no_seq.nextval,"
	           +"'"+cust_id+"',"
	           +"'C',"
	           + fee_amount +",'C',sysdate,'CMC','CMC') ";   // and m.gsm_no='13809898341'
	          
             
             log("the setFeecust sql is  "+sql); 
	            
	           GsmCust customer = new GsmCust();  
	            
	           int  result = this.DBExecute(con, sql);
	         
	           if(result != CM_OK){
	                //int del=this.deleteFeeCust(con,receipt_no);
	                //if (del!=CM_OK){
	                //returnValue.i_result = CM_ERROR;
                  //returnValue.ST_ErrorMsg="删除交费失败!!!";	
                  //return returnValue;
	                //}
	                con.rollback();
	                returnValue.i_result = CM_ERROR;
                  returnValue.ST_ErrorMsg= CM_getSysMsg("GSM09");	
                  return returnValue;
	           }
	            
	      	      
	                
            String sql8 = "sp_gsm_receipt(?,?,?)";
            
            CallableStatement CS_Cstate = this.Callproc(con, sql8);
            CS_Cstate.setString(1, cust_id);
            CS_Cstate.registerOutParameter(2,java.sql.Types.INTEGER);
		    		CS_Cstate.registerOutParameter(3,java.sql.Types.VARCHAR);
            
            CS_Cstate.execute();
            
            returnValue.i_result = CS_Cstate.getInt(2);            
						returnValue.ST_ErrorMsg = CS_Cstate.getString(3);
						
            log("the returnValue.i_result  is  "+ returnValue.i_result); 
            log("the returnValue.ST_ErrorMsg  is  "+	returnValue.ST_ErrorMsg); 
            
            log("the setFeecust sql8 is  "+sql8); 
            
            
	          if( returnValue.i_result!=CM_OK){
	                con.rollback();
	                returnValue.i_result = CM_ERROR;
                  return returnValue;
	          }
	          
	          con.commit();
           	   
	        }                                             
	    	}
	  }
	catch(SQLException e)
			{
	     e.printStackTrace();
			 returnValue.i_result = CM_ERROR;
       returnValue.ST_ErrorMsg= CM_getSysMsg("GSM09");	
       return returnValue;
			}finally {
	        try {
	            if(con!=null){
	                con.close();
	                con = null;
	              }
	            }catch(Exception e) { }
	    }
	    log("===============AAAAAAA");
		return returnValue;
}	
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	/**
	    描述：设置实时交费的客户信息。
	    @param obj ctGsmTranobj <br>
	           con Connection 数据库连接对象
	    @return GsmCust 对象结果集
	    @exception SQLException
	    @since 2001-12-10
	 */
	public ctGsmTranobj setRealFeeCust(ctGsmTranobj obj)
	    throws RemoteException
	{
	     
	    Connection con = null;	   
	   
	    ctGsmTranobj returnValue = new ctGsmTranobj();
	    
	    	    
	    Vector V_Customer = obj.V_GsmCust;
	    Vector V_Fee=obj.V_GsmFee;
	    
	    int v_size = V_Customer.size();
	     //此处判断无效
	    GsmCust gsm_Customer = (GsmCust) V_Customer.get(0);	    
	    int gsm_cust_type = super.getGSM_Type(gsm_Customer.Gsm_no);
	    
	    if(gsm_cust_type != super.GSM_CM){
	      if(gsm_cust_type == super.GSM_CHINA_MOBILE){
	    	    gsm_Customer.User_name = "中国移动用户";    
	    	}else if(gsm_cust_type == super.GSM_UNION){
	    	    gsm_Customer.User_name = "中国联通用户";
	    	}
	    	gsm_Customer.Sim_id = "00";
	    	gsm_Customer.Serial_no = "DD";
	    	returnValue.V_GsmCust.add(gsm_Customer);
        returnValue.i_result = CM_OK;
        return returnValue;
	    }
	    
	  try{ 
	    con = this.getConnection();	      
	    for(int i = 0 ;i<v_size;i++){
	      
	       Object obj_temp = V_Customer.get(i);
	       Float F_tmp=new Float(0.00);
	       float fee_sum=F_tmp.floatValue();      
	       
	       for(int j = 0 ;j<V_Fee.size();j++){
	           GsmFee fee11=new GsmFee();	          
	           fee11 = (GsmFee)V_Fee.get(j);
	           String ST_Fdata1=fee11.fee_amount;
	           String ST_Fdata2=fee11.fee_discount;
	           log("fee amount="+ST_Fdata1+"||fee_discount="+ST_Fdata2);
	           Float s1=(ST_Fdata1 != null) ? new Float(ST_Fdata1) : new Float(0.00);
	           Float s2=(ST_Fdata2 != null) ? new Float(ST_Fdata2) : new Float(0.00);
	           fee_sum=fee_sum+(s1.floatValue()-s2.floatValue());	          
	          }
	       	
	       	
	       	
	       	
	        if(obj_temp instanceof GsmCust ) {
	           GsmCust customer11 = (GsmCust) obj_temp ;      
	           String gsm_no = customer11.Gsm_no ; 
	           String cust_id= customer11.Cust_id ;
	           String fee_mon= customer11.Memo ;
	           
	           Float F_fee=new Float(fee_sum);
	           float  fee_amount=F_fee.floatValue();
	           
             log("the fee_amount  is   "+fee_amount); 
	           
	                
            String sql8 = "sp_gsm_realfee(?,?,?,?,?,?,?,?,?,?)";
            
            CallableStatement CS_Cstate = this.Callproc(con, sql8);
            log("KKKKKKKKKKKKKKKKKKKKKKKK1");
           
            CS_Cstate.setString(1, cust_id);
            log("KKKKKKKKKKKKKKKKKKKKKKKK2");
           
            CS_Cstate.setString(2, "CMC");
            CS_Cstate.setString(3, "CMC");
            log("KKKKKKKKKKKKKKKKKKKKKKKK3");
            CS_Cstate.setString(4, fee_mon); 
            CS_Cstate.setFloat(5, fee_amount);
            CS_Cstate.setString(6, "InvCMC");
            CS_Cstate.setString(7, " ");//受GSM系统影响
            CS_Cstate.setString(8, " ");//受GSM系统影响
           
            log("KKKKKKKKKKKKKKKKKKKKKKKK4");
            
            CS_Cstate.registerOutParameter(9,java.sql.Types.INTEGER);
		    		CS_Cstate.registerOutParameter(10,java.sql.Types.VARCHAR);
            
            CS_Cstate.execute();
            log("KKKKKKKKKKKKKKKKKKKKKKKK5");
            
            returnValue.i_result = CS_Cstate.getInt(9);            
						returnValue.ST_ErrorMsg = CS_Cstate.getString(10);
						
            log("the returnValue.i_result  is  "+ returnValue.i_result); 
            log("the returnValue.ST_ErrorMsg  is  "+	returnValue.ST_ErrorMsg); 
            
            log("the getFeecust sql8 is  "+sql8); 
            
            
	          if( returnValue.i_result!=CM_OK){
	                con.rollback();
	                returnValue.i_result = CM_ERROR;
                  return returnValue;
	          }
	          
	          con.commit();
	          
	        }                                             
	    	}
	  }
	catch(SQLException e)
			{
	     e.printStackTrace();
			 returnValue.i_result = CM_ERROR;
       returnValue.ST_ErrorMsg= CM_getSysMsg("GSM09");	
       return returnValue;
			}finally {
	        try {
	            if(con!=null){
	                con.close();
	                con = null;
	              }
	            }catch(Exception e) { }
	    }
	    log("===============AAAAAAA");
		return returnValue;
}	
		
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	//取得客户费用信息。
	
	public  ctGsmTranobj getGsmFeeInfo(ctGsmTranobj obj,int model) // model=0 普通费用 .model=1 实时话费
	throws RemoteException
	{
	    log("-------------------------------Begin Ejb Method 3 ------------");
	    ctGsmTranobj returnValue = new ctGsmTranobj();
	    Connection con = null;
	    try {
	    con = this.getConnection();
	    
	    
	    Vector v_Customer = getCustInfo(obj,con); 
	    int v_size = v_Customer.size();
	    if(v_size <=0){
	       returnValue.i_result = CM_ERROR;
	       //returnValue.ST_ErrorMsg = "ErROR:没有找到该客户！！";
	       returnValue.ST_ErrorMsg= CM_getSysMsg("GSM09");
	       return returnValue;
	    }
	    GsmCust customer = (GsmCust)v_Customer.get(0);
	    
	    returnValue.V_GsmCust.add(customer);
	    
	    int gsm_cust_type = super.getGSM_Type(customer.Gsm_no);
	    if(gsm_cust_type != super.GSM_CM){
	        if(gsm_cust_type == super.GSM_CHINA_MOBILE){
	    	    //gsm_Customer.User_name = "中国移动用户";    
	    	    GsmFee fee_info = new GsmFee();
	    	    fee_info.fee_amount = "";
	            fee_info.fee_type = "GSMG00CMB001";
	            fee_info.fee_name = "中国移动-费用项目";
	            returnValue.V_GsmFee.add(fee_info);
	    	}else if(gsm_cust_type == super.GSM_UNION){
	    	    GsmFee fee_info = new GsmFee();
	    	    fee_info.fee_amount = "";
	            fee_info.fee_type = "GSMG00CUT001";
	            fee_info.fee_name = "中国联通-费用项目";
	            returnValue.V_GsmFee.add(fee_info);
	    	}
	    }else {
	        
	        
	       /*         
	       for(int i = 0;i<4;i++){
	            GsmFee fee_info = new GsmFee();
	            fee_info.fee_amount = "50.00";
	            fee_info.fee_type = "GSMG00CM0001";
	            fee_info.fee_name = "费用项目-" + i;
    	        
	            returnValue.V_GsmFee.add(fee_info);
	        }*/
	    }
	 
	    returnValue.i_result = CM_OK;
	    returnValue.ST_ErrorMsg = "";
  
	    }catch(Exception e) {
	        e.printStackTrace();
	        returnValue.i_result = CM_ERROR;
	        //returnValue.ST_ErrorMsg = "发生异常！！！";
	        returnValue.ST_ErrorMsg= CM_getSysMsg("GSM10");
	        
	    } finally {
	        try {
	            if(con!=null){
	                con.close();
	                con = null;
	            }
	        }catch(Exception e) { }
	    }
	    log("-------------------------------End of  Ejb Method 3 ------------");
	    return returnValue;
	}
	
	//处理客户交费操作	
	public  ctGsmTranobj setGsmFeeInfo(ctGsmTranobj obj,int model) //GSM异动业务。 model=0 普通费用 .model=1 实时话费
	throws RemoteException
	{   
	    ctGsmTranobj temp_obj = obj;
	    Vector v_temp = temp_obj.V_GsmCust;
	    int v_size = v_temp.size();
	    for(int i=0;i<v_size;i++){
	       Object obj_temp = (Object) v_temp.get(i);
	       if( obj_temp instanceof GsmCust ){
	            GsmCust temp_customer = (GsmCust) obj_temp ;
	            this.displayCustInfo(temp_customer);
	       }
	    }
	    
	    v_temp = temp_obj.V_GsmFee;
	    v_size = v_temp.size();
	    for (int i = 0 ;i < v_size ;i++) {
	       Object obj_temp = (Object) v_temp.get(i);
	       if( obj_temp instanceof GsmFee ){
	            GsmFee temp_fee = (GsmFee) obj_temp ;
	            this.displayFeeInfo(temp_fee);
	       }
	        
	    }
	    temp_obj.i_result = 0 ;
	    return temp_obj;
	}
	/**
	    描述：处理GSM 异动业务1:插入临时表 2：产生费用的存储过程 3:修改折扣 4:提交异动  5：交费
	 */
	public  ctGsmTranobj gsmOpertor(ctGsmTranobj obj)
	throws RemoteException
	{
	    
	    log("-------------------------------Begin Ejb Method gsmOpertor begin ------------");
	    
	    Connection con = null;	   
	   
	    ctGsmTranobj returnValue = new ctGsmTranobj();
	    
	    	    
	    Vector V_Customer = obj.V_GsmCust;
	    Vector V_Fee=obj.V_GsmFee;
	    Vector V_Opr=obj.V_GsmOpr;
	    
	    int v_size = V_Customer.size();
	     //此处判断无效
	    GsmCust gsm_Customer = (GsmCust) V_Customer.get(0);
	    	    	    
	  
	    	    
	    int gsm_cust_type = super.getGSM_Type(gsm_Customer.Gsm_no);
	    
	    if(gsm_cust_type != super.GSM_CM){
	      if(gsm_cust_type == super.GSM_CHINA_MOBILE){
	    	    gsm_Customer.User_name = "中国移动用户";    
	    	}else if(gsm_cust_type == super.GSM_UNION){
	    	    gsm_Customer.User_name = "中国联通用户";
	    	}
	    	gsm_Customer.Sim_id = "00";
	    	gsm_Customer.Serial_no = "DD";
	    	returnValue.V_GsmCust.add(gsm_Customer);
        returnValue.i_result = CM_OK;
        return returnValue;
	    }
	    
	  try{ 
	    con = this.getConnection();
      log("111111111111111111"); 
	    	      
	    for(int i = 0 ;i<v_size;i++){
	      
	       Object obj_temp = V_Customer.get(i);
	             	
	       	
	        if(obj_temp instanceof GsmCust ) {
	          
	          
	           GsmCust customer11 = (GsmCust) obj_temp ;          
             log("22222222222222222"); 
                
	           String gsm_no = customer11.Gsm_no ; 
	           String cust_id= customer11.Cust_id ;
	           String sql="";        
	           
	           for(int j = 0 ;j<V_Opr.size();j++){

	           		 GsmFee gsm_fee=(GsmFee)V_Fee.get(j);
	           		 GsmOpr gsm_opr=(GsmOpr)V_Opr.get(j);	           		 
	           		 
	           		 String dyid=(String)gsm_opr.opr_code;
	           		 log("dyid dyid dyid  is is ==="+dyid); 
	               String debit_id="";
	               
                 log("33333333333333333333"); 
	               
	           		 if (dyid==null){
	           		       returnValue.i_result = CM_ERROR;
                       returnValue.ST_ErrorMsg= "对应出错!!!";
                       return returnValue;
	           		    } else if (dyid.equals("28") || dyid.equals("29")){
	           		            sql="INSERT INTO TMP_GSM_CUST (CUST_ID, sim_id) "
	                          +" values("
	                          +"'"+cust_id+"',"	                         
	                          +"'"+gsm_opr.new_id +"')";
	           		      }else if (dyid.equals("24")){
	           		            sql="INSERT INTO TMP_GSM_CUST (CUST_ID, gsm_no) "
	                          +" values("
	                          +"'"+cust_id+"',"	                         
	                          +"'"+gsm_opr.new_id+"')";
	           		        }else{
	            ctGsmTranobj  ctQryGsmTranobj_rst = (ctGsmTranobj)this.setFeeCust(obj);
    	        
    	        if (ctQryGsmTranobj_rst.i_result!=CM_OK){
    	                con.rollback();
	                    returnValue.i_result = CM_ERROR;
	                    returnValue.ST_ErrorMsg = "异动交费失败!!!";	                    
                      return returnValue;
    	         }
	             log("YD YD YD YD YD 000"); 
	             return   ctQryGsmTranobj_rst;
	             
	           		            }                 
              
                 
                 log("the gsmOpertor sql is  "+sql); 
	               
	               
	               
	              // GsmCust customer = new GsmCust();  
	                
	               int  result = this.DBExecute(con, sql);
	             
	               if(result != CM_OK){
	                    
	                    int del=this.deletegsmOpertor(con,cust_id);
	                    
	                    if (del!=CM_OK){
	                           returnValue.i_result = CM_ERROR;
                             returnValue.ST_ErrorMsg="删除异动失败!!!";	
                             return returnValue;
	                    }
	                    
	                    con.rollback();
	                    returnValue.i_result = CM_ERROR;
                      returnValue.ST_ErrorMsg= "执行INSERT出错!!!";	
                      return returnValue;
	               }
	                
	      	          
	                    
                String sql8 = "sp_gsm_modify_price(?,?,?,?,?,?)";
                
                CallableStatement CS_Cstate = this.Callproc(con, sql8);
                CS_Cstate.setString(1, dyid);
                CS_Cstate.setString(2, "CMC");
                CS_Cstate.setString(3, cust_id);
                
		    				CS_Cstate.registerOutParameter(4,java.sql.Types.VARCHAR);
                CS_Cstate.registerOutParameter(5,java.sql.Types.INTEGER);
		    				CS_Cstate.registerOutParameter(6,java.sql.Types.VARCHAR);
                
                CS_Cstate.execute();
                
                debit_id=CS_Cstate.getString(4);
                returnValue.i_result = CS_Cstate.getInt(5);            
								returnValue.ST_ErrorMsg = CS_Cstate.getString(6);
								
                
                log("the debit_id  is  "+ debit_id); 
                log("the returnValue.i_result  is  "+ returnValue.i_result); 
                log("the returnValue.ST_ErrorMsg  is  "+	returnValue.ST_ErrorMsg); 
                
                log("the getFeecust sql8 is  "+sql8); 
                
                
	              if( returnValue.i_result!=CM_OK){
	                    con.rollback();
	                    returnValue.i_result = CM_ERROR;
	                    //returnValue.ST_ErrorMsg = "调用SP1失败!!!";
                      return returnValue;
	              }
	              
	            
	              if(this.updateDiscount(con,debit_id,V_Fee)!=CM_OK){
	                  returnValue.i_result = CM_ERROR;
	                  returnValue.ST_ErrorMsg = "修改折扣金额失败！！";
	                  return returnValue;
	              }   
	              
	            
	              
	              String sql88 = "sp_gsm_modify_update(?,?,?,?,?,?,?)";
                
                CallableStatement CS_Cstate88 = this.Callproc(con, sql88);
                log("44444444444444444"); 
               
                CS_Cstate88.setString(1, cust_id);
                if (debit_id==null){
                    debit_id=" ";
                    } 
                log("55555555555555555555"+debit_id+"kkkk"); 
                  
                CS_Cstate88.setString(2, debit_id); //受GSM系统影响
                CS_Cstate88.setString(3, dyid);
                CS_Cstate88.setString(4, "CMC");
                CS_Cstate88.setString(5, "CMC");
                 log("666666666666666666666666"); 
               
                CS_Cstate88.registerOutParameter(6,java.sql.Types.INTEGER);
		    				CS_Cstate88.registerOutParameter(7,java.sql.Types.VARCHAR);
                log("777777777777777777777777"); 
                CS_Cstate88.execute();
                log("888888888888888888888888");  
                returnValue.i_result = CS_Cstate88.getInt(6);   
                
                
                          
								returnValue.ST_ErrorMsg = CS_Cstate88.getString(7);
                 log("HHHHHHHHHHHHHHHHHHHHHHHH"); 
                
                
                log("the returnValue.i_result  is  "+ returnValue.i_result); 
                log("the returnValue.ST_ErrorMsg  is  "+	returnValue.ST_ErrorMsg); 
                
                log("the getFeecust sql88 is  "+sql88); 
                
                
	              if( returnValue.i_result!=CM_OK){
	                    con.rollback();
	                    returnValue.i_result = CM_ERROR;
	                    //returnValue.ST_ErrorMsg = "调用SP2失败!!!";	                    
                      return returnValue;
	              }
	               log("9999999999999999999999999"); 
								
	            ctGsmTranobj  ctQryGsmTranobj_rst = (ctGsmTranobj)this.setFeeCust(obj);
    	        
    	        if (ctQryGsmTranobj_rst.i_result!=CM_OK){
    	                con.rollback();
	                    returnValue.i_result = CM_ERROR;
	                    returnValue.ST_ErrorMsg = "异动交费失败!!!";	                    
                      return returnValue;
    	         }
	              
	           log("000000000000000000000000000"); 
								
	              
	          }
	          con.commit();
	          log("-------------------------------End of  Ejb Method gsmOpertor finish ------------");
	        }                                             
	    	}
	  }
	catch(SQLException e)
			{
			  log("Error......djkfjdkfjdk");
	     e.printStackTrace();
			 returnValue.i_result = CM_ERROR;
       returnValue.ST_ErrorMsg="SQLException 抛出!!!";	
       return returnValue;
			}finally {
	        try {
	            if(con!=null){
	                con.close();
	                con = null;
	              }
	            }catch(Exception e) { }
	    }
	    log("===============BBBBBBB");
		return returnValue;
	
	}
	
	
	
	
	
	//系统生成号码
	public  ctQryMobileNumber generateMobileNumber(String b_numbers,String e_numbers)
	throws RemoteException{
	    log("-------------------------------Begin of  Ejb Method 0 ------------");
	    
	    ctQryMobileNumber returnValue = new ctQryMobileNumber();
	    Vector temp = new Vector();
	    for(int i = 0; i < 10 ;i++){
	        MobileNumber gsm_num = new MobileNumber();
	        gsm_num.setMobileNumber("139024301" + i);
	        gsm_num.setCharge("9" + i);
	        temp.add(gsm_num);
	    }
	    returnValue.V_MobileNumber = temp;
	    returnValue.i_result = CM_OK;
	    returnValue.ST_ErrorMsg = "";
	    log("-------------------------------End of  Ejb Method 0 ------------");
	    return returnValue;
	}
	// ---------------------------------------------------------------
	// private fields
	private SessionContext ctx;
	
	private void displayOprInfo(GsmOpr opr){
	    log(" New id : " + opr.new_id );
	    log(" New id : " +opr.old_id);
	    log(" New id : " +opr.opr_code);
	    
	    
	}
	//显示客户对象的信息。
	private void displayFeeInfo(GsmFee aFee) {
		    log(" fee_amount =" +    aFee.fee_amount);
		    log(" fee_discount =" +	 aFee.fee_discount);
		    log(" fee_discounter = " + aFee.fee_discounter);
		    log(" fee_name = " +    aFee.fee_name);
		    log(" fee_real_amount =" +	 aFee.fee_real_amount);
		    log(" fee_type = " + aFee.fee_type);
	}
	private void displayCustInfo(GsmCust customer) {
		
	    log(" Gsm_no = " +    customer.Gsm_no );
	    log(" Cust_id = " +	  customer.Cust_id								);
	    log(" Serial_no = " +    customer.Serial_no							);
	    log(" Sim_id= " +    customer.Sim_id   								);
	    log(" Hold_card_id = " +    customer.Hold_card_id             );
	    log("  Idd= " +    customer.Idd                               ); 
	    log(" Roaming = " +    customer.Roaming                       );
	    log(" Password = " +    customer.Password                     );
	    log(" Status = " +    customer.Status                         ); 
	    
	    
	    log(" User_name = " +         customer.User_name					);
	    log(" User_type = " +	      customer.User_type               );
	    log(" Cust_type= " +         customer.Cust_type               );
	    log(" Location_type = " +         customer.Location_type      );
	    log(" Open_type = " +         customer.Open_type              );
	    log(" Zipcode = " +         customer.Zipcode                  );
	    log(" Address = " +         customer.Address                  );
	    log(" Cert_no = " +         customer.Cert_no                  );
	    log(" Cert_add = " +         customer.Cert_add 				   );	
	    
	    
	    log(" Tele = " +         customer.Tele     							);
	    log(" Contactor = " +	      customer.Contactor               );
	    log(" Club_card_no  = " +         customer.Club_card_no       );
	    log(" Guarantor = " +         customer.Guarantor              );
	    log(" Grt_cert_no = " +         customer.Grt_cert_no          );
	    log(" Grt_address = " +         customer.Grt_address          );
	    log(" Grt_tele = " +         customer.Grt_tele     				);
	    log(" Autopay_bank = " +         customer.Autopay_bank        );
	    log(" Autopay_bank_account = " +         customer.Autopay_bank_account );
	    log(" Autopay_com = " +         customer.Autopay_com                   );
	    
	    log(" Autopay_code = " +	      customer.Autopay_code			);
	    log(" Ensure_com_id = " +         customer.Ensure_com_id      );
	    log(" Ensure_date = " +         customer.Ensure_date          );
	    log(" Open_opr= " +         customer.Open_opr                 );
	    log(" Open_site = " +         customer.Open_site              );
	    log(" Open_date = " +         customer.Open_date              );
	    log(" Modi_opr = " +         customer.Modi_opr                );
	    log(" Modi_date =  " +         customer.Modi_date             );
	    log(" Limit_amount = " +         customer.Limit_amount        ); 
	    log(" Balance = " +         customer.Balance                  );
	    
	    log(" Assure_amount = " +         customer.Assure_amount  		);	
	    log(" Unuse_amount = " +         customer.Unuse_amount        );
	    log(" Ext_day = " +         customer.Ext_day                  );
	    log(" Stop_date = " +         customer.Stop_date              );
	    log(" Call_display  = " +         customer.Call_display       );
	    log(" Call_confine = " +         customer.Call_confine        );
	    log(" Call_forward = " +         customer.Call_forward        );
	    log(" Call_wait = " +         customer.Call_wait              );
	    log(" Call_three = " +      customer.Call_three               );
	    log(" Call_meeting = " +      customer.Call_meeting           );
	                                
	    log(" Call_cal = " +         customer.Call_cal       			);
	    log(" Call_date = " +	      customer.Call_date               );
	    log(" Call_shortnews = " +         customer.Call_shortnews    );
	    log(" Call_fax = " +         customer.Call_fax                );
	    log(" Call_voice = " +         customer.Call_voice            );
	    log(" Memo = " +         customer.Memo                        );
	    log(" Autopay_flag = " +         customer.Autopay_flag        );
	    log(" Guarant_amount = " +         customer.Guarant_amount    );
	    log(" Vms_flag = " +         customer.Vms_flag                );
	    log(" Call_wap = " +         customer.Call_wap                );
	                             
	    log(" Call_broadcast = " +      customer.Call_broadcast   		);
	    log(" Agreement_no = " +      customer.Agreement_no           );
	    log(" Account_due_date = " +      customer.Account_due_date   );
	    
	}
	

	//处理开台业务  1:插入客户资料临时表 2:调用产生费用存储过程 3:修改折扣 4:提交真正客户资料 5:最后交费
	private int updateTempTable(Connection con ,GsmCust customer,Vector v_Gsm_fee){


	    ctGsmTranobj	ctQryGsmTranobj_con=new  	ctGsmTranobj();
	    Vector v_Gsm_cust=new Vector();
	    v_Gsm_cust.add(customer);
	    
	    ctQryGsmTranobj_con.V_GsmCust=v_Gsm_cust;
		  ctQryGsmTranobj_con.V_GsmFee=v_Gsm_fee;  
	    
	    
	    String cust_id = null;
	    String debit_id = null;
	    try {
	        
	        cust_id = this.getCust_ID(con);
	        customer.Cust_id  = cust_id;
	        
	        int returnValue = this.insertCustomer(con, customer);
          if(returnValue != CM_OK){
                
                return CM_ERROR;
          }
          
          
          
          
            String sql = "sp_mvno_open_price(?,?,?,?,?)";
            CallableStatement CS_Cstate = this.Callproc(con, sql);
            CS_Cstate.setString(1, cust_id);
            CS_Cstate.setString(2, "1100");
            CS_Cstate.registerOutParameter(3,java.sql.Types.VARCHAR);
		    		CS_Cstate.registerOutParameter(4,java.sql.Types.INTEGER);
		    		CS_Cstate.registerOutParameter(5,java.sql.Types.VARCHAR);
            CS_Cstate.execute();
            
            debit_id = CS_Cstate.getString(3);
            int i_RespCode = CS_Cstate.getInt(4);
            
						this.ST_Error_Msg = CS_Cstate.getString(5);
			
			log("=======  " + returnValue);
			log("=======  " + i_RespCode);
			
	        log(debit_id);
	        log(this.ST_Error_Msg);
	     
	        
	        if(i_RespCode ==CM_OK ){
	            if(this.updateDiscount(con,debit_id,v_Gsm_fee)!=CM_OK){
	                this.ST_Error_Msg = "修改折扣金额失败！！";
	                return CM_ERROR;
	                
	            }   
	            
	            
	            sql= "sp_mvno_open_update(?,?,?,?,?)";
	            CS_Cstate = this.Callproc(con, sql);
	            CS_Cstate.setString(1, cust_id);
	            CS_Cstate.setString(2, debit_id);;
              CS_Cstate.setString(3, "1100");
                
		          CS_Cstate.registerOutParameter(4,java.sql.Types.INTEGER);
		          CS_Cstate.registerOutParameter(5,java.sql.Types.VARCHAR);
              CS_Cstate.execute();
	            i_RespCode = CS_Cstate.getInt(4);
			        this.ST_Error_Msg = CS_Cstate.getString(5);    
	            
	            
	        }
	        log("LCG=======  " + i_RespCode);
	        //return i_RespCode;
    	    if (i_RespCode==CM_OK){
    	        
    	        ctGsmTranobj  ctQryGsmTranobj_rst = (ctGsmTranobj)this.setFeeCust(ctQryGsmTranobj_con);
    	        
    	        if (ctQryGsmTranobj_rst.i_result!=CM_OK){
    	            return CM_ERROR;
    	         }
    	      
    	    }else{
    	         return CM_ERROR;
    	    }
	        
	        
	    } catch(Exception e) {
	        e.printStackTrace();
	        return CM_ERROR;
	    } finally {
	        try {this.deleteTempCustomer(con, cust_id, debit_id);}catch(Exception e) {}
	    }
	    return CM_OK;
	}
	
	
	
	//修改折扣金额。
	private int updateDiscount(Connection con ,String debit_id,Vector v_Gsm_fee) 
	    throws SQLException 
	{
	    int returnValue = CM_ERROR;
	    int v_size = v_Gsm_fee.size();
	    for(int i=0;i<v_size;i++){
	        Object obj_temp = v_Gsm_fee.get(i);
	        if(obj_temp instanceof GsmFee){
	            GsmFee fee = (GsmFee) obj_temp;
	            this.displayFeeInfo(fee);
	            GsmFee gsm_fee = super.convertGsmFee(fee);
	            this.displayFeeInfo(fee);
	            String sql = "";
	            //float disc_amount = gsm_fee.fee_amount
	            sql += " UPDATE TMP_DEBIT_NOTE_DET ";
	            sql += " SET DISC_FEE = '" + gsm_fee.fee_discount + "'";
	            sql += " ,DISC_MAN = '" + gsm_fee.fee_discounter + "'";
	            //sql += " ,FEE = '" + gsm_fee.fee_real_amount + "'";
	            sql += " WHERE DEBIT_ID = '" + debit_id + "'";
	            sql += " AND FEE_TYPE = '" + gsm_fee.fee_type + "'";
	            returnValue = this.DBExecute(con, sql);
	            log("AAAAAAAAAAAAAAAAAAAA"+returnValue);
	            if (returnValue!=CM_OK){
	                  returnValue=CM_ERROR;
	            }
	        }
	    }
	    log("BBBBBBBBBBBBBBBBBBBBBBB"+returnValue);
	    return returnValue;
	}
	
	//删除临时表的数据
	private int deleteTempCustomer(Connection con,String cust_id,String debit_id) 
	    throws SQLException
	{
	    int returnValue = CM_ERROR;
	    String sql = " DELETE FROM TMP_DEBIT_NOTE_DET WHERE DEBIT_ID = '" + debit_id + "'" ;
	    returnValue = this.DBExecute(con, sql );
	    sql = " DELETE FROM TMP_GSM_CUST WHERE CUST_ID = '" + cust_id + "'" ;
	    returnValue = this.DBExecute(con, sql );
	    sql = " DELETE FROM TMP_MVNO_CUST WHERE CUST_ID = '" + cust_id + "'" ;
	    returnValue = this.DBExecute(con, sql );
	    sql = " DELETE FROM TMP_CSL_CUST WHERE CUST_ID = '" + cust_id + "'" ;
	    returnValue = this.DBExecute(con, sql );
	    sql = " DELETE FROM TMP_CARD_CUST WHERE CUST_ID = '" + cust_id + "'" ;
	    returnValue = this.DBExecute(con, sql );
	    return returnValue;
	    
	}
	
	
	
	
		//删除临时表的数据
	private int deletegsmOpertor(Connection con,String cust_id) 
	    throws SQLException
	{
	    int returnValue = CM_ERROR;
	   
	    String sql = " DELETE FROM TMP_GSM_CUST WHERE CUST_ID = '" + cust_id + "'" ;
	    returnValue = this.DBExecute(con, sql );
	    return returnValue;
	    
	}
	
	private int deleteFeeCust(Connection con,String receipt_no) 
	    throws SQLException
	{
	    int returnValue = CM_ERROR;
	   
	    String sql = " DELETE FROM tmp_receipt WHERE receipt_no = '" + receipt_no + "'" ;
	    returnValue = this.DBExecute(con, sql );
	    return returnValue;
	    
	}
	
	
	
	
	
	
	
	//取得GSM系统客户临时表CUST_ID。
	private String getCust_ID (Connection con) throws SQLException
	{
	    String sql = " select gsm_cust_id_seq.nextval from dual ";
	    Statement stmt = con.createStatement();
	    ResultSet res = stmt.executeQuery(sql);
	    if(res.next()){
	        return "SZ"+res.getString(1);
	    }else{
	        return null;
	    }
	}
	
	
	
	
	
	private void cleanup(Connection con, PreparedStatement ps) 
	{
        try {
            if (ps != null) ps.close(); 
        } catch (Exception e) {
            log("Error closing PreparedStatement: "+e);
            throw new EJBException (e);
        }

        try {
            if (con != null) con.close(); 
        } catch (Exception e) {
            log("Error closing Connection: " + e);
            throw new EJBException (e);
        }
    }
    
    //插入GSM系统客户临时表。
    private int insertCustomer(Connection con,GsmCust aCustomer) 
        throws SQLException 
    {
        displayCustInfo(aCustomer);
        int returnValue = CM_ERROR;
        String sql = " INSERT INTO TMP_MVNO_CUST ";
        sql += " ( ";
        sql += " CUST_ID ,";
        sql += " GSM_NO	,";
        sql += " USER_NAME	,";
        sql += " LOCATION_TYPE ,";
		  sql += "ZIPCODE ,";             
		  sql += "ADDRESS ,";             
		  sql += "CERT_NO ,";             
		  sql += "CERT_ADD ,";             
			sql += "TELE  ,";             
			sql += "CONTACTOR ,";            
			sql += "GUARANTOR ,";            
			sql += "GRT_CERT_NO ,";            
			sql += "GRT_ADDRESS ,";            
			sql += "GRT_TELE ,";            
			sql += "AUTOPAY_BANK ,";          
			sql += "AUTOPAY_BANK_ACCOUNT ,";          
			sql += "AUTOPAY_COM ,";          
			sql += "AUTOPAY_CODE ";          
			//sql += "LIMIT_AMOUNT ,";          
			//sql += "BALANCE ,";         
			//sql += "ASSURE_AMOUNT ,";         
			//sql += "UNUSE_AMOUNT ,";         
			//sql += "EXT_DAY ,";         
			//sql += "AUTOPAY_FLAG ,";         
			//sql += "GUARANT_AMOUNT ,";        
			//sql += "VMS_FLAG ,";        
			//sql += "AGREEMENT_NO ,";        
			//sql += "ACCOUNT_DUE_DATE ";        
			sql += ")";
			
		sql += " values ";
		
		sql += "( ";
		sql += " '" + aCustomer.Cust_id + "', ";
		sql += " '" + aCustomer.Gsm_no + "', ";
		sql += " '" + aCustomer.User_name + "', ";
		sql += " '" + aCustomer.Location_type  + "', ";
		sql += " '" + aCustomer.Zipcode   + "', ";
		sql += " '" + aCustomer.Address + "', ";
		sql += " '" + aCustomer.Cert_no   + "', ";
		sql += " '" + aCustomer.Cert_add   + "', ";
		sql += " '" + aCustomer.Tele   + "', ";
		sql += " '" + aCustomer.Contactor  + "', ";
		sql += " '" + aCustomer.Guarantor  + "', ";
		
		sql += " '" + aCustomer.Grt_cert_no   + "', ";
		sql += " '" + aCustomer.Grt_address   + "', ";
		sql += " '" + aCustomer.Grt_tele + "', ";
		sql += " '" + aCustomer.Autopay_bank  + "', ";
		sql += " '" + aCustomer.Autopay_bank_account   + "', ";
		sql += " '" + aCustomer.Autopay_com   + "', ";
		sql += " '" + aCustomer.Autopay_code+ "' ";
		//sql += " '" + aCustomer.Limit_amount + "', ";
		
		//sql += " '" + aCustomer.Balance   + "', ";
		//sql += " '" + aCustomer.Assure_amount   + "', ";
		//sql += " '" + aCustomer.Unuse_amount + "', ";
		//sql += " '" + aCustomer.Ext_day  + "', ";
		//sql += " '" + aCustomer.Autopay_flag+ "', ";
		//sql += " '" + aCustomer.Guarant_amount  + "', ";
		//sql += " '" + aCustomer.Vms_flag + "', ";
		//sql += " '" + aCustomer.Agreement_no + "', ";
		//sql += " to_date( '" + aCustomer.Account_due_date + "','yyyy-mm-dd') ";
	   
	   sql += ") ";
	   
	   
	   log(sql);
	   
	   returnValue = this.DBExecute(con,sql);
	   if(returnValue == CM_OK) {
	    
	    
	    	sql = " INSERT INTO TMP_GSM_CUST ";
	    	sql += " ( ";
            sql += " CUST_ID                ,";
            sql += " GSM_NO                 ,";
            sql += " SERIAL_NO              ,";
            sql += " SIM_ID                 ,";
            sql += " HOLD_CARD_ID           ,";
            sql += " IDD                    ,";
            sql += " ROAMING                ,";
            sql += " PASSWORD               ,";
            sql += " STATUS                 ,";
            sql += " JOIN_DATE              ,";
            
            //sql += " USER_NAME              ,";
            sql += " USER_TYPE              ,";
            sql += " CUST_TYPE              ,";
            //sql += " LOCATION_TYPE          ,";
            sql += " OPEN_TYPE              ,";
            
            /*sql += " ZIPCODE                ,";
            sql += " ADDRESS                ,";
            sql += " CERT_NO                ,";
            sql += " CERT_ADD               ,";
            sql += " TELE                   ,";
            sql += " CONTACTOR              ,";
            */
            sql += " CLUB_CARD_NO           ,";
            /*sql += " GUARANTOR              ,";
            sql += " GRT_CERT_NO            ,";
            sql += " GRT_ADDRESS            ,";
            sql += " GRT_TELE               ,";
            sql += " AUTOPAY_BANK           ,";
            sql += " AUTOPAY_BANK_ACCOUNT   ,";
            sql += " AUTOPAY_COM            ,";
            sql += " AUTOPAY_CODE           ,";
            */
            sql += " ENSURE_COM_ID          ,";
            sql += " ENSURE_DATE            ,";
            sql += " OPEN_OPR               ,";
            sql += " OPEN_SITE              ,";
            sql += " OPEN_DATE              ,";
            sql += " MODI_OPR               ,";
            sql += " MODI_DATE              ,";
            //sql += " LIMIT_AMOUNT           ,";
            //sql += " BALANCE                ,";
            //sql += " ASSURE_AMOUNT          ,";
            //sql += " UNUSE_AMOUNT           ,";
            //sql += " EXT_DAY                ,";
            //sql += " STOP_DATE              ,";
            sql += " CALL_DISPLAY           ,";
            sql += " CALL_CONFINE           ,";
            sql += " CALL_FORWARD           ,";
            sql += " CALL_WAIT              ,";
            sql += " CALL_THREE             ,";
            sql += " CALL_MEETING           ,"; 
            sql += " CALL_CAL               ,";
            sql += " CALL_DATA              ,";
            sql += " CALL_SHORTNEWS         ,";
            sql += " CALL_FAX               ,";
            sql += " CALL_VOICE             ,";
            sql += " MEMO                   ,";
            //sql += " AUTOPAY_FLAG           ,";
            //sql += " GUARANT_AMOUNT         ,";
            //sql += " VMS_FLAG               ,";
            sql += " CALL_WAP               ,";
            sql += " CALL_BROADCAST         "; 
		    sql += " ) ";
		    sql += " VALUES ";
		    sql += " ( ";
		    sql += " '" + aCustomer.Cust_id + "', ";
		    sql += " '" + aCustomer.Gsm_no  + "', ";
		    sql += " '" + aCustomer.Serial_no + "', ";
		    sql += " '" + aCustomer.Sim_id  + "', ";
		    sql += " '" + aCustomer.Hold_card_id + "', ";
		    sql += " '" + aCustomer.Idd  + "', ";
		    sql += " '" + aCustomer.Roaming + "', ";
		    sql += " '" + aCustomer.Password  + "', ";
		    sql += " 'A', ";
		    sql += " sysdate, ";
		    //sql += " to_date( '" + aCustomer.Join_date   + "','yyyy-mm-dd') ";
    		
		    //sql += " '" + aCustomer.User_name + "', ";
		    sql += " '" + aCustomer.User_type + "', ";
		    sql += " '" + aCustomer.Cust_type  + "', ";
		    //sql += " '" + aCustomer.Location_type + "', ";
		   // sql += " '" + aCustomer.Open_type  + "', ";
		   sql += " '" + super.CM_OPEN_TYPE + "', ";
		    /*sql += " '" + aCustomer.Zipcode + "', ";
		    sql += " '" + aCustomer.Address  + "', ";
		    sql += " '" + aCustomer.Cert_no+ "', ";
		    sql += " '" + aCustomer.Cert_add + "', ";
		    sql += " '" + aCustomer.Tele + "', ";
    		
		    sql += " '" + aCustomer.Contactor + "', ";
		    */
		    sql += " '" + aCustomer.Club_card_no  + "', ";
		    /*sql += " '" + aCustomer.Guarantor  + "', ";
		    sql += " '" + aCustomer.Grt_cert_no + "', ";
		    sql += " '" + aCustomer.Grt_address+ "', ";
		    sql += " '" + aCustomer.Grt_tele + "', ";
		    sql += " '" + aCustomer.Autopay_bank+ "', ";
		    sql += " '" + aCustomer.Autopay_bank_account+ "', ";
		    sql += " '" + aCustomer.Autopay_com + "', ";
		    sql += " '" + aCustomer.Autopay_code  + "', ";
    		*/
		    sql += " '" + aCustomer.Ensure_com_id  + "', ";
		    sql += " to_date( '" + aCustomer.Ensure_date+ "','yyyy-mm-dd'), ";
		    //sql += " '" + aCustomer.Open_opr+ "', ";
		    //sql += " '" + aCustomer.Open_site + "', ";
		    sql += " '" + super.CM_OPEN_OPR + "', ";
		    sql += " '" + super.CM_OPEN_SITE + "', ";
		    sql += " sysdate , ";
		    //sql += " '" + aCustomer.Modi_opr + "', ";
		    sql += " '" + super.CM_OPEN_OPR + "', ";
		    sql += " sysdate , ";
		    
		    //sql += " '" + aCustomer.Limit_amount + "', ";
		    //sql += " '" + aCustomer.Balance+ "', ";
		    //sql += " '" + aCustomer.Assure_amount   + "', ";
    		
		    //sql += " '" + aCustomer.Unuse_amount  + "', ";
		    //sql += " '" + aCustomer.Ext_day  + "', ";
		    //sql += "  to_date( '" + aCustomer.Stop_date  + "','yyyy-mm-dd'), ";
		    sql += " '" + aCustomer.Call_display + "', ";
		    sql += " '" + aCustomer.Call_confine+ "' ,";
		    sql += " '" + aCustomer.Call_forward + "', ";
		    sql += " '" + aCustomer.Call_wait+ "', ";
		    sql += " '" + aCustomer.Call_three+ "', ";
		    sql += " '" + aCustomer.Call_meeting  + "', ";
		    sql += " '" + aCustomer.Call_cal + "', ";
    		
		    sql += " '" + aCustomer.Call_date  + "', ";
		    sql += " '" + aCustomer.Call_shortnews  + "', ";
		    sql += " '" + aCustomer.Call_fax  + "', ";
		    sql += " '" + aCustomer.Call_voice+ "', ";
		    sql += " '" + ""  /*aCustomer.Memo*/ + "', ";
		    //sql += " '" + aCustomer.Autopay_flag+ "', ";
		    //sql += " '" + aCustomer.Guarant_amount+ "', ";
		    //sql += " '" + aCustomer.Vms_flag + "', ";
		    sql += " '" + aCustomer.Call_wap  + "', ";
		    sql += " '" + aCustomer.Call_broadcast + "'";
    		
		    sql += " ) ";
		    log(sql);
		    returnValue = this.DBExecute(con,sql);
	 	
	    }
	    
	    if(returnValue!=CM_OK){
	        this.ST_Error_Msg = "提交远程GSM系统失败";
	    }
         
        return returnValue;
    }
    
  private Connection getConnection()
    throws SQLException
  {
    InitialContext initCtx = null;
    try {
      initCtx = new InitialContext();
      DataSource ds = (javax.sql.DataSource)
        initCtx.lookup("gsmServicePool");
      Connection con = ds.getConnection();
      con.setAutoCommit(false);
        
      return con;
    } catch(NamingException ne) {
      log("Failed to lookup JDBC Datasource. Please double check that");
      log("the JNDI name defined in the resource-description of the ");
      log("EJB's weblogic-ejb-jar.xml file is the same as the JNDI name ");
      log("for the Datasource defined in your config.xml.");
      throw new EJBException(ne);
    } finally {
      try {
        if(initCtx != null) initCtx.close();
      } catch(NamingException ne) {
        log("Error closing context: " + ne);
        throw new EJBException(ne);
      }
    }
  }
  private void log(String s) {
    System.out.println(s);
  } 
  
  //执行数据库操作语句
  private int DBExecute( Connection con,String sql) 
    throws SQLException
  {
    try 
      	{
            this.log(sql);
            Statement stmt = con.createStatement();
      	 	int updaterow=stmt.executeUpdate(sql);
      		
      	} 
      	catch (Exception e) {
         	
         	e.printStackTrace();
         	return CM_ERROR;
        } 
        return CM_OK;
    
  }
  //执行数据库查询语句
  private ResultSet DBSelect(Connection con ,String sql) 
    throws SQLException
  {
    ResultSet result = null;
    try 
      	{
            this.log(sql);
            Statement stmt = con.createStatement();
            
      	 	result=stmt.executeQuery(sql);
      		
      	} 
      	catch (Exception e) {
         	
         	e.printStackTrace();
         	return null;
        } 
        return result;
    
  }
  //调用存过程
  private CallableStatement  Callproc(Connection con,String strSQL) 
    {
        CallableStatement CState = null;
      	try 
      	{ 
      		
      		String ST_SQL="{call "+strSQL+"}";      
      		CState = con.prepareCall(ST_SQL);

      	 	//this.updaterow=this.thisState.executeUpdate(strSQL);
      		
      	} 
      	catch (Exception e) {
         	
         	log(e.getMessage());        	
         	return  null;//this.CM_ERROR;
        } 
        return  CState;//this.CM_OK;
     }
     
     //用来保存错误信息。
     private String ST_Error_Msg = "";
     
}