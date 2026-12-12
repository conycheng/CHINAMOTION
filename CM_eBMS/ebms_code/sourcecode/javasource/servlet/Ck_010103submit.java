/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package servlet.cm.ebms.cmc.ck;
import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcejb.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmcbusobj.billdetail.*;
import cm.ebms.cmc.cmcbusobj.billobj.*;
import cm.ebms.cmc.cmcbusobj.commodity.*;

import cm.ebms.cmc.cmctransobj.*;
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

public class Ck_010103submit extends HttpServlet{
  private static final String DEFAULT_PARSER_NAME = "com.sun.xml.parser.ValidatingParser";
  private static final String ST_DTDErrorNoName="errorno";
	private static final String ST_DTDServerSystemName="system_id";
	private static final String ST_DTDServerSystemValue="CM.CMC.EBMS";
  private static final String ST_ServerDTD=new String("dtd/out_ck010103submit_01.dtd");

	private String ST_ServerURL=new String("");
  private String parserClass;

	private static final String[] ST_InXMLFiledHeadDatas={ //上传的DTD文档格式
                      "stor_rec_no",             //入库单编号 
                      "stor_rec_time",//入库时间               
                      "stoc_no",                  //订单编号     
                      "stor_id",                  //入库地点      
                      "dhsj",                //到货时间              
                      "supply_id",             //供应商           
                      "stor_rec_mark"         //其它说明                            
											};
	private static final String[] ST_InXMLFiledDatas={ //上传的DTD文档格式
											"query_name",
											"query_condition",
											"query_value"
											};
	private static final String[] ST_OutXMLFiledDatas={//返回的DTD文档格式
											"stor_rec_no",    //入库单编号
											"stor_rec_time",//入库时间
											"stoc_no",//订单编号
											"stor_id",//入库地点
											"dhsj",//到货时间
											"supply_id",//供应商
											"stor_rec_mark",//其它说明
											"model_name",//商品名称
											"dw",//单位
											"jhsl",//计划数量
											"store_in_det_count",//单品数
											"sotre_batch_validdate",//有效期
											"bz",//备注
											"rklx",//入库类型
                    "count"//对应的明细记录的个数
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

public void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException{
resp.setContentType("text/xml;charset=gb2312");
	this.ST_ServerURL = new HttpUtils().getRequestURL(req).toString();
	////System.out.println("1+++++++++++++++");
  String ST_StrErrCode=new String("-1");
	String St_RtnResonps=new String("");
  XmlHandler XmlHandler_Handle = new XmlHandler();
	////System.out.println("2++++++++++++++");
  Integer IN_Count=new Integer(0);
  Integer IN_Statue=new Integer(0);
	int i=0,j;
  this.ST_ServerURL = this.ST_ServerURL.substring(0, this.ST_ServerURL.indexOf("Ck_010103submit"));
	////System.out.println("3+++++++++++++++");
	St_RtnResonps+="<?xml version='1.0'?>";
	St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
  St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName + "='" + ST_DTDServerSystemValue + "' " + ST_DTDErrorNoName +"='";//0'>
	try{
    XmlHandler_Handle.parseXML(new BufferedReader(new InputStreamReader(req.getInputStream(),"gb2312")), parserClass);
		java.util.Hashtable Hashtable_Trade = XmlHandler_Handle.getData();
	  


if ( Hashtable_Trade.isEmpty()) {//上传结果为空值,不存在,返回-3
	ST_StrErrCode="-3";
	St_RtnResonps+=ST_StrErrCode+"'>";
	}
	else{
if (!CACheck.getCheckResult(resp,St_RtnResonps,Hashtable_Trade,"ck00101")) return;

	ejbStoreInBean ejbStoreInBean_Value1=new ejbStoreInBean();	

	Vector V_Detail=new Vector();  
	Vector V_CommOne=new Vector();  

	InDepotBill S_Bill=new InDepotBill();
	InDepotBillDetail S_Detail;
	CommOne	    CO_One;


	//主单
	String[][] ST_TmpValues=GetOneElement.getValues("clientheadtrade",Hashtable_Trade);
	//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][0]);
	//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][1]);
	//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][2]);
	//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][3]);
	//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][4]);
	//System.out.println("ST_TmpValues[0][0]"+ST_TmpValues[0][5]);
	System.out.println("ST_TmpValues[0][7]"+ST_TmpValues[0][7]);

	S_Bill.setInId(ST_TmpValues[0][0]);	//入库单编号
	String ST_tmp3=new String("");
	ST_tmp3=ST_TmpValues[0][0];
	S_Bill.setInTime(ST_TmpValues[0][1]);	//入库时间                                                                                
	S_Bill.setOrderId(ST_TmpValues[0][2]);	//订单编号
	S_Bill.setDepotId(ST_TmpValues[0][3]);	//入库地点
	String ST_tmp=new String("");
	ST_tmp = ST_TmpValues[0][3];
	S_Bill.setArriveTime(ST_TmpValues[0][4]);	//到货时间
	S_Bill.setPerson(ST_TmpValues[0][7]);	//制单人

	//S_Bill.set供应商(ST_TmpValues[0][5]);	//供应商
	String ST_tmp1=new String("");
	ST_tmp1 = ST_TmpValues[0][5];
	//S_Bill.set其它说明(ST_TmpValues[0][6]);	//其它说明
	String ST_tmp2=new String("");
	ST_tmp2 = ST_TmpValues[0][6];

	//子单&明细 传送处理
	String[][]  ST_TmpDetailValues=GetOneElement.getValues("clienttradedetail",Hashtable_Trade);
	ST_TmpValues=GetOneElement.getValues("clienttrade",Hashtable_Trade);
	int i_count=0;
	for (i=0;i<ST_TmpValues.length;i++) {
		for (j=0;j<Integer.valueOf(ST_TmpValues[i][9]).intValue();j++)
			{
			ST_TmpDetailValues[i_count++][0]=new String(ST_TmpValues[i][0]);
			}
	}

	if (ST_TmpDetailValues!=null){
		for (i=0;i<ST_TmpDetailValues.length;i++) {
			for (j=0;j<ST_TmpDetailValues[i].length;j++){
		//		System.out.println("clienttradedetail["+i+"]["+j+"]"+ST_TmpDetailValues[i][j]);
			}
		}
	}

	i_count=0;
	for (i=0;i<ST_TmpValues.length;i++) {
		//System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][0]);
		//System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][1]);
		//System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][2]);
		//System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][3]);
		//System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][4]);
		//System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][5]);
		//System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][6]);
		//System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][7]);
		//System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][8]);
		//System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][9]);
		for (j=0;j<Integer.valueOf(ST_TmpValues[i][9]).intValue();j++){
			//System.out.println("clienttradedetail["+i_count+"][0]"+ST_TmpDetailValues[i_count][0]);
			//System.out.println("clienttradedetail["+i_count+"][1]"+ST_TmpDetailValues[i_count][1]);
			//System.out.println("clienttradedetail["+i_count+"][2]"+ST_TmpDetailValues[i_count][2]);
			i_count=i_count+1;
		}
	}



	//明细传送处理

	i_count=0;
	for (i=0;i<ST_TmpValues.length;i++) {
		System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][0]);
		System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][1]);
		System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][2]);
		System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][3]);
		System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][4]);
		System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][5]);
		System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][6]);
		System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][7]);
		System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][8]);
		System.out.println("clienttrade["+i+"][0]"+ST_TmpValues[i][9]);

		S_Detail=new InDepotBillDetail();
		V_CommOne=new Vector();                     

		S_Detail.setInId(ST_tmp3);	//入库单编号
		S_Detail.setModelCode(ST_TmpValues[i][0]);	//品类代码       
		S_Detail.setValidDate(ST_TmpValues[i][5]);	//有效期  


		S_Detail.setSinPrice(new Double(ST_TmpValues[i][7]));	  //单价
		if (ST_TmpValues[i][8].equals("一类"))
		{
		S_Detail.setModelType("01");
		}
		if (ST_TmpValues[i][8].equals("二类"))
		{
		S_Detail.setModelType("02");
		}
		if (ST_TmpValues[i][8].equals("三类"))
		{
		S_Detail.setModelType("03");
		}


    //System.out.println("ST_TmpValues[i][5]="+ST_TmpValues[i][5]);
		S_Detail.setQty(new Long(ST_TmpValues[i][3]));	//计划数量  
		
		/*
		long l_batid;
		l_batid = new Long("00120010501001").longValue();
		S_Detail.setBatId((String)(l_batid+Long.toString(i)));	//批次码，由系统自动生成     
        */
		
		S_Detail.setInQty(new Long(ST_TmpValues[i][4]));	//单品数       

		S_Detail.setRecMark(ST_TmpValues[i][6]);	//备注      
        System.out.println("备注:"+ST_TmpValues[i][6]);

		for (j=0;j<Integer.valueOf(ST_TmpValues[i][9]).intValue();j++){
        CO_One=new CommOne();
        CO_One.setModelCode(ST_TmpDetailValues[i_count][0]);   //品类码                                     
        CO_One.setSerialNo(ST_TmpDetailValues[i_count][1]);	  //序列号       

        System.out.println("ST_TmpDetailValues[i_count][2]="+ST_TmpDetailValues[i_count][2]);
        CO_One.setQty(new Long(ST_TmpDetailValues[i_count][2]));   //单品数量
        CO_One.setInNo(ST_tmp3);	//入库单编号
        CO_One.setTransSite(ST_tmp);	//交易点
        CO_One.setStatue(IN_Statue);//状态
        V_CommOne.addElement(CO_One);                        
        i_count=i_count+1;

		}
		S_Detail.setCommOne(V_CommOne);
		V_Detail.addElement(S_Detail);

	}
	S_Bill.setInDepotDetail(V_Detail);

