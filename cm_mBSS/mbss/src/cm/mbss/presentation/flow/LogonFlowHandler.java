/*
 * @(#)LogonFlowHandler.java	0.01 2002/09/28
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * 
 * This software is the proprietary information of China Motion Telecom, Inc.  
 * Use is subject to license terms.
 *
 */

package cm.mbss.presentation.flow;

// J2EE imports
import javax.servlet.http.HttpServletRequest;

// FRAMEWORK imports
import cm.web.controller.flow.*;
import cm.debug.*;

import cm.mbss.business.domain.*;

/**
 * 用户登录流程控制
 * <p>
 * 用于控制用户登录流程
 *
 * @author  China Motion Telecom MBSS Team
 * @version 0.01, 2002/09/28
 */
public class LogonFlowHandler extends AbstractFlowHandler
{
    public String processFlow(HttpServletRequest request) 
    	throws Exception
    {
    	Debugger.enter(this, "processFlow(HttpServletRequest)");
    	
    	String result = "yes";
    	
    	Debugger.exit(this);
    	return result;
	}
}