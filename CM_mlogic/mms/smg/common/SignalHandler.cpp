/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SignalHandler.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "SignalHandler.h"
#include <signal.h>

SignalHandler*	SignalHandler::_instance = 0;
EventHandler*   SignalHandler::_signalHandlers[NSIG];

SignalHandler* SignalHandler::instance() {
    if (_instance == 0) {
	_instance = new SignalHandler;
    }
    return _instance;
}

EventHandler* SignalHandler::registerHandler(int signum,
		EventHandler* handler) {

    // Copy the <oldHandler> from the <signum> slot in
    // the <_signalHandlers> table.
    EventHandler* oldHandler = _signalHandlers[signum];

    // Store <handler> into the <signum> slot in the
    // <_signalHandlers> table.
    _signalHandlers[signum] = handler;

    // Register the <dispatcher> to handle this
    // <signum>.
    signal(signum, dispatcher);

    return oldHandler;
}

int SignalHandler::removeHandler(int signum) {
    // set the slot in the <_signalHandlers> table to NULL.
    _signalHandlers[signum] = 0;
    return 0; 
}

SignalHandler::SignalHandler() {

}


void SignalHandler::dispatcher(int signum) {

    // Perform a sanity check ...
    if (_signalHandlers[signum] != 0) {
	// reset the handler for <signum> in the <_signalHandlers>.
        signal(signum, dispatcher);

	// Dispatch the handler's hook method
	_signalHandlers[signum]->handleSignal(signum);
    }

}

