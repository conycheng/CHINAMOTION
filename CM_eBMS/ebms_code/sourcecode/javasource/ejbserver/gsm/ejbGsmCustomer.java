/**
                                                                                           
       Class Name      					:ejbSalesBean.class<br>  			                                       
       Parent Class    					:CMCEjb.class<br>                                                
       Related Class   					:ctSales.class<br>
 											  				 CMData.class<br>
 																 GoodsItem.class<br>
 																 PaymentItem.class<br>
 																 SalesPlan.class<br>                                                                 
 											 					:AccountDetai.class<br>
 																 CommSet.class<br>
       Description    				  :这是一个商品销售的Session Bean对象，其中包括商品销售的几个处理过程，用于销售和付款在一起的销售模式<br>						     
       Methods         					:getDetailInfo(ReturnValue) return ReturnValue.<br>
 																 doPayment(ReturnValue) return ReturnValue.<br>
 																 PaymentSubmit(ReturnValue) return ReturnValue.<br>		
       Creator         					:Qinjunjun<br>                                                        
       Create Date     					:2001-03-30<br>                                                       
       Last Update     					:2001-05-11<br> 				                                                         
       Programming Language    	: Java<br>                                                     
       compiler        					: JDK1.3<br>					          															         
       Version         					: 1.0<br>                                                              
       Package         					:<br> 		                     					                               
       Remarks         					:<br>                                                                  
                                                                                          
       Modification History<br>                                                               
               Programmer    Date      Amendments<br>                                         
               																			                                     
                                  																						             
                                 																									       
                                 																						             
               .....                                                                      
       Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.<br>                            
 */
package cm.ebms.cmc.cmcejb;
import java.rmi.*;
import javax.ejb.*;
import java.util.*;
import java.sql.*;
import javax.naming.*;
import javax.rmi.PortableRemoteObject;
import javax.sql.*;
import java.util.Date;
import cm.ebms.gsm.*;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.customer.personal.*;


import cm.ebms.cmc.cmcbusobj.commodity.*;

/**
 * @stereotype SessionBean
 */
public class ejbGsmCustomer extends GSM          //implements javax.ejb.SessionBean 

{
	/**
	    描述：用来处理客户资料的数据库操作。
	 */
	public ctResult insert(ctGsmTranobj tran_obj,CMData dbobj){
				ctResult result = new ctResult();
        String sql = "";		
        try{
            Vector v_cust = tran_obj.V_GsmCust;
            
            if(v_cust.size()<1){
                result.i_result = CM_ERROR;
			   			  //result.ST_ErrorMsg="没有输入客户资料";
			    			result.ST_ErrorMsg= CM_getSysMsg("GSM08");
			    			return result;
            }
            
            GsmCust gsm_customer = (GsmCust)v_cust.get(0);            
            int gsm_cust_type = super.getGSM_Type(gsm_customer.Gsm_no);
            
            if(gsm_cust_type == CM_ERROR){
            	result.i_result = CM_ERROR;
			    		//result.ST_ErrorMsg="手机号码不合法！！";
			    		result.ST_ErrorMsg= CM_getSysMsg("GSM06");
			    		return result;
            }
            
           	Vector v_temp = tran_obj.V_GsmCust;                              
           	int v_size = v_temp.size();                              
           	                                                         
           	for (int i = 0 ;i<v_size; i++ )                          
           	{                                                        
           	    Object obj_temp = (Object) v_temp.elementAt(i);      
           	    if(obj_temp instanceof GsmCust){                     
           	        GsmCust aCustomer = (GsmCust) obj_temp;	         
           	        
           	        int returnCode = insertCustomer(dbobj,aCustomer);
           	        
           	        if(returnCode == CM_OK){                         
           	            result.i_result = CM_OK;                     
           	        }else{                                          
           	            result.i_result = CM_ERROR;                  
           	            result.ST_ErrorMsg=CM_getSysMsg("GSM02");
           	            return result;    
           	        }                                                
           	    }                                                    
           	}                                                        
           	
           
            ctGsmTranobj ctQryGsmTranobj_Rst = new ctGsmTranobj();            
            if(gsm_cust_type == super.GSM_CM ){
                Context ctx = getInitialContext();
                ejbGSMServiceHome home = (ejbGSMServiceHome) ctx.lookup("ejbGSMService");
								ejbGSMService ejbGSMService_tmp = home.create();
								CM_Log("Before   call Ebj methods .... " );
								ctQryGsmTranobj_Rst = ejbGSMService_tmp.updateGsmCustInfo(tran_obj,0);
								CM_Log("After    call Ebj methods .... " );
						}else {
			    			//中国移动和中国联通在此作处理
			    			result.i_result = CM_OK;
								result.ST_ErrorMsg="中国移动和中国联通没准备相应接口!!!";
						}
						result.i_result = ctQryGsmTranobj_Rst.i_result ;
						result.ST_ErrorMsg=ctQryGsmTranobj_Rst.ST_ErrorMsg;			
				
     } catch(Exception e) {
            e.printStackTrace();
            result.i_result = CM_ERROR;
            //result.ST_ErrorMsg = e.toString();
            result.ST_ErrorMsg= CM_getSysMsg("GSM10");
     } 
        return result;
	}
	
	
	
	
	/**
	    描述：用来处理客户资料的数据库操作。
	 */
    public ctResult insert(ctGsmTranobj tran_obj){
        ctResult result = new ctResult();
        
        CMData dbobj = new CMData();
        if(dbobj.DBConnect() != 0) {
				result.i_result = CM_ERROR;
				result.ST_ErrorMsg=CM_getSysMsg("E42");
				return result;
		  }
		  CM_Log("dd");
		  try {
		  		result = this.insert(tran_obj,dbobj);
		  		if(result.i_result != CM_OK){
		  			dbobj.DBRollback();
		  			result.i_result = CM_ERROR;
		  			
		  		}else{
		  			dbobj.DBCommit();
		  		}
		  		
        
        } catch(Exception e) {
            e.printStackTrace();
            dbobj.DBRollback();
            result.i_result = CM_ERROR;
            //result.ST_ErrorMsg = e.toString();
            result.ST_ErrorMsg= CM_getSysMsg("GSM10");
            
        } finally {
            dbobj.DBClose();
        }
        return result;
    }
    
    
    
