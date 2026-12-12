/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.util;
import java.util.*;
import java.math.BigDecimal;
public class Tools {
    public static String getConditionStr(Vector v_Condition) throws cm.exception.CMException
    {
        String returnStr = "";
        int v_size = v_Condition.size();
        if(v_size > 0) {
            returnStr += " where " ;
        } 
        for( int i = 0 ;i < v_size ; i++ ) {
            Object obj = v_Condition.get(i);
            if(obj instanceof ConditionObj ) {
                if(i>0){
                    returnStr += " and ";
                }
                ConditionObj condition = (ConditionObj)obj;
                returnStr += condition.field_Name ;
                returnStr += condition.operator ;
                returnStr += Tools.CM_setSQLString(condition.field_Value);
            }else {
                throw new cm.exception.CMException(-1,"传入条件错误！");
            }
        }
        return returnStr ; 
        
    }
    
    
    public static String trimStr(String strTrim){
        strTrim = (strTrim != null) ? strTrim.trim() : "" ;
        return strTrim;
  	}
  	
  	public static String CM_setSQLString(String ST_Input){
  	    if(ST_Input == null)
  		    return "NULL";
  	    else
  		    return "'" + ST_Input + "'";
  	} 
  	
  	public static String CM_setSQLStringDate(String ST_Input){
  	    if(ST_Input == null)
  		    return "NULL";
  	    else
  		    return "TO_DATE('" + ST_Input + "','YYYY-MM-DD')";
  	}
  	
  	public static String CM_setSQLString(Double ST_Input){
  	    if(ST_Input == null)
  		    return "NULL";
  	    else
  		    return ST_Input.toString();
  	} 
  	
  	public static String CM_setSQLString(Float ST_Input){
  	    if(ST_Input == null)
  		    return "NULL";
  	    else
  		    return ST_Input.toString();
  	}
  	
  	public static String CM_setSQLString(Integer ST_Input){
  	    if(ST_Input == null)
  		    return "NULL";
  	    else
  		    return ST_Input.toString();
  	} 
  	
  	public static String CM_setSQLString(Long L_Input){
  	    if(L_Input == null)
  		    return "NULL";
  	    else
  		    return L_Input.toString();
  	}
  	
  	public static String CM_setSQLString(Boolean B_Input){
  	    if(B_Input == null)
  		    return "NULL";
  	    else
  		    return B_Input.toString();
  	}
  	
  	public static String CM_setSQLString(java.math.BigDecimal B_Input){
  	    if(B_Input == null)
  		    return "NULL";
  	    else
  		    return B_Input.toString();
  	}
  	
  	public static String CM_setSQLString(Date B_Input){
  	    if(B_Input == null)
  		    return "NULL";
  	    else
  		    return B_Input.toString();
  	}
  	
  	public static Integer convertStrToInteger(String str) throws cm.exception.CMException
  	{
  	    if(str == null) {
  	        return null ; 
  	        
  	    }
  	    try {
  	        return new Integer(str);
  	    }catch (NumberFormatException ee) {
  	        throw new cm.exception.CMException(2);
  	    }
  	    
  	}
  	
  	public static Float convertStrToFloat(String str) throws cm.exception.CMException
  	{
  	    if(str == null) {
  	        return null ; 
  	        
  	    }
  	    try {
  	        return new Float(str);
  	    }catch (NumberFormatException ee) {
  	        throw new cm.exception.CMException(2);
  	    }
  	    
  	}
  	
  	public static Double convertStrToDouble(String str) throws cm.exception.CMException
  	{
  	    if(str == null) {
  	        return null ; 
  	        
  	    }
  	    try {
  	        return new Double(str);
  	    }catch (NumberFormatException ee) {
  	        throw new cm.exception.CMException(2);
  	    }
  	    
  	}
  	
  	public static float getWarpValue(Float input){
  	    if(input == null){
  	        return 0.00f;
  	    }
  	    else{
  	        return input.floatValue();
  	    }
  	    
  	}
  	
  	public static int getWarpValue(Integer input){
  	    if(input == null){
  	        return 0;
  	    }
  	    else{
  	        return input.intValue();
  	    }
  	    
  	}
  	
  	public static double getWarpValue(Double input){
  	    if(input == null){
  	        return 0.00d;
  	    }
  	    else{
  	        return input.doubleValue();
  	    }
  	    
  	}
}