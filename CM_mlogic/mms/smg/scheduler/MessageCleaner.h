/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageCleaner.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGECLEANER_H
#define MESSAGECLEANER_H

#include <unistd.h>
#include "Logger.h"
#include "SignalHandler.h"
#include "SIGHUPHandler.h"
#include "SIGPIPEHandler.h"
#include "SIGTERMHandler.h"
#include "SIGUSR1Handler.h"
#include "SIGINTHandler.h"

class MessageCleaner {
public:
    // Cleaner Operation Types
    enum CLFunction {
        CLAll = 0,	// means do all
        CLSubmit = 1,
        CLDeliver = 2,
        CLSubmitSession = 3,
        CLDeliverSession = 4,
    };

    /**
     * Constructor
     * Set function.
     */
    MessageCleaner(int function);

    /**
     * Deconstructor
     */
    ~MessageCleaner();

    /**
     * Cleaner Initilizaiton 
     * Do nothing presently.
     */
    int init();

    /**
     * Start running cleaner
     */
    void run();

    /**
     * Cause Cleaner stop running
     */
    int stop();


private:
    int				_function;

    // Process ID
    pid_t			_pid;

    // Starting cleaning
    int doClean();

    // Clean Queue Submit operation
    int cleanSubmit();

    // Clean Queue Deliver operation
    int cleanDeliver();

    // Clean Submit Session operation
    int cleanSubSession();

    // Clean Deliver Session operation
    int cleanDelSession();
};

#endif
