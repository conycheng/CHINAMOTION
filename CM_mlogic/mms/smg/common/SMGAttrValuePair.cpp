/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGAttrValuePair.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "SMGAttrValuePair.h"

SMGAttrValuePair::SMGAttrValuePair() {
    _attrName = "";
    _attrType = 0;
    _valueType = AVDefault;
    _valueLength = 0;
    _valueInt = 0;
    _valueString = "";
    _valueOctet = '\0';
    _valueOctets = NULL;
}

SMGAttrValuePair::SMGAttrValuePair(String attrName,
		Octet attrType, AVType valueType,
		UShort valueLength, UInt valueInt) {

    _attrName = attrName;
    _attrType = attrType;
    _valueType = valueType;
    _valueLength = valueLength;
    _valueInt = valueInt;
    _valueString = "";
    _valueOctet = '\0';
    _valueOctets = NULL;
}

SMGAttrValuePair::SMGAttrValuePair(String attrName,
		Octet attrType, AVType valueType,
		UShort valueLength, String valueString) {

    _attrName = attrName;
    _attrType = attrType;
    _valueType = valueType;
    _valueLength = valueLength;
    _valueString = valueString;
    _valueInt = 0;
    _valueOctet = '\0';
    _valueOctets = NULL;
}

SMGAttrValuePair::SMGAttrValuePair(String attrName,
		Octet attrType, AVType valueType,
		UShort valueLength, Octet valueOct) {

    _attrName = attrName;
    _attrType = attrType;
    _valueType = valueType;
    _valueLength = valueLength;
    _valueInt = 0;
    _valueString = "";
    _valueOctet = valueOct;
    _valueOctets = NULL;
}

SMGAttrValuePair::SMGAttrValuePair(String attrName,
		Octet attrType, AVType valueType,
		UShort valueLength, pOctets valueOctets) {

    _attrName = attrName;
    _attrType = attrType;
    _valueType = valueType;
    _valueLength = valueLength;
    _valueString = "";
    _valueInt = 0;
    _valueOctet = '\0';

    /*
     * Allocate space for octets
     */
    _valueOctets = new Octet[valueLength];
    memcpy(_valueOctets, valueOctets, valueLength);
    //Logger::Debug("Octets value: %s", _valueOctets);
}

SMGAttrValuePair::~SMGAttrValuePair() {
    if (_valueOctets != NULL)
    {
        delete [] _valueOctets;
	_valueOctets = NULL;
    }
}

void SMGAttrValuePair::setAttrName(const String name) {
    _attrName = name;
}

String SMGAttrValuePair::getAttrName() {
    return _attrName;
}

void SMGAttrValuePair::setAttrType(const Octet type) {
    _attrType = type;

}

Octet SMGAttrValuePair::getAttrType() {
    return _attrType;

}

void SMGAttrValuePair::setValueType(const AVType type) {
    _valueType = type; 
}

AVType SMGAttrValuePair::getValueType() {
    return _valueType;
}

void SMGAttrValuePair::setValueLength(const UShort length) {
    _valueLength = length;
}

UShort SMGAttrValuePair::getValueLength() {
    return _valueLength;
}

void SMGAttrValuePair::setValue(const UInt value) {
    _valueInt = value;
    _valueLength = sizeof(UInt);
}

void SMGAttrValuePair::getValue(UInt& value) {
    value = _valueInt;
}

void SMGAttrValuePair::setValue(const String value) {
    _valueString = value;
    _valueLength = value.length();
}

void SMGAttrValuePair::getValue(String& value) {
    value = _valueString;
}

void SMGAttrValuePair::setValue(const Octet value) {
    _valueOctet = value;
    _valueLength = 1;
}

void SMGAttrValuePair::getValue(Octet& value) {
    value = _valueOctet;
}

void SMGAttrValuePair::setValue(const pOctets value, const int length) {
    delete [] _valueOctets;

    _valueLength = length;
    _valueOctets = new Octet[length];
    if (_valueOctets != NULL) {
    	memcpy(_valueOctets, value, length);
    }
}

int SMGAttrValuePair::getValue(pOctets value) {
    memcpy(value, _valueOctets, _valueLength);
    return _valueLength;
}