    /**
	    描述：用来处理客户资料的数据库操作。
	 */
    private int insertCustomer(CMData dbobj,GsmCust aCustomer) 
        throws SQLException 
    {
        int returnValue = CM_ERROR;
        String customer_id = this.getCust_ID(dbobj);
        String sql = " INSERT INTO MVNO_CUST ";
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
		sql += " '" + customer_id + "', ";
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
	   
	   
	   CM_Log(sql);
	   returnValue = dbobj.DBExecute(sql);
	   if(returnValue == CM_OK) {
	    
	    
	    	sql = " INSERT INTO GSM_CUST ";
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
            
            sql += " USER_NAME              ,";
            sql += " USER_TYPE              ,";
            sql += " CUST_TYPE              ,";
            sql += " LOCATION_TYPE          ,";
            sql += " OPEN_TYPE              ,";
            
            sql += " ZIPCODE                ,";
            sql += " ADDRESS                ,";
            sql += " CERT_NO                ,";
            sql += " CERT_ADD               ,";
            sql += " TELE                   ,";
            sql += " CONTACTOR              ,";
            sql += " CLUB_CARD_NO           ,";
            sql += " GUARANTOR              ,";
            sql += " GRT_CERT_NO            ,";
            sql += " GRT_ADDRESS            ,";
            sql += " GRT_TELE               ,";
            sql += " AUTOPAY_BANK           ,";
            sql += " AUTOPAY_BANK_ACCOUNT   ,";
            sql += " AUTOPAY_COM            ,";
            sql += " AUTOPAY_CODE           ,";
            sql += " ENSURE_COM_ID          ,";
            sql += " ENSURE_DATE            ,";
            sql += " OPEN_OPR               ,";
            sql += " OPEN_SITE              ,";
            sql += " OPEN_DATE              ,";
            //sql += " MODI_OPR               ,";
            //sql += " MODI_DATE              ,";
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
            sql += " AUTOPAY_FLAG           ,";
            sql += " GUARANT_AMOUNT         ,";
            sql += " VMS_FLAG               ,";
            sql += " CALL_WAP               ,";
            sql += " CALL_BROADCAST         "; 
		    sql += " ) ";
		    sql += " VALUES ";
		    sql += " ( ";
		    sql += " '" + customer_id + "', ";
		    sql += " '" + aCustomer.Gsm_no  + "', ";
		    sql += " '" + aCustomer.Serial_no + "', ";
		    sql += " '" + aCustomer.Sim_id  + "', ";
		    sql += " '" + aCustomer.Hold_card_id + "', ";
		    sql += " '" + aCustomer.Idd  + "', ";
		    sql += " '" + aCustomer.Roaming + "', ";
		    sql += " '" + aCustomer.Password  + "', ";
		    sql += " '" + aCustomer.Status + "', ";
		    sql += " sysdate, ";
		    //sql += " to_date( '" + aCustomer.Join_date   + "','yyyy-mm-dd') ";
    		
		    sql += " '" + aCustomer.User_name + "', ";
		    sql += " '" + aCustomer.User_type + "', ";
		    sql += " '" + aCustomer.Cust_type  + "', ";
		    sql += " '" + aCustomer.Location_type + "', ";
		    sql += " '" + aCustomer.Open_type  + "', ";
		    sql += " '" + aCustomer.Zipcode + "', ";
		    sql += " '" + aCustomer.Address  + "', ";
		    sql += " '" + aCustomer.Cert_no+ "', ";
		    sql += " '" + aCustomer.Cert_add + "', ";
		    sql += " '" + aCustomer.Tele + "', ";
    		
		    sql += " '" + aCustomer.Contactor + "', ";
		    sql += " '" + aCustomer.Club_card_no  + "', ";
		    sql += " '" + aCustomer.Guarantor  + "', ";
		    sql += " '" + aCustomer.Grt_cert_no + "', ";
		    sql += " '" + aCustomer.Grt_address+ "', ";
		    sql += " '" + aCustomer.Grt_tele + "', ";
		    sql += " '" + aCustomer.Autopay_bank+ "', ";
		    sql += " '" + aCustomer.Autopay_bank_account+ "', ";
		    sql += " '" + aCustomer.Autopay_com + "', ";
		    sql += " '" + aCustomer.Autopay_code  + "', ";
    		
		    sql += " '" + aCustomer.Ensure_com_id  + "', ";
		    sql += " to_date( '" + aCustomer.Ensure_date+ "','yyyy-mm-dd'), ";
		    sql += " '" + aCustomer.Open_opr+ "', ";
		    sql += " '" + aCustomer.Open_site + "', ";
		    //sql += " to_date ( '" + aCustomer.Open_date+ "' ,'yyyy-mm-dd'), ";
		    sql += " sysdate , ";
		    //sql += " '" + aCustomer.Modi_opr + "', ";
		    //sql += " to_date( '" + aCustomer.Modi_date + "','yyyy-mm-dd'), ";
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
		    sql += " '" + aCustomer.Autopay_flag+ "', ";
		    sql += " '" + aCustomer.Guarant_amount+ "', ";
		    sql += " '" + aCustomer.Vms_flag + "', ";
		    sql += " '" + aCustomer.Call_wap  + "', ";
		    sql += " '" + aCustomer.Call_broadcast + "'";
    		
		    sql += " ) ";
		    CM_Log(sql);
		    returnValue = dbobj.DBExecute(sql);
	 	
	    }  
         
        return returnValue;
    }    
         
    
    
    
    //取得GSM系统客户临时表CUST_ID。
	private String getCust_ID (CMData dbobj) throws SQLException
	{
	    String sql = " select seq_gsmcustomer.nextval from dual ";
	    
	    ResultSet res = dbobj.DBSelect(sql);
	    if(res.next()){
	        return res.getString(1);
	    }else{
	        return "";
	    }
	}
	
	
	
  private SessionContext ctx;
  
  
	public void ejbActivate()
	{     
         
	}     
         
	public void ejbPassivate()
	{     
         
	}     
         
	public void ejbRemove()
	{     
         
	}     
         
	public void setSessionContext(SessionContext ctx)
	{     
		this.ctx = ctx;
         
         
	}     
         
	      
	public void ejbCreate()
	{     
		   
	}     
	      
  private Context getInitialContext()	throws NamingException
	{     
	    Context ctx = null;  
        Hashtable ht = new Hashtable();  
        ht.put(Context.INITIAL_CONTEXT_FACTORY,"weblogic.jndi.WLInitialContextFactory");  
        ht.put(Context.PROVIDER_URL,"t3://localhost:8001");
	    ctx = new InitialContext(ht);
	    return ctx;
	}     
         
         
}        
         
	      
         
         
         
         
         
         
         
         
         
         