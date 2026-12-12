/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGRouteManager.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SMGROUTEMANAGER_H
#define SMGROUTEMANAGER_H

#include <map>
#include "SMGDefs.h"
#include "SMGRoute.h"
#include "XMLParseHelper.h"

/* Route Set */
typedef std::vector<SMGRoute>	SMGRouteVector;

/* Route Set Map */
typedef std::map<string, SMGRouteVector> 	SMGRouteSetMap;

class SMGRouteManager {
public:
    /*
     * Constructor
     */
    SMGRouteManager();

    /*
     * Deconstructor
     */
    ~SMGRouteManager();

    /*
     * Build Route Set Table from XML Config file
     */
    int buildRouteSetTable(string file);

    /*
     * Get Route Set by Id
     */
    SMGRouteVector* getRouteSet(string setId);

    /*
     * get Route Item by condition
     */
    SMGRoute* getRoute(string setId, String service,
		String prefix, String feeType, String sourceNo);

    /*
     * Get Next Route item by condition and current route id
     */
    SMGRoute* getNextRoute(string setId, String service, String prefix,
			String feeType, String sourceNo, int curRouteId);

private:
    SMGRouteSetMap	_routeSetTable;

    /**
     * Parse RouteSet XML file to generate the RouteSet Table
     */
    void parseXML(DOM_Node& startNode);

    void parseRouteSet(string setId, DOM_Node& setNode);

    void stringToToken(SMGStringVector& strVector, string tokens);

};

#endif
