/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageSpliter.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGESPLITER_H
#define MESSAGESPLITER_H

#include "MessageVisitor.h"

class MessageSpliter : public MessageVisitor {
public:
    MessageSpliter();

    ~MessageSpliter();

    void visitMessage(MessageHandleHelper* MsgHandleHelper);
};

#endif
