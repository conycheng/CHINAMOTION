/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.cmc.cmcbusobj;
import cm.ebms.cmc.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.*;
import cm.ebms.*;
import java.util.*;
import java.sql.*;
import com.cm.*;
import com.cm.db.*;

import cm.ebms.cmc.cmcbusobj.commodity.*;

//============================================================================
//          StoreLevel ver 1.0
//author:	Wang Yue
//Date:		2001-03-16
//Discribtion:
//			This class is used for System Login and Logout Information,
//			Every programer will use it to operate database,
//			This class can management the connection pool and SQL
//				transaction.
//============================================================================

public class StoreLevel extends  CMCBusObj  {
	private long l_Sum;//总量
	private long l_atTrans;//在途数
	private long l_Back;//退货数
	private long l_BadCount;//质量机数
	private long l_FreezeCount;//冻结数

    private long l_OnRepair_Sum;      //在修数量
    private long l_Red_Sum;           //红单数量
    private long l_Bad_Sum;           //损益数量
    private long l_Bak_Sum;           //备机总数量
    private long l_BakOut_Sum;        //备机借出数量

    private	String ST_BillId;         //单号
    private	String ST_TranSite;       //交易点代码
    private	String ST_toTranSite;     //交易点代码(目的地)    
    private	String ST_ModelCode;      //品类码
    private	String ST_BatchCode;      //批次码
    private	String ST_GoodsNO;        //单品码    

    private	String ST_Memo;           //备注    
	  private	Long L_Qty=new Long(0);   //每类商品总数
    
    private	int  i_RespCode;          //sp返回int
    private	String  ST_RespText;      //sp返回string
    
    private	String ST_QtyType;        //数据类型
    private	String ST_ModelType;      //商品类型
    private	long  l_Qty;          //商品总数
//==========
//==========
	public void setModelType(String ModelType){
		ST_ModelType=ModelType;}
	public String getModelType(){
		return ST_ModelType;}

	public void setMemo(String Memo){
		ST_Memo=Memo;}
	public String getMemo(){
		return ST_Memo;}

	public void setBillId(String BillId){
		ST_BillId=BillId;}
	public String getBillId(){
		return ST_BillId;}

	public void setTranSite(String TranSite){
		ST_TranSite=TranSite;}
	public String getTranSite(){
		return ST_TranSite;}

	public void settoTranSite(String toTranSite){
		ST_toTranSite=toTranSite;}
	public String gettoTranSite(){
		return ST_toTranSite;}


	public void setQty(Long Qty){
		L_Qty=Qty;}
	public Long getQty(){
		return L_Qty;}

	public void setlQty(long Qty){
		l_Qty=Qty;}
	public long getlQty(){
		return l_Qty;}


	public void setModelCode(String ModelCode){
		ST_ModelCode=ModelCode;}
	public String getModelCode(){
		return ST_ModelCode;}

	public void setBatchCode(String BatchCode){
		ST_BatchCode=BatchCode;}
	public String getBatchCode(){
		return this.ST_BatchCode;}

	public void setQtyType(String QtyType){
		ST_QtyType=QtyType;}
	public String getQtyType(){
		return this.ST_QtyType;}

	public void setGoodsNO(String GoodsNO){
		ST_GoodsNO=GoodsNO;}
	public String getGoodsNO(){
		return this.ST_GoodsNO;}

	public String getRespText(){
		return this.ST_RespText;}//sp返回string

	public int getRespCode(){
		return this.i_RespCode;}//sp返回int

	public long getSum(){
		return this.l_Sum;}//总量

	public long getAtTrans(){
		return this.l_atTrans;}//在途数

	public long getBack(){
	    return this.l_Back;}//退货数

	public long getBadCount(){
	    return this.l_BadCount;}//质量机数

	public long getFreezeCount(){
		return this.l_FreezeCount;}//冻结数

