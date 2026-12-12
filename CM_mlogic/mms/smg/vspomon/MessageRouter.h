/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageRouter.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEROUTER_H
#define MESSAGEROUTER_H

#include "MessageVisitor.h"

class MessageRouter : public MessageVisitor {
public:
    MessageRouter();
    ~MessageRouter();

    void visitMessage(MessageHandleHelper* MsgHandleHelper);
};

#endif