//      System.out.println("7OK!!!!!!!!!!!!!!OK");
      ctQryStoreLevel ctResult_Rst=ejbStoreInBean_Value1.insStoreLevel(S_Bill);
//      System.out.println("8OK!!!!!!!!!!!!!!OK");
      ST_StrErrCode=ctResult_Rst.ST_ErrorMsg;

			if (ctResult_Rst==null){
				St_RtnResonps+=ST_StrErrCode+"'>";//查询结果为空,不存在,返回-1
				//System.out.println("4");
				}
			else {
					//System.out.println("5");
					if (ctResult_Rst.i_result !=0 ){
				 		//System.out.println(" the error is "+ctResult_Rst.ST_ErrorMsg);
						St_RtnResonps+=ST_StrErrCode+"'>";//查询结果的transite值为空,不存在,返回-1
						}
					else{
							int i_point=0;
							//System.out.println("9OK!!!!!!!!!!!!!!OK");

              XmlStrRepl XmlStrRepl_Tmp1=new XmlStrRepl(""); //替换特殊字符
              String ST_StrTmp=new String("");

              ST_StrErrCode="0";

							St_RtnResonps+=ST_StrErrCode+"'> ";
							St_RtnResonps+="<servletheadtrade ";

              St_RtnResonps+="stor_rec_no";
              ST_StrTmp=ctResult_Rst.indepotbill.getInId();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="stor_rec_time";
              ST_StrTmp=ctResult_Rst.indepotbill.getInTime();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="stoc_no";
              ST_StrTmp=ctResult_Rst.indepotbill.getOrderId();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="stor_id";
              ST_StrTmp=ctResult_Rst.indepotbill.getDepotId();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="dhsj";
              ST_StrTmp=ctResult_Rst.indepotbill.getArriveTime();
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+="supply_id";
              ST_StrTmp=ST_tmp1;
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

            
              St_RtnResonps+="stor_rec_mark";
              ST_StrTmp=ST_tmp2;
              if (ST_StrTmp==null) ST_StrTmp="";
              XmlStrRepl_Tmp1.setXmlStrRepl(ST_StrTmp);
              ST_StrTmp=XmlStrRepl_Tmp1.beginReplace();
              St_RtnResonps+="='"+ ST_StrTmp + "' ";			

              St_RtnResonps+=" />";

							Vector Vector_Tmp1=ctResult_Rst.indepotbill.getInDepotDetail();
							for (i=0;i<Vector_Tmp1.size();i++){
							St_RtnResonps+="<servlettrade "; 
							i_point=0;
							InDepotBillDetail InDepotBillDetail_tmp1=(InDepotBillDetail)Vector_Tmp1.elementAt(i);
							St_RtnResonps+="model_id='"+InDepotBillDetail_tmp1.getBatId()+"' ";
							St_RtnResonps+="model_name='"+InDepotBillDetail_tmp1.getModelName()+"' ";
							St_RtnResonps+="dw='"+InDepotBillDetail_tmp1.getModelUnit()+"' ";
							St_RtnResonps+="jhsl='"+InDepotBillDetail_tmp1.getQty()+"' ";
							St_RtnResonps+="store_in_det_count='"+InDepotBillDetail_tmp1.getInQty()+"' ";
							St_RtnResonps+="sotre_batch_validdate='"+InDepotBillDetail_tmp1.getValidDate()+"' ";
							St_RtnResonps+="bz='"+InDepotBillDetail_tmp1.getRecMark()+"' ";
							St_RtnResonps+="rklx='"+InDepotBillDetail_tmp1.getSinPrice()+"' ";

if (InDepotBillDetail_tmp1.getModelType().equals("01"))
{
St_RtnResonps+="splx='一类' ";
}
if (InDepotBillDetail_tmp1.getModelType().equals("02"))
{
St_RtnResonps+="splx='二类' ";
}
if (InDepotBillDetail_tmp1.getModelType().equals("03"))
{
St_RtnResonps+="splx='三类' ";
}
							St_RtnResonps+="count='0' ";
							St_RtnResonps+="/>";							
							}
						}
				}



	//System.out.println(St_RtnResonps);
	St_RtnResonps+="</serversystem>";
	//System.out.println("St_RtnResonps  is "+St_RtnResonps);
	PrintWriter responseWriter = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
	responseWriter.println(St_RtnResonps);
	}
  }
  catch (Exception e) {
		//System.out.println(e.toString());
		PrintWriter responseWriter1 = resp.getWriter(); //此处加上一点程序的目的是提高反映速度
		St_RtnResonps="<?xml version='1.0'?>";
		St_RtnResonps+="<!DOCTYPE serversystem SYSTEM '" + this.ST_ServerURL + ST_ServerDTD +"'>";
		St_RtnResonps+="<serversystem "+ ST_DTDServerSystemName +"='" + ST_DTDServerSystemValue + "' "+ ST_DTDErrorNoName +"='";
		ST_StrErrCode="后台服务异常出错-4 Ck_010103submit";
		St_RtnResonps+=ST_StrErrCode+"'>";//异常,返回-4
		St_RtnResonps+="</serversystem>";
		//System.out.println(St_RtnResonps);
		responseWriter1.println(St_RtnResonps);
		}
	}
}
