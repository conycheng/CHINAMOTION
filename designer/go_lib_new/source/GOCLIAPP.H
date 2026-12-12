/*
 *  Copyright © Northwoods Software Corporation, 1995-2002. All Rights
 *  Reserved.
 *
 *  Restricted Rights: Use, duplication, or disclosure by the U.S.
 *  Government is subject to restrictions as set forth in subparagraph
 *  (c) (1) (ii) of DFARS 252.227-7013, or in FAR 52.227-19, or in FAR
 *  52.227-14 Alt. III, as applicable.
 *
 *  This software is proprietary to and embodies the confidential
 *  technology of Northwoods Software Corporation. Possession, use, or
 *  copying of this software and media is authorized only pursuant to a
 *  valid written license from Northwoods or an authorized sublicensor.
 */

// gocliapp.h
//
#ifndef _GOCLIAPP_H_
#define _GOCLIAPP_H_

/////////////////////////////////////////////////////////////////////////////
// CClientApp:
//
//  This dummy class mimics the definition of a client application's
//  definition of an extended CWinApp class with the required
//  GO++ CGoAppMixIn extensions.
//
//  There is no implementation for this dummy class.  It is only used to
//  cast the result of a call to AfxGetApp.

class CClientApp: public CWinApp, public CGoAppMixIn
{
};

/////////////////////////////////////////////////////////////////////////////
#endif // _GOCLIAPP_H_
