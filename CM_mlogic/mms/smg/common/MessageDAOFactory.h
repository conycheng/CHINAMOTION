/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageDAOFactory.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEDAOFACTORY_H
#define MESSAGEDAOFACTORY_H

#include "MessageDAO.h"
#include "MessageDAOOracle.h"

class MessageDAOFactory {
public:
    /*
     * Constructors
     */
    MessageDAOFactory();

    /*
     * Deconstructor
     */
    ~MessageDAOFactory();
    

    /**
     * Create MessageDAO Object
     */
    static MessageDAO* getDAO();

    /**
     * Release MessageDAO Object
     */
    static void releaseDAO();

private:
    static MessageDAO* 	_DAOInstance;

};

#endif