	public long getOnRepairSum(){
		return this.l_OnRepair_Sum;}//在修数量

	public long getOnRedSum(){
		return this.l_Red_Sum;}//红单数量
	
	public long getOnBadSum(){
		return this.l_Bad_Sum;}//损益数量
	
	public long getOnBakSum(){
		return this.l_Bak_Sum;}//备机总数量
	
	public long getOnBakOutSum(){
		return this.l_BakOut_Sum;}//备机借出数量
		
		
//=============================================================================
//Name:StoreLevelCtrl(CMData data,String ST_tranType)<br>
//Author:	Wang Yue<br>
//Date:		2001-04-06<br>
//Discribtion:<br>
//			商品库存入库.<br>
//			ST_tranType:<br>
// 编码规则: 商品分类(2) + 交易类型(2)<br>
//           商品分类:一类--"01" ,二类--"02" ,三类--"03"<br>
//           交易类型:在存储过程约定trantype代码<br>
//               普通入库--------"01"<br>
//               退货入库--------"02"<br>
//               维修入库--------"03"<br>
//               红单入库--------"04"<br>
//               零售出库--------"11"<br>
//               批发出库--------"21"<br>
//               退货出库--------"31"<br>
//               调出------------"41"<br>
//               调入确认--------"42"<br>
//               退厂出库--------"51"<br>
//
//           数据类型: <br>
//               在途数量    - "01"<br>
//               在修数量    - "02"<br>
//               红单数量    - "03"<br>
//               损益数量    - "04"<br>
//               备机总数量  - "05"<br>
//               备机借出数量- "06"<br>
//               待销售数量  - "07"<br>
//ReturnValue:CM_OK---------successful<br>
//			CM_ERRORMODELCODE-----Error ModelCode<br>
//			CM_SYSTEMERROR--------System Error<br>
//			CM_TRANSSITEERROR-----TransSiteError<br>
//			CM_TRANSTYPEERROR-----Can not find this type<br>
//warnning:Everyone before use  CMData must call this method<br> 	
//==============================================================================
  public int StoreLevelCtrl(CMData data,String ST_tranType,String ST_Bill,
  		String ST_Model,String ST_Batch,String ST_TransSiteBegin,
  		String ST_TransSiteEnd,Long L_Qty,String ST_QtyType)
  {
  		this.ST_BillId				=	ST_Bill;
  		this.ST_ModelCode			= ST_Model;
  		this.ST_BatchCode			= ST_Batch;
  		this.ST_GoodsNO				= "";
  		this.ST_TranSite			= ST_TransSiteBegin;
  		this.ST_toTranSite		= ST_TransSiteEnd;
  		this.L_Qty						= L_Qty;
  		return StoreLevelCtrl(data,ST_tranType);
  
	}
 
