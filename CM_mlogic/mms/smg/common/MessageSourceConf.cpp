/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageSourceConf.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "MessageSourceConf.h"

void MessageSourceConf::setType(string typeDesc) {
    /*
     * Set Source type by description
     */

    if (typeDesc == "Socket") {
	_type = MSGSocketSource;
    } else {
	_type = MSGOtherSource;
    }
}

int MessageSourceConf::getType() {

    return _type;
}

void MessageSourceConf::setConfig(string file) {

    _configFile = file;
}

string MessageSourceConf::getConfig() {

    return _configFile;
}
