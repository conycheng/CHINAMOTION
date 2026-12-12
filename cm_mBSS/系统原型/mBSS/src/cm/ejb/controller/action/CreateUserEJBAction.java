/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package cm.ejb.controller.action;


import java.util.Collection;
import java.util.Iterator;
import java.util.Date;
import java.util.Locale;
import cm.util.Resultobj;

import cm.mbss.dao.UserDAO;

import cm.web.controller.event.*;

public class CreateUserEJBAction extends EJBActionSupport {

    public Resultobj perform(Event e) throws Exception {
        CreateUserEvent cue = (CreateUserEvent)e;
        String userId = cue.getUser();
        String passwd = cue.getPasswd();
         try {
         	System.out.println(userId + " || " + passwd);
         	UserDAO dao = new UserDAO();
         	dao.insert(userId,passwd);
         } catch ( Exception fe) {
         	fe.printStackTrace();
         }


         return null;
     }
}
