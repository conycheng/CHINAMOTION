/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageHandleResult.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEHANDLERESULT_H
#define MESSAGEHANDLERESULT_H

#include <string>
#include "../include/MessageDefs.h"

class MessageHandleResult {
public:

    /**
     * Constructors
     */
    MessageHandleResult();

    MessageHandleResult(int errCode, string errString);

    /**
     * Deconstructor
     */
    ~MessageHandleResult();

    /**
     * Get Error Code
     */
    int getErrorCode();

    /**
     * Get Error string
     */
    string getErrorString();

    /**
     * Set Error Code
     */
    void setErrorCode(int errCode);

    /**
     * Set Error string
     */
    void setErrorString(string errMsg);

private:
    int			_errCode;
    string		_errString;
};

#endif
