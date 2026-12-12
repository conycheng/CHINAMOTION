/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
 * $Id: ScreenFlowData.java,v 1.2 2001/08/14 21:37:22 gmurray Exp $
 * Copyright 2001 Sun Microsystems, Inc. All rights reserved.
 * Copyright 2001 Sun Microsystems, Inc. Tous droits r駸erv駸.
 */

package cm.web.controller.flow;

import java.util.HashMap;

public class ScreenFlowData implements java.io.Serializable {

    private HashMap exceptionMappings;
    private String defaultScreen = null;

    public ScreenFlowData (HashMap exceptionMappings,
                           String defaultScreen) {
        this.exceptionMappings = exceptionMappings;
        this.defaultScreen = defaultScreen;
    }

    public String getDefaultScreen() {
        return defaultScreen;
    }



    public HashMap getExceptionMappings() {
        return exceptionMappings;
    }

    public String toString() {
        return "ScreenFlowData: {defaultScreen=" + defaultScreen + ", " +
                    " exceptionMappings=" + exceptionMappings + "}";
    }
}

