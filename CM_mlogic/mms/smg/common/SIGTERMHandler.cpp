/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SIGTERMHandler.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <signal.h>
#include "SIGTERMHandler.h"
#include "Logger.h"

SIGTERMHandler::SIGTERMHandler() 
    : _sigTERM(0) {

}

SIGTERMHandler::~SIGTERMHandler() {
    _sigTERM = 0;
}

int SIGTERMHandler::handleSignal(int signum) {
    if (signum == SIGTERM) {
	Logger::log(L_INFO, "meets SIGTERM");
        _sigTERM = 1;
    }
    return 0;
}

bool SIGTERMHandler::isSignalTERM() {

    if (_sigTERM == 1) {
	_sigTERM = 0;
	return true;
    }

    return false;
}

