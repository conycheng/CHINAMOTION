/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.web.controller.event;

import java.util.*;



public class PaymentEvent implements Event 
{
	
	private String gsm_no ;
	private HashMap fee_info ;
	public PaymentEvent(String gsm_no) {
		this.gsm_no = gsm_no ; 
		fee_info = new HashMap();
	}
	public String getGsm_no(){return this.gsm_no;}
	
	public void addFee(String fee_type,String fee_value){
		this.fee_info.put(fee_type,fee_value);	
	}
	
	public HashMap getFee_info(){
		return this.fee_info ;
	}

	
	
	public String getEventName(){
		return "cm.ejb.controller.action.PaymentEJBAction";
	}
}