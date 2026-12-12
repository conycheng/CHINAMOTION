/*********************************************************************************************/
/*                                                                                           */
/*      Class Name      : SalesPlan.class   			                                       */
/*      Parent Class    : CmcbusObj	                                                           */
/*      Related Class   :                                                                    */
/*      Description     : SalesPlan																     */
/*      Fields          : 			                          								                   */
/*      Methods         :
		setPlanID(CMData data)
		setPlanName(CMData data)
		setF_PlanPrice(CMData data)
		setVhwaLocations(CMData data)
		setVmolModels(CMData data)
		setVacVector(CMData data)
		setBeginTime(CMData data)
		setEndTime(CMData data)
		setRemark(CMData data)
		setI_AllPosition(CMData data)
		setIsBatch(CMData data)
		setAllModel(CMData data)
		setAllActor(CMData data)
		setFPrice(CMData data)
		setHighPrice(CMData data)
		setLowPrice(CMData data)
		setCodeMap(CMData data)
		getPlanID(CMData data)
		getPlanName(CMData data)
		getF_PlanPrice(CMData data)
		getVhwaLocations(CMData data)
		getVmolModels(CMData data)
		getVacVector(CMData data)
		getBeginTime(CMData data)
		getEndTime(CMData data)
		getRemark(CMData data)
		getAllPosition(CMData data)
		getIsBatch(CMData data)
		getAllModel(CMData data)
		getAllActor(CMData data)
		getFPrice(CMData data)
		getHighPrice(CMData data)
		getLowPrice(CMData data)
		getCodeMap(CMData data)
		getDetail(CMData data)
		getDetail()
		fitThisPlan(GoodSet data)
		getPlan(GoodSet data)
		UpdateSelf(CMData data)
		UpdateAll(CMData data)
		fitThisPlan(Actor data)
		fitThisPlan(WareHouse data)
		fitThisPlan(ModelCode data)

*/
/*                                																									         */
/*      Creator         : Wanzhong                                                         */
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
import cm.ebms.cmc.cmcbusobj.commodity.*;
import cm.*;
import cm.ebms.*;
import java.util.*;
import java.sql.*;
import cm.ebms.cmc.cmctransobj.*;
public class SalesPlan extends CMCBusObj {
  private String  ST_PlanID;
  private String  ST_PlanName;
  private Float   F_PlanPrice;
  private String  BeginTime;
  private String  EndTime;
  private String  StrRemark;
  private Float   F_HighPrice;
  private Float   F_LowPrice;
  private Integer I_AllPosition;
  private Integer I_IsBatch;
  private Integer I_AllModel;
  private Integer I_AllActor;
  public  Vector  VSalePlanGoodsDetail;
  public Vector  VRoleRightsDetail;
  public Vector  VSalePlanStoreDetail;
  private Integer I_IsDelete;
  private Float   F_Discount_Money;
  private Float   F_Discount_Rate;
  private Float   F_High_Discount;
  private Float   F_Account_Price;
  private String  ST_PersName;
  private CommSet CS_CommSet;
  private int CM_MODELTYPE04=-99; //四类商品如果没有查找到基本价格的时候，返回的价格
  //add by Larry.Qin 2001-04-24 18:00
  public Float  F_MinRebat;     //最低折扣率
  public Float  F_MaxDiscount;	//最高折扣金额
  public Float  F_MinDiscount;	//最低折扣金额
//==============================================
//		Get&Set
//==============================================
  public  void setPersName(String ST_Input){
    this.ST_PersName=ST_Input;
  }
  public void setIsDelete(Integer I_Input){
		this.I_IsDelete = I_Input;
	}
	public Integer getIsDelete(){
		return this.I_IsDelete;
	}
  public  void setPlanID(String ST_Input){
    this.ST_PlanID=ST_Input;
  }
  public  void setPlanName(String ST_Input){
    this.ST_PlanName=ST_Input;
  }
  public  void setPlanPrice(Float F_Input){
    this.F_PlanPrice = F_Input;
  }
  public  void setDiscount_Money(Float F_Input){
    this.F_Discount_Money = F_Input;
  }
  public  void setAccount_Price(Float F_Input){
    this.F_Account_Price = F_Input;
  }
  public  void setDiscount_Rate(Float F_Input){
    this.F_Discount_Rate = F_Input;
  }
  public  void setHigh_Discount(Float F_Input){
    this.F_High_Discount= F_Input;
  }
  public  void setVSalePlanStoreDetail(Vector V_Input){
    this.VSalePlanStoreDetail=V_Input;
  }
  public  void setVmolModels(Vector ST_Input){
    this.VSalePlanGoodsDetail=ST_Input;
  }
  public  void setVacVector(Vector ST_Input){
    this.VRoleRightsDetail=ST_Input;
  }
  public  void setBeginTime(String ST_Input){
    this.BeginTime=ST_Input;
  }
  public  void setEndTime(String ST_Input){
    this.EndTime=ST_Input;
  }
  public  void setRemark(String ST_Input){
    this.StrRemark=ST_Input;
  }
  public  void setAllPosition(Integer ST_Input){
    this.I_AllPosition=ST_Input;
  }
  public  void setIsBatch(Integer ST_Input){
    this.I_IsBatch=ST_Input;
  }
  public  void setAllModel(Integer ST_Input){
    this.I_AllModel=ST_Input;
  }
  public  void setAllActor(Integer ST_Input){
    this.I_AllActor=ST_Input;
  }
  public  void setHighPrice(Float F_Input){
    this.F_HighPrice = F_Input;
  }
  public  void setLowPrice(Float F_Input){
    this.F_LowPrice = F_Input;
	}
	public  String getPersName(){
    return this.ST_PersName;
  }
	public  String getPlanID(){
    return this.ST_PlanID;
  }
  public  String getPlanName(){
    return this.ST_PlanName;
  }
  public Float getPlanPrice(){
    return this.F_PlanPrice;
  }
  public Float getDiscount_Money(){
    return this.F_Discount_Money;
  }
  public Float getDiscount_Rate(){
    return this.F_Discount_Rate;
  }
  public Float getAccount_Price(){
    return this.F_Account_Price;
  }
  public Float getHigh_Discount(){
    return this.F_High_Discount;
  }
  public  Vector getVSalePlanStoreDetail(){
    return this.VSalePlanStoreDetail;
  }
  public  Vector getVmolModels(){
    return this.VSalePlanGoodsDetail;
  }
  public  Vector getVacVector(){
    return this.VRoleRightsDetail;
  }
  public  String getBeginTime(){
    return this.BeginTime;
  }
  public  String getEndTime(){
    return this.EndTime;
  }
  public  String getRemark(){
    return this.StrRemark;
  }
  public  Integer getAllPosition(){
    return this.I_AllPosition;
  }
  public  Integer getIsBatch(){
    return this.I_IsBatch;
  }
  public  Integer getAllModel(){
    return this.I_AllModel;
  }
  public  Integer getAllActor(){
    return this.I_AllActor;
  }
  public  Float getHighPrice(){
    return this.F_HighPrice;
  }
  public  Float getLowPrice(){
    return this.F_LowPrice;
  }
//=============================================================================
//Name:SalesPlan.IsBatch(CMData data ,String ST_PlanID)
//Author:	wan zhong
//Date:		2001-03-016
//Discribtion:
//			销售计划是否打包
//ReturnValue:CM_YES---------Is Batch
//			  CM_NO-----Not Batch
//				other-----Error
//==============================================================================
  //public  int IsBatch(){
  	public  int IsBatch(){
     if(this.I_IsBatch.intValue() == CM_YES){
     	 return CM_YES;
     	}else{
     		return CM_NO;
     	}
   }
  //=============================================================================
  //Name:SalesPlan.getDetail()
  //Author:	wan zhong
  //Date:		2001-03-016
  //Discribtion:
  //			取详细销售计划
  //ReturnValue:CM_OK---------successful
  //			  CM_ERROR-----System ERROR
  //==============================================================================
  public  int getSelfDetail(CMData data,String ST_Input){
    if(ST_Input == null || ST_Input.trim() == "")
    	return CM_IDEMPTY;
      this.ST_PlanID = ST_Input;
      if(getSelfDetail(data) != CM_OK) return CM_ERROR;
      return CM_OK;
    }

  public  int getAllDetail(CMData data,String ST_Input){
  	if(ST_Input == null || ST_Input.trim() == "")
     	return CM_IDEMPTY;
    this.ST_PlanID = ST_Input;
    if(getAllDetail(data) != CM_OK) return CM_ERROR;
    return CM_OK;
  }

