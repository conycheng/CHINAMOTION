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
//import javax.rmi.PortableRemoteObject;
import javax.sql.*;
import java.util.Date;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
//import cm.ebms.cmc.cmcbusobj.billobj.*;
//import cm.ebms.cmc.cmcbusobj.customer.personal.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;
import com.cm.*;
import com.cm.db.* ;
/**
                                                                                           
	描述           ejbSalesBean.class<br>  			                                       
								 这是一个商品销售的Session Bean对象，其中包括商品销售的几个处理过程<br>
	@author        Larry.Qin<br>                                                        
	@since     		 2001-03-30<br>       															         
	@version       1.0<br>                                                                                        
 */
public class ejbSalesBean extends CMCEjb //implements javax.ejb.SessionBean 
{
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
	public int i_IsDelete = CM_UNDELETED;
	/**
    描述             : getBaseInfo(方法名称)<br>
                      根据前台输入的商品编号和商品数量，得到商品的品类编号和商品的参考价格<br>
    @param		        ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    									CT_Input
    @return           ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    @author           Larry.Qin<br>
    @since            2001-4-18 17:30
   **/
	public ctSales getBaseInfo(ctSales CT_Input){
		//变量定义
		GoodsInfo  GoodsItem;
		String ST_Sql="";
		ResultSet resSet;
		String ST_Temp;
		Float F_Temp;
		ctSales CT_Sales = new ctSales();
		StoreLevel SC_StoreLevel = new StoreLevel();
		
		//取前台传过来的员工编号和店面编号
		CT_Sales.ST_StoreId=CT_Input.ST_StoreId;
		CT_Sales.ST_EmpId = CT_Input.ST_EmpId;
		
		
		com.cm.db.DBConnectFactory factory = new DBConnectFactory();
		CMData data = factory.createCMData();
		//进行数据库连接
		
		
		try{
		    if(data.DBConnect() != 0) {
			    CT_Sales.i_result = CM_ERROR;
			    CT_Sales.ST_ErrorMsg=CM_getSysMsg("E42");
			    return CT_Sales;
		    }
		    CM_Log("dd");
		//从前台传到后台的数据进行分析，得到商品的品类编码、品类名称和商品的基本价格；
		//如果该店面的价格信息存在，则取该店面的价格信息，如果没有则取店面为’0‘的价格信息
			for(int i=0;i<CT_Input.V_Comm.size();i++){
				CM_Log("Vector size :"+CT_Input.V_Comm.size());
				GoodsItem = new GoodsInfo();
				GoodsItem =(GoodsInfo)CT_Input.V_Comm.elementAt(i);
				ST_Sql="SELECT BASIC_PRICE.BASIC_UNITPRICE,V_ALL_GOODS.MODEL_NAME,V_ALL_GOODS.MODEL_CODE FROM BASIC_PRICE,V_ALL_GOODS WHERE BASIC_PRICE.MODEL_CODE = V_ALL_GOODS.MODEL_CODE AND V_ALL_GOODS.CODE ="+CM_setSQLString(GoodsItem.ST_BarCode)+" AND "+" BASIC_PRICE.STOR_ID= "+CM_setSQLString(GoodsItem.ST_StoreId);
				CM_Log(ST_Sql);
				resSet = data.DBSelect(ST_Sql);
				//如果本店面没有该商品，则查找店面编号为0的商品基本价格
				if(!resSet.next()){
					ST_Sql="SELECT BASIC_PRICE.BASIC_UNITPRICE,V_ALL_GOODS.MODEL_NAME,V_ALL_GOODS.MODEL_CODE FROM BASIC_PRICE,V_ALL_GOODS WHERE BASIC_PRICE.MODEL_CODE = V_ALL_GOODS.MODEL_CODE AND V_ALL_GOODS.CODE ="+CM_setSQLString(GoodsItem.ST_BarCode)+" AND BASIC_PRICE.STOR_ID='0'";
					CM_Log(ST_Sql);
					resSet = data.DBSelect(ST_Sql);
					//如果以上商品查找不到，则认为是四类商品，取商品的品类编码和品类名称
					if(!resSet.next()){
						ST_Sql="SELECT V_ALL_GOODS.MODEL_NAME,V_ALL_GOODS.MODEL_CODE FROM V_ALL_GOODS WHERE V_ALL_GOODS.CODE ="+CM_setSQLString(GoodsItem.ST_BarCode);
						CM_Log(ST_Sql);
						resSet = data.DBSelect(ST_Sql);
						
						//如果以上查询都没有找到商品则认为是该商品不存在，给前台报错
						if(!resSet.next()){
							data.DBClose();
							CT_Sales.i_result=CM_ERROR;
							CT_Sales.ST_ErrorMsg=CM_getSysMsg("E43");
							return CT_Sales;
						}else{
						
								GoodsItem.ST_ModelCode=resSet.getString("MODEL_CODE");
								CM_Log("ModelCode is:"+GoodsItem.ST_ModelCode);
								GoodsItem.ST_ModelName = resSet.getString("MODEL_NAME");
								CM_Log("ModelName is:"+GoodsItem.ST_ModelName);
						}
						
						
					}else{

							GoodsItem.ST_ModelCode=resSet.getString("MODEL_CODE");
							CM_Log("ModelCode is:"+GoodsItem.ST_ModelCode);
							GoodsItem.ST_ModelName = resSet.getString("MODEL_NAME");
							CM_Log("ModelName is:"+GoodsItem.ST_ModelName);
							ST_Temp = resSet.getString("BASIC_UNITPRICE");
							F_Temp = (ST_Temp!= null) ? new Float(ST_Temp):null;
							GoodsItem.F_BasicPrice =F_Temp;
							CM_Log("Basic Price is:"+GoodsItem.F_BasicPrice);
						}
						

				}else{

						GoodsItem.ST_ModelCode=resSet.getString("MODEL_CODE");
						CM_Log("ModelCode is:"+GoodsItem.ST_ModelCode);
						GoodsItem.ST_ModelName = resSet.getString("MODEL_NAME");
						CM_Log("ModelName is:"+GoodsItem.ST_ModelName);
						ST_Temp = resSet.getString("BASIC_UNITPRICE");
						F_Temp = (ST_Temp!= null) ? new Float(ST_Temp):null;
						GoodsItem.F_BasicPrice =F_Temp;
						CM_Log("Basic Price is:"+GoodsItem.F_BasicPrice);

				}
				

				//把已整理后的商品对象压到传输通道中
				
				CT_Sales.i_result=SC_StoreLevel.StoreCommSet(data,GoodsItem.ST_BarCode,new Long(GoodsItem.I_Qty.intValue()),GoodsItem.ST_StoreId,"",CM_ST_RETAILOUT);	
				if (CT_Sales.i_result<0){
					CT_Sales.ST_ErrorMsg=SC_StoreLevel.getRespText();
					return CT_Sales;
				}
				CT_Sales.V_Comm.addElement(GoodsItem);
			}
		}catch(SQLException e){
			data.DBClose();
			CT_Sales.i_result=CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E44");
			return CT_Sales;
		}
		CM_Log("-------------------------------The Vector size is :"+CT_Sales.V_Comm.size());
		for(int i=0;i<CT_Sales.V_Comm.size();i++){
			GoodsItem = new GoodsInfo();
			GoodsItem = (GoodsInfo)CT_Sales.V_Comm.elementAt(i);
			CM_Log("<<<<<<<<<<<<<<<<<<<<<The BarCode is>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>:"+GoodsItem.ST_BarCode);
		}
		CT_Sales.i_result = CM_OK;
		CT_Sales.V_Payment = CT_Input.V_Payment;
		return CT_Sales;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	/**
	  描述             :qtyGoodsSalesPlan<br>
	                    对销售商品的销售计划权限，销售价格等信息进行判断，并整理商品信息，返回给前台显示<br>
	  @param						ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
	  									CT_Input  
	  @return 					ctSales(数据传输通道对象，用于与前台程序传输数据)<br>  
	  @author 					Larry.Qin<br>                                          
	  @since  					2001-4-18 17:30                                        
	  */
	public ctSales qtyGoodsSalesPlan(ctSales CT_Input){
		CM_Log("==================="+CT_Input.toString());
		//变量定义	
		CM_Log(CT_Input.ST_StoreId);
		CM_Log(CT_Input.ST_EmpId);
		String ST_EmpId =CT_Input.ST_EmpId;							//员工登陆号
		String ST_StoreId = CT_Input.ST_StoreId;				//店面号
		String ST_SalePlan="";													//销售计划编号
		String ST_Sql = "";															//SQL语句
		String ST_RoleId="";														//角色编号
		int i_Num=0;																		//商品的数量或者是商品包的数量
		int i_Return;																		//函数执行返回值
		float f_ActualPrice =0;													//商品或者是商品包的实际价格
		float f_UnitPrice=0;														//商品的单价
		Float F_SumPrice;																//销售价格
		GoodsInfo GoodsItem,Temp_Info,Temp_Info1;				//临时的商品对象
		
		com.cm.db.DBConnectFactory factory = new DBConnectFactory();	
		
		CMData data = factory.createCMData();										//数据库操作对象
		
		ctSales CT_Sales = new ctSales();								//数据传输通道
		CommSet CS_CommSet = new CommSet();							//商品集
		ResultSet resSet;																//结果集									、	
		Vector V_GoodsOrderByPlan = new Vector();				//按销售计划存放商品
		Vector V_UnBatchSalePlan = new Vector();				//存放非打包商品
		Vector V_BatchSalePlan = new Vector();					//存放打包商品
		Vector V_GoodsTemp = new Vector();							//临时存放商品
		Vector V_SalePlan  = new Vector();							//存放销售计划
		Vector V_CommSet = new Vector();								//存放商品集
		Vector V_SumPrice = new Vector();								//存放每个销售计划的总和;
		Vector V_GoodsItem;															//存放销售商品对象
		CommSet CS_StoreLevel = new CommSet();					//用于调库存
		
		
		CM_Log(CT_Input.ST_StoreId);
		CM_Log(CT_Input.ST_EmpId);
		//先执行第一步操作，如果失败，则返回
		CT_Input = getBaseInfo(CT_Input);
		SalesPlan SP_SalePlan = new SalesPlan();
		//连接数据库
		try {
		if(data.DBConnect() != 0) {
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Sales;
		}
		}catch(SQLException e) {
		    CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Sales;
		}
		CM_Log("to this");
		//如果第一步操作执行不成功，则返回
		if(CT_Input.i_result != CM_OK){
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg = CT_Input.ST_ErrorMsg;
			return CT_Sales;
		}
		V_GoodsTemp = CT_Input.V_Comm;
		CM_Log(CT_Input.ST_EmpId);
		CM_Log(CT_Input.ST_StoreId);
		CM_Log("the size of V_GoodsTemp is:"+CT_Input.V_Comm.size());
		
		//按照销售计划进行排序，并对前台没有输入实际价格和销售计划的情况进行处理，
		//设定商品的实际价格为商品的基准价格，销售计划设为’0‘；并把相同销售计划相
		//同的商品加一个商品集中，并对同一类销售计划的商品进行是否符合该销售计划和
		//实际销售价格的检测,并对同一种销售计划的前台输入的价格进行统计，作为价格判断使用
  	for(int i=0;i<V_GoodsTemp.size();i++){
  		CM_Log("this the No."+i);
  		CM_Log("the i is:"+i);
  		GoodsItem = new GoodsInfo();
  		//把商品对象按照相同的销售计划压到一个矢量表中
  		V_GoodsOrderByPlan.addElement(V_GoodsTemp.elementAt(i));
  		GoodsItem=(GoodsInfo)V_GoodsTemp.elementAt(i);
  		//如果没有输入销售计划，则默认为0销售计划
  		if(GoodsItem.ST_SalePlan == null){
	  		GoodsItem.ST_SalePlan = "0";
	  	}
	  	//如果前台没有输入实际价格的时候，则在价格累加的时候设为0
	  	if(GoodsItem.F_ActualPrice!=null){
	  		f_ActualPrice = GoodsItem.F_ActualPrice.floatValue();
	  	}else{
	  		f_ActualPrice = 0;
	  	}
	  	CM_Log("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
	  	CM_Log("The BarCode is: "+GoodsItem.ST_BarCode);
	  	CM_Log("The Price is: "+GoodsItem.F_ActualPrice);
  		V_GoodsOrderByPlan.addElement(GoodsItem);
  		V_SalePlan.addElement(GoodsItem.ST_SalePlan);
  		CS_CommSet = new CommSet();
  		//把所有的相同销售计划的商品项添加到一个商品集中
  		//　构造一个矢量表，存放一个商品对象，然后把他放到商品集中
  				V_GoodsItem = new Vector();
  				V_GoodsItem.addElement(GoodsItem);
  				CM_Log("<<<<<<<<<<<<BBBBBBBBBBB>>>>>>>>>"+GoodsItem.F_BasicPrice);
  				CM_Log("<<<<<<<<<<<<BBBBBBBBBBB>>>>>>>>>"+GoodsItem.F_ActualPrice);
  		//如果把商品加入到商品集中不成功，则返回
  		i_Return = CS_CommSet.AddinByBarCode(data,GoodsItem.ST_BarCode,
  					GoodsItem.I_Qty.intValue(),GoodsItem.F_ActualPrice,
  					GoodsItem.ST_SalePlan,V_GoodsItem);
  					
  		if (i_Return < CM_OK ){
  			data.DBClose();
	  		CT_Sales.i_result = CM_ERROR;
	  		CT_Sales.ST_ErrorMsg=CM_getSysMsg("E45");
				return CT_Sales;
			}
			//把商品加入到商品集中，用于调整库存
  		CS_StoreLevel.AddinByBarCode(data,GoodsItem.ST_BarCode,GoodsItem.I_Qty.intValue(),GoodsItem.F_ActualPrice,GoodsItem.ST_SalePlan,V_GoodsItem);
  		for(int j=i+1;j<V_GoodsTemp.size();j++){
  			CM_Log("the j is:"+j);
  			Temp_Info=new GoodsInfo();
  			Temp_Info=(GoodsInfo)V_GoodsTemp.elementAt(j);
  			CM_Log("The BarCode is: "+Temp_Info.ST_BarCode);
  	//Leon Test Tag----------------------------------
	  	CM_Log("The Price is: "+Temp_Info.F_ActualPrice);
  			Temp_Info1 = new GoodsInfo();
  			Temp_Info1 = (GoodsInfo)V_GoodsTemp.elementAt(i);
  			if(Temp_Info.ST_SalePlan.equals(Temp_Info1.ST_SalePlan)){
  				if(Temp_Info.ST_SalePlan == null){
			  		 Temp_Info.ST_SalePlan = "0";
			  	}
			  	if(Temp_Info.F_ActualPrice!=null){
			  		f_ActualPrice =f_ActualPrice + Temp_Info.F_ActualPrice.floatValue();
			  		CM_Log("The f_ActualPrice is:>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>>"+f_ActualPrice);
			  	}
  				V_GoodsOrderByPlan.addElement(Temp_Info);
  				//　构造一个矢量表，存放一个商品对象，然后把他放到商品集中
  				V_GoodsItem = new Vector();
  				V_GoodsItem.addElement(Temp_Info);
  				CM_Log("<<<<<<<<<<<<BBBBBBBBBBB>>>>>>>>>"+Temp_Info.F_BasicPrice);
  				CM_Log("<<<<<<<<<<<<BBBBBBBBBBB>>>>>>>>>"+Temp_Info.F_ActualPrice);
  				//如果把商品加入到商品集中不成功，则返回
  				i_Return = CS_CommSet.AddinByBarCode(data,Temp_Info.ST_BarCode,Temp_Info.I_Qty.intValue(),Temp_Info.F_ActualPrice,GoodsItem.ST_SalePlan,V_GoodsItem);
  				if (i_Return < CM_OK ){
		  			data.DBClose();
			  		CT_Sales.i_result = CM_ERROR;
			  		CT_Sales.ST_ErrorMsg=CM_getSysMsg("E45");
						return CT_Sales;
					}
					//把商品加入到商品集中，用于调整库存
  				CS_StoreLevel.AddinByBarCode(data,Temp_Info.ST_BarCode,Temp_Info.I_Qty.intValue(),Temp_Info.F_ActualPrice,GoodsItem.ST_SalePlan,V_GoodsItem);
  				//如果
  				V_GoodsTemp.remove(j);
  				j = j-1;
  				CM_Log("the after remove Vector is:"+V_GoodsTemp.size());
  			}
  		}
  		//把相同的销售计划的商品集添加到一个矢量表中
  		V_CommSet.addElement(CS_CommSet);
  		//把相对应的价格总和也添加到一个矢量表中
  		CM_Log("gg");
  		if(f_ActualPrice == 0){
  			F_SumPrice = null;
  		}else{
  			F_SumPrice = new Float(f_ActualPrice);
  		}
  		CM_Log("The F_SumPrice is <<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<<"+F_SumPrice);
  		V_SumPrice.addElement(F_SumPrice);
  	}
  	//判断该员工和该店面是否可以使用该销售计划
  	ST_Sql = "SELECT ROLE_ID FROM EMPLOYEE WHERE PERS_USERNAME = "+CM_setSQLString(CT_Input.ST_EmpId);
  	CM_Log(ST_Sql);
  	resSet = data.DBSelect(ST_Sql);
  	CM_Log(data.getDBError()); 
  	
		try{
		
			if(resSet.next()){
				ST_RoleId= resSet.getString("ROLE_ID");
			}else{
	  		CM_Log("dd");
	  		data.DBClose();
	  		CT_Sales.i_result = CM_ERROR;
	  		CT_Sales.ST_ErrorMsg=CM_getSysMsg("E46");
				return CT_Sales;
			}
			
		}catch(SQLException e){
			//data.DBRollback();
  		data.DBClose();
  		CT_Sales.i_result = CM_ERROR;
  		CT_Sales.ST_ErrorMsg=CM_getSysMsg("E41");
			return CT_Sales;
		}
		//判断销售商品的品类、销售人员的角色，店面是否可以使用该销售计划；
		if(!checkModelAndPlan(data,V_SalePlan,V_CommSet,ST_RoleId,ST_StoreId)){
  		data.DBClose();
  		CT_Sales.i_result = CM_ERROR;
  		CT_Sales.ST_ErrorMsg=CM_getSysMsg("E47");
  		CM_Log("================ejbSalesBean.qtyGoodsSalesPlan.checkModelAndPlan=============false");
			return CT_Sales;
		}
		Vector V_AccountPlan = new Vector();
		Vector temp_CommSet = new Vector();
		//对销售商品的销售价格进行判断
		CM_Log("ttttttttttttttttttttttt");
		temp_CommSet = checkPrice(data,V_SalePlan,V_CommSet,V_SumPrice,ST_StoreId);
		CM_Log("Start checkPrice function");
		if( temp_CommSet == null){
			CM_Log("checkPrice function is failed");
  		data.DBClose();
  		CT_Sales.i_result = CM_ERROR;
  		CT_Sales.ST_ErrorMsg=CM_getSysMsg("E48");
			return CT_Sales;
		}
		CT_Sales.V_AccountPlan = setAccountPlan(V_SalePlan,temp_CommSet);
		CM_Log("The CT_Sales.V_AccountPlan size is:"+CT_Sales.V_AccountPlan.size());
		//构造前台需要的数据返回。
		CT_Sales.i_result = CM_OK;
		CT_Sales.ST_EmpId=CT_Input.ST_EmpId;
		CT_Sales.ST_StoreId=CT_Input.ST_StoreId;
 		CT_Sales.V_Comm = DisplayInfo(temp_CommSet);
 		CT_Sales.CS_Set = CS_StoreLevel;
 		CT_Sales.V_Payment = CT_Input.V_Payment;
  	return CT_Sales;
  }
  
  
  
  
  
  /**
    描述             : SubmitPayment<br>
    				           对销售的商品和交易付款进行库操作<br>
    @param						ctSales(数据传输通道对象，用于与前台程序传输数据)<br>
    								 	CT_Input  
	  @return 					ctSales(数据传输通道对象，用于与前台程序传输数据)<br>  
	  @author 					Larry.Qin<br>                                          
	  @since  					2001-4-18 17:30                                        
    */
  public ctSales SubmitPayment(ctSales CT_Input){
  	CM_Log("===================SubmitPayment.start===================");
  	//变量定义
  	ctSales CT_Sales = new ctSales();
  	Payment PI_Item = new  Payment();
  	AccountPlan AP_Plan;
  	Account A_All = new Account();
  	String ST_Sql="";
  	int i_SerialNo=0;
  	float f_Amount=0;
  	int i_Qty=0;
  	com.cm.db.DBConnectFactory factory = new DBConnectFactory();
  	CMData data = factory.createCMData();
  	//连接数据库
  	//执行第一,第二步操作
  	CT_Sales =qtyGoodsSalesPlan(CT_Input);
  	if(CT_Sales.i_result != CM_OK){
  		return CT_Sales;
  	}
  	try {
  	if(data.DBConnect() != 0) {
			CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Sales;
		}
	} catch(SQLException e) {
	    
	    CT_Sales.i_result = CM_ERROR;
			CT_Sales.ST_ErrorMsg=CM_getSysMsg("E42");
			return CT_Sales;
	}
		
		
  	
  	 
  	//对交易进行处理，得到交易记录的总金额和总数量
  	for(int i=0; i<CT_Sales.V_AccountPlan.size();i++){
  		AP_Plan = new AccountPlan();
  		AP_Plan =(AccountPlan)CT_Sales.V_AccountPlan.elementAt(i);
  		CM_Log("The F_Amount is:"+AP_Plan.F_Amount);
  		f_Amount = f_Amount + AP_Plan.F_Amount.floatValue();
  		CM_Log("f_Amount is:"+f_Amount);
  		i_Qty  = i_Qty + AP_Plan.I_GoodCount.intValue();
  		CM_Log("i_Qty is: "+i_Qty);
  	}
  	
  	
  	A_All.setCustomerID(CT_Input.ST_CustId);
  	A_All.setRemark(CT_Input.ST_Remark);
  	A_All.setTransSitID(CT_Sales.ST_StoreId);
  	A_All.setCount(new Integer(i_Qty));
  	A_All.setAmount(new Float(f_Amount));
  	A_All.V_AccountPlan = CT_Sales.V_AccountPlan;
  	if(this.i_IsDelete == CM_UNDELETED) A_All.V_Payment = CT_Sales.V_Payment;
  	CM_Log("The Size of V_Payment is:"+A_All.V_Payment.size()+"++++++++++++++++++++++++++++++++");
  	A_All.setEmployeeID(CT_Sales.ST_EmpId);
  	CM_Log("Before start Account.Update");
  	A_All.setIsDelete(new Integer(this.i_IsDelete));
  	
  	if (A_All.InsertAll(data) != CM_OK){
  		CM_Log("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<Insert All Error>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
  		data.DBRollback();
  		data.DBClose();
  		CT_Sales.i_result = CM_ERROR;
  		CT_Sales.ST_ErrorMsg=CM_getSysMsg("E49");
  		return CT_Sales;
  	}
  	if(this.i_IsDelete == CM_UNDELETED){
  		
  	StoreLevel storelevel = new StoreLevel();
      String ST_BillId = ""; 
 		
 		CM_Log("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<Start Storelevel>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
    CT_Sales.i_result = storelevel.CtrlFromCommset(data,CM_ST_RETAILOUT,CT_Sales.CS_Set,A_All.getAccountID(),CT_Sales.ST_StoreId,"");        
    CM_Log("<<<<<<<<<<<<<<<<<<<<<<<<<<<<<End Storelevel>>>>>>>>>>>>>>>>>>>>>>>>>>>>>");
    CM_Log("The i_result is:"+CT_Sales.i_result);
    if(CT_Sales.i_result != CM_OK){
    	CT_Sales.i_result = CM_ERROR;
	    CT_Sales.ST_ErrorMsg =storelevel.getRespText();// CM_getSysMsg(CM_MSG_INSERTERROR);
	    data.DBRollback(); 
	    data.DBClose();
	    return CT_Sales;                                                                                                                           		
	  }
	  }
	  data.DBCommit();
	  data.DBClose();
	  CT_Sales.V_AccountPlan.clear();
	  CT_Sales.V_AccountPlan.addElement(A_All);                                                                                                                          			
    CT_Sales.i_result = CM_OK;
    CM_Log("return to return statement");
		return CT_Sales;
	}
	                                                                                                                                        
  
  
  
  
  
  
  
  
  
  
   
  /**
    描述             : checkModelAndPlan<br>
    				          对销售商品的品类、员工角色、店面是否与销售计划相符合进行判断<br>
    @param		        CMData(数据库控制对象)<br>       
											data<br>                     
		@param						Vector(销售计划的矢量表)<br>       
											V_Plan                          
		@param		        Vector(商品集合的矢量表)<br>       
											V_Set<br>                     
		@param						String(员工角色编号)<br>       
											ST_RoleId                          
		@param		        String(销售店面编号)<br>       
											ST_StoreId<br>                     								
	  @return           Vector(已进行价格判断通过销售商品集合的矢量表,如果价格检测失败，返回null)<br>       
	  @author           Larry.Qin<br>                      
	  @since            2001-4-18 17:30           
    */
  public boolean checkModelAndPlan(CMData data,Vector V_Plan, Vector V_Set,String ST_RoleId,String ST_StoreId){
  	String ST_Plan ="";
  	String ST_ToDay="";
  	CommSet CS_CommSet;
  	Date D_Day = new Date();
  	CM_Log("V_Plan size is:"+V_Plan.size());
  	CM_Log("V_Set size is:"+V_Set.size());
  	CM_Log("V_Role is:"+ST_RoleId);
  	CM_Log("V_Store is:"+ST_StoreId);
  	SalesPlan SP_SalePlan = new SalesPlan();
  	int i_CommNum=0;
  	for(int j=0;j<V_Plan.size();j++){
  		CS_CommSet = new CommSet();
  		ST_Plan=(String)V_Plan.elementAt(j);
  		CS_CommSet = (CommSet)V_Set.elementAt(j);
  		if(SP_SalePlan.getAllDetail(data,ST_Plan)!= CM_OK){
  			CM_Log("getAllDetail");
  			return CM_CHECKERROR;
  		}
  		//========================销售计划的时间范围时候符合=============
  		ST_ToDay = CM_DatetoString(D_Day,9);
  		CM_Log("ToDay: "+ST_ToDay);
  		CM_Log("Start Day: "+SP_SalePlan.getBeginTime());
  		CM_Log("End Day: "+SP_SalePlan.getEndTime());
  		//如果当天的日期小于销售计划的起始日期，则销售计划不可使用,
  		//如果当天日期大于销售计划的结束日期，销售计划也不可用
  		if (SP_SalePlan.getBeginTime() !=null){
  			CM_Log("ToDay: "+SP_SalePlan.getBeginTime());
	  		if (ST_ToDay.compareTo(SP_SalePlan.getBeginTime()) < 0){
	  			CM_Log("false");
	  			return false;
	  		}
	  	}
	  	
	  	if (SP_SalePlan.getEndTime() !=null){
	  		CM_Log("ToDay: "+SP_SalePlan.getEndTime());
	  		if (ST_ToDay.compareTo(SP_SalePlan.getEndTime()) > 0){
	  				CM_Log("false");
	  			return false;
	  		}
	  	}
	  	
  		//========================END====================================
  		for(int i =0 ;i < SP_SalePlan.VRoleRightsDetail.size(); i++)
			{
				Role_Rights rr = new Role_Rights();
				rr = (Role_Rights)SP_SalePlan.VRoleRightsDetail.elementAt(i);
				CM_Log(rr.getRole_ID());
			}
  		if(!SP_SalePlan.RoleFitThisPlan(ST_RoleId)){
  			CM_Log("check RoleId");
  			return CM_CHECKERROR;
  		}
  		CM_Log("StoreId is:"+ST_StoreId);
  		
  		if(!SP_SalePlan.StoreFitThisPlan(ST_StoreId)){
  			CM_Log("checkStoreLevel");
  			return CM_CHECKERROR;
  		}
  		for(int i=0;i<SP_SalePlan.VSalePlanStoreDetail.size();i++){
  			SalePlan_Store ss_Store = new SalePlan_Store();
			  ss_Store=(SalePlan_Store)SP_SalePlan.VSalePlanStoreDetail.elementAt(i);
			  CM_Log(ss_Store.getStore_ID());
			}
			//有问题------------------------------------》
			i_CommNum =SP_SalePlan.fitThisPlan(CS_CommSet);
			//------------------------------------------》
			CM_Log("the Comm is:"+i_CommNum);
  		if(i_CommNum <= CM_OK){
  			CM_Log("checkCommSet");
  			return CM_CHECKERROR;
  		}
  		
  		
  	}
  	return CM_CHECKPASS;
  }
  
  
  
  
  
  
  
  /**
    描述             	: checkPrice<br>
                     	对商品的价格进行检测，返回的是商品集的矢量对象(商品集中的非打包商品带有正确的价格信息，打包计划的价格附在销售计划上) <br>
	  @param		        CMData(数据库控制对象)<br>       
											data<br>                     
		@param						Vector(商品集合的矢量表)<br>       
											V_CommSet                          
		@param		        Vector(销售计划的矢量表)<br>       
											V_PlanId<br>                     
		@param						Vector(商品集合的矢量表)<br>       
											V_CommSet                          
		@param		        Vector(销售计划总价的矢量表)<br>       
											V_SumPrice<br>                     
		@param						String(销售店面编号)<br>       
											ST_StoreId                          									
	  @return           Vector(已进行价格判断通过销售商品集合的矢量表,如果价格检测失败，返回null)<br>       
	  @author           Larry.Qin<br>                      
	  @since            2001-4-18 17:30           
    **/
  public Vector checkPrice(CMData data,Vector V_PlanId,Vector V_CommSet,Vector V_SumPrice,String ST_StoreId){
  	String ST_Plan = "";
  	CommSet CS_CommSet;
  	SalesPlan SP_SalesPlan;
  	Float F_SumPrice;
  	float f_UnitPrice=0;
  	Vector V_CheckPrice = new Vector();
  	
  	//按照销售价格的顺序对商品集的价格的有效性进行判断
  	for(int i=0; i<V_PlanId.size();i++){
  		CM_Log("the V_PlanId size is:" +V_PlanId.size());
  		CS_CommSet = new CommSet();
  		ST_Plan =(String)V_PlanId.elementAt(i);
  		CM_Log(ST_Plan);
  		//取与销售计划相对应的商品集
  		CS_CommSet = (CommSet)V_CommSet.elementAt(i);
  		SP_SalesPlan = new SalesPlan();
  		SP_SalesPlan.getAllDetail(data,ST_Plan);
  		//判断该销售计划是否是打包计划，如果是非打包计划，把经过校验后的价格放在商品的F_Data属性上，
  		//如果失败则返回null;如果是打包计划，则把打包销售计划的价格附在商品集对象上。
  		
  		//If is Batch
  		CM_Log("UNBatch");
  		if(SP_SalesPlan.IsBatch() == CM_UNBATCH){
  			CM_Log("UNBatch");
  			CS_CommSet = SP_SalesPlan.getPrice(data,CS_CommSet,ST_StoreId);
  			CM_Log("after getPrice ,the CS_CommSet is:"+CS_CommSet);
  		}else{
  		CM_Log("this is Batch Process!!!!!!!!!!!!!!!!!!!!!!!!!!");
  		//If Not batch
  			//i_Num = SP_SalesPlan.fitThisPlan(CS_CommSet);
  			F_SumPrice =(Float)V_SumPrice.elementAt(i);//如果前台没有输入打包价格的情况没有考虑
  			CM_Log("VVVVVVVVVVVVVVVVVVVVVVVVVVThe SumPrice is:VVVVVVVVVVVVVVVVVVV"+F_SumPrice);
  			//取前台输入的打包销售单价
  			//f_UnitPrice = F_SumPrice.floatValue()/i_Num; 
  			//对打包销售计划单价进行校验。
  			CS_CommSet = SP_SalesPlan.calPaymentPrice(data,SP_SalesPlan.getPrice(data,F_SumPrice,CS_CommSet,ST_StoreId));
  		}
  		
  			
  		if(CS_CommSet != null){
  			V_CheckPrice.addElement(CS_CommSet);
  		}else{
  			return null;
  		}
  	}
  	return V_CheckPrice;
  }
  
  
  
  
  
  
  
  
  
  
  /**
    描述             : DisplayInfo<br>
                      把商品集中的信息构造成为前台显示需要的信息<br>   
		@param						Vector(商品集合的矢量表)<br>       
											V_CommSet                          
	  @return           Vector(已整理好销售商品的矢量表)<br>       
	  @author           Larry.Qin<br>                      
	  @since            2001-4-18 17:30           
    */
  //为前台构造显示信息
  public Vector DisplayInfo(Vector V_CommSet){
  	//分打包计划和非打包计划对商品属性进行重整
  	CommSet CS_CommSet;
  	CommOne CO_One;
  	CommTwo CO_Two;
  	CommThr CO_Thr;
  	CommService CO_Service;
  	GoodsInfo G_Info;
  	Vector V_GoodsInfo = new Vector();
  	//对一类商品进行信息整理
  	for(int i=0;i<V_CommSet.size();i++){
  		CM_Log("the V_CommSet size is:"+V_CommSet.size());
  		CS_CommSet = new CommSet();
  		CS_CommSet = (CommSet)V_CommSet.elementAt(i);
  		//对打包和非打包商品的进行前台打印信息整理
  		if(CS_CommSet.F_Data == null){
  			CM_Log("into Unbatch!0000000000000000000");
  			V_GoodsInfo = commSetToGoodsInfo(V_GoodsInfo,CS_CommSet);
  		}else{
  			CM_Log("into Batch!3333333333333333333333333");
  			V_GoodsInfo = commSetBatchToGoodsInfo(V_GoodsInfo,CS_CommSet);
  		}
  	}
  	CM_Log("<<<<<<<<<<<<<<<<the Vector size is:"+V_GoodsInfo.size());
  	return V_GoodsInfo;
  }
  
  
  
  
  
  
  
  
  
  
  /**
    描述             : commSetToGoodsInfo<br>
    				         (非打包商品)根据一个非打包商品的商品集，把商品集里的所有单项商品抽取出来，构造一个带有详细商品属性的商品对象，然后把商品对象添加到一个矢量表中<br>
    @param		        Vector(销售商品的矢量表)<br>       
											V_SalePlan<br>                     
		@param						Vector(商品集合的矢量表)<br>       
											V_CommSet                          
	  @return           Vector(已整理好销售商品的矢量表)<br>       
	  @author           Larry.Qin<br>                      
	  @since            2001-4-18 17:30           
    */

  public Vector commSetToGoodsInfo(Vector V_GoodsInfo,CommSet CS_CommSet){
  	CommOne CO_One;
  	CommTwo CO_Two;
  	CommThr CO_Thr;
  	CommService CO_Service;
  	GoodsInfo G_Info;
  	//对一类商品进行还原
  	for(int j=0;j<CS_CommSet.VCommOne.size();j++){
  		CM_Log("COmmOne No."+j);
			CO_One = new CommOne();
			CO_One = (CommOne)CS_CommSet.VCommOne.elementAt(j);
			G_Info = new GoodsInfo();
			//把校验后的商品信息，放到一个通用的商品信息对象中
			G_Info = (GoodsInfo)CO_One.V_Data.elementAt(0);
			CM_Log("CommOne Model Code:"+CO_One.getModelCode());
			CM_Log("CommOne SalePlan :"+CO_One.ST_Data);
			CM_Log("CommOne Model Name:"+CO_One.getModelName());
			CM_Log("CommOne Count :"+CO_One.getCount());
			CM_Log("CommOne UnitPrice :"+CO_One.F_Data);
			G_Info.F_PaymentPrice =  CO_One.F_Data;
			G_Info.F_TotalPrice = new Float(CO_One.F_Data.floatValue()*G_Info.I_Qty.floatValue());
			V_GoodsInfo.addElement(G_Info);
		}
		//对二类商品进行还原
		for(int j=0;j<CS_CommSet.VCommTwo.size();j++){
			CM_Log("COmmTwo No."+j);
			CO_Two = new CommTwo();
			CO_Two = (CommTwo)CS_CommSet.VCommTwo.elementAt(j);
			G_Info = new GoodsInfo();
			//把校验后的商品信息，放到一个通用的商品信息对象中
			G_Info = (GoodsInfo)CO_Two.V_Data.elementAt(0);
			CM_Log("CommTwo Model Code:"+CO_Two.getModelCode());
			CM_Log("CommTwo SalePlan :"+CO_Two.ST_Data);
			CM_Log("CommTwo Model Name:"+CO_Two.getModelName());
			CM_Log("CommTwo Count :"+CO_Two.getCount());
			CM_Log("CommTwo UnitPrice :"+CO_Two.F_Data);
			
			G_Info.F_PaymentPrice =  CO_Two.F_Data;
			G_Info.F_TotalPrice = new Float(CO_Two.F_Data.floatValue()*G_Info.I_Qty.floatValue());
			V_GoodsInfo.addElement(G_Info);
		}
		//对三类商品进行还原
		for(int j=0;j<CS_CommSet.VCommThr.size();j++){
			CM_Log("COmmThr No."+j);
			CO_Thr = new CommThr();
			CO_Thr = (CommThr)CS_CommSet.VCommThr.elementAt(j);
			G_Info = new GoodsInfo();
			//把校验后的商品信息，放到一个通用的商品信息对象中
			G_Info = (GoodsInfo)CO_Thr.V_Data.elementAt(0);
			G_Info.F_ActualPrice =  CO_Thr.F_Data;
			G_Info.F_PaymentPrice =  CO_Thr.F_Data;
			G_Info.F_TotalPrice = new Float(CO_Thr.F_Data.floatValue()*G_Info.I_Qty.floatValue());
			V_GoodsInfo.addElement(G_Info);
		}
		
		//对四类商品进行还原
		for(int j=0;j<CS_CommSet.VCommService.size();j++){
			CM_Log("COmmService No."+j);
			CO_Service = new CommService();
			CO_Service = (CommService)CS_CommSet.VCommService.elementAt(j);
			G_Info = new GoodsInfo();
			//把校验后的商品信息，放到一个通用的商品信息对象中
			G_Info = (GoodsInfo)CO_Service.V_Data.elementAt(0);
			G_Info.F_ActualPrice =  CO_Service.F_Data;
			G_Info.F_PaymentPrice =  CO_Service.F_Data;
			G_Info.F_TotalPrice = new Float(CO_Service.F_Data.floatValue()*G_Info.I_Qty.floatValue());
			V_GoodsInfo.addElement(G_Info);
		}
		CM_Log("the Vector size is:"+V_GoodsInfo.size());
		return V_GoodsInfo;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	/**
    描述            :commSetBatchToGoodsInfo<br>
    								(对打包商品的商品集进行还原处理)根据一个打包商品的商品集，把商品集里的所有单项商品抽取出来，构造一个带有详细商品属性的商品对象，然后把商品对象添加到一个矢量表中<br>      
	@param		        Vector(销售商品的矢量表)<br>       
										V_SalePlan<br>                     
	@param						Vector(商品集合的矢量表)<br>       
										V_CommSet                          
  @return           Vector(已整理好销售商品的矢量表)<br>       
  @author           Larry.Qin<br>                      
  @since            2001-4-18 17:30                    

  */                                                
	                     
	public Vector commSetBatchToGoodsInfo(Vector V_GoodsInfo,CommSet CS_CommSet){
		CommOne CO_One;                                      
  	CommTwo CO_Two;
  	CommThr CO_Thr;
  	CommService CO_Service;
  	GoodsInfo G_Info;
  	//设置打包价格和打包数量的标志
  	int i=0;
  	//对一类商品进行还原
  	for(int j=0;j<CS_CommSet.VCommOne.size();j++){
  		CM_Log("CS_VCommOne.size is:"+CS_CommSet.VCommOne.size());
			CO_One = new CommOne();
			CO_One = (CommOne)CS_CommSet.VCommOne.elementAt(j);
			G_Info = new GoodsInfo();
			//把校验后的商品信息，放到一个通用的商品信息对象中
			G_Info = (GoodsInfo)CO_One.V_Data.elementAt(0);
			CM_Log("CS_VCommOne.size is:"+CS_CommSet.VCommOne.size());
			if (i == 0){
				G_Info.F_ActualPrice = CS_CommSet.F_Data;
				CM_Log("CS_VCommOne.size is:"+CS_CommSet.F_Data.floatValue());
				CM_Log("CS_VCommOne.size is:"+CS_CommSet.VCommOne.size());
				G_Info.F_TotalPrice = new Float(CS_CommSet.F_Data.floatValue()*CS_CommSet.I_Qty.floatValue());
				CM_Log("CS_VCommOne.size is:"+CS_CommSet.VCommOne.size());
			}
			i=1;
			V_GoodsInfo.addElement(G_Info);
		}
		//对二类商品进行还原
		for(int j=0;j<CS_CommSet.VCommTwo.size();j++){
			CM_Log("CS_VCommTwo.size is:"+CS_CommSet.VCommTwo.size());
			CO_Two = new CommTwo();
			CO_Two = (CommTwo)CS_CommSet.VCommTwo.elementAt(j);
			G_Info = new GoodsInfo();
			//把校验后的商品信息，放到一个通用的商品信息对象中
			G_Info = (GoodsInfo)CO_Two.V_Data.elementAt(0);
			if (i == 0){
				G_Info.F_ActualPrice = CS_CommSet.F_Data;
				G_Info.F_TotalPrice = new Float(CS_CommSet.F_Data.floatValue()*CS_CommSet.I_Qty.floatValue());
			}
			i=1;
			V_GoodsInfo.addElement(G_Info);
		}
		//对三类商品进行还原
		for(int j=0;j<CS_CommSet.VCommThr.size();j++){
			CM_Log("CS_VCommThr.size is:"+CS_CommSet.VCommThr.size());
			CO_Thr = new CommThr();
			CO_Thr = (CommThr)CS_CommSet.VCommThr.elementAt(j);
			G_Info = new GoodsInfo();
			//把校验后的商品信息，放到一个通用的商品信息对象中
			G_Info = (GoodsInfo)CO_Thr.V_Data.elementAt(0);
			if (i == 0){
				G_Info.F_ActualPrice = CS_CommSet.F_Data;
				G_Info.F_TotalPrice = new Float(CS_CommSet.F_Data.floatValue()*CS_CommSet.I_Qty.floatValue());
				CM_Log("CO_Thr.F_Data.floatValue()"+CO_Thr.F_Data.floatValue());
				CM_Log("CS_CommSet.I_Qty.floatValue()"+CS_CommSet.I_Qty.floatValue());
			}
			i=1;
			V_GoodsInfo.addElement(G_Info);
		}
		
		//对四类商品进行还原
		for(int j=0;j<CS_CommSet.VCommService.size();j++){
			CM_Log("CS_VCommService.size is:"+CS_CommSet.VCommService.size());
			CO_Service = new CommService();
			CO_Service = (CommService)CS_CommSet.VCommService.elementAt(j);
			G_Info = new GoodsInfo();
			//把校验后的商品信息，放到一个通用的商品信息对象中
			G_Info = (GoodsInfo)CO_Service.V_Data.elementAt(0);
			if (i == 0){
				G_Info.F_ActualPrice = CS_CommSet.F_Data;
				G_Info.F_TotalPrice = new Float(CS_CommSet.F_Data.floatValue()*CS_CommSet.I_Qty.floatValue());
			}
			i=1;
			V_GoodsInfo.addElement(G_Info);
		}
		return V_GoodsInfo;
	}
	
	
	/**
		描述            	:setAccountPlan(方法名称)	
											按照销售计划构造销售计划对象
		@param		        Vector(销售计划的矢量表)<br>
											V_SalePlan<br>
		@param						Vector(商品集合的矢量表)<br>
											V_CommSet
    @return           Vector(销售计划的矢量表)<br>
    @author           Larry.Qin<br>
    @since            2001-4-18 17:30
    */
	public Vector setAccountPlan(Vector V_SalePlan,Vector V_CommSet){
		AccountPlan AP_Plan;
		CommSet CS_CommSet;
		Vector V_PlanId = new Vector();
		for(int i=0;i<V_SalePlan.size();i++){
			CS_CommSet = new CommSet();
			AP_Plan = new AccountPlan();
			CS_CommSet =(CommSet)V_CommSet.elementAt(i);
			//判断时候为打包销售计划
			if(CS_CommSet.F_Data!=null){
				AP_Plan.I_IsBatch=new Integer(CM_BATCH);
				AP_Plan.ST_PlanID=(String)V_SalePlan.elementAt(i);
				CM_Log("The PlanID is :"+AP_Plan.ST_PlanID);
				AP_Plan.I_GoodCount = CS_CommSet.I_Qty;
				CM_Log("<<<<<<<<<<<<<<<<<The Quantity is :"+CS_CommSet.I_Qty);
				CM_Log(">>>>>>>>>>>>>>The Payment is :"+CS_CommSet.F_Data);
				AP_Plan.F_Amount =new Float(CS_CommSet.F_Data.floatValue()*CS_CommSet.I_Qty.floatValue());
				AP_Plan.comm = CS_CommSet;
			}else{
			CM_Log("Into the UNBATCH LOOP");
				AP_Plan.I_IsBatch=new Integer(CM_UNBATCH);
				AP_Plan.ST_PlanID=(String)V_SalePlan.elementAt(i);
				AP_Plan.I_GoodCount = new Integer(CS_CommSet.getSumGoodsItem());//调用CommSet的一个取商品总数；
				CM_Log("the GoodsItem is"+CS_CommSet.getSumGoodsItem());
				AP_Plan.F_Amount = new Float(CS_CommSet.getSumPayment());//取得同一类销售计划商品的总金额；
				CM_Log("the Payment is"+CS_CommSet.getSumPayment());
				AP_Plan.comm = CS_CommSet;
			}
			V_PlanId.addElement(AP_Plan);		
		}	
		return V_PlanId;
	}
}

	