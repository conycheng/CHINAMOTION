
package cm.ebms.cmc.cmcejb;

import cm.*;
import cm.ebms.*;
import java.util.*;
import java.sql.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
//==================================================================
//                                                                                           
//      Class IDCard    : ejbSendbackComm.class   			            
//      Parent Class    : CMCEjb	                                
//      Related Class   :                                           
//      Creator         : LiangChenGuo                                                         
//      Create Date     : 2001-04-05                                
//      Last Update     :  				                            
//      Programming LanguLevel    : Java                            
//      compiler        : JDK1.3					          		
//      Version         : 1.0                                       
//      PackLevel       : This Class for Employee Management 		                     			
//      Remarks         :                                           
//                                                                  
//      Modification History                                        
//              Programmer    Date      Amendments                  
//              													
//                                 									
//                                									
//                                									
//              .....                                               
//      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.     
//==================================================================
public class ejbSendbackComm extends CMCEjb {



	
//==========================================================================
//Name:getPrice()
//Author:	LiangChenGuo
//Date:		2001-04-05
//Discribtion:
//ReturnValue:ctAllShop
//			  i_result : CM_OK--------successful
//			  			 CM_IDNOTFIND--------Not find this TradeNo
//						 CM_ERRORBARCODE------Error BarCode
//			  V_Shop  :AllShop  type:TransSite;
//==========================================================================	
	
public  ctSendbackComm getPrice(String ST_TradeCode,String ST_InBarCode){
	   
	  
        ctSendbackComm result=new ctSendbackComm();
      
      
       if((ST_TradeCode == null || ST_TradeCode.trim() =="")||(ST_InBarCode == null || ST_InBarCode =="")) {
       	   result.i_result=CM_IDEMPTY;
       	   result.ST_ErrorMsg=CM_getSysMsg("E131");
       	   return result;}
       	  
            
       
       CMData data=new CMData();
      
      
       String ST_Sql = "select RETAIL_GOODS_DET_MONEY,RETAIL_GOODS_DET_COST_PRICE,EXCHANGE_PRICE "+
 						"from    retail_goods_detail  "+
 						"where (('"+ST_InBarCode+"' in  (select GOODS_SN from retail_goods_detail)) or "+
		  				"('"+ST_InBarCode+"' in  (select STORE_BATCH_CODE from retail_goods_detail)) or "+
		  				"('"+ST_InBarCode+"' in  (select MODEL_OUT_CODE from v_code))) "+
		 				"and retail_tran_sn = '"+ST_TradeCode+"'";
     
      
       CM_Log("ejbChangeComm getprice sql is :" + ST_Sql);
      
       String ST_Fdata="",ST_Cost="",ST_Exchange="";
      
       //int i_CommType;
          
       ResultSet   resSet;
       
       Float  s2=new Float(0.00);
      
       try{        
       	   data.DBConnect();
           resSet = data.DBSelect(ST_Sql);        
           
           if(resSet==null){
           		data.DBRollback();
				data.DBClose();
				result.i_result=CM_DBERROR;
				result.ST_ErrorMsg=CM_getSysMsg("E42");
            	return result;}        
           
           if(!resSet.next()){
           	 	data.DBRollback();
				data.DBClose();
             	result.i_result=CM_DBERROR;
				result.ST_ErrorMsg=CM_getSysMsg("E128");
            	return result;
           }
          
            
           ST_Fdata  = resSet.getString("RETAIL_GOODS_DET_MONEY");
           CM_Log("ST_Fdata is :"+ST_Fdata);        
           //s2 = (ST_Fdata != null) ? new Float(ST_Fdata) : new Float(0.00);
           result.V_Price.addElement(s2);
         
           
           
           ST_Cost  = resSet.getString("RETAIL_GOODS_DET_COST_PRICE");
           CM_Log("ST_Cost is :"+ST_Cost);
           s2 = (ST_Cost != null) ? new Float(ST_Cost) : new Float(0.00);        
           result.V_Price.addElement(s2);
          
         
           
           ST_Exchange  = resSet.getString("EXCHANGE_PRICE");
           CM_Log("ST_Exchange is :"+ST_Exchange);
           s2 = (ST_Exchange != null) ? new Float(ST_Exchange) : new Float(0.00);
           CM_Log("AAAAAAAAAAAAAAAA");
           result.V_Price.addElement(s2);
          
          }        
       catch (SQLException e)
        	{
        		System.out.println("Error:" + e);
        		data.DBRollback();
				data.DBClose();
          		result.i_result=CM_ERROR;
          		result.ST_ErrorMsg=CM_getSysMsg("E6");
            	return result;
          		
         	}    
    
       data.DBRollback();
	   data.DBClose();        
       return  result;
	} 


   
//==========================================================================
//Name:getModename()
//Author:	LiangChenGuo
//Date:		2001-04-05
//Discribtion:
//ReturnValue:ctAllShop
//			  i_result : CM_OK--------successful
//			  			 CM_IDNOTFIND--------Not find this TradeNo
//						 CM_ERRORBARCODE------Error BarCode
//			  V_Shop  :AllShop  type:TransSite;
//==========================================================================	
	
