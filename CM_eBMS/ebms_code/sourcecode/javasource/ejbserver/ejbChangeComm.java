package cm.ebms.cmc.cmcejb;
import java.sql.*;
import cm.*;
import cm.ebms.*;
import java.util.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
//==================================================================
//                                                                                           
//      Class IDCard    : ejbChangeComm.class   			            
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
public class ejbChangeComm extends CMCEjb {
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

public Float F_addprice=new Float(0.00);
public float f_addprice;

public Float F_initprice=new Float(0.00);
public float f_initprice;

public Float F_costprice=new Float(0.00);
public float f_costprice;

	
public  ctChangeComm getPrice(String ST_TradeCode,String ST_InBarCode){
	   
	  
        ctChangeComm result=new ctChangeComm();
      
      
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
           s2 = (ST_Fdata != null) ? new Float(ST_Fdata) : new Float(0.00);
           //result.V_Price.addElement(s2);
           
           this.f_addprice=s2.floatValue();
           this.f_initprice=(0-s2.floatValue());
                  
           
           
           
           ST_Cost  = resSet.getString("RETAIL_GOODS_DET_COST_PRICE");
           CM_Log("ST_Cost is :"+ST_Cost);
           s2 = (ST_Cost != null) ? new Float(ST_Cost) : new Float(0.00);        
           this.f_costprice=s2.floatValue();
           //result.V_Price.addElement(s2);
           
           CM_Log("1111111111111 f_initprice is "+this.f_initprice);
           CM_Log("1111111111111 f_addprice is "+this.f_addprice);
           CM_Log("1111111111111 f_costprice is "+this.f_costprice);
          
          
          
          
           ST_Exchange  = resSet.getString("EXCHANGE_PRICE");
           CM_Log("ST_Exchange is :"+ST_Exchange);
           s2 = (ST_Exchange != null) ? new Float(ST_Exchange) : new Float(0.00);
           CM_Log("AAAAAAAAAAAAAAAA");
           //result.V_Price.addElement(s2);
         
          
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
	
	public ctChangeComm getModename(String ST_BarCode){
    
       ctChangeComm result=new ctChangeComm();
       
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
//Name:update()
//Author:	LiangChenGuo
//Date:		2001-04-05
//Discribtion:
//ReturnValue:ctAllShop
//			  i_result : CM_OK--------successful
//			  			 CM_IDNOTFIND--------Not find this TradeNo
//						 CM_ERRORBARCODE------Error BarCode
//			  V_Shop  :AllShop  type:TransSite;
//==========================================================================	
	
	
	
	/*public int update(CMData data,String ST_ID){
    
      	String ST_Sql;
            	
      	ST_Sql = "UPDATE retail_tran SET IF_DELETE="+CM_ACCOUNT_CHANGECOMM+" WHERE retail_tran_sn =";
		ST_Sql = ST_Sql + ST_ID;
		   	
		CM_Log("ejbsendback upadte sql is:"+ST_Sql);
        
        if (data.DBExecute(ST_Sql) != CM_OK){
         	data.DBRollback();
         	return CM_DBERROR;}
        return CM_OK;      	
           	    
	 }*/ 	
	
	

//==========================================================================
//Name:checkComm()
//Author:	LiangChenGuo
//Date:		2001-04-05
//Discribtion:EJB's Romote Interface of Insert an Employee
//ReturnValue:ctAllShop
//			  i_result : CM_OK--------successful
//			  			 CM_IDNOTFIND--------Not find this TradeNo
//							 CM_ERRORBARCODE------Error BarCode
//			  V_Shop  :AllShop  type:TransSite;
//==========================================================================	
	public ctChangeComm checkComm(String ST_TradeCode,String ST_InBarCode
		,String ST_TransSitID)
	{
		
		ctChangeComm result = new ctChangeComm();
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



		//Get Account's detail
		CM_Log("+++++++222");	
		result.i_result = account.getAllDetail(data,ST_TradeCode);
		CM_Log("+++++++333"+result.i_result);	
		
		
		
		
		
		//是否已换
		Integer  I_back;
		
		I_back=(Integer)account.getIsDelete();
		int i_tmp=I_back.intValue();
		
		CM_Log("ejbchangecomm checkcomm I_back is :"+i_tmp);
		
		if (i_tmp!=CM_ACCOUNT_NORMAL && i_tmp!=CM_ACCOUNT_CHANGECOMM)
		{
			CM_Log("this trade is not allow changecomm");
			result.ST_ErrorMsg =CM_getSysMsg("E121");
			result.i_result = CM_NO;
			return result;
		}	
		
		
		
		
		
		if(result.i_result != CM_OK)
		{
			if(result.i_result == CM_NOTFIND)
				result.ST_ErrorMsg = CM_getSysMsg("E13");//查不到此交易
			else
				result.ST_ErrorMsg = CM_getSysMsg("E13");//请查找此错误信息
			data.DBRollback();
			data.DBClose();
			return result;
		}
		


		//Check every CommSet
		AccountPlan accPlan;
		for(int i = 0;i < account.V_AccountPlan.size();i++)
		{
			accPlan = new AccountPlan();
			accPlan = (AccountPlan)account.V_AccountPlan.elementAt(i);
			if(accPlan.comm.hasThisBarCode(ST_InBarCode)){
				result.account = account;
				result.i_result = CM_OK;
				return result;}
			else{
			CM_Log("此交易中不存在"+ST_InBarCode+"商品");
			}	
			
		}
		


		//Commit this transaction
		data.DBCommit();
		data.DBClose();
		result.i_result = CM_ERROR;
		result.ST_ErrorMsg = CM_getSysMsg("E14");//某些商品在此交易中不存在
		return result;
	}





//==========================================================================
//Name:changeCommCommit()
//Author:	LiangChenGuo
//Date:		2001-04-05
//Discribtion:EJB's Romote Interface of Insert an Employee
//ReturnValue:ctAllShop
//			  i_result : CM_OK--------successful
//			  			 CM_IDNOTFIND--------Not find this TradeNo
//							 CM_ERRORBARCODE------Error BarCode
//			  V_Shop  :AllShop  type:TransSite;
//==========================================================================	
	public ctChangeComm changeCommCommit(Vector V_Change,Vector V_Payment)
	{
		String ST_TradeCode,ST_InBarCode,ST_outBarCode;
		Float F_Money;
		String ST_Reson,ST_TransSitID,ST_EmployeeID;
		
		ST_TradeCode=(String)V_Change.get(0);
		ST_InBarCode=(String)V_Change.get(1);
		ST_outBarCode=(String)V_Change.get(2);
		CM_Log("111111111111");
		F_Money=(Float)V_Change.get(3);
		ST_Reson=(String)V_Change.get(4);
		ST_TransSitID=(String)V_Change.get(5);
		ST_EmployeeID=(String)V_Change.get(6);
			
		
		CM_Log(ST_TradeCode+"=="+ST_InBarCode+"=="+ST_outBarCode+"=="+F_Money+"=="+ST_Reson+"=="+ST_TransSitID+"=="+ST_EmployeeID);	
		
		
		
		ctChangeComm result = new ctChangeComm();
		result.i_result = CM_OK;
		
		
		//Connect the Data Pool
		CMData data = new CMData();
		result.i_result = data.DBConnect();
		
		
		if(result.i_result != CM_OK)
		{
			result.ST_ErrorMsg = CM_getSysMsg("E42");
			data.DBClose();
			return result;
		}
		


		
		//Check input information First
		ctChangeComm checkResult = new ctChangeComm();
		
		checkResult = checkComm(ST_TradeCode,ST_InBarCode,ST_TransSitID);
		if(checkResult.i_result != CM_OK)
		{
			result.i_result = checkResult.i_result;
			result.ST_ErrorMsg = checkResult.ST_ErrorMsg;
			return result;
		}
		
		
		
		
		// add price information
		CM_Log("+++++++111xxxxx");
		checkResult = getPrice(ST_TradeCode,ST_InBarCode);
		CM_Log("+++++++222xxxxx");
		if(checkResult.i_result != CM_OK)
		{
			result.i_result = checkResult.i_result;
			result.ST_ErrorMsg = checkResult.ST_ErrorMsg;
			return result;
		}
		
		this.f_addprice=((this.f_addprice)+(F_Money.floatValue()));
		
		CM_Log("222222222222222 f_addprice is "+this.f_addprice);
		CM_Log("222222222222222 f_initprice is "+this.f_initprice);
		CM_Log("222222222222222 f_costprice is "+this.f_costprice);
		
		this.F_addprice=new Float(this.f_addprice);
		this.F_initprice=new Float(this.f_initprice);
		this.F_costprice=new Float(this.f_costprice);
		
		
		
		
        Vector V_price=new Vector();
        //V_price=checkResult.V_Price;
        V_price.addElement(F_Money);
        V_price.addElement(this.F_costprice);
        		
	
		
		//Out comm
		CommSet comm = new CommSet();
		
		//正的		
		if(comm.AddinByBarCode(data,ST_outBarCode,CM_OUT,this.F_addprice,CM_SENDBACK_OUT,V_price) != CM_OK)
		{
			result.ST_ErrorMsg = CM_getSysMsg("E11");//没有这个商品
			result.i_result = CM_NOTFIND;
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
		//负的
		if(comm.AddinByBarCode(data,ST_InBarCode,CM_IN,this.F_initprice,CM_SENDBACK_IN,V_price) != CM_OK)
		{
			result.ST_ErrorMsg = CM_getSysMsg("E11");//没有这个商品
			result.i_result = CM_NOTFIND;
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
		
		CM_Log("333333333333333 f_addprice is "+this.f_addprice);
		CM_Log("333333333333333 f_initprice is "+this.f_initprice);
		CM_Log("333333333333333 f_costprice is "+this.f_costprice);
		
		
		
		//Make a new account
		Account account = new Account();
		
		Vector VAccPlan = new Vector();
		AccountPlan accPlan = new AccountPlan();
		
		
		accPlan.ST_PlanID = CM_ST_CHANGECOMMPLANID; //=003参见CMC参数定义文件
		accPlan.comm = comm;
		VAccPlan.addElement(accPlan);
		account.V_AccountPlan= VAccPlan;
		
		
		account.V_Payment = V_Payment;
		
		
		account.setAmount(F_Money);
		account.setTransSitID(ST_TransSitID);
		account.setEmployeeID(ST_EmployeeID);
		
		
		Integer  I_delete;
		I_delete=new Integer(CM_ACCOUNT_CHANGECOMM);
		account.setIsDelete(I_delete);
		
		
		
		
		
		//if (update(ST_TradeCode)==CM_OK)
		//{
		
		result.i_result = account.InsertAll(data);
		
		
		
		if(result.i_result != CM_OK)
		{
			result.ST_ErrorMsg = CM_getSysMsg("E129");
			data.DBRollback();
			data.DBClose();
			return result;
		}
        
        //In comm
        CommSet commIn = new CommSet();
		result.i_result = commIn.AddinByBarCode(data,ST_InBarCode,CM_IN,
				CM_SENDBACK_IN);
				
		if(result.i_result != CM_OK)
		{	
			result.ST_ErrorMsg = CM_getSysMsg("E11");//没有这个商品
			result.i_result = CM_NOTFIND;
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
				
		//out comm
		CommSet commOut = new CommSet();
		result.i_result = commOut.AddinByBarCode(data,ST_outBarCode,CM_OUT,
				CM_SENDBACK_OUT);
		if(result.i_result != CM_OK)
		{	
			result.ST_ErrorMsg = CM_getSysMsg("E11");//没有这个商品
			result.i_result = CM_NOTFIND;
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
		
		
		
		
		
		//Change Store Level
		StoreLevel stl = new StoreLevel();
		if(result.i_result != CM_OK)
		{	
			result.ST_ErrorMsg = CM_getSysMsg("E130");//系统错误
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
		
		CM_Log("This is the In store Level");
		//In storelevel
		result.i_result = stl.CtrlFromCommset(data,CM_ST_CHANGEIN,commIn,
				account.getAccountID(),account.getTransSitID(),"");
		if(result.i_result != CM_OK)
		{	
			result.ST_ErrorMsg = CM_getSysMsg("E125");//调整换入商品库存出错
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
		
		CM_Log("This is the Out store Level");
		//out storelevel
		result.i_result = stl.CtrlFromCommset(data,CM_ST_CHANGEOUT,commOut,
				account.getAccountID(),account.getTransSitID(),"");
		if(result.i_result != CM_OK)
		{	
			result.ST_ErrorMsg = CM_getSysMsg("E126");//调整换出商品库存出错
			data.DBRollback();
			data.DBClose();
			return result;
		}
		
		//else
		//{
		//	result.i_result=CM_NO;
		//	result.ST_ErrorMsg =CM_getSysMsg("E124");
		//	return result;
		//}
		
		CM_Log("This is the Out store Level END");

		
		//Commit this transaction
		data.DBCommit();
		CM_Log("This is the Out store Level Commit End");
		data.DBClose();
		result.account = account;
		CM_Log("This is the Out store Level return");
		return result;
	}
	
}