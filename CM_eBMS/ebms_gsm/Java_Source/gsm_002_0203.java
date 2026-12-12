//<!--
//Function：
//Designed：	深圳润迅信息技术有限公司eBMS项目组
//Descript：
//Parameter：
//Author：		梁承国
//Updated：
//Date：			2001-11-23
//-->
// Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.

package servlet.cm.ebms.cmc.gsm;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcejb.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;
import cm.ebms.cmc.cmcbusobj.customer.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;

import server.cm.*;
import server.cm.ebms.cmc.share.*;

import javax.servlet.*;
import javax.ejb.*;
import javax.naming.*;
import java.util.*;
import weblogic.jndi.*;
import weblogic.common.*;
import org.xml.sax.*;
import javax.servlet.http.*;
import javax.rmi.PortableRemoteObject;
import java.io.*;
import java.sql.*;

public class gsm_002_0203 extends HttpServlet{

	private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
	private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
	private static final String ST_ServerDTD=new String("dtd/out_xs001_0402.dtd");

	private String ST_ServerURL=new String("");
	private String parserClass;

 	private static final String[] ST_InXMLFiledDatas_Sys={ 		//上传的DTD文档格式
																"user_name",
																"password",
																"system_id",
																"dianmian_id"
																};

 	private static final String[] ST_StrInXMLFiledDatas={ 		//上传的数据的DTD文档格式
																"query_name",								//查询关键字段
																"query_condi",							//查询逻辑
																"query_values",							//查询内容
																};

 	private static final String[] ST_OutXMLFiledDatas={				//返回的DTD文档格式
																"accountid",								//交易单编号
          											"accounttime",							//商品条码
          											"accountsite",							//交易时间
          											"accountuser",							//交易地点
          											"accountamount",						//交易人员
																"accountflag",							//交易金额
																"accountmemo"								//交易标志
																};

	public void init(ServletConfig config) throws ServletException
	{
		super.init(config);
    		parserClass = getInitParameter("parser");
    		if(parserClass == null)
    		parserClass = DEFAULT_PARSER_NAME;
	}
	
	
	
	
	

 	public Context getInitialContext()	throws NamingException
	{
	Context ctx = null;
  Hashtable ht = new Hashtable();
  ht.put(Context.INITIAL_CONTEXT_FACTORY,"weblogic.jndi.WLInitialContextFactory");
  ht.put(Context.PROVIDER_URL,this.ST_ServerURL);
	ctx = new InitialContext(ht);
	return ctx;
	}




	public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException
	{
	
	this.ST_ServerURL = new HttpUtils().getRequestURL(req).toString();

	String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");

  XmlHandler XmlHandler_Handle = new XmlHandler();

  Integer IN_Count=new Integer(0);
 	int i=0,j;


  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("gsm_002_0203"));


	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";