	public ctSendbackComm getModename(String ST_BarCode){
    
       ctSendbackComm result=new ctSendbackComm();
       
       if(ST_BarCode == null || ST_BarCode.trim() =="") {
       	   result.i_result=CM_IDEMPTY;
       	   return result;}
       	  
            
       
       CMData data=new CMData();
       
       //Get CommName and CommType
      
       String ST_Sql = "SELECT MODEL_CODE,MODEL_NAME,MODEL_TYPE FROM v_all_goods  WHERE "+
       "CODE = '" + ST_BarCode + "'";
      
       CM_Log("ejbChangeComm getModename sql is :" + ST_Sql);
      
       String ST_ModelCode,ST_ModelName,ST_CommType;
      
       int i_CommType;
          
       ResultSet   resSet;
       
       
      
       try{        
       	   data.DBConnect();
           resSet = data.DBSelect(ST_Sql);        
           
           if(resSet==null){
           		data.DBRollback();
				data.DBClose();
				result.i_result=CM_DBERROR;
				result.ST_ErrorMsg=CM_getSysMsg("E42");
            	return result;}        
           
           if(!resSet.next()){
           	 	data.DBRollback();
				data.DBClose();
             	result.i_result=CM_DBERROR;
				result.ST_ErrorMsg=CM_getSysMsg("E128");
            	return result;
           }
           
           //ST_ModelCode  = resSet.getString("MODEL_CODE");        
           
          
           ST_ModelName  = resSet.getString("MODEL_NAME");        
           
           if (ST_ModelName!="" && ST_ModelName!=null){
           		result.ST_OutModeName=ST_ModelName;
           		result.i_result=CM_OK;}
           else{
            	result.i_result=CM_ERROR;
            	result.ST_ErrorMsg=CM_getSysMsg("E6");
           }	
          
           //ST_CommType   = resSet.getString("MODEL_TYPE");
          }        
       catch (SQLException e)
        	{
        		System.out.println("Error:" + e);
        		data.DBRollback();
				data.DBClose();
          		result.i_result=CM_ERROR;
          		result.ST_ErrorMsg=CM_getSysMsg("E6");
            	return result;
          		
         	}    
    
       data.DBRollback();
	   data.DBClose();        
       return  result;
	} 












    
    
//==========================================================================
//Name:getCommType()
//Author:	LiangChenGuo
//Date:		2001-04-05
//Discribtion:
//ReturnValue:ctAllShop
//			  i_result : CM_OK--------successful
//			  			 CM_IDNOTFIND--------Not find this TradeNo
//						 CM_ERRORBARCODE------Error BarCode
//			  V_Shop  :AllShop  type:TransSite;
//==========================================================================	
	
