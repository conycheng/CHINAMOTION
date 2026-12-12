/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGAttribute.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "SMGAttribute.h"

SMGAttribute::SMGAttribute()
{
    _name = "";
    _type = 0;
    _valueType = AVDefault;

}

SMGAttribute::SMGAttribute(String name, Octet type,
		AVType valueType) {
    _name = name;
    _type = type;
    _valueType = valueType;
}

SMGAttribute::~SMGAttribute() {

}

bool SMGAttribute::equals(String name) {
    if (_name == name) {
        return true;
    } else {
        return false;
    }
}

bool SMGAttribute::equals(Octet type) {
    if (_type == type) {
        return true;
    } else {
        return false;
    }
}

String SMGAttribute::getName() {
    return _name;
}

Octet SMGAttribute::getType() {
    return _type;
}

AVType SMGAttribute::getValueType() {
    return _valueType;
}