  public  int getSelfDetail(CMData data){
    String ST_Sql;
    if(this.ST_PlanID == null || this.ST_PlanID.trim() == "")
    	return CM_IDEMPTY;
    ST_Sql = "SELECT SALE_PLAN_SN,PERS_USERNAME,SALE_PLAN_BIULD_DATE,"
           + "SALE_PLAN_START_DATE,SALE_PLAN_END_DATE,SALE_PLAN_ATTRI,"
           + "SALE_PLAN_DISCOUNT_MONEY,SALE_PLAN_DISCOUNT_RATE,"
           + "SALE_PLAN_UNITPRICE,SALE_PLAN_HIGH_PRICE,"
           + "SALE_PLAN_LOW_PRICE,SALE_PLAN_HIGH_DISCOUNT,"
           + "SALE_PLAN_DESC ,SALE_PLAN_ALLPOSITION,SALE_PLAN_ACCOUNT_PRICE,"
           + "SALE_PLAN_ISBATCH,SALE_PLAN_ALLMODEL,SALE_PLAN_ALLACTOR,"
           + "IF_DELETE"
           + " FROM SALE_PLAN WHERE SALE_PLAN_SN='" + ST_PlanID + "'";
    CM_Log("oooooooooootest3"+ST_Sql);

    ResultSet   resSet;
    String s;
    try{
      CM_Log("oooooooooootest14");
      resSet = data.DBSelect(ST_Sql);
      if(resSet==null) {
      	CM_Log("oooooooooootest4");
      	return CM_ERROR;
      }
      CM_Log("oooooooooootest5");
      if(!resSet.next()){
      	CM_Log("oooooooooootest6");
        return CM_NOTFIND;
      }
      CM_Log("oooooooooootest16");
      this.ST_PlanID=resSet.getString("SALE_PLAN_SN");
      CM_Log("oooooooooootest20");
      this.setPersName 	    (resSet.getString("PERS_USERNAME"));
		  CM_Log("Michael*22");
			this.setPlanName 	    (resSet.getString("SALE_PLAN_DESC"));
		  CM_Log("Michael*22");
			s = resSet.getString("SALE_PLAN_UNITPRICE");
      this.F_PlanPrice = (s != null) ? new Float(s) : null;
      s=resSet.getString("SALE_PLAN_START_DATE");
      if (!s.trim().equals("")){
					int i=0;
					i=s.indexOf(" ");
					s=s.substring(0,i);
				}
			this.BeginTime= s ;
      CM_Log("oooooooooootest20");

      s= resSet.getString("SALE_PLAN_END_DATE");
      if (!s.trim().equals("")){
					int i=0;
					i=s.indexOf(" ");
					s=s.substring(0,i);
				}
			this.EndTime= s ;
      CM_Log("oooooooooootest20");
      this.StrRemark=resSet.getString("SALE_PLAN_ATTRI");
      CM_Log("oooooooooootest17");

      s = resSet.getString("SALE_PLAN_HIGH_PRICE");
      CM_Log("oooooooooootest20");
      this.F_HighPrice = (s != null) ? new Float(s) : null;
      CM_Log("oooooooooootest18");

      s = resSet.getString("SALE_PLAN_LOW_PRICE");
      CM_Log("oooooooooootest28");
      this.F_LowPrice = (s != null) ? new Float(s) : null;

      s = resSet.getString("SALE_PLAN_DISCOUNT_MONEY");
      this.F_Discount_Money = (s != null) ? new Float(s) : null;
      CM_Log("oooooooooootest19");

      s = resSet.getString("SALE_PLAN_DISCOUNT_RATE");
      this.F_Discount_Rate = (s != null) ? new Float(s) : null;

      s = resSet.getString("SALE_PLAN_HIGH_DISCOUNT");
      this.F_High_Discount = (s != null) ? new Float(s) : null;

      s = resSet.getString("SALE_PLAN_ACCOUNT_PRICE");
      this.F_Account_Price = (s != null) ? new Float(s) : null;

      s =resSet.getString("SALE_PLAN_ALLPOSITION");
      this.I_AllPosition = (s != null) ? new Integer(s) : null;

      s =resSet.getString("SALE_PLAN_ISBATCH");
      this.I_IsBatch = (s != null) ? new Integer(s) : null;
      CM_Log("oooooooooootest20");

      s =resSet.getString("SALE_PLAN_ALLMODEL");
      this.I_AllModel = (s != null) ? new Integer(s) : null;

      s =resSet.getString("SALE_PLAN_ALLACTOR");
      this.I_AllActor = (s != null) ? new Integer(s) : null;

      s =resSet.getString("IF_DELETE");
      this.I_IsDelete = (s != null) ? new Integer(s) : null;
      CM_Log("oooooooooootest7");

    }
    catch(SQLException e){
    	CM_Log("oooooooooootest8");
      return DB_ERROR;
    }
    CM_Log("oooooooooootest9");
    return DB_OK;
  }

