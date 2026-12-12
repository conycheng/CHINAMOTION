/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SIGPIPEHandler.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <signal.h>
#include "SIGPIPEHandler.h"
#include "Logger.h"

SIGPIPEHandler::SIGPIPEHandler()
    : _sigPIPE(0) {

}

SIGPIPEHandler::~SIGPIPEHandler() {

}

int SIGPIPEHandler::handleSignal(int signum) {
    if (signum == SIGPIPE) {
	Logger::log(L_INFO, "meets SIGPIPE");
    	_sigPIPE = 1;
    }
    return 0;
}

bool SIGPIPEHandler::isSignalPIPE() {

    if (_sigPIPE == 1) {
	_sigPIPE = 0;
	return true;
    }

    return false;
}
