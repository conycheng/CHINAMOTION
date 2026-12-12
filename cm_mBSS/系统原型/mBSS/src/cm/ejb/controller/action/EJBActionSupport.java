/*
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 */
/*
 * $Id: EJBActionSupport.java,v 1.2 2001/09/22 01:22:03 gmurray Exp $
 * Copyright 2001 Sun Microsystems, Inc. All rights reserved.
 * Copyright 2001 Sun Microsystems, Inc. Tous droits réservés.
 */


package cm.ejb.controller.action;

import cm.ejb.controller.*;
public abstract class EJBActionSupport implements java.io.Serializable, EJBAction {

  protected StateMachine machine = null;

  public void init(StateMachine machine) {
      this.machine = machine;
  }

  public void doStart() {}

  public void doEnd() {}
}
