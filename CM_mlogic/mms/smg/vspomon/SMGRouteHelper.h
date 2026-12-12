/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGRouteHelper.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

/*
 * Route Helper look for route item for message 
 * for Monitor.
 */

#ifndef SMGROUTEHELPER_H
#define SMGROUTEHELPER_H

#include "SMGRouteManager.h"

class SMGRouteHelper {
public:
    /*
     * Constructor
     */
    SMGRouteHelper();

    SMGRouteHelper(SMGRouteVector *routeSet);

    /*
     * Deconstructor
     */
    ~SMGRouteHelper();


    /**
     * Set Route Set
     */
    static void setRouteSet(SMGRouteVector *routeSet);

    /*
     * Select route for certain Message 
     */
    static SMGRoute* routeSelect(String service,
		String prefix, String feeType, String sourceNo);

private:
    static SMGRouteVector	_routeSet;

};

#endif
