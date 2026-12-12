/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
 * $Id: URLMapping.java,v 1.3 2001/08/14 21:37:21 gmurray Exp $
 * Copyright 2001 Sun Microsystems, Inc. All rights reserved.
 * Copyright 2001 Sun Microsystems, Inc. Tous droits réservés.
 */

package cm.web.controller;

import java.util.HashMap;

public class URLMapping implements java.io.Serializable {

    private String url;
    private boolean isAction = false;
    private boolean useFlowHandler = false;
    private String flowHandler = null;
    private String actionClass = null;
    private HashMap resultMappings;
    private String screen;

    public URLMapping(String url, String screen) {
        this.url = url;
        this.screen = screen;
    }

    public URLMapping(String url,
                                    String screen,
                                    boolean isAction,
                                    boolean useFlowHandler,
                                    String actionClass,
                                    String flowHandler,
                                    HashMap resultMappings) {
        this.url = url;
        this.flowHandler = flowHandler;
        this.actionClass = actionClass;
        this.isAction = isAction;
        this.useFlowHandler = useFlowHandler ;
        this.resultMappings = resultMappings;
        this.screen = screen;
    }

    public boolean useFlowHandler() {
        return useFlowHandler;
    }

    public boolean isAction() {
        return isAction;
    }

    public String getAction() {
        return actionClass;
    }

    public String getFlowHandler() {
        return flowHandler;
    }

    public String getScreen() {
        return screen;
    }

    public String getResultScreen(String key) {
        if (resultMappings != null) {
            return (String)resultMappings.get(key);
        } else {
            return null;
        }
    }

    public HashMap getResultMappings() {
        return resultMappings;
    }

    public String toString() {
        return "[URLMapping: url=" + url +
                ", isAction=" + isAction +
                ", useFlowHandler=" + useFlowHandler +
                ", actionClass=" + actionClass +
                ", flowHandler=" + flowHandler +
                ", resultMappings=" + resultMappings +
                "]";
    }
}

