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
 * $Id: ErrorHandle.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */


#include "ErrorHandle.h"
#include "SMGDefs.h"
#include "SMGAttrValueDef.h"
#include "Logger.h"

//////////////////////////////////////////////////////////////////
// System Errors, and related message
//////////////////////////////////////////////////////////////////

ERROR ErrorHandle::sysErr[] =
{
    {SMG_OK, "OK"},
    {SMG_ECOM, "common error"},
    {SMG_EUNMSGT, "Unknown message type"},
    {SMG_ENOCONSO, "no connected socket"},
    {SMG_ESOCK, "socket error"},
    {SMG_EREAD, "read bytes error"},
    {SMG_EWRITE, "write bytes error"},
    {SMG_ECONTENT, "Message content error"},
    {SMG_EEXIST, "attribute alreay exists"},
    {SMG_ETLONG, "string too long"},
    {SMG_ENOROUTE, "no route found"},
    {SMG_EDB, "database error"},
    {SMG_EDBNFD, "not found in database"},
    {SMG_EFILTER, "be filtered"},
    {SMG_EXML, "xml parse error"},
    {SMG_EUNKNOWN, "unknow error"},
    {SMG_EFATAL, "fatal error"},
};

//////////////////////////////////////////////////////////////////
// Message Error Codes, and related message
//////////////////////////////////////////////////////////////////

ERROR ErrorHandle::msgErr[] = 
{
    {EC_OK, "message accepted"},
    {EC_INVMSGTYPE, "invalid message type"},
    {EC_INVMSGSEQ, "invalid message sequence"},
    {EC_REQMORATT, "require more attributes: "},
    {EC_INVSRCNUM, "invalid source number"},
    {EC_INVDESNUM, "invalid destination number"},
    {EC_INVTIMEVAL, "invalid time value"},
    {EC_INVCONTENT, "invalid content"},
    {EC_INVFEECODE, "invalid fee code"},
    {EC_INVSERVICEID, "invalid service id"},
    {EC_INVFEETYPE, "invalid fee type"},
    {EC_FEEUSERTERR, "invalid fee user type"},
    {EC_SYSERR, "system error"},
    {EC_INVVSPID, "invalid VSP Id"},
    {EC_INVSMGID, "invalid SMG Id"},
    {EC_NOROUTE, "no route"},
    {EC_FILTERED, "be filtered"},
    {EC_TIMEOUT, "timeout"},
    {EC_UNKNOWNERR, "unknown error"},
};

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

ErrorHandle::ErrorHandle() {

}

ErrorHandle::~ErrorHandle() {

}

string ErrorHandle::getSysErrorText(int iErrorCode, string mString) {
    bool found = false;
    int length = sizeof(sysErr);
    string retString;

    for(int i = 0; i < length; i++) {
	if(sysErr[i].iErrorCode == iErrorCode) {
	    retString = mString + sysErr[i].cErrorText;
	    return retString;
	}
    }
    if(!found) {
	retString = mString + sysErr[length - 1].cErrorText;
    }

    return retString;
}

string ErrorHandle::getMsgErrorText(int iErrorCode, string mString) {
    bool found = false;
    int length = sizeof(msgErr);
    string retString;

    for(int i = 0; i < length; i++) {
        if(msgErr[i].iErrorCode == iErrorCode) {
            retString = msgErr[i].cErrorText + mString;
            return retString;
        }
    }

    if(!found) {
        retString = msgErr[length - 1].cErrorText + mString;
    }

    return retString;
}