  public  int getAllDetail(CMData data){
    String          ST_SelectSql="";
    Sale_Plan_Goods spg_Goods;
    Role_Rights     rr_Rights;
    SalePlan_Store  ss_Store;
    System.out.println("oooooooooootest");
    CM_Log("oooooooooootest1");
    this.VSalePlanGoodsDetail =new Vector();
    this.VRoleRightsDetail    =new Vector();
    this.VSalePlanStoreDetail =new Vector();
    try{
    	int i_return;
    	CM_Log("oooooooooootest2");
      i_return = getSelfDetail(data);
    	if (i_return != DB_OK){
    	  CM_Log("Michael----0");
    	  return i_return;
    	}
    	CM_Log("Michael----1");
   ResultSet resSet;
   if(this.I_AllModel.intValue()!=1){
    	//begin of SALE_PLAN_GOODS
    	ST_SelectSql="SELECT SALE_PLAN_SN,SALEPLAN_GOODS_SN,CODE_ONE,"
    	            +"CODE_TWO,CODE_THREE,CODE_FOUR,CODE_FIVE,"
    	            +"CODE_SIX,CODE_SEVEN,MODEL_CODE,CODE_UNIT_PRICE "
    	            +" FROM SALE_PLAN_GOODS "
    	            +" WHERE SALE_PLAN_SN='"+this.ST_PlanID+"'";
    	resSet=data.DBSelect(ST_SelectSql);
    	CM_Log(ST_SelectSql);
    	if(resSet == null){
    	  return CM_DBERROR;
    	}
    	else{
    	  while(resSet.next()){
    	    spg_Goods=new Sale_Plan_Goods();
    	    spg_Goods.setSale_Plan_Sn(resSet.getString("SALE_PLAN_SN"));
    	    spg_Goods.setSale_Plan_Goods_Sn(resSet.getString("SALEPLAN_GOODS_SN"));
    	    spg_Goods.setCode_One(resSet.getString("CODE_ONE"));
    	    //if(spg_Goods.getCode_One()!=null)
    	    //  spg_Goods.setCode_One(spg_Goods.getCode_One().trim());
    	    spg_Goods.setCode_Two(resSet.getString("CODE_Two"));
    	    //if(spg_Goods.getCode_Two()!=null)
    	    // spg_Goods.setCode_Two(spg_Goods.getCode_Two().trim());
    	    spg_Goods.setCode_Three(resSet.getString("CODE_THREE"));
    	    //if(spg_Goods.getCode_Three()!=null)
    	    //  spg_Goods.setCode_Three(spg_Goods.getCode_Three().trim());
    	    spg_Goods.setCode_Four(resSet.getString("CODE_FOUR"));
    	    //if(spg_Goods.getCode_Four()!=null)
    	    //  spg_Goods.setCode_Four(spg_Goods.getCode_Four().trim());
    	    spg_Goods.setCode_Five(resSet.getString("CODE_FIVE"));
    	    //if(spg_Goods.getCode_Five()!=null)
    	    //  spg_Goods.setCode_Five(spg_Goods.getCode_Five().trim());
    	    spg_Goods.setCode_Six(resSet.getString("CODE_SIX"));
    	    //if(spg_Goods.getCode_Six()!=null)
    	    //  spg_Goods.setCode_Six(spg_Goods.getCode_Six().trim());
    	    spg_Goods.setCode_Seven(resSet.getString("CODE_SEVEN"));
    	    //if(spg_Goods.getCode_Seven()!=null)
    	    //  spg_Goods.setCode_Seven(spg_Goods.getCode_Seven().trim());
    	    spg_Goods.setCode_Unit_Price(resSet.getString("CODE_UNIT_PRICE"));
    	    spg_Goods.setModelCode(resSet.getString("MODEL_CODE"));
    	    CM_Log(">>>>>>>>>>>>"+spg_Goods.getCode_One()+"===");
    	    this.VSalePlanGoodsDetail.addElement(spg_Goods);
    	  }
    	}
    	//end of SALE_PLAN_GOODS
    }
    if(this.I_AllActor.intValue()!=1){
    	//begin of ROLE_RIGHTS
    	ST_SelectSql="SELECT SALE_PLAN_SN,ROLE_ID "
    	            +" FROM SALEPLAN_ROLE "
    	            +" WHERE SALE_PLAN_SN='"+this.ST_PlanID+"'";
    	resSet=data.DBSelect(ST_SelectSql);
    	CM_Log(ST_SelectSql);
    	if(resSet == null){
    	  return CM_DBERROR;
    	}
    	else{
    	  while(resSet.next()){
    	    rr_Rights=new Role_Rights();
    	    rr_Rights.setSale_Plan_Sn(resSet.getString("SALE_PLAN_SN"));
    	    rr_Rights.setRole_ID(resSet.getString("ROLE_ID"));
    	    this.VRoleRightsDetail.addElement(rr_Rights);
    	  }
    	}
    	//end of ROLE_RIGHTS
    }
    if(this.I_AllPosition.intValue()!=1){
    	//begin of SALEPLAN_STORE
    	ST_SelectSql="SELECT SALE_PLAN_SN,STOR_ID "
    	            +" FROM SALEPLAN_STORE "
    	            +" WHERE SALE_PLAN_SN='"+this.ST_PlanID+"'";
    	resSet=data.DBSelect(ST_SelectSql);
    	CM_Log(ST_SelectSql);
    	if(resSet == null){
    	  CM_Log("resSet is null");
    	  return CM_DBERROR;

    	}
    	else{
    	  while(resSet.next()){
    	  	CM_Log("resSet is not  null");
    	    ss_Store=new SalePlan_Store();
    	    ss_Store.setSale_Plan_Sn(resSet.getString("SALE_PLAN_SN"));
    	    ss_Store.setStore_ID(resSet.getString("STOR_ID"));
    	    this.VSalePlanStoreDetail.addElement(ss_Store);
    	  }
    	}
    	//end of SALEPLAN_STORE
    }
    }
    catch(SQLException e){
      return DB_ERROR;
    }
    CM_Log("reach to Return");
    return DB_OK;
  }

//=============================================================================
//Name:SalesPlan.Insert(CMData data)
//Author:	wan zhong
//Date:		2001-03-016
//Discribtion:
//	      插入销售计划
//ReturnValue:CM_OK---------successful
//			  CM_ERROR-----System ERROR
//==============================================================================
  public int Insert(CMData data){
    if(this.ST_PlanID == null) return CM_IDEMPTY;
    if(this.ST_PlanID.trim() == "") return CM_IDEMPTY;
    CM_Log("query++++:1");
    String ST_Sql = " INSERT INTO SALE_PLAN "
                 +"(SALE_PLAN_SN,SALE_PLAN_HIGH_PRICE,SALE_PLAN_LOW_PRICE,IF_DELETE,PERS_USERNAME, SALE_PLAN_UNITPRICE,"
                 +" SALE_PLAN_DISCOUNT_MONEY,SALE_PLAN_DISCOUNT_RATE,"
                 +" SALE_PLAN_HIGH_DISCOUNT,SALE_PLAN_START_DATE, SALE_PLAN_END_DATE,"
                 +" SALE_PLAN_ALLPOSITION, SALE_PLAN_ISBATCH,"
                 +" SALE_PLAN_ALLMODEL,SALE_PLAN_ALLACTOR,SALE_PLAN_ACCOUNT_PRICE,SALE_PLAN_DESC "
                 +")VALUES ( "
                 + CM_setSQLString(this.ST_PlanID)
                 +","+ CM_setSQLString(this.F_HighPrice)
                 +","+ CM_setSQLString(this.F_LowPrice)
                 +","+ CM_setSQLString(this.I_IsDelete)
                 +","+ CM_setSQLString(this.ST_PersName)
                 +","+ CM_setSQLString(this.F_PlanPrice)
                 +","+ CM_setSQLString(this.F_Discount_Money)
                 +","+ CM_setSQLString(this.F_Discount_Rate)
                 +","+ CM_setSQLString(this.F_High_Discount)
                 +","+ CM_setSQLStringDate(this.BeginTime)
                 +","+ CM_setSQLStringDate(this.EndTime)
                 +","+ CM_setSQLString(this.I_AllPosition)
                 +","+ CM_setSQLString(this.I_IsBatch)
                 +","+ CM_setSQLString(this.I_AllModel)
                 +","+ CM_setSQLString(this.I_AllActor)
                 +","+ CM_setSQLString(this.F_Account_Price)
                 +","+ CM_setSQLString(this.ST_PlanName)
                 +" )";
    CM_Log("test++++:"+ST_Sql);
    if (data.DBExecute(ST_Sql) != CM_OK){
    	CM_Log("query++++:"+ST_Sql);
      CM_Log(data.getDBError());
      return CM_ERROR;
    }
		//SALE_PLAN_GOODS
		CM_Log("query++++ok:2");
		Sale_Plan_Goods   spg_Goods=new Sale_Plan_Goods();
		if(this.I_AllModel.intValue()!=1)
	  for(int i=0;i<this.VSalePlanGoodsDetail.size();i++){
		  spg_Goods=(Sale_Plan_Goods)VSalePlanGoodsDetail.elementAt(i);
		  ST_Sql = " INSERT INTO SALE_PLAN_GOODS " +
						   " (SALE_PLAN_SN,SALEPLAN_GOODS_SN,CODE_ONE,"+
						   " CODE_TWO,CODE_THREE,CODE_FOUR,CODE_FIVE,"+
						   " CODE_SIX,CODE_SEVEN,MODEL_CODE," +
				 		   " CODE_UNIT_PRICE) VALUES ("+
				 		   CM_setSQLString(spg_Goods.getSale_Plan_Sn())+
			 		     ","+ new Integer(i + 1).toString();
			if(spg_Goods.getCode_One()==null)
			  ST_Sql = ST_Sql+","+ null;
			else
			  ST_Sql = ST_Sql+","+ CM_setSQLString(spg_Goods.getCode_One());
	    if(spg_Goods.getCode_Two()==null)
			  ST_Sql = ST_Sql+","+ null;
			else
			  ST_Sql = ST_Sql+","+ CM_setSQLString(spg_Goods.getCode_Two());
	    if(spg_Goods.getCode_Three()==null)
			  ST_Sql = ST_Sql+","+ null;
			else
			  ST_Sql = ST_Sql+","+ CM_setSQLString(spg_Goods.getCode_Three());
	    if(spg_Goods.getCode_Four()==null)
			  ST_Sql = ST_Sql+","+ null;
			else
			  ST_Sql = ST_Sql+","+ CM_setSQLString(spg_Goods.getCode_Four());
	    if(spg_Goods.getCode_Five()==null)
			  ST_Sql = ST_Sql+","+ null;
			else
			  ST_Sql = ST_Sql+","+ CM_setSQLString(spg_Goods.getCode_Five());
	    if(spg_Goods.getCode_Six()==null)
			  ST_Sql = ST_Sql+","+ null;
			else
			  ST_Sql = ST_Sql+","+ CM_setSQLString(spg_Goods.getCode_Six());
	    if(spg_Goods.getCode_Seven()==null)
			  ST_Sql = ST_Sql+","+ null;
			else
			  ST_Sql = ST_Sql+","+ CM_setSQLString(spg_Goods.getCode_Seven());

	    ST_Sql = ST_Sql+","+ CM_setSQLString(spg_Goods.getModelCode()) ;
	    //Float f=new Float(CM_setSQLString(spg_Goods.getCode_Unit_Price()));
	    //ST_Sql = ST_Sql+ ","+ f + " )";
	    ST_Sql = ST_Sql+ ","+ CM_setSQLString(spg_Goods.getCode_Unit_Price()) + " )";
	    if (data.DBExecute(ST_Sql) != CM_OK)  {
	    	CM_Log("query++++:"+ST_Sql);
	    	return CM_ERROR;
	   }
    }
    //ROLE_RIGHTS
    CM_Log("query++++ok:3");
    Role_Rights   rr_Rights = new Role_Rights();
    if(this.I_AllActor.intValue()!=1)
	  for(int i=0;i<this.VRoleRightsDetail.size();i++){
		  rr_Rights=(Role_Rights)this.VRoleRightsDetail.elementAt(i);
		  ST_Sql = " INSERT INTO SALEPLAN_ROLE (SALE_PLAN_SN,ROLE_ID) VALUES("
		            + CM_setSQLString(rr_Rights.getSale_Plan_Sn())
	              +","+ CM_setSQLString(rr_Rights.getRole_ID())
	              +" )";
	    if (data.DBExecute(ST_Sql) != CM_OK)   {
	    	CM_Log("query++++:"+ST_Sql);
	    	return CM_ERROR;
	    	}
    }
    //SALEPLAN_STORE
    CM_Log("query++++ok:4");
    SalePlan_Store   ss_Store=new SalePlan_Store();
    if(this.I_AllPosition.intValue()!=1)
		for(int i=0;i<this.VSalePlanStoreDetail.size();i++){
		  ss_Store=(SalePlan_Store)this.VSalePlanStoreDetail.elementAt(i);
		         ST_Sql = " INSERT INTO SALEPLAN_STORE (STOR_ID,SALE_PLAN_SN) "+
		          "VALUES(" + CM_setSQLString(ss_Store.getStore_ID())
	                    +","+ CM_setSQLString(ss_Store.getSale_Plan_Sn())
	                    +" )";
	    if (data.DBExecute(ST_Sql) != CM_OK)   {
	    	CM_Log("query++++:"+ST_Sql);
	    	return CM_ERROR;
	    	}
    }
    CM_Log("query++++ok:5");
    return CM_OK;
  }
  //=============================================================================
  //Name:SalesPlan.Delete(CMData data)
  //Author:	wan zhong
  //Date:		2001-03-016
  //Discribtion:
  //			取消销售计划
  //ReturnValue:CM_OK---------successful
  //			  CM_ERROR-----System ERROR
  //==============================================================================
  public int Delete(CMData data){
    if(this.ST_PlanID == null) return CM_IDEMPTY;
    if(this.ST_PlanID.trim() == "") return CM_IDEMPTY;

    String  ST_Sql="DELETE FROM SALE_PLAN_GOODS "
                  +" WHERE SALE_PLAN_SN='"+this.ST_PlanID+"'";
    CM_Log("Michael*S"+ST_Sql);
    if (data.DBExecute(ST_Sql) != CM_OK)    return CM_ERROR;
    //ROLE
    ST_Sql = "DELETE FROM SALEPLAN_ROLE"
            +" WHERE SALE_PLAN_SN='"+this.ST_PlanID+"'";
    CM_Log("Michael*S"+ST_Sql);
    if (data.DBExecute(ST_Sql) != CM_OK)    return CM_ERROR;
    //SALEPLAN_STORE
    ST_Sql = "DELETE FROM SALEPLAN_STORE"
            +" WHERE SALE_PLAN_SN='" + this.ST_PlanID + "'";
    CM_Log("Michael*S"+ST_Sql);
    if (data.DBExecute(ST_Sql) != CM_OK)    return CM_ERROR;
    //self
    ST_Sql = " DELETE FROM SALE_PLAN "
            +" WHERE SALE_PLAN_SN='"+this.ST_PlanID+"'";
    CM_Log("Michael*S"+ST_Sql);
    if (data.DBExecute(ST_Sql) != CM_OK)    return CM_ERROR;
    //清空Vector
    this.VSalePlanGoodsDetail = new Vector();
    this.VRoleRightsDetail  = new Vector();
    this.VSalePlanStoreDetail = new Vector();
    //ok
    return CM_OK;
  }

  public int Delete(CMData data,String ST_Input){
    this.ST_PlanID = ST_Input;
    return Delete(data);
  }

