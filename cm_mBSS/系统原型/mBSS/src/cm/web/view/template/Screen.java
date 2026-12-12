/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
 * $Id: Screen.java,v 1.1 2001/08/02 01:38:38 gmurray Exp $
 * Copyright 2000 Sun Microsystems, Inc. All rights reserved.
 * Copyright 2000 Sun Microsystems, Inc. Tous droits r?erv?.
 */

package cm.web.view.template;

import java.util.HashMap;

public class Screen implements java.io.Serializable {

    private String name;
    private HashMap parameters;

    public Screen(String name, HashMap parameters) {
        this.name = name;
        this.parameters = parameters;
    }

    public HashMap getParameters() {
        return parameters;
    }

    public Parameter getParameter(String key) {
        return (Parameter)parameters.get(key);
    }

    public String toString() {
        return "[Screen: name=" + name + ", parameters=" + parameters + "]";
    }
}

