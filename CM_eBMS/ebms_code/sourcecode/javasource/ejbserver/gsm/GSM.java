/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ebms.gsm;

import java.util.*;
import java.sql.*;


import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.customer.personal.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;
/**
   所有GSM业务类的基类。
   @author 
      Huaquan.Chen
   @version
      V 0.1
   @since
      2001/11/06
*/
public class GSM extends cm.ebms.CMC
{
   /**
      GSM 运营商类型
   */
    protected final int GSM_CM = 1; //润迅自营号
	protected final int GSM_CHINA_MOBILE = 2;//中国移动
	protected final int GSM_UNION= 3;  // 中国联通
	
	protected final String CM_OPEN_SITE = "CMC";  // GSM系统中统一店面编号
	protected final String CM_OPEN_OPR = "CMC";  // GSM系统中统一操作人员
	
	protected final String CM_OPEN_TYPE = "W";  // 带机开台
	
	private final static  Hashtable SZ_CMC_GSM_NO ;
	static {
	    SZ_CMC_GSM_NO = new Hashtable();
	    SZ_CMC_GSM_NO.put("1380229", "CM-SZ");
	    SZ_CMC_GSM_NO.put("1380988", "CM-SZ");
	    SZ_CMC_GSM_NO.put("1380986", "CM-SZ");
	    SZ_CMC_GSM_NO.put("1380989", "CM-SZ");
	    SZ_CMC_GSM_NO.put("1390302", "CM-SZ");
	    SZ_CMC_GSM_NO.put("1390243", "CM-SZ");
	    
	    SZ_CMC_GSM_NO.put("1380299", "CM-GZ");
	    SZ_CMC_GSM_NO.put("1380881", "CM-GZ");
	    SZ_CMC_GSM_NO.put("1380889", "CM-GZ");
	    SZ_CMC_GSM_NO.put("1390301", "CM-GZ");
	    
	    SZ_CMC_GSM_NO.put("1380982", "CM-DG");
	    SZ_CMC_GSM_NO.put("1380983", "CM-HZ");
	    SZ_CMC_GSM_NO.put("1380984", "CM-ST");
	    SZ_CMC_GSM_NO.put("1380985", "CM-FS");
	    
	    SZ_CMC_GSM_NO.put("1380987", "CM-ZS");
	    

	    
	}
	
	private final static  Hashtable CUT_GSM_NO ;
	static {
	    CUT_GSM_NO = new Hashtable();
	    CUT_GSM_NO.put("130", "CUT");
	}
	/**
	   根据手机号码，取得该号码所属的GSM运营商。
	   @param 
	      String gsm_num
	   @author 
	      Huaquan.Chen
	   @return 
	      int GSM 运营商类型
	   @since 
	      2001-11-06
	*/
	protected int getGSM_Type(String gsm_num){
	   if(gsm_num==null||gsm_num.equals(""))return CM_ERROR;
	   gsm_num = gsm_num.trim();
	   if(gsm_num.length()<7)return CM_ERROR;
	   String gsm_num_head = gsm_num.substring(0, 3);
	   String gsm_num_field = gsm_num.substring(0, 7);
	   
	   if(CUT_GSM_NO.containsKey(gsm_num_head)){
	       return this.GSM_UNION;
	        
	   }
	   
	   
	   if(SZ_CMC_GSM_NO.containsKey(gsm_num_field)){
	      return this.GSM_CM;
	   }
	   
	   return this.GSM_CHINA_MOBILE;
	}
	
	//费用类型转换。
	
	protected GsmFee convertGsmFee(GsmFee fee )
	    throws SQLException
	{
	    GsmFee temp_fee = fee;
	    CMData dbobj = new CMData();
	    if(dbobj.DBConnect()!=CM_OK){
	        throw new SQLException("连接数据库失败！");    
	    }
	    try {
	        String fee_model_code = fee.fee_type;
	        String sql = " SELECT ";
	        String newType = "";
	        sql += " fee_type " ;
	        sql += " FROM GSMFEE_CONTRAST " ;
	        sql += " WHERE MODEL_CODE = '" + fee_model_code + "'";
	        ResultSet result = dbobj.DBSelect(sql);
	        if(result!=null && result.next()){
	            String temp = result.getString("fee_type");
	            if(temp == null)temp = "";
	            temp = temp.trim();
	            newType = temp;
	            result.close();
	        }
	        temp_fee.fee_type = newType;
	    }catch(Exception e) {
	        throw new SQLException(e.toString());    
	    }finally {
	        dbobj.DBClose();
	    }
	    return temp_fee;
	    
	}
	protected ctResult isGSMBusiness(ctSales CT_Input,CMData data)
	    throws SQLException 
    {
        ctResult result = new ctResult();
        int v_size = CT_Input.V_Comm.size();
        for(int i=0;i<v_size;i++){
		    CM_Log("Vector size :"+CT_Input.V_Comm.size());
		    GoodsInfo GoodsItem = new GoodsInfo();
		    GoodsItem =(GoodsInfo)CT_Input.V_Comm.elementAt(i);
		    result = this.isGSMBusiness(GoodsItem.ST_BarCode, data);
		    if(result.i_result != CM_OK) {
		        return result;
		    }
		  
		}
		return result;
    }
    protected ctResult isGSMBusiness(String code,CMData data)
	    throws SQLException 
    {
        ctResult result = new ctResult();
		//CM_Log("Vector size :"+CT_Input.V_Comm.size());
		
		String sql = "SELECT ";
		sql += " a.MODEL_BIG ";
		sql += " FROM ";
		sql += " MODEL a,V_ALL_GOODS b ";
		sql += " WHERE a.MODEL_CODE = b.MODEL_CODE ";
		sql += " AND b.CODE = '" + code + "'";
		ResultSet res = data.DBSelect(sql);
		if(res.next()){
		    String temp = res.getString(1);
		    if(temp == null) temp = "";
		    temp = temp.trim();
		    if(!temp.equals("GSM")){
		        result.i_result = CM_ERROR;
		        //result.ST_ErrorMsg = "错误：该功能只能用来处理GSM业务！";    
		        result.ST_ErrorMsg = CM_getSysMsg("GSM03");
		    }else {
		        result.i_result = CM_OK;
		    }
		}else {
		    result.i_result = CM_ERROR;
		    //result.ST_ErrorMsg = "错误：该功能只能用来处理GSM业务！";
		    result.ST_ErrorMsg = CM_getSysMsg("GSM03");
		}

		return result;
    }
	
}