  //=============================================================================
  //Name:SalesPlan.UpdateSelf(CMData data)
  //Author:	wan zhong
  //Date:		2001-03-016
  //Discribtion:
  //			修改销售计划本身
  //ReturnValue:CM_OK---------successful
  //			  CM_ERROR-----System ERROR
  //==============================================================================
  public int UpdateSelf(CMData data){
  	if(this.ST_PlanID == null) return CM_IDEMPTY;
    if(this.ST_PlanID.trim() == "") return CM_IDEMPTY;
    String ST_Sql= "UPDATE SALE_PLAN SET ";
    ST_Sql=ST_Sql+ "PERS_USERNAME=        "+CM_setSQLString(this.ST_PersName);
    ST_Sql=ST_Sql+ ",SALE_PLAN_START_DATE="+CM_setSQLStringDate(this.BeginTime);
    ST_Sql=ST_Sql+ ",SALE_PLAN_END_DATE=  "+CM_setSQLStringDate(this.EndTime);
    ST_Sql=ST_Sql+ ",SALE_PLAN_UNITPRICE= "+CM_setSQLString(this.F_PlanPrice);
    ST_Sql=ST_Sql+ ",SALE_PLAN_HIGH_PRICE="+CM_setSQLString(this.F_HighPrice);
    ST_Sql=ST_Sql+ ",SALE_PLAN_LOW_PRICE= "+CM_setSQLString(this.F_LowPrice);
    ST_Sql=ST_Sql+ ",SALE_PLAN_ACCOUNT_PRICE="+CM_setSQLString(this.F_Account_Price);
    ST_Sql=ST_Sql+ ",SALE_PLAN_DISCOUNT_MONEY= "+CM_setSQLString(this.F_Discount_Money);
    ST_Sql=ST_Sql+ ",SALE_PLAN_DISCOUNT_RATE= "+CM_setSQLString(this.F_Discount_Rate);
    ST_Sql=ST_Sql+ ",SALE_PLAN_HIGH_DISCOUNT= "+CM_setSQLString(this.F_High_Discount);
    ST_Sql=ST_Sql+ ",SALE_PLAN_ALLPOSITION= "+CM_setSQLString(this.I_AllPosition);
    ST_Sql=ST_Sql+ ",SALE_PLAN_ISBATCH= "  +CM_setSQLString(this.I_IsBatch);
    ST_Sql=ST_Sql+ ",SALE_PLAN_ALLMODEL= " +CM_setSQLString(this.I_AllModel);
    ST_Sql=ST_Sql+ ",SALE_PLAN_ALLACTOR= " +CM_setSQLString(this.I_AllActor);
    ST_Sql=ST_Sql+ ",SALE_PLAN_DESC= "     +CM_setSQLString(this.ST_PlanName);
    ST_Sql=ST_Sql+ ",IF_DELETE= "+CM_setSQLString(this.I_IsDelete);
    ST_Sql=ST_Sql+ " WHERE SALE_PLAN_SN=  '"+this.ST_PlanID+"'";
    CM_Log("Michael*S"+ST_Sql);
	  if (data.DBExecute(ST_Sql) != CM_OK)    return CM_ERROR;
		return CM_OK;
  }
  //=============================================================================
  //Name:SalesPlan.Update(CMData data)
  //Author:	wan zhong
  //Date:		2001-03-016
  //Discribtion:
  //			修改销售计划的所有信息
  //ReturnValue:CM_OK---------successful
  //			  CM_ERROR-----System ERROR
  //==============================================================================
  public int UpdateAll(CMData data){
  	//First Update Self
  	int i_result ;
  	i_result = this.UpdateSelf(data);
  	if(i_result != CM_OK) return i_result;
    if(this.I_AllPosition.intValue()!=1)	{
		  i_result = this.UpdateStore(data);
  	  if(i_result != CM_OK) return i_result;
  	}
    if(this.I_AllModel.intValue()!=1){
  	  i_result = this.UpdateGoods(data);
  	  if(i_result != CM_OK) return i_result;
  	}
    if(this.I_AllActor.intValue()!=1){
  	  i_result = this.UpdateRole(data);
  	  if(i_result != CM_OK) return i_result;
    }
   	return CM_OK;
  }
  //=============================================================================
  //Name:SalesPlan.UpdateRole(CMData data)
  //Author:	wan zhong
  //Date:		2001-03-016
  //Discribtion:
  //			修改角色所有信息
  //ReturnValue:CM_OK---------successful
  //			  CM_ERROR-----System ERROR
  //==============================================================================
  protected int UpdateRole(CMData data){
  	//DELETE ALL
  	String ST_Sql = "DELETE FROM SALEPLAN_ROLE WHERE SALE_PLAN_SN=";
  	if(this.ST_PlanID == null || this.ST_PlanID.trim() == "")
  		return CM_IDEMPTY;
  	ST_Sql = ST_Sql + "'" + this.ST_PlanID + "'";
  	CM_Log("Michael*S"+ST_Sql);
  	if (data.DBExecute(ST_Sql) != CM_OK)    return CM_DBERROR;

		//INSERT ALL
  	Role_Rights rr_Rights;
  	for(int i=0;i<this.VRoleRightsDetail.size();i++){
  		rr_Rights = new Role_Rights();
	    rr_Rights=(Role_Rights)this.VRoleRightsDetail.elementAt(i);
		  ST_Sql = " INSERT INTO SALEPLAN_ROLE (SALE_PLAN_SN,ROLE_ID) VALUES("
		          + CM_setSQLString(rr_Rights.getSale_Plan_Sn())
	            +","+ CM_setSQLString(rr_Rights.getRole_ID())
	            +" )";
	    CM_Log("Michael*S"+ST_Sql);
	    if (data.DBExecute(ST_Sql) != CM_OK)    return CM_ERROR;
    }
    return CM_OK;
  }
  //=============================================================================
  //Name:SalesPlan.UpdateGoods(CMData data)
  //Author:	wan zhong
  //Date:		2001-03-016
  //Discribtion:
  //			修改品类所有信息
  //ReturnValue:CM_OK---------successful
  //			  CM_ERROR-----System ERROR
  //==============================================================================
  protected int UpdateGoods(CMData data){
  	//DELETE ALL
  	String ST_Sql = "DELETE FROM SALE_PLAN_GOODS WHERE SALE_PLAN_SN=";
  	if(this.ST_PlanID == null || this.ST_PlanID.trim() == "")
  		return CM_IDEMPTY;
  	ST_Sql = ST_Sql + "'" + this.ST_PlanID + "'";
  	CM_Log("Michael*S"+ST_Sql);
  	if (data.DBExecute(ST_Sql) != CM_OK)    return CM_DBERROR;
    //INSERT ALL
  	Sale_Plan_Goods spg_Goods ;
  	for(int i=0;i<this.VSalePlanGoodsDetail.size();i++){
   		spg_Goods = new Sale_Plan_Goods();
	    spg_Goods = (Sale_Plan_Goods)VSalePlanGoodsDetail.elementAt(i);
	    ST_Sql = " INSERT INTO SALE_PLAN_GOODS " +
		    	" (SALE_PLAN_SN,SALEPLAN_GOODS_SN,CODE_ONE,CODE_TWO,CODE_THREE,"+
		    	"CODE_FOUR,CODE_FIVE,CODE_SIX,CODE_SEVEN,MODEL_CODE," +
		    	"CODE_UNIT_PRICE)VALUES ("
               + CM_setSQLString(spg_Goods.getSale_Plan_Sn())
	             +","+ new Integer(i + 1).toString()
	             +","+ CM_setSQLString(spg_Goods.getCode_One())
	             +","+ CM_setSQLString(spg_Goods.getCode_Two())
	             +","+ CM_setSQLString(spg_Goods.getCode_Three())
	             +","+ CM_setSQLString(spg_Goods.getCode_Four())
	             +","+ CM_setSQLString(spg_Goods.getCode_Five())
	             +","+ CM_setSQLString(spg_Goods.getCode_Six())
	             +","+ CM_setSQLString(spg_Goods.getCode_Seven())
	             +","+ CM_setSQLString(spg_Goods.getModelCode())
	             +","+ CM_setSQLString(spg_Goods.getCode_Unit_Price())
	             +" )";
	    CM_Log("Michael*S"+ST_Sql);
	    if (data.DBExecute(ST_Sql) != CM_OK)    return CM_ERROR;
    }
    return CM_OK;
  }
  //=============================================================================
  //Name:SalesPlan.UpdateStore(CMData data)
  //Author:	wan zhong
  //Date:		2001-03-016
  //Discribtion:
  //			修改品类所有信息
  //ReturnValue:CM_OK---------successful
  //			  CM_ERROR-----System ERROR
  //==============================================================================
  protected int UpdateStore(CMData data){
  	//DELETE ALL
    String ST_Sql = "DELETE FROM SALEPLAN_STORE WHERE SALE_PLAN_SN=";
    if(this.ST_PlanID == null || this.ST_PlanID.trim() == "")
   	  return CM_IDEMPTY;
    ST_Sql = ST_Sql + "'" + this.ST_PlanID + "'";
    CM_Log("Michael*S"+ST_Sql);
    if (data.DBExecute(ST_Sql) != CM_OK)    return CM_DBERROR;
    //INSERT ALL
    SalePlan_Store   ss_Store;
	  for(int i=0;i<this.VSalePlanStoreDetail.size();i++){
	  	ss_Store=new SalePlan_Store();
		  ss_Store=(SalePlan_Store)this.VSalePlanStoreDetail.elementAt(i);
		          ST_Sql = " INSERT INTO SALEPLAN_STORE (SALE_PLAN_SN,STOR_ID) "+
		           "VALUES(" + CM_setSQLString(ss_Store.getSale_Plan_Sn())
	                  +","+ CM_setSQLString(ss_Store.getStore_ID())
	                  +" )";
	    CM_Log("Michael*S"+ST_Sql);
	    if (data.DBExecute(ST_Sql) != CM_OK)    return CM_ERROR;
    }
    return CM_OK;
  }
  //=============================================================================
  //Name:SalesPlan.RoleFitThisPlan(Actor data)
  //Author:	wan zhong
  //Date:		2001-03-016
  //Discribtion:
  //			角色是否可用此销售计划
  //ReturnValue:CM_OK---------successful
  //			  CM_ERROR-----System ERROR
  //==============================================================================
  public boolean RoleFitThisPlan(String ST_RoleID){
  	CM_Log("All Actor:" + this.I_AllActor);
  	if(this.I_AllActor.intValue() == CM_FITALL) return true;
  	Role_Rights rr_Rights;
  	for(int i=0;i<this.VRoleRightsDetail.size();i++){
  		rr_Rights = new Role_Rights();
	    rr_Rights=(Role_Rights)this.VRoleRightsDetail.elementAt(i);
		  if(rr_Rights.getRole_ID().equals(ST_RoleID)) return true;
		}
		return false;
  }
  //=============================================================================
  //Name:SalesPlan.StoreFitThisPlan(String ST_StoreID)
  //Author:	wan zhong
  //Date:		2001-03-016
  //Discribtion:
  //			地点是否可用此销售计划
  //ReturnValue:CM_OK---------successful
  //			  CM_ERROR-----System ERROR
  //==============================================================================
  public boolean StoreFitThisPlan(String ST_StoreID){
  	if(this.I_AllActor.intValue() == CM_FITALL) return true;
    SalePlan_Store   ss_Store=new SalePlan_Store();
	  for(int i=0;i<this.VSalePlanStoreDetail.size();i++){
		  ss_Store=(SalePlan_Store)this.VSalePlanStoreDetail.elementAt(i);
		  if(ss_Store.getStore_ID().equals(ST_StoreID)) return true;
		}
		return false;
  }
  //=============================================================================
  //Name:SalesPlan.ModelThisPlan(String ST_StoreID)
  //Author:	wan zhong
  //Date:		2001-03-016
  //Discribtion:
  //			品类是否可用此销售计划
  //ReturnValue:CM_OK---------successful
  //			  CM_ERROR-----System ERROR
  //==============================================================================
  public boolean ModelFitThisPlan(String ST_ModelID){
  //	CM_Log(this.I_AllModel.toString());

  	Sale_Plan_Goods   ss_Goods=new Sale_Plan_Goods();
  	CM_Log("ModelFit============0");

  	switch(this.I_IsBatch.intValue())
  	{
  	//如果非打包
 	  case CM_UNBATCH:
 	  CM_Log("ModelFit============0.1");
 	   	if(this.I_AllModel.intValue() == CM_FITALL) return true;
	    for(int i=0;i<this.VSalePlanGoodsDetail.size();i++){

		    ss_Goods=(Sale_Plan_Goods)this.VSalePlanGoodsDetail.elementAt(i);

		    ST_ModelID.trim();
		    CM_Log("ModelFit============0.2 "+ss_Goods.ModelCode);
		    if(ss_Goods.ModelCode.equals(ST_ModelID)){
		    	CM_Log("ModelFit============0.3"+ST_ModelID);
		    	CM_Log("ModelFit============0.4");
		    	return true;
		    }

		  }
		return false;
	  //如果打包
	  case CM_BATCH:

	  	for(int i=0;i<this.VSalePlanGoodsDetail.size();i++){
		    ss_Goods=(Sale_Plan_Goods)this.VSalePlanGoodsDetail.elementAt(i);
		    //Map fit
		//    CM_Log("====SalePlan.ModelFit==1");
		   if(fitModelMap(ST_ModelID,ss_Goods))
		    	return true;

		    //ModelCode Fit
		   if(ss_Goods.getSale_Plan_Goods_Sn().equals(ST_ModelID))
		    	return true;
		  }
		  return false;
	  }
	  return false;
	}
//=============================================================================
//Name:SalesPlan.fitModelMap(String ST_Model,Sale_Plan_Goods model_map )
//Author:	wan zhong
//Date:		2001-03-016
//Discribtion:
//			一个编号是否能用于一个Model_map(Sale_Plan_Goods)
//ReturnValue:true---------successful
//			  false-----System ERROR
//==============================================================================
  public boolean fitModelMap(String ST_Model,Sale_Plan_Goods model_map)
  {

  	final int CM_MODEL_LENGTH = 15;//品类码应该等于15位
  	CM_Log("++++++++++++++SalePlan.FitMap Begin+++++++++++++++++0");
  	if(ST_Model == null || ST_Model.trim() == ""
  		|| ST_Model.trim().length() != CM_MODEL_LENGTH)
  			return false;
  	String ST_Temp;
  	//Check every 码段
  		//one
 // 	CM_Log("====SalePlan.FitMap==1");
  	CM_Log("ST_Model:" + ST_Model);
  	CM_Log("ModelMap1:" + model_map.Code_One);

  	if(model_map.Code_One != null && model_map.Code_One.trim() != "")
  	{
  		CM_Log("====SalePlan.FitMap==1.1===");
  		ST_Temp = ST_Model.substring(0,3);
  		CM_Log("ST_temp:" + ST_Temp + "  Code_One:" + model_map.Code_One);
  		if(!ST_Temp.equals(model_map.Code_One.trim())) return false;
  	}
  	//two
  	CM_Log("ModelMap2:" + model_map.Code_Two);
  	CM_Log("====SalePlan.FitMap==2");
  	if(model_map.Code_Two != null && model_map.Code_Two.trim() != "")
  	{
  		ST_Temp = ST_Model.substring(3,6);
  	  if(!ST_Temp.equals(model_map.Code_Two.trim())) return false;
  	}
  	//three
  	CM_Log("====SalePlan.FitMap==3");
  	if(model_map.Code_Three != null && model_map.Code_Three.trim() != "")
  	{
  		ST_Temp = ST_Model.substring(6,9);
  		if(!ST_Temp.equals(model_map.Code_Three.trim())) return false;
  	}
  	//four
  	CM_Log("====SalePlan.FitMap==4");
	  if(model_map.Code_Four != null && model_map.Code_Four.trim() != "")
  	{
  		CM_Log("model_map.Code_Four:"+model_map.Code_Four+"end");
  		CM_Log("model_map.Code_Four.trim():"+model_map.Code_Four.trim()+"end");
  		ST_Temp = ST_Model.substring(9,12);
  		if(!ST_Temp.equals(model_map.Code_Four.trim())) return false;
  	}
  	//five
  	CM_Log("====SalePlan.FitMap==5");
  	if(model_map.Code_Five != null && model_map.Code_Five.trim() != "")
  	{
  		ST_Temp = ST_Model.substring(12,15);
  		if(!ST_Temp.equals(model_map.Code_Five.trim())) return false;
  	}
  	//six
  	if(model_map.Code_Six != null && model_map.Code_Six.trim() != "")
  	{
  		ST_Temp = ST_Model.substring(15,18);
  		if(!ST_Temp.equals(model_map.Code_Six.trim())) return false;
  	}
  	//seven
  	if(model_map.Code_Seven != null && model_map.Code_Seven.trim() != "")
  	{
  		ST_Temp = ST_Model.substring(18,21);
  		if(!ST_Temp.equals(model_map.Code_Seven.trim())) return false;
  	}
  	CM_Log("True============");
  	return true;
  }
//=============================================================================
//Name:SalesPlan.fitThisPlan(CMData ,CommSet )
//Author:	wan zhong
//Date:		2001-03-016
//Discribtion:		如果是非打包返回商品的件数
//			打包商品是否可用此打包销售计划
//ReturnValue:0------------Not Fit this Plan
//			  <0-----------System ERROR
//				CM_EMPOTYCOMMSET---Empty CommSet;
//			>0-------------打包计划的个数
//==============================================================================
  public int fitThisPlan(CommSet comm)
  {

	int NOT_FIT = 0;
	Hashtable Models = new Hashtable();

	Models = comm.getAllModel();
	CM_Log("1=============saleplan=====================");
	//IF Empty
	if(Models.size()<1) return CM_EMPOTYCOMMSET;

	CM_Log("1.1=============saleplan=====================");
	String ST_ModelCode;
	Enumeration enum = Models.keys();

	int i_result = 0;
	int i_Count = 0;
	CM_Log(this.I_IsBatch.toString());
	switch(this.I_IsBatch.intValue())
	{
		//如果是非打包计划
		case CM_UNBATCH:
		CM_Log("2=============saleplan=====================");
			for ( ; enum.hasMoreElements() ;) {
        		ST_ModelCode = (String)enum.nextElement();
        		CM_Log("ModelCodeIn:" + ST_ModelCode);
        		if(!this.ModelFitThisPlan(ST_ModelCode))
        			return NOT_FIT;
        		i_Count += ((Integer)Models.get(ST_ModelCode)).intValue();
        	}
        	//如果全部通过
        	return i_Count;
    case CM_BATCH:
       	CM_Log("3=============saleplan=====================");
        	//如果是打包计划
        	//先判断每种商品的数量相等
        	for ( int i = 0 ; enum.hasMoreElements() ;)
        	{
        		ST_ModelCode = (String)enum.nextElement();
        		CM_Log("ModelCodeIn:" + ST_ModelCode);

        		if(i == 0)
        		{
        			//First Value Must input to i_Count
        			i_Count = ((Integer)Models.get(ST_ModelCode)).intValue();
        			CM_Log("i_Count:::::::::" + i_Count);
        			i++;//当i不等于0时不再进入本模块
        		}
        		else
        		{
        			if(i_Count != ((Integer)Models.get(ST_ModelCode)).intValue())
        				return NOT_FIT;
        		}
        	}
        	CM_Log("4=============saleplan=====================");
        	//商品种类的数量与打包计划的商品数量是否相等

        	if(Models.size() != this.VSalePlanGoodsDetail.size())
	        		return NOT_FIT;

        	//每个品类是否适合于本计划（调用ModelFitThisPlan）
        	enum = Models.keys();
        	for (; enum.hasMoreElements() ;)
        	{
        		CM_Log("5=============saleplan.fit=====================");

        		ST_ModelCode = (String)enum.nextElement();
        		CM_Log("ModelCodeIn:" + ST_ModelCode);
        		if(!this.ModelFitThisPlan(ST_ModelCode)) return NOT_FIT;
        	}
        	return  i_Count;
    }
    return NOT_FIT;
	}
	//=============================================================================
//Name:SalesPlan.fitThisPlan(CMData ,CommSet )
//Author:	wan zhong
//Date:		2001-03-016
//Discribtion:		如果是非打包返回商品的件数
//			打包商品是否可用此打包销售计划
//ReturnValue:0------------Not Fit this Plan
//			  <0-----------System ERROR
//			>0-------------打包计划的个数
//==============================================================================
 /* public int getThisPlanPrice(CommSet comm){
  	CS_CommSet = new CommSet();
  	int i_Num=0;
  	float f_sumPrice=0;
  	if(IsBatch() == CM_NO){
			for(int i=0; i<comm.VCommOne.size();i++){
				CommOne CO_One = new CommOne();
				CO_One =(CommOne)comm.VCommOne.elementAt(i);
				if(CO_One.F_Data == null){
					CO_One.F_Data = F_PlanPrice;
				}else{
					if(checkPrice(CO_One.F_Data) == CM_ERROR){
						return CM_ERROR;
					}
				}
				CS_CommSet.addCommOne(CO_One);
			}

			for(int i=0; i<comm.VCommTwo.size();i++){
				CommTwo CO_Two = new CommTwo();
				CO_Two =(CommTwo)comm.VCommTwo.elementAt(i);
				if(CO_Two.F_Data == null){
					CO_Two.F_Data = F_PlanPrice;
				}else{
					if(checkPrice(CO_Two.F_Data) == CM_ERROR){
						return CM_ERROR;
					}
				}
				CS_CommSet.addCommOne(CO_Two);
			}

			for(int i=0; i<comm.VCommThr.size();i++){
				CommThr CO_Thr = new CommThr();
				CO_Thr =(CommThr)comm.VCommThr.elementAt(i);
				if(CO_Thr.F_Data == null){
					CO_Thr.F_Data = F_PlanPrice;
				}else{
					if(checkPrice(CO_Thr.F_Data ) == CM_ERROR){
						return CM_ERROR;
					}
				}
				CS_CommSet.addCommOne(CO_Thr);
			}

			for(int i=0; i<comm.VCommService.size();i++){
				CommService CO_Service = new CommService();
				CO_Service =(CommService)comm.VCommService.elementAt(i);
				if(CO_Service.F_Data == null){
					CO_Service.F_Data = F_PlanPrice;
				}else{
					if(checkPrice(CO_Service.F_Data) == CM_ERROR){
						return CM_ERROR;
					}
				}
				CS_CommSet.addCommOne(CO_Service);
			}
		}else{
			for(int i=0; i<comm.VCommOne.size();i++){
				CommOne CO_One = new CommOne();
				CO_One =(CommOne)comm.VCommOne.elementAt(i);
				if(CO_One.F_Data != null){
					f_sumPrice=CO_One.F_Data.floatValue();
				}
				CS_CommSet.addCommOne(CO_One);
			}

			for(int i=0; i<comm.VCommTwo.size();i++){
				CommTwo CO_Two = new CommTwo();
				CO_Two =(CommTwo)comm.VCommTwo.elementAt(i);
				if(CO_Two.F_Data != null){
					f_sumPrice+=CO_Two.F_Data.floatValue();
				}
				CS_CommSet.addCommOne(CO_Two);
			}

			for(int i=0; i<comm.VCommThr.size();i++){
				CommThr CO_Thr = new CommThr();
				CO_Thr =(CommThr)comm.VCommThr.elementAt(i);
				if(CO_Thr.F_Data != null){
					f_sumPrice+=CO_Thr.F_Data.floatValue();
				}
				CS_CommSet.addCommOne(CO_Thr);
			}

			for(int i=0; i<comm.VCommService.size();i++){
				CommService CO_Service = new CommService();
				CO_Service =(CommService)comm.VCommService.elementAt(i);
				if(CO_Service.F_Data != null){
					f_sumPrice+=CO_Service.F_Data.floatValue();
				}
				CS_CommSet.addCommOne(CO_Service);
			}

			i_Num=fitThisPlan(comm);
			if(i_Num< CM_OK){
				return CM_ERROR;
			}else{
				if (checkPrice(new Float (f_sumPrice/i_Num)) == CM_ERROR){
					return CM_ERROR;
				}
			}
		}
		return CM_OK;
	}
	*/
	//=============================================================================
//Name:SalesPlan.fitthisPrice(CMData data,String ST_SalesPlan,String ST_RolesId,Float F_Amount )
//Author:	Larry.Qin
//Date:		2001-04-09
//Discribtion:
//			一个编号是否能用于一个Model_map(Sale_Plan_Goods)
//ReturnValue:CM_YES---------successful
//			  CM_NO-----System ERROR
//==============================================================================
	public int fitThisPrice(CMData data,String ST_SalesPlan,Float F_Amount){
		return CM_YES;
	}

