/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageDeliver.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEDELIVER_H
#define MESSAGEDELIVER_H

#include "MessageVisitor.h"
#include "MessageDAOFactory.h"
#include "MessageHandleHelper.h"
#include "MessageBody.h"

class MessageDeliver : public MessageVisitor {
public:
    MessageDeliver();
    ~MessageDeliver();

    void visitMessage(MessageHandleHelper* MsgHandleHleper);

private:
    MessageDAO*		_messageDAO;


private:
	bool MessageDeliver::RemoveRepeatedMsgAttr(
		String& msgContent,int& msgLength,
		MessageBody  *pMsgBody);

	void ResultJudge(int ret, MessageHandleHelper* MsgHandleHelper);

};

#endif
