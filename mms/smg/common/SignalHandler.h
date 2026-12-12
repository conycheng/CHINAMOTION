/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SignalHandler.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SIGNALHANDLER_H
#define SIGNALHANDLER_H

#include "EventHandler.h"
#include <signal.h>

class SignalHandler {
public:
    // Entry point
    static SignalHandler* instance();

    // Register an event handler <eh> for <signum>
    // and return a pointer to any existing <EventHandler>
    // that was previously registered to handle <signum>.

    EventHandler* registerHandler(int signum, EventHandler* handler);

    // Remove the <EventHandler> for <signum>
    // by setting the slot in the <_signalHandlers>
    // table to NULL.

    int removeHandler(int signum);

private:
    // Ensure we are a Singleton.

    SignalHandler();

    // Entry point adapter installed into <signal>
    // (must be a static method or a stand-alone extern "C" function).

    static void dispatcher(int signum);


private:
    // Singleton pointer.
    static SignalHandler* 	_instance;

    // Table of pointers to concrete <EventHandler>s
    // registered by applications.
    // NSIG is the number of signals defined in 
    // </usr/include/sys/signal.h>.
    static EventHandler* 	_signalHandlers[NSIG];

};

#endif
