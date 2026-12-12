/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.mbss.view;

import java.util.*;
import cm.web.util.Page;
import cm.mbss.ListObj;
public class PaymentHelper {
	
	
	public Page getUserList(String categoryID, int start, int count, String localeString){
		List items = new ArrayList();
		items.add(new ListObj("6 ","89"));
		items.add(new ListObj("7","898"));
	
		return new Page(items,start,7);
	}
}

