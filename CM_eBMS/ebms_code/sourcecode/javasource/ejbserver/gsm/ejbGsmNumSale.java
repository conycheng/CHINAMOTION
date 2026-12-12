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

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.customer.personal.*;
import cm.ebms.gsm.*;

import cm.ebms.cmc.cmcbusobj.commodity.*;

public class ejbGsmNumSale extends GSM //implements javax.ejb.SessionBean 
{
   
   
   
   
    //取得客户资料
    public ctGsmTranobj getCust(ctGsmTranobj obj) throws RemoteException{
   		
   		ctGsmTranobj returnValue = new ctGsmTranobj();
   		
   		Vector v_Return = new Vector();
	    Vector V_Customer = obj.V_GsmCust;
	    int v_size = V_Customer.size();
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
	    	v_Return.addElement(gsm_Customer);
	    	returnValue.V_GsmCust.add(gsm_Customer);
	    	returnValue.i_result = CM_OK;
   	 	  return returnValue;     	
	    	
	  	}
	  	
	  	
	  try{
			  System.out.println("ejb call ===========================AAA");			
			  Context ctx = getInitialContext();
			  ejbGSMServiceHome home = (ejbGSMServiceHome) ctx.lookup("ejbGSMService");
			  ejbGSMService ejbGSMService_tmp = home.create();
			  returnValue=(ctGsmTranobj)ejbGSMService_tmp.getGsmCustInfo(obj);
        System.out.println("ejb call ===========================BBB");
   	 	    	
   	}catch(Exception e) {
	        e.printStackTrace();
	        returnValue.i_result = CM_ERROR;
	        returnValue.ST_ErrorMsg = "发生getCust调用EJB异常！！！";
	        //returnValue.ST_ErrorMsg= CM_getSysMsg("GSM10");
	    }
   	return returnValue; 
   	}
   	
   	
   	//取得客户资料及交费信息
    public ctGsmTranobj getCustFee(ctGsmTranobj obj) throws RemoteException{
   		
   		ctGsmTranobj returnValue = new ctGsmTranobj();
   		
	    Vector V_Customer = obj.V_GsmCust;
	    int v_size = V_Customer.size();
	    
	    GsmCust gsm_Customer = (GsmCust) V_Customer.get(0);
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
	    }
	    
	  	
	  	
	  try{
			  System.out.println("ejb call ===========================AAA");			
			  Context ctx = getInitialContext();
			  ejbGSMServiceHome home = (ejbGSMServiceHome) ctx.lookup("ejbGSMService");
			  ejbGSMService ejbGSMService_tmp = home.create();
			  returnValue=(ctGsmTranobj)ejbGSMService_tmp.getFeeCust(obj);
        System.out.println("ejb call ===========================BBB");
   	 	    	
   	}catch(Exception e) {
	        e.printStackTrace();
	        returnValue.i_result = CM_ERROR;
	        returnValue.ST_ErrorMsg = "发生getCustFee调用EJB异常！！！";
	        //returnValue.ST_ErrorMsg= CM_getSysMsg("GSM10");
	    }
   	return returnValue; 
   	}
   	
   	
   	
   	
   	//取得客户资料及实时交费信息
    public ctGsmTranobj getCustRealFee(ctGsmTranobj obj,String month) throws RemoteException{
   		
   		ctGsmTranobj returnValue = new ctGsmTranobj();
   		
	    Vector V_Customer = obj.V_GsmCust;
	    int v_size = V_Customer.size();
	    
	    GsmCust gsm_Customer = (GsmCust) V_Customer.get(0);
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
	    }
	    
	  	
	  	
	  try{
			  System.out.println("ejb call ===========================AAA");			
			  Context ctx = getInitialContext();
			  ejbGSMServiceHome home = (ejbGSMServiceHome) ctx.lookup("ejbGSMService");
			  ejbGSMService ejbGSMService_tmp = home.create();
			  returnValue=(ctGsmTranobj)ejbGSMService_tmp.getRealFeeCust(obj,month);
        System.out.println("ejb call ===========================BBB");
   	 	    	
   	}catch(Exception e) {
	        e.printStackTrace();
	        returnValue.i_result = CM_ERROR;
	        returnValue.ST_ErrorMsg = "发生getCustRealFee调用EJB异常！！！";
	        //returnValue.ST_ErrorMsg= CM_getSysMsg("GSM10");
	    }
   	return returnValue; 
   	}
   	
   	
   	
   	
   	
   	
   	
    //交费处理
    public ctSales SubmitGSMPayment(ctSales CT_Input,String fee_mon){
    	ctSales CT_Sales = new ctSales();
    	CMData data = new CMData();
    	Vector v_Customer = CT_Input.V_Customer;
    	if(v_Customer.size()<1){
    	    CT_Sales.i_result = CM_ERROR;
    	    //CT_Sales.ST_ErrorMsg = "没有输入GSM客户资料！";
    	    CT_Sales.ST_ErrorMsg = CM_getSysMsg("GSM05");
    	    
    	    return CT_Sales;
    	}
    	GsmCust gsm_Customer = (GsmCust)v_Customer.get(0);
    	
  	//连接数据库
  		if(data.DBConnect() != 0) {
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Sales;
		}
		try {
			
			ctResult isGsmBusiness = super.isGSMBusiness(CT_Input, data);
			if(isGsmBusiness.i_result != CM_OK){
			    CT_Sales.i_result = CM_ERROR;
			    CT_Sales.ST_ErrorMsg= isGsmBusiness.ST_ErrorMsg;
			    return CT_Sales;
			}
			
			
			  ejbSalesBean sales_bean = new ejbSalesBean();
	    	ctSales CT_Sales_return =  sales_bean.SubmitPayment(CT_Input,data);
	    	if(CT_Sales.i_result != CM_OK){
	    		data.DBRollback();
	    		return CT_Sales;
	    	}
	    	
	    	
	    	int gsm_cust_type = super.getGSM_Type(gsm_Customer.Gsm_no);
	    	if(gsm_cust_type == CM_ERROR){
	    	    data.DBRollback();
	    	    CT_Sales.i_result = CM_ERROR;
    	        //CT_Sales.ST_ErrorMsg = "手机号码不准确。";
    	        CT_Sales.ST_ErrorMsg = CM_getSysMsg("GSM06");
	    		return CT_Sales;
	    	}
	     
	     
	      String fee_month=fee_mon;
	    	if(gsm_cust_type == super.GSM_CM){
	    	    CT_Sales = submitGsmService (CT_Input,fee_month);
    	    	
	    	    if(CT_Sales.i_result !=CM_OK){
	    	        data.DBRollback();
	    		    return CT_Sales;
	    	    }
	    	}else{
	    	      //中国移动和中国联通在此作处理  
	    	      CT_Sales.i_result = CM_OK;
    	        CT_Sales.ST_ErrorMsg ="中国移动和中国联通没准备相应接口!!!";
	    	}
	    		    	
	    	CT_Sales = CT_Sales_return ;	    	
	    	
	    System.out.println("COMMIT=======================begin");
	    	data.DBCommit();
	    	System.out.println("COMMIT=======================end");
	    	
	   }catch(Exception e){
	   	CT_Sales.i_result = CM_ERROR;
	   	//CT_Sales.ST_ErrorMsg = "提交数据失败!";
	   	CT_Sales.ST_ErrorMsg = CM_getSysMsg("GSM07");
	   	e.printStackTrace();
	   	return CT_Sales;
	   } finally {
	   	data.DBClose();
   	}   
    	return CT_Sales ;
    }
   
   
   
   
   
   
   
    
    //开台处理
    public ctSales SubmitGSMOpen(ctSales CT_Input,String model){//gsmopen.
    	ctSales ct_result = new ctSales();
    	if(model!=null&&model.equals("gsmopen")){
    		ct_result = this.SubmitGSMOpen(CT_Input);
    	}else {
    		//ct_result.i_result = CM_ERROR;
    		//ct_result.ST_ErrorMsg = "对不起，还没有准备相应的程序！";
    		ct_result = this.submitGsmOpr(CT_Input);
    			
    	}
    	CM_Log(ct_result.i_result+"" );
    	return ct_result;
    }








    //其它异动处理
    public ctSales submitGsmOpr(ctSales CT_Input){
    	
    	ctSales CT_Sales = new ctSales();
    	Vector v_Customer = CT_Input.V_Customer;
    	if(v_Customer.size()<1){
    	    CT_Sales.i_result = CM_ERROR;
    	    CT_Sales.ST_ErrorMsg = CM_getSysMsg("GSM08");
    	    return CT_Sales;
    	}
    	GsmCust gsm_Customer = (GsmCust)v_Customer.get(0);
    	
    	
    	CMData data = new CMData();
    	if(data.DBConnect() != 0) {
			   CT_Sales.i_result = CM_ERROR;
			   CT_Sales.ST_ErrorMsg=CM_getSysMsg("E42");
			   return CT_Sales;
		  }
    	try {
    	    
    	    ctResult isGsmBusiness = super.isGSMBusiness(CT_Input, data);
			    if(isGsmBusiness.i_result != CM_OK){
			        CT_Sales.i_result = CM_ERROR;
			        CT_Sales.ST_ErrorMsg= isGsmBusiness.ST_ErrorMsg;
			        return CT_Sales;
			     }
			
			
			  ejbSalesBean sales_bean = new ejbSalesBean();
	    	ctSales CT_Sales_return =  sales_bean.SubmitPayment(CT_Input,data);
	    	if(CT_Sales.i_result != CM_OK){
	    		data.DBRollback();
	    		return CT_Sales;
	    	}
	    	 int gsm_cust_type = super.getGSM_Type(gsm_Customer.Gsm_no);
	   
	    	 if(gsm_cust_type == super.GSM_CM){
	    	    ctGsmTranobj tran_obj = new ctGsmTranobj();
	    	    	    	    
	    	    tran_obj.V_GsmCust = CT_Input.V_Customer;
	    	    tran_obj.V_GsmFee = CT_Input.V_GSM_Discount;
	    	    tran_obj.V_GsmOpr=CT_Input.V_GsmOpr;
	    	    
	    	     for(int i = 0 ;i<tran_obj.V_GsmOpr.size();i++){
	              
	             GsmOpr  GsmOpr_values=(GsmOpr)tran_obj.V_GsmOpr.get(i);
	             GsmOpr_values.opr_code=this.getdyid(data,GsmOpr_values.opr_code);
	             System.out.println("the  GsmOpr_values.opr_code have changed as ==="+ GsmOpr_values.opr_code);
	           }
            
    	    	
   	    
    	    	Context ctx = getInitialContext();
		        ejbGSMServiceHome home = (ejbGSMServiceHome) ctx.lookup("ejbGSMService");
		        ejbGSMService ejbGSMService_tmp = home.create();
		
		        ctGsmTranobj ctQryGsmTranobj_Rst= new ctGsmTranobj();
		
		
		
		        System.out.println("call gsm oprate  ejb begin ==============");
		    
		        ctQryGsmTranobj_Rst=ejbGSMService_tmp.gsmOpertor(tran_obj);
    	    	
	    	    if(ctQryGsmTranobj_Rst.i_result !=CM_OK){
			           CT_Sales.i_result = CM_ERROR;
			           CT_Sales.ST_ErrorMsg = ctQryGsmTranobj_Rst.ST_ErrorMsg;
			           return CT_Sales;
	          }
	    	    System.out.println("GSM Operator call ejb method finish");
	  	   }else{
	  	        //中国移动和中国联通在此作处理  
	    	      CT_Sales.i_result = CM_OK;
    	        CT_Sales.ST_ErrorMsg ="中国移动和中国联通没准备相应接口!!!";
	  	   }
	  	 	System.out.println("COMMIT=======================AAAAA");
	  	 	CT_Sales=CT_Sales_return;
	    	System.out.println("COMMIT=======================begin");
	    	data.DBCommit();
	    	System.out.println("COMMIT=======================end");
	   }catch(Exception e){
	      data.DBRollback();
	   	  CT_Sales.i_result = CM_ERROR;
	   	  CT_Sales.ST_ErrorMsg = CM_getSysMsg("GSM07");
	   	  e.printStackTrace();
	   	  return CT_Sales;
	   } finally {
	   	  data.DBClose();
   	}   
    	  return CT_Sales ;
    }
  
  
  
  
  
  //异动换货类处理
 public ctChangeComm submitGsmCha(Vector V_Change,Vector V_Payment,ctChangeComm CT_Input){
    	
    
    	ctChangeComm CT_Change = new ctChangeComm();
    	
    	Vector v_Customer = CT_Input.V_Customer;
    	if(v_Customer.size()<1){
    	    CT_Change.i_result = CM_ERROR;
    	    CT_Change.ST_ErrorMsg = CM_getSysMsg("GSM08");
    	    return CT_Change;
    	}
    	GsmCust gsm_Customer = (GsmCust)v_Customer.get(0);
    	
    	
    	
    	CMData data = new CMData();
    	
    	if(data.DBConnect() != 0) {
			   CT_Change.i_result = CM_ERROR;
			   CT_Change.ST_ErrorMsg=CM_getSysMsg("E42");
			   return CT_Change;
		  }
    	try {			
			  ejbChangeComm change_bean = new ejbChangeComm();
	    	ctChangeComm CT_change_return =  change_bean.changeCommCommit(V_Change,V_Payment,CT_Input,data);
	    	
	    	if(CT_Change.i_result != CM_OK){
	    		data.DBRollback();
	    		return CT_Change;
	    	}
	    	
	    	  int gsm_cust_type = super.getGSM_Type(gsm_Customer.Gsm_no);
	   
	    	  if(gsm_cust_type == super.GSM_CM){
	    	
	    	    ctGsmTranobj tran_obj = new ctGsmTranobj();
	    	    	    	    
	    	    tran_obj.V_GsmCust = CT_Input.V_Customer;
	    	    tran_obj.V_GsmFee = CT_Input.V_GSM_Discount;
	    	    tran_obj.V_GsmOpr=CT_Input.V_GsmOpr;
	    	    
	    	     for(int i = 0 ;i<tran_obj.V_GsmOpr.size();i++){
	              
	             GsmOpr  GsmOpr_values=(GsmOpr)tran_obj.V_GsmOpr.get(i);
	             GsmOpr_values.opr_code=this.getdyid(data,GsmOpr_values.opr_code);
	             System.out.println("the  GsmOpr_values.opr_code have changed as ==="+ GsmOpr_values.opr_code);
	           }
            
    	    	
   	    
    	    	Context ctx = getInitialContext();
		        ejbGSMServiceHome home = (ejbGSMServiceHome) ctx.lookup("ejbGSMService");
		        ejbGSMService ejbGSMService_tmp = home.create();
		
		        ctGsmTranobj ctQryGsmTranobj_Rst= new ctGsmTranobj();
		
		
		
		        System.out.println("call gsm change  ejb  begin ==============");
		    
		        ctQryGsmTranobj_Rst=ejbGSMService_tmp.gsmOpertor(tran_obj);
    	    	
	    	    if(ctQryGsmTranobj_Rst.i_result !=CM_OK){
			           CT_Change.i_result = CM_ERROR;
			           CT_Change.ST_ErrorMsg = ctQryGsmTranobj_Rst.ST_ErrorMsg;
			           return CT_Change;
	          }
	    	    System.out.println("GSM change  call ejb method finish");
	    	  }else{
	    	      //中国移动和中国联通在此作处理  
	    	      CT_Change.i_result = CM_OK;
    	        CT_Change.ST_ErrorMsg ="中国移动和中国联通没准备相应接口!!!";
	    	   }
	  	 
	  	 	CT_Change=CT_change_return;
	  	 	System.out.println("COMMIT=======================begin");
	    	data.DBCommit();
	    	System.out.println("COMMIT=======================end");
	   }catch(Exception e){
	      data.DBRollback();
	   	  CT_Change.i_result = CM_ERROR;
	   	  CT_Change.ST_ErrorMsg ="submitGsmCha error";
	   	  e.printStackTrace();
	   	  return CT_Change;
	   } finally {
	   	  data.DBClose();
   	}   
    	  return CT_Change ;
    }
  
  
  
  
  
  
  
  
  
  
  
  
  
  	//取得GSM异动与CMC对应
	private String getdyid(CMData data,String cmc_val) throws SQLException
	{
	    String sql = " select gsm_val from gsm_cmc where cmc_val='"+cmc_val+"'";
	    System.out.println("getdyid  sql is " +sql);
	    //data.DBConnect();
      ResultSet res = data.DBSelect(sql);  
	    String aaa="";
	    System.out.println("aaa aaa aaa is"+aaa);
	    if(res.next()){
	        aaa=(String)res.getString(1);
	        System.out.println("aaa aaa aaa is"+aaa);
	        return aaa;
	    }else{
	        return null;
	    }
	}
  
  
  
  
  
  
  
  
  
    //开台业务部分
    public ctSales SubmitGSMOpen(ctSales CT_Input){//gsmopen.
    	ctSales CT_Sales = new ctSales();
    	
    	Vector v_Customer = CT_Input.V_Customer;
    	if(v_Customer.size()<1){
    	    CT_Sales.i_result = CM_ERROR;
    	    //CT_Sales.ST_ErrorMsg = "没有输入GSM客户资料！";
    	    CT_Sales.ST_ErrorMsg = CM_getSysMsg("GSM08");
    	    return CT_Sales;
    	}
    	GsmCust gsm_Customer = (GsmCust)v_Customer.get(0);
    	CM_Log("======== In Here ++++ === " );
    	CMData data = new CMData();
  	  //连接数据库
  		if(data.DBConnect() != 0) {
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Sales;
		}
		try {
		  ctResult isGsmBusiness = super.isGSMBusiness(CT_Input, data);
			if(isGsmBusiness.i_result != CM_OK){
			    CT_Sales.i_result = CM_ERROR;
			    CT_Sales.ST_ErrorMsg= isGsmBusiness.ST_ErrorMsg;
			    return CT_Sales;
			}
			
			
			ejbSalesBean sales_bean = new ejbSalesBean();
	    	ctSales CT_Sales_return =  sales_bean.SubmitPayment(CT_Input,data);
	    	if(CT_Sales.i_result != CM_OK){
	    		data.DBRollback();
	    		return CT_Sales;
	    }
	    
	    
	    	int gsm_cust_type = super.getGSM_Type(gsm_Customer.Gsm_no);
	   
	    	//if(gsm_cust_type == super.GSM_CM){
	    	    ctGsmTranobj tran_obj = new ctGsmTranobj();
	    	    ejbGsmCustomer cust_opr = new ejbGsmCustomer();
	    	    
	    	    tran_obj.V_GsmCust = CT_Input.V_Customer;
	    	    tran_obj.V_GsmFee = CT_Input.V_GSM_Discount;
    	    	
	    	    ctResult result_temp = cust_opr.insert(tran_obj,data);
	    	    
    	    	CM_Log("======== KKKKKKKKK++++ === " + result_temp.i_result );
	    	    if(result_temp.i_result !=CM_OK){
	    	        data.DBRollback();
	    	        CT_Sales.i_result = result_temp.i_result;
	    	        CT_Sales.ST_ErrorMsg = result_temp.ST_ErrorMsg;
	    		    return CT_Sales;
	    	    }
	    	//}
	    	
	    	
	    	
	    	/*CM_Log("========gsm cust=== " + gsm_cust_type );
	    	if(gsm_cust_type == CM_ERROR){
	    	    data.DBRollback();
	    	    CT_Sales.i_result = CM_ERROR;
    	      CT_Sales.ST_ErrorMsg = "手机号码不准确。";
	    		return CT_Sales;
	    	}*/
	    	
	    	CT_Sales = CT_Sales_return ;
	    	System.out.println("COMMIT=======================begin");
	    	data.DBCommit();
	    	System.out.println("COMMIT=======================end");
	   }catch(Exception e){
	    data.DBRollback();
	   	CT_Sales.i_result = CM_ERROR;
	   	CT_Sales.ST_ErrorMsg = "提交数据失败!";
	   	e.printStackTrace();
	   	return CT_Sales;
	   } finally {
	   	data.DBClose();
   	}
    	return CT_Sales ;
    }
  
  
  
  
  
  
  
  
  
  
