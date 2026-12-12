/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */


package cm.web.view.template.tags;

import javax.servlet.jsp.JspWriter;
import javax.servlet.jsp.JspTagException;
import javax.servlet.jsp.tagext.BodyTagSupport;
import javax.servlet.jsp.tagext.BodyContent;

import java.io.IOException;
import java.util.Iterator;
import java.util.Collection;

import cm.util.Resultobj; 




/**
 *
 * This class allows you to retrieve a parameter from the request and output it to the page
 * This should allow you to avoid expressions for extracting parameter info.
 *
 */

public class ListTag extends BodyTagSupport {

    private Iterator iterator;
    private int startIndex = -1;
    private int index;
    private int size;
    private String collectionId;
    private String scope;
    private Resultobj result ; 
    private int row_id  ; 
    private int total_count ; 
    
    private Object currentItem = null;

    public ListTag() {
        super();
    }
    
    public Resultobj getResultobj(){
    	return this.result ;
    }
    public int getCurrentId(){
    	return this.row_id;
    }

    public void setCollectionId(String collectionId){
        this.collectionId = collectionId;
    }

    public void setScope(String scope) {
        this.scope = scope.toLowerCase();
    }

    public void setStartIndex(int startIndex) {
        this.startIndex = startIndex;
    }

    public void setSize(int size) {
        this.size = size;
    }

    public int doStartTag() throws JspTagException {
        Object targetObject = null;
        Resultobj collection = null;
        if (scope.equals("request")) {
            targetObject = pageContext.getRequest().getAttribute(collectionId);
        } else if (scope.equals("session")) {
            targetObject = pageContext.getSession().getAttribute(collectionId);
        } else if (scope.equals("page")) {
            targetObject = pageContext.getAttribute(collectionId);
        }
        if (targetObject == null) {
           throw new JspTagException("ListTag: Collection " + collectionId + " not found in " + scope + " scope.");
        } else if (targetObject instanceof cm.util.Resultobj) {
            result = (cm.util.Resultobj)targetObject;
        } else {
           throw new JspTagException("ListTag: Iterator " + collectionId + " is not an instance of java.util.Collection.");
        }
        //iterator = collection.iterator();
        total_count = result.getRows();
        if (total_count<=1) return(SKIP_BODY);
        //currentItem = iterator.next();
        row_id = 1; 
        return(EVAL_BODY_TAG);
    }

  // process the body again until the specified length with the next item if it exists
  public int doAfterBody() {
  	 row_id ++;
    if (row_id<total_count) {
      //currentItem = iterator.next();
      //row_id ++ ; 
      return(EVAL_BODY_TAG);
    } else return(SKIP_BODY);
  }

    /**
     *
     * Meant for use by ListItem tags
     *
     */

    public Object getCurrentItem() {
        return currentItem;
    }

    public int doEndTag() throws JspTagException {
        try {
            BodyContent body = getBodyContent();
            if (body != null) {
                JspWriter out = body.getEnclosingWriter();
                out.print(body.getString());
            }
        } catch(IOException ioe) {
            System.err.println("Error handling items tag: " + ioe);
        }
        return EVAL_PAGE;
    }
}
