/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package server.cm.ebms.cmc.share;

import server.cm.ebms.cmc.share.XmlDtdAttObj;
import server.cm.*;

import cm.*;
import cm.ebms.*;
import cm.ebms.cmc.*;
import cm.ebms.cmc.cmcbusobj.*;
import cm.ebms.cmc.cmctransobj.*;

import java.io.Serializable;
import java.util.*;
import java.io.*;
import javax.servlet.http.*;
/**
 * Function：      	身份认证较验
 * Parameter:       无
 * Origina Author:  章桂华
 * Origina Date:    2001/3/15
 * Update Author:   章桂华
 * Update Date:     2001/3/23
 * Return Value：   无
 * Remark：					无
 **/

public final class CACheck extends CMCProObj implements Serializable{

	public CACheck(){
		}

	public CACheck(Vector V_1){
		}
		
/**function :	getCheckResult---得到校验的结果
	*parameter: ST_OprateCode----你的操作代码(如插入、查询等动作)
	*						...............
	*return:		true----成功,false-----失败
**/
public static boolean getCheckResult(HttpServletResponse resp,String ST_RtnResonps1,Hashtable Hashtable_Trade,String ST_OprateCode1){
	int CA_Ok=0;
	try {
		String ST_UserName = new String("");
		String ST_PassWd = new String("");
		String ST_OprateCode = ST_OprateCode1;
		if (ST_OprateCode==null) ST_OprateCode = new String("");
		String ST_SystemId = new String("");
		
		Vector Vector_Value1 = (Vector)Hashtable_Trade.get(new Integer(0));
		for (int i=0;i<Vector_Value1.size()-1;i++){
			XmlDtdAttObj XmlDtdAttObj_Value = (XmlDtdAttObj)Vector_Value1.elementAt(i);
			if (XmlDtdAttObj_Value.getDtdAttName().equals("user_name")){
				ST_UserName = XmlDtdAttObj_Value.getDtdAttValue();
				}
			else
				if (XmlDtdAttObj_Value.getDtdAttName().equals("password")){
					ST_PassWd = XmlDtdAttObj_Value.getDtdAttValue();
					}
				else
				if (XmlDtdAttObj_Value.getDtdAttName().equals("system_id")){
					ST_SystemId = XmlDtdAttObj_Value.getDtdAttValue();
					} 
			}
		ctResult ctResult_Value = new ctResult();
		PowerCheck PowerCheck_Check = new PowerCheck();
		if(ST_OprateCode.equals("xs001_05")){	//冲红单
				String retail_tran_sn  = null;
				String[][] ST_ArrayValue_temp=GetOneElement.getValues("clienttrade",Hashtable_Trade);
				if(ST_ArrayValue_temp[0].length>2){
					retail_tran_sn = ST_ArrayValue_temp[0][2];
				}else {
					retail_tran_sn = ST_ArrayValue_temp[0][0];
				}
				
				ctResult_Value = PowerCheck_Check.checkPrivilege(ST_UserName,ST_PassWd,ST_OprateCode,retail_tran_sn,ST_SystemId);
		}else {
			   ctResult_Value = PowerCheck_Check.checkPrivilege(ST_UserName,ST_PassWd,ST_OprateCode,ST_SystemId);
		}
		if (ctResult_Value.i_result == CA_Ok) return true;
		else {
			String ST_RtnResonps = ST_RtnResonps1;
			ST_RtnResonps += ctResult_Value.ST_ErrorMsg;
			ST_RtnResonps += "'>";
			ST_RtnResonps += "</serversystem>";
			System.out.println(ST_RtnResonps);
			PrintWriter responseWriter = resp.getWriter();
			responseWriter.println(ST_RtnResonps);
			return false;
			}
		}
	catch (Exception e) {
		System.out.println("Error: CACheck.getCheckResult is Exception!");
		return false;
		}
	}

public static boolean getCheckResult(HttpServletResponse resp,String ST_RtnResonps1,Hashtable Hashtable_Trade,String ST_OprateCode1,String ST_OrderID){
	int CA_Ok=0;
	try {
		String ST_UserName = new String("");
		String ST_PassWd = new String("");
		String ST_OprateCode = ST_OprateCode1;
		if (ST_OprateCode==null) ST_OprateCode = new String("");
		String ST_SystemId = new String("");
		String ST_DianMian = new String("");
		Vector Vector_Value1 = (Vector)Hashtable_Trade.get(new Integer(0));

		for (int i=0;i<Vector_Value1.size()-1;i++){
			XmlDtdAttObj XmlDtdAttObj_Value = (XmlDtdAttObj)Vector_Value1.elementAt(i);
			if (XmlDtdAttObj_Value.getDtdAttName().equals("user_name")){
				ST_UserName = XmlDtdAttObj_Value.getDtdAttValue();
				}
			else
				if (XmlDtdAttObj_Value.getDtdAttName().equals("password")){
					ST_PassWd = XmlDtdAttObj_Value.getDtdAttValue();
					}
				else
				if (XmlDtdAttObj_Value.getDtdAttName().equals("system_id")){
					ST_SystemId = XmlDtdAttObj_Value.getDtdAttValue();
					} 
				else
				if (XmlDtdAttObj_Value.getDtdAttName().equals("dianmian_id")){
					ST_DianMian = XmlDtdAttObj_Value.getDtdAttValue();
					} 
			}
		PowerCheck PowerCheck_Check = new PowerCheck();
		ctResult ctResult_Value = PowerCheck_Check.checkPrivilege(ST_UserName,ST_PassWd,ST_OprateCode,ST_OrderID,ST_SystemId);
		if (ctResult_Value.i_result == CA_Ok) return true;
		else {
			String ST_RtnResonps = ST_RtnResonps1;
			ST_RtnResonps += ctResult_Value.ST_ErrorMsg;
			ST_RtnResonps += "'>";
			ST_RtnResonps += "</serversystem>";
			System.out.println(ST_RtnResonps);
			PrintWriter responseWriter = resp.getWriter();
			responseWriter.println(ST_RtnResonps);
			return false;
			}
		}
	catch (Exception e) {
		System.out.println("Error: CACheck.getCheckResult is Exception!");
		return false;
		}
	}

public static boolean getCheckResult(HttpServletResponse resp,String ST_RtnResonps1,Hashtable Hashtable_Trade,String ST_OprateCode1,String ST_OrderID,String[] ST_ResultDatas){
	int CA_Ok=0;
	try {
		String ST_UserName = new String("");
		String ST_PassWd = new String("");
		String ST_OprateCode = ST_OprateCode1;
		if (ST_OprateCode==null) ST_OprateCode = new String("");
		String ST_SystemId = new String("");
		String ST_DianMian = new String("");
		Vector Vector_Value1 = (Vector)Hashtable_Trade.get(new Integer(0));

		for (int i=0;i<Vector_Value1.size()-1;i++){
			XmlDtdAttObj XmlDtdAttObj_Value = (XmlDtdAttObj)Vector_Value1.elementAt(i);
			if (ST_ResultDatas.length<i) ST_ResultDatas[i] = XmlDtdAttObj_Value.getDtdAttValue();
			if (XmlDtdAttObj_Value.getDtdAttName().equals("user_name")){
				ST_UserName = XmlDtdAttObj_Value.getDtdAttValue();
				}
			else
				if (XmlDtdAttObj_Value.getDtdAttName().equals("password")){
					ST_PassWd = XmlDtdAttObj_Value.getDtdAttValue();
					}
				else
				if (XmlDtdAttObj_Value.getDtdAttName().equals("system_id")){
					ST_SystemId = XmlDtdAttObj_Value.getDtdAttValue();
					} 
				else
				if (XmlDtdAttObj_Value.getDtdAttName().equals("dianmian_id")){
					ST_DianMian = XmlDtdAttObj_Value.getDtdAttValue();
					} 
			}
		PowerCheck PowerCheck_Check = new PowerCheck();
		ctResult ctResult_Value = PowerCheck_Check.checkPrivilege(ST_UserName,ST_PassWd,ST_OprateCode,ST_OrderID,ST_SystemId);
		if (ctResult_Value.i_result == CA_Ok) return true;
		else {
			String ST_RtnResonps = ST_RtnResonps1;
			ST_RtnResonps += ctResult_Value.ST_ErrorMsg;
			ST_RtnResonps += "'>";
			ST_RtnResonps += "</serversystem>";
			System.out.println(ST_RtnResonps);
			PrintWriter responseWriter = resp.getWriter();
			responseWriter.println(ST_RtnResonps);
			return false;
			}
		}
	catch (Exception e) {
		System.out.println("Error: CACheck.getCheckResult is Exception!");
		return false;
		}
	}
}
