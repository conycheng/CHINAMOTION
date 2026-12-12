/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGUtility.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

/*
 * Utility functions for message packet handle
 * and encoding
 */

#ifndef SMGUTILITY_H
#define SMGUTILITY_H

#include "SMGDefs.h"
#include "SMGAttribute.h"
#include "SMGAttrDict.h"
#include "SMGAttrValueDict.h"
#include "MessageBody.h"

class SMGUtility
{
public:
    /**
     * Unpack Attribute Value Pair String to SMGAttrValuePair List
     * param data	octets to be converted
     * param length	octets length
     * return
     * new create Attribute/Value pairs list
     */
    static MessageFields* octetsToPairs(const pOctets data, const int length);

    /**
     * Pack SMGAttrValuePair list to packet octets
     * param fields	Attribute/Value pairs list 
     * param data	buffer to save the converted packet octets
     * param length	indicate buffer length	
     *
     * return
     * converted packet octets length
     */
    static int pairsToOctets(MessageFields* fields, pOctets data, 
				const int length);

    // Print Attribute/Value pair
    static void pairPrint(SMGAttrValuePair* pair);

    /**
     * Encode octets to base64 string
     * param data	octets to be converted
     * param length	octets length
     * return
     * base64 encoded string
     */
    static string base64Encode(const pOctets data, const int length);

    /**
     * Decode base64 string to octets
     * param sreStr	source string to be decoded
     * param destData	buffer to save decoded octets string
     * param length	buffer length	
     * return
     * decoded octets data length
     */
    static int base64Decode(const string srcStr, pOctets destData,
				const int length);
    /**
     * Create a directory
     */
    static int makedir(const char *dir);

    /**
     * Return Current date string in format:
     * yyyymmdd
     */
    static string dateString();

    /**
     * Read/Write process id to file
     */
    static pid_t readpid(const char* pidfile);

    static int writepid(pid_t pid, const char* pidfile);

private:
	static string Base64Table;

    // Decode Table gives the index of any valid
    // base64 character in the Base64 table
    // 65 == A, 97 == a, 48 == 0, 43 == +, 47 == /

    // 0  1  2  3  4  5  6  7  8  9 
    static string::size_type SMGUtility::DecodeTable[];

};

#endif
