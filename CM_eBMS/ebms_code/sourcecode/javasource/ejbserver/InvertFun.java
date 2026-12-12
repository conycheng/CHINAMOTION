/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package server.cm.ebms.cmc.share;
/**
 * Function：      	
 * Parameter:       无
 * Origina Author:  章桂华
 * Origina Date:    2001/4/1
 * Update Author:   章桂华
 * Update Date:     2001/4/2
 * Return Value：   无
 * Remark：					无
 **/

import server.cm.ebms.cmc.share.*;
import server.cm.*;


import java.util.*;
import java.net.*;
import java.io.*;
import java.io.Serializable;

public class InvertFun  extends CMCProObj implements Serializable{
	public final static String ST_FieldSplit="||";
	public final static String ST_RecSplit="&&";
	public InvertFun(){
		}

/**Function:		HashToString-----将Hash表(以行\列方式存放数据,Hash表中放Vector,Vector中放列数据)转换为固定格式的字符串
	*Parameter:		Hashtable Hashtable_Vlaue
	*Return:			String
**/
	public static String HashToString(Hashtable Hashtable_Vlaue){
		if (Hashtable_Vlaue==null) return "";
		if (Hashtable_Vlaue.size()<=0) return "";
		int len1 = Hashtable_Vlaue.size();
		Hashtable Hashtable_Tmp1=Hashtable_Vlaue;
		String ST_AllValue=""; 
		for (int i=0;i<len1;i++){
			Vector Vector_Tmp1=(Vector)Hashtable_Tmp1.get(new Integer(i));
			if (Vector_Tmp1==null) return "";
			String ST_Value="";
			for (int j=0;j<Vector_Tmp1.size();j++)	ST_Value+=(String)Vector_Tmp1.elementAt(j)+ST_FieldSplit;
			if (ST_Value.length()>ST_FieldSplit.length()) ST_Value=ST_Value.substring(0,ST_Value.length()-ST_FieldSplit.length());
			ST_AllValue+=ST_Value+ST_RecSplit;
		}
		if (ST_AllValue.length()>ST_RecSplit.length()) ST_AllValue=ST_AllValue.substring(0,ST_AllValue.length()-ST_RecSplit.length());
		return ST_AllValue;
		}
	
/**Function:		HashToArray-----将Hash表(以行\列方式存放数据,Hash表中放Vector,Vector中放列数据)转换为数组
	*Parameter:		Hashtable Hashtable_Vlaue
	*Return:			String[][]
**/
	public static String[][] HashToArray(Hashtable Hashtable_Vlaue){
		if (Hashtable_Vlaue==null) return null;
		if (Hashtable_Vlaue.size()<=0) return null;
		int len1 = Hashtable_Vlaue.size();
		Hashtable Hashtable_Tmp1=Hashtable_Vlaue;
		Vector Vector_Tmp1=(Vector)Hashtable_Tmp1.get(new Integer(0));
		String[][] ST_Value=new String[Hashtable_Tmp1.size()][Vector_Tmp1.size()];
		for (int i=0;i<Hashtable_Tmp1.size();i++){
			Vector_Tmp1=(Vector)Hashtable_Tmp1.get(new Integer(i));
			if (Vector_Tmp1==null) return null;
			for (int j=0;j<Vector_Tmp1.size();j++) ST_Value[i][j]=(String)Vector_Tmp1.elementAt(j);
			}
			return ST_Value;
		}

/**Function:		ArrayToHash-----将数组转换为Hash表(以行\列方式存放数据,Hash表中放Vector,Vector中放列数据)
	*Parameter:		String[][] ST_ArrayValue
	*Return:			Hashtable
**/
	public static Hashtable  ArrayToHash(String[][] ST_ArrayValue){
		String[][] ST_ArrayValue1=ST_ArrayValue;
		Hashtable Hashtable_Tmp1=new Hashtable();
		if (ST_ArrayValue1==null) return null;
		if (ST_ArrayValue1.length<=0) return null;
		for (int i=0;i<ST_ArrayValue1.length;i++){
			Vector Vector_Tmp1=new Vector();
			if (ST_ArrayValue1[i].length<=0) return null;			
			for (int j=0;j<ST_ArrayValue1[i].length;j++) Vector_Tmp1.add(ST_ArrayValue1[i][j]);
			Hashtable_Tmp1.put(new Integer(i),Vector_Tmp1);
			}
		return Hashtable_Tmp1;
		}

/**Function:		StringToHash-----将固定格式的字符串转换为Hash表(以行\列方式存放数据,Hash表中放Vector,Vector中放列数据)
	*Parameter:		String ST_Value
	*Return:			Hashtable
**/
	public static Hashtable  StringToHash(String ST_Value){
		StringSplit StringSplit_Tmp1=new StringSplit(ST_Value,ST_RecSplit);
		String[] St_OneArrayStr=StringSplit_Tmp1.toArray();
		StringSplit_Tmp1.ResetString(St_OneArrayStr[0],ST_FieldSplit);
		String[] St_OneArrayStrTmp2=StringSplit_Tmp1.toArray();
		int len1=St_OneArrayStr.length;
		int len2=St_OneArrayStrTmp2.length;
		String[][] ST_ArrayValue1=new String[len1][len2];
		for (int i=0;i<len1;i++){
			StringSplit_Tmp1.ResetString(St_OneArrayStr[i],ST_FieldSplit);
			String[] St_ArrayTmp2=StringSplit_Tmp1.toArray();
			if (St_ArrayTmp2==null) return null;
			for (int j=0;j<St_ArrayTmp2.length;j++) ST_ArrayValue1[i][j]=St_ArrayTmp2[j];
			}
		return ArrayToHash(ST_ArrayValue1);
		}

/**Function:		StringToArray-----将固定格式的字符串转换为二维数组
	*Parameter:		String ST_Value
	*Return:			String[][]
**/
	public static String[][]  StringToArray(String ST_Value){
		Hashtable Hashtable_Tmp1=new Hashtable();
		Hashtable_Tmp1=StringToHash(ST_Value);
		if (Hashtable_Tmp1==null) return null;
		return HashToArray(Hashtable_Tmp1);
		}


/**Function:		ArrayToString-----将固定格式的字符串转换为二维数组
	*Parameter:		String[][] ST_ArrayValue
	*Return:			String[][]
**/
	public static String ArrayToString(String[][] ST_ArrayValue){
		Hashtable Hashtable_Tmp1=new Hashtable();
		Hashtable_Tmp1=ArrayToHash(ST_ArrayValue);
		if (Hashtable_Tmp1==null) return null;
		return HashToString(Hashtable_Tmp1);
		}

/**Function:		ArrayToString---------------将固定格式的字符串转换为二维数组
	*Parameter:		String[][] ST_ArrayValue----字符串
	*Parameter:		int i_Pos----从i_Pos列数开始取值
	*Return:			String
**/
	public static String ArrayToString(String[][] ST_ArrayValue,int i_Pos){
		Hashtable Hashtable_Tmp1=new Hashtable();
		Hashtable_Tmp1=ArrayToHash(ST_ArrayValue);
		if (Hashtable_Tmp1==null) return null;
		Hashtable_Tmp1=Translation.Hashtable_ColToRow(Hashtable_Tmp1);
		Hashtable Hashtable_Tmp2=new Hashtable();
		for (int i=i_Pos;i<Hashtable_Tmp1.size();i++) {
			Vector Vector_Tmp1=(Vector)Hashtable_Tmp1.get(new Integer(i));
			Hashtable_Tmp2.put(new Integer(i-i_Pos),Vector_Tmp1);
			}
		Hashtable_Tmp1=Translation.Hashtable_ColToRow(Hashtable_Tmp2);
		return HashToString(Hashtable_Tmp1);
		}

/*
	public static void main(String[] args){
		String ST_Test="1||2&&3||4&&5||6";
		String[][] ST_ArrayValue=InvertFun.StringToArray(ST_Test);
		for (int i=0;i<ST_ArrayValue.length;i++)
			for (int j=0;j<ST_ArrayValue[j].length;j++)
			 System.out.println("ST_ArrayValue["+i+"]["+j+"] is "+ST_ArrayValue[i][j]);
		String ST_ArrayValue1=InvertFun.ArrayToString(ST_ArrayValue);
		System.out.println("ST_ArrayValue1 is "+ST_ArrayValue1);
		}
	*/
	}//end of class
