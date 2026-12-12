/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */

package cm.ejb.controller.action;


import java.util.Collection;
import java.util.Iterator;
import java.util.Date;
import java.util.Locale;
import cm.util.Resultobj;


import java.util.*; 

import cm.mbss.dao.UserDAO;

import cm.web.controller.event.*;

public class PaymentEJBAction extends EJBActionSupport {

    public Resultobj perform(Event e) throws Exception {
        PaymentEvent cue = (PaymentEvent)e;
        String gsm_no = cue.getGsm_no();
        HashMap fee_info = cue.getFee_info();
         try {
         	//System.out.println(userId + " || " + passwd);
         	//UserDAO dao = new UserDAO();
         	//dao.insert(userId,passwd);
         } catch ( Exception fe) {
         	fe.printStackTrace();
         }


         return null;
     }
}
