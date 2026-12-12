/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
 * $Id: Page.java,v 1.1 2001/10/22 00:10:57 ro89390 Exp $
 * Copyright 2001 Sun Microsystems, Inc. All rights reserved.
 */
package cm.web.util;

import java.util.*;
import java.io.Serializable;

/**
 * Represents a page of results (for page-by-page iteration).
 */
public class Page implements Serializable {

    public static final Page EMPTY_PAGE =
        new Page(Collections.EMPTY_LIST, 0, 0);

    List objects;
    int start;
    int containingListSize;

    public Page(List l, int s, int cls) {
        objects = new ArrayList(l);
        start = s;
        containingListSize = cls;
    }

    public List getList() { return objects; }

    public boolean hasNextPage() {
        return (start + objects.size()) < containingListSize;
    }

    public boolean hasPreviousPage() {
        return start > 0;
    }

    public int getStartOfNextPage() { return start + objects.size(); }

    public int getStartOfPreviousPage() {
        return Math.max(start-objects.size(), 0);
    }

    public int getSize() { return objects.size(); }
}
