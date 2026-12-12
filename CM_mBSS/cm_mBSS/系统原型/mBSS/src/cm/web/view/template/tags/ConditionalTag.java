/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.web.view.template.tags;
import javax.servlet.jsp.JspTagException;
import javax.servlet.jsp.tagext.BodyTagSupport;

import java.util.Collection;

/**
 * A conditional tag.
 *
 * &lt;waf:conditional id=&quot;id&quot; scope=&quot;scope&quot;&gt;
 *   &lt;waf:true&gt;blah&lt;/waf:true&gt;
 *   &lt;waf:false&gt;blah&lt;/waf:false&gt;
 * &lt;/waf:conditional&gt;
 */
public class ConditionalTag extends BodyTagSupport {

    boolean value;

    String id;
    String scope;

    public void setId(String i) { id = i; }

    public void setScope(String s) { scope = s; }

    public boolean getValue() { return value; }

    public int doStartTag() throws JspTagException {
        Object o = null;

        if (scope.equals("request")) {
            o = pageContext.getRequest().getAttribute(id);
        }
        else if (scope.equals("session")) {
            o = pageContext.getSession().getAttribute(id);
        }
        else if (scope.equals("page")) {
            o = pageContext.getAttribute(id);
        }

        value = doTest(o);

        return EVAL_BODY_INCLUDE;
    }

    protected boolean doTest(Object o) throws JspTagException {
        return false;
    }

    public int doEndTag() throws JspTagException { return EVAL_PAGE; }
}
