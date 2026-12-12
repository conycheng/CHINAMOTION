/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.web.view.template.tags;

import javax.servlet.jsp.JspTagException;
import javax.servlet.jsp.tagext.TagSupport;

/**
 * Tag showing its body if its parent (ConditionalTag) is false.
 */
public class FalseTag extends TagSupport {

    public int doStartTag() throws JspTagException {
        boolean value = ((ConditionalTag)
                         findAncestorWithClass(this, ConditionalTag.class))
            .getValue();
        return value ? SKIP_BODY : EVAL_BODY_INCLUDE;
    }

    public int doEndTag() throws JspTagException {
        return EVAL_PAGE;
    }
}
