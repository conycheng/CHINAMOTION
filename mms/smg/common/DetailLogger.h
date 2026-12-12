/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: DetailLogger.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef DETAILLOGGER_H
#define DETAILLOGGER_H

/**
 * Message Detail utility
 */

class DetailLogger {
public:
    /**
     * Constructor
     */
    //DetailLogger();

    /**
     * Deconstructor
     */
    //~DetailLogger();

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
