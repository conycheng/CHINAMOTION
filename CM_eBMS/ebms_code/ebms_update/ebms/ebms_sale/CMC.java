/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms;
import cm.*;
import com.cm.*;
import com.cm.db.*;
public class CMC extends Ebms{
//=========================================
//This is Begin Leon's Global variable
//=========================================

//============Log Info==============
	public final int CM_LOGOUTOK = 0;
	public final int CM_LOGOUTERROR = 1;
	public final int CM_LOGERROR = -1;
	public final int CM_NOTFIND = -2;	
	public final boolean CM_CHECKPASS = true;
	public final boolean CM_CHECKERROR = false;

//============ejbEmployee===========
	public final String CM_ST_EMPL_NAME 	= "员工姓名";
	public final String CM_ST_EMPL_ID		= "员工编号";
	public final String CM_ST_EMPL_IDCARD	= "身份证号";
	public final String CM_ST_EMPL_DEPT		= "部门";
	
//=================Price===================	
	public final int CM_PRICE_YAN 	= 1; //精确到元
    public final int CM_PRICE_FEN 	= 2; //精确到分
    public final int CM_PRICE_JIAO	= 3;
    
    public final int CM_PRICE_4S5R 			= 1;//四舍五入
    public final int CM_PRICE_4BS5R 		= 2;// 四不舍五要入
    public final int CM_PRICE_4BR5BR 		= 3;//四五都不入
	
	public final String CM_MODEL_EMPLOYEE	= "EMPLOYEE";
//======================CommSet================
	public final int CM_COMMTYPE1 	= 1;
	public final int CM_COMMTYPE2	= 2;
	public final int CM_COMMTYPE3	= 3;
	public final int CM_COMMTYPE4	= 4;
	
	public final int CM_RIGHTLEN	= 5;
	
	
	public final String CM_ST_COMTYPE1 = "01";   //一类
	public final String CM_ST_COMTYPE2 = "02";   //二类
	public final String CM_ST_COMTYPE3 = "03";   //三类
	public final String CM_ST_COMTYPE4 = "04"; //服务类
	
	public final int CM_LENGTH_ERROR = -5;//长度不对
	public final int CM_EMPOTYCOMMSET = -11;//一个空的商品集合(CommSet)
	
	public final int CM_ACCOUNT_SENDBACK = 	 3;//退货交易
	public final int CM_ACCOUNT_CHANGECOMM = 4;//换货交易
	public final int CM_ACCOUNT_REDACCOUNT = 5;//被作为红单冲掉的销售记录
	public final int CM_ACCOUNT_NORMAL = 0;//正常交易
	public final int CM_ACCOUNT_NEWRED=6;//在销售表中新生成的冲红单记录标志
	
	
//=========================================
//This is End of Leon's Global variable
//=========================================


//=========================================
//This is Begin Wang Yue's Global variable
//=========================================

//============StoreLevel======
    public final int CM_SYSTEMERROR    = -1;
	public final int CM_BARCODEERROR   = -2;
	public final int CM_TRANSITEERROR  = -3;
	public final int CM_IDEMPTY        = -4;  
	
//============AccountDetail======
  	public final String CM_TRUEADD = "ADD";
  	public final String CM_TRUEDELETE = "DEL";
  	public final String CM_TRUEUPDATE = "UPDATE";
	
	public final int CM_TRUEPACK = 1;
	public final int CM_FALSEPACK = 0;
	
//============EJB=================
    public final String CM_MODEL_STORELEVEL = "INDEPOTBILL";
    public final String CM_MODEL_EXCHANGE = "EXCHANGE";
    public final String CM_MODEL_SENDBACK = "SENDBACK";
    public final String CM_MODEL_INCRDECR = "INCRDECR";
    
    public final int CM_ORDERBILL_OK = 3;     //定单入库成功
    
