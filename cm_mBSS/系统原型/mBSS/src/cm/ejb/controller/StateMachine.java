/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
 * $Id: StateMachine.java,v 1.7 2001/10/26 22:55:53 ro89390 Exp $
 * Copyright 2001 Sun Microsystems, Inc. All rights reserved.
 * Copyright 2001 Sun Microsystems, Inc. Tous droits réservés.
 *
 */


package cm.ejb.controller;

import cm.util.Resultobj;


import java.util.Collection;
import java.util.HashMap;

import cm.web.controller.event.*;
import cm.ejb.controller.action.*;

public class StateMachine implements java.io.Serializable {

    private EJBClientControllerEJB ccejb;
    private HashMap attributeMap;
    private HashMap actionMap;

    public StateMachine(EJBClientControllerEJB ccejb) {
        this.ccejb = ccejb;
        
        attributeMap = new HashMap();
        actionMap = new HashMap();
    }

    public Resultobj processEvent(Event ev) throws Exception {
        String eventName = ev.getEventName();
        String actionName = eventName;
        Resultobj response = null;
        if (eventName != null) {
            //actionName = getActionName(eventName);d
            EJBAction action = null;
            try {
                 if (actionMap.get(actionName) != null) {
                    action = (EJBAction)actionMap.get(actionName);
                 } else {
                     action = (EJBAction)Class.forName(actionName).newInstance();
                     actionMap.put(actionName, action);
             }
            } catch (Exception ex) {
                System.err.println("StateMachine: error loading " + actionName + " :" + ex);
            }
            if (action != null) {
                action.init(this);
                // do the magic
                action.doStart();
                response = action.perform(ev);
                action.doEnd();
            }
        }
        return response;
    }

    


    public void setAttribute(String key, Object value) {
        attributeMap.put(key, value);
    }

    public Object getAttribute(String key) {
        return attributeMap.get(key);
    }

    public EJBClientControllerEJB getEJBClientController() {
        return ccejb;
    }

    
}
