/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package server.cm.ebms.cmc.share;
/*
Function：	传送数据的XML通用处理模块,所有XML的数据处理全部封装在此文件里面
Designed：	深圳润迅信息技术有限公司eBMS项目组
Parameter：	
Author：		章桂华
Updated：		
Date：			2000-10-12
*/

import server.cm.ebms.cmc.share.*;

import java.io.Serializable;
import java.util.*;
import java.net.*;
import org.xml.sax.*;
import java.io.*;
import org.xml.sax.helpers.ParserFactory;

public class XmlHandler extends HandlerBase implements Serializable{
  public Hashtable HashtableXml=null;
  public Integer IN_Count;
	public int i_ErrorNo;
  
  public XmlHandler() {
  	}
  
/**
	*function:			getData   将处理后的结果Hashtable返回
	*Parameter:			
	*Return:				Hashtable表	
**/
  public Hashtable getData() {
    return this.HashtableXml;
  }

/**
	*function:			isSuccess--判断XML处理是否成功
	*Parameter:			
	*Return:				TRUE--成功,反之FALSE
**/
	public boolean isSuccess(){
		if (this.i_ErrorNo<0) return false;
		else return true;
	}
	
/**
	*function:			startDocument内部保留，XML文件开始传递文档时自动响应,完成一些初始化工作
	*Parameter:			
	*Return:					
**/
  public void startDocument() throws SAXException {
//    this.ST_UpElementName = new String("serversystem");
//    this.ST_SubElementName = new String("servertrade");
    if (this.HashtableXml==null) this.HashtableXml = new Hashtable();
    	else 
    		if (this.HashtableXml.size()>0){
    			this.HashtableXml.clear();
    			}
    this.IN_Count=new Integer(0);
    this.i_ErrorNo=0;
  } 

/**
	*function:			startElement内部保留，XML文件开始传递DTD单个元素时自动响应
	*								完成将数据打包，总的用Hashbale存放Vector对象，Vector中最后一个
	*								元素存放XML元素名称,后面的元素存放自己定义的XmlDtdAttObj对象
	*Parameter:			name-----XML元素名称
	*								attrs----XML元素属性的名称
	*Return:					
**/
  public void startElement(String name, AttributeList attrs) throws SAXException {
  	Vector Vector_Values;
  	//System.out.println("name is "+name);
		Vector_Values=new Vector();
    if (attrs != null) {
        int len = attrs.getLength();
        for (int i = 0; i < len; i++) {
					XmlDtdAttObj XmlDtdAttObj_Value = new XmlDtdAttObj(attrs.getName(i), attrs.getValue(i));
					//System.out.println(attrs.getName(i)+" and " +attrs.getValue(i));
					Vector_Values.add((Object)XmlDtdAttObj_Value);
        }
    }
 		Vector_Values.add((Object)name);
    this.HashtableXml.put(this.IN_Count,(Object)Vector_Values);
    this.IN_Count=new Integer(this.IN_Count.intValue()+1);
  } 

/**
	*function:				Warning内部保留
	*Parameter:			
	*Return:					
**/  
  public void warning(SAXParseException ex) {
    this.i_ErrorNo=-3;
    System.err.println("[Warning] "+ex.toString());
  }

/**
	*function:				Error内部保留
	*Parameter:			
	*Return:					
**/
  public void error(SAXParseException ex) {
    this.i_ErrorNo=-4;
    this.HashtableXml = new Hashtable();
    System.err.println("[Error] "+ex.toString());
  }

/**
	*function:				Fatal error内部保留
	*Parameter:			
	*Return:					
**/
  public void fatalError(SAXParseException ex) throws SAXException {
		this.i_ErrorNo=-5;
    System.err.println("[Fatal Error] "+ex.toString());
    throw ex;
  }

/**
	*function:			XmlHandler 设置XML数据处理的实例工厂
	*Parameter:			BufferedReader 	数据流
	*								parserClass			加工厂的名称
	*Return:				
**/
  public void parseXML(BufferedReader br, String parserClass) 
    throws IOException, SAXException, ClassNotFoundException, IllegalAccessException, InstantiationException, 
           FileNotFoundException {
    Parser parser = ParserFactory.makeParser(parserClass);
    parser.setDocumentHandler(this);
    parser.setErrorHandler(this);
    parser.parse(new InputSource(br));
  }
/*
	public  String getUpElementName(){
		return this.ST_UpElementName;
		}

  public  String getSubElementName(){
  	return this.ST_SubElementName;
		}

	public  void setUpElementName(String ST_UpElementName){
		this.ST_UpElementName=ST_UpElementName;
		}
	
  public  void setSubElementName(String ST_SubElementName){
  	this.ST_SubElementName=ST_SubElementName;
  	}
//  private String ST_UpElementName;
//  private String ST_SubElementName;
**/
}


