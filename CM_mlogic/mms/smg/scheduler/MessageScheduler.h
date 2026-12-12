/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageScheduler.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGESCHEDULER_H
#define MESSAGESCHEDULER_H

#include <unistd.h>
#include "Logger.h"
#include "SignalHandler.h"
#include "SIGHUPHandler.h"
#include "SIGPIPEHandler.h"
#include "SIGTERMHandler.h"
#include "SIGUSR1Handler.h"
#include "SIGINTHandler.h"
#include "SMGRouteManager.h"


class MessageScheduler {
public:
    enum RTType {
	RTTimeout,
	RTOverRetry,
	RTFailed,
    };

    /**
     * Constructor
     * Set config file,
     * Set how many threads should be created
     */
    MessageScheduler(string routeConf);

    /**
     * Deconstructor
     */
    ~MessageScheduler();

    /**
     * Scheduler Initilizaiton 
     * Build Route Set configuration
     */
    int init();

    /**
     * Start running scheduler
     */
    void run();

    /**
     * Cause Monitor stop running
     */
    int stop();


private:
    bool			_ifInit;
    string			_routeset;
    SMGRouteManager		_routeMan;

    // Process ID
    pid_t			_pid;


    // Rerouting message when another route available
    int reRoute();

    // Reset message status
    int resetMessage();

};

#endif
