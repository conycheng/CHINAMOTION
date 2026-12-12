/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SIGUSR1Handler.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <signal.h>
#include "SIGUSR1Handler.h"
#include "Logger.h"

SIGUSR1Handler::SIGUSR1Handler()
    : _sigUSR1(0) {

}

SIGUSR1Handler::~SIGUSR1Handler() {

}

int SIGUSR1Handler::handleSignal(int signum) {
    if (signum == SIGUSR1) {
	Logger::log(L_INFO, "meets SIGUSR1");
    	_sigUSR1 = 1;
    }
    return 0;
}

bool SIGUSR1Handler::isSignalUSR1() {

    if (_sigUSR1 == 1) {
	_sigUSR1 = 0;
	return true;
    }

    return false;
}
