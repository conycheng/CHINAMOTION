/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageSaver.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGESAVER_H
#define MESSAGESAVER_H

#include "../include/SMGAttrDef.h"
#include "../include/Message.h"
#include "SMGUtility.h"
#include "MessageDAOFactory.h"
#include "MessageVisitor.h"
#include "MessageHandleHelper.h"


class MessageSaver : public MessageVisitor {
public:
    MessageSaver();

    ~MessageSaver();

    void visitMessage(MessageHandleHelper* MsgHandleHelper);

private:
    MessageDAO*		_messageDAO;

};

#endif
