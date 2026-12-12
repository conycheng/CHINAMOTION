/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGRoute.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SMGROUTE_H
#define SMGROUTE_H

#include <vector>
#include "SMGDefs.h"

/* Prefixs Vector */
typedef vector<String>  SMGPrefixVector;
typedef vector<String>  SMGStringVector;

class SMGRoute {
public:
    /*
     * Constructor
     */
    SMGRoute();

    /*
     * Deconstructor
     */
    ~SMGRoute();

    /*
     * Set Route Id
     */
    void setId(int id);
  
    /*
     * Set Fee Type
     */
    void setFeeType(String feeType);

    /*
     * Set Queue
     */
    void setQueue(int queue);

    /*
     * set Prefixs Vector
     */
    void setPrefixs(SMGStringVector& prefixs);

    /*
     * Add Prefix
     */
    int addPrefix(String& prefix);

    /*
     * Set ServiceId String Vector
     */
    void setServices(SMGStringVector& services);

    int addService(String& service);

    /*
     * Set SourceNo String Vector
     */
    void setSourceNos(SMGStringVector& sourceNos);

    int addSourceNo(String& sourceNo);

    /*
     * Get Route Id
     */
    int getId();

    /*
     * Get Queue
     */
    int getQueue();
 
    /*
     * Check if route match requirement
     */
    bool isMatch(String service, String prefix, String feeType, String sourceNo);

private:
    int			_id;
    SMGStringVector	_prefixs;
    SMGStringVector	_services;
    String		_feeType;
    SMGStringVector     _sourceNos;
    int			_queue;
};

#endif
