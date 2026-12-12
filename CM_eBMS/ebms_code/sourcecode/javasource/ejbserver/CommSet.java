//================================================================
/*                                                                              
/*      Class Name      : CommSet.class                                  
/*      Parent Class    : CMBusObj                                          
/*      Related Class   :                                                         
/*      Description     : It is the set of commodity                      
/*      Fields          :                                                            
/*      Methods         :                                                                   
/*                       addCommOne(CommOne)                                                  
/*                       delCommOne(CommOne)                                                    
/*                       addCommTwo(CommTwo)                                                    
/*                       delCommTwo(CommTwo)                                                                    
/*                       addCommThr(CommThr)
/*                       delCommThr(CommThr)
/*						 AddinByBarCode(CMData data,String ST_BarCode,int i_Count)
/*						 RemoveByBarCode(CMData data,String ST_BarCode,int i_Count)
/*						 AddinByModelCode(CMData data,String ST_ModelCode,int i_Count)
/*						 RemoveByModelCode(CMData data,String ST_ModelCode,int i_Count)
/*						 getSumByModelCode(CMData data,String ModelCode)
/*						 getSumByBarCode(CMData data,String ST_BarCode)
/*						 getAllModel()
/*						 hasThisBarCode(String ST_InBarCode)                                	
/*                       sortVCommOne()//排序CommOne                                          
/*                       getVCommOne(CMData data,String ST_ModelCode) //通过ModelCode取CommOne
/*                       getVCommOneSort(Vector V_InCommOne)//1类商品排序整理   
/*                       getVCommTwoSort()  //2类商品排序整理
/*                       getCommFrom(CMData data,String ST_BarCode)//通过ModelCode取CommOne   
/*                       getSumGoodsItem()//取得商品的总数量                                  
/*                       getSumPayment()//取得商品的总价格                                    
/*         
/*         
/*         
/*         
/*         
/*                                        
/*      Creator         : liangchengguo                                          
/*      Create Date     : 2001-03-16                                               
/*      Last Update     :                                                      
/*      Programming Language    : Java                                             
/*      compiler        : JDK1.3                            
/*      Version         : 1.0                                                
/*      Package         :                                                          
/*      Remarks         :                                                  
/*                                                                   
/*      Modification History                                        
/*              Programmer    Date      Amendments                  
/*                                        
/*                                                  
/*                                                  
/*                                                    
/*              .....                                                               
/*      Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved. */                    
//================================================================




package cm.ebms.cmc.cmcbusobj; 
       
   
import java.sql.*;
import java.util.*;
import java.io.*;
import java.lang.*;


import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;


import cm.ebms.cmc.cmcbusobj.commodity.CommOne;
import cm.ebms.cmc.cmcbusobj.Commodity;
import cm.ebms.cmc.cmcbusobj.commodity.CommTwo;
import cm.ebms.cmc.cmcbusobj.commodity.CommThr;
import cm.ebms.cmc.cmcbusobj.commodity.CommService; 