	public int checkPrice(Float F_Amount){
		if(F_Amount.floatValue()<=F_HighPrice.floatValue() && F_Amount.floatValue()>=F_LowPrice.floatValue()){
			return CM_OK;
		}else{
			return CM_ERROR;
		}
	}
//


	public CommSet getThisPlanPrice(CMData data,CommSet comm){
		int i_Price=0;
  	CommSet CS_CommSet = new CommSet();
  	if(IsBatch() == CM_NO){
	  	for(int i=0; i<comm.VCommOne.size();i++){
	  		CommOne CO_One = new CommOne();
	  		CO_One = (CommOne)comm.VCommOne.elementAt(i);
	  		i_Price=getPrice(data,CO_One.F_Data,CO_One.getModelCode(),CO_One.ST_Data);
	  		if(i_Price< CM_OK){
	  			return null;
	  		}else{
	  			CO_One.F_Data = new Float(i_Price);
	  			CM_Log("CO_One.F_Data= "+CO_One.F_Data);
	  			CS_CommSet.addCommOne(CO_One);
	  		}


	  	}
	  	for(int i=0;i<comm.VCommTwo.size();i++){
	  		CommTwo CO_Two = new CommTwo();
	  		CO_Two = (CommTwo)comm.VCommTwo.elementAt(i);
	  		i_Price=getPrice(data,CO_Two.F_Data,CO_Two.getModelCode(),CO_Two.ST_Data);
	  		if(i_Price < CM_OK){
	  			return null;
	  		}else{
	  			CO_Two.F_Data = new Float(i_Price);
	  			CM_Log("CO_Two.F_Data= "+CO_Two.F_Data);
	  			CS_CommSet.addCommTwo(CO_Two);
	  		}

	  	}
	  	for(int i=0;i<comm.VCommThr.size();i++){
	  		CommThr CO_Thr = new CommThr();
	  		CO_Thr = (CommThr)comm.VCommThr.elementAt(i);
	  		i_Price=getPrice(data,CO_Thr.F_Data,CO_Thr.getModelCode(),CO_Thr.ST_Data);
	  		if(i_Price < CM_OK){
	  			return null;
	  		}else{
	  			CO_Thr.F_Data = new Float(i_Price);
	  			CM_Log("CO_Thr.F_Data= "+CO_Thr.F_Data);
	  			CS_CommSet.addCommThr(CO_Thr);
	  		}

	  	}
	  	for(int i=0; i<comm.VCommService.size();i++){
	  		CommService CO_Service = new CommService();
	  		CO_Service = (CommService)comm.VCommService.elementAt(i);
	  		i_Price=getPrice(data,CO_Service.F_Data,CO_Service.getModelCode(),CO_Service.ST_Data);
	  		if(i_Price < CM_OK){
	  			return null;
	  		}else{
	  			CO_Service.F_Data = new Float(i_Price);
	  			CM_Log("CO_Service.F_Data= "+CO_Service.F_Data);
	  			CS_CommSet.addCommService(CO_Service);
	  		}

	  	}
	  }else{}
  	return CS_CommSet;

  }


