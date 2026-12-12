/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGMsgTypeDef.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SMGMSGTYPEDEF_H
#define SMGMSGTYPEDEF_H

#include "SMGDefs.h"

/*
 * Message Types Transfered between SMG and VSP 
 */

const UInt SMSubmit		= 1;
const UInt SMSubmitAck		= 2;
const UInt SMSubmitResp		= 3;
const UInt SMSubmitRespAck	= 4;
const UInt SMSubmitRecp		= 5;
const UInt SMSubmitRecpAck	= 6;
const UInt SMDeliver		= 7;
const UInt SMDeliverAck		= 8;
const UInt SMQueryLink		= 127;
const UInt SMQueryLinkAck	= 128;

#endif