public class CommSet extends CMCBusObj
 implements java.io.Serializable
{
  
       
  public  Vector  VCommOne=new Vector();       //一类商品
  public  Vector  VCommTwo=new Vector();    	 //二类商品
  public  Vector  VCommThr=new Vector();    	 //三类商品
  public  Vector  VCommService=new Vector();   //服务类商品
  public  Vector  VGoodsFirst=new Vector();    //机身码  
  public  Float 	F_Data;											 //存放临时数据
  public  Integer I_Qty;											 //存放临时数据
  
  private CommOne      comm1=new CommOne();
  private CommTwo  	   comm2=new CommTwo();
  private CommThr  	   comm3=new CommThr();
  private CommService  comm4=new CommService();
 
  private String  errmsg;
  private int  lcount;
  private int  i_sum;
  
  
  public void  CommSet(){
  }
  
	public void setGoodsFirst(Vector GoodsFirst){ 
		this.VGoodsFirst=GoodsFirst;              
	}                                         
	public Vector getGoodsFirst(){
		return this.VGoodsFirst;
	}    
  
//================================================================                                                                       
//    Name             : addCommOne                                               
//    Function         : add first type of commodity                    
//    Parameter        : One:the first commodity                            
//    Return           : int;      success return 0, failed return others;    
//    Author           : liangchengguo                                        
//    Last Update Date : 20001-3-16 16:00                                                             
//================================================================                 
  
  public int  addCommOne(CommOne  one){
    
     try{
        
        
        this.VCommOne.addElement(one);
     }
     catch (Exception e) {
          this.errmsg=e.toString();
          //this.VCommOne.remove(this.VCommOne.lastElement());
          return CM_ERROR;
        } 
        return CM_OK;
  }
  
  
  
//================================================================                                                                           
//    Name             : addCommTwo                                              
//    Function         : add second type of commodity                               
//    Parameter        : Two:the second commodity                                
//    Return           : int;      success return 0, failed return others;        
//    Author           : liangchengguo                                            
//    Last Update Date : 20001-3-16 16:00                                         
//================================================================                                                                         
                                                                                
  public int  addCommTwo(CommTwo  Two){                                         
     try{
        
        this.VCommTwo.addElement(Two);
     }
     catch (Exception e) {
          this.errmsg=e.toString();
          //this.VCommTwo.remove(this.VCommTwo.lastElement());
          return CM_ERROR;
        } 
     return CM_OK;                                                               
  }                                                                             
                                                                                
  
//================================================================                                                            
//    Name             : addCommThr                                
//    Function         : add third type of commodity                 
//    Parameter        : Two:the CommThr commodity                 
//    Return           : int;      success return 0, failed return 
//    Author           : liangchengguo                             
//    Last Update Date : 20001-3-16 16:00                          
//================================================================                                                          
                                                                 
  public int  addCommThr(CommThr  Thr){                          
     try{
                                    
        this.VCommThr.addElement(Thr);
     }
     catch (Exception e) {
          this.errmsg=e.toString();
          //this.VCommThr.remove(this.VCommThr.lastElement());
          return CM_ERROR;
        } 
     return CM_OK;                                                  
  }                                                              
                                                                 
  
//================================================================                                                            
//    Name             : addCommThr                                
//    Function         : add third type of commodity                 
//    Parameter        : Two:the CommThr commodity                 
//    Return           : int;      success return 0, failed return 
//    Author           : liangchengguo                             
//    Last Update Date : 20001-3-16 16:00                          
//================================================================                                                          
                                                                 
  public int  addCommService(CommService  comm){                          
     try{
        this.VCommService.addElement(comm);
     }
     catch (Exception e) {
          this.errmsg=e.toString();
          //this.VCommThr.remove(this.VCommThr.lastElement());
          return CM_ERROR;
        } 
     return CM_OK;                                                  
  }   
  
  
//================================================================                                                                        
//    Name             : delCommOne                                            
//    Function         : del  first type of commodity                           
//    Parameter        : One:the first commodity                             
//    Return           : int;      success return 0, failed return             
//    Author           : liangchengguo                                         
//    Last Update Date : 20001-3-16 16:00                                      
//================================================================                                                                      
                                                                             
  public int  delCommOne(CommOne One){                                      
     try{
        
        this.VCommOne.remove(One);
     }
     catch (Exception e) {
          this.errmsg=e.toString();
          System.out.println("Del Error!"+this.errmsg);
          return CM_ERROR;
        }
     
     return CM_OK;                                                                     
  }                                                                          
  
  
                                                                           
//================================================================                                                                        
//    Name             : delCommTwo                           /                
//    Function         : del  second type of commodity                          
//    Parameter        : One:the second commodity                               
//    Return           : int;      success return 0, failed return             
//    Author           : liangchengguo                                         
//  Last Update Date : 20001-3-16 16:00                                      
//================================================================                                                                      
                                                                           
  public int  delCommTwo(CommTwo  Two){                                      
                                                                           
    /* try{
        
        this.VCommTwo.remove();
     }
     catch (Exception e) {
          this.errmsg=e.toString();
          System.out.println("Del Error!"+this.errmsg);
          return CM_ERROR;
        } */
     //version2.0实现
     return CM_OK;                                                                     
                                                                           
  }

//================================================================                                                                   
//   Name             : delCommThr                                       
//    Function         : del third type of commodity                      
//    Parameter        : Thr:the CommThr commodity                        
//    Return           : int;      success return 0, failed return        
//    Author           : liangchengguo                                    
//    Last Update Date : 20001-3-16 16:00                                 
//================================================================                                                                 
                                                                        
  public int  delCommThr(CommThr  Thr){                                                                                                     
    /* try{
        
        this.VCommThr.remove();
     }
     catch (Exception e) {
          this.errmsg=e.toString();
          System.out.println("Del Error!"+this.errmsg);
          return CM_ERROR;
        } */
     //version2.0 实现
     return Del_OK;                                                        
  }                                                                     
  
  

  
//================================================================
//    Name             : Valid
//    Function         : Process the Class Validate
//   Parameter        : null
//    Return           : boolean;      success return true, failed return false;
//    Author           : liangchengguo
//    Last Update Date : 20001-3-16 16:00
//================================================================
  public boolean Valid(){
    return CHECK_PASS;
  }
  

//=============================================================================
//Name:     AddInByBarCode(CMData data,String ST_BarCode,int i_Count)
//Author: LiangChenGuo
//Date:   2001-03-16
//Discribtion:
//      通过BarCode来加入集合.（三码合一的BarCode）
//ReturnValue:CM_OK---------successful
//      CM_TYPEONE------Add Comm is Type I
//      CM_TYPETWO------Add Comm is Type II
//      CM_TYPETHREE----Add Comm is TYPE III
//      CM_ERROR--------System ERROR
//      CM_NOTFIND------Can not find this Actor
//      CM_COUNTERROR---Type I but count >1
//warnning:Everyone before use  CMData must call this method  
//==============================================================================  
  
  public int AddinByBarCode(CMData data,String ST_BarCode,int i_Count){
    
    if(ST_BarCode == null) return CM_IDEMPTY;      
    if(ST_BarCode.trim() == "") return CM_IDEMPTY; 
    
    //Get CommName and CommType
   
    String ST_Sql = "SELECT MODEL_CODE,MODEL_NAME,MODEL_TYPE FROM v_all_goods  WHERE "+
    "CODE = '" + ST_BarCode + "'";
    CM_Log("CommSet:" + ST_Sql);
    String ST_ModelCode,ST_ModelName,ST_CommType;
   
    int i_CommType;
       
    ResultSet   resSet;
    try{        
    	CM_Log("CommSet1");
        resSet = data.DBSelect(ST_Sql);        
        if(resSet==null) return CM_DBERROR;        
        if(!resSet.next()){
          return CM_NOTFIND;
        }
      CM_Log("CommSet2");
        ST_ModelCode  = resSet.getString("MODEL_CODE");        
        ST_ModelName  = resSet.getString("MODEL_NAME");        
        ST_CommType   = resSet.getString("MODEL_TYPE");
       }        
    catch (SQLException e)
     	{
        //加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
        //CM_ERRORMSG = CM_GetMessage(ERROR_ID);
       	return CM_ERROR;
      	}    
        
        
        //测试其商品类型
      if(ST_CommType.equals(CM_ST_COMTYPE1)) i_CommType = CM_COMMTYPE1;
        else if(ST_CommType.equals(CM_ST_COMTYPE2)) i_CommType = CM_COMMTYPE2;
          else if(ST_CommType.equals(CM_ST_COMTYPE3)) i_CommType = CM_COMMTYPE3;
            else if(ST_CommType.equals(CM_ST_COMTYPE4)) i_CommType = CM_COMMTYPE4;//服务类商品
              else return CM_SYSERROR;
                
      switch(i_CommType){
         case CM_COMMTYPE1://一类商品
           CM_Log("CM_COMMTYPE1:"+CM_COMMTYPE1);
           Long L_BarCode;
					 String ST_LastCode;
					 String ST_FirstCode;
           
           for(int i = 0;i < i_Count; i++){
           this.comm1 = new CommOne();	
           if (ST_BarCode.length()>CM_RIGHTLEN){          
							 ST_FirstCode = ST_BarCode.substring(0,ST_BarCode.length()-CM_RIGHTLEN);
							 ST_LastCode = subStringFromEnd(ST_BarCode,CM_RIGHTLEN);
							 CM_Log("1="+ST_FirstCode+"2="+ST_LastCode);
							 try{
							 
							 	//Update by chuaquan at 20020924 for CDMA serial number.
							 	try{
							    L_BarCode = new Long(ST_LastCode);
							    if (i==0){
								     //ST_BarCode = Long.toString(L_BarCode.longValue());
								     ST_BarCode = ST_BarCode;
								  }else{   
								     //ST_BarCode = ST_FirstCode + Long.toString(L_BarCode.longValue() + 1);
								     ST_BarCode = ST_FirstCode + StringFull(Long.toString(L_BarCode.longValue() + 1),CM_RIGHTLEN,"0");
								  }
								}catch(NumberFormatException ee) {
						  			ST_BarCode = ST_BarCode ;
						  			//L_BarCode = 
						  			if(i!=0){
						  				return CM_SYSERROR;
						  			}
						  	
								  }
							 }
							 catch(Exception e) {
						  	  return CM_SYSERROR;
							 }    
					 }else{
					     if (i_Count==1){
					     	  ST_BarCode = ST_BarCode;
					     }
					     else{ 
					        return CM_SYSERROR;
					     }
           }           
					 CM_Log("CommOne:ST_BarCode=="+ST_BarCode);           
           this.comm1.setBarCode(ST_BarCode);
	         this.comm1.setModelCode(ST_ModelCode);
           this.comm1.setModelName(ST_ModelName);
           this.comm1.setQty(new Long(1));
           addCommOne(this.comm1);
           }
           break;
         case CM_COMMTYPE2://二类商品
           CM_Log("CM_COMMTYPE2:"+CM_COMMTYPE2);
           this.comm2 = new CommTwo();          
           this.comm2.setBatchID(ST_BarCode);
           this.comm2.setModelCode(ST_ModelCode);
           this.comm2.setModelName(ST_ModelName);
           this.comm2.setCount(i_Count);
           this.comm2.setQty(new Long(i_Count));
           addCommTwo(this.comm2);
           break;
         case CM_COMMTYPE3://三类商品
           CM_Log("CM_COMMTYPE3:"+CM_COMMTYPE3);
           this.comm3 = new CommThr();   
           this.comm3.setBarCode(ST_BarCode);
           this.comm3.setModelCode(ST_ModelCode);
           this.comm3.setModelName(ST_ModelName);
           this.comm3.setCount(i_Count);
           this.comm3.setQty(new Long(i_Count));
           CM_Log("Qty:"+i_Count);
           addCommThr(this.comm3);
        break;
      case CM_COMMTYPE4://四类商品（服务类）
        this.comm4.setBarCode(ST_BarCode);
        this.comm4.setModelCode(ST_ModelCode);
        this.comm4.setModelName(ST_ModelName);
        this.comm4.setCount(i_Count);
        addCommService(this.comm4);
        break;        
      default:
      	return CM_SYSERROR;
    }
    return CM_OK;
  }
  
//=============================================================================
//Name:     AddInByBarCode(CMData data,String ST_BarCode,
//				int i_Count,Float F_input)
//Author: LiangChenGuo
//Date:   2001-03-16
//Discribtion:
//      通过BarCode来加入集合.（三码合一的BarCode）,重载一个Float变量
//ReturnValue:CM_OK---------successful
//      CM_TYPEONE------Add Comm is Type I
//      CM_TYPETWO------Add Comm is Type II
//      CM_TYPETHREE----Add Comm is TYPE III
//      CM_ERROR--------System ERROR
//      CM_NOTFIND------Can not find this Actor
//      CM_COUNTERROR---Type I but count >1
//warnning:Everyone before use  CMData must call this method  
//==============================================================================  
  
  public int AddinByBarCode(CMData data,String ST_BarCode,
  		int i_Count,Float F_input)
  {
    if(ST_BarCode == null) return CM_IDEMPTY;      
    if(ST_BarCode.trim() == "") return CM_IDEMPTY; 
    
    //Get CommName and CommType
   
    String ST_Sql = "SELECT MODEL_CODE,MODEL_NAME,MODEL_TYPE FROM v_all_goods WHERE "+
    "CODE = '" + ST_BarCode + "'";
    
    String ST_ModelCode,ST_ModelName,ST_CommType;
   
    int i_CommType;
       
    ResultSet   resSet;
    try{        
        resSet = data.DBSelect(ST_Sql);        
        if(resSet==null) return CM_DBERROR;        
        if(!resSet.next()){
          return CM_NOTFIND;
        }
        ST_ModelCode  = resSet.getString("MODEL_CODE");        
        ST_ModelName  = resSet.getString("MODEL_NAME");        
        ST_CommType   = resSet.getString("MODEL_TYPE");
       }        
    catch (SQLException e)
     	{
        //加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
        //CM_ERRORMSG = CM_GetMessage(ERROR_ID);
       	return CM_ERROR;
      	}    
        
        
        //测试其商品类型
      if(ST_CommType.equals(CM_ST_COMTYPE1)) i_CommType = CM_COMMTYPE1;
        else if(ST_CommType.equals(CM_ST_COMTYPE2)) i_CommType = CM_COMMTYPE2;
          else if(ST_CommType.equals(CM_ST_COMTYPE3)) i_CommType = CM_COMMTYPE3;
            else if(ST_CommType.equals(CM_ST_COMTYPE4)) i_CommType = CM_COMMTYPE4;//服务类商品
              else return CM_SYSERROR;
                
      switch(i_CommType){
         case CM_COMMTYPE1://一类商品
           CM_Log("CM_COMMTYPE1:"+CM_COMMTYPE1);
           Long L_BarCode;
					 String ST_LastCode;
					 String ST_FirstCode;
           
           for(int i = 0;i < i_Count; i++){
           this.comm1 = new CommOne();	
           if (ST_BarCode.length()>CM_RIGHTLEN){          
							 ST_FirstCode = ST_BarCode.substring(0,ST_BarCode.length()-CM_RIGHTLEN);
							 ST_LastCode = subStringFromEnd(ST_BarCode,CM_RIGHTLEN);
							 CM_Log("1="+ST_FirstCode+"2="+ST_LastCode);
							 try{
							 	// update by Chuaquan for CDMA serial no.
							    try {
							    L_BarCode = new Long(ST_LastCode);
							    if (i==0){
								     //ST_BarCode = Long.toString(L_BarCode.longValue());
								     ST_BarCode = ST_BarCode;
								  }else{   
								     //ST_BarCode = ST_FirstCode + Long.toString(L_BarCode.longValue() + 1);
								     ST_BarCode = ST_FirstCode + StringFull(Long.toString(L_BarCode.longValue() + 1),CM_RIGHTLEN,"0");
								  }
								}catch(NumberFormatException ee) {
						  			ST_BarCode = ST_BarCode ;
						  			//L_BarCode = 
						  			if(i!=0){
						  				return CM_SYSERROR;
						  			}
						  	
								}
							 }
							 catch(Exception e) {
						  	  return CM_SYSERROR;
							 }    
					 }else{
					     if (i_Count==1){
					     	  ST_BarCode = ST_BarCode;
					     }
					     else{ 
					        return CM_SYSERROR;
					     }
           }           
					 CM_Log("CommOne:ST_BarCode=="+ST_BarCode);           
           this.comm1.setBarCode(ST_BarCode);
	         this.comm1.setModelCode(ST_ModelCode);
           this.comm1.setModelName(ST_ModelName);
           this.comm1.F_Data = F_input;
           this.comm1.setQty(new Long(1));
           addCommOne(this.comm1);
           }
           break;
         case CM_COMMTYPE2://二类商品
           this.comm2 = new CommTwo(); 
           this.comm2.setBatchID(ST_BarCode);
           this.comm2.setModelCode(ST_ModelCode);
           this.comm2.setModelName(ST_ModelName);
           this.comm2.setCount(i_Count);
           this.comm2.F_Data = F_input;
           this.comm2.setQty(new Long(i_Count));
           addCommTwo(this.comm2);
           break;
         case CM_COMMTYPE3://三类商品
           this.comm3 = new CommThr();          
           this.comm3.setBarCode(ST_BarCode);
           this.comm3.setModelCode(ST_ModelCode);
           this.comm3.setModelName(ST_ModelName);
           this.comm3.setCount(i_Count);
           this.comm3.F_Data = F_input;
           this.comm3.setQty(new Long(i_Count));
           addCommThr(this.comm3);
           break;
      	case CM_COMMTYPE4://四类商品（服务类）
           this.comm4.setBarCode(ST_BarCode);
           this.comm4.setModelCode(ST_ModelCode);
           this.comm4.setModelName(ST_ModelName);
           this.comm4.setCount(i_Count);
           this.comm4.F_Data = F_input;
           addCommService(this.comm4);
           break;        
      default:
      	return CM_SYSERROR;
   
    }
    return CM_OK;
  } 
  
//=============================================================================
//Name:     AddInByBarCode(CMData data,String ST_BarCode,
//				int i_Count,String ST_Input)
//Author: LiangChenGuo
//Date:   2001-03-16
//Discribtion:
//      通过BarCode来加入集合.（三码合一的BarCode）,重载一个String变量
//ReturnValue:CM_OK---------successful
//      CM_TYPEONE------Add Comm is Type I
//      CM_TYPETWO------Add Comm is Type II
//      CM_TYPETHREE----Add Comm is TYPE III
//      CM_ERROR--------System ERROR
//      CM_NOTFIND------Can not find this Actor
//      CM_COUNTERROR---Type I but count >1
//warnning:Everyone before use  CMData must call this method  
//==============================================================================  
  
  public int AddinByBarCode(CMData data,String ST_BarCode,
  		int i_Count,String ST_input)
  {
    if(ST_BarCode == null) return CM_IDEMPTY;      
    if(ST_BarCode.trim() == "") return CM_IDEMPTY; 
    
    //Get CommName and CommType
   
    String ST_Sql = "SELECT MODEL_CODE,MODEL_NAME,MODEL_TYPE FROM v_all_goods WHERE "+
    "CODE = '" + ST_BarCode + "'";
     CM_Log(ST_Sql);
    String ST_ModelCode,ST_ModelName,ST_CommType;
   
    int i_CommType;
       
    ResultSet   resSet;
    try{        
        resSet = data.DBSelect(ST_Sql);        
        if(resSet==null) return CM_DBERROR;        
        if(!resSet.next()){
          return CM_NOTFIND;
        }
        ST_ModelCode  = resSet.getString("MODEL_CODE");        
        ST_ModelName  = resSet.getString("MODEL_NAME");        
        ST_CommType   = resSet.getString("MODEL_TYPE");
        CM_Log(ST_ModelCode+ST_ModelName+ST_CommType);
       }        
    catch (SQLException e)
     	{
        //加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
        //CM_ERRORMSG = CM_GetMessage(ERROR_ID);
        CM_Log("CommOne SQLException:"+e);
       	return CM_ERROR;
      	}    
        
        
        //测试其商品类型
      if(ST_CommType.equals(CM_ST_COMTYPE1)) i_CommType = CM_COMMTYPE1;
        else if(ST_CommType.equals(CM_ST_COMTYPE2)) i_CommType = CM_COMMTYPE2;
          else if(ST_CommType.equals(CM_ST_COMTYPE3)) i_CommType = CM_COMMTYPE3;
            else if(ST_CommType.equals(CM_ST_COMTYPE4)) i_CommType = CM_COMMTYPE4;//服务类商品
              else return CM_SYSERROR;
      CM_Log("type is "+i_CommType); 
               
      switch(i_CommType){
         case CM_COMMTYPE1://一类商品
           CM_Log("CM_COMMTYPE1:"+CM_COMMTYPE1);
           Long L_BarCode;
					 String ST_LastCode;
					 String ST_FirstCode;
           
           for(int i = 0;i < i_Count; i++){
           this.comm1 = new CommOne();	
           if (ST_BarCode.length()>CM_RIGHTLEN){          
							 ST_FirstCode = ST_BarCode.substring(0,ST_BarCode.length()-CM_RIGHTLEN);
							 ST_LastCode = subStringFromEnd(ST_BarCode,CM_RIGHTLEN);
							 CM_Log("1="+ST_FirstCode+"2="+ST_LastCode);
							 try{
							 // update by Chuaquan at 20020924 for CDMA serial no 
							 	try{
							    L_BarCode = new Long(ST_LastCode);
							    
							    if (i==0){
								     //ST_BarCode = Long.toString(L_BarCode.longValue());
								     ST_BarCode = ST_BarCode;
								  }else{   
								     //ST_BarCode = ST_FirstCode + Long.toString(L_BarCode.longValue() + 1);
								     ST_BarCode = ST_FirstCode + StringFull(Long.toString(L_BarCode.longValue() + 1),CM_RIGHTLEN,"0");
								  }
								}catch(NumberFormatException ee) {
						  			ST_BarCode = ST_BarCode ;
						  			//L_BarCode = 
						  			if(i!=0){
						  				return CM_SYSERROR;
						  			}
						  	
								  }
							 }
							 catch(Exception e) {
						  	  return CM_SYSERROR;
							 }    
					 }else{
					     if (i_Count==1){
					     	  ST_BarCode = ST_BarCode;
					     }
					     else{ 
					        return CM_SYSERROR;
					     }
           }           
					 CM_Log("CommOne:ST_BarCode=="+ST_BarCode);           
           this.comm1.setBarCode(ST_BarCode);
	         this.comm1.setModelCode(ST_ModelCode);
           this.comm1.setModelName(ST_ModelName);
           this.comm1.ST_Data = ST_input;
           this.comm1.setQty(new Long(1));
           addCommOne(this.comm1);
           }
           break;
         case CM_COMMTYPE2://二类商品
           this.comm2 = new CommTwo(); 
           this.comm2.setBatchID(ST_BarCode);
           this.comm2.setModelCode(ST_ModelCode);
           this.comm2.setModelName(ST_ModelName);
           this.comm2.setCount(i_Count);
           //CM_Log("i_Count"+i_Count);
           this.comm2.ST_Data = ST_input;
           this.comm2.setQty(new Long(i_Count));
           addCommTwo(this.comm2);
           break;
         case CM_COMMTYPE3://三类商品
           this.comm3 = new CommThr();          
           this.comm3.setBarCode(ST_BarCode);
           this.comm3.setModelCode(ST_ModelCode);
           this.comm3.setModelName(ST_ModelName);
           this.comm3.setCount(i_Count);
           this.comm3.ST_Data = ST_input;
           this.comm3.setQty(new Long(i_Count));
           addCommThr(this.comm3);
           break;
      	case CM_COMMTYPE4://四类商品（服务类）
           this.comm4.setBarCode(ST_BarCode);
           this.comm4.setModelCode(ST_ModelCode);
           this.comm4.setModelName(ST_ModelName);
           this.comm4.setCount(i_Count);
           this.comm4.ST_Data = ST_input;
           addCommService(this.comm4);
           break;        
      default:
      	return CM_SYSERROR;
   
    }
    return CM_OK;
  } 
  
//=============================================================================
//Name:     AddInByBarCode(CMData data,String ST_BarCode,
//				int i_Count,Float F_Input,String ST_Input)
//Author: LiangChenGuo
//Date:   2001-03-16
//Discribtion:
//      通过BarCode来加入集合.（三码合一的BarCode）,重载一个Vector变量
//ReturnValue:CM_OK---------successful
//      CM_TYPEONE------Add Comm is Type I
//      CM_TYPETWO------Add Comm is Type II
//      CM_TYPETHREE----Add Comm is TYPE III
//      CM_ERROR--------System ERROR
//      CM_NOTFIND------Can not find this Actor
//      CM_COUNTERROR---Type I but count >1
//warnning:Everyone before use  CMData must call this method  
//==============================================================================  
  
  public int AddinByBarCode(CMData data,String ST_BarCode,
  		int i_Count,Vector v_input)
  {
    if(ST_BarCode == null) return CM_IDEMPTY;      
    if(ST_BarCode.trim() == "") return CM_IDEMPTY; 
    
    //Get CommName and CommType
   
    String ST_Sql = "SELECT MODEL_CODE,MODEL_NAME,MODEL_TYPE FROM v_all_goods WHERE "+
    "CODE = '" + ST_BarCode + "'";
    
    String ST_ModelCode,ST_ModelName,ST_CommType;
   
    int i_CommType;
       
    ResultSet   resSet;
    try{        
        resSet = data.DBSelect(ST_Sql);        
        if(resSet==null) return CM_DBERROR;        
        if(!resSet.next()){
          return CM_NOTFIND;
        }
        ST_ModelCode  = resSet.getString("MODEL_CODE");        
        ST_ModelName  = resSet.getString("MODEL_NAME");        
        ST_CommType   = resSet.getString("MODEL_TYPE");
       }        
    catch (SQLException e)
     	{
        //加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
        //CM_ERRORMSG = CM_GetMessage(ERROR_ID);
       	return CM_ERROR;
      	}    
        
        
        //测试其商品类型
      if(ST_CommType.equals(CM_ST_COMTYPE1)) i_CommType = CM_COMMTYPE1;
        else if(ST_CommType.equals(CM_ST_COMTYPE2)) i_CommType = CM_COMMTYPE2;
          else if(ST_CommType.equals(CM_ST_COMTYPE3)) i_CommType = CM_COMMTYPE3;
            else if(ST_CommType.equals(CM_ST_COMTYPE4)) i_CommType = CM_COMMTYPE4;//服务类商品
              else return CM_SYSERROR;
                
      switch(i_CommType){
         case CM_COMMTYPE1://一类商品
           for(int i = 0;i < i_Count; i++){
           //ST_BarCode = subStringFromEnd(ST_BarCode,CM_RIGHTLEN);	
           this.comm1.setBarCode(ST_BarCode);
 	         this.comm1.setModelCode(ST_ModelCode);
           this.comm1.setModelName(ST_ModelName);
           this.comm1.V_Data = v_input;
           this.comm1.setQty(new Long(1));
           addCommOne(this.comm1);
           }
           break;
         case CM_COMMTYPE2://二类商品
           this.comm2 = new CommTwo();          
           this.comm2.setBatchID(ST_BarCode);
           this.comm2.setModelCode(ST_ModelCode);
           this.comm2.setModelName(ST_ModelName);
           this.comm2.setCount(i_Count);
           this.comm2.V_Data = v_input;
           this.comm2.setQty(new Long(i_Count));
           addCommTwo(this.comm2);
           break;
         case CM_COMMTYPE3://三类商品
           this.comm3 = new CommThr();          
           this.comm3.setBarCode(ST_BarCode);
           this.comm3.setModelCode(ST_ModelCode);
           this.comm3.setModelName(ST_ModelName);
           this.comm3.setCount(i_Count);
           this.comm3.V_Data = v_input;
           this.comm3.setQty(new Long(i_Count));
           addCommThr(this.comm3);
           break;
      	case CM_COMMTYPE4://四类商品（服务类）
           this.comm4.setBarCode(ST_BarCode);
           this.comm4.setModelCode(ST_ModelCode);
           this.comm4.setModelName(ST_ModelName);
           this.comm4.setCount(i_Count);
           this.comm4.V_Data = v_input;
           addCommService(this.comm4);
           break;        
      default:
      	return CM_SYSERROR;
   
    }
    return CM_OK;;
  } 
    
  
  public int RemoveByBarCode(CMData data,String ST_BarCode,int i_Count){       
    
    if(ST_BarCode == null) return CM_IDEMPTY;      
    if(ST_BarCode.trim() == "") return CM_IDEMPTY; 
    
     //Get CommName and CommType
   
    String ST_Sql = "SELECT MODEL_CODE,MODEL_NAME,MODEL_TYPE FROM v_all_goods WHERE "+
    "CODE = '" + ST_BarCode + "'";
    
    String ST_ModelCode,ST_ModelName,ST_CommType;
   
    int i_CommType;
   
    ResultSet   resSet;
    try{        
        resSet = data.DBSelect(ST_Sql);        
        if(resSet==null) return CM_DBERROR;        
        if(!resSet.next()){
          return CM_NOTFIND;
        }
        ST_ModelCode  = resSet.getString("MODEL_CODE");          
        ST_ModelName  = resSet.getString("MODEL_NAME");        
        ST_CommType   = resSet.getString("MODEL_TYPE");
        }
    catch (SQLException e)
     	{
        //加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
        //CM_ERRORMSG = CM_GetMessage(ERROR_ID);
       	return CM_ERROR;
      	}    
        
        
        //测试其商品类型
        if(ST_CommType.equals(CM_ST_COMTYPE1))          i_CommType = CM_COMMTYPE1;
          else if(ST_CommType.equals(CM_ST_COMTYPE2))            i_CommType = CM_COMMTYPE2;
            else if(ST_CommType.equals(CM_ST_COMTYPE3))              i_CommType = CM_COMMTYPE3;
              else if(ST_CommType.equals(CM_ST_COMTYPE4))                i_CommType = CM_COMMTYPE4;//服务类商品
                else   return CM_SYSERROR;
                  
        
        switch(i_CommType){
        	    	
          case CM_COMMTYPE1://一类商品
			int i_comm;
        	int icount=0;
			
			this.comm1.setBarCode(ST_BarCode);       
			this.comm1.setModelCode(ST_ModelCode);     
            this.comm1.setModelName(ST_ModelName);                                              
                                                     
            i_comm=-1;                               
            for(int i = 0;i < this.VCommOne.size(); i++){                      
                i_comm=	this.VCommOne.indexOf(this.comm1,i_comm+1);
                if (i_comm==(-1)) return CM_NOFIND;
                icount=icount+1;            
            }
              
            
            if (i_Count>icount) return CM_TOOBIG;
                    
            i_comm=0;        
            for(int i = 0;i < i_Count; i++){            
                i_comm=this.VCommOne.indexOf(this.comm1,i_comm);            
                if (i_comm==-1){ 
                return CM_NOFIND;}
                else{           	
                this.VCommOne.removeElementAt(i_comm);}
            }
            
            break;
            
          case CM_COMMTYPE2://二类商品
        
            lcount=0;            
            
            for(int i = 0;i < this.VCommTwo.size(); i++){
            	
            	this.comm2=(CommTwo)this.VCommTwo.get(i);
            	lcount=this.comm2.getCount();
            	if (this.comm2.getBatchID()==ST_BarCode){
            		if ((lcount-i_Count)>=0){
            			this.comm2.setCount(lcount-i_Count);
            			this.VCommTwo.set(i,this.comm2);
            			break;
            			}
            		else{
            			this.comm2.setCount(0);
            			this.VCommTwo.set(i,this.comm2);
            			i_Count=i_Count-lcount;}
            		}	
            	else{
            	    return CM_NOFIND;} 		
            }
            
            break;
          
          
          
          
          
          
          case CM_COMMTYPE3://三类商品
            
             lcount=0;            
            
            for(int i = 0;i < this.VCommThr.size(); i++){
            	
            	this.comm3=(CommThr)this.VCommThr.get(i);
            	lcount=this.comm3.getCount();
            	if (this.comm3.getBarCode()==ST_BarCode){
            		if ((lcount-i_Count)>=0){
            			this.comm3.setCount(lcount-i_Count);
            			this.VCommThr.set(i,this.comm3);
            			break;
            			}
            		else{
            			this.comm3.setCount(0);
            			this.VCommThr.set(i,this.comm3);
            			i_Count=i_Count-lcount;}
            		}	
            	else{
            	    return CM_NOFIND;} 		
            }
            
            break;
          
          
          
          
          
          
          case CM_COMMTYPE4://四类商品（服务类）
            lcount=0;            
            for(int i = 0;i < this.VCommService.size(); i++){        	
            	this.comm4=(CommService)this.VCommService.get(i);
            	lcount=this.comm4.getCount();
            	if (this.comm4.getBarCode()==ST_BarCode){
            		if ((lcount-i_Count)>=0){
            			this.comm4.setCount(lcount-i_Count);
            			this.VCommService.set(i,this.comm4);
            			break;
            			}
            		else{
            			this.comm4.setCount(0);
            			this.VCommService.set(i,this.comm4);
            			i_Count=i_Count-lcount;}
            		}	
            	else{
            	    return CM_NOFIND;} 		
            }
            break;        
         
         
         
          default:
            break;
        }
        return CM_OK;
  }
  





  public int AddinByBarCode(CMData data,String ST_BarCode,
  		int i_Count,Float F_input,String ST_input,Vector v_input)
  {
    if(ST_BarCode == null) return CM_IDEMPTY;      
    if(ST_BarCode.trim() == "") return CM_IDEMPTY; 
    
    //Get CommName and CommType
   
    String ST_Sql = "SELECT MODEL_CODE,MODEL_NAME,MODEL_TYPE FROM V_ALL_GOODS WHERE "+
    "CODE = '" + ST_BarCode + "'";
    
    String ST_ModelCode,ST_ModelName,ST_CommType;
   
    int i_CommType;
       
    ResultSet   resSet;
    try{        
        resSet = data.DBSelect(ST_Sql);        
        if(resSet==null) return CM_DBERROR;        
        if(!resSet.next()){
          return CM_NOTFIND;
        }
        ST_ModelCode  = resSet.getString("MODEL_CODE");        
        ST_ModelName  = resSet.getString("MODEL_NAME");        
        ST_CommType   = resSet.getString("MODEL_TYPE");
       }        
    catch (SQLException e)
     	{
        //加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
        //CM_ERRORMSG = CM_GetMessage(ERROR_ID);
       	return CM_ERROR;
      	}    
        
        
        //测试其商品类型
      if(ST_CommType.equals(CM_ST_COMTYPE1)) i_CommType = CM_COMMTYPE1;
        else if(ST_CommType.equals(CM_ST_COMTYPE2)) i_CommType = CM_COMMTYPE2;
          else if(ST_CommType.equals(CM_ST_COMTYPE3)) i_CommType = CM_COMMTYPE3;
            else if(ST_CommType.equals(CM_ST_COMTYPE4)) i_CommType = CM_COMMTYPE4;//服务类商品
              else return CM_SYSERROR;
                
      switch(i_CommType){
         case CM_COMMTYPE1://一类商品
           CM_Log("CM_COMMTYPE1:"+CM_COMMTYPE1);
           Long L_BarCode;
					 String ST_LastCode;
					 String ST_FirstCode;
           
           for(int i = 0;i < i_Count; i++){
           this.comm1 = new CommOne();	
           if (ST_BarCode.length()>CM_RIGHTLEN){          
							 ST_FirstCode = ST_BarCode.substring(0,ST_BarCode.length()-CM_RIGHTLEN);
							 ST_LastCode = subStringFromEnd(ST_BarCode,CM_RIGHTLEN);
							 CM_Log("1="+ST_FirstCode+"2="+ST_LastCode);
							 try{
							 	//update by Chuaquan at 20020925 for CDMA serial no 
							 	try {
							    L_BarCode = new Long(ST_LastCode);
							    if (i==0){
								     //ST_BarCode = Long.toString(L_BarCode.longValue());
								     ST_BarCode = ST_BarCode;
								  }else{   
								     //ST_BarCode = ST_FirstCode + Long.toString(L_BarCode.longValue() + 1);
								     ST_BarCode = ST_FirstCode + StringFull(Long.toString(L_BarCode.longValue() + 1),CM_RIGHTLEN,"0");
								  }
								}catch(NumberFormatException ee) {
						  			ST_BarCode = ST_BarCode ;
						  			//L_BarCode = 
						  			if(i!=0){
						  				return CM_SYSERROR;
						  			}
						  	
								  }
							 }
							 catch(Exception e) {
						  	  return CM_SYSERROR;
							 }    
					 }else{
					     if (i_Count==1){
					     	  ST_BarCode = ST_BarCode;
					     }
					     else{ 
					        return CM_SYSERROR;
					     }
           }

           this.comm1.setBarCode(ST_BarCode);
	       	 this.comm1.setModelCode(ST_ModelCode);
           this.comm1.setModelName(ST_ModelName);
           this.comm1.F_Data = F_input;
           this.comm1.setQty(new Long(1));
           this.comm1.ST_Data = ST_input;
           this.comm1.V_Data = v_input;
           addCommOne(this.comm1);
          }
          
          
           break;
         case CM_COMMTYPE2://二类商品
         	 comm2=new CommTwo();
           this.comm2.setBatchID(ST_BarCode);
           this.comm2.setModelCode(ST_ModelCode);
           this.comm2.setModelName(ST_ModelName);
           this.comm2.setCount(i_Count);
           this.comm2.setQty(new Long(i_Count));
           CM_Log("i_Count is:"+i_Count);
           this.comm2.ST_Data = ST_input;
           CM_Log("ST_Input is:"+ST_input);
           this.comm2.F_Data = F_input;
           CM_Log("F_Input is:"+F_input);
           this.comm2.V_Data = v_input;
           addCommTwo(this.comm2);
           break;
         case CM_COMMTYPE3://三类商品
         		comm3=new CommThr();
           this.comm3.setBarCode(ST_BarCode);
           this.comm3.setModelCode(ST_ModelCode);
           this.comm3.setModelName(ST_ModelName);
           this.comm3.setCount(i_Count);
           this.comm3.setQty(new Long(i_Count));
           this.comm3.ST_Data = ST_input;
           this.comm3.F_Data = F_input;
           this.comm3.V_Data = v_input;
           addCommThr(this.comm3);
           break;
      	case CM_COMMTYPE4://四类商品（服务类）
      			comm4=new CommService();
           this.comm4.setBarCode(ST_BarCode);
           this.comm4.setModelCode(ST_ModelCode);
           this.comm4.setModelName(ST_ModelName);
           this.comm4.setCount(i_Count);
           this.comm4.ST_Data = ST_input;
           this.comm4.F_Data = F_input;
           this.comm4.V_Data = v_input;
           addCommService(this.comm4);
           break;        
      default:
      	return CM_SYSERROR;
   
    }
    return CM_OK;
  } 
   







//=============================================================================
//Name:     AddInByModelCode(CMData data,String ST_ModelCode,int i_Count)
//Author: LiangChenGuo
//Date:   2001-03-16
//Discribtion:
//      用户LOGOUT的记录保存.
//ReturnValue:CM_OK---------successful
//      CM_TYPEONE------Add Comm is Type I
//      CM_TYPETWO------Add Comm is Type II
//      CM_TYPETHREE----Add Comm is TYPE III
//      CM_ERROR--------System ERROR
//      CM_NOTFIND------Can not find this Actor
//      CM_COUNTERROR---Type I but count >1
//warnning:Everyone before use  CMData must call this method  
//==============================================================================  
  public int AddinByModelCode(CMData data,String ST_ModelCode,int i_Count){
    
    if(ST_ModelCode == null || ST_ModelCode.trim()=="")  return CM_IDEMPTY;
      
    //Get CommName and CommType
    String ST_Sql = "SELECT CODE,MODEL_NAME,MODEL_TYPE FROM v_all_goods WHERE "+
    "MODEL_CODE = '" + ST_ModelCode + "'";
    String ST_ModelName,ST_CommType,ST_BarCode;
    int i_CommType;
    ResultSet   resSet;
    try{
        resSet = data.DBSelect(ST_Sql);
        if(resSet==null) return CM_DBERROR;
        if(!resSet.next()){
          return CM_NOTFIND;
        }
        ST_ModelName  = resSet.getString("MODEL_NAME");
        ST_CommType   = resSet.getString("MODEL_TYPE");
        ST_BarCode    = resSet.getString("CODE");
     
    }
    catch (SQLException e)
    {
      //加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
      //CM_ERRORMSG = CM_GetMessage(ERROR_ID);
      return CM_ERROR;
    }
    
    
    //测试其商品类型
    if(ST_CommType.equals(CM_ST_COMTYPE1))
      i_CommType = CM_COMMTYPE1;
      else if(ST_CommType.equals(CM_ST_COMTYPE2))
        i_CommType = CM_COMMTYPE2;
        else if(ST_CommType.equals(CM_ST_COMTYPE3))
          i_CommType = CM_COMMTYPE3;
          else if(ST_CommType.equals(CM_ST_COMTYPE4))
            i_CommType = CM_COMMTYPE4;//服务类商品
            else
              return CM_SYSERROR;
    
    switch(i_CommType){
      case CM_COMMTYPE1://一类商品
        for(int i = 0;i < i_Count; i++){
        	this.comm1=new CommOne();
        	this.comm1.setBarCode(ST_BarCode);
          this.comm1.setModelCode(ST_ModelCode);
          this.comm1.setModelName(ST_ModelName);
          this.comm1.setQty(new Long(1));
          addCommOne(this.comm1);
        }
        break;
      case CM_COMMTYPE2://二类商品
        this.comm2=new CommTwo();
        this.comm2.setBatchID(ST_BarCode);
        this.comm2.setModelCode(ST_ModelCode);
        this.comm2.setModelName(ST_ModelName);
        this.comm2.setQty(new Long(i_Count));
        this.comm2.setCount(i_Count);
        addCommTwo(this.comm2);
        break;
      case CM_COMMTYPE3://三类商品
        this.comm3=new CommThr();
        this.comm3.setModelCode(ST_ModelCode);
        this.comm3.setModelName(ST_ModelName);
        this.comm3.setQty(new Long(i_Count));
        this.comm3.setCount(i_Count);
        addCommThr(this.comm3);
        break;
      case CM_COMMTYPE4://四类商品（服务类）
        this.comm4.setModelCode(ST_ModelCode);
        this.comm4.setModelName(ST_ModelName);
        this.comm4.setCount(i_Count);
        addCommService(this.comm4);
        break;        
      default:
        break;
    }
    return CM_OK;
  }

//AddinByModelCode
public int AddinByModelCode(CMData data,String ST_ModelCode,
		int i_Count,Float F_Input){
    
    if(ST_ModelCode == null || ST_ModelCode.trim()=="")  return CM_IDEMPTY;
      
    //Get CommName and CommType
    String ST_Sql = "SELECT MODEL_NAME,MODEL_TYPE FROM v_all_goods WHERE "+
    "MODEL_CODE = '" + ST_ModelCode + "'";
    String ST_ModelName,ST_CommType;
    int i_CommType;
    ResultSet   resSet;
    try{
        resSet = data.DBSelect(ST_Sql);
        if(resSet==null) return CM_DBERROR;
        if(!resSet.next()){
          return CM_NOTFIND;
        }
        ST_ModelName  = resSet.getString("MODEL_NAME");
        ST_CommType   = resSet.getString("MODEL_TYPE");
      
     
    }
    catch (SQLException e)
    {
      //加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
      //CM_ERRORMSG = CM_GetMessage(ERROR_ID);
      return CM_ERROR;
    }
    
    
    //测试其商品类型
    if(ST_CommType.equals(CM_ST_COMTYPE1))
      i_CommType = CM_COMMTYPE1;
      else if(ST_CommType.equals(CM_ST_COMTYPE2))
        i_CommType = CM_COMMTYPE2;
        else if(ST_CommType.equals(CM_ST_COMTYPE3))
          i_CommType = CM_COMMTYPE3;
          else if(ST_CommType.equals(CM_ST_COMTYPE4))
            i_CommType = CM_COMMTYPE4;//服务类商品
            else
              return CM_SYSERROR;
    
    switch(i_CommType){
      case CM_COMMTYPE1://一类商品
        for(int i = 0;i < i_Count; i++){
          this.comm1.setModelCode(ST_ModelCode);
          this.comm1.setModelName(ST_ModelName);
          this.comm1.F_Data = F_Input;
          addCommOne(this.comm1);
        }
        break;
      case CM_COMMTYPE2://二类商品
        this.comm2.setModelCode(ST_ModelCode);
        this.comm2.setModelName(ST_ModelName);
        this.comm2.setCount(i_Count);
        this.comm2.F_Data = F_Input;
        addCommTwo(this.comm2);
        break;
      case CM_COMMTYPE3://三类商品
        this.comm3.setModelCode(ST_ModelCode);
        this.comm3.setModelName(ST_ModelName);
        this.comm3.setCount(i_Count);
        this.comm3.F_Data = F_Input;
        addCommThr(this.comm3);
        break;
      case CM_COMMTYPE4://四类商品（服务类）
        this.comm4.setModelCode(ST_ModelCode);
        this.comm4.setModelName(ST_ModelName);
        this.comm4.setCount(i_Count);
        this.comm4.F_Data = F_Input;
        addCommService(this.comm4);
        break;        
      default:
        break;
    }
    return CM_OK;
  }









  public int RemoveByModelCode(CMData data,String ST_ModelCode,int i_Count){
    
    if(ST_ModelCode == null || ST_ModelCode.trim()=="") return CM_IDEMPTY;    

      
    
    
    //Get CommName and CommType
    String ST_Sql = "SELECT MODEL_NAME,MODEL_TYPE FROM v_all_goods WHERE "+
    "MODEL_CODE = '" + ST_ModelCode + "'";    
    String ST_ModelName,ST_CommType;
    int i_CommType;
    ResultSet   resSet;
    try{
        resSet = data.DBSelect(ST_Sql);
        if(resSet==null) return CM_DBERROR;
        if(!resSet.next())       return CM_NOTFIND;
        ST_ModelName  = resSet.getString("MODEL_NAME");
        ST_CommType   = resSet.getString("MODEL_TYPE");
      
    	}
    catch (SQLException e)
   		{
      		//加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
      		//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
      		return CM_ERROR;
    	}
    
    
    
    
    //测试其商品类型
    if(ST_CommType.equals(CM_ST_COMTYPE1))
      i_CommType = CM_COMMTYPE1;
      else if(ST_CommType.equals(CM_ST_COMTYPE2))
        i_CommType = CM_COMMTYPE2;
        else if(ST_CommType.equals(CM_ST_COMTYPE3))
          i_CommType = CM_COMMTYPE3;
          else if(ST_CommType.equals(CM_ST_COMTYPE4))
            i_CommType = CM_COMMTYPE4;//服务类商品
            else
              return CM_SYSERROR;
    
    
    
    
    
    
    switch(i_CommType){
    	    	
      case CM_COMMTYPE1://一类商品
		int i_comm;
    	int icount=0;
		
		this.comm1.setModelCode(ST_ModelCode);
        this.comm1.setModelName(ST_ModelName);                
                
        i_comm=-1;        
        for(int i = 0;i < this.VCommOne.size(); i++){                      
            i_comm=this.VCommOne.indexOf(this.comm1,i_comm+1);
            if (i_comm==-1) return CM_NOFIND;
            icount=icount+1;            
        }
          
        
        if (i_Count>icount) return CM_TOOBIG;
                
        i_comm=0;        
        for(int i = 0;i < i_Count; i++){            
            i_comm=this.VCommOne.indexOf(this.comm1,i_comm);            
            if (i_comm==-1){ 
            return CM_NOFIND;}
            else{           	
            this.VCommOne.removeElementAt(i_comm);}
        }
        
        break;
        
     
     
     
     
     
     
     
      case CM_COMMTYPE2://二类商品
        
        lcount=0;            
        
        for(int i = 0;i < this.VCommTwo.size(); i++){
        	
        	this.comm2=(CommTwo)this.VCommTwo.get(i);
        	lcount=this.comm2.getCount();
        	if (this.comm2.getModelCode()==ST_ModelCode){
        		if ((lcount-i_Count)>=0){
        			this.comm2.setCount(lcount-i_Count);
        			this.VCommTwo.set(i,this.comm2);
        			break;
        			}
        		else{
        			this.comm2.setCount(0);
        			this.VCommTwo.set(i,this.comm2);
        			i_Count=i_Count-lcount;}
        		}	
        	else{
        	    return CM_NOFIND;} 		
        }
        
        break;
      
      
      
      
      
      
      case CM_COMMTYPE3://三类商品
        
        lcount=0;            
        
        for(int i = 0;i < this.VCommThr.size(); i++){
        	
        	this.comm3=(CommThr)this.VCommThr.get(i);
        	lcount=this.comm3.getCount();
        	if (this.comm3.getModelCode()==ST_ModelCode){
        		if ((lcount-i_Count)>=0){
        			this.comm3.setCount(lcount-i_Count);
        			this.VCommThr.set(i,this.comm3);
        			break;
        			}
        		else{
        			this.comm3.setCount(0);
        			this.VCommThr.set(i,this.comm3);
        			i_Count=i_Count-lcount;}
        		}	
        	else{
        	    return CM_NOFIND;} 		
        }
        
        break;
      
      
      
      
      
      
      case CM_COMMTYPE4://四类商品（服务类）
        lcount=0;            
        for(int i = 0;i < this.VCommService.size(); i++){        	
        	this.comm4=(CommService)this.VCommService.get(i);
        	lcount=this.comm4.getCount();
        	if (this.comm4.getModelCode()==ST_ModelCode){
        		if ((lcount-i_Count)>=0){
        			this.comm4.setCount(lcount-i_Count);
        			this.VCommService.set(i,this.comm4);
        			break;
        			}
        		else{
        			this.comm4.setCount(0);
        			this.VCommService.set(i,this.comm4);
        			i_Count=i_Count-lcount;}
        		}	
        	else{
        	    return CM_NOFIND;} 		
        }
        break;        
     
     
     
      default:
        break;
    }
    return CM_OK;
  }













//=============================================================================
//Name:     getSumByModelCode(String ModelCode)
//Author: LiangChenGuo
//Date:   2001-03-16
//Discribtion:
//      取得某一种商品的总数（主要用于一类与二类商品）.
//ReturnValue:<0:Error
//==============================================================================  
  public int getSumByModelCode(CMData data,String ST_ModelCode){
  	
      if(ST_ModelCode == null || ST_ModelCode.trim()=="") return CM_IDEMPTY;    
       
      
      
      //Get CommName and CommType
      String ST_Sql = "SELECT MODEL_NAME,MODEL_TYPE FROM v_all_goods WHERE "+
      "MODEL_CODE = '" + ST_ModelCode + "'";    
      String ST_ModelName,ST_CommType;
      int i_CommType;
      ResultSet   resSet;
      try{
          resSet = data.DBSelect(ST_Sql);
          if(resSet==null) return CM_DBERROR;
          if(!resSet.next()) return CM_NOTFIND;
          ST_ModelName  = resSet.getString("MODEL_NAME");
          ST_CommType   = resSet.getString("MODEL_TYPE");
        
      	}
      catch (SQLException e)
     		{
        		//加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
        		//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
        		return CM_ERROR;
      	}
      if(ST_CommType.equals(CM_ST_COMTYPE1))        i_CommType = CM_COMMTYPE1;
        else if(ST_CommType.equals(CM_ST_COMTYPE2))          i_CommType = CM_COMMTYPE2;
          else if(ST_CommType.equals(CM_ST_COMTYPE3))            i_CommType = CM_COMMTYPE3;
            else if(ST_CommType.equals(CM_ST_COMTYPE4))              i_CommType = CM_COMMTYPE4;//服务类商品
              else                return CM_SYSERROR;
      return getSumByModelCode(ST_ModelCode,i_CommType);
                    
  }      
//=============================================================================
//Name:     getSumByModelCode(String ModelCode)
//Author: LiangChenGuo
//Date:   2001-03-16
//Discribtion:
//      取得某一种商品的总数（主要用于一类与二类商品）.
//ReturnValue:<0:Error
//==============================================================================  
         
	public int getSumByModelCode(String ST_ModelCode,int i_ModelType)
	{
		   int i_sum = 0;
		    //测试其商品类型
       switch(i_ModelType){
    	    	
          case CM_COMMTYPE1://一类商品
			   	  for(int i = 0;i < this.VCommOne.size(); i++){                 
        	                                                                 
                	this.comm1=(CommOne)this.VCommOne.get(i);
                	if (this.comm1.getModelCode()==ST_ModelCode){             
                		i_sum=i_sum+1;                		              
                		}	                                                  
                	else{                                                     
                	    CM_Log("this not is"+ST_ModelCode);} 		          
               }                                                             
                                                              
               break;                                                        
               //return i_sum;  
         case CM_COMMTYPE2://二类商品
     	      lcount=0;
     	                                
     	                                                                 
     	      for(int i = 0;i < this.VCommTwo.size(); i++){              
              	                                                       
     	      	this.comm2=(CommTwo)this.VCommTwo.get(i);                       
     	      	lcount=this.comm2.getCount();                          
              	if (this.comm2.getModelCode()==ST_ModelCode){          
            		i_sum=i_sum+lcount;                      
              		}	                                               
              	else{                                                  
              	    CM_Log("this not is"+ST_ModelCode);} 		                           
              }                                                          
             
              break;
             // return i_sum;                                                     
         case CM_COMMTYPE3://三类商品
     	      lcount=0;
     	                                          
     	                                                                 
     	      for(int i = 0;i < this.VCommThr.size(); i++){              
              	                                                       
     	      	this.comm3=(CommThr)this.VCommThr.get(i);                       
     	      	lcount=this.comm3.getCount();                          
              	if (this.comm3.getModelCode()==ST_ModelCode){          
            		i_sum=i_sum+lcount;                      
              		}	                                               
              	else{                                                  
              	    CM_Log("this not is"+ST_ModelCode);} 		                           
              }                                                          
                                                                       
              break;
             // return i_sum;                  
            
         case CM_COMMTYPE4://四类商品
     	      lcount=0;
     	                                             
     	                                                                 
     	      for(int i = 0;i < this.VCommService.size(); i++){              
              	                                                       
     	      	this.comm4=(CommService)this.VCommService.get(i);                       
     	      	lcount=this.comm4.getCount();                          
             	if (this.comm4.getModelCode()==ST_ModelCode){          
            		i_sum=i_sum+lcount;                      
              		}	                                               
              	else{                                                  
              	    CM_Log("this not is"+ST_ModelCode);} 		                           
              }                                                          
                                                                       
              break;
             // return i_sum; 
         default:                       
         break;           
        }
  return i_sum;
	}









  
//=============================================================================
//Name:     getSumByBarCode(String BarCode)
//Author: LiangChenGuo
//Date:   2001-03-16
//Discribtion:
//      取得某一种商品的总数（主要用于一类与二类商品）.
//ReturnValue:<0:Error
//warnning:Everyone before use  CMData must call this method  
//==============================================================================  
  public int getSumByBarCode(CMData data,String ST_BarCode){
     
      if(ST_BarCode == null || ST_BarCode.trim()=="") return CM_IDEMPTY;    
        
     //Get CommName and CommType
   
    String ST_Sql = "SELECT MODEL_CODE,MODEL_NAME,MODEL_TYPE FROM v_all_goods  WHERE "+
    "CODE = '" + ST_BarCode + "'";
    
    String ST_ModelCode,ST_ModelName,ST_CommType;
   
    int i_CommType;
   
    ResultSet   resSet;
      
    try{        
        
        resSet = data.DBSelect(ST_Sql);        
        
        if(resSet==null) return CM_DBERROR;        
        
        if(!resSet.next()){
          return CM_NOTFIND;
        }
        
        ST_ModelCode  = resSet.getString("MODEL_CODE"); 
        ST_ModelName  = resSet.getString("MODEL_NAME");        
        ST_CommType   = resSet.getString("MODEL_TYPE");
        }        
    catch (SQLException e)
     	{
        //加入共通函数CM_GetMsg(),及CM_ERRORMSG后取消注示
       	//CM_ERRORMSG = CM_GetMessage(ERROR_ID);
       	return CM_ERROR;
      	}    
                
        
        //测试其商品类型
      if(ST_CommType.equals(CM_ST_COMTYPE1))        i_CommType = CM_COMMTYPE1;
        else if(ST_CommType.equals(CM_ST_COMTYPE2))          i_CommType = CM_COMMTYPE2;
          else if(ST_CommType.equals(CM_ST_COMTYPE3))            i_CommType = CM_COMMTYPE3;
            else if(ST_CommType.equals(CM_ST_COMTYPE4))              i_CommType = CM_COMMTYPE4;//服务类商品
              else  return CM_SYSERROR;
                
                
       switch(i_CommType){
    	    	
          case CM_COMMTYPE1://一类商品
			   
			   i_sum=0;                                               
				      	                                                     
        	   for(int i = 0;i < this.VCommOne.size(); i++){                 
        	                                                                 
                	this.comm1=(CommOne)this.VCommOne.get(i);
                	if (this.comm1.getBarCode()==ST_BarCode){             
                		i_sum=i_sum+1;                		              
                		}	                                                  
                	else{                                                     
                	    CM_Log("this not is"+ST_BarCode);} 		          
               }                                                             
                                                           
               break;
               //return i_sum;                                                           
                
         case CM_COMMTYPE2://二类商品
     	       lcount=0;
     	                                            
     	                                                                 
     	      for(int i = 0;i < this.VCommTwo.size(); i++){              
              	                                                       
     	      	this.comm2=(CommTwo)this.VCommTwo.get(i);                       
     	      	lcount=this.comm2.getCount();                          
              	if (this.comm2.getBatchID()==ST_BarCode){          
            		i_sum=i_sum+lcount;                      
              		}	                                               
              	else{                                                  
              	    CM_Log("this not is"+ST_BarCode);} 		                           
              }                                                          
                                                                        
              break;
              //return i_sum;                                                      
         case CM_COMMTYPE3://三类商品
     	      lcount=0;
     	                                          
     	                                                                 
     	      for(int i = 0;i < this.VCommThr.size(); i++){              
              	                                                       
     	      	this.comm3=(CommThr)this.VCommThr.get(i);                       
     	      	lcount=this.comm3.getCount();                          
              	if (this.comm3.getBarCode()==ST_BarCode){          
            		i_sum=i_sum+lcount;                      
              		}	                                               
              	else{                                                  
              	    CM_Log("this not is"+ST_BarCode);} 		                           
              }                                                          
                                                                        
              break;
              //return i_sum;                 
            
         case CM_COMMTYPE4://四类商品
     	      lcount=0;
     	      
     	                                                                 
     	      for(int i = 0;i < this.VCommService.size(); i++){              
              	                                                       
     	      	this.comm4=(CommService)this.VCommService.get(i);                       
     	      	lcount=this.comm4.getCount();                          
              	if (this.comm4.getBarCode()==ST_BarCode){          
            		i_sum=i_sum+lcount;                      
              		}	                                               
              	else{                                                  
              	    CM_Log("this not is"+ST_BarCode);} 		                           
              }                                                          
                                                                     
              break;
             // return i_sum;    
         default:                       
         break;           
        }
  return i_sum;              
  }
  










 
//=============================================================================
//Name:     getAllModel(CMData data)
//Author: LiangChenGuo
//Date:   2001-03-16
//Discribtion:
//      取得集合中的所有商品类型及数量
//ReturnValue:Vector (String )-----All ModelCode and Count In this Set
//      Null---------Error
//warnning:Everyone before use  CMData must call this method  
//==============================================================================  
 public Hashtable getAllModel(){
  	 
  	 Hashtable Hs_All = new Hashtable();
     
  
     String Name ;    
     Integer Count=new Integer(0);
     Integer Count1=new Integer(0);
     
   
        
   CM_Log("CommOne Count:" + this.VCommOne.size());          
   CM_Log("CommTwo Count:" + this.VCommTwo.size());
   CM_Log("CommThr Count:" + this.VCommThr.size());
	 for(int i = 0;i < this.VCommOne.size(); i++){      	                                                     
       
       
        this.comm1=(CommOne)this.VCommOne.get(i);
        Name=this.comm1.getModelCode();
        Count=new Integer(this.comm1.getCount());
        if (Hs_All.containsKey(Name)){
        	Count1=(Integer)Hs_All.get(Name);
        	int icount=0;
        	icount=(Count.intValue()+Count1.intValue());
        	Count=new Integer(icount);
        	Hs_All.put(Name,Count);}
        else{
        	Hs_All.put(Name,Count);}
      }
        
     
     for(int i = 0;i < this.VCommTwo.size(); i++){      	                                                     
     	this.comm2=(CommTwo)this.VCommTwo.get(i);
        Name=this.comm2.getModelCode();
        Count=new Integer(this.comm2.getCount());
        if (Hs_All.containsKey(Name)){
        	Count1=(Integer)Hs_All.get(Name);
        	int icount=0;
        	icount=(Count.intValue()+Count1.intValue());
        	Count=new Integer(icount);
        	Hs_All.put(Name,Count);}
        else{
        	Hs_All.put(Name,Count);}
      }
     
    for(int i = 0;i < this.VCommThr.size(); i++){      	                                                     
        this.comm3=(CommThr)this.VCommThr.get(i);
        Name=this.comm3.getModelCode();
        Count=new Integer(this.comm3.getCount());
        if (Hs_All.containsKey(Name)){
        	Count1=(Integer)Hs_All.get(Name);
        	int icount=0;
        	icount=(Count.intValue()+Count1.intValue());
        	Count=new Integer(icount);
        	Hs_All.put(Name,Count);}
        else{
        	Hs_All.put(Name,Count);}
    }                              
           
  	
  	for(int i = 0;i < this.VCommService.size(); i++){      	                                                     
        this.comm4=(CommService)this.VCommService.get(i);
        Name=this.comm4.getModelCode();
        Count=new Integer(this.comm4.getCount());
        if (Hs_All.containsKey(Name)){
        	Count1=(Integer)Hs_All.get(Name);
        	int icount=0;
        	icount=(Count.intValue()+Count1.intValue());
        	Count=new Integer(icount);
        	Hs_All.put(Name,Count);}
        else{
        	Hs_All.put(Name,Count);}	
    } 
  	return Hs_All;                                                        
   }
//=============================================================================
//Name:     hasThisBarCode(CMData data)
//Author: Leon shi
//Date:   2001-04-10
//Discribtion:
//      
//ReturnValue:true--------this barcode in this commset
//      			false-------this barcode not in this commset
//==============================================================================  

   public boolean hasThisBarCode(String ST_InBarCode)
   {
			// find in CommOne 
			CommOne comm1;
			for(int i = 0;i < this.VCommOne.size(); i++)
			{
				comm1 = new CommOne();
				comm1 = (CommOne)this.VCommOne.elementAt(i);
				if(comm1.getBarCode().equals(ST_InBarCode)) return true;
			}
			
			//find in CommTwo
			CommTwo comm2;
			for(int i = 0;i < this.VCommTwo.size(); i++)
			{
				comm2 = new CommTwo();
				comm2 = (CommTwo)this.VCommTwo.elementAt(i);
				if(comm2.getBatchID().equals(ST_InBarCode)) return true;
			}
			//find in CommThr
			CommThr comm3;
			for(int i = 0;i < this.VCommThr.size(); i++)
			{
				comm3 = new CommThr();
				comm3 = (CommThr)this.VCommThr.elementAt(i);
				if(comm3.getBarCode().equals(ST_InBarCode)) return true;
			}
			//find in CommService
			CommService comm4;
			for(int i = 0;i < this.VCommService.size(); i++)
			{
				comm4 = new CommService();
				comm4 = (CommService)this.VCommService.elementAt(i);
				if(comm4.getBarCode().equals(ST_InBarCode)) return true;
			}
			return false;
   }
   
//=============================================================================
//Name:     sortVCommOne(CMData data)
//Author: Leon shi
//Date:   2001-04-10
//Discribtion:排序CommOne
//ReturnValue:true--------this barcode in this commset
//      			false-------this barcode not in this commset
//==============================================================================  
   public int sortVCommOne()
   {
		  Vector	V_CommNew = new Vector();	//商品集NEW
		  Vector	V_CommOld = new Vector();	//商品集OLD
   		CommOne comm1,comm2;
   		String ST_ModelCode1;
   		   V_CommOld = (Vector)VCommOne.clone();
      	 //循环复制
      	 /*
      	 for (int i=0;i<this.VCommOne.size(); i++)
      	 {
      	 	  comm1 = new CommOne();
      	 	  comm1 = (CommOne)this.VCommOne.elementAt(i);
      	 	  V_CommOld.addElement(comm1);
      	 }	
      	 */
      	 //1111111111
         for (int i=0;i<this.VCommOne.size(); i++)
         {
           comm1 = (CommOne)this.VCommOne.elementAt(i);
           ST_ModelCode1 = comm1.getModelCode();
           //2222222222
           for (int j=0;j<V_CommOld.size(); j++)
           {
           	 comm2 = new CommOne();
             comm2 = (CommOne)V_CommOld.elementAt(j);
             if(ST_ModelCode1.equals(comm2.getModelCode()))
             {
                V_CommNew.addElement(comm2);
                V_CommOld.removeElementAt(j);
             }   
           } //End For j             
         }//End for i	  
         //Replace the VCommOne to Sorted One
         this.VCommOne = new Vector();
         VCommOne = (Vector)V_CommNew.clone();
         return CM_OK;
   }     
   
//=============================================================================
//Name:     getVCommOne(CMData data,ST_ModelCode)
//Author: Leon shi
//Date:   2001-04-10
//Discribtion:通过ModelCode取CommOne
//ReturnValue:true--------this barcode in this commset
//      			false-------this barcode not in this commset
//==============================================================================  
   public int getVCommOne(CMData data,String ST_ModelCode)
   {
   		String ST_ModelCode1;
   		String ST_BarCode1;
   		CommOne comm1;
      //1111111111
      this.VGoodsFirst = new Vector();      
      for (int i=0;i<this.VCommOne.size(); i++)
      {
         comm1 = (CommOne)this.VCommOne.elementAt(i);
         ST_ModelCode1 = comm1.getModelCode();
         CM_Log("ST_ModelCode="+ST_ModelCode1+"<--->"+ST_ModelCode1);
        // ST_ModelCode1 = this.VCommOne.getModelCode();
         if(ST_ModelCode.equals(comm1.getModelCode()))
         {
         	 ST_BarCode1 = comm1.getBarCode();
         	 CM_Log("Add VGoodsFirst BarCode="+ST_BarCode1);
         	 this.VGoodsFirst.addElement(ST_BarCode1);
         }//End if
      }//End for i	  

         return CM_OK;
   } 
   
//=============================================================================
//Name:   getVCommOneSort()
//Author: WangYue
//Date:   2001-04-27
//Discribtion:按Modelcode,qty 统计 CommOne
//ReturnValue:Vector--------VCommOneModel
//==============================================================================  
   public Vector getVCommOneSort(Vector V_InCommOne)
   {
		  Vector	V_CommNew = new Vector();	//商品集NEW
		  Vector	V_CommOld = new Vector();	//商品集OLD
		  Vector	VCommOneModel = new Vector();	//一类商品统计
		  
   		CommOne comm1,comm2,comm3,comm11;
   		String ST_ModelCode,ST_ModelCode1,ST_BarCode,ST_ModelName;
   		String ST_BarCode11,ST_ModelCode11,ST_ModelName11;
      Long L_Qty;
      Long L_Qty11;
   		long l_Qty = 0;
   		
   		V_CommOld = (Vector)V_InCommOne.clone();

      //1111111111
      for (int i=0;i<V_InCommOne.size(); i++)
      {
         
         comm1 = (CommOne)V_InCommOne.elementAt(i);
         ST_ModelCode1 = comm1.getModelCode();
         //2222222222
         for (int j=0;j<V_CommOld.size(); j++)
         {
           	 comm2 = new CommOne();
             comm2 = (CommOne)V_CommOld.elementAt(j);
             if(ST_ModelCode1.equals(comm2.getModelCode()))
             {
                V_CommNew.addElement(comm2);
                V_CommOld.removeElementAt(j);

                l_Qty = l_Qty + 1;
                CM_Log("CommSet:ModelCode==>"+ST_ModelCode1);
                j=0;
             }   
             
             
         } //End For j             
         //comm3 = new CommOne();               
         //comm3.setModelCode(ST_ModelCode1);
         //comm3.setQty(new Long(l_Qty));
         //VCommOneModel.addElement(comm3); 
      }//End for i	  
       //Replace the VCommOne to Sorted One
      
      //=================LOG=====稳定后可屏蔽
      for (int t=1;t<V_CommNew.size(); t++)
      {
      	CommOne test =  new CommOne();
      	test = (CommOne)V_CommNew.elementAt(t);
      	String test_modelcode = test.getModelCode();
      	CM_Log("CommSet:ModelCode==>list--"+test_modelcode);
      }	
      //=================
       
      //this.VCommOne=new Vector(); 
      comm11 = new CommOne();
      comm11 = (CommOne)V_CommNew.elementAt(0);
      ST_BarCode = comm11.getBarCode();
      ST_ModelCode = comm11.getModelCode();
      ST_ModelName = comm11.getModelName();
      L_Qty = new Long(1); 
            
      comm2 = new CommOne();
      comm2.setBarCode(ST_BarCode);           
      comm2.setModelCode(ST_ModelCode);
      comm2.setModelName(ST_ModelName);         
      comm2.setQty(L_Qty);            

      for (int i=1;i<V_CommNew.size(); i++)
      {   
      	  //CM_Log("i="+i);
		      comm11 = new CommOne();
		      comm11 = (CommOne)V_CommNew.elementAt(i);
		      ST_BarCode11 = comm11.getBarCode();
		      ST_ModelCode11 = comm11.getModelCode();
		      ST_ModelName11 = comm11.getModelName();
		      L_Qty11 = new Long(comm11.getCount());
		      
		      CM_Log("CommSet:ModelCode==>11--"+ST_ModelCode+"--22--"+ST_ModelCode11);
		      if(ST_ModelCode.equals(ST_ModelCode11))
		      {
		      	 L_Qty = new Long(L_Qty.longValue() + L_Qty11.longValue());
             comm2 = new CommOne();
		         comm2.setBarCode(ST_BarCode);           
		         comm2.setModelCode(ST_ModelCode);
		         comm2.setModelName(ST_ModelName);         
		         comm2.setQty(L_Qty);            
		         CM_Log("i="+i+"---Qty:"+L_Qty.longValue() + "<--> Qty1:"+L_Qty11.longValue());
		      }
		      else{
				     VCommOneModel.addElement(comm2);
			       comm2 = new CommOne();
			       comm2 = (CommOne)V_CommNew.elementAt(i);
 		  	     ST_BarCode = comm2.getBarCode();
				     ST_ModelCode = comm2.getModelCode();
				     ST_ModelName = comm2.getModelName();
				     L_Qty = comm2.getQty(); 
		         comm2.setBarCode(ST_BarCode);           
		         comm2.setModelCode(ST_ModelCode);
		         comm2.setModelName(ST_ModelName);         
		         comm2.setQty(L_Qty);  
		         CM_Log("i="+i+"<>---Qty:"+L_Qty.longValue());
		                   
		      }
      }
      VCommOneModel.addElement(comm2);
      return VCommOneModel;     
      
      /*
      this.VCommOne = new Vector();
      this.VCommOne = (Vector)V_CommNew.clone();
      CM_Log("VCommOne:"+this.VCommOne.size());
      CM_Log("VCommOneModel:"+VCommOneModel.size());
      return VCommOneModel;
      */
   }     
   
//=============================================================================
//Name:   getVCommTwoSort()
//Author: WangYue
//Date:   2001-04-27
//Discribtion:按Modelcode,qty 统计 CommTwo
//ReturnValue:Vector--------VCommTwoModel
//==============================================================================  
   public Vector getVCommTwoSort()
   {
  		String ST_BatchID,ST_BatchID22;
  		String ST_ModelName,ST_ModelName22;
  		String ST_ModelCode,ST_ModelCode22;
  		Long L_Qty;
  		Long L_Qty22;
   		CommTwo comm2,comm22,comm23;
   		comm2 = new CommTwo();
      //1111111111
      Vector V_InCommTwo = new Vector();  
      Vector V_outCommTwo = new Vector(); 
      Vector V_CommOld = new Vector(); 
      V_CommOld = (Vector)VCommTwo.clone();    
      for (int i=0;i<this.VCommTwo.size(); i++)
      {
         comm2 = (CommTwo)this.VCommTwo.elementAt(i);
         ST_BatchID = comm2.getBatchID();
         for (int j=0;j<V_CommOld.size(); j++)
         {
             comm22 = (CommTwo)V_CommOld.elementAt(j);
             ST_BatchID22 = comm22.getBatchID();
		         ST_ModelCode = comm22.getModelCode();
		         ST_ModelName = comm22.getModelName();
		         L_Qty = new Long((long)comm22.getCount());
		         if(ST_BatchID.equals(ST_BatchID22))
		         {		         	 
			         comm23 = new CommTwo();    
			         comm23.setBatchID(ST_BatchID);           
			         comm23.setModelCode(ST_ModelCode);
			         comm23.setModelName(ST_ModelName);         
			         comm23.setQty(L_Qty);
							 CM_Log("j="+j+"BatchID:"+ST_BatchID+"---Qty:"+L_Qty.longValue());			         		         	
		         	 V_InCommTwo.addElement(comm23);
		         	 V_CommOld.removeElementAt(j);         	  
		         }
         }//End if
      }//End for i	  
      
      CM_Log("V_InCommTwo:"+V_InCommTwo.size());
      this.VCommTwo=new Vector(); 
      comm22 = new CommTwo();
      comm22 = (CommTwo)V_InCommTwo.elementAt(0);
      ST_BatchID = comm22.getBatchID();
      ST_ModelCode = comm22.getModelCode();
      ST_ModelName = comm22.getModelName();
      L_Qty = comm22.getQty(); 
            
      comm2 = new CommTwo();
      comm2.setBatchID(ST_BatchID);           
      comm2.setModelCode(ST_ModelCode);
      comm2.setModelName(ST_ModelName);         
      comm2.setQty(L_Qty);            

      for (int i=1;i<V_InCommTwo.size(); i++)
      {   
      	  //CM_Log("i="+i);
		      comm22 = new CommTwo();
		      comm22 = (CommTwo)V_InCommTwo.elementAt(i);
		      ST_BatchID22 = comm22.getBatchID();
		      ST_ModelCode22 = comm22.getModelCode();
		      ST_ModelName22 = comm22.getModelName();
		      L_Qty22 = comm22.getQty();
		      if(ST_BatchID.equals(ST_BatchID22))
		      {
		      	 L_Qty = new Long(L_Qty.longValue() + L_Qty22.longValue());
             comm2 = new CommTwo();
		         comm2.setBatchID(ST_BatchID);           
		         comm2.setModelCode(ST_ModelCode);
		         comm2.setModelName(ST_ModelName);         
		         comm2.setQty(L_Qty);            
		         CM_Log("i="+i+"---Qty:"+L_Qty.longValue() + "<--> Qty1:"+L_Qty22.longValue());
		      }
		      else{
				     //addCommTwo(comm2);
				     V_outCommTwo.addElement(comm2);
			       comm2 = new CommTwo();
			       comm2 = (CommTwo)V_InCommTwo.elementAt(i);
 		  	     ST_BatchID = comm2.getBatchID();
				     ST_ModelCode = comm2.getModelCode();
				     ST_ModelName = comm2.getModelName();
				     L_Qty = comm2.getQty(); 
		         comm2.setBatchID(ST_BatchID);           
		         comm2.setModelCode(ST_ModelCode);
		         comm2.setModelName(ST_ModelName);         
		         comm2.setQty(L_Qty);  
		         CM_Log("i="+i+"<>---Qty:"+L_Qty.longValue());
		                   
		      }
      }
      V_outCommTwo.addElement(comm2);
      this.VCommTwo = (Vector)V_outCommTwo.clone();   
      return V_outCommTwo;     
   }     

//=============================================================================
//Name:   getVCommThrSort()
//Author: WangYue
//Date:   2001-04-27
//Discribtion:3类商品排序
//ReturnValue:Vector--------VCommTwoModel
//==============================================================================  
   public Vector getVCommThrSort()
   {
  		String ST_BarCode,ST_BarCode22;
  		String ST_ModelName,ST_ModelName22;
  		String ST_ModelCode,ST_ModelCode22;
  		Long L_Qty;
  		Long L_Qty22;
   		CommThr comm2,comm22,comm23;
   		comm2 = new CommThr();
      //1111111111
      Vector V_InCommThr = new Vector();  
      Vector V_outCommThr = new Vector(); 
      Vector V_CommOld = new Vector(); 
      V_CommOld = (Vector)VCommThr.clone();    
      for (int i=0;i<this.VCommThr.size(); i++)
      {
         comm2 = (CommThr)this.VCommThr.elementAt(i);
         ST_ModelCode = comm2.getModelCode();
         for (int j=0;j<V_CommOld.size(); j++)
         {
             comm22 = (CommThr)V_CommOld.elementAt(j);
             ST_BarCode = comm22.getBarCode();
		         ST_ModelCode22 = comm22.getModelCode();
		         ST_ModelName = comm22.getModelName();
		         L_Qty = new Long((long)comm22.getCount());
		         if(ST_ModelCode.equals(ST_ModelCode22))
		         {		         	 
			         comm23 = new CommThr();    
			         comm23.setBarCode(ST_BarCode);           
			         comm23.setModelCode(ST_ModelCode);
			         comm23.setModelName(ST_ModelName);         
			         comm23.setQty(L_Qty);
							 CM_Log("j="+j+"BatchID:"+ST_ModelCode+"---Qty:"+L_Qty.longValue());			         		         	
		         	 V_InCommThr.addElement(comm23);
		         	 V_CommOld.removeElementAt(j);         	  
		         }
         }//End if
      }//End for i	  
      
      CM_Log("V_InCommThr:"+V_InCommThr.size());
      this.VCommThr=new Vector(); 
      comm22 = new CommThr();
      comm22 = (CommThr)V_InCommThr.elementAt(0);
      ST_BarCode = comm22.getBarCode();
      ST_ModelCode = comm22.getModelCode();
      ST_ModelName = comm22.getModelName();
      L_Qty = comm22.getQty(); 
            
      comm2 = new CommThr();
      comm2.setBarCode(ST_BarCode);           
      comm2.setModelCode(ST_ModelCode);
      comm2.setModelName(ST_ModelName);         
      comm2.setQty(L_Qty);            

      for (int i=1;i<V_InCommThr.size(); i++)
      {   
      	  //CM_Log("i="+i);
		      comm22 = new CommThr();
		      comm22 = (CommThr)V_InCommThr.elementAt(i);
		      ST_BarCode22 = comm22.getBarCode();
		      ST_ModelCode22 = comm22.getModelCode();
		      ST_ModelName22 = comm22.getModelName();
		      L_Qty22 = comm22.getQty();
		      if(ST_ModelCode.equals(ST_ModelCode22))
		      {
		      	 L_Qty = new Long(L_Qty.longValue() + L_Qty22.longValue());
             comm2 = new CommThr();
		         comm2.setBarCode(ST_BarCode);           
		         comm2.setModelCode(ST_ModelCode);
		         comm2.setModelName(ST_ModelName);         
		         comm2.setQty(L_Qty);            
		         CM_Log("i="+i+"---Qty:"+L_Qty.longValue() + "<--> Qty1:"+L_Qty22.longValue());
		      }
		      else{
				     //addCommThr(comm2);
				     V_outCommThr.addElement(comm2);
			       comm2 = new CommThr();
			       comm2 = (CommThr)V_InCommThr.elementAt(i);
 		  	     ST_BarCode = comm2.getBarCode();
				     ST_ModelCode = comm2.getModelCode();
				     ST_ModelName = comm2.getModelName();
				     L_Qty = comm2.getQty(); 
		         comm2.setBarCode(ST_BarCode);           
		         comm2.setModelCode(ST_ModelCode);
		         comm2.setModelName(ST_ModelName);         
		         comm2.setQty(L_Qty);  
		         CM_Log("i="+i+"<>---Qty:"+L_Qty.longValue());
		                   
		      }
      }
      V_outCommThr.addElement(comm2);
      this.VCommThr = (Vector)V_outCommThr.clone();   
      CM_Log("End:::V_outCommThr:"+V_outCommThr.size());
      return V_outCommThr;     
   }     
    
//=============================================================================
//Name:     getCommFrom(CMData data,String ST_BarCode)
//Author: Leon shi
//Date:   2001-04-17
//Discribtion:通过ModelCode取CommOne
//ReturnValue:Vector
//						null---------------不存在或数据错误
//      			elementAt(0)-------String 供应商编号
//            elementAt(1)-------String 供应商姓名
//            elementAt(2)-------String 定单编号
//						elementAt(3)-------String 到货时间
//==============================================================================  
   public Vector getCommFrom(CMData data,String ST_BarCode)
   {
			String ST_SupplyID;
			String ST_SupplyName;
			String ST_OrderID;
			String ST_ArriveDate;
			String ST_ModelType1;
			String ST_ModelCode1,ST_BarCode1;
	    String ST_Sql0 = "SELECT MODEL_CODE,MODEL_TYPE " +
	                    "FROM v_all_goods WHERE "+
                      "CODE = '" + ST_BarCode + "'";

    	ResultSet   resSet;
    	ST_BarCode1 = "";
    	try{
    	  CM_Log("ST_Sql0:"+ST_Sql0);
	    	resSet = data.DBSelect(ST_Sql0);
	    	if(resSet==null) return null;
	    	if(!resSet.next()){
	    		CM_Log("Null");
	    		return null;
	    	}
				ST_ModelType1 = resSet.getString("MODEL_TYPE");
				ST_ModelCode1 = resSet.getString("MODEL_CODE");
				if (ST_ModelType1.equals("03")){
				   ST_BarCode1=ST_ModelCode1;
				}else{
				   ST_BarCode1 = ST_BarCode;
				}
			}
			catch (SQLException e)
			{
				CM_Log("MODEL_TYPE Null" + e);
				return null;
			}
			
    	String ST_Sql = "SELECT A.STOC_NO,A.SUPPLY_ID,B.SUPPLY_NAME," +
					"A.STOC_ARRIVE_DATE FROM STOCK_REC A,SUPPLIER B," +
					"STORE_IN_REC C WHERE A.SUPPLY_ID = B.SUPPLY_ID AND " +
					"C.STOC_NO = A.STOC_NO AND (C.STOR_REC_NO IN " +
					"(SELECT STOR_REC_NO FROM GOODS_FIRST WHERE " +
					"GOODS_SN= '" + ST_BarCode1 + "') OR C.STOR_REC_NO IN "+
					"(SELECT STOR_REC_NO FROM STORE_IN_DETAIL " +
					"WHERE STORE_BATCH_CODE = '" + ST_BarCode1 + "') OR C.STOR_REC_NO IN "+
					"(SELECT STOR_REC_NO FROM STORE_IN_DETAIL " +
					"WHERE MODEL_CODE = '" + ST_BarCode1 + "')"+
					")";
    	
    	try{
    	  CM_Log("ST_Sql:"+ST_Sql);
	    	resSet = data.DBSelect(ST_Sql);
	    	if(resSet==null) return null;
	    	if(!resSet.next()){
	    		CM_Log("Null");
	    		return null;
	    	}
				ST_OrderID		 	= resSet.getString("STOC_NO");
				CM_Log("ST_OrderID"+ST_OrderID);
				ST_SupplyID 		= resSet.getString("SUPPLY_ID");
				CM_Log("ST_SupplyID"+ST_SupplyID);
				ST_SupplyName		= resSet.getString("SUPPLY_NAME");
				CM_Log("ST_SupplyName"+ST_SupplyName);
				ST_ArriveDate		= resSet.getString("STOC_ARRIVE_DATE");
				CM_Log("ST_ArriveDate"+ST_ArriveDate);
			}
			catch (SQLException e)
			{
				CM_Log("catch Null" + e);
				return null;
			}
			Vector VReturn = new Vector();
			CM_Log("addElement Begin");
			VReturn.addElement(ST_SupplyID);
			VReturn.addElement(ST_SupplyName);
			VReturn.addElement(ST_OrderID);
			VReturn.addElement(ST_ArriveDate);
			CM_Log("addElement End");
			return VReturn;				 		
   }       

		//取得商品的总数量
		public int  getSumGoodsItem(){
			CommOne CO_One;
			CommTwo CO_Two;
			CommThr CO_Thr;
			CommService CO_Service;
			int  i_count=0;
			//一类商品的个数就是一类商品Vector的长度
			i_count = VCommOne.size();
			//	取二类商品的个数
			for(int i=0;i<VCommTwo.size();i++){
				CO_Two = new CommTwo();
				CO_Two = (CommTwo)VCommTwo.elementAt(i);
				i_count =i_count+CO_Two.getCount();
			}
			//取三类商品的个数
			for(int i=0;i<VCommThr.size();i++){
				CO_Thr = new CommThr();
				CO_Thr = (CommThr)VCommThr.elementAt(i);
				i_count =i_count+CO_Thr.getCount();
			}
			//取四类商品的个数
			for(int i=0;i<VCommService.size();i++){
				CO_Service = new CommService();
				CO_Service = (CommService)VCommService.elementAt(i);
				i_count =i_count+CO_Service.getCount();
			}
			return i_count;
		}
		
    //取得商品的总价格
		public float getSumPayment(){
			CommOne CO_One;
			CommTwo CO_Two;
			CommThr CO_Thr;
			CommService CO_Service;
			float f_count=0;
			//取得一类商品的金额
			for(int i=0; i<VCommOne.size();i++){
				CO_One = new CommOne();
				CO_One = (CommOne)VCommOne.elementAt(i);
				f_count =f_count + CO_One.F_Data.floatValue();
			}
			
			//	取二类商品的金额
			for(int i=0;i<VCommTwo.size();i++){
				CO_Two = new CommTwo();
				CO_Two = (CommTwo)VCommTwo.elementAt(i);
				f_count =f_count + CO_Two.F_Data.floatValue()*CO_Two.getCount();
			}
			//取三类商品的金额
			for(int i=0;i<VCommThr.size();i++){
				CO_Thr = new CommThr();
				CO_Thr = (CommThr)VCommThr.elementAt(i);
				f_count =f_count + CO_Thr.F_Data.floatValue()*CO_Thr.getCount();
			}
			//取四类商品的金额
			for(int i=0;i<VCommService.size();i++){
				CO_Service = new CommService();
				CO_Service = (CommService)VCommService.elementAt(i);
				f_count =f_count + CO_Service.F_Data.floatValue()*CO_Service.getCount();
			}
			return f_count;
		}
		
		 /**
    描述             : getModelCode<br>
                      通过商品的外码得到商品的品类编码<br>   
		@param						String(商品的外码)<br>       
											ST_Input                          
	  @return           String(商品的品类编码)<br>       
	  @author           Larry.Qin<br>                      
	  @since            2001-5-17 10:30           
    */
		public String getModelCode(CMData data,String ST_Input){
			String ST_Sql="SELECT MODEL_CODE FROM V_ALL_GOODS WHERE CODE ="+CM_setSQLString(ST_Input);
			ResultSet resSet;
			resSet = data.DBSelect(ST_Sql);
			try{
			if(resSet.next()){
				return resSet.getString("MODEL_CODE");
			}else{
				return null;
			}
		}catch(SQLException e){
			return null;
		}
	}
	
		
		 /**
    描述             : getFirstCostPrice<br>
                      得到一类商品的成本价格(入库商品明细中的结算单价)<br>   
		@param						String(商品批次码)<br>       
											ST_Input                          
	  @return           Float(商品的成本价格)<br>       
	  @author           Larry.Qin<br>                      
	  @since            2001-5-17 10:30           
    */
    public Float getFirstCostPrice(CMData data,String ST_Input){
    	String ST_Sql="SELECT A.STORE_FOOT_PRICE FROM STORE_IN_DETAIL A,GOODS_FIRST B WHERE A.STORE_BATCH_CODE=B.STORE_BATCH_CODE AND B.GOODS_SN ="+CM_setSQLString(ST_Input);
    	ResultSet resSet;
    	String ST_Temp;
    	Float F_Temp;
    	resSet = data.DBSelect(ST_Sql);
    	try{
    	if(resSet.next()){
    		ST_Temp = resSet.getString("STORE_FOOT_PRICE");
				F_Temp = (ST_Temp != null)?new Float(ST_Temp):null;
				return F_Temp;
    	}else{
    		return null;
    	}
    }catch (SQLException e){
    	return null;
    }
    }
    
     /**
    描述             : getTwoCostPrice<br>
                      得到二类商品的成本价格(入库商品明细中的结算单价)<br>   
		@param						String(商品的品类编码)<br>       
											ST_Input                          
	  @return           Float(商品的成本价格)<br>       
	  @author           Larry.Qin<br>                      
	  @since            2001-5-17 10:30           
    */
    public Float getTwoCostPrice(CMData data,String ST_Input){
    	String ST_Sql="SELECT STORE_FOOT_PRICE FROM STORE_IN_DETAIL WHERE STORE_BATCH_CODE="+CM_setSQLString(ST_Input);
    	ResultSet resSet;
    	String ST_Temp;
    	Float F_Temp;
    	resSet = data.DBSelect(ST_Sql);
    	try{
    	if(resSet.next()){
    		ST_Temp = resSet.getString("STORE_FOOT_PRICE");
				F_Temp = (ST_Temp != null)?new Float(ST_Temp):null;
				return F_Temp;
    	}else{
    		return null;
    	}
    }catch (SQLException e){
    	return null;
    }
  }
  
  
   /**
    描述             : getModelCode<br>
                      得到三类商品的成本价格(入库商品明细中的结算单价)<br>   
		@param						String(商品批次码)<br>       
											ST_Input                          
	  @return           Float(商品的成本价格)<br>       
	  @author           Larry.Qin<br>                      
	  @since            2001-5-17 10:30           
    */
  public Float getThrCostPrice(CMData data,String ST_Input){
  	String ST_Sql=" SELECT STOCK_THIRD_PRICE FROM STOCK_SUM_THIRD WHERE  MODEL_CODE="+CM_setSQLString(ST_Input)+" AND ( STOCK_THIRD_SN IN (SELECT min(STOCK_THIRD_SN)  FROM STOCK_SUM_THIRD WHERE MODEL_CODE="+CM_setSQLString(ST_Input)+"  AND STOCK_THIRD_GOODS_SUM<>0 ))";
    	ResultSet resSet;
    	String ST_Temp;
    	Float F_Temp;
    	resSet = data.DBSelect(ST_Sql);
    	try{
    	if(resSet.next()){
    		ST_Temp = resSet.getString("STOCK_THIRD_PRICE");
				F_Temp = (ST_Temp != null)?new Float(ST_Temp):null;
				return F_Temp;
    	}else{
    		return null;
    	}
    }catch (SQLException e){
    	return null;
    }
  }
  
 	
  /**
  描述             : getServiceCostPrice<br>
                    得到四类商品的成本价格(入库商品明细中的结算单价)<br>   
	@param						String(商品批次码)<br>       
										ST_Input                          
  @return           Float(商品的成本价格)<br>       
  @author           Larry.Qin<br>                      
  @since            2001-5-17 10:30           
  */
  public Float getServiceCostPrice(CMData data,String ST_Input){
  	String ST_Sql="SELECT BASIC_UNITPRICE FROM BASIC_PRICE WHERE MODEL_CODE ="+CM_setSQLString(ST_Input);
    	ResultSet resSet;
    	String ST_Temp;
    	Float F_Temp;
    	resSet = data.DBSelect(ST_Sql);
    	try{
    	if(resSet.next()){
    		ST_Temp = resSet.getString("BASIC_UNITPRICE");
				F_Temp = (ST_Temp != null)?new Float(ST_Temp):null;
				return F_Temp;
    	}else{
    		return null;
    	}
    }catch (SQLException e){
    	return null;
    }
  }
  
  /**
  描述             : calPaymentPrice<br>
                    得到四类商品的成本价格(入库商品明细中的结算单价)<br>   
	@param						CommSet(商品批次码)<br>       
										CS_Input                          
  @return           CommSet(商品的成本价格)<br>       
  @author           Larry.Qin<br>                      
  @since            2001-5-17 10:30           
  */
  //public CommSet calPaymentPrice(){
  //	float f_totalPrice;
 // 	f_TotalPrice=F_Data.floatValue()*I_Qty.intValue();
 // }
  
  
}
