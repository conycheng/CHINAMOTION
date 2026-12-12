/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGRouteHelper.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

/*
 * Route Helper look for route item for message 
 * for Monitor.
 */

#include "SMGRouteHelper.h"
#include "Logger.h"

SMGRouteVector       SMGRouteHelper::_routeSet;

SMGRouteHelper::SMGRouteHelper() {

}

SMGRouteHelper::SMGRouteHelper(SMGRouteVector *routeSet) {
    _routeSet = (*routeSet);
}

SMGRouteHelper::~SMGRouteHelper() {

}
void SMGRouteHelper::setRouteSet(SMGRouteVector *routeSet) {
    _routeSet = (*routeSet);
}

SMGRoute* SMGRouteHelper::routeSelect(String service, String prefix,
		String feeType, String sourceNo) {

    SMGRouteVector::iterator iter = _routeSet.begin();

    for ( ; iter != _routeSet.end(); iter++) {
	Logger::Debug("Route [%d]", (*iter).getId());
	if ((*iter).isMatch(service, prefix, feeType, sourceNo)) {
	    return &(*iter);
	}
    } 

    return NULL;
}
