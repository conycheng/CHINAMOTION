/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;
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

import client.cm.ebms.cmc.share.*;
import client.cm.*;

import java.util.*;
import java.net.*;
import java.io.*;
import java.io.Serializable;

public class DetailReplace extends CMCFraObj implements Serializable{
	public final static String ST_FieldSplit="||";
	public final static String ST_RecSplit="&&";
	
	public DetailReplace(){
		}

	public static String[] getReplPos(String[][] ST_MainArray){
		String[] ST_PosValue=new String[ST_MainArray.length];
		for (int i=0;i<ST_MainArray.length;i++)	ST_PosValue[i]=ST_MainArray[i][(ST_MainArray[i].length)-1];
		return ST_PosValue;
		}

	public static String[][] ArrayOderByKey(String[][] ST_DetailArray){
		String[][] ST_DetailArray1=ST_DetailArray;
		String[][] ST_DetailArray2=new String[2][ST_DetailArray[0].length];
		int j=0;
		while (j<ST_DetailArray1.length){
			int i_old=j;
			for (int i=i_old;i<ST_DetailArray1.length;i++){
				if (Integer.valueOf(ST_DetailArray1[i][0]).intValue()<Integer.valueOf(ST_DetailArray1[j][0]).intValue()) j=i;
				}
			ST_DetailArray2[0]=ST_DetailArray1[i_old];
			ST_DetailArray1[i_old]=ST_DetailArray1[j];
			ST_DetailArray1[j]=ST_DetailArray2[0];
			j=i_old+1;
			}
		return ST_DetailArray1;
		}
	
/**
	*Function:		ArrayRepl--------将明细字符串二维数组替换为字符串
	*Parameter:		ST_MainArray-----ST_MainArray最后一位是明细字符串二维数组的个数
	*Parameter:		ST_DetailArray---明细字符串二维数组
	*Return:			String[][]-------ST_MainArray最后一位是明细字符串二维数组的组合
**/
	public static String[][] ArrayRepl(String[][] ST_MainArray,String[][] ST_DetailArray){
		String[][] ST_MainArray1=ST_MainArray;
		int i_Start_Pos=0;
		int i_End_Pos=0;
		if (ST_DetailArray==null){
			for (int i=0;i<ST_MainArray1.length;i++)
				ST_MainArray1[i][ST_MainArray1[i].length-1]="";
				return ST_MainArray1;
			}
		String[][] ST_DetailArray1=ArrayOderByKey(ST_DetailArray);
		String[] ST_PosValue=getReplPos(ST_MainArray);
		for (int i=0;i<ST_MainArray1.length;i++){
			i_End_Pos+=Integer.valueOf(ST_PosValue[i]).intValue();
			String ST_TmpValue1="";
			for (int j=i_Start_Pos;j<i_End_Pos;j++){//第0列是索引,得到明细的值,变为字符串
				for (int k=1;k<ST_DetailArray1[j].length;k++) ST_TmpValue1+=ST_DetailArray1[j][k]+ST_FieldSplit;
				if (ST_TmpValue1.length()>ST_FieldSplit.length()) ST_TmpValue1=ST_TmpValue1.substring(0,ST_TmpValue1.length()-ST_FieldSplit.length());
				ST_TmpValue1+=ST_RecSplit;
				}
			if (ST_TmpValue1.length()>ST_RecSplit.length()) ST_TmpValue1=ST_TmpValue1.substring(0,ST_TmpValue1.length()-ST_RecSplit.length());
			ST_MainArray1[i][(ST_MainArray1[i].length)-1]=ST_TmpValue1;
			i_Start_Pos=i_End_Pos;
			}
			return ST_MainArray1;
		}
/*
	public static void main(String[] args){
		String ST_Test="1||2||1&&3||4||2&&5||6||1";
		String[][] ST_ArrayValue=InvertFun.StringToArray(ST_Test);
		String ST_Test1="1||2a||1a&&2||4a||3a&&4||7a||8a&&3||5a||6a";
		String[][] ST_ArrayValue1=InvertFun.StringToArray(ST_Test1);
		int i,j;
		System.out.println("");
		for (i=0;i<ST_ArrayValue.length;i++)
			for (j=0;j<ST_ArrayValue[i].length;j++);
				System.out.println("ST_ArrayValue ["+i+"]["+j+"]"+ST_ArrayValue[i][j]);
		ST_ArrayValue=DetailReplace.ArrayRepl(ST_ArrayValue,ST_ArrayValue1);
		System.out.println("");
		for (i=0;i<ST_ArrayValue.length;i++)
			for (j=0;j<ST_ArrayValue[i].length;j++)
				System.out.println("ST_ArrayValue ["+i+"]["+j+"]"+ST_ArrayValue[i][j]);
		}
*/
	}//end of class
