/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : WholeSaleDetail.class  			                                       */
/*      Parent Class    : BillObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : It is a WholeSaleDetail class extends from BillObj						     */
/*      Fields          : 			                          								                   */
/*      Methods         :    																                   					     */
/*                       Insert(CMData data)																				         */
/*                       Update(CMData data)					 															         */
/*                       Delete(CMData data)																				         */
/*                       Delete(CMData data,String ST_ID)														         */
/*                       Valid()																										         */
/*                                																									         */
/*      Creator         : WangYue                                                       */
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
import  cm.ebms.cmc.cmcbusobj.*;
import cm.*;
import java.util.*;
import java.sql.*;
import weblogic.common.*;

public class AccountDetail extends BillObj{
	
	private String	ST_Modecode;	    //品类编码
	//private String	ST_CategoryCode;	
	//private String	ST_Category;	    //品类
	private String	ST_StoreBatchCode;   //批次码 
	private String	ST_GoodsSN;          //商品内码
	private Long	L_RetailGoodsDetSN; //序列号

	private String	ST_RetialTranSN;     //零售交易单号
    private String	ST_StorID;			 //营业点仓库编号
	private String	ST_CustID;           //客户编号
//	private long	l_RetialTtanCount;   //交易商品总数
	
	private String	ST_RetailTranTime;   //交易时间
	private String	ST_RetailTranMark;   //交易备注
	private String	ST_PersUserID;       //用户名ID

	private Float	F_RetialTtanAmount;  //交易总金额
	private Long	L_Qty;	            //数量
	private Double	D_Amount;	        //金额
	
	private double	D_SinPrice;	        //价格

	private String	ST_SalePlan;	    //销售计划
	private Integer     I_RetailDetIfPack;   //打包
	private Long	L_PackQty;	            //打包数量
	private Double	D_PackAmount;	        //打包金额
	
	private String	ST_Currency;	    //币种
	private String	ST_PayMode;	        //付款方式
	
	private String	ST_TranType;      //交易类型(通过代码定义)
    private	int  i_RespCode;          //sp返回int
    private	String  ST_RespText;      //sp返回string
	
    private Vector	V_AccountDetail;      //交易明细
/*
  public
*/	


	public void setRetailDetIfPack(Integer RetailDetIfPack){
		I_RetailDetIfPack=RetailDetIfPack;
	}
	public Integer getTRetailDetIfPack(){
		return I_RetailDetIfPack;
	}//交易类型


	public void setTranType(String TranType){
		ST_TranType=TranType;
	}
	public String getTranType(){
		return ST_TranType;
	}//交易类型


	public String getRespText()
	{
		return this.ST_RespText;
	}//sp返回string

	public int getRespCode()
	{
		return this.i_RespCode;
	}//sp返回int

	public void setRetialTranSN(String RetialTranSN){
		ST_RetialTranSN=RetialTranSN;
	}
	public String getRetialTranSN(){
		return this.ST_RetialTranSN;
	}

	public void setStorID(String StorID){
		ST_StorID=StorID;
	}
	public void setCustID(String CustID){
		ST_CustID=CustID;
	}
	public void setRetialTtanAmount(Float RetialTtanAmount){
		F_RetialTtanAmount=RetialTtanAmount;
	}
	public void setRetailTranTime(String RetailTranTime){
		ST_RetailTranTime=RetailTranTime;
	}
	public void setRetailTranMark(String RetailTranMark){
		ST_RetailTranMark=RetailTranMark;
	}
	public void setPersUserID(String PersUserID){
		ST_PersUserID=PersUserID;
	}

	//set and get L_RetailGoodsDetSN method
	public void setRetailGoodsDetSN(Long RetailGoodsDetSN){
		L_RetailGoodsDetSN=RetailGoodsDetSN;
	}
	public Long getRetailGoodsDetSN(){
		return L_RetailGoodsDetSN;
	}

	//set and get 品类编码 method
	public void setModecode(String Modecode){
		ST_Modecode=Modecode;
	}
	public String getModecode(){
		return ST_Modecode;
	}

