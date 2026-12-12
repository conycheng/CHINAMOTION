/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageDAOFactory.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "MessageDAOFactory.h"
#include "Logger.h"

MessageDAO*  MessageDAOFactory::_DAOInstance;

MessageDAOFactory::MessageDAOFactory() {
    _DAOInstance = NULL;
}

MessageDAOFactory::~MessageDAOFactory() {

    delete _DAOInstance;
    _DAOInstance = NULL;
}

MessageDAO* MessageDAOFactory::getDAO() {
    // Create a new DAO,
    // return the current one if one already exists. 

    if (_DAOInstance == NULL) {
    	_DAOInstance = new MessageDAOOracle();
    }

    return _DAOInstance;
}

void MessageDAOFactory::releaseDAO() {

    if (_DAOInstance != 0) {
	delete _DAOInstance;
	_DAOInstance = 0;
    }
}