	public int getCommType(String ST_BarCode){
    
       if(ST_BarCode == null) return CM_IDEMPTY;      
       if(ST_BarCode.trim() == "") return CM_IDEMPTY; 
       
       CMData data=new CMData();
       
       //Get CommName and CommType
      
       String ST_Sql = "SELECT MODEL_CODE,MODEL_NAME,MODEL_TYPE FROM v_all_goods  WHERE "+
       "CODE = '" + ST_BarCode + "'";
      
       CM_Log("ejbSendBackComm getCommType sql is :" + ST_Sql);
      
       String ST_ModelCode,ST_ModelName,ST_CommType;
      
       int i_CommType;
          
       ResultSet   resSet;
      
       try{        
       	   data.DBConnect();
           resSet = data.DBSelect(ST_Sql);        
           
           if(resSet==null){
           		data.DBRollback();
				data.DBClose();
            	return CM_DBERROR;}        
           
           if(!resSet.next()){
           	 	data.DBRollback();
				data.DBClose();
             	return CM_NOTFIND;
           }
           
           ST_ModelCode  = resSet.getString("MODEL_CODE");        
           ST_ModelName  = resSet.getString("MODEL_NAME");        
           ST_CommType   = resSet.getString("MODEL_TYPE");
          }        
       catch (SQLException e)
        	{
        		System.out.println("Error:" + e);
        		data.DBRollback();
				data.DBClose();
          		return CM_ERROR;
         	}    
           
           
       //get comm  type 
       if(ST_CommType.equals(CM_ST_COMTYPE1)) i_CommType = CM_COMMTYPE1;
         else if(ST_CommType.equals(CM_ST_COMTYPE2)) i_CommType = CM_COMMTYPE2;
           else if(ST_CommType.equals(CM_ST_COMTYPE3)) i_CommType = CM_COMMTYPE3;
             else if(ST_CommType.equals(CM_ST_COMTYPE4)) i_CommType = CM_COMMTYPE4;//服务类商品
               else return CM_SYSERROR;
       data.DBRollback();
	   data.DBClose();        
       return  i_CommType;
	} 
	
	
	public int update(CMData data,String ST_ID){
    
      	String ST_Sql;
            	
      	ST_Sql = "UPDATE retail_tran SET IF_DELETE="+CM_YES+" WHERE retail_tran_sn =";
		ST_Sql = ST_Sql +"'"+ ST_ID+"'";
		   	
		CM_Log("ejbsendback upadte sql is:"+ST_Sql);
        
        if (data.DBExecute(ST_Sql) != CM_OK){
         	data.DBRollback();
         	return CM_DBERROR;}
        return CM_OK;      	
           	    
	 } 	
	
	
//==========================================================================
//Name:getPlanComm()
//Author:	LiangChenGuo
//Date:		2001-04-05
//Discribtion:EJB's Romote Interface of Insert an Employee
//ReturnValue:ctAllShop
//			  i_result : CM_OK--------successful
//			  			 CM_IDNOTFIND--------Not find this TradeNo
//						 CM_ERRORBARCODE------Error BarCode
//			  V_Shop  :AllShop  type:TransSite;
//==========================================================================	
		
	public Vector  getPlanComm(String ST_PlanID,String ST_TradeCode){
		
		CMData data=new CMData();
		
		String ST_Sql;
        
        
        ST_Sql = "SELECT GOODS_SN,STORE_BATCH_CODE,MODEL_CODE"+
       			 " FROM RETAIL_GOODS_DETAIL WHERE SALE_PLAN_SN='" +ST_PlanID + "' AND RETIAL_TRAN_SN='"+ST_TradeCode+"'";
        
        CM_Log("ejbsendbackcomm   getPlanComm sql is"+ST_Sql);
        
       
        String  ST_One,ST_Two,ST_Thr;
        ResultSet   resSet;
        Vector V_commall=new Vector();
        
        
      try{
            
            data.DBConnect();
            resSet = data.DBSelect(ST_Sql);
           
            if(resSet==null){
           		data.DBRollback();
				data.DBClose();
            	return null;}        
            
            	 	             
            
            while (resSet.next()) {
            	
            	ST_One=resSet.getString("GOODS_SN");
            	if (ST_One!= null && ST_One.trim() != ""){
            		V_commall.addElement(ST_One);
            	}
            	
            
            	ST_Two=resSet.getString("STORE_BATCH_CODE");
            	if (ST_Two!= null && ST_Two.trim() != ""){
            		V_commall.addElement(ST_Two);
            	}
            	
            	
            	ST_Thr=resSet.getString("MODEL_CODE");
            	
            	
            	CM_Log("one is:"+ST_One+"two is:"+ST_Two+"thr is:"+ST_Thr);
            	
            	//if ((ST_One==null && ST_One.trim()== "") || (ST_Two== null && ST_Two.trim() == "") ){
            	
            	if (ST_One== null && ST_Two == null){	
            		V_commall.addElement(ST_Thr);
            	}
            	
            }
            
          }
        catch (SQLException e)
        	{ System.out.println("Error:" + e);
        		data.DBRollback();
				data.DBClose();
        	    return null;
        	}
        data.DBRollback();	    
        data.DBClose();   	    
        return V_commall;	
	}
	
//==========================================================================
//Name:checkComm()
//Author:	LiangChenGuo
//Date:		2001-04-05
//Discribtion:EJB's Romote Interface of Insert an Employee
//ReturnValue:ctAllShop
//			  i_result : CM_OK--------successful
//			  			 CM_IDNOTFIND--------Not find this TradeNo
//						 CM_ERRORBARCODE------Error BarCode
//			  V_Shop  :AllShop  type:TransSite;
//==========================================================================	
	
	
	
