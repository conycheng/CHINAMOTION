/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;

/*
Function：	传送数据的通用模块,本模块支持多个XML元素的处理,也支持一个XML元素的多条记录处理
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	
Author：		章桂华
Updated：		
Date：			2000-10-12
*/

import client.cm.ebms.cmc.share.*;
import client.cm.*;

import java.util.*;
import java.net.*;
import org.xml.sax.*;
import java.io.*;
import org.xml.sax.helpers.ParserFactory;
import java.io.Serializable;

public class ClientTranslate  extends CMCFraObj  implements Serializable{// extends HandlerBase
  private static final String  DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
  private PrintWriter out;
  private Hashtable Hashtable_Values;//开始时存放上传前的数据,接收到处理结果时存放处理的数据
  private Vector Vector_XmlDTDElementName;//XML中要用到的所有元素的集合
  private String ST_DTDFileName;
  private String ST_ServletFileName;
	private String ST_ClientURL;
  private String ST_ServerURL;
  private String ST_ErrorMsg;
  private boolean bLogin;
   
  private int	intErrorNo=1;	//-1 DTD文件 not found
														//-2 一般错误
														//-3 警告错误
														//-4 致命错误
														//-5 一般错误
														//-6 创建OBJECT错误
														//-7 XML错误
														
	private int i_StartElementPos,i_EndElementPos;

/**Function	:	setDTDFileName-----设置DTD文件名
	*Parameter:	ST_DTDFileName-----DTD文件名
	*Result:		
**/
	public void setLogin(boolean bLogin){
		this.bLogin=bLogin;
		}

/**Function	:	setDTDFileName-----设置DTD文件名
	*Parameter:	ST_DTDFileName-----DTD文件名
	*Result:		
**/
	public void setDTDFileName(String ST_DTDFileName){
		this.ST_DTDFileName=ST_DTDFileName;
		}

/**Function	:	setXmlDTDElementName-设置要上传的XML中要用到的所有元素的集合
	*Parameter:	Vector_XmlDTDElementName--XML中要用到的所有元素的集合
	*						//它的个数必须与HASH个数一样
	*Result:		
**/
	public void setXmlDTDElementName(Vector Vector_XmlDTDElementName){//它的个数必须与HASH个数一样
		this.Vector_XmlDTDElementName=Vector_XmlDTDElementName;
		}

/**Function	:	setServletFileName-设置调用的SERVLET文件名
	*Parameter:	ST_ServletFileName-----SERVLET文件名
	*Result:		
**/
	public void setServletFileName(String ST_ServletFileName){
		this.ST_ServletFileName=ST_ServletFileName;
		}

/**Function	:	setClientURL-设置调用的客户端的IP和端口号
	*Parameter:	setClientURL-客户端的IP和端口号
	*Result:		
**/
	public void setClientURL(String ST_ClientURL){
		this.ST_ClientURL=ST_ClientURL;
		}
	
/**Function	:	setServerURL-设置调用的远端的IP和端口号
	*Parameter:	ST_ServerURL-远端的IP和端口号
	*Result:		
**/
	public void setServerURL(String ST_ServerURL){
		this.ST_ServerURL=ST_ServerURL;
		}

/**Function	:	setDealHashtable-设置待向SERVLET上传的XML数据的HASHA表数据
	*Parameter:	Hashtable_Values-待向SERVLET上传的XML数据的HASHA表数据
	*Result:		
**/
	public void setDealHashtable(Hashtable Hashtable_Values){
		this.Hashtable_Values=Hashtable_Values;
		}

/**
	*function: 	getErrorNo得到本次处理错误标志值(=0对,非0错)
	*parameter:	
	*return:		int
**/
	public int getErrorNo(){
		return  this.intErrorNo;
	}
	
/**
	*function: 	getErrorMsg得到本次处理错误信息值
	*parameter:	
	*return:		String
**/
	public String getErrorMsg(){
		return this.ST_ErrorMsg;
		}

/**
	*function: 	getMaxColCounts得到处理结果的列的个数,注意:由于后台返回数据可能是可选,故要注意此问题
	*parameter:	
	*return:		int
**/
	public int getMaxColCounts(){
		return getMaxColCounts(1,this.Hashtable_Values.size());
		}

/**
	*function: 	getMaxColCounts得到处理结果的列的个数,注意:由于后台返回数据可能是可选,故要注意此问题
	*parameter:	ST_DtdElementName=----XML的DTD文档格式中元素的名称
	*return:		int
**/
	public int getMaxColCounts(String ST_DtdElementName){
		if (!getBeginAndEndPosition(ST_DtdElementName)) return -1;
		return getMaxColCounts(this.i_StartElementPos,this.i_EndElementPos);
		}

/**Function	:	getAllRowXmlHash 返回所有XML处理结果
	*Parameter:	
	*Result:		Hashtable
**/
	public Hashtable getAllRowXmlHash(){
		return this.Hashtable_Values;//注意:Hashtable中的植用Api-get时,一定要从Integer(1)开始!!!!!
																	//this.Hashtable_Values中的元素Vector的最后一个值是XML元素的名称,String类型
	}

/**Function	:	getElementRowXmlHash返回对应元素名是ST_DtdElementName的XML处理结果
	*Parameter:	ST_DtdElementName=----XML的DTD文档格式中元素的名称
	*Result:		Hashtable
**/
	private Hashtable getElementRowXmlHash(String ST_DtdElementName){
		if (!getBeginAndEndPosition(ST_DtdElementName)) return null;
		Hashtable Hashtable_Find=new Hashtable();
		int i_Count=1;
		for (int i=this.i_StartElementPos;i<=this.i_EndElementPos;i++) {
			Integer IN_Count=new Integer(i);
			Vector Vector_Tmp1=(Vector)this.Hashtable_Values.get(IN_Count);
			IN_Count=new Integer(i_Count++);
			Hashtable_Find.put(IN_Count,(Object)Vector_Tmp1);//Vector_Tmp1最后一个是元素的名称,String类型
			}
		return Hashtable_Find;//注意:自己的Hashtable中的用get取值时,一定要从Integer(1)开始!!!!!
	}

/**Function	:	getAllColStringHash 返回所有XML处理结果
	*
	*  						zhongxueming的HASH格式:					
	*  						zhongxueming_hash               
	*  							/      			\                    
	*  					Vector				Vector...							
	*  					/			\                              
	*  				/					\                            
	*  String(同一字段) String(同一数据库字段)... 
	*  																						
	*Parameter:	
	*Result:		zhongxueming的HASH格式(以字段的值为Vector元素的HASH)
**/
	public Hashtable getAllColStringHash(){//此次返回的是zhongxueming 的处理页面添加、删除、修改的HASH的表结构
		Hashtable Hashtable_Values1=new Hashtable();
		String[][] ST_RtnValue=getAllRowColString();
		int len1=getRowCounts();
		int len2=getMaxColCounts();
		if ((len1<0)||(len2<0)) return null;
		for (int i=0;i<len2;i++){
			Vector Vector_Tmp1=new Vector();
			for (int j=0;j<len1;j++) Vector_Tmp1.add(ST_RtnValue[j][i]);
			Integer IN_Count=new Integer(i);
			Hashtable_Values1.put(IN_Count,Vector_Tmp1);
			}
		return Hashtable_Values1;//注意:zhongxueming的Hashtable中的植用Api-get时,一定要从Integer(0)开始!!!!!
		}

/**Function	:	getElementColStringHash 返回所有XML处理结果
	*
	*  						zhongxueming的HASH格式:					
	*  						zhongxueming_hash               
	*  							/      			\                    
	*  					Vector				Vector...							
	*  					/			\                              
	*  				/					\                            
	*  String(同一字段) String(同一数据库字段)... 
	*  																						
	*Parameter:	ST_DtdElementName=----XML的DTD文档格式中元素的名称
	*Result:		zhongxueming的HASH格式(以字段的值为Vector元素的HASH)
**/
	public Hashtable getElementColStringHash(String ST_DtdElementName){//此次返回的是zhongxueming 的处理页面添加、删除、修改的HASH的表结构
		Hashtable Hashtable_Values1=new Hashtable();
		String[][] ST_RtnValue=getElementRowColString(ST_DtdElementName);
		if (ST_RtnValue==null) return null;
		int len1=getRowCounts(ST_DtdElementName);
		int len2=getMaxColCounts(ST_DtdElementName);
		if ((len1<0)||(len2<0)) return null;
		for (int i=0;i<len2;i++){
			Vector Vector_Tmp1=new Vector();
			for (int j=0;j<len1;j++) Vector_Tmp1.add(ST_RtnValue[j][i]);
			Integer IN_Count=new Integer(i);
			Hashtable_Values1.put(IN_Count,Vector_Tmp1);
			}
		return Hashtable_Values1;//注意:zhongxueming的Hashtable中的植用Api-get时,一定要从Integer(0)开始!!!!!
		}

/**
	*function: 	getRowCounts得到处理结果的记录个数
	*parameter:	
	*return:		int
**/
	public int getRowCounts(){
		return this.Hashtable_Values.size();
		}  
	
/**
	*function: 	getRowCounts得到处理结果的记录个数
	*parameter:	ST_DtdElementName=----XML的DTD文档格式中元素的名称
	*return:		int
**/
	public int getRowCounts(String ST_DtdElementName){
		if (!getBeginAndEndPosition(ST_DtdElementName)) return -1;
		return (this.i_EndElementPos-this.i_StartElementPos+1);
		}

/**Function	:	getElementRowColString得到HASH表中所有的数据,返回一个二维数值,此二维数值的第一位是行,第二位是列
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
	public String[][] getElementRowColString(String ST_DtdElementName){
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
	
/**Function	:	getAllRowColResults得到所有元素的HASH表的数据,返回一个二维数值,此二维数值的第一位是行,第二位是列
	*Parameter:	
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
	public String[][] getAllRowColString(){
		int len1=getRowCounts();
		int len2=getMaxColCounts();
		if ((len1<0)||(len2<0)) return null;
		String[][] ST_Tmp1=new String[len1][len2];
		for (int i=0;i<len1;i++) {
			Integer IN_Count=new Integer(i+1);
			Vector Vector_Tmp1=(Vector)this.Hashtable_Values.get(IN_Count);
			for (int j=0;j<Vector_Tmp1.size()-1;j++){//Vector_Tmp1最后一位是元素的名称
					XmlDtdAttObj XmlDtdAttObj_Tmp1=(XmlDtdAttObj)Vector_Tmp1.elementAt(j);
					ST_Tmp1[i][j]=XmlDtdAttObj_Tmp1.getDtdAttValue();
				}
			}
		return ST_Tmp1;
	}

/**
	*function: 	TranslateData,开始上传数据
	*parameter:	
	*return:		
**/
  public void TranslateData() {
  	Vector Vector_Values;
  	int i,lenghtXML,j;
  	String ST_XmlDisplayHead=new String("");
  	Integer IN_Count=new Integer(0);
		XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl();
		XmlDtdAttObj XmlDtdAttObj_Tmp1;
  	if (this.Hashtable_Values.isEmpty()){
    	System.out.println("It is Wrong of ClientTranslate.TranslateData()...this.Hashtable_Values.isEmpty()");
    	this.intErrorNo=-1;
    	this.ST_ErrorMsg="上传值为空错误!";
    	return;
    	}
		if (!this.bLogin)
	    if (this.Hashtable_Values.size()	< 2) {
	    	System.out.println("It is Wrong of ClientTranslate.TranslateData()...this.Hashtable_Values.size()	< 2");
	    	this.intErrorNo=-1;
	    	this.ST_ErrorMsg="上传元素值个数少于2错误!";    	
	    	return;
	    	}
  	
  	if (this.Hashtable_Values.size() != this.Vector_XmlDTDElementName.size()) {
  		System.out.println("It is Wrong of ClientTranslate.TranslateData()...this.Hashtable_Values.size() != this.Vector_XmlDTDElementName.size()");
    	this.intErrorNo=-1;
    	this.ST_ErrorMsg="上传元素值个数与元素的明细值错误!";
  		return;
  		}

		ST_XmlDisplayHead="<?xml version='1.0'?> ";
		ST_XmlDisplayHead+="<!DOCTYPE clientsystem SYSTEM '"+ST_ClientURL+ST_DTDFileName+"'>";
		IN_Count=new Integer(0);
		Vector_Values=(Vector)this.Hashtable_Values.get(IN_Count);
  	if (Vector_Values.isEmpty()){
    	System.out.println("It is Wrong of ClientTranslate.TranslateData()...Vector_Values.isEmpty()");
    	this.ST_ErrorMsg="上传元素值不存在错误!";
    	this.intErrorNo=-1;
    	return;
    	}
  	lenghtXML=Vector_Values.size();
    if (lenghtXML	< 1) {
    	System.out.println("It is Wrong of ClientTranslate.TranslateData()...lenghtXML	< 1");
    	this.ST_ErrorMsg="上传元素值为空错误!";
    	this.intErrorNo=-1;
    	return;
    	}
   	try {
			URL url = new URL(ST_ServerURL+this.ST_ServletFileName);
			BufferedReader msgStream = new BufferedReader(new InputStreamReader(System.in));
			URLConnection urlc = url.openConnection();
			urlc.setDoOutput(true);
			urlc.setDoInput(true);
			//PrintWriter pw = new PrintWriter(new OutputStreamWriter(urlc.getOutputStream()), true);
			PrintWriter pw = new PrintWriter(new OutputStreamWriter(urlc.getOutputStream(),"gb2312"), true);
			for (j=0;j<this.Hashtable_Values.size();j++){
//				System.out.println("2+++++++++++++++++++++++++++");
				String ST_XmlElementName=(String)Vector_XmlDTDElementName.elementAt(j);
				ST_XmlDisplayHead+="<"+ ST_XmlElementName+" ";
				IN_Count=new Integer(j);
				Vector_Values=(Vector)this.Hashtable_Values.get(IN_Count);
				lenghtXML=Vector_Values.size();
				for (i=0;i<lenghtXML;i++){
					String ST_Tmp1="";
					XmlDtdAttObj_Tmp1=(XmlDtdAttObj)Vector_Values.elementAt(i);
					ST_Tmp1=XmlDtdAttObj_Tmp1.getDtdAttName()+" ='";
					String ST_Tmp2=XmlDtdAttObj_Tmp1.getDtdAttValue();
					if (ST_Tmp2==null) ST_Tmp2="";
					XmlStrRepl_Tmp1.setXmlStrRepl(ST_Tmp2);
					//System.out.println("XmlDtdAttObj_Tmp1.getDtdAttValue() is "+XmlDtdAttObj_Tmp1.getDtdAttValue());
					ST_Tmp1+=XmlStrRepl_Tmp1.beginReplace()+"'";
					ST_XmlDisplayHead+=ST_Tmp1+" ";
					}
				if (j>0) ST_XmlDisplayHead+=" /> ";
					else	ST_XmlDisplayHead+="> ";
				}
			ST_XmlDisplayHead+="</clientsystem>";
			System.out.println(ST_XmlDisplayHead);
			pw.println(ST_XmlDisplayHead);
			deployXmlHandler(urlc);
   		}
   	catch (FileNotFoundException fnfe) {
			this.intErrorNo=-1;
    	this.ST_ErrorMsg="XML处理异常错误!";
     	fnfe.printStackTrace();
   		}        
   	catch (Exception e) {
			this.intErrorNo=-2;
    	this.ST_ErrorMsg="异常错误!";
      e.printStackTrace();
   		}
		}

/**
	*deployXmlHandler--内部调用,连接XML处理句柄与CLIENTTRANSLATE之间的桥梁
**/
	private void deployXmlHandler(URLConnection urlc){
		try{
			HandlerBase HandlerBase_handler;
			HandlerBase_handler = new XmlHandler();
			Parser parser = ParserFactory.makeParser(DEFAULT_PARSER_NAME);
			parser.setDocumentHandler(HandlerBase_handler );
			parser.setErrorHandler(HandlerBase_handler );
			//parser.parse(new InputSource(new BufferedReader( 					new InputStreamReader(urlc.getInputStream()))));
			parser.parse(new InputSource(new BufferedReader(new InputStreamReader(urlc.getInputStream(),"gb2312"))));
			if (!((XmlHandler)HandlerBase_handler).isSuccess()) {
    		this.ST_ErrorMsg="XML数据拆包错误!";
				this.intErrorNo=-1;
				}
			else {
				this.Hashtable_Values=((XmlHandler)HandlerBase_handler).getData();
				this.Hashtable_Values=Sorts((Hashtable)this.Hashtable_Values.clone());
				}
			dealXmlRtnValue();
			}
   		catch (Exception e) {
				this.intErrorNo=-2;
    		this.ST_ErrorMsg="XML处理错误!";				
      	System.out.println(e.toString());
   		}
		}

/**
	*function: 	内部调用getAttErr函数，作为XML出口处理,检查后台SERVLET处理结果是否对
**/
	private void dealXmlRtnValue(){
		int i;
		Integer IN_Count=new Integer(0);
		Vector Vector_Tmp1=(Vector)this.Hashtable_Values.get(IN_Count);
		XmlDtdAttObj XmlDtdAttObj_Tmp1=new XmlDtdAttObj("","");
		for (i=0;i<Vector_Tmp1.size()-1;i++){//Vector_Tmp1最后一位是元素的名称
			XmlDtdAttObj_Tmp1=(XmlDtdAttObj)Vector_Tmp1.elementAt(i);
			if (XmlDtdAttObj_Tmp1.getDtdAttName().equals("errorno")){
				if (XmlDtdAttObj_Tmp1.getDtdAttValue().equals("0")){
					Integer IN_Tmp1=Integer.valueOf(XmlDtdAttObj_Tmp1.getDtdAttValue());
					this.intErrorNo=IN_Tmp1.intValue();
					this.ST_ErrorMsg="";
					break;
					}
					else{
					this.intErrorNo=-7;
					this.ST_ErrorMsg=XmlDtdAttObj_Tmp1.getDtdAttValue();
					break;
					}
				}
			}
		this.Hashtable_Values.remove(IN_Count);
		}

/**
	*function: 	getBeginAndEndPosition内部调用,
	*Parameter:	ST_DtdElementName----XML的DTD文档格式中元素的名称
	*return :		是否找到标志,TRUE-找到,反之FALSE
**/			
	private boolean getBeginAndEndPosition(String ST_DtdElementName1){
		String ST_DtdElementName=ST_DtdElementName1.toLowerCase();
		this.i_StartElementPos=-1;
		this.i_EndElementPos=-1;
		for (int i=1;i<=this.Hashtable_Values.size();i++){
			Integer IN_Count=new Integer(i);
			Vector Vector_Tmp1=(Vector)this.Hashtable_Values.get(IN_Count);
			String ST_ElenmentName=(String)Vector_Tmp1.elementAt(Vector_Tmp1.size()-1);//Vector_Tmp1最后一位是元素的名称
			ST_ElenmentName=ST_ElenmentName.toLowerCase();
			if (ST_DtdElementName.equals(ST_ElenmentName)){
				if (this.i_StartElementPos<0){	//得到起始位置
					this.i_StartElementPos=i;
					this.i_EndElementPos=i;
					}
				else
					this.i_EndElementPos=i;//得到最后位置
				}
			}
			if (this.i_StartElementPos<0) return false;
			else return true;
		}

/**
	*function: 	getMaxColCounts得到处理结果的列的个数,注意:由于后台返回数据可能是可选,故要注意此问题
	*parameter:	i_Start---指从第几个VECTOR开始
	*						i_End-----指从第几个VECTOR结束
	*return:		int
**/
	private int getMaxColCounts(int i_Start,int i_End){
		int i_Len=1;
		int i_End1=i_End;
		if (i_End1>this.Hashtable_Values.size()) i_End1=this.Hashtable_Values.size();
		for (int i=i_Start;i<=i_End;i++){
			Integer IN_Count=new Integer(i);
			Vector Vector_Tmp1 = (Vector)this.Hashtable_Values.get(IN_Count);
			if (Vector_Tmp1.size()-1>i_Len) i_Len=Vector_Tmp1.size()-1;//取出列的个数的最大值
			//Vector_Tmp1最后一位是元素的名称
			}
		return i_Len;
		}

