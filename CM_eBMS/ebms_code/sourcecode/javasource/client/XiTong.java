/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package client.cm.ebms.cmc.share;

import client.cm.ebms.cmc.share.*;
import client.cm.*;
import java.io.Serializable;
/**
 * Function：      	存放要调用的所有系统参数，以JAVABEAN方式调用
 * Parameter:       无
 * Origina Author:  章桂华
 * Origina Date:    2001/3/20
 * Update Author:   章桂华
 * Update Date:     2001/3/23
 * Return Value：   无
 * Remark：					无
 **/

public class XiTong extends CMCFraObj implements Serializable{
	public String ST_HttpClient;
	public String ST_HttpServer;
	public String ST_SystemIdClient;
	public String ST_SystemIdServer;
	public String ST_CurentPageName;
	public String ST_UserNameCN;
	public String ST_StoreName;

	public String ST_DTDNameValue;    
	public String ST_DTDPasswdValue;  
	public String ST_DTDSystemIdValue;
	public String ST_DTDNameLab;
	public String ST_DTDPasswdLab;
	public String ST_DTDSystemIdLab;
	public String ST_DTDStoreIdLab;
	public String ST_DTDStoreIdValue;
	
	public 	XiTong(){
		init();
		}

	public void setDTDStoreIdValue(String ST_DTDStoreIdValue){
		this.ST_DTDStoreIdValue=ST_DTDStoreIdValue;
		}

	public String getDTDStoreIdValue(){
		return this.ST_DTDStoreIdValue;
		}
	
	public void setDTDStoreIdLab(String ST_DTDStoreIdLab){
		this.ST_DTDStoreIdLab=ST_DTDStoreIdLab;
		}

	public String getDTDStoreIdLab(){
		return this.ST_DTDStoreIdLab;
		}
	
	public void setPageName(String ST_CurentPageName1){
		this.ST_CurentPageName=ST_CurentPageName1;
		}

	public String getPageName(){
		return this.ST_CurentPageName;
		}

	public void setHttpClient(String HttpClient1){
		this.ST_HttpClient = HttpClient1;
		} 

	public String getHttpClient(){
		return this.ST_HttpClient;
		} 

	public void setSystemIdClient(String SystemIdClient1){
		this.ST_SystemIdClient=SystemIdClient1;  
		this.ST_DTDSystemIdValue=SystemIdClient1;  
		}

	public String getSystemIdClient(){
		return this.ST_SystemIdClient;
		}

	public void setSystemIdServer(String SystemIdServer1){
		this.ST_SystemIdServer=SystemIdServer1;
		}

	public String getSystemIdServer(){ 
		return this.ST_SystemIdServer;
		}

	public void setHttpServer(String HttpServer1){
		this.ST_HttpServer = HttpServer1;
		}

	public String getHttpServer(){
		return this.ST_HttpServer;
		} 
	
	public void setUserNameCN(String ST_UserNameCN){ 
		this.ST_UserNameCN = ST_UserNameCN;
		}

	public String getUserNameCN(){
		return this.ST_UserNameCN;
		} 

	public void setStoreName(String ST_StoreName){
		this.ST_StoreName = ST_StoreName;
		}

	public String getStoreName(){
		return this.ST_StoreName;
		} 
	
	public void setDTDNameValue(String ST_DTDNameValue){
		this.ST_DTDNameValue=ST_DTDNameValue;
		}
	
	public String getDTDNameValue(){
		return this.ST_DTDNameValue;
		}
	
	public void setDTDPasswdValue(String ST_DTDPasswdValue){
		this.ST_DTDPasswdValue=ST_DTDPasswdValue;
		}
	
	public String getDTDPasswdValue(){
		return this.ST_DTDPasswdValue;
		}
	
	public void setDTDSystemIdValue(String ST_DTDSystemIdValue){
		this.ST_DTDSystemIdValue=ST_DTDSystemIdValue;
		ST_SystemIdClient=ST_DTDSystemIdValue;
		}

	public String getDTDSystemIdValue(){
		return getSystemIdClient();
		}

	public void setDTDNameLab(String ST_DTDNameLab){
		this.ST_DTDNameLab=ST_DTDNameLab;
		}

	public String getDTDNameLab(){
		return this.ST_DTDNameLab;
		}

	public void setDTDPasswdLab(String ST_DTDPasswdLab){
		this.ST_DTDPasswdLab=ST_DTDPasswdLab;
		}
	
	public String getDTDPasswdLab(){
		return this.ST_DTDPasswdLab;
		}

	public void setDTDSystemIdLab(String ST_DTDSystemIdLab){
		this.ST_DTDSystemIdLab=ST_DTDSystemIdLab;
		}

	public String getDTDSystemIdLab(){
		return this.ST_DTDSystemIdLab;
		}

	public void init(){
		this.ST_SystemIdClient = new String("CM.CMC.EBMS");
		this.ST_SystemIdServer = new String("CM.CMC.EBMS");
		this.ST_CurentPageName = new String("");
		this.ST_CurentPageName = this.ST_CurentPageName.toLowerCase();
		this.ST_DTDNameValue = new String("");
		this.ST_DTDPasswdValue = new String("");
		this.ST_UserNameCN = new String("");
		this.ST_StoreName = new String("");

		this.ST_DTDSystemIdValue=new String(ST_SystemIdClient); //ST_DTDSystemIdValue与ST_SystemIdClient一样
		this.ST_DTDNameLab = new String("user_name");
		this.ST_DTDPasswdLab = new String("password");
		this.ST_DTDSystemIdLab = new String("system_id");
		this.ST_DTDStoreIdLab=new String("dianmian_id");
		}
}
