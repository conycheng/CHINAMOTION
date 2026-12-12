/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SMGRoute.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "SMGRoute.h"
#include "Logger.h"

SMGRoute::SMGRoute() {
    _id = 0;
    _prefixs.clear();
    _services.clear();
    _feeType = "";
    _sourceNos.clear();
    _queue = 0;
}

SMGRoute::~SMGRoute() {

}
void SMGRoute::setId(int id) {
    _id = id;

}
  
void SMGRoute::setFeeType(String feeType) {
    _feeType =  feeType;
}

void SMGRoute::setQueue(int queue) {
    _queue = queue;
}

void SMGRoute::setPrefixs(SMGPrefixVector& prefixs) {
    _prefixs = prefixs;

}

int SMGRoute::addPrefix(String& prefix) {
    _prefixs.push_back(prefix);
    return 0;
}

void SMGRoute::setServices(SMGStringVector& services) {
    _services = services;

}

int SMGRoute::addService(String& service) {
    _services.push_back(service);
    return 0;
}

void SMGRoute::setSourceNos(SMGStringVector& sourceNos) {
    _sourceNos = sourceNos;

}

int SMGRoute::addSourceNo(String& sourceNo) {
    _sourceNos.push_back(sourceNo);
    return 0;
}

int SMGRoute::getId() {
    return _id;
}

int SMGRoute::getQueue() {
    return _queue;
}
 
bool SMGRoute::isMatch(String service, String prefix, String feeType,\
	 String sourceNo) {

    // 1st: Check Fee Type
    if (!_feeType.empty()) {
	if (feeType != _feeType) {
     	    Logger::Debug("Unmatch Feetype");
	    return false;
	}
    } 

    // 2nd: Now Check Service Id one by one
    bool ifMatched = true;

    if (!_services.empty()) {
	if (service.empty()) {
	    // Blank serivce Id, unmatched.
            Logger::Debug("Unmatch Service");
	    return false;
	}

	ifMatched = false;

	SMGStringVector::iterator iter = _services.begin();
	while (iter != _services.end()) {
	    //Logger::Debug("ServiceId:%s", (*iter).c_str());
	    if ((*iter) == service) {
		// Service Id matched!
		ifMatched = true;
		break;
	    }
	    iter++;
	}

    }

    if (ifMatched == false) {
        Logger::Debug("Unmatch Service");
	return false;
    }

    //cwz modified on 2003/09/05	
    // 3rd: Now Check Prefix one by one
    if (! _prefixs.empty()) {
    	ifMatched = false;
   	SMGStringVector::iterator iter = _prefixs.begin();
   	//SMGStringVector::size_type i;
    	while (iter != _prefixs.end()) {
		// get route prefix length
		int n = iter->length();
		string token = prefix.substr(0, n);
		//Logger::Debug("Prefix:%s", (*iter).c_str());
		if ((*iter) == token) {
	    		//return true;
			ifMatched=true;
			break;
		}
		iter++;
    	}

    	if (ifMatched == false) {
    		Logger::Debug("Unmatched Prefix");
		return false;
    	}
    } 

    //cwz add on 2003/09/05	
    // 4rd: Now Check SourceNos one by one
    if (_sourceNos.empty()) {
//	Logger::Debug("SourceNos is empty!");
	return true;
    }

    if (sourceNo.empty()) {
    // Blank sourceNo, unmatched.
 	Logger::Debug("Empty SourceNo");
	 return false;
    }

    SMGStringVector::iterator iter = _sourceNos.begin();
    while (iter != _sourceNos.end()) {
	// get route sourceNo length
	int n = iter->length();
	string token = sourceNo.substr(0, n);
	//Logger::Debug("SourceNo:%s", (*iter).c_str());
	if ((*iter) == token) {
	    return true;
	}
	iter++;
    }

    Logger::Debug("Unmatched SourceNo");
    return false;
}
