/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
package cm.ejb.controller.action;

import cm.ejb.controller.*;

import cm.web.controller.event.*;
import cm.util.Resultobj;

public interface EJBAction  {

  public void init(StateMachine urc);

  public void doStart();

  public Resultobj perform(Event ev) throws Exception ;

  public void doEnd();
}