//交费业务部分    
private ctSales submitGsmService(ctSales CT_Sales,String fee_mon)
    	throws Exception 
    {
    	ctSales ct_result = new ctSales();
    	ctGsmTranobj	ctQryGsmTranobj_con=new  	ctGsmTranobj();
    	
    	
    	Vector v_goodsinfo  = CT_Sales.V_Comm;    	
    
	  	Vector V_GsmFee 	= new Vector();
		  //Vector V_GsmFee 	= CT_Sales.V_GSM_Discount;
		  
		  Vector v_discount_info =CT_Sales.V_GSM_Discount;
	
    	int v_size = v_goodsinfo.size();   	
	
		  CM_Log("V_Size === " + v_size + "|| Dicst Size " + v_discount_info.size());
		
		for (int i=0;i<v_size;i++){
			Object obj_temp = v_goodsinfo.get(i);
			if(obj_temp instanceof GoodsInfo){
			  GsmFee GsmFee_Values=new GsmFee();
				GoodsInfo goods = (GoodsInfo)obj_temp;
				GsmFee_Values.fee_type=goods.ST_BarCode;
				GsmFee_Values.fee_amount=(goods.F_TotalPrice).toString();
				
				CM_Log("goods info amount is "+GsmFee_Values.fee_amount);
				
				String [] discount_info = (String[])v_discount_info.get(i); 
				GsmFee_Values.fee_discounter=discount_info[0];
				GsmFee_Values.fee_discount=discount_info[1];				
				GsmFee_Values.fee_real_amount=discount_info[2];
				
				V_GsmFee.add(GsmFee_Values);	
			}
		}
		
    ctQryGsmTranobj_con.V_GsmCust=CT_Sales.V_Customer;    
		ctQryGsmTranobj_con.V_GsmFee=V_GsmFee;
		
		
		Context ctx = getInitialContext();
		ejbGSMServiceHome home = (ejbGSMServiceHome) ctx.lookup("ejbGSMService");
		ejbGSMService ejbGSMService_tmp = home.create();
		
		ctGsmTranobj ctQryGsmTranobj_Rst= new ctGsmTranobj();
		
		
		
		if (fee_mon.equals("00"))
		{
		 System.out.println("call fee ==============");
		    
		 ctQryGsmTranobj_Rst=ejbGSMService_tmp.setFeeCust(ctQryGsmTranobj_con);
		}else{
		 System.out.println("call realfee ==============");
		    
		 ctQryGsmTranobj_Rst=ejbGSMService_tmp.setRealFeeCust(ctQryGsmTranobj_con);
		   
		}
	
		
		if(ctQryGsmTranobj_Rst.i_result !=CM_OK){
			ct_result.i_result = CM_ERROR;
			ct_result.ST_ErrorMsg = ctQryGsmTranobj_Rst.ST_ErrorMsg;
			return ct_result;
		}
		ct_result.i_result = CM_OK;
		return ct_result;
    }
    
    
    
    
    
    
    
    
    public ctResult changeGsmStorId(String[] gsm_no,String stor_id,String user_id){
        ctResult result = new ctResult();
        String sql = "";
        CMData dbobj = new CMData();
        if(dbobj.DBConnect() != 0) {
			result.i_result = CM_ERROR;
			result.ST_ErrorMsg=CM_getSysMsg("E42");
			return result;
		}
		try {
		    
            
            
            int arr_len = gsm_no.length;
       
            for(int i = 0 ; i < arr_len ; i++ ) {
                
                ctResult isGsmBusiness = super.isGSMBusiness(gsm_no[i], dbobj);
			    if(isGsmBusiness.i_result != CM_OK){
			    
			        return isGsmBusiness;
			    }
                if(!this.isInSelfStore(dbobj, gsm_no[i], stor_id)){
                    if(this.distributeGsmNum(dbobj,gsm_no[i],stor_id,user_id)!=CM_OK){
                        
                        result.i_result = CM_ERROR ;
                        //result.ST_ErrorMsg = "错误：操作失败！！！！";
                        result.ST_ErrorMsg = CM_getSysMsg("GSM10");    
                        break;
                    }else{
                        result.i_result = CM_OK ;
                    }
                }
            }
		}catch(Exception e) {
		    e.printStackTrace();
		    result.i_result = CM_ERROR ;
		    //result.ST_ErrorMsg = e.toString();
		    result.ST_ErrorMsg = CM_getSysMsg("GSM10");
		}finally {
		    dbobj.DBClose();
		}
		
        return result;
    }
    
    
    
    
    
    
    
    
    private int distributeGsmNum(CMData dbobj,String gsm_no,String stor_id,String operate_id)
        throws SQLException 
    {
        ctQryStoreLevel CT_QryStoreLevel = new ctQryStoreLevel();
        CommInfo CommInfo_temp = new CommInfo();
        CommInfo_temp.ST_SupplyId = stor_id;
        CommInfo_temp.ST_Store_ID = "0";
        CommInfo_temp.ST_Maker = operate_id;
        CommInfo_temp.ST_Remark = "1";
        CommInfo_temp.ST_BarCode = gsm_no.trim();
        Vector v_temp = new Vector();
        
        v_temp.addElement(CommInfo_temp);
        CT_QryStoreLevel.V_OrderBill = v_temp;
        
        ejbOrderIndepot ejbOrderIndepotRemote_this = new ejbOrderIndepot();
        CT_QryStoreLevel = ejbOrderIndepotRemote_this.updateNumberStock(CT_QryStoreLevel);
        return CT_QryStoreLevel.i_result;
        
        
    }
    
    
    
    
    
    
    
    
    private boolean isInSelfStore(CMData dbobj,String gsm_no,String stor_id)
       throws SQLException 
    {
        String sql = " select stor_id from goods_first ";
        sql += " where model_code like 'GSM%' ";
        sql += " and goods_sn = '" + gsm_no.trim() + "'";
        sql += " and stor_id = '" + stor_id + "'";
        ResultSet res = dbobj.DBSelect(sql);
        if(res.next()){
            return true;
        }else{
            return false;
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
