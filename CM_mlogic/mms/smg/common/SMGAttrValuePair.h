/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGAttrValuePair.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SMGATTRVALUEPAIR_H
#define SMGATTRVALUEPAIR_H

#include <stdlib.h>
#include <string.h>
#include <string>
#include "SMGDefs.h"
#include "Logger.h"

class SMGAttrValuePair
{
public:
    /*
     * Constructor
     */
    SMGAttrValuePair();

    /*
     * Constructor for Integer Value
     * param	attrName	Attribute Name
     * param	attrType	Attribute Type
     * param	valueType	Attribute Value Type
     * param	valueLength	Attribute Value Length
     * param	valueInt	Attribute Integer Value
     */
    SMGAttrValuePair(String attrName, Octet attrType,
		AVType valueType, UShort valueLength,
		UInt valueInt);

    /*
     * Constructor for String Value
     */
    SMGAttrValuePair(String attrName, Octet attrType,
		AVType valueType, UShort valueLength,
		String valueString);

    /*
     * Constructor for Octet Value
     */
    SMGAttrValuePair(String attrName, Octet attrType,
		AVType valueType, UShort valueLength,
		Octet valueOct);

    /*
     * Constructor for Octets Value
     */
    SMGAttrValuePair(String attrName, Octet attrType,
		AVType valueType, UShort valueLength,
		pOctets valueOctets);

    /*
     * Deconstructor
     */
    ~SMGAttrValuePair();

    /**
     * Set/get Attribute Name
     */
    void setAttrName(const String name);

    String getAttrName();

    /**
     * Set/Get Attribute Type
     */
    void setAttrType(const Octet type);

    Octet getAttrType();
 
    /**
     * Set/Get Value Type
     */
    void setValueType(const AVType type);

    AVType getValueType();

    /**
     * Set/Get Value Length
     */
    void setValueLength(const UShort length);

    UShort getValueLength();
    
    /**
     * Set/Get Integer Value
     */
    void setValue(const UInt value);

    void getValue(UInt& value);

    /**
     * Set/Get String Value
     */
    void setValue(const String value);

    void getValue(String& value);

    /**
     * Set/Get Octet Value
     */
    void setValue(const Octet value);

    void getValue(Octet& value);

    /**
     * Set/Get Octets Value
     */
    void setValue(const pOctets value, const int length);

    int getValue(pOctets value);

private:
    String		_attrName;
    Octet		_attrType;
    AVType		_valueType;
    UShort		_valueLength;
    UInt		_valueInt;
    String		_valueString;
    Octet		_valueOctet;
    pOctets		_valueOctets;

};

#endif
