/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
 * $Id: ChangeLocaleEvent.java,v 1.1 2001/09/22 01:22:05 gmurray Exp $
 * Copyright 2001 Sun Microsystems, Inc. All rights reserved.
 * Copyright 2001 Sun Microsystems, Inc. Tous droits réservés.
 */

package cm.web.controller.event;

import java.io.Serializable;
import java.util.Locale;



/**
 * This Event notifies the EJBController of a change in Locale
 */
public class ChangeLocaleEvent  implements Event {

    private Locale locale;

    public ChangeLocaleEvent(Locale locale) {
        this.locale = locale;
    }

    public Locale getLocale() {
        return locale;
    }

    public String getEventName() {
        return "SingOnBean";
    }

}
