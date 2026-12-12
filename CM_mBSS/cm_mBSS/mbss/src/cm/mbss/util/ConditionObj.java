/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.util;
public class ConditionObj {
    public String field_Name ;
    public String operator ;
    public String field_Value ; 
    public ConditionObj(){}
    public ConditionObj(String field_Name,String operator ,String field_Value) {
        this.field_Name = field_Name; 
        this.operator = operator ; 
        this.field_Value = field_Value ; 
    }
}