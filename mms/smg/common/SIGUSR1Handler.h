/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SIGUSR1Handler.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SIGUSR1HANDLER_H
#define SIGUSR1HANDLER_H

#include "EventHandler.h"

class SIGUSR1Handler : public EventHandler {
public:
     // Constructor and Deconstructor
    SIGUSR1Handler();

    ~SIGUSR1Handler();

     // Hook method for the signal method.
     int handleSignal(int signum);

     // SIGUSR1 check
    bool isSignalUSR1();

private:
    int		_sigUSR1;

};

#endif
