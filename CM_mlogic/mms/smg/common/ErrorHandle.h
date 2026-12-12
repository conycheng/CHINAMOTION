/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Author: Zhao Shutao
 *
 * Last updated by Linux Lin
 *
 */

/*
 * $Id: ErrorHandle.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */


#ifndef ERRORHANDLE_H
#define ERRORHANDLE_H

#include "SMGDefs.h"

typedef struct {
	int iErrorCode;
	const char* cErrorText;
} ERROR;

class ErrorHandle {
public:
    ErrorHandle();
    virtual ~ErrorHandle();

public:
    static string getSysErrorText(int iErrorCode, string mString);
    static string getMsgErrorText(int iErrorCode, string mString);
    static ERROR sysErr[];
    static ERROR msgErr[];
};

#endif
