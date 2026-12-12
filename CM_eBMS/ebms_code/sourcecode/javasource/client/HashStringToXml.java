/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;

/**
	*Function：	转换 zhongxueming 的处理页面添加、删除、修改的HASH到zhangguihua上传XML数据之前的HASH的共用模块
  *
	*  						zhongxueming的HASH格式:														zhangguihua的HASH格式:   
	*  						zhongxueming_hash                   							 	zhongxueming_hash
	*  							/      			\                       										/      			\           
	*  					Vector				Vector...						      								Vector				Vector...			
	*  					/			\                                 								/			\                     
	*  				/					\                               							/					\                   
	*  String(同一字段) String(同一数据库字段)...   XmlDtdAttObj(不同数据库字段) XmlDtdAttObj(不同数据库字段)...
	*  																												/			   \                     
	*  																											/		         \                     
	*  																		XmlDtdName(元素属性名称)   XmlDtdName(元素属性名称的值)
  *
  *Designed：	深圳润迅信息技术有限公司eBMS项目组
  *Parameter：	
  *Author：		章桂华
  *Updated：		
  *Date：			2000-10-12
*/

import client.cm.ebms.cmc.share.*;
import client.cm.*;

import java.util.*;
import java.net.*;
import org.xml.sax.*;
import java.io.*;
import org.xml.sax.helpers.ParserFactory;
import java.io.Serializable;

public class HashStringToXml   extends CMCFraObj  implements Serializable{// extends HandlerBase
	public Vector Vector_XmlDTDElementName;	//必须要上传的XML元素的名称的集合(String)
	public Vector Vector_DtdAttName;				//必须要上传的XML元素属性的名称的集合(String)
	public XiTong XiTong_Value;

	/**
		*转换 zhongxueming 的处理页面添加、删除、修改的HASH到zhangguihua上传XML数据之前的HASH的共用模块
	**/
	public HashStringToXml(){
		Vector_XmlDTDElementName=new Vector();
		}
	
	/**
		*function:	setVectorXmlDtdName-转换zhongxueming的处理页面添加、删除、修改的HASH到zhangguihua上传XML数据的HASH表时要用到的XML元素属性的名称的集合
		*Parameter:	Vector_XmlDTDElementName-要用到的XML元素的名称的集合
		*Return:		
		*						注意:调用ConvertStringToXmlDtd之前一定要调用 setVectorXmlDtdName
	**/  
	public void 	setVectorXmlDtdName(Vector Vector_XmlDTDElementName){
		this.Vector_XmlDTDElementName=Vector_XmlDTDElementName;
		}

	/**
		*function:	setVectorDtdAttName-转换zhongxueming的处理页面添加、删除、修改的HASH到zhangguihua上传XML数据的HASH表时要用到的XML元素属性的名称的集合
		*Parameter:	Vector_DtdAttName-要用到的XML元素属性的名称的集合
		*Return:		
		*						注意:调用ConvertStringToXmlDtd之前一定要调用 setVectorDtdAttName
	**/  
	public void 	setVectorDtdAttName(Vector Vector_DtdAttName){
		this.Vector_DtdAttName=Vector_DtdAttName;
		}

	/**
		*function:	setXiTong-得到第一条XML元素属性的名称的集合
		*Parameter:	
		*Return:		
		*						注意:调用ConvertStringToXmlDtd之前一定要调用 setXiTong
	**/  
	public void setXiTong(XiTong XiTong_Value1){
		this.XiTong_Value=XiTong_Value1;
		}

	/**
		*function:	getVectorXmlDtdName-转换zhangguihua上传XML数据的HASH表时要用到的XML元素属性的名称的集合到zhongxueming的处理页面添加、删除、修改的HASH
		*Parameter:	
		*Return:		Vector_XmlDTDElementName-要用到的XML元素的名称的集合
		*						注意:调用ConvertXmlDtdToString之后一定要调用 getVectorXmlDtdName,才能使用ClientTranslate
	**/  
	public Vector 	getVectorXmlDtdName(){
		return this.Vector_XmlDTDElementName;
		}

	/**
		*function:		ConvertStringToXmlDtd-转换zhongxueming的处理页面添加、删除、修改的HASH到zhangguihua上传XML数据的HASH表
		*Parameter:			
		*Return:				
		*							注意:调用ConvertStringToXmlDtd之前一定要调用 setVectorDtdName 和 setXiTong
	**/
	public Hashtable ConvertStringToXmlDtd(Hashtable Hashtable_String1){//Hashtable_String1的KEY从0开始,而结果的HASH从1开始
		Hashtable Hashtable_String=Hashtable_String1;
		Hashtable Hashtable_XmlDtd=new Hashtable();
		Vector Vector_XmlDTDElementName1=new Vector();
		XmlDtdAttObj XmlDtdAttObj_Temp1;
		Integer IN_Count;
		Vector Vector_Tmp1;
		int	i_LenString,i_Len1,i_Len2;
		if (Hashtable_String==null) return null;
		i_LenString=Hashtable_String.size();
		if (i_LenString<=0) return null;
		
		//数据库字段个数要与设置的XML元素属性的名称的个数一致
		if (Vector_DtdAttName.size()!=i_LenString) return null;
		
		IN_Count=new Integer(0);
		Vector_Tmp1=(Vector)Hashtable_String.get(IN_Count);
		if (Vector_Tmp1==null) return null;		
		i_Len1=Vector_Tmp1.size();
		if (i_Len1<=0) return null;
		if (this.Vector_XmlDTDElementName==null)  return null;
		if (this.Vector_XmlDTDElementName.size()<=0)  return null;
		
		//数据库记录个数要与设置的XML元素的名称的个数一致
		if (i_Len1 != this.Vector_XmlDTDElementName.size()) return null;
		
		for (int j=0;j<i_Len1;j++){
			Vector Vector_Tmp2=new Vector();
			for (int i=0;i<i_LenString;i++){
				IN_Count=new Integer(i);
				Vector_Tmp1=(Vector)Hashtable_String.get(IN_Count);
				XmlDtdAttObj_Temp1=new XmlDtdAttObj((String)Vector_DtdAttName.elementAt(i),(String)Vector_Tmp1.elementAt(j));
				Vector_Tmp2.add(XmlDtdAttObj_Temp1);
				}
			IN_Count=new Integer(j+2);//1要留给下面的系统XML
			Hashtable_XmlDtd.put(IN_Count,Vector_Tmp2);
			}
		Vector_Tmp1=new Vector();
		XmlDtdAttObj_Temp1=new XmlDtdAttObj("user_name",this.XiTong_Value.getDTDNameValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj("password",this.XiTong_Value.getDTDPasswdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		XmlDtdAttObj_Temp1=new XmlDtdAttObj("system_id",this.XiTong_Value.getDTDSystemIdValue());
		Vector_Tmp1.add((Object)XmlDtdAttObj_Temp1);
		IN_Count=new Integer(1);
		Hashtable_XmlDtd.put(IN_Count,(Object)Vector_Tmp1);//加到HASH表,第一条XML语句是系统信息
		
		//重新设置你的XML元素的名称的集合
		this.Vector_XmlDTDElementName.add(0,"clientsystem");//加入这一个记录所对应的XML元素名称,如果有多条XML记录,一定有同样的XML元素名称个数

		return Hashtable_XmlDtd;
		}
}
