/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: FilterLogger.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include <stdio.h>
#include <stdlib.h>
#include <time.h>
#include <iostream>
#include <string>
#include "SMGAttrDef.h"
#include "SMGAttrValueDict.h"
#include "Message.h"
#include "SMGUtility.h"
#include "FilterLogger.h"


char	FilterLogger::_logFile[256] = {0};

void FilterLogger::setLogFile(const char* file) {
    strncpy(_logFile, file, 256);

}

int FilterLogger::detailLog(Message* message) {
    FILE*	outfd;
    time_t	curtime;
    string	ymd;
    char	logfile[256];

    if (!strcmp(_logFile, "")) {
	// NULL log file
	return -1;
    }

    ymd = SMGUtility::dateString();
    sprintf(logfile, "%s.%s", _logFile, ymd.c_str());
    if ((outfd = fopen(logfile, "a")) == (FILE *)NULL) {
	Logger::log(L_ERR, "Can not open %s for filter detail logging",
				logfile);
	return -1;
    }
    
    curtime = time(0);
    fprintf(outfd, "%s", ctime(&curtime));

    MessageHeader* header = message->getHeader();

    fprintf(outfd, "Message %d - \n", header->getSequence());

    MessageFields* pairs = message->getBody()->getAllFields();

    MessageFields::iterator iter = pairs->begin();
    
    while (iter != pairs->end()) {
	SMGAttrValuePair* pair = (*iter).second;

	int 	valueType = pair->getValueType();
	String 	attrName = pair->getAttrName();
	String	strValue;
	Octet	octValue;
	UInt	intValue;

	SMGAttrValue* attrValue = 0;
	String	valueName;

	fprintf(outfd, "\t");
	switch (valueType) {
	    case AVString:
		pair->getValue(strValue);
		fprintf(outfd, "%s = %s", attrName.c_str(), strValue.c_str());
		break;
	    case AVInt:
		pair->getValue(intValue);
		attrValue =
			SMGAttrValueDict::getValueByType(attrName, intValue);
		if (attrValue != 0) {
                    valueName = attrValue->getValueName();
                    fprintf(outfd, "%s = %s", attrName.c_str(),
				valueName.c_str());
                } else {
                    fprintf(outfd, "%s = %d", attrName.c_str(), intValue);
                }
		break;
	    case AVOctet:
                pair->getValue(octValue);
                intValue = octValue;
                attrValue =
			SMGAttrValueDict::getValueByType(attrName, intValue);
                if (attrValue != 0) {
                    valueName = attrValue->getValueName();
                    fprintf(outfd, "%s = %s", attrName.c_str(),
				valueName.c_str());
                } else {
                    fprintf(outfd, "%s = %d", attrName.c_str(), intValue);
                }

                break;
	    case AVOctets:
		if (pair->getAttrType() == ATContent) {
                    UInt ctLength = pair->getValueLength();
                    pOctets cont = new Octet[ctLength+1];
                    pair->getValue(cont);
                    cont[ctLength] = '\0';

		    fprintf(outfd, "%s = %s", attrName.c_str(), cont);

		    delete [] cont;
		    cont = NULL;
		} else {
		    fprintf(outfd, "%s = [binary]", attrName.c_str());
		}
		break;
	    default:
		fprintf(outfd, "%s = [unknown type]", attrName.c_str());
		break;
	}

	fprintf(outfd, "\n");

	iter++;
    }

    fprintf(outfd, "\n");
    fflush(outfd);
    fclose(outfd);

    return 0;

}