  //对打包商品进行价格判断
  public int getPrice(CMData data,Float F_Price,String ST_ModelCode,String ST_PlanId){
		return CM_OK;
	}
	//对打包销售计划的价格判断和取值；
	public CommSet getPrice(CMData data, Float F_SumPrice,CommSet CS_Input,String ST_StoreId){
		CommSet CS_CommSet = new CommSet();
		CS_CommSet = CS_Input;
		CM_Log("<<<<<<<<<<<<<<<<<<<<<<int to SalePlan.getPrice>>>>>>>>>>>>>>>>>>>>>>");
		CM_Log("The Float is:"+F_SumPrice);
		CM_Log("The Float is:"+ST_StoreId);
		//CS_CommSet = CS_Input;
		float f_UnitPrice = 0;
		int i_Num=0;
		//如果前台没有输入计划价格，则取销售计划的计划价格
		//设置为定植
		//有问题----------------------------------------------》
		i_Num =fitThisPlan(CS_Input);
		//----------------------------------------------------》
		CM_Log("the Pack Number is:"+i_Num);
		if(F_SumPrice == null){
			CS_CommSet.F_Data = F_PlanPrice;
			CS_CommSet.I_Qty = new Integer(i_Num);
		}else{
			CS_CommSet.F_Data = new Float(F_SumPrice.floatValue()/i_Num);
			CS_CommSet.I_Qty = new Integer(i_Num);
		}
		f_UnitPrice = calBasicPrice(CS_CommSet.F_Data.floatValue());
		CM_Log("The Plan UnitPrice is:////////////////"+f_UnitPrice);
		if (f_UnitPrice<CM_YES){
			CM_Log("f_UnitPrice is below zero!");
			return null;
		}else{
			CM_Log("Batch is Process OK!");
		 	CS_CommSet.F_Data = new Float(f_UnitPrice);
			return CS_CommSet;
		}

	}
	//对同类销售计划的非打包商品进行价格判断
	public CommSet getPrice(CMData data, CommSet CS_Input,String ST_StoreId){
		CM_Log("begin for loop");
		CommOne CO_One;
		CommTwo CO_Two;
		CommThr CO_Thr;
		CommService CO_Service;
		ResultSet resSet;
		String ST_Sql="";
		Float  F_Price=null;
		float f_UnitPrice = 0 ;
		CommSet CS_CommSet = new CommSet();
		System.out.println(CS_CommSet);
		CM_Log("before for loop");
		for(int i=0;i<CS_Input.VCommOne.size();i++){
			CM_Log("CommOne size is:"+CS_Input.VCommOne.size());
			CO_One = new CommOne();
			CO_One = (CommOne)CS_Input.VCommOne.elementAt(i);
			CM_Log("The F_Data of CommOne is:"+CO_One.F_Data);
			CO_One.V_Data.addElement(CS_CommSet.getFirstCostPrice(data,CO_One.getBarCode()));
			f_UnitPrice=getPrice(data,CO_One.getModelCode(),ST_StoreId,CO_One.F_Data);
			if (f_UnitPrice < CM_YES){
				CM_Log("f_UnitPrice is below zero!");
				return null;
			}else{
				CO_One.F_Data=new Float(f_UnitPrice);
				CS_CommSet.VCommOne.addElement(CO_One);
			}

		}
		//对二类商品进行判断
		for(int i=0;i<CS_Input.VCommTwo.size();i++){

			CM_Log("!!!4444444444!!!!! " +CS_Input.VCommTwo.size());

			CO_Two = new CommTwo();
			CO_Two = (CommTwo)CS_Input.VCommTwo.elementAt(i);
			CO_Two.V_Data.addElement(CS_CommSet.getTwoCostPrice(data,CO_Two.getBatchID()));
			CM_Log("The Comm Two F_Data is: "+CO_Two.F_Data+"<>"+CO_Two.getModelCode()+"<>"+ST_StoreId);
			f_UnitPrice=getPrice(data,CO_Two.getModelCode(),ST_StoreId,CO_Two.F_Data);

			if (f_UnitPrice < CM_YES){
				CM_Log("f_UnitPrice is below zero!");
				return null;
			}else{
				CO_Two.F_Data=new Float(f_UnitPrice);

				//CS_CommSet.VCommTwo = new Vector();

				CS_CommSet.VCommTwo.addElement(CO_Two);

				CM_Log("!!!4444444444!!!!! " +CS_Input.VCommTwo.size());
			}

		}
		//对三类商品进行判断
		for(int i=0;i<CS_Input.VCommThr.size();i++){
			CM_Log("CommThr size is:"+CS_Input.VCommThr.size());
			CO_Thr = new CommThr();
			CO_Thr = (CommThr)CS_Input.VCommThr.elementAt(i);
			CO_Thr.V_Data.addElement(CS_CommSet.getThrCostPrice(data,CO_Thr.getModelCode()));
			f_UnitPrice=getPrice(data,CO_Thr.getModelCode(),ST_StoreId,CO_Thr.F_Data);
			if (f_UnitPrice < CM_YES){
				CM_Log("f_UnitPrice is below zero!");
				return null;
			}else{
				CO_Thr.F_Data=new Float(f_UnitPrice);
				CS_CommSet.VCommThr.addElement(CO_Thr);
			}
		}
		//对四类商品进行判断
		for(int i=0;i<CS_Input.VCommService.size();i++){
			CM_Log("CommService size is:"+CS_Input.VCommService.size());
			CO_Service = new CommService();
			CO_Service = (CommService)CS_Input.VCommService.elementAt(i);
			CO_Service.V_Data.addElement(CS_CommSet.getServiceCostPrice(data,CO_Service.getModelCode()));
			f_UnitPrice=getPrice(data,CO_Service.getModelCode(),ST_StoreId,CO_Service.F_Data);
			if (f_UnitPrice < CM_YES){
				CM_Log("f_UnitPrice is below zero!");
				return null;
			}else{
				CO_Service.F_Data=new Float(f_UnitPrice);
				CS_CommSet.VCommService.addElement(CO_Service);
			}
		}
		return CS_CommSet;
	}


