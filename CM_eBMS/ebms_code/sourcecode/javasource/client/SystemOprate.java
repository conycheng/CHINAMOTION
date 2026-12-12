/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;

import java.io.Serializable;
import java.util.*;
import javax.servlet.http.HttpUtils;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.*;

//extends XiTong  
public class SystemOprate implements Serializable{
	private HttpServletRequest Request;
	private HttpSession Session;
	private HttpServletResponse Response;
	private String ST_HttpClient;
	private String ST_HttpServer;
	private String ST_SystemIdClient;
	private String ST_SystemIdServer;
	private String ST_CurentPageName;
	private String ST_DTDNameValue;
	private String ST_DTDPasswdValue;
	private String ST_DTDSystemIdValue;
	private String ST_DTDNameLab;
	private String ST_DTDPasswdLab;
	private String ST_DTDSystemIdLab;
	
	public XiTong XiTong_Value=null;
	
	public SystemOprate(HttpServletRequest Request,HttpSession Session){
		init(Request,Session);
		}
/**
	*Рржиди
**/
	public SystemOprate(HttpServletResponse Response,HttpServletRequest Request,HttpSession Session){
		init(Request,Session);
		this.Response=Response;
		}


	public void init(HttpServletRequest Request,HttpSession Session){
		this.Request=Request;
		this.Session=Session;
		}

	public void ResetSystemParameter(){
		if (this.XiTong_Value==null) {
			XiTong XiTong_Value1=new XiTong();
			setXiTongValue(XiTong_Value1);
			}
		String ST_ClientURL = new HttpUtils().getRequestURL(Request).toString().toLowerCase();
	  String ST_Index1="http://",ST_Index2="/";
	  String ST_SplitValue = "";     
	  int pos1;
	  ST_Index1=ST_Index1.toLowerCase();
	  pos1=ST_ClientURL.indexOf(ST_Index1);
	  ST_SplitValue=ST_ClientURL.substring(pos1+ST_Index1.length());
		pos1=ST_SplitValue.indexOf(ST_Index2);
		this.ST_HttpClient=ST_Index1+ST_SplitValue.substring(0,pos1)+ST_Index2;	
		System.out.println(this.ST_HttpClient);
		pos1=ST_SplitValue.lastIndexOf(ST_Index2);
		this.ST_CurentPageName=ST_SplitValue.substring(pos1+ST_Index2.length());
		this.ST_CurentPageName = this.ST_CurentPageName.toLowerCase();
		System.out.println(this.ST_CurentPageName);

		this.XiTong_Value.setPageName					(this.ST_CurentPageName		);
		this.XiTong_Value.setHttpClient				(this.ST_HttpClient				);
		this.XiTong_Value.setDTDNameLab				(this.ST_DTDNameLab				);
		this.XiTong_Value.setDTDNameValue			(this.ST_DTDNameValue			);
		this.XiTong_Value.setDTDPasswdLab			(this.ST_DTDPasswdLab			);
		this.XiTong_Value.setDTDPasswdValue		(this.ST_DTDPasswdValue		);
		this.XiTong_Value.setDTDSystemIdLab		(this.ST_DTDSystemIdLab		);
		this.XiTong_Value.setDTDSystemIdValue	(this.ST_DTDSystemIdValue	);
		this.XiTong_Value.setSystemIdServer		(this.ST_SystemIdServer		);
		this.XiTong_Value.setSystemIdClient		(this.ST_SystemIdClient		);
		this.ST_HttpServer				=		this.ST_HttpClient;
		this.XiTong_Value.setHttpServer				(this.ST_HttpServer				);
		Session.setAttribute("CM.EBMS.CMC.SYSTEM",(Object)XiTong_Value);
		}               
  
	public void ResetSystemParameter(String ST_HttpServerIp){
		if (this.XiTong_Value==null) {
			XiTong XiTong_Value1=new XiTong();
			setXiTongValue(XiTong_Value1);
			}
		String ST_ClientURL = new HttpUtils().getRequestURL(Request).toString().toLowerCase();
	  String ST_Index1="http://",ST_Index2="/";
	  String ST_SplitValue = "";     
	  int pos1;
	  ST_Index1=ST_Index1.toLowerCase();
	  pos1=ST_ClientURL.indexOf(ST_Index1);
	  ST_SplitValue=ST_ClientURL.substring(pos1+ST_Index1.length());
		pos1=ST_SplitValue.indexOf(ST_Index2);
		this.ST_HttpClient=ST_Index1+ST_SplitValue.substring(0,pos1)+ST_Index2;	
		System.out.println(this.ST_HttpClient);
		pos1=ST_SplitValue.lastIndexOf(ST_Index2);
		this.ST_CurentPageName=ST_SplitValue.substring(pos1+ST_Index2.length());
		this.ST_CurentPageName = this.ST_CurentPageName.toLowerCase();
		System.out.println(this.ST_CurentPageName);

		this.XiTong_Value.setPageName					(this.ST_CurentPageName		);
		this.XiTong_Value.setHttpClient				(this.ST_HttpClient				);
		this.XiTong_Value.setDTDNameLab				(this.ST_DTDNameLab				);
		this.XiTong_Value.setDTDNameValue			(this.ST_DTDNameValue			);
		this.XiTong_Value.setDTDPasswdLab			(this.ST_DTDPasswdLab			);
		this.XiTong_Value.setDTDPasswdValue		(this.ST_DTDPasswdValue		);
		this.XiTong_Value.setDTDSystemIdLab		(this.ST_DTDSystemIdLab		);
		this.XiTong_Value.setDTDSystemIdValue	(this.ST_DTDSystemIdValue	);
		this.XiTong_Value.setSystemIdServer		(this.ST_SystemIdServer		);
		this.XiTong_Value.setSystemIdClient		(this.ST_SystemIdClient		);
		this.ST_HttpServer				=		ST_HttpServerIp;
		this.XiTong_Value.setHttpServer				(this.ST_HttpServer				);
		Session.setAttribute("CM.EBMS.CMC.SYSTEM",(Object)XiTong_Value);
		}


	public XiTong getXiTongValue(){
		return ((XiTong)Session.getAttribute("CM.EBMS.CMC.SYSTEM"));
		}

	public void  setXiTongValue(XiTong XiTong_Value){
		this.XiTong_Value					=	XiTong_Value;
		this.ST_DTDNameLab				= this.XiTong_Value.getDTDNameLab			();
		this.ST_DTDNameValue			= this.XiTong_Value.getDTDNameValue		();
		this.ST_DTDPasswdLab			= this.XiTong_Value.getDTDPasswdLab		();
		this.ST_DTDPasswdValue		= this.XiTong_Value.getDTDPasswdValue	();
		this.ST_DTDSystemIdLab		= this.XiTong_Value.getDTDSystemIdLab	();
		this.ST_DTDSystemIdValue	= this.XiTong_Value.getDTDSystemIdValue();
		this.ST_SystemIdServer		= this.XiTong_Value.getSystemIdServer	();
		this.ST_SystemIdClient		= this.XiTong_Value.getSystemIdClient	();
		this.ST_HttpServer				= this.XiTong_Value.getHttpServer			();
		}
}
