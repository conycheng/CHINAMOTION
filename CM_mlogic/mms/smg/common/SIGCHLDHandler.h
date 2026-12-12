/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SIGCHLDHandler.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SIGCHLDHANDLER_H
#define SIGCHLDHANDLER_H

#include "EventHandler.h"

class SIGCHLDHandler : public EventHandler {
public:
     // Constructor and Deconstructor
    SIGCHLDHandler();

    ~SIGCHLDHandler();

     // Hook method for the signal method.
     int handleSignal(int signum);

     // SIGCHLD check
    bool isSignalCHLD();

private:
    int		_sigCHLD;

};

#endif
