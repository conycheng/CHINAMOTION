/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGDefs.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SMGDEFS_H
#define SMGDEFS_H

#include <string>

/*
 * General data types definition
 */

typedef unsigned int	UInt;

typedef unsigned short	UShort;

typedef unsigned char	Octet;

typedef char		Char;

//typedef unsigned char*	pOctets;
typedef unsigned char*		pOctets;

typedef char*		pChars;

typedef string		String;


/* Attribute Value Type */
enum AVType {
	AVDefault = 0,
    	AVInt,
    	AVString,
    	AVOctet,
    	AVOctets,
    	AVTime
};

/* System Error Codes definition */

enum SMGErrCode {
	SMG_OK = 0,
	SMG_ECOM = 1,		// common error, not fatal
	SMG_EUNMSGT = 2,	// Unknown message type
	SMG_ENOCONSO = 3,		// no connected socket error
	SMG_ESOCK = 4,		// socket error
	SMG_EREAD = 5,		// read bytes error
	SMG_EWRITE = 6,		// write bytes error
	SMG_ETIMEO = 7,		// timeout error
	SMG_ECONTENT = 8,		// Message content error
	SMG_EEXIST = 9,		// attribute alreay exists
	SMG_ETLONG = 10,		// too long string
	SMG_ENOROUTE = 11,		// no route set found
	SMG_EDB = 12,		// database error
	SMG_EDBNFD = 13,		// not found in database
	SMG_EFILTER = 14,		// be filtered
	SMG_EXML = 15,		// xml parse error
	SMG_EUNKNOWN = 16,		// unknow error
	SMG_ESTOP,		// asked stop
	SMG_EFATAL,		// fatal error, process exit
};

/*
 * Tell parent process how to do according to the exit status
 * when child process exit.
 */
enum PIndicator {
        PEXIT = 0,      // Process exit
        PFORK = 1,      // Fork child process
};

#define	PID_DIR		"run"
#define	PID_SCHE	"vsposch"
#define	PID_CLEAN	"cleaner"
#define	DETAIL_DIR	"message"
#define DETAIL_FILE	"details"
#define LOGSUF_UP	"vspt"
#define LOGSUF_DOWN	"vspo"
#define	FILTER_DIR	"filtered"
#define	FILTER_FILE	"details"
#define	ROUTE_DIR	"noroute"

#endif

