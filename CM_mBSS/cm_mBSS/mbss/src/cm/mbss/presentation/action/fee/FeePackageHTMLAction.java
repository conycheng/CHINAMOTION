/*
 * @(#)FeePackageHTMLAction.java	0.01 2002/12/23
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * 
 * This software is the proprietary information of China Motion Telecom, Inc.  
 * Use is subject to license terms.
 *
 */

package cm.mbss.presentation.action.fee;

// J2EE imports
import javax.servlet.http.HttpServletRequest;
import javax.servlet.ServletContext;
import javax.servlet.http.HttpSession;

// FRAMEWORK imports
import cm.web.controller.action.*;
import cm.web.controller.event.*;
import cm.util.*;
import cm.debug.*;

import cm.mbss.business.domain.*;

/**
 * 资费套餐处理者
 * <p>
 * 用于处理资费套餐
 *
 * @author  China Motion Telecom MBSS Team
 * @version 0.01, 2002/12/23
 */
public class FeePackageHTMLAction extends AbstractHTMLAction
{
    /**
     * 处理相应的动作
     * 
     * @param      request  HTTP请求
     *
     * @exception  Exception  发生了异常
     */
	public Event perform(HttpServletRequest request)
      	throws Exception
    {
    	Debugger.enter(this, "perform(HttpServletRequest)");
    	
		//获得会话中的对象
		BrowseSession browseSession = findBrowseSession(request);
		
		//发送事件给容器，容器会执行相应的EJB动作；若事件设为null，表示不需要容器处理
		GeneralEvent generalEvent = new GeneralEvent(); 
		generalEvent.setDataObject(browseSession.getAttributeMap());
		generalEvent.setActionName("cm.mbss.business.action.fee.FeePackageAction");
		generalEvent.setActionBehave("addNew");
		
		Debugger.exit(this);
    	return generalEvent;
    }
    
    /**
     * HTTP请求处理后（设置一些相关参数）
     * 
     * @param      request  HTTP请求
     * @param      eventResponse  处理结果
     */
	public void doEnd(HttpServletRequest request, Resultobj eventResponse)
    {
    	Debugger.enter(this, "doEnd(HttpServletRequest)");
    	
    	if (eventResponse.getStatus() != CM_Key.CM_OK)
    	{
    		request.setAttribute("ERR_FLAG", new Integer(1));
    		request.setAttribute("ERR_MESG", eventResponse.getErrMessage());
    		request.setAttribute("ERR_SCREEN", "/error.screen");
    		
    		Debugger.exit(this);
    		return;
    	}
    	
    	try
    	{
			//根据处理结果，设置对象的属性
			BrowseSession browseSession = findBrowseSession(request);
			
	        //重新设置会话中的对象；若整个业务处理流程已成功完成，需要重置对象为null
	        setBrowseSession(request, null);
    	}
    	catch (Exception ex)
    	{
    		Debugger.write(ex, "Exception");
    	}
    
        
        Debugger.exit(this);
    }
}