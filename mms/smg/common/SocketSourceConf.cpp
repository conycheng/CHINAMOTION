/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: SocketSourceConf.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "SocketSourceConf.h"

void SocketSourceConf::setVSPId(string id) {
    _VSPId = id;
}

string SocketSourceConf::getVSPId() {
    return _VSPId;
}

void SocketSourceConf::setServicePort(UShort port) {
    _servicePort = port;
}

UShort SocketSourceConf::getServicePort() {
    return _servicePort;
}

void SocketSourceConf::setClientIP(UInt ipaddr) {
    _clientIP = ipaddr;
}

UInt SocketSourceConf::getClientIP() {
    return _clientIP;
}

void SocketSourceConf::setClientKey(string key) {
    _clientKey = key;
}

string SocketSourceConf::getClientKey() {
    return _clientKey;
}

