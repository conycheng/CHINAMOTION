/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: ServerConf.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SERVERCONF_H
#define SERVERCONF_H

#include <string>
#include "XMLParseHelper.h"

typedef struct queueparam {
    int		tosecs;	// Timeout Seconds
    int		retry;	// Retry times
    int		rstsecs;	// Interval for resetting
				// status from "Onprocess" to "Ready"
} QueueParam;

typedef struct sourceparam {
    int		tosecs;	// Timeout seconds when reading
} SourceParam;

typedef struct cleanparam {
    int		interval; // interval between two operations
    int		timeout;  // maximum message kept time
} CleanParam;

typedef struct msgparam {
    int		maxcontlen;	// Max content octets length
} MsgParam;

class ServerConf {
public:
    /**
     * Constructor
     */
    //ServerConf();

    /**
     * Deconstructor
     */
    //~ServerConf();

    /**
     * Build Server configuration
     * Parse XML config file
     */
    static int parseConf(string confFile);

    /**
     * Get MessageSource Timeout setting
     */
    static int getSourceTOSec();

    /**
     * Get Submit Queue Setting
     */
    static int getSubmitTOSec();

    static int getSubmitRetry();

    static int getSubmitRstSec();

    /**
     * Get Deliver Queue Setting
     */
    static int getDeliverTOSec();

    static int getDeliverRetry();

    static int getDeliverRstSec();

    /**
     * Get Cleaner pause interval between two operations
     */
    static int getCleanInterval();

    static int getCleanTimeout();

    /**
     * Get Message Setting
     */
    static int getMaxContentLength();

private:
    static QueueParam		_queueSub;
    static QueueParam		_queueDel;
    static SourceParam		_source;
    static CleanParam		_clean;
    static MsgParam		_message;

    /**
     * Fetch Config value
     */
    static void parseXML(DOM_Node& startNode);

    /**
     * Parse MessageQueue Config
     */
    static void parseQueue(QueueParam* param, DOM_Node& startNode);

    static void parseSource(SourceParam* param, DOM_Node& startNode);

    static void parseClean(CleanParam* param, DOM_Node& startNode);

    static void parseMessage(MsgParam* param, DOM_Node& startNode);
};

#endif
