/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageSourceFactory.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGESOURCEFACTORY_H
#define MESSAGESOURCEFACTORY_H

#include "MessageSource.h"
#include "MessageSocketSource.h"

class MessageSourceFactory {
public:
    /*
     * Create a MessageSource according to the type
     */
    static MessageSource* getMessageSource(int type);

private:
    static MessageSource*	_sourceInstance;

};

#endif
