/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           
/*      Class Name      : Price.class   			                                       
/*      Parent Class    : CmcbusObj	                                                           
/*      Related Class   :                                                                    
/*      Description     : Price																     
/*      Fields          : 			                          								                   
/*      Methods         :    																                   					     
		fitThisPrice (float f_inPrice)
		calResult(float f_inPrice)
		setMaxPrice(float f_inprice)
		setMinPrice(float f_inprice)
		setMinRebat(float f_inprice)
		setDiscount(float f_inprice)
		setMinDiscount(float f_inprice)
		setRebat(float f_inprice)
		setBasePrice (float f_inprice)
		getMaxPrice(float f_inprice)
		getMinPrice(float f_inprice)
		getMinRebat(float f_inprice)
		getDiscount(float f_inprice)
		getMinDiscount(float f_inprice)
		getRebat(float f_inprice)
		getBasePrice (float f_inprice)
		
/*                                																									         
/*      Creator         : Wanzhong                                                         
/*      Create Date     : 2001-03-16                                                         */
/*      Last Update     :  				                                                           */
/*      Programming Language    : Java                                                       */
/*      compiler        : JDK1.3					          															           */
/*      Version         : 1.0                                                                */
/*      Package         : 		                     					                                 */
/*      Remarks         :                                                                    */
/*                                                                                           */
/*      Modification History                                                                 */
/*              Programmer    Date      Amendments                                           */
/*              																			                                       */
/*                                 																						               */
/*                                																									         */
/*                                																						               */
/*              .....                                                                        */
/*      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.                              */
/*********************************************************************************************/

package cm.ebms.cmc.cmcbusobj;
import cm.ebms.cmc.*;
import cm.*;
import cm.ebms.*;
import java.sql.*;
public class Price extends  CMCBusObj  {
	
	
    public float f_MaxPrice;
    public float f_MinPrice;
    public float f_MinRebat;
    //注：Discount 运算优先于Rebat
    public float f_Discount;
    public float f_MaxDiscount;
    public float f_Rebat;
    public float f_MinDiscount;
    public float f_BasePrice ;
    
    int i_CaluType = CM_PRICE_FEN;
    