	private Hashtable Sorts(Hashtable Hashtable_Xml){
		Hashtable Hashtable_Xml1=Hashtable_Xml;
		Vector Vector_Tmp1=new Vector();
		int j=0;
		Hashtable Hashtable_Xml2=new Hashtable();
		String ST_Key;
		if (Hashtable_Xml1==null) return null;
		int i_Len1=Hashtable_Xml1.size();
		while (Hashtable_Xml1.size()>0){
			ST_Key=null;
			for (int i=0;i<i_Len1;i++){
				Vector_Tmp1=(Vector)Hashtable_Xml1.get(new Integer(i));
				if (Vector_Tmp1==null) continue;
				if (ST_Key==null) {
					ST_Key=(String)Vector_Tmp1.elementAt(Vector_Tmp1.size()-1);
					System.out.println("ST_Key= "+ST_Key);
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


/**
	*function:	init---初始化
	*/
	private void init(){
		this.intErrorNo=1;
		this.Hashtable_Values=new Hashtable();
		this.ST_DTDFileName=new String("");
		this.ST_ErrorMsg=new String("");
		this.ST_ServletFileName=new String("");
		this.bLogin=false;
    try {
      out = new PrintWriter(new OutputStreamWriter(System.out, "UTF8"));//"UTF8""gb2312"
    	} 
    catch (UnsupportedEncodingException e) {
    	this.intErrorNo=-6;
    	this.ST_ErrorMsg="不能建立OutputStreamWriter错误!";
  		}
		}

  public ClientTranslate() {
  	init();
		}
}
