/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SIGHUPHandler.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SIGHUPHANDLER_H
#define SIGHUPHANDLER_H

#include "EventHandler.h"

class SIGHUPHandler : public EventHandler {
public:
     // Constructor and Deconstructor
    SIGHUPHandler();

    ~SIGHUPHandler();

     // Hook method for the signal method.
     int handleSignal(int signum);

     // SIGHUP check
    bool isSignalHUP();

private:
    int		_sigHUP;

};

#endif
