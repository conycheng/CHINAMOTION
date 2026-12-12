/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/**
 * Function：      	基类，XML中DtdAtt文档格式的元素属性名和付给它的值
 * Parameter:       无
 * Origina Author:  章桂华
 * Origina Date:    2001/4/29
 * Update Author:   钟学明
 * Update Date:     2001/4/29
 * Return Value：   无
 * Remark：					报表中直线的起始坐标
 **/
import java.io.Serializable;
//import client.cm.ebms.cmc.share.*;
//import client.cm.*;

public class LineObj implements Serializable{
	public Float StartXPosition=new Float(0.0);
	public Float EndXPosition=new Float(0.0);
	public Float StartYPosition=new Float(0.0);
	public Float EndYPosition=new Float(0.0);

	public LineObj(){
		}

/**
	支持重载
*/
	public LineObj(Float F_StartXPosition,Float F_StartYPosition,Float F_EndXPosition,Float F_EndYPosition){
		setAll(F_StartXPosition,F_EndXPosition,F_StartYPosition,F_EndYPosition);
		}

/**
	function:				setAll,直线的起始坐标
	Parameter:			
	Return:				
*/
	public void setAll(Float F_StartXPosition,Float F_StartYPosition,Float F_EndXPosition,Float F_EndYPosition){
		this.StartXPosition=F_StartXPosition;
		this.EndXPosition=F_EndXPosition;
		this.StartYPosition=F_StartYPosition;
		this.EndYPosition=F_EndYPosition;
		}

/**
	function:				getStartXPosition，返回直线的起点X座标
	Parameter:			
	Return:				
*/
	public Float getStartXPosition(){
		return this.StartXPosition;
		}

/**
	function:				getEndXPosition，返回直线的止点X座标
	Parameter:			
	Return:				
*/
	public Float getEndXPosition(){
		return this.EndXPosition;
		}

/**
	function:				getStartYPosition，返回直线的起点Y座标
	Parameter:			
	Return:				
*/
	public Float getStartYPosition(){
		return this.StartYPosition;
		}

/**
	function:				getEndYPosition，返回直线的止点Y座标
	Parameter:			
	Return:				
*/
	public Float getEndYPosition(){
		return this.EndYPosition;
		}




}