    /*计算类型
    CM_PRICE_YAN----------精确到元
    CM_PRICE_FEN----------精确到分
    CM_PRICE_JIAO---------精确到角
    */
    int i_45 = CM_PRICE_4S5R;
    /*四舍五入
    CM_PRICE_4S5R---------四舍五入
    CM_PRICE_4BS5R--------四不舍五要入
    CM_PRICE_4BR5BR-------四五都不入
    */
//=============================================================================
//Name:Price.CalRebat(float f_inPrice,float f_rebat)
//Author:	Leon Shi
//Date:		2001-03-26
//Discribtion:
//			计算拆扣价。注：Discount 运算优先于Rebat
//ReturnValue:>=0---------successful
//			  <0----- ERROR
//==============================================================================		
    private float CalRebat(float f_inPrice,float f_rebat)
    {
    	Float F_result;
    	float f_seed1;//控制四舍五入的计算
    	float f_seed2;//控制精确度的计算
    	Long  L_temp; 
    	switch(this.i_45){
    		case CM_PRICE_4S5R:
    			f_seed1 = 0.5f;
    			break;
    		case CM_PRICE_4BS5R:
    			f_seed1 = 0.99f;
    			break;
    		case CM_PRICE_4BR5BR:
    			f_seed1 = 0;
    			break;
    		default:
    			f_seed1 = 0.5f;
    	}
    	switch(this.i_CaluType){
    		case CM_PRICE_YAN:
    			f_seed2 = 1;
    			break;
    		case CM_PRICE_JIAO:
    			f_seed2 = 10;
    			break;
    		case CM_PRICE_FEN:
    			f_seed2 = 100;
    			break;
    		default:
    			f_seed2 = 100;
    	}
    	F_result = new Float(f_inPrice * f_rebat * f_seed2 + f_seed1);
    	L_temp  = new Long(F_result.longValue());
    	F_result = new Float(L_temp.floatValue()/f_seed2);
    	    	
    	return F_result.floatValue();
    	 
    }
    
    
    //=============================================================================
    //Name:Price.fitThisPrice(float f_inPrice)
    //Author:	wan zhong
    //Date:		2001-03-016
    //Discribtion:
    //			检查该价格是否合理
    //ReturnValue:True---------successful
    //			  False-----System ERROR
    //==============================================================================		
	public boolean fitThisPrice (float f_inPrice){
		//MaxPrice && MinPrice
		float f_Temp;
		//==================add by Larry.Qin in 2001-5-28 =======
		CM_Log("f_BasePrice*f_Rebat:" + CalRebat(f_BasePrice,f_Rebat));
		CM_Log("f_inPrice:" + f_inPrice);   
		CM_Log("f_Rebat:" + f_Rebat);
		if ((CalRebat(f_BasePrice,f_Rebat) == f_inPrice)&&f_Rebat!=0&&f_inPrice!=0) 
			return true;
		//============================
		if(f_MaxPrice >0 && f_MinPrice >=0 )
		{
	  		if(f_inPrice<=f_MaxPrice && f_inPrice>=f_MinPrice)
			  	return true;
			else 
				return false;
		}
		//MinRebat
		//CM_Log("Price.MinRebat:" + this.MinRebat);
		CM_Log("Price.In Rebat0:" + f_MinRebat);
		if(this.f_MinRebat>0 && this.f_BasePrice>0)
	//		&& this.f_MinRebat<=1)
		{
			CM_Log("Price.In Rebat1:"+f_MinRebat);
			f_Temp = CalRebat(f_BasePrice,f_MinRebat); 
			CM_Log("Price.In f_temp:"+f_Temp + "::" + f_BasePrice + "::" + f_inPrice);
			
			if(f_MinRebat <=1){
				if(f_inPrice <= f_BasePrice && f_inPrice >= f_Temp)
					return true;
				else
					return false;
			}
			else
			{	
				if(f_inPrice >= f_BasePrice && f_inPrice <= f_Temp)
					return true;
				else
					return false;
			}
		}
		CM_Log("Price.In Rebat3");
		//Discount
		if(this.f_Discount>0 && this.f_BasePrice >= f_Discount)
		{
			f_Temp = f_BasePrice - f_Discount;
			if(f_inPrice <= f_BasePrice && f_inPrice >= f_Temp)
				return true;
			else
				return false;
		}
		
		//MinDiscount && MaxDiscount
		if( f_MinDiscount>0 && 
			f_BasePrice >= f_MaxDiscount 
			&& f_MaxDiscount > 0 
			&& f_MaxDiscount >= f_MinDiscount )
		{
			if(f_inPrice <= (f_BasePrice - f_MinDiscount)
				&& f_inPrice >= (f_BasePrice - f_MaxDiscount))
				return true;
			else
				return false;
		}
		//CaleRebat
		if(f_BasePrice == f_inPrice) return true;
		return false;
		
		
	}
	//=============================================================================
    //Name:Price.calResult(float f_inPrice)
    //Author:	wan zhong
    //Date:		2001-03-26
    //Discribtion:
    //			计算价  格注：Discount 运算优先于Rebat
    //ReturnValue:>0---------successful
    //			  <0-----System ERROR
    //==============================================================================		
    
    
		public float calResult (float f_inPrice){
			
			if(f_Discount >0)
				return f_inPrice - f_Discount;
			if(f_Rebat>0 && f_Rebat<=1)
				return CalRebat(f_inPrice,f_Rebat);
		
			//f_inPrice *= F_Rebat.valueof();
			return f_inPrice;
		}
//=============================================================================
//Name:Price.getBasicPricebyBarCode(String ST_TransitID,String ST_BarCode)
//Author:	Leon Shi 
//Date:		2001-03-016
//Discribtion:
//			通过BarCode取得价格
//ReturnValue:>=0---------successful
//			  <0-----System ERROR
//            -2------BarCode Not Find
//			  -3------DB Error
//            -4------Empty ID
//==============================================================================		
    public float getBasicPricebyBarCode(CMData data,String ST_TransitID,String ST_BarCode)
    {
    	//Error Code Map===Begin===
    	final float NOTFIND 	= -2;
    	final float EMPTYID 	= -4;
    	final float DBERROR 	= -3;
    	final float SYSERROR   	= -5;
    	//Code Map ====End======
    	
    	String ST_Price;
    	Float 	F_result; 
    	if(ST_TransitID.trim() == "" || ST_TransitID == null) 
    		return EMPTYID; 
    	String ST_Sql = "SELECT BASIC_UNITPRICE FROM BASIC_PRICE "
    		+" WHERE MODEL_CODE = (SELECT MODEL_CODE FROM V_ALL_GOODS " +
    		" WHERE BAR_CODE = '" +  ST_TransitID + "'";
    	
    	ResultSet   resSet;
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return CM_ERROR;
	    	if(!resSet.next()){
	    		return NOTFIND;
	    	}
	    	ST_Price = resSet.getString("BASIC_PRICE");
	    	if(ST_Price == null) return NOTFIND;
	    	
			F_result = new Float(ST_Price);
					
		}
		catch (SQLException e)
		{
			//加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
			//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
			return SYSERROR;
		}
		return F_result.floatValue();
    	
    }
    
 /*   public float getBasicPricebyModelCode(String ST_TransSitID,String ST_ModelCode)
    {
    		return this.f_BasePrice;
    }
	public float [] getBasicAllPricebyBarCode(String ST_TransitID,String ST_BarCode)
    {
    		return this.f_BasePrice;
    }
    public float [] getAllBasicPricebyModelCode(String ST_TransSitID,String ST_ModelCode[])
    {
    		return this.f_BasePrice;
    }
		*/		
}
