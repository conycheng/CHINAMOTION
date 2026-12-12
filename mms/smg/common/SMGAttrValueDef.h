/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGAttrValueDef.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SMGATTRVALUEDEF_H
#define SMGATTRVALUEDEF_H

#include "SMGDefs.h"

/*
 * Message Body Attributes Transfered between SMG and VSP 
 */

/* Mobile_Type definition */
enum AVMobileType {
	MTDefault = 0,
	MTNokia = 1,
	MTMotolora = 2,
	MTEricssion = 3,
	MTSumsung = 4
};

/* Data_Type definition */
enum  AVDataType {
	DTText = 0,
	DTOTA,
	DTImage,
	DTRing,
	DTOther
};

/* Data_Encode definition */
enum AVDataEncode {
	DETxtDefault = 0,
	DETxtEng,
	DETxtGB,
	DETxtB5,
	DETxtUCS2,
	DEImageJPG = 65,
	DEImageBMP = 66,
	DERingChod = 130
};

/* Registered_Delivery definition */
enum AVRegDelivery {
	RGNotRequired = 0,
	RGRequired = 1,
	RGReqSMCCDR = 2
};

/* Message_State definition */
enum AVMessageState {
	MSENRoute = 1,
	MSDelivered = 2,
	MSExpired = 3,
	MSDeleted = 4,
	MSUndeliverable = 5,
	MSAccepted = 6,
	MSUnkown = 7,
	MSRejected = 8
};

/* Error_Code definition */
enum AVErrorCode {
	EC_OK = 0,
	EC_INVMSGTYPE,
	EC_INVMSGSEQ,
	EC_REQMORATT,
	EC_INVSRCNUM,
	EC_INVDESNUM,
	EC_INVTIMEVAL,
	EC_INVCONTENT,
	EC_INVFEECODE,
	EC_INVSERVICEID,
	EC_INVFEETYPE,
	EC_FEEUSERTERR,

	EC_SYSERR = 128,
	EC_INVVSPID = 129,
	EC_INVSMGID = 130,
	EC_NOROUTE = 131,
	EC_FILTERED = 132,
	EC_TIMEOUT = 133,
	EC_UNKNOWNERR = 255
};

#endif
