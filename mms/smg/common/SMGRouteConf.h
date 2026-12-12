/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGRouteConf.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SMGROUTECONF_H
#define SMGROUTECONF_H

#include <string>

class SMGRouteConf {
public:
    /**
     * Constructor
     */
    //SMGRouteConf();

    /**
     * Deconstructor
     */
    //~SMGRouteConf();

    /**
     * Set RouteSet Id 
     */
    void setRouteSetId(string setId);
  
    /**
     * Get RouteSet Id
     */
    string getRouteSetId();

    /**
     * Set RouteSet source file
     */
    void setSource(string file);

    /**
     * Get RouteSet source file
     */
    string getSource();

private:
    string	_routeSetId;
    string	_sourceFile;

};

#endif
