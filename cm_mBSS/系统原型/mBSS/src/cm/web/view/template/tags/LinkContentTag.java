/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.web.view.template.tags;

import javax.servlet.jsp.JspTagException;
import javax.servlet.jsp.tagext.BodyTagSupport;
import javax.servlet.jsp.tagext.BodyContent;

import java.io.IOException;
import java.util.*;

/**
 * The content for a link (i.e. the stuff that goes in between
 * &lt;a href=...&gt; and &lt;/a&gt;).
 */
public class LinkContentTag extends BodyTagSupport {
    public int doAfterBody() throws JspTagException {
        LinkTag linkTag
            = (LinkTag) findAncestorWithClass(this, LinkTag.class);
        BodyContent bc = getBodyContent();
        linkTag.setLinkContent(bc.getString());
        bc.clearBody();
        return SKIP_BODY;
    }
}
