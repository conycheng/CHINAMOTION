/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageSourceConf.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGESOURCECONF_H
#define MESSAGESOURCECONF_H

#include "MessageDefs.h"

class MessageSourceConf {
public:
    /*
     * Constructors
     */
    //MessageSourceConf();


    /*
     * Deconstructor
     */
    //~MessageSourceConf();
    
    /*
     * Set Source Type by Description
     */
    void setType(string typeDesc);

    /*
     * Get Source Type
     */
    int getType();

    /*
     * Set Source config file
     */
    void setConfig(string file);

    /*
     * Get Source config file
     */
    string getConfig();

private:
    int			_type;
    string		_configFile;

};

#endif