	public int StoreLevelCtrl(CMData data,String ST_ModelType,
					String ST_TransType) {
		String ST_In;
		ST_In = ST_ModelType + ST_TransType;
		return StoreLevelCtrl(data,ST_In);
	}
	public int StoreLevelCtrl(CMData data,String ST_tranType)
	{
		
		//用Store Produce实现的程序       
        String ST_Sql;
	    ST_Sql = "store_modify(?,?,?,?,?,?,?,?,?,?,?,?)" ;
        
      CM_Log("SP:"+ST_Sql);  
		try{
		  CallableStatement CS_Cstate;
          	    
		    CS_Cstate = data.Callproc(ST_Sql);
		    CM_Log("CS_Cstate:"+CS_Cstate);
		    if (CS_Cstate == null)
		    {
		    	  return CM_ERROR;	
		    }		    
		    //参数input设置
		    //(单号),品类码,批次码,单品码,交易点,目的地,数量,数量类型,交易类型,备注
		    //0111： 品类码,交易点,数量,交易类型,备注
		    //0211： 品类码,批次码,交易点,数量,交易类型,备注
		    //0311： 品类码,交易点,数量,交易类型,备注
		       CM_Log("ST_BillId:"+this.ST_BillId);
		    CS_Cstate.setString(1,this.ST_BillId);
           CM_Log("22222");
		       CM_Log("1:this.ST_BillId:"+this.ST_BillId);
		    CS_Cstate.setString(2,this.ST_ModelCode);
		       CM_Log("2:this.ST_ModelCode:"+this.ST_ModelCode);
		    CS_Cstate.setString(3,this.ST_BatchCode);
		       CM_Log("3:this.ST_BatchCode:"+this.ST_BatchCode);
		    CS_Cstate.setString(4,this.ST_GoodsNO);
		       CM_Log("4:this.ST_GoodsNO:"+this.ST_GoodsNO);
		    CS_Cstate.setString(5,this.ST_TranSite);
		       CM_Log("5:this.ST_TranSite:"+this.ST_TranSite);
		    CS_Cstate.setString(6,this.ST_toTranSite);
		       CM_Log("6:this.ST_toTranSite:"+this.ST_toTranSite);
		    CS_Cstate.setLong(7,this.L_Qty.longValue());
		       CM_Log("7:this.L_Qty.longValue()"+this.L_Qty.longValue());
		    CS_Cstate.setString(8,this.ST_QtyType);
		       CM_Log("8:this.ST_QtyType:"+this.ST_QtyType);
		    CS_Cstate.setString(9,ST_tranType);
		       CM_Log("9:ST_tranType:"+ST_tranType);
		    CS_Cstate.setString(10,ST_Memo);
		       CM_Log("10:ST_Memo:"+ST_Memo);

		       
		    
		    //参数output设置
		    
		    CS_Cstate.registerOutParameter(11,java.sql.Types.INTEGER);
		    CS_Cstate.registerOutParameter(12,java.sql.Types.VARCHAR);
		   
        CS_Cstate.execute();

		    //获取sp out的值
			  this.i_RespCode = CS_Cstate.getInt(11);
			  this.ST_RespText = CS_Cstate.getString(12);
	        
	      CM_Log("Sp Out Text:"+this.i_RespCode+this.ST_RespText ); 
		    if (this.i_RespCode != CM_OK){
		    	  return this.i_RespCode;	
		    }	  
        CS_Cstate.close();            
	    }
		  catch (Exception e) {
	      CM_Log("Exception:" + e); 
			  return CM_ERROR;             
              }
			return CM_OK;
	
	}
//=============================================================================
//Name:CtrlFromCommset(CMData data,CommSet comm)<br>
//Author:	Wang Yue<br>
//Date:		2001-04-06<br>
//Discribtion:<br>
//			通过Commset 进行库存调整<br>
//
//ReturnValue:CM_OK---------successful<br>
//			CM_ERRORMODELCODE-----Error ModelCode<br>
//			CM_SYSTEMERROR--------System Error<br>
//			CM_TRANSSITEERROR-----TransSiteError<br>
//			CM_TRANSTYPEERROR-----Can not find this type<br>
//==============================================================================
	public int CtrlFromCommset(CMData data,String ST_tranType,CommSet comm,
				String ST_Bill,String ST_TransSiteBegin,String ST_TransSiteEnd)
	{
		
		//inital the Values
		this.ST_BillId				=	ST_Bill;
  	//this.ST_ModelCode			= ST_Model;
  	//this.ST_BatchCode			= ST_Batch;
  	this.ST_GoodsNO				= "";
  	this.ST_TranSite			= ST_TransSiteBegin;
  	this.ST_toTranSite		= ST_TransSiteEnd;
  	//this.L_Qty						= L_Qty;
  		
		CommOne comm1;
		CommTwo comm2;
		CommThr comm3;
		Integer I_Count;
		CommSet commSetTemp = new CommSet();
		
		String ST_ModelCode;
		String ST_BatchID;
		String ST_Type ;
		
		int 	 i_return;
		//处理一类商品
		CM_Log("CtrlFromCommset:Begin");
		
    Vector V_CommOneModel = new Vector();
    if (comm.VCommOne.size()!=0){
	     V_CommOneModel = comm.getVCommOneSort(comm.VCommOne);
 			 CM_Log("getVCommOneSort");
			 if(V_CommOneModel == null){
				  return CM_ERROR;
			 }	
		}	 
	  /* wy 2001.05.12 */  
	  CM_Log("StoreLevel---VCommOne:"+comm.VCommOne.size()); 				
	  for (int i=0;i<comm.VCommOne.size(); i++)
	  {
			comm1 		        = new CommOne();
			comm1 						= (CommOne)comm.VCommOne.elementAt(i);
			this.ST_ModelCode = (String)(comm1.getModelCode());
	  	this.L_Qty = new Long(1);
	  	this.ST_GoodsNO = (String)(comm1.getBarCode());
	  	if (CM_TrimStr(this.ST_GoodsNO).length()==0){
      	 return CM_IDEMPTY;
      }
			//(单号),品类码,批次码,单品码,交易点,目的地,数量,数量类型,交易类型    
   		i_return 		= StoreLevelCtrl(data,CM_ST_TYPE1,ST_tranType); 		
  		CM_Log("1:i_return:"+i_return+"=ST_tranType="+ST_tranType+"CM_ST_TYPE1="+CM_ST_TYPE1+"ST_GoodsNO="+this.ST_GoodsNO);	
      if(i_return!= CM_OK){
      	 return i_return;
      }
	  }

/*	  
 	  for (int i=0;i<V_CommOneModel.size(); i++)
	  {
	  	CommOne comm1 = new CommOne();
	  	comm1 = (CommOne)V_CommOneModel.elementAt(i);
	  	this.ST_ModelCode = (String)(comm1.getModelCode());
	  	this.L_Qty = (Long)(comm1.getQty());
	  	    
			//(单号),品类码,批次码,单品码,交易点,目的地,数量,数量类型,交易类型    
   		i_return 		= StoreLevelCtrl(data,CM_ST_TYPE1,ST_tranType); 		
  		CM_Log("1:i_return:"+i_return+"=ST_tranType="+ST_tranType+"CM_ST_TYPE1="+CM_ST_TYPE1);	
  		//if(i_return != CM_OK) return i_return;
      if(i_return!= CM_OK){
      	 return i_return;
      }
    }
*/    
		//处理一类商品
		/*
		Hashtable H_ModelCode;
		commSetTemp.VCommOne = comm.VCommOne;
		
		H_ModelCode = commSetTemp.getAllModel();
		CM_Log("getAllModel:"+H_ModelCode.size());
		if(H_ModelCode.size()>1)
		{
			 Enumeration enum = H_ModelCode.keys();
			 for ( ; enum.hasMoreElements() ;) {
        	this.ST_ModelCode = (String)enum.nextElement();
        	CM_Log("ST_ModelCode:"+this.ST_ModelCode);
        	this.ST_BatchCode = "";	
        	I_Count 		= (Integer)H_ModelCode.get(this.ST_ModelCode);
      		this.L_Qty 	= new Long(I_Count.longValue()); 
      		//Constract the tranType
      		CM_Log("H_ModelCode:for");	
  				//(单号),品类码,批次码,单品码,交易点,目的地,数量,数量类型,交易类型    
      		i_return 		= StoreLevelCtrl(data,CM_ST_TYPE1,ST_tranType); 		
      		CM_Log("1:i_return:"+i_return+"=ST_tranType="+ST_tranType+"CM_ST_TYPE1="+CM_ST_TYPE1);	
      		//if(i_return != CM_OK) return i_return;
          if(i_return!= CM_OK){
          	 return i_return;
		      }
		      return CM_OK;
        }
		}//End if
		*/
		CM_Log("StoreLevel---VCommTwo:"+comm.VCommTwo.size());
		//处理二类商品
		for(int i = 0;i < comm.VCommTwo.size(); i++)
		{
			comm2 						= new CommTwo();
			comm2 						= (CommTwo)comm.VCommTwo.elementAt(i);
			this.ST_ModelCode = comm2.getModelCode();
			CM_Log("this.ST_ModelCode:"+this.ST_ModelCode);
			CM_Log("V.size:"+comm.VCommTwo.size());
			if (this.ST_ModelCode.trim() == null)
			{
				 return CM_ERROR;
			} 
			this.ST_BatchCode = comm2.getBatchID();
			I_Count 					= new Integer(comm2.getCount());
			this.L_Qty 				= new Long(I_Count.longValue());
			CM_Log("2类数量:"+I_Count.longValue());
			CM_Log("2类数量L_QTY:"+comm2.getQty().longValue());
			this.ST_GoodsNO = "";
			//Constract the tranType
      //Add Code Here
      //(单号),品类码,批次码,单品码,交易点,目的地,数量,数量类型,交易类型
      CM_Log("CM_ST_TYPE2:"+CM_ST_TYPE2+"ST_tranType:"+ST_tranType);
      i_return 		= StoreLevelCtrl(data,CM_ST_TYPE2,ST_tranType); 
      CM_Log("2:i_return:"+i_return);		
      //if(i_return != CM_OK) return i_return;
      if(i_return!= CM_OK){
      	 return i_return;
		  }
		  //return CM_OK;
		}
		CM_Log("StoreLevel---VCommThr:"+comm.VCommThr.size());
		//处理三品商品
		for(int i = 0;i < comm.VCommThr.size(); i++)
		{
			comm3 						= new CommThr();
			comm3 						= (CommThr)comm.VCommThr.elementAt(i);
			this.ST_ModelCode = comm3.getModelCode();
			this.ST_BatchCode = "";
			this.ST_GoodsNO = "";
			/*
			I_Count 					= new Integer(comm3.getCount());
			I_Count = (I_Count != null) ? I_Count : null;
			this.L_Qty 				= new Long(I_Count.longValue());
			CM_Log("3类数量:"+I_Count.longValue());
			*/
			CM_Log("3类数量L_QTY:"+comm3.getQty().longValue());
			this.L_Qty 				= comm3.getQty();
			CM_Log("CommThr:ST_tranType==="+ST_tranType+"-->CM_ST_TYPE3==="+CM_ST_TYPE3);
			//Constract the tranType
      //Add Code Here
      //(单号),品类码,批次码,单品码,交易点,目的地,数量,数量类型,交易类型
      i_return 		= StoreLevelCtrl(data,CM_ST_TYPE3,ST_tranType); 	
      CM_Log("3:i_return:"+i_return);	
      if(i_return != CM_OK) return i_return;
		
	  }
	  CM_Log("END:CM_OK");
		return CM_OK;
	
	}	
	
//=============================================================================
//取消以下方法 2001.04.06,统一改为 StoreLevelCtrl
//由ST_tranType控制调库存
//=============================================================================
/*
	public int StoreLevelIn(CMData data,String ST_tranType)
	{
		
		//用Store Produce实现的程序       
        String ST_Sql;
	    ST_Sql = "store_modify(?,?,?,?,?,?,?,?,?,?,?)" ;
        
        
		try{
		  CallableStatement CS_Cstate;
          	    
		    CS_Cstate = data.Callproc(ST_Sql);
		    		    
		    //参数input设置
		    //(单号),品类码,批次码,单品码,交易点,目的地,数量,数量类型,交易类型
		    //0111： 品类码,交易点,数量,交易类型
		    //0211： 品类码,批次码,交易点,数量,交易类型
		    //0311： 品类码,交易点,数量,交易类型
		    CS_Cstate.setString(1,this.ST_BillId);
		    CS_Cstate.setString(2,this.ST_ModelCode);
		    CS_Cstate.setString(3,this.ST_BatchCode);
		    CS_Cstate.setString(4,this.ST_GoodsNO);
		    CS_Cstate.setString(5,this.ST_TranSite);
		    CS_Cstate.setString(6,this.ST_toTranSite);
		    CS_Cstate.setLong(7,this.L_Qty.longValue());
		    CS_Cstate.setString(8,this.ST_QtyType);
		    CS_Cstate.setString(9,ST_tranType);
		    
		    //参数output设置
		    
		    CS_Cstate.registerOutParameter(10,java.sql.Types.INTEGER);
		    CS_Cstate.registerOutParameter(11,java.sql.Types.VARCHAR);
		   
            CS_Cstate.execute();
 		
		    
		    //获取sp out的值
			
			this.i_RespCode = CS_Cstate.getInt(10);
			this.ST_RespText = CS_Cstate.getString(11);
	        
	        
		    if (this.i_RespCode < 0)  return CM_ERROR	;	    
		    
		  
	    }
		  catch (Exception e) {
			  return CM_ERROR;             
              }
		
		
			return CM_OK;
	
	}
	
		
//=============================================================================
//Name:StoreLevel.StoreLevelOut(String ST_Billid,String ST_ModelCode,String ST_fromTranSite,String ST_toTranSite,int Int_qty)
//Author:	Wang Yue
//Date:		2001-03-16
//Discribtion:
//			出库
//ReturnValue:CM_OK---------successful
//			CM_ERRORMODELCODE-----Error ModelCode
//			CM_SYSTEMERROR--------System Error
//			CM_TRANSSITEERROR-----TransSiteError
//			CM_TRANSTYPEERROR-----Can not find this type
//			CM_NOTENOUGH----------The StoreLevel is not enough
//warnning:Everyone before use  CMData must call this method 	
//==============================================================================
	public int StoreLevelOut(CMData data , String ST_tranType)
	{
        //用Store Produce实现的程序
        String ST_Sql;
	    ST_Sql = "store_modify(?,?,?,?,?,?,?,?,?,?,?)" ;

		try{
		
		  CallableStatement CS_Cstate;
		
            CS_Cstate = data.Callproc(ST_Sql);
		    
		    //参数input设置
		    
		    CS_Cstate.setString(1,this.ST_BillId);
		    CS_Cstate.setString(2,this.ST_ModelCode);
		    CS_Cstate.setString(3,this.ST_BatchCode);
		    CS_Cstate.setString(4,this.ST_GoodsNO);
		    CS_Cstate.setString(5,this.ST_TranSite);
		    CS_Cstate.setString(6,this.ST_toTranSite);
		    CS_Cstate.setLong(7,this.L_Qty.longValue());
		    CS_Cstate.setString(8,this.ST_QtyType);
		    CS_Cstate.setString(9,ST_tranType);
		    
		    //参数output设置
		    
		    CS_Cstate.registerOutParameter(10,java.sql.Types.INTEGER);
		    CS_Cstate.registerOutParameter(11,java.sql.Types.VARCHAR);
			    		   
            CS_Cstate.execute();
		    

		    //获取sp out的值
	
			this.i_RespCode = CS_Cstate.getInt(10);
			this.ST_RespText = CS_Cstate.getString(11);
	
	
		    if (this.i_RespCode < 0)  return CM_ERROR	;	    
		    
		  
         }
		  catch (Exception e) {
		  	//加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
			//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
			  return CM_ERROR;
              
              }
				
		
			return CM_OK;
		}
	
	
	
//=============================================================================
//Name:StoreLevelMove(CMData data,String ST_tranType)
//Author:	Wang Yue
//Date:		2001-04-02
//Discribtion:
//			商品库存调拨.
//			i_moveType:CM_MOVEOUT-------调出---------------0301
//					  :CM_MOVEINSURE----调入确认-----------0302
//			i_moveAtt: CM_MOVE_COMM-----普通调拨-----------0303
//					   CM_MOVE_BACK-----质量问题调拨-------0304
//ReturnValue:CM_OK---------successful
//			  
//warnning:Everyone before use  CMData must call this method 	
//==============================================================================
	public int StoreLevelMove(CMData data,String ST_tranType)
    {
        //用Store Produce实现的程序
        String ST_Sql ;
	    ST_Sql = "store_modify(?,?,?,?,?,?,?,?,?,?,?)" ;
		
		try{
		
		  CallableStatement CS_Cstate;
		    CS_Cstate = data.Callproc(ST_Sql);
		    
		    //参数input设置
		    CS_Cstate.setString(1,this.ST_BillId);
		    CS_Cstate.setString(2,this.ST_ModelCode);
		    CS_Cstate.setString(3,this.ST_BatchCode);
		    CS_Cstate.setString(4,this.ST_GoodsNO);
		    CS_Cstate.setString(5,this.ST_TranSite);
		    CS_Cstate.setString(6,this.ST_toTranSite);
		    CS_Cstate.setLong(7,this.L_Qty.longValue());
		    CS_Cstate.setString(8,this.ST_QtyType);
		    CS_Cstate.setString(9,ST_tranType);
		    
		   
		    //参数output设置
		    CS_Cstate.registerOutParameter(10,java.sql.Types.INTEGER);
		    CS_Cstate.registerOutParameter(11,java.sql.Types.VARCHAR);
	            
		    		

		    //获取sp out的值
			this.i_RespCode = CS_Cstate.getInt(10);
			this.ST_RespText = CS_Cstate.getString(11);
	
		    if (this.i_RespCode < 0)  return CM_ERROR	;	    
			
		   
         }
		  catch (Exception e) {
		  	//加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
			//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
			  return CM_ERROR;
              
              }
				
		
			return CM_OK;
		}
	
*/	
	
	
//=============================================================================
//Name:Goodstran.Valid()
//Author:	Wang Yue
//Date:		2001-03-16
//Discribtion:
//			有效性检查
//ReturnValue:CHECK_PASS---------successful
//	      CHECK_ERROR-----System ERROR
//warnning:Everyone before use  CMData must call this method 	
//==============================================================================		
	
