/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageHandleResult.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "MessageHandleResult.h"

MessageHandleResult::MessageHandleResult() {
    _errCode = 0;
    _errString = "";
}

MessageHandleResult::MessageHandleResult(int errCode, string errString) {

    _errCode = errCode;
    _errString = errString;
}

MessageHandleResult::~MessageHandleResult() {

}

int MessageHandleResult::getErrorCode() {
    return _errCode;
}

string MessageHandleResult::getErrorString() {
    return  _errString;
}

void MessageHandleResult::setErrorCode(int errCode) {
    _errCode = errCode;
}

void MessageHandleResult::setErrorString(string errMsg) {
    _errString = errMsg;

}
