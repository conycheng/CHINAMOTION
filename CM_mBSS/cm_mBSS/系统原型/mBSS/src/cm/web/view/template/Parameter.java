/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
 * $Id: Parameter.java,v 1.1 2001/08/02 01:38:38 gmurray Exp $
 * Copyright 2000 Sun Microsystems, Inc. All rights reserved.
 * Copyright 2000 Sun Microsystems, Inc. Tous droits r?erv?.
 */

package cm.web.view.template;

import java.util.HashMap;

public class Parameter implements java.io.Serializable {

    private String key;
    private String value;
    private boolean direct;

    public Parameter(String key, String value, boolean direct) {
        this.key = key;
        this.value = value;
        this.direct = direct;
    }

    public boolean isDirect() {
        return direct;
    }

    public String getKey() {
        return key;
    }

    public String getValue() {
        return value;
    }

    public String toString() {
        return "[Parameter: key=" + key + ", value=" + value + ", direct="+ direct + "]";
    }
}

