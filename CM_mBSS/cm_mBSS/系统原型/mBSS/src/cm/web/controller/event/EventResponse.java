/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
 * $Id: EventResponse.java,v 1.1 2001/10/20 05:34:43 gmurray Exp $
 * Copyright 2001 Sun Microsystems, Inc. All rights reserved.
 * Copyright 2001 Sun Microsystems, Inc. Tous droits réservés.
 */

package cm.web.controller.event;


/**
 * This interface determines the required methods for an waf event
 */
public interface EventResponse extends java.io.Serializable {
    /**
    *   Specifiy a logical name that is mapped to the event in
    *   in the StateMachine.
    */
    public  String getEventName();
}
