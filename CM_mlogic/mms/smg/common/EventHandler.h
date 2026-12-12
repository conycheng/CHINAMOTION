/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: EventHandler.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef EVENTHANDLER_H
#define EVENTHANDLER_H

class EventHandler {
public:
    /**
     * Constructor and Deconstructor
     */
    EventHandler() {};

    virtual ~EventHandler() {};

    /**
     * Hook method for the signal method.
     */
     virtual int handleSignal(int signum) = 0;

    // ... other hook methods for other types of
    // events such as timers, I/O, and
    // synchronization objects.
};

#endif
