/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package server.cm.ebms.cmc.share;
/**
 * Function：      	基类，XML中DtdAtt文档格式的元素属性名和付给它的值
 * Parameter:       无
 * Origina Author:  章桂华
 * Origina Date:    2001/1/5
 * Update Author:   章桂华
 * Update Date:     2002/2/23
 * Return Value：   无
 * Remark：					所有DtdAtt元素属性的基类框架
 **/
import server.cm.ebms.cmc.share.*;
import server.cm.*;

import java.io.Serializable;

public class XmlDtdAttObj  extends CMCProObj implements Serializable{
	public String 	ST_DtdAttName=new String("");
	public String 	ST_DtdAttValue=new String("");

	public XmlDtdAttObj(){
		}

/**
	支持重载
*/
	public XmlDtdAttObj(String ST_DtdAttName,String ST_DtdAttValue){
		setAll(ST_DtdAttName,ST_DtdAttValue);
		}

/**
	function:				setDtdAttName，设置元素属性名称和属性的值
	Parameter:			ST_DtdAttName -属性名称
									ST_DtdAttValue-属性的值
	Return:				
*/
	public void setAll(String ST_DtdAttName,String ST_DtdAttValue){
		this.ST_DtdAttName=ST_DtdAttName;
		this.ST_DtdAttValue=ST_DtdAttValue;
		}

/**
	function:				setDtdAttName，设置元素属性名称
	Parameter:			ST_DtdAttName
	Return:				
*/
	public void setDtdAttName(String ST_DtdAttName){
		this.ST_DtdAttName=ST_DtdAttName;
		}

/**
	function:				setDtdAttValue，设置元素属性的值
	Parameter:			ST_DtdAttValue
	Return:				
*/
	public void setDtdAttValue(String ST_DtdAttValue){
		this.ST_DtdAttValue=ST_DtdAttValue;
		}

/**
	function:				setDtdAttName，返回元素属性名称
	Parameter:			
	Return:				
*/
	public String getDtdAttName(){
		return ST_DtdAttName;
		}

/**
	function:				getDtdAttValue，返回元素属性的值
	Parameter:			
	Return:				
*/
	public String getDtdAttValue(){
		return ST_DtdAttValue;
		}	
}
