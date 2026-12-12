/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageFilter.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEFILTER_H
#define MESSAGEFILTER_H

#include "MessageVisitor.h"
#include "MessageHandleHelper.h"

class MessageFilter : public MessageVisitor {
public:
    MessageFilter();
    ~MessageFilter();
    void visitMessage(MessageHandleHelper* MsgHandleHelper);
};

#endif