		/**
    Name             : getPrice<br>
    Function         : Query a Price and check Price is Validate;<br>
    								 : 根据品类编码查询价格和检测检测价格时候合法
    Parameter        : float;<br>
    Return           : float;<br>
    Author           : Larry.Qin<br>
    Last Update Date : 20001-4-24 16:00<br>
    **/
	//从数据库中取得价格
	public float getPrice (CMData data,String ST_ModelCode ,String ST_StoreId,Float F_Price)
	{
		float f_result=0;
		String ST_Sql;
		ResultSet resSet;
	//Step 1 :If Float == 0 || ==null 取默认价格
	//如果前台输入的实际价格为空的情况，则取商品的默认价格
		if(F_Price == null ){//&& F_Price.floatValue() == 0
			//Step1.1 看是否为普通计划,如果是普通销售计划的则在BASIC_PRICE表中去基本价格。
			if(this.ST_PlanID.equals("0"))
			{
				//if it is
				//ST_Sql="SELECT  BASIC_UNITPRICE FROM BASIC_PRICE WHERE MODEL_"
				return this.getBasicPrice(data,ST_ModelCode,ST_StoreId);

			}
			else
			{
				//if not comm plan

				//1.1.1表中该modelcode的价格是否存在
				ST_Sql = "SELECT CODE_UNIT_PRICE FROM SALE_PLAN_GOODS WHERE MODEL_CODE="+CM_setSQLString(ST_ModelCode)+" AND SALE_PLAN_SN="+CM_setSQLString(this.ST_PlanID);
				CM_Log(ST_Sql);
				//Get Data from Database
				resSet = data.DBSelect(ST_Sql);
				CM_Log("The resSet is:"+resSet);
				if (resSet == null ){
					return CM_ERROR;
				}

				try{
					if(resSet.next()){
						//存在
						f_result =resSet.getFloat("CODE_UNIT_PRICE");
						
						
						//if(f_result !=0 ){
						if(!resSet.wasNull()){//Chan Huaquan update at 2002.04.30

						//存在且不为空
								return f_result;
						}
						else

							//为空
							return this.calBasicPrice(this.getBasicPrice(data,ST_ModelCode,ST_StoreId));
							//if(f_result <0 ) return f_result;

					}



				else
						//不存在
					return this.calBasicPrice(this.getBasicPrice(data,ST_ModelCode,ST_StoreId));
				}catch(SQLException e){
					return CM_ERROR;
				}
			}


	//IF NOT Null 看输入价格是否合理

		}//
		else
		{
			// 陈华权增加。2002/04/26
			//检查输入的价格是否与销售计划中的价格一样。
			Float salePlanCodeUnitPrice = this.getSalePlanCodeUnitPrice(data,ST_ModelCode);
			if(salePlanCodeUnitPrice!=null){
				if(F_Price.floatValue()!=salePlanCodeUnitPrice.floatValue()){
					CM_Log("The Compare Price are:"+F_Price + "||" + salePlanCodeUnitPrice);
					return -1;
				}
			}
			
			if(!this.checkThisModelPrice(F_Price,
					this.getBasicPrice(data,ST_ModelCode,ST_StoreId)))
					{CM_Log("The checkThisModelPrice F_Price is:"+F_Price);
				return -1;
			}
			else
				return F_Price.floatValue();
		}



		//return -1;dd
	}
	/*
		陈华权增加。2002/04/26
		用来取得商品在销售计划中定义的价格。
	*/
	private Float getSalePlanCodeUnitPrice(CMData data,String ST_ModelCode ) {
		
		String ST_Sql = "SELECT CODE_UNIT_PRICE FROM SALE_PLAN_GOODS WHERE MODEL_CODE = ";
		ST_Sql += CM_setSQLString(ST_ModelCode) +" AND SALE_PLAN_SN = " ;
		ST_Sql += CM_setSQLString(this.ST_PlanID);
		CM_Log(ST_Sql);
		//Get Data from Database
		ResultSet resSet = data.DBSelect(ST_Sql);
		CM_Log("The resSet is:"+resSet);
		if (resSet == null ){
			return null;
		}

		try{
			if(resSet.next()){
				//存在
				float f_result =resSet.getFloat("CODE_UNIT_PRICE");
				if(resSet.wasNull()){
					return null;
				}else {
				//if(f_result !=0 ){
					return new Float(f_result);
				//}
				}
			}
			
		}catch(SQLException e){
			e.printStackTrace();
		}
		return null;
	}


	public float calBasicPrice(float f_Input){
		Price P_CheckPrice = new Price();
		P_CheckPrice.f_MaxPrice=(F_HighPrice != null)?F_HighPrice.floatValue():0;
		P_CheckPrice.f_MinPrice=(F_LowPrice !=null )?F_LowPrice.floatValue():0;
		P_CheckPrice.f_MinRebat=(F_High_Discount !=null)?F_High_Discount.floatValue():0;
		P_CheckPrice.f_Discount=(F_Discount_Money != null)?F_Discount_Money.floatValue():0;
		P_CheckPrice.f_MaxDiscount=(F_MaxDiscount !=null)?F_MaxDiscount.floatValue():0;
		P_CheckPrice.f_Rebat=(F_Discount_Rate !=null)?F_Discount_Rate.floatValue():0;
		P_CheckPrice.f_MinDiscount=(F_MinDiscount !=null)?F_MinDiscount.floatValue():0;
		P_CheckPrice.f_BasePrice=f_Input;
		return P_CheckPrice.calResult(f_Input);

	}


	public float getBasicPrice(CMData data,String ST_ModelCode,String ST_StoreId){
		CM_Log("Into getBasicPrice");
		String ST_Sql="";
		ResultSet resSet;
		ST_Sql="SELECT  BASIC_UNITPRICE FROM BASIC_PRICE WHERE MODEL_CODE = "+CM_setSQLString(ST_ModelCode)+" AND STOR_ID="+CM_setSQLString(ST_StoreId);
		CM_Log(ST_Sql);
		resSet = data.DBSelect(ST_Sql);
		try{
		//如果价格存在，则返回商品的基本价格，如果失败则返回CM_ERROR;
			if(resSet.next()){
				return resSet.getFloat("BASIC_UNITPRICE");
			}else{
				//return CM_ERROR;
				ST_Sql="SELECT  BASIC_UNITPRICE FROM BASIC_PRICE WHERE MODEL_CODE = "+CM_setSQLString(ST_ModelCode)+" AND STOR_ID='0'";
				resSet = data.DBSelect(ST_Sql);
				if(resSet.next()){
					return resSet.getFloat("BASIC_UNITPRICE");
				}else{
				//判断是否是四类商品
					ST_Sql="SELECT  IF_DELETE FROM MODEL WHERE MODEL_CODE = "+CM_setSQLString(ST_ModelCode)+" AND MODEL_TYPE='04'";
					resSet = data.DBSelect(ST_Sql);
					if(resSet.next()){
						return CM_MODELTYPE04;
					}else{
						return CM_ERROR;
					}

				}

			}


		}catch(SQLException e){
			return CM_ERROR;
		}
	}

