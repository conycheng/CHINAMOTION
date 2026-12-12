/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SIGCHLDHandler.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <signal.h>
#include "SIGCHLDHandler.h"
#include "Logger.h"


SIGCHLDHandler::SIGCHLDHandler()
    : _sigCHLD(0) {

}

SIGCHLDHandler::~SIGCHLDHandler() {
    _sigCHLD = 0;
}

int SIGCHLDHandler::handleSignal(int signum) {
    if (signum == SIGCHLD) {
	Logger::log(L_INFO, "meets SIGCHLD");
	_sigCHLD = 1;
    }
    return 0;
}

bool SIGCHLDHandler::isSignalCHLD() {
    if (_sigCHLD == 1) {
	_sigCHLD = 0;
	return true;
    }

    return false;
}

