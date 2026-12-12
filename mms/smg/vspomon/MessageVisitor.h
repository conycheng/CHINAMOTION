/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageVisitor.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEVISITOR_H
#define MESSAGEVISITOR_H

class MessageHandleHelper;

class MessageVisitor {
public:
    MessageVisitor();
    virtual ~MessageVisitor(); 
    virtual void visitMessage(MessageHandleHelper* MsgHandleHelper) = 0;
};

#endif
