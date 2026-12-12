/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageSocketSource.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGESOCKETSOURCE_H
#define MESSAGESOCKETSOURCE_H

#include <pthread.h>
#include "Message.h"
#include "MessageSource.h"
#include "SocketSourceConf.h"
#include "SMGUtility.h"
#include "XMLParseHelper.h"

class MessageSocketSource : public MessageSource {
public:
    /*
     * Constructors
     */
    MessageSocketSource();

    /*
     * Deconstructor
     */
    ~MessageSocketSource();
    
    /**
     * Doing initilization work
     */
    int init(string confFile);

    /**
     * Mark message get/send ready
     */
    int begin();
    
    /**
     * Mark message get/send end
     */
    int end();

    /**
     * Get one Message, block until message arrived
     * when no timeout <timeosec> set,
     * otherwise return when timeout reach.
     */
    int getMessage(Message** message, int timeosec = 0);

    /**
     * Send one Message
     */
    int sendMessage(Message* message);

    // Indicate if client connected
    bool isActive();

private:
    string		_confFile;
    bool		_ifInit;
    SocketSourceConf	_conf;

    // constants
    static const int 	_ListenQ;
    static const UInt   _MaxPacketLength = 65536;

    // socket elements
    int			_listenfd;
    int			_connfd;

    // Mutex for concurrent socket read/write
    pthread_mutex_t	_rMutex;
    pthread_mutex_t	_wMutex;

    /**
     * Get Source configuration
     */
    int getConfig();

    /**
     * Parse XML config file
     */
    void parseXML(SocketSourceConf& conf, DOM_Node& startNode);


    /**
     * Initialize socket
     */
    int initSocket();

    /**
     * Accept connection
     */
    int acceptConnection();

    /**
     * Wait in <sec> for socket <fd> read ready
     */
    int readableTimeout(int fd, int sec);

    // Wait for socket readable
    int readableWait(int sec);

    /**
     * Read n bytes from file descriptor
     */
    ssize_t readn(int fd, void *vptr, size_t n);

    /**
     * Write n bytes to fire descriptor
     */
    ssize_t writen(int fd, const void *vptr, size_t n);

    /**
     * Read packet 4 bytes total length
     */
    int readLength(int fd, UInt* length);

    /**
     * Read message packet
     */
    int readPacket(int fd, int length, void *pkt);

    /**
     * Generate MessageHeader object from the packete octets
     */
    MessageHeader* createHeader(const pOctets head);

    /**
     * Generate MessageBody object from the packete octets
     */
    MessageBody* createBody(const pOctets request, int length);

    /**
     * Check content in Message
     */
    int checkMessage(Message* message, string& moreMsg);

    /**
     * Send reply to client when content check failed
     */
    int sendReply(MessageHeader* header, UInt errCode, string moreMsg = "");

    /**
     * Check if string are all digit characters
     */
    bool isDigits(string chars);

    /**
     * Authentication Client 
     */
    int authClient(UInt clientIP);

    // Lock/Unlock read mutex in order to read socket
    int readLock();

    int readUnlock();

    // Lock/Unlock write mutex in order to write socket
    int writeLock();

    int writeUnlock();

};

#endif
