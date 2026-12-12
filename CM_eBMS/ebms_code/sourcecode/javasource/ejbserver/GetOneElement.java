/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package server.cm.ebms.cmc.share;
/**
 * Function：      	
 * Parameter:       无
 * Origina Author:  章桂华
 * Origina Date:    2001/1/5
 * Update Author:   章桂华
 * Update Date:     2002/2/23
 * Return Value：   无
 * Remark：					
 **/
import server.cm.ebms.cmc.share.*;
import server.cm.*;

import java.util.*;
import java.net.*;
import java.io.*;
import java.io.Serializable;

public class GetOneElement extends InvertFun implements Serializable{
  private static Hashtable Hashtable_Values;//开始时存放上传前的数据,接收到处理结果时存放处理的数据
	private static int i_StartElementPos,i_EndElementPos;

	public GetOneElement(){
		Hashtable_Values=new Hashtable();
		i_StartElementPos=0;
		i_EndElementPos=0;
		}
	
/**
	*function: 	getBeginAndEndPosition内部调用,
	*Parameter:	ST_DtdElementName----XML的DTD文档格式中元素的名称
	*return :		是否找到标志,TRUE-找到,反之FALSE
**/			
	private static boolean getBeginAndEndPosition(String ST_DtdElementName1){
		String ST_DtdElementName=ST_DtdElementName1.toLowerCase();
		i_StartElementPos=-1;
		i_EndElementPos=-1;
		for (int i=1;i<Hashtable_Values.size();i++){
			Integer IN_Count=new Integer(i);
			Vector Vector_Tmp1=(Vector)Hashtable_Values.get(IN_Count);
			String ST_ElenmentName=(String)Vector_Tmp1.elementAt(Vector_Tmp1.size()-1);//Vector_Tmp1最后一位是元素的名称
			ST_ElenmentName=ST_ElenmentName.toLowerCase();
			if (ST_DtdElementName.equals(ST_ElenmentName)){
				if (i_StartElementPos<0){	//得到起始位置
					i_StartElementPos=i;
					i_EndElementPos=i;
					}
				else
					i_EndElementPos=i;//得到最后位置
				}
			}
			if (i_StartElementPos<0) return false;
			else return true;
		}

/**
	*function: 	getMaxColCounts 得到处理结果的列的个数,注意:由于后台返回数据可能是可选,故要注意此问题
	*parameter:	ST_DtdElementName=----XML的DTD文档格式中元素的名称
	*return:		int
**/
	private static int getMaxColCounts(String ST_DtdElementName){
		return getMaxColCounts(i_StartElementPos,i_EndElementPos);
		}

/**
	*function: 	getMaxColCounts 得到处理结果的列的个数,注意:由于后台返回数据可能是可选,故要注意此问题
	*parameter:	i_Start---指从第几个VECTOR开始
	*						i_End-----指从第几个VECTOR结束
	*return:		int
**/
	private static int getMaxColCounts(int i_Start,int i_End){
		int i_Len=1;
		int i_End1=i_End;
		if (i_End1>Hashtable_Values.size()) i_End1=Hashtable_Values.size();
		for (int i=i_Start;i<=i_End;i++){
			Integer IN_Count=new Integer(i);
			Vector Vector_Tmp1 = (Vector)Hashtable_Values.get(IN_Count);
			if (Vector_Tmp1.size()-1>i_Len) i_Len=Vector_Tmp1.size()-1;//取出列的个数的最大值
			//Vector_Tmp1最后一位是元素的名称
			}
		return i_Len;
		}


/**
	*function: 	getRowCounts得到处理结果的记录个数
	*parameter:	ST_DtdElementName=----XML的DTD文档格式中元素的名称
	*return:		int
**/
	private static int getRowCounts(String ST_DtdElementName){
		return (i_EndElementPos-i_StartElementPos+1);
		}


/**Function	:	getValues 得到HASH表中所有的数据,返回一个二维数值,此二维数值的第一位是行,第二位是列
	*Parameter:	ST_DtdElementName=----XML的DTD文档格式中元素的名称
	*Result:		String[][]
	*						注意1:ST_Tmp1[i]中的记录个数有可能不一样,取决于后台XML返回的数据
	*						注意2:如果你有多条记录要返回,而你的XML返回格式数据中有没有放置数据的,
	*									请一定要记住返回空,因为如果没有在XML中返回,前台将少接受一个值
	*									例如以下XML返回以下三语句是:
	*									<servlettrade pers_name='王强' pers_tele='07553108767' 	pers_sex='男' pers_birth='19720921' pers_code='1999888' pers_position='深圳' stor_id='19980908922' /> 
	*									<servlettrade pers_name='钱强' pers_tele=' ' 						pers_sex='男' pers_birth='19771231' pers_code='1999889' pers_position='深圳' stor_id='19980908922' /> 
	*									<servlettrade pers_name='张强'						 							pers_sex='男' pers_birth='19750507' pers_code='1999889' pers_position='深圳' stor_id='19980908922' /> 
	*									其中第一句和第二句pers_tele属性都有,第三句没有pers_tele属性
	*									其中第二句和第三句pers_tele属性就在前台大不一样,
	*									第二句ST_Tmp1[i]中存放个数为7,而第三句最后ST_Tmp1[i]中存放个数为6,少了pers_tele
**/
	public static String[][] getValues(String ST_DtdElementName,Hashtable Hashtable_Xml){
		Hashtable_Values=Sorts((Hashtable)Hashtable_Xml.clone());
	    if (!getBeginAndEndPosition(ST_DtdElementName)) return null;
		Hashtable_Xml=Hashtable_Values;
    	int len1=getRowCounts(ST_DtdElementName);
		int len2=getMaxColCounts(ST_DtdElementName);		
		if ((len1<0)||(len2<0)) return null;
		String[][] ST_Tmp1=new String[len1][len2];
		Hashtable Hashtable_Values1=getElementRowXmlHash(ST_DtdElementName);
		for (int i=0;i<len1;i++) {
			Integer IN_Count=new Integer(i+1);
			Vector Vector_Tmp1=(Vector)Hashtable_Values1.get(IN_Count);
			for (int j=0;j<Vector_Tmp1.size()-1;j++){//Vector_Tmp1最后一位是XML元素的名称
					XmlDtdAttObj XmlDtdAttObj_Tmp1=(XmlDtdAttObj)Vector_Tmp1.elementAt(j);
					ST_Tmp1[i][j]=XmlDtdAttObj_Tmp1.getDtdAttValue();
				}
			}
		return ST_Tmp1;
		}

/**Function	:	getElementRowXmlHash返回对应元素名是ST_DtdElementName的XML处理结果
	*Parameter:	ST_DtdElementName=----XML的DTD文档格式中元素的名称
	*Result:		Hashtable
**/
	private static Hashtable getElementRowXmlHash(String ST_DtdElementName){
		Hashtable Hashtable_Find=new Hashtable();
		int i_Count=1;
		for (int i=i_StartElementPos;i<=i_EndElementPos;i++) {
			Integer IN_Count=new Integer(i);
			Vector Vector_Tmp1=(Vector)Hashtable_Values.get(IN_Count);
			IN_Count=new Integer(i_Count++);
			Hashtable_Find.put(IN_Count,(Object)Vector_Tmp1);//Vector_Tmp1最后一个是元素的名称,String类型
			}
		return Hashtable_Find;//注意:自己的Hashtable中的用get取值时,一定要从Integer(1)开始!!!!!
		}

