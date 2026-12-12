/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
 * $Id: HTMLAction.java,v 1.3 2001/10/20 05:34:42 gmurray Exp $
 * Copyright 2001 Sun Microsystems, Inc. All rights reserved.
 * Copyright 2001 Sun Microsystems, Inc. Tous droits r駸erv駸.
 */

package cm.web.controller.action;

import cm.web.controller.event.Event;
import cm.web.controller.event.EventResponse;
import cm.util.Resultobj;


import javax.servlet.http.HttpServletRequest;
import javax.servlet.ServletContext;

/**
 * This class is the base interface to request handlers on the
 * web tier.
 *
*/
public interface HTMLAction extends java.io.Serializable {

    public void setServletContext(ServletContext context);
    public void doStart(HttpServletRequest request);
    public Event perform(HttpServletRequest request) throws Exception;
    public void doEnd(HttpServletRequest request, Resultobj eventResponse);
}