	//set and get ST_CategoryCode method
/*		
	public void setCategoryCode(String CategoryCode){
		ST_CategoryCode=CategoryCode;
	}
	
	public String getCategoryCode(){
		return ST_CategoryCode;
	}
*/	
	//set and get 批次码 method	
	public void setStoreBatchCode(String StoreBatchCode){
		ST_StoreBatchCode=StoreBatchCode;
	}
	
	public String getStoreBatchCode(){
		return ST_StoreBatchCode;
	}
		
	//set and get ST_GoodsSN method	
	public void setGoodsSN(String GoodsSN){
		ST_GoodsSN=GoodsSN;
	}
	
	public String getGoodsSN(){
		return ST_GoodsSN;
	}
		
	
	////set and get ST_Category method
/*
	public void setCategory(String Category){
		ST_Category=Category;
	}
	
	
	public String getCategory(){
		return ST_Category;
	}
	
*/	
	
	
	//set and get ST_SalePlan method
	public void setSalePlan(String SalePlan){
		ST_SalePlan=SalePlan;
	}
	
	
	public String getSalePlan(){
		return ST_SalePlan;
	}
	
	//set and get D_SinPrice method
	public void setSinPrice(double SinPrice){
		D_SinPrice=SinPrice;
	}
	
	
	public double getSinPrice(){
		return D_SinPrice;
	}
	
	//set and get Amount method
	public void setAmount(Double Amount){
		D_Amount=Amount;
	}

	public Double getAmount(){
		return D_Amount;
	}

	//set and get Amount method
	public void setPackAmount(Double PackAmount){
		D_PackAmount=PackAmount;
	}

	public Double getPackAmount(){
		return D_PackAmount;
	}	
	//set and get ST_Currency method
	public void setCurrency(String Currency){
		ST_Currency=Currency;
	}
	
	
	public String getCurrency(){
		return ST_Currency;
	}
	
	
	//set and get ST_PayMode method
	public void setPayMode(String PayMode){
		ST_PayMode=PayMode;
	}
	
	
	public String getPayMode(){
		return ST_PayMode;
	}
	
	
	//set and get L_Qty method
	public void setQty(Long Qty){
		L_Qty=Qty;
	}
	
	public Long getQty(){
		return L_Qty;
	}

	//set and get L_PackQty method
	public void setPackQty(Long PackQty){
		L_PackQty=PackQty;
	}
	
	public Long getPackQty(){
		return L_PackQty;
	}
	
	/**
    Name             : selectSeq<br>
    Function         : 生成商品交易号<br>
    Parameter        : CMData<br>
    Return           : int;    success return DB_OK, failed return others;<br>
    Author           : WangYue<br>
    Last Update Date : 2001-3-30<br>
    */	
    public String selectSeq(CMData data){
    	String ST_Sql;
    	//
    	ST_Sql = "SELECT seq_tran_retail.NEXTVAL FROM dual";
    	ResultSet   resSet;
    	try{
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return null;
	    	if(!resSet.next()){
	    		return null;
	    	}
			this.ST_RetialTranSN = resSet.getString(1).toString();

			// sequence Waiting DBA...
		}
		catch (SQLException e)
		{

			return null;
		}
		return this.ST_RetialTranSN;
	}
			
