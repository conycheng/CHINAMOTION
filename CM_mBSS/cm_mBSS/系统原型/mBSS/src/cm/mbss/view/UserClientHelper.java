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

public class UserClientHelper {
	private WebClientController wcc;
	public UserClientHelper(){
		this.wcc = new WebClientController();
		wcc.init();
	}
	
	public Resultobj getUserList(String status){
		return wcc.handleEvent(new UserListEvent());
		
	}
	public Resultobj getSaleList(){
		return wcc.handleEvent(new SaleListEvent());
	}
	public Resultobj getCustomerType(){
		return wcc.handleEvent(new CustomerTypeListEvent());
	}
	public Resultobj getSalesPackage(String ser_type,String model){
		return wcc.handleEvent(new SalesPackageEvent(ser_type,model));
	}
	
}

