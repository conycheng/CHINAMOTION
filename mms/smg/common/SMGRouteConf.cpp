/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGRouteConf.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "SMGRouteConf.h"

void SMGRouteConf::setRouteSetId(string setId) {
    _routeSetId = setId;
}
  
string SMGRouteConf::getRouteSetId() {
    return _routeSetId;
}

void SMGRouteConf::setSource(string file) {
    _sourceFile = file;
}

string SMGRouteConf::getSource() {
    return _sourceFile;
}
