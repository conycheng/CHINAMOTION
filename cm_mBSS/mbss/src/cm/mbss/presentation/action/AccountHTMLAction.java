/*
 * @(#)LogonHTMLAction.java	0.01 2002/09/28
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * 
 * This software is the proprietary information of China Motion Telecom, Inc.  
 * Use is subject to license terms.
 *
 */

package cm.mbss.presentation.action;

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
 * 用户登录动作处理者
 * <p>
 * 用于处理用户登录动作
 *
 * @author  China Motion Telecom MBSS Team
 * @version 0.01, 2002/09/28
 */
public class AccountHTMLAction extends AbstractHTMLAction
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
		generalEvent.setDataObject((String)browseSession.getAttribute("service_no"));
		generalEvent.setActionName("cm.mbss.business.domain.account.AccountServ");
		generalEvent.setActionBehave("qry_AccountByNo");
		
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
    	
		//根据处理结果，设置对象的属性
		//BrowseSession browseSession = findBrowseSession(request);
		
        //重新设置会话中的对象；若整个业务处理流程已成功完成，需要重置对象为null
        //setBrowseSession(request, browseSession);
        
        System.out.println("eventResponse getReulst : " + eventResponse.getStatus() + eventResponse.getErrMessage() );
        if(eventResponse.getStatus() == -1){
        	request.setAttribute("ERR_FLAG",new Integer(1));
        	request.setAttribute("ERR_MESG",eventResponse.getErrMessage());
        	request.setAttribute("ERR_SCREEN","/error.screen");
        }else {
			String []head = (String [])eventResponse.get(0);
			Resultobj service = (Resultobj)eventResponse.get(1);
			Resultobj feeDetail = (Resultobj)eventResponse.get(2);
			request.setAttribute("HEAD_DATA",head);
			request.setAttribute("SERVICE_DATA",service);
			request.setAttribute("FEE_DATA",feeDetail);
		}
        Debugger.exit(this);
    }
}