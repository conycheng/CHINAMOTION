/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGAttrDef.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SMGATTRDEF_H
#define SMGATTRDEF_H

#include "SMGDefs.h"

/*
 * Message Body Attributes Transfered between SMG and VSP 
 */

const Octet ATVSPId			= 1;
const Octet ATSMGId			= 2;
const Octet ATSrcTerminalId		= 3;
const Octet ATNumberOfDests		= 4;
const Octet ATDestTerminalId		= 5;
const Octet ATServiceId			= 6;
const Octet ATFeeUserType		= 7;
const Octet ATFeeType			= 8;
const Octet ATFeeCode			= 9;
const Octet ATFeeTerminalId		= 10;
const Octet ATPriority			= 11;
const Octet ATDataType			= 12;
const Octet ATDataEncode		= 13;
const Octet ATRegisteredDelivery	= 14;
const Octet ATMessageState		= 15;
const Octet ATValidTime			= 16;
const Octet ATScheduleTime		= 17;
const Octet ATDoneTime			= 18;
const Octet ATSubmitTime		= 19;
const Octet ATContent			= 20;
const Octet ATErrorCode			= 21;
const Octet ATReplyMessage		= 22;
const Octet ATMobileType		= 23;
const Octet ATGWMessageId		= 24;
const Octet ATQueryType			= 25;
const Octet ATMobileModel		= 26;
const Octet ATMOTFlag			= 27;
const Octet ATMessageStyle		= 28;
const Octet ATSubscribeType		= 29;
const Octet ATRequestMethod		= 30;
const Octet ATAreaCode			= 31;
const Octet ATOperationCode		= 32;
const Octet ATFixedFee			= 33;
const Octet ATMMSId			= 40;
#endif