    //库存管理出错代码
    public final int CM_STOREINERROR = -1;          //入库失败
    public final int CM_BACKFACTORY = -51;     //退厂失败
    public final int CM_EXCHANGEERROR = -41;   //调拨失败

//===================This is WangYue 's 参数====================
/*以sp 为准
               普通入库--------"01"
               退货入库--------"02"
               维修入库--------"03"
               红单入库--------"04"
               入库单作废------"05"
               换货入库--------"06"
               零售出库--------"11"
               换货出库--------"12"    
               批发出库--------"21"
               退货出库--------"31"
               调出------------"41"
               调入确认--------"42"
               调出作废--------"43"               
               退厂出库--------"51"
               退厂作废--------"52"
               退厂换入--------"53"
               损益------------"61"
               损益作废--------"62"
*/               
		public final String CM_ST_COMMIN 				= "01";
		public final String CM_ST_BACKIN 				= "02";
		public final String CM_ST_MAINTAINCEIN 	= "03";
		public final String CM_ST_REDIN 				= "04";
		public final String CM_ST_COMMIN_CANCEL = "05";
		public final String CM_ST_RETAILOUT			= "11";
		public final String CM_ST_BATCHOUT			= "21";	
		public final String CM_ST_BACKOUT 			= "31";
		public final String CM_ST_MOVEOUT			 	= "41";
		public final String CM_ST_MOVESURE 			= "42";
		public final String CM_ST_MOVEOUTCANCEL	= "43";
		public final String CM_ST_BACKFACTORY   =	"51";
		public final String CM_ST_BACKCANCEL    =	"52";
		public final String CM_ST_BACKSTORIN    =	"53";
		public final String CM_ST_CHANGEIN			= "06";
		public final String CM_ST_CHANGEOUT			= "12";
		public final String CM_TRANTYPE_INCRDECRINS= "61";
    public final String CM_TRANTYPE_INCRDECRDEL = "62";
    public final String CM_TRANTYPE_INCRDECRUPD = "63";

		public final String CM_ST_TYPE1					= "01";//一类商品
		public final String CM_ST_TYPE2					= "02";//二类商品
		public final String CM_ST_TYPE3					= "03";//三类商品

    
    public final String CM_TRANTYPE = "05";
    public final String CM_TRANTYPE_MOVEIN = "41";
    public final String CM_TRANTYPE_BACK = "51";
    
//=========================================
//This is End of Wang Yue's Global variable
//=========================================	


//=========================================
//This is Begin liangchenguo Global variable
//=========================================

//============commset======
    public final int CM_NOFIND    = -2;
    public final int CM_TOOBIG    = -2;
	public final String CM_COMPID = "CMGZ";
//============EJB======
    public final String CM_MODEL_TRANSSITE = "TRANSSITE";
    public final String CM_MODEL_ACTOR = "ACTOR";
    public final String CM_MODEL_FUNCTION = "FUNCTION";
    public final String CM_MODEL_SUPPLY = "SUPPLY";
    public final String CM_MODEL_ANGENCY = "ANGENCY";
    public final String CM_MODEL_PERSONALCUSTOMER = "PERSONALCUSTOMER";
    public final String CM_MODEL_MODELCODE = "MODELCODE";
    public final String CM_MODEL_MODELDESC = "MODELDESC";
    public final String CM_MODEL_COMPANY = "COMPANY";
//============SALES======    
    public final String CM_ST_CHANGECOMMPLANID = "0"; 
	public final String CM_ST_SENDBACKCOMMPLANID="0";
	public final String CM_CASH="C";
	public final String CM_RMB="R";
	public final int  CM_DELETE=1;
	public final int  CM_BACK=1;
	public final int  CM_IN=1;
	public final int  CM_OUT=1;
	public final String CM_SENDBACK_IN="IN";
	public final String CM_SENDBACK_OUT="OUT";
	
//=========================================
//This is End of liangchenguo Global variable
//=========================================	



//add by Larry.Qin in 2001-04-23
//一类商品的状态
public final int CM_INSTORE=0;           //商品在库
public final int CM_GOODFIRST_SALE = 0;  //待售(add wy)
public final int CM_MOVE_ROAD = 6;       //在途(或一类商品在途)(add wy)
public final int CM_MOVE_OK = 0;         //调入成功(add wy)
public final int CM_SOLD = 1;            //商品已售
public final int CM_MAND = 2;            //商品在修
public final int CM_BACKUP = 3;          //商品备机
public final int CM_LOST = 4;            //商品已损益
public final int CM_SENDBACK = 5;        //商品已退厂(add wy)
//一类商品备机
public final int CM_BACK_YES = 1;        //是备机(add wy)
public final int CM_BACK_NO = 0;         //不是备机(add wy)

public final int CM_IF_BAK=1;	 //商品备机标志
public final int CM_UNBATCH = 0; //非打包计划
public final int CM_BATCH = 1;   //打包商品计划
//==================end======================
//add by Larry.Qin in 2001-04-29
//客户投诉单处理标志
public final int CM_DEAL=1;			 //投诉单已处理
public final int CM_UNDEAL = 0;	 //投诉单未处理
//===================end=========================
//==========================begin================
//add by Larry.Qin in 2001-05-10
public final int CM_UNPAYMENT=3;//未付款交易标志
//===================end========================

}