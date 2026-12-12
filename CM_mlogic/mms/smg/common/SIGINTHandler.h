/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SIGINTHandler.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SIGINTHANDLER_H
#define SIGINTHANDLER_H

#include "EventHandler.h"

class SIGINTHandler : public EventHandler {
public:
     // Constructor and Deconstructor
    SIGINTHandler();

    ~SIGINTHandler();

     // Hook method for the signal method.
     int handleSignal(int signum);

     // SIGINT check
    bool isSignalINT();

private:
    int		_sigINT;

};

#endif
