/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package server.cm.ebms.cmc.share;

import server.cm.*;

import java.io.Serializable;
import java.util.*;
/**
 * Function：      	公共字符串处理
 * Parameter:       无
 * Origina Author:  章桂华
 * Origina Date:    2001/1/5
 * Update Author:   章桂华
 * Update Date:     2002/2/23
 * Return Value：   无
 * Remark：					无
 **/

public final class StringSplit extends CMCProObj implements Serializable,Comparable {
		public  static String ST_StrValues=new String("");
		public  static String ST_StrSplitPara=new String("||");
		public StringSplit() {
}
/**
	explain：重栽函数StringSplit
*/
		public StringSplit(String ST_StrValues,String ST_StrSplitPara) {
			this.ST_StrValues   =ST_StrValues   ;
			this.ST_StrSplitPara=ST_StrSplitPara;
			} 

		public int compareTo(Object o) throws ClassCastException{
			return 0;
		}
		    
/**
	function:				ResetString,重新设置待处理的字符串和参数字符串
	Parameter:			ST_StrValues--待处理的字符串
									ST_StrSplitPara--参数字符串
	Return:					返回字符串数组
*/
	  public void ResetString(String ST_StrValues,String ST_StrSplitPara) {
			this.ST_StrValues   =ST_StrValues;
			this.ST_StrSplitPara=ST_StrSplitPara;
	  	}

/**
	function:				ResetString,重新设置待处理的字符串和参数字符串
	Parameter:			ST_StrValues--待处理的字符串
	Return:				
*/
	  public void ResetDealStr(String ST_StrValues) {
			this.ST_StrValues   =ST_StrValues;			
	  	}

/**
	function:				ResetString,重新设置待处理的字符串和参数字符串
	Parameter:			ST_StrSplitPara--参数字符串
	Return:				
*/
	  public void ResetParaStr(String ST_StrSplitPara) {
			this.ST_StrSplitPara=ST_StrSplitPara;
	  	}

/**
	function:				toArray,将一长字符串以固定的参数字符串打断
	Parameter:		
	Return:					返回字符串数组
*/
		public String[] toArray() throws NullPointerException 
		{		
			int l,i,j,len1;
			String ST_StrValues		=this.ST_StrValues;
			String ST_StrSplitPara=this.ST_StrSplitPara;
			Vector Vec_V1=new Vector();			

			if ((this.ST_StrValues==null)||(this.ST_StrSplitPara==null)) {
				String[] ST_StrTemp3=new String[1];
				ST_StrTemp3[0]="";
				return ST_StrTemp3;
				}

			if (this.ST_StrSplitPara.length()<=0) {
				String[] ST_StrTemp4=new String[1];
				ST_StrTemp4[0]=this.ST_StrValues;
				return ST_StrTemp4;
				}

			l=0;
			if (ST_StrValues.length()<0) return null;
			j=0;
			for (len1=0;ST_StrValues.length()>0;len1++) {
				j=ST_StrValues.indexOf(ST_StrSplitPara,0);
				if (j==-1) break;
				else {
					Vec_V1.addElement(ST_StrValues.substring(0,j));
					ST_StrValues=ST_StrValues.substring(j+ST_StrSplitPara.length(),ST_StrValues.length());
					}
				}
			Vec_V1.addElement(ST_StrValues);
			String[] ST_StrTemp=new String[Vec_V1.size()];
			for (i=0;i<Vec_V1.size();i++) ST_StrTemp[i]=(String)Vec_V1.elementAt(i);
			//Vec_V1.removeAllElements();          
			return ST_StrTemp;
		}
		
		public String getSplitPara(){
			return ST_StrSplitPara;
		}
/*
//调试本例
	  public static void main(String args[]) {
	  	StringSplit zghTest1=new StringSplit("\"''","'");
	  	String ppp1[]=zghTest1.toArray();
	  	System.out.println(ppp1.length);
	  	for (int i=0;i<ppp1.length;i++)
	  		System.out.println(ppp1[i]);
	 			System.out.println("STOP");
	  	}
	*/
}