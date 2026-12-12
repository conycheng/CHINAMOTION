/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGAttrValue.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "SMGAttrValue.h"

SMGAttrValue::SMGAttrValue() {
    _attrName = "";
    _attrName = "";
    _value = 0;
}

SMGAttrValue::SMGAttrValue(String attrName, String valueName,
		UInt value) {
    _attrName = attrName;
    _valueName = valueName;
    _value = value;
}

SMGAttrValue::~SMGAttrValue() {

}

String SMGAttrValue::getValueName() {
    return _valueName;
}

UInt SMGAttrValue::getValue() {
    return _value;
}