	public ctSendbackComm checkComm(String ST_TradeCode,Vector  V_InBarCode,String ST_TransSitID){
		
		ctSendbackComm result = new ctSendbackComm();
		result.i_result = CM_OK;
		

		//Connect the Data Pool
		
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		
		if(result.i_result != CM_OK)
		{
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			return result;
		}
		
		Account account = new Account();

		CM_Log("AAAAAAAAAAAAAAAAAAAAAA");
		
		//Get Account's detail
		result.i_result = account.getAllDetail(data,ST_TradeCode);
		
		if(result.i_result != CM_OK)
		{
			if(result.i_result == CM_NOTFIND)
				result.ST_ErrorMsg = CM_getSysMsg("E13");//查不到此交易
			else
				result.ST_ErrorMsg = CM_getSysMsg("E13"); //请查找此错误信息
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
		
		//是否已退
		Integer  I_back;
		
		I_back=(Integer)account.getIsDelete();
		int i_tmp=I_back.intValue();
		
		CM_Log("ejbsendback checkcomm I_back is :"+i_tmp);
		
		if (i_tmp!=CM_ACCOUNT_NORMAL)
		{
			CM_Log("this trade is not allow sendback");
			result.ST_ErrorMsg =CM_getSysMsg("E120");
			result.i_result = CM_NO;
			data.DBRollback();
			data.DBClose();
			return result;
		}
		CM_Log("BBBBBBBBBBBBBBBBBBBBBB");
						
		

	    String  ST_InBarCode;
	    String  ST_PlanID;
	    Integer I_Package;
	    Vector  V_Comm=new Vector();
	    String  BarCode;
	    
	    
	    AccountPlan accPlan;
	    accPlan = new AccountPlan();
		
		for(int i = 0;i < account.V_AccountPlan.size();i++)
		   {
				CM_Log("account.V_AccountPlan.size is"+account.V_AccountPlan.size());
				accPlan = (AccountPlan)account.V_AccountPlan.elementAt(i);
				
				ST_PlanID=(String)accPlan.ST_PlanID;
				
				I_Package=(Integer)accPlan.I_IsBatch;
				
				CM_Log("I_Package is:"+I_Package);					
				
				for(int j = 0;j < V_InBarCode.size();j++)
				   {
						ST_InBarCode=(String)V_InBarCode.elementAt(j);
						
						//判断不准确，该段代码存在问题，可以去掉？
						//陈华权注释。
						if (I_Package.intValue()==CM_BACK){
							if(accPlan.comm.hasThisBarCode(ST_InBarCode)){
								CM_Log(ST_PlanID+"中存在"+ST_InBarCode+"商品");
								result.account = account;
								result.i_result = CM_OK;
								//return result;
								}
							else{            
								CM_Log(ST_PlanID+"中不存在"+ST_InBarCode+"商品");
								result.ST_ErrorMsg =ST_PlanID+"中不存在"+ST_InBarCode+"商品";
								result.i_result = CM_NO;
								//return result;
							}
						}else{
							CM_Log(ST_PlanID+"中存在"+ST_InBarCode+"商品");
							result.account = account;
							result.i_result = CM_OK;
							
						}
						//---------------------------------
					                     
			       }                     
			    
			   
			   
			    
				
				if (I_Package.intValue()==CM_BACK){
					
					CM_Log("CCCCCCCCCCCCCCCCCCC");
					V_Comm=getPlanComm(ST_PlanID,ST_TradeCode);
					CM_Log("DDDDDDDDDDDDDDDDDDDD");
					for(int n = 0;n < V_Comm.size();n++){
						
						BarCode=(String)V_Comm.elementAt(n);
						
						if (!V_InBarCode.contains(BarCode)){
							CM_Log("请把打包的商品("+BarCode+")拿来");
							result.i_result = CM_NO;
							result.ST_ErrorMsg ="请把打包的商品("+BarCode+")拿来";
							return result;
						} 
						
					}	
				}	
			}
		
     

		//Commit this transaction
		data.DBCommit();
		data.DBClose();
		String s=result.ST_ErrorMsg;
  		CM_Log("result.msg is"+s);
		return result;
	}





//==========================================================================
//Name:SendbackCommCommit()
//Author:	LiangChenGuo
//Date:		2001-04-05
//Discribtion:EJB's Romote Interface of Insert an Employee
//ReturnValue:ctAllShop
//			  i_result : CM_OK--------successful
//			  			 CM_IDNOTFIND--------Not find this TradeNo
//						 CM_ERRORBARCODE------Error BarCode
//			  V_Shop  :AllShop  type:TransSite;
//==========================================================================	
	public ctSendbackComm SendbackCommCommit(String ST_TradeCode,Vector V_InBarCode
		,Float F_Money,String ST_Reson,String ST_TransSitID,String ST_EmployeeID,Vector V_qty)
	{
		
		ctSendbackComm result = new ctSendbackComm();

		result.i_result = CM_OK;
		


		//Connect the Data Pool
		
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		
		if(result.i_result != CM_OK)
		{
			data.DBClose();
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			return result;
		}
		


		//Check scaning comm 
		ctSendbackComm checkResult = new ctSendbackComm();
		checkResult = checkComm(ST_TradeCode,V_InBarCode,ST_TransSitID);
		
		if(checkResult.i_result != CM_OK)
		{
			result.i_result = checkResult.i_result;
			result.ST_ErrorMsg = checkResult.ST_ErrorMsg;
			data.DBRollback();
			data.DBClose();
			return result;
		}
		



		
		
		//Change Store Level
		StoreLevel stl = new StoreLevel();
		CommSet commIn = new CommSet();
		Account account = new Account();
		
		
		String   ST_InBarCode;
		Integer  I_qty;
		int      i_qty;
		Vector V_price=new Vector();
		
		for(int j = 0;j < V_InBarCode.size();j++){
			
			ST_InBarCode=(String)V_InBarCode.elementAt(j);
			
			
			// add price information
			CM_Log("+++++++111yyyyy");
			checkResult = getPrice(ST_TradeCode,ST_InBarCode);
			CM_Log("+++++++222yyyyy");
			if(checkResult.i_result != CM_OK)
			{
				result.i_result = checkResult.i_result;
				result.ST_ErrorMsg = checkResult.ST_ErrorMsg;
				return result;
			}
      		V_price=checkResult.V_Price;		
			
			
			
			
			
			I_qty=(Integer)V_qty.elementAt(j);
			i_qty=I_qty.intValue();
						
			result.i_result = commIn.AddinByBarCode(data,ST_InBarCode,i_qty,F_Money,CM_SENDBACK_IN,V_price);
			if(result.i_result != CM_OK)
			{	
				result.ST_ErrorMsg = CM_getSysMsg("E123");//系统错误
				data.DBRollback();
				data.DBClose();
				return result;
			}
				
		}
		
		
		
		//Make a new account value
		AccountPlan accPlan = new AccountPlan();
		Vector VAccPlan = new Vector();
		
		accPlan.ST_PlanID = CM_ST_SENDBACKCOMMPLANID;   //=004参见CMC参数定义文件
		accPlan.comm = commIn;
		VAccPlan.addElement(accPlan);
		account.V_AccountPlan= VAccPlan;
		
		
		Payment tmp_pay=new Payment();
		Vector  V_pay=new  Vector();
		
		tmp_pay.F_Money=F_Money;
		tmp_pay.ST_MoneyType=CM_RMB;
		tmp_pay.ST_PayType=CM_CASH;
		V_pay.addElement(tmp_pay); 
		account.V_Payment =V_pay;
		
		
		
		Integer I_delete;
		I_delete=new Integer(CM_ACCOUNT_SENDBACK);
		account.setIsDelete(I_delete);
		
		
		
		account.setAmount(F_Money);
		account.setTransSitID(ST_TransSitID);
		account.setEmployeeID(ST_EmployeeID);
		
		if (update(data,ST_TradeCode)==CM_OK)
		{
			
			//make account
			result.i_result = account.InsertAll(data);
			
			if(result.i_result != CM_OK)
			{
				result.ST_ErrorMsg = CM_getSysMsg("E123");
				data.DBRollback();
				data.DBClose();
				return result;
			}
			
		
			//In storelevel
			result.i_result = stl.CtrlFromCommset(data,CM_ST_BACKIN,commIn,
					account.getAccountID(),account.getTransSitID(),"");
			
			if(result.i_result != CM_OK)
			{	
				result.ST_ErrorMsg = CM_getSysMsg("E122");//调整退货库存出错
				data.DBRollback();
				data.DBClose();
				return result;
			}
			
		}
		else
		{
			result.i_result=CM_NO;
			result.ST_ErrorMsg =CM_getSysMsg("E123");
			return result;
		}
		
		
		//Commit this transaction
		data.DBCommit();
		data.DBClose();
		result.account = account;
		return result;
		
	}
	
}