/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SIGHUPHandler.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <signal.h>
#include "SIGHUPHandler.h"
#include "Logger.h"

SIGHUPHandler::SIGHUPHandler()
    : _sigHUP(0) {

}

SIGHUPHandler::~SIGHUPHandler() {

}

int SIGHUPHandler::handleSignal(int signum) {
    if (signum == SIGHUP) {
	Logger::log(L_INFO, "meets SIGHUP");
    	_sigHUP = 1;
    }
    return 0;
}

bool SIGHUPHandler::isSignalHUP() {

    if (_sigHUP == 1) {
	_sigHUP = 0;
	return true;
    }

    return false;
}
