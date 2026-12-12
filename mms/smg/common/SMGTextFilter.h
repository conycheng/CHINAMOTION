/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGTextFilter.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SMGTEXTFILTER_H
#define SMGTEXTFILTER_H

#include <vector>
#include "SMGDefs.h"

/* Filter Words Dictionary */
typedef std::vector<String> SMGStringVector;

class SMGTextFilter
{
public:
    /*
     * Constructor
     */
    SMGTextFilter();

    /*
     * Deconstructor
     */
    ~SMGTextFilter();


    /*
     * Initialize Words Dictionary
     */
    static int initDict(string dictFile);

    /*
     * Filter content aganst the words dictionary
     */
    static bool doFilter(string content);

private:
    static bool		_initialized;
    static SMGStringVector	_wordsDict;


    static ssize_t myRead(int fd, char *ptr);

    static ssize_t readword(int fd, char *sptr, int maxlen);

};


#endif