	private static Hashtable Sorts(Hashtable Hashtable_Xml){
		Hashtable Hashtable_Xml1=Hashtable_Xml;
		Vector Vector_Tmp1=new Vector();
		int j=0;
		Hashtable Hashtable_Xml2=new Hashtable();
		String ST_Key;
		//if (Hashtable_Xml1==null) 
		if (Hashtable_Xml1==null) return null;
		int i_Len1=Hashtable_Xml1.size();
		while (Hashtable_Xml1.size()>0){
			ST_Key=null;
			for (int i=0;i<i_Len1;i++){
				Vector_Tmp1=(Vector)Hashtable_Xml1.get(new Integer(i));
				if (Vector_Tmp1==null) continue;
				if (ST_Key==null) {
					ST_Key=(String)Vector_Tmp1.elementAt(Vector_Tmp1.size()-1);
					Hashtable_Xml2.put(new Integer(j++),Vector_Tmp1);
					Hashtable_Xml1.remove(new Integer(i));
					continue;
					}
				String ST_Search=(String)Vector_Tmp1.elementAt(Vector_Tmp1.size()-1);
				if (ST_Search.equals(ST_Key)){
					Hashtable_Xml2.put(new Integer(j++),Vector_Tmp1);
					Hashtable_Xml1.remove(new Integer(i));
					}
				}
			}
		return Hashtable_Xml2;
		}
	/*
	public static void 	main(String args[]){
		Vector Vector_Tmp1=new Vector();
		Hashtable Hashtable_Tmp1=new Hashtable();
		
		XmlDtdAttObj XmlDtdAttObj_Tmp1=new XmlDtdAttObj("a11","a11");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		XmlDtdAttObj_Tmp1=new XmlDtdAttObj("a12","a2");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		XmlDtdAttObj_Tmp1=new XmlDtdAttObj("a13","3");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		Vector_Tmp1.add("A1");		
		Hashtable_Tmp1.put(new Integer(0),Vector_Tmp1);
		
		Vector_Tmp1=new Vector();
		XmlDtdAttObj_Tmp1=new XmlDtdAttObj("B11","b11");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		XmlDtdAttObj_Tmp1=new XmlDtdAttObj("B12","b12");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		XmlDtdAttObj_Tmp1=new XmlDtdAttObj("B13","b13");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		Vector_Tmp1.add("B1");
		Hashtable_Tmp1.put(new Integer(1),Vector_Tmp1);

		Vector_Tmp1=new Vector();
		XmlDtdAttObj_Tmp1=new XmlDtdAttObj("A21","a21");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		XmlDtdAttObj_Tmp1=new XmlDtdAttObj("A22","a22");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		XmlDtdAttObj_Tmp1=new XmlDtdAttObj("A23","a23");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		Vector_Tmp1.add("A1");
		Hashtable_Tmp1.put(new Integer(2),Vector_Tmp1);
		
		Vector_Tmp1=new Vector();
		XmlDtdAttObj_Tmp1=new XmlDtdAttObj("B21","b21");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		XmlDtdAttObj_Tmp1=new XmlDtdAttObj("B22","b22");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		XmlDtdAttObj_Tmp1=new XmlDtdAttObj("B23","b23");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		Vector_Tmp1.add("B1");
		Hashtable_Tmp1.put(new Integer(3),Vector_Tmp1);

		Vector_Tmp1=new Vector();
		XmlDtdAttObj_Tmp1=new XmlDtdAttObj("a11","a31");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		XmlDtdAttObj_Tmp1=new XmlDtdAttObj("a12","a32");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		XmlDtdAttObj_Tmp1=new XmlDtdAttObj("a13","a33");
		Vector_Tmp1.add(XmlDtdAttObj_Tmp1);
		Vector_Tmp1.add("A1");
		Hashtable_Tmp1.put(new Integer(4),Vector_Tmp1);

		String[][] ST_Tmp1=getValues("B1",Hashtable_Tmp1);
		for (int i=0;i<ST_Tmp1.length;i++)
			for (int j=0;j<ST_Tmp1[i].length;j++)
				System.out.println("ST_Tmp1["+i+"]["+j+"] is "+ST_Tmp1[i][j]);
		}
*/
}
