/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SocketSourceConf.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef SOCKETSOURCECONF_H
#define SOCKETSOURCECONF_H

#include <sys/socket.h>
#include "SMGDefs.h"

class SocketSourceConf {
public:
    /*
     * Constructors
     */
    //SocketSourceConf();

    /*
     * Deconstructor
     */
    //~SocketSourceConf();
    

    /**
     * Set/Get VSP ID
     */
    void setVSPId(string id);

    string getVSPId();

    /**
     * Set/Get Service Port
     */
    void setServicePort(UShort port);

    UShort getServicePort(); 

    /**
     * Set/Get Client IP Address
     */
    void setClientIP(UInt ipaddr);

    UInt getClientIP();

    /**
     * Set/Get Client secret key
     */
    void setClientKey(string key);

    string getClientKey();

private:
    string		_VSPId;
    UShort		_servicePort;
    UInt		_clientIP;
    string		_clientKey;
    
};

#endif
