/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package server.cm.ebms.cmc.share;

/**
 * Function：      	公共替换字符串处理的模块，目的是在用XML传递数据时，要将一
 										些保留的字符替换为XML的实体参考； 										
 * Parameter:       无
 * Origina Author:  章桂华
 * Origina Date:    2001/1/5
 * Update Author:   章桂华
 * Update Date:     2002/2/23
 * Return Value：   无
 * Remark：					无
 **/
import server.cm.*;

import java.util.*;
import java.net.*;
import java.io.*;

public class XmlStrRepl extends CMCProObj implements Serializable,Comparable{
		public  static String ST_StrXmlValues=new String("");
		public  Vector V_OrionStr=new Vector();
		public  Vector V_ReplStr=new Vector();
		
		public XmlStrRepl() {
				XmlStrInit();
			}
/**
	支持重载
*/
		public XmlStrRepl(String ST_StrXmlValues1) {
				ST_StrXmlValues=ST_StrXmlValues1;
				XmlStrInit();
			}

		public int compareTo(Object o) throws ClassCastException{
			return 0;
		}

/**
	function:				XmlStrInit将特殊字符初始化
	Parameter:			
	Return:					
*/
		public void XmlStrInit(){
			V_OrionStr.add("&");
			V_OrionStr.add("<");
			V_OrionStr.add(">");
			V_OrionStr.add("'");
			V_OrionStr.add("\"");
			V_OrionStr.add("null");

			V_ReplStr.add("&amp;");
			V_ReplStr.add("&lt;");
			V_ReplStr.add("&gt;");
			V_ReplStr.add("&apos;");
			V_ReplStr.add("&quot;");
			V_ReplStr.add("");
			}

/**
	function:				setSearchVect，重新设置特殊字符的矢量表
	Parameter:			V_ReplStr 新的特殊字符的矢量表
	Return:					
*/
		public void setSearchVect(Vector V_ReplStr1,Vector V_OrionStr1){
			V_ReplStr=V_ReplStr1;
			V_OrionStr=V_OrionStr1;
			}

/**
	function:				getSearchVect，查询特殊字符的矢量表
	Parameter:			
	Return:					返回特殊字符的矢量表
*/
		public Vector getSearchVect(){
			return V_ReplStr;
			}

/**
	function:				setXmlStrRepl，设置待处理的字符串
	Parameter:			ST_StrXmlValues 待处理的字符串
	Return:					
*/
		public void setXmlStrRepl(String ST_StrXmlValues1) {
			ST_StrXmlValues=ST_StrXmlValues1;
			}

/**
	function:				beginReplace，执行将预先指定好的字符串替换为DTD指定的内部实体
	Parameter:			
	Return:					返回已替换好/处理的字符串
*/
		public String beginReplace() {
			String ST_StrXmlResult=new String("");	
			ST_StrXmlResult=ST_StrXmlValues;
			if (ST_StrXmlResult==null) {
				System.out.println("It is wrong Of XmlStrRepl.beginReplace()!");
				return "";
				}
			if (ST_StrXmlResult.length()<=0) return ST_StrXmlResult;
			StringSplit SP_Split1=new StringSplit("","||");
			int i,j;
			for (i=0;i<V_ReplStr.size();i++){
				SP_Split1.ResetString(ST_StrXmlResult,(String)(V_OrionStr.elementAt(i)));
				String[] ST_StrTmp1=SP_Split1.toArray();				
				String   ST_RepStr1=(String)V_ReplStr.elementAt(i);
				ST_StrXmlResult=ST_StrTmp1[0];
				for (j=1;j<ST_StrTmp1.length;j++)	ST_StrXmlResult+=ST_RepStr1+ST_StrTmp1[j];
				}
			return ST_StrXmlResult;			
			}
	
/**
//调试本例
	  public static void main(String args[]) {
	  	XmlStrRepl zghTest1=new XmlStrRepl("11<22>33`\"44'55'>>\"\"");
	  	System.out.println("resu  = "+zghTest1.beginReplace());	  	
	  	}
	  */
}
