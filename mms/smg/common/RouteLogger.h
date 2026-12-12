/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: RouteLogger.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef ROUTELOGGER_H
#define ROUTELOGGER_H

/**
 * Message No route found detail utility
 */

class RouteLogger {
public:
    /**
     * Constructor
     */
    //RouteLogger();

    /**
     * Deconstructor
     */
    //~RouteLogger();

    /**
     * Initilize log file
     */
    static void setLogFile(const char* file);

    /**
     * Log Message Detail
     */
    static int detailLog(Message* message);

private:
    static char		_logFile[256];

};

#endif
