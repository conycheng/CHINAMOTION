/*
 * @(#)LogonAction.java	0.01 2002/09/28
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * 
 * This software is the proprietary information of China Motion Telecom, Inc.  
 * Use is subject to license terms.
 *
 */

package cm.mbss.business.action;

import java.util.*;

// FRAMEWORK imports
import cm.ejb.controller.action.*;
import cm.web.controller.action.*;
import cm.web.controller.event.*;
import cm.exception.*;
import cm.util.*;
import cm.debug.*;

import cm.mbss.business.domain.*;

/**
 * 用户登录的EJBAction
 * <p>
 * 用于处理用户登录的EJBAction
 *
 * @author  China Motion Telecom MBSS Team
 * @version 0.01, 2002/09/28
 */
public class LogonAction extends EJBActionSupport 
{
	/**
     * 用户登录
     * 
     * @param      browseSession  数据对象
     *
     * @return  Resultobj结果集
     */
	public Resultobj logon(BrowseSession browseSession)
    {
    	Debugger.enter(this, "logon(BrowseSession)");
    	
    	Debugger.write((String)browseSession.getAttribute("userName"));
    	Debugger.write((String)browseSession.getAttribute("passwd"));
    	
    	Resultobj result = new Resultobj();
    	result.setStatus(CM_Key.CM_ERROR);
    	//ConsumerInfo consumerInfo = new ConsumerInfo();
    	//result = consumerInfo.logon(browseSession.getAttribute("userName"), 
    	//							  browseSession.getAttribute("passwd"));
    	    
        Debugger.exit(this);
        return result;
    }
}
