/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MonitorConf.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MONITORCONF_H
#define MONITORCONF_H

#include <string>
#include "MessageSourceConf.h"
#include "SMGRouteConf.h"
#include "XMLParseHelper.h"

class MonitorConf {
public:
    /**
     * Constructor
     */
    MonitorConf();

    /**
     * Deconstructor
     */
    ~MonitorConf();

    /**
     * Build Monitor configuration
     * Parse XML config file
     */
    static int parseConf(string confFile);

    /**
     * Get VSP Id
     */
    static string getVSPId();

    /**
     * Get Service No
     */
    static string getServiceNo();

    /**
     * Get Message Source Downlink/Uplink config
     */
    static string getUpLinkConf();

    static string getDownLinkConf();

    /**
     * Get Message Source Type
     */
    static int getMessageSourceType();

    /**
     * Get RouteSet Id
     */
    static string getRouteSetId();

    /**
     * Get RouteSet Source file
     */
    static string getRouteSetSource();

    /**
     * Get Filter indicator
     */
    static bool getFilter();

    /**
     * Get Flow setting
     */
    static int getFlow();

private:
    static string		_VSPId;
    static string		_serviceNo;
    static MessageSourceConf	_downLinkConf;
    static MessageSourceConf	_upLinkConf;
    static SMGRouteConf	_routeConf;
    static bool		_filter;
    static int			_flow;

    /**
     * Fetch Config value
     */
    static void parseXML(DOM_Node& startNode);

};

#endif
