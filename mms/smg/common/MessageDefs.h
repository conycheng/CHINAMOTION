/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageDefs.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEDEFS_H
#define MESSAGEDEFS_H

#include "SMGDefs.h"

/* Message Source Types */
const int MSGSocketSource	= 1;
const int MSGOtherSource	= 2;

/* Define Message Body with Base64 encoded */
#define	BASE64CODEC		1

/*
 * Max Attribute Value length
 */
#define MAXVALUELEN		65532

/*
 * message content field should not be longer than this,
 * otherwise must be splitered
 */

#define MSG_CONTENT_MAX 140

/* Message Status in submit queue */
enum STMessage {
	MSGReady = 0,
	MSGONProcess = 9,
	MSGDelivered = 10,
	MSGDelTempFail = 11,
	MSGDelPermFail = 12,
	MSGDelTimeout = 13,
	MSGDelOverTimes = 14,
	MSGDelFailed = 15,
	MSGResponded = 20,
	MSGRespFail = 21,
	MSGRespTimeout = 22,
	MSGRespOverTimes = 23,
	MSGReceipted = 30,
};

enum RSTMessage {
	RMSGReady = 0,
	RMSGDelivered = 10,
	RMSGDelTempFail = 11,
	RMSGDelPermFail = 12,
	RMSGDelTimeout = 13,
	RMSGDelOverTimes = 14,
};


/* Timeout setting for Message deliver */
#define TIMEOUTSECONDS		3600

/* Retry times setting for Message deliver */
#define DELRETRYTIMES		5

#endif
