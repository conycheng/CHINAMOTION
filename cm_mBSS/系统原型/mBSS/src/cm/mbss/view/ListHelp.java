/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.view;

import java.util.*;
import cm.web.util.Page;
import cm.mbss.ListObj;
import cm.util.Resultobj; 
import cm.web.controller.WebClientController;
import cm.mbss.web.event.TestEncodingEvent;


public class ListHelp {
	
	
	public Resultobj  getUserList(String categoryID, int start, int count, String localeString){
		
		Resultobj result = new Resultobj();
		return wcc.handleEvent(new TestEncodingEvent());
		
	
	}

	

	private WebClientController wcc;
	public ListHelp(){
		this.wcc = new WebClientController();
		wcc.init();
	}


}

