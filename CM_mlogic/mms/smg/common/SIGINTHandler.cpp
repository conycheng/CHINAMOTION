/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SIGINTHandler.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <signal.h>
#include "SIGINTHandler.h"
#include "Logger.h"

SIGINTHandler::SIGINTHandler()
    : _sigINT(0) {

}

SIGINTHandler::~SIGINTHandler() {

}

int SIGINTHandler::handleSignal(int signum) {
    if (signum == SIGINT) {
	Logger::log(L_INFO, "meets SIGINT");
    	_sigINT = 1;
    }
    return 0;
}

bool SIGINTHandler::isSignalINT() {

    if (_sigINT == 1) {
	_sigINT = 0;
	return true;
    }

    return false;
}