    public boolean Valid(){
		return true;
	}
//=============================================================================
//Name:
//	  :StoreLevel.getLevelbyBarCode(CMData data,String ST_TransSite,String ST_BarCode)
//Author:	Wang Yue
//Date:		2001-03-16
//Discribtion:
//			通过类型码取库存
//ReturnValue:>=0---------successful
//	      CM_SYSTEMERROR----System ERROR
//		  CM_BARCODEERROR---BarCode Error
//		  CM_TRANSITEERROR--Transite Error
//warnning:Everyone before use  CMData must call this method 	
//==============================================================================		
	public int getLevelbyModelCode(CMData data)
	{
		
		String ST_Sql ;
        
        this.ST_ModelCode = ST_ModelCode ;
        
        ST_Sql = "SELECT sum,onroad_sum,onrepair_sum,red_sum,bad_sum," +
        "bak_sum,bak_out_sum"+
    	" FROM STORE_SUM WHERE MODEL_CODE='" + this.ST_ModelCode + "'" +
    	" and STOR_ID='" + this.ST_TranSite +"'";

        ResultSet   resSet;
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return CM_ERROR;
	    	if(!resSet.next()){
	    		return CM_NOTFIND;
	    	}
			this.l_Sum	= resSet.getLong("SUM"); //总量
		    this.l_atTrans = resSet.getLong("ONROAD_SUM"); //在途数量
            this.l_Red_Sum = resSet.getLong("RED_SUM"); //红单数量
            this.l_Bad_Sum = resSet.getLong("BAD_SUM"); //损益数量
            this.l_Bak_Sum = resSet.getLong("BAK_SUM"); //备机总数量
            this.l_BakOut_Sum = resSet.getLong("BAK_OUT_SUM");//备机借出数量	
            
		}
		catch (SQLException e)
		{
			//加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
			//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
			return CM_ERROR;
		}
		return CM_OK;
	

	}

	
	
	
	
