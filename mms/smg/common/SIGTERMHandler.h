/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SIGTERMHandler.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SIGTERMHANDLER_H
#define SIGTERMHANDLER_H

#include "EventHandler.h"

class SIGTERMHandler : public EventHandler {
public:
     // Constructor and Deconstructor
    SIGTERMHandler();

    ~SIGTERMHandler();

     // Hook method for the signal method.
     int handleSignal(int signum);

     // SIGCHLD check
    bool isSignalTERM();

private:
    int		_sigTERM;

};

#endif
