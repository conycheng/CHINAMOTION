/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SIGPIPEHandler.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SIGPIPEHANDLER_H
#define SIGPIPEHANDLER_H

#include "EventHandler.h"

class SIGPIPEHandler : public EventHandler {
public:
    /**
     * Constructor and Deconstructor
     */
    SIGPIPEHandler();

    ~SIGPIPEHandler();

    /**
     * Hook method for the signal method.
     */
     int handleSignal(int signum);

    /**
     * SIGPIPE check
     */
    bool isSignalPIPE();

private:
    int		_sigPIPE;

};

#endif
