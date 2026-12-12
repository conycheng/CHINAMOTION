/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageSourceFactory.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "MessageDefs.h"
#include "MessageSourceFactory.h"

MessageSource* MessageSourceFactory::_sourceInstance;

MessageSource* MessageSourceFactory::getMessageSource(int type) {

    // Create a MessageSouce Object according to
    // the type
    
    if (_sourceInstance != NULL) {
	return _sourceInstance;
    }

    switch (type) {
	case MSGSocketSource:
	    _sourceInstance = new MessageSocketSource();
	    return _sourceInstance;
	    break;
	default:
	    /* No such source object */
	    return NULL;
    }
}
