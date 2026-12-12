/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: FilterLogger.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef FILTERLOGGER_H
#define FILTERLOGGER_H

/**
 * Filtered Message Detail utility
 */

class FilterLogger {
public:
    /**
     * Constructor
     */
    //FilterLogger();

    /**
     * Deconstructor
     */
    //~FilterLogger();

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
