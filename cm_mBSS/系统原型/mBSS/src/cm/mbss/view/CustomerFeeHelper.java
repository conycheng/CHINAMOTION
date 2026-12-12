/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.view;

import java.util.*;
import cm.web.util.Page;
import cm.mbss.ListObj;
import cm.util.Resultobj;
import  cm.mbss.web.event.*;
import cm.web.controller.WebClientController;

public class CustomerFeeHelper {
	private WebClientController wcc;
	public CustomerFeeHelper(){
		this.wcc = new WebClientController();
		wcc.init();
	}
	
	public Resultobj getCustomerInfo(String gsm_no){
		return wcc.handleEvent(new CustomerInfoEvent(gsm_no));
	}
	
	public Resultobj getCustomerPaymentNo(){
		return wcc.handleEvent(new CustomerPaymentNoEvent());
	}
	
	public Resultobj getCustomerFeeList(String gsm_no){
		return wcc.handleEvent(new CustomerFeeListEvent(gsm_no));
	}
}

