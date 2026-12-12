/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.web.view.template.tags;

import javax.servlet.jsp.JspTagException;
import javax.servlet.jsp.tagext.TagSupport;

/**
 * Tag showing its body if its parent (ConditionalTag) is true.
 */
public class TrueTag extends TagSupport {

    public int doStartTag() throws JspTagException {
        boolean value = ((ConditionalTag)
                         findAncestorWithClass(this, ConditionalTag.class))
            .getValue();
        return value ? EVAL_BODY_INCLUDE : SKIP_BODY;
    }

    public int doEndTag() throws JspTagException {
        return EVAL_PAGE;
    }
}
