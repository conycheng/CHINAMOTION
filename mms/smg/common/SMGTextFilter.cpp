/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGTextFilter.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <sys/types.h>
#include <unistd.h>
#include <sys/stat.h>
#include <fcntl.h>
#include <errno.h>
#include <string.h>
#include "Logger.h"
#include "SMGTextFilter.h"

bool SMGTextFilter::_initialized = false;
SMGStringVector SMGTextFilter::_wordsDict;


SMGTextFilter::SMGTextFilter() {

}

SMGTextFilter::~SMGTextFilter() {

}

int SMGTextFilter::initDict(string dictFile) {
    const char*	file;
    int		fd, n;
    char	buffer[256];

    if (_initialized) {
        return 0;
    }

    file = dictFile.c_str();

    if ((fd = open(file, O_RDONLY)) == -1) {
	Logger::log(L_ERR, "open file %s error: %s", file,
				strerror(errno));
	return -1;
    }

    // Read words to build dictionary

    _wordsDict.clear();
    while ((n = readword(fd, buffer, 256)) > 0) {
	string word = buffer;
	_wordsDict.push_back(word);
    }

    close(fd);

    if (n == -1) {
	Logger::log(L_ERR, "init filter dictionary error");
	return -1;
    }

    _initialized = true;
    return 0;
}

bool SMGTextFilter::doFilter(string content) {

    SMGStringVector::iterator iter = _wordsDict.begin();

    while (iter != _wordsDict.end()) {
	if (content.find(*iter, 0) != string::npos) {
	    // Found!
	    return true;
	}
	iter++;
    }

    return false;
}

#define MAXLINE	1024

ssize_t SMGTextFilter::myRead(int fd, char *ptr) {
    static int      read_cnt = 0;
    static char     *read_ptr;
    static char     read_buf[MAXLINE];

    if (read_cnt <= 0) {
again:
    	if ( (read_cnt = read(fd, read_buf, sizeof(read_buf))) < 0) {
            if (errno == EINTR)
                goto again;

            return(-1);
        } else if (read_cnt == 0) {
            return(0);
	}

        read_ptr = read_buf;
    }

    read_cnt--;
    *ptr = *read_ptr++;
    return(1);
}

ssize_t SMGTextFilter::readword(int fd, char *sptr, int maxlen) {
    int     n, rc;
    char    c, *ptr;

    ptr = sptr;
    for (n = 1; n < maxlen; n++) {
        if ( (rc = myRead(fd, &c)) == 1) {
            if (c == '\n') {
                break;  /* newline is not stored*/
	    }
            *ptr++ = c;

        } else if (rc == 0) {
            if (n == 1)
                return(0);      /* EOF, no data read */
            else
                break;          /* EOF, some data was read */
        } else {
	    Logger::log(L_ERR, "readword error");
            return(-1);             /* error, errno set by read() */
	}
    }

        *ptr = 0;       /* null terminate like fgets() */
        return(n);
}
/* end readline */