//=============================================================================
//Name:
//	  :StoreLevel.getLevelbyModelCode(CMData data,String ST_TransSiteID,String ST_BarCode)
//Author:	Wang Yue
//Date:		2001-03-16
//Discribtion:
//			通过条码取库存
//ReturnValue:CM_OK---------successful
//	      CM_SYSTEMERROR----System ERROR
//		  CM_BARCODEERROR---BarCode Error
//		  CM_TRANSITEERROR--Transite Error
//warnning:Everyone before use  CMData must call this method 	
//==============================================================================		
//	public int getLevelbyModelCode(CMData data,String ST_TransSiteID,String ST_BarCode){

	public int getLevelbyBarCode(CMData data,String ST_BarCode)	{
        
        //将bar_code转model_code
        //现暂时将bar_code等于model_code
        this.ST_ModelCode = ST_BarCode ;
        
        //StoreLevel tempStoreLevel = new StoreLevel();
        
        this.getLevelbyModelCode(data);
		
		return CM_OK;} 

	public int StoreCommSet(CMData data,String ST_BarCode,Long L_Qty,String ST_TranSite,String ST_Input,String ST_TranType)
	{
		
		//用Store Produce实现的程序       
        String ST_Sql;
	    ST_Sql = "store_commset(?,?,?,?,?,?,?,?,?,?)" ;
        
      CM_Log("SP:"+ST_Sql);  
		try{
		  CallableStatement CS_Cstate;
          	    
		    CS_Cstate = data.Callproc(ST_Sql);
		    CM_Log("CS_Cstate:"+CS_Cstate);
		    if (CS_Cstate == null)
		    {
		    	  return CM_ERROR;	
		    }		    
		    //参数input设置
		    //三码合一,数量,备注,交易类型,品类,数量,商品类型,返回代码,返回信息
		       
		    CS_Cstate.setString(1,ST_BarCode);
		    CS_Cstate.setLong(2,L_Qty.longValue());
		    CS_Cstate.setString(3,ST_TranSite);
		    CS_Cstate.setString(4,ST_Input);
		    CS_Cstate.setString(5,ST_TranType);
		    
		    //参数output设置
		    
		    CS_Cstate.registerOutParameter(6,java.sql.Types.VARCHAR);
		    CS_Cstate.registerOutParameter(7,java.sql.Types.INTEGER);
		    CS_Cstate.registerOutParameter(8,java.sql.Types.VARCHAR);
		    CS_Cstate.registerOutParameter(9,java.sql.Types.INTEGER);
		    CS_Cstate.registerOutParameter(10,java.sql.Types.VARCHAR);
		   
        CS_Cstate.execute();

		    //获取sp out的值			  
			  this.ST_ModelCode = CS_Cstate.getString(6);
			  this.l_Qty = CS_Cstate.getLong(7);
	      this.ST_ModelType = CS_Cstate.getString(8);
	      this.i_RespCode = CS_Cstate.getInt(9);
	      this.ST_RespText = CS_Cstate.getString(10);  
	      CM_Log("Sp Out Text:"+this.i_RespCode+this.ST_RespText ); 
		    if (this.i_RespCode != CM_OK){
		    	  return this.i_RespCode;	
		    }	  
        CS_Cstate.close();      
	    }
		  catch (Exception e) {
	      CM_Log("Exception:" + e); 
			  return CM_ERROR;             
              }
			return CM_OK;
	
	}
							
}