	/**
    Name             : Insert<br>
    Function         : 保存交易主表<br>
    Parameter        : CMData<br>
    Return           : int;    success return DB_OK, failed return others;<br>
    Author           : WangYue<br>
    Last Update Date : 2001-3-30<br>
    */
	public int Insert(CMData data)
	{
		this.ST_RetialTranSN = this.selectSeq(data);
		//营业点，客户编号，交易总额，时间，备注，操作人
	
		String ST_Sql = "INSERT INTO RETIAL_TRAN (RETIAL_TRAN_SN,STOR_ID," +
			"CUST_ID,RETAIL_TRAN_AMOUNT," +
	    	"RETAIL_TRAN_TIME,RETAIL_TRAN_MARK,PERS_USERNAME) values(";
    	ST_Sql = ST_Sql  + CM_setSQLString(this.ST_RetialTranSN);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_StorID);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_CustID);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.F_RetialTtanAmount);
    	ST_Sql = ST_Sql + "," + CM_setSQLStringDate(this.ST_RetailTranTime);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_RetailTranMark);
    	ST_Sql = ST_Sql + "," + CM_setSQLString(this.ST_PersUserID);
		ST_Sql = ST_Sql + ")";	
			
		
		if (data.DBExecute(ST_Sql)==DB_OK){
			return DB_OK;
			}
		else{
		    CM_Log("Debug sql:" + ST_Sql);
			return DB_ERROR;
		}
    }
  	
	
	/**
    Name             : Insert_Detail<br>
    Function         : 对商品交易明细进行处理<br>
    Parameter        : CMData<br>
    Return           : int;      success return CM_OK, failed return others;<br>
    Author           : WangYue<br>
    Last Update Date : 2001-3-30 16:00<br>
    */
	public int Insert_Detail(CMData data)
	{	
		
        //用Store Produce实现明细处理
        String ST_Proc;
        
        //10个in ,2个out
        //单号，品类，批次，内码，序列号，销售计划，数量，金额,打包,打包数量,打包金额,交易类型
        //交易类型
        // trantype: 'DEL'---删除
        //           'ADD'---增加 
        //           'UPDATE-更改
	    /*
        if (this.ST_TranType != CM_TRUEDELETE) {
        	this.ST_TranType = CM_TRUEADD;
        	}
        */
        
        try{
		  CallableStatement CS_Cstate ;
		  
		  /*
		  int i_dbConn;
          CMData tempDB = new CMData();
          i_dbConn = tempDB.DBConnect();
          
          System.out.println("i_dbConn:" +i_dbConn);
          
          if (i_dbConn != CM_OK) return CM_ERROR;
          */
          
          ST_Proc = "pay_tran_detail(?,?,?,?,?,?,?,?,?,?,?,?,?,?)" ;
          
          CS_Cstate = data.Callproc(ST_Proc);
          // System.out.println(CS_Cstate);
		    //参数input设置
 		    /* 测试使用
		    CS_Cstate.setString(1,"B1");
		    CS_Cstate.setString(2,"1");
		    CS_Cstate.setString(3,"1");
		    CS_Cstate.setString(4,"1");
		    CS_Cstate.setString(5,"1");
		    CS_Cstate.setString(6,"1");
		    CS_Cstate.setLong(7,1);
		    CS_Cstate.setDouble(8,1);
		    CS_Cstate.setInt(9,1);
		    CS_Cstate.setLong(10,1);
		    CS_Cstate.setDouble(11,1);
		    CS_Cstate.setString(12,"ADD"); 
    		*/    
            CS_Cstate.setString(1,this.ST_RetialTranSN);
            CS_Cstate.setString(2,this.ST_Modecode);
            CS_Cstate.setString(3,this.ST_StoreBatchCode);
            CS_Cstate.setString(4,this.ST_GoodsSN);
            CS_Cstate.setLong(5,this.L_RetailGoodsDetSN.longValue());
            CS_Cstate.setString(6,this.ST_SalePlan);
            CS_Cstate.setInt(7,this.I_RetailDetIfPack.intValue());
            CS_Cstate.setLong(8,this.L_PackQty.longValue());       
            CS_Cstate.setDouble(9,this.D_PackAmount.doubleValue());
            CS_Cstate.setLong(10,this.L_Qty.longValue());
            CS_Cstate.setDouble(11,this.D_Amount.doubleValue());
            CS_Cstate.setString(12,this.ST_TranType);

           //参数output设置
		    CS_Cstate.registerOutParameter(13,java.sql.Types.INTEGER);
		    CS_Cstate.registerOutParameter(14,java.sql.Types.VARCHAR);
           
           /*测试使用*/
            
            CM_Log("this.ST_RetialTranSN:" + this.ST_RetialTranSN );
            CM_Log("this.ST_Modecode:" +this.ST_Modecode);
            CM_Log("this.ST_StoreBatchCode:" +this.ST_StoreBatchCode);
            CM_Log("this.ST_GoodsSN:" +this.ST_GoodsSN);
            CM_Log("this.L_RetailGoodsDetSN:" +this.L_RetailGoodsDetSN);
            CM_Log("this.ST_SalePlan:" +this.ST_SalePlan);
            CM_Log("this.ST_Qty:" +this.L_Qty.longValue());
            CM_Log("this.D_Amount:" +this.D_Amount.doubleValue());
            CM_Log("this.I_RetailDetIfPack:" +this.I_RetailDetIfPack.intValue());
            CM_Log("this.L_PackQty:" +this.L_PackQty.longValue());
            CM_Log("this.D_PackAmoun:" +this.D_PackAmount.doubleValue());
            CM_Log("this.ST_TranType:" +this.ST_TranType);
            
            CS_Cstate.execute();

 			this.i_RespCode = CS_Cstate.getInt(13);
			this.ST_RespText = CS_Cstate.getString(14);
			
	        CM_Log("Debug sp return:"+this.ST_RespText);
		    
		    if (this.i_RespCode < 0)  return CM_ERROR	;	    
		    
		  }
	    
		  catch (Exception e) {
			  CM_Log("Debug Exception:" + e);
			  return CM_ERROR;
              }
		return CM_OK;
          
	}
	
	/**
    Name             : Update_Mas<br>
    Function         : Update交易主表<br>
    Parameter        : CMData<br>
    Return           : int;      success return DB_OK, failed return others;<br>
    Author           : Wangyue<br>
    Last Update Date : 2001-3-30 16:00<br>
    */
	public int Update_Mas(CMData data){
		String ST_Sql = "Update retial_tran SET ";
		ST_Sql = ST_Sql +"RETIAL_TRAN_SN="      + CM_setSQLString(this.ST_RetialTranSN);
		ST_Sql = ST_Sql +",STOR_ID="            + CM_setSQLString(this.ST_StorID);
		ST_Sql = ST_Sql +",CUST_ID="            + CM_setSQLString(this.ST_CustID);
		ST_Sql = ST_Sql +",RETAIL_TRAN_AMOUNT=" + CM_setSQLString(this.F_RetialTtanAmount);
		ST_Sql = ST_Sql +",RETAIL_TRAN_TIME="   + CM_setSQLStringDate(this.ST_RetailTranTime);
		ST_Sql = ST_Sql +",RETAIL_TRAN_MARK="   + CM_setSQLString(this.ST_RetailTranMark);
		ST_Sql = ST_Sql +",PERS_USERNAME="      + CM_setSQLString(this.ST_PersUserID);
		ST_Sql = ST_Sql +" WHERE RETIAL_TRAN_SN = " + CM_setSQLString(this.ST_RetialTranSN);

		if (data.DBExecute(ST_Sql)==DB_OK){
			return DB_OK;
			}
		else{
		    CM_Log("Debug Sql:"+ST_Sql);
			return DB_ERROR;
		}
			
	}	
	
	/**
    Name             : Update<br>
    Function         : Update交易主细表<br>
    Parameter        : CMData<br>
    Return           : int;      success return CM_OK, failed return others;<br>
    Author           : WangYue<br>
    Last Update Date : 2001-3-30 <br>
    */
	public int Update(CMData data)
	{
        //对细表先删除后增加
		this.setTranType(CM_TRUEUPDATE);
		if(this.Insert_Detail(data)!=CM_OK)
		{
 			return CM_ERROR	;
		}

		this.setTranType(CM_TRUEADD);
		if(this.Insert_Detail(data)!=CM_OK)
		{
 			return CM_ERROR	;
		}
		//单独对主表update        
        if(this.Update_Mas(data)!=CM_OK)
		{
 			return CM_ERROR	;
		}
        
		return CM_OK; 
	}
  
	

	/**
    Name             : Delete<br>
    Function         : 物理删除交易主细表<br>
    Parameter        : CMData<br>
    Return           : int  success return CM_OK, failed return others;<br>
    Author           : wangyue<br>
    Last Update Date : 2001-3-30 15:20<br>
    */
	public int Delete(CMData data)
	{
        //真正删除,主表细表一起删除
		this.setTranType(CM_TRUEDELETE);
		if(this.Insert_Detail(data)!=CM_OK)
		{
 			return CM_ERROR	;
		}
		 
		if (this.getRespCode()<CM_OK) return CM_ERROR	;
         	    
		return CM_OK; 
	}
        		


	
	/**
    Name             : Valid<br>
    Function         : Process the Class Validate<br>
    Parameter        : null
    Return           : boolean      success return CHECK_PASS, failed return false;<br>
    Author           : Qinjunjun<br>
    Last Update Date : 20001-3-16 16:00<br>
    */
    
	public boolean Valid(){
		return CHECK_PASS;
	}
}