	try
				{
			 		XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
					java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
					resp.setContentType("text/xml;charset=gb2312");

				if ( Hashtable_Trade.isEmpty()) //上传结果为空值,不存在,返回-3
				{
					ST_StrErrCode="-3";
					St_RtnResonps+=ST_StrErrCode+"'>";
				}
				else
				
				{
					
					
					
				IN_Count=new Integer(0);
				
				Vector Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);	//系统定义的字段名称				
				Vector Vector_Value2 = new Vector();													//系统定义的字段相应的值
				
				for (i=0;i<Vector_Value1.size()-1;i++)
				{
					XmlDtdAttObj XmlDtdAttObj_Value = (XmlDtdAttObj)Vector_Value1.elementAt(i);
					Vector_Value2.add((Object)XmlDtdAttObj_Value);
				}							
				//CACheck CACheck_CA=new CACheck(Vector_Value2);							//相应的系统安全检查实例化定义	
				
				
				
				
				
				/*IN_Count=new Integer(0);
				Vector_Value1 = (Vector)Hashtable_Trade.get(IN_Count);

				String[] ST_ResultDatas=new String[ST_InXMLFiledDatas_Sys.length];

				for (i=0;i<ST_InXMLFiledDatas_Sys.length;i++)
				{
					for (j=0;j<Vector_Value1.size()-1;j++)
					{
						XmlDtdAttObj XmlDtdAttObj_Value1 = (XmlDtdAttObj)Vector_Value1.elementAt(j);
						if (ST_InXMLFiledDatas_Sys[i].equals(XmlDtdAttObj_Value1.getDtdAttName()))
						{
							ST_ResultDatas[i]=XmlDtdAttObj_Value1.getDtdAttValue();//找到相匹配数据并存储到ST_ResultDatas数组中
							break;
						}
					}
				}根据相应的DTD逻辑正确但无用*/





				//开始调用EJB
				
				//Context ctx = getInitialContext();
								
				String[][] ST_ArrayValue_temp=GetOneElement.getValues("clienttrade",Hashtable_Trade);
				
				/*ctCondition CT_Condition = new ctCondition();
				CT_Condition.ST_ColumnId = ST_ArrayValue_temp[0][0];
				CT_Condition.ST_ConditionValue =  ST_ArrayValue_temp[0][1];
				CT_Condition.ST_Value= ST_ArrayValue_temp[0][2];

				ctSales CT_Sales = new ctSales();
				CT_Sales.V_Comm.addElement(CT_Condition);
				CT_Sales.ST_StoreId = ST_ResultDatas[3];
				
				CT_Sales = ejbGoodsDetail_this.qrySalesSheet(CT_Sales);*/
				
				
				
				//开始调用EJB                                                                                                                      			
				System.out.println("ejb call ===========================AAA");                                                               		
				//Context ctx = getInitialContext();                                                                                             		
				//ejbGoodsDetailHome home = (ejbGoodsDetailHome) ctx.lookup("jndiGoodsDetailBean");                                                    		
				//ejbGoodsDetailRemote ejbGoodsDetail_tmp = home.create();                                                                           		
				//ejbGoodsDetailRemote ejbGoodsDetail_This = home.create(CACheck_CA);                                                              		
				
				
				
				                                                                 		
				ejbGoodsDetail ejbGoodsDetail_tmp = new ejbGoodsDetail();
				GoodsDetail GoodsDetail_Value;
				
				
				System.out.println(" the sn  is "+ST_ArrayValue_temp[0][2]);                                             
                                                                                                     		
				ctQryGoodsDetail ctQryGoodsDetail_Rst=ejbGoodsDetail_tmp.qryGoodsDetail(ST_ArrayValue_temp[0][0],ST_ArrayValue_temp[0][1],ST_ArrayValue_temp[0][2]);		
				System.out.println(" ctQryGoodsDetail "); 
				System.out.println("ejb call ===========================BBB");
				//调用EJB结束                                                                                                                  		
				
				if (ctQryGoodsDetail_Rst==null){                                                                                   			
					St_RtnResonps+=ST_StrErrCode+"'>";							//查询结果为空,不存在,返回-1                                         			
  				}                                                                                                                    
  			else {                                                                                                                 
  					if (ctQryGoodsDetail_Rst.i_result !=0 ){                                                                             
  				 		System.out.println(" the error is "+ctQryGoodsDetail_Rst.ST_ErrorMsg);                                             
  						St_RtnResonps+=ST_StrErrCode+"'>";		                                                                           
  						}                                                                                                                
  					else{                                                                                                              
  					 		if (ctQryGoodsDetail_Rst.V_GoodsDetail==null){                                                                     
  					 			System.out.println(" the error is "+ctQryGoodsDetail_Rst.ST_ErrorMsg);                                         
  								St_RtnResonps+=ST_StrErrCode+"'>";                                                                           
  								}                                                                                                            
  							else{                                                                                                          
  								Vector V_GoodsDetail=ctQryGoodsDetail_Rst.V_GoodsDetail;                                                           
  								if (V_GoodsDetail.size()<=0){                                                                                  
  									ST_StrErrCode="查询结果为空,不存在,返回-2 ";                                                               
  									St_RtnResonps+=ST_StrErrCode+"'>";			//查询结果的transite值长度为0,结果正确,仅仅没有查到相关值,返回0      
  									}                                                                                                          
  						 		else{                                                                                                        
  									ST_StrErrCode="0";                                                                                         
  									St_RtnResonps+=ST_StrErrCode+"'> ";                                                                        
  									                                                                                                           
  									XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符                                              
  								  String ST_StrTmp=new String("");                                                                           
  									                                                                                                           
  									for (i=0;i<V_GoodsDetail.size();i++){                                                                        
  										St_RtnResonps+="<servlettrade ";                                                                         
  										GoodsDetail_Value=(GoodsDetail)V_GoodsDetail.elementAt(i);                                                     
  										int point=0;                                                                                             
  										                                                                                                         
  										//把查询结果放到XML中返回                                                                                
  										St_RtnResonps+=ST_OutXMLFiledDatas[point++];                                                             
  										ST_StrTmp=GoodsDetail_Value.ST_RETAIL_TRAN_SN;                                                              
  										if (ST_StrTmp==null) ST_StrTmp="";                                                                       
  										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);                                                                
  										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();                                                                
  										St_RtnResonps+="='"+ ST_StrTmp + "' ";                                                                   
  					                                                                                                                   
  										St_RtnResonps+=ST_OutXMLFiledDatas[point++];                                                             
  										ST_StrTmp=GoodsDetail_Value.ST_GoodsSn;                                                                     
  										if (ST_StrTmp==null) ST_StrTmp="";                                                                       
  										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);                                                                
  										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();                                                                
  										St_RtnResonps+="='"+ ST_StrTmp + "' ";                                                                   
  					                                                                                                                   
  										St_RtnResonps+=ST_OutXMLFiledDatas[point++];                                                             
  										ST_StrTmp=GoodsDetail_Value.ST_RETAIL_TRAN_TIME;                                                                    
  										if (ST_StrTmp==null) ST_StrTmp="";                                                                       
  										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);                                                                
  										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();                                                                
  										St_RtnResonps+="='"+ ST_StrTmp + "' ";                                                                   
  					                                                                                                                   
  										St_RtnResonps+=ST_OutXMLFiledDatas[point++];                                                             
  										ST_StrTmp = GoodsDetail_Value.ST_StorName;                                                                
  										if (ST_StrTmp==null) ST_StrTmp="";                                                                       
  										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);                                                                
  										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();                                                                
  										St_RtnResonps+="='"+ ST_StrTmp + "' ";                                                                   
  					                                                                                                                   
  										St_RtnResonps+=ST_OutXMLFiledDatas[point++];                                                             
  										ST_StrTmp=GoodsDetail_Value.ST_PersName;                                                                   
  										if (ST_StrTmp==null) ST_StrTmp="";                                                                       
  										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);                                                                
  										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();                                                                
  										St_RtnResonps+="='"+ ST_StrTmp + "' ";                                                                   
  				                                                                                                                     
  										St_RtnResonps+=ST_OutXMLFiledDatas[point++];                                                             
  										ST_StrTmp=GoodsDetail_Value.ST_RETAIL_TRAN_AMOUNT;                                                                
  										if (ST_StrTmp==null) ST_StrTmp="";                                                                       
  										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);                                                                
  										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();                                                                
  										St_RtnResonps+="='"+ ST_StrTmp + "' ";                                                                   
                                                                                                                               
  										St_RtnResonps+=ST_OutXMLFiledDatas[point++];                                                             
  										ST_StrTmp=GoodsDetail_Value.ST_IF_DELETE;                                                                
  										if (ST_StrTmp==null) ST_StrTmp="";                                                                       
  										XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);                                                                
  										ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();                                                                
  										St_RtnResonps+="='"+ ST_StrTmp + "' ";                                                                   
                   					                                               
  										//查询结果放置结束                                                                                       
  										                                                                                                         
  										St_RtnResonps+="/>";                                                                                     
  										}                                                                                                        
  									}                                                                                                          
  								}                                                                                                            
  							}                                                                                                              
  					}                                                                                                                  
  				//ejbGoodsDetail_tmp.remove();




							}
							  PrintWriter responseWriter = resp.getWriter(); 	//此处加上一点程序的目的是提高反映速度
								St_RtnResonps+="</serversystem>";
								System.out.println(St_RtnResonps);
								responseWriter.println(St_RtnResonps);
							}
	catch (Exception e)
	{
		resp.setContentType("text/xml;charset=gb2312");
		System.out.println(e.toString());
		PrintWriter responseWriter1 = resp.getWriter(); 						//此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		ST_StrErrCode="系统异常错误";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
	}
	}
}