	//实现价格合理性判断
	public boolean checkThisModelPrice(Float F_Input,float f_BasicPrice){
		CM_Log("Into The checkThisModelPrice");
		CM_Log("F_Input is :"+F_Input);
		CM_Log("f_BasicPrice is: "+f_BasicPrice);
		Price P_CheckPrice = new Price();
		P_CheckPrice.f_MaxPrice=(F_HighPrice !=null)?F_HighPrice.floatValue():0;
		P_CheckPrice.f_MinPrice=(F_LowPrice !=null)?F_LowPrice.floatValue():0;
		P_CheckPrice.f_MinRebat=(F_High_Discount !=null)?F_High_Discount.floatValue():0;
		P_CheckPrice.f_Discount=(F_Discount_Money !=null)?F_Discount_Money.floatValue():0;
		P_CheckPrice.f_MaxDiscount=(F_MaxDiscount !=null)?F_MaxDiscount.floatValue():0;
		P_CheckPrice.f_Rebat=(F_Discount_Rate !=null)?F_Discount_Rate.floatValue():0;
		P_CheckPrice.f_MinDiscount=(F_MinDiscount !=null)?F_MinDiscount.floatValue():0;
		//如果是四类商品，则前台输入的价格不做检测，把输入的实际价格作为商品的基本价格来进行价格检测；
		if (f_BasicPrice == CM_MODELTYPE04){
			P_CheckPrice.f_BasePrice=(F_Input !=null)?F_Input.floatValue():0;
		}else{
			P_CheckPrice.f_BasePrice=f_BasicPrice;
		}


		if(P_CheckPrice.fitThisPrice(F_Input.floatValue())) {
			CM_Log("return true");
			return true;

		}else{
		CM_Log("return false");
			return false;
		}


	}



	/**
  描述             : calPaymentPrice<br>
                    得到四类商品的成本价格(入库商品明细中的结算单价)<br>
	@param						CommSet(商品集合)<br>
										CS_Input
  @return           CommSet(商品集合，已附加商品成本和销售价格)<br>
  @author           Larry.Qin<br>
  @since            2001-5-17 10:30
  */
  public CommSet calPaymentPrice(CMData data,CommSet CS_Input){
  	float f_TotalPrice;
  	f_TotalPrice=CS_Input.F_Data.floatValue()*CS_Input.I_Qty.intValue();
  	float f_TotalBasicPrice = 0;
  	float f_PerBasicPrice =0;
  	CM_Log("begin for loop");
		CommOne CO_One;
		CommTwo CO_Two;
		CommThr CO_Thr;
		GoodsInfo GoodsItem;
		CommService CO_Service;
		ResultSet resSet;
		String ST_Sql="";
		Float  F_Price=null;
		float f_UnitPrice = 0 ;
		CommSet CS_CommSet = new CommSet();

		CS_CommSet.F_Data = CS_Input.F_Data;
		CS_CommSet.I_Qty = CS_Input.I_Qty;
		System.out.println(CS_CommSet);
		CM_Log("before for loop");
		for(int i=0;i<CS_Input.VCommOne.size();i++){
			CM_Log("CommOne size is:"+CS_Input.VCommOne.size());
			CO_One = new CommOne();
			CO_One = (CommOne)CS_Input.VCommOne.elementAt(i);
			CM_Log("The F_Data of CommOne is:"+CO_One.F_Data);
			GoodsItem =new GoodsInfo();
			GoodsItem = (GoodsInfo)CO_One.V_Data.elementAt(0);
			CM_Log("The size of V_Data is:>>"+CO_One.V_Data.size());
			CM_Log("The size of V_Data is:>>"+GoodsItem.F_BasicPrice);
			CM_Log("The size of V_Data is:>>"+GoodsItem.I_Qty);
			f_TotalBasicPrice=f_TotalBasicPrice+GoodsItem.F_BasicPrice.floatValue()*GoodsItem.I_Qty.intValue();

		}
		//对二类商品进行判断
		for(int i=0;i<CS_Input.VCommTwo.size();i++){

			CM_Log("!!!4444444444!!!!! " +CS_Input.VCommTwo.size());

			CO_Two = new CommTwo();
			CO_Two = (CommTwo)CS_Input.VCommTwo.elementAt(i);
			CO_Two.V_Data.addElement(CS_CommSet.getFirstCostPrice(data,CO_Two.getBatchID()));
			GoodsItem =new GoodsInfo();
			GoodsItem = (GoodsInfo)CO_Two.V_Data.elementAt(0);
			f_TotalBasicPrice=f_TotalBasicPrice+GoodsItem.F_BasicPrice.floatValue()*GoodsItem.I_Qty.intValue();

		}
		//对三类商品进行判断
		for(int i=0;i<CS_Input.VCommThr.size();i++){
			CM_Log("CommThr size is:"+CS_Input.VCommThr.size());
			CO_Thr = new CommThr();
			CO_Thr = (CommThr)CS_Input.VCommThr.elementAt(i);
			GoodsItem =new GoodsInfo();
			GoodsItem = (GoodsInfo)CO_Thr.V_Data.elementAt(0);
			f_TotalBasicPrice=f_TotalBasicPrice+GoodsItem.F_BasicPrice.floatValue()*GoodsItem.I_Qty.intValue();
		}
		//对四类商品进行判断
		for(int i=0;i<CS_Input.VCommService.size();i++){
			CM_Log("CommService size is:"+CS_Input.VCommService.size());
			CO_Service = new CommService();
			CO_Service = (CommService)CS_Input.VCommService.elementAt(i);
			GoodsItem =new GoodsInfo();
			GoodsItem = (GoodsInfo)CO_Service.V_Data.elementAt(0);
			f_TotalBasicPrice=f_TotalBasicPrice+GoodsItem.F_BasicPrice.floatValue()*GoodsItem.I_Qty.intValue();
  }
  //==================================================计算基本价格总和完毕================================
	for(int i=0;i<CS_Input.VCommOne.size();i++){
			CM_Log("CommOne size is:"+CS_Input.VCommOne.size());
			CO_One = new CommOne();
			CO_One = (CommOne)CS_Input.VCommOne.elementAt(i);
			CM_Log("The F_Data of CommOne is:"+CO_One.F_Data);
			GoodsItem =new GoodsInfo();
			GoodsItem = (GoodsInfo)CO_One.V_Data.elementAt(0);
			f_PerBasicPrice=GoodsItem.F_BasicPrice.floatValue()*GoodsItem.I_Qty.intValue();
			CO_One.V_Data.addElement(CS_CommSet.getFirstCostPrice(data,CO_One.getBarCode()));
			f_UnitPrice=f_TotalPrice*f_PerBasicPrice/f_TotalBasicPrice;
			if (f_UnitPrice < CM_YES){
				CM_Log("f_UnitPrice is below zero!");
				return null;
			}else{
				CO_One.F_Data=new Float(f_UnitPrice);
				CS_CommSet.VCommOne.addElement(CO_One);
			}

		}
		//对二类商品进行判断
		for(int i=0;i<CS_Input.VCommTwo.size();i++){

			CM_Log("!!!88888888888!!!!! " +CS_Input.VCommTwo.size());

			CO_Two = new CommTwo();
			CO_Two = (CommTwo)CS_Input.VCommTwo.elementAt(i);
			GoodsItem =new GoodsInfo();
			GoodsItem = (GoodsInfo)CO_Two.V_Data.elementAt(0);
			f_PerBasicPrice=GoodsItem.F_BasicPrice.floatValue()*GoodsItem.I_Qty.intValue();
			CO_Two.V_Data.addElement(CS_CommSet.getTwoCostPrice(data,CO_Two.getBatchID()));
			f_UnitPrice=f_TotalPrice*f_PerBasicPrice/f_TotalBasicPrice;

			if (f_UnitPrice < CM_YES){
				CM_Log("f_UnitPrice is below zero!");
				return null;
			}else{
				CO_Two.F_Data=new Float(f_UnitPrice);

				//CS_CommSet.VCommTwo = new Vector();

				CS_CommSet.VCommTwo.addElement(CO_Two);

				CM_Log("!!!4444444444!!!!! " +CS_Input.VCommTwo.size());
			}

		}
		//对三类商品进行判断
		for(int i=0;i<CS_Input.VCommThr.size();i++){
			CM_Log("CommThr size is:"+CS_Input.VCommThr.size());
			CO_Thr = new CommThr();
			CO_Thr = (CommThr)CS_Input.VCommThr.elementAt(i);
			GoodsItem =new GoodsInfo();
			GoodsItem = (GoodsInfo)CO_Thr.V_Data.elementAt(0);
			f_PerBasicPrice=GoodsItem.F_BasicPrice.floatValue()*GoodsItem.I_Qty.intValue();
			CO_Thr.V_Data.addElement(CS_CommSet.getThrCostPrice(data,CO_Thr.getModelCode()));
			f_UnitPrice=f_TotalPrice*f_PerBasicPrice/f_TotalBasicPrice;
			if (f_UnitPrice < CM_YES){
				CM_Log("f_UnitPrice is below zero!");
				return null;
			}else{
				CO_Thr.F_Data=new Float(f_UnitPrice);
				CS_CommSet.VCommThr.addElement(CO_Thr);
			}
		}
		//对四类商品进行判断
		for(int i=0;i<CS_Input.VCommService.size();i++){
			CM_Log("CommService size is:"+CS_Input.VCommService.size());
			CO_Service = new CommService();
			CO_Service = (CommService)CS_Input.VCommService.elementAt(i);
			GoodsItem =new GoodsInfo();
			GoodsItem = (GoodsInfo)CO_Service.V_Data.elementAt(0);
			f_PerBasicPrice=GoodsItem.F_BasicPrice.floatValue()*GoodsItem.I_Qty.intValue();
			CO_Service.V_Data.addElement(CS_CommSet.getServiceCostPrice(data,CO_Service.getModelCode()));
			f_UnitPrice=f_TotalPrice*f_PerBasicPrice/f_TotalBasicPrice;
			if (f_UnitPrice < CM_YES){
				CM_Log("f_UnitPrice is below zero!");
				return null;
			}else{
				CO_Service.F_Data=new Float(f_UnitPrice);
				CS_CommSet.VCommService.addElement(CO_Service);
			}
		}
		return CS_CommSet;
	}

}