/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageDAO.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEDAO_H
#define MESSAGEDAO_H

#include "SMGDefs.h"

class MessageDAO {
public:
    /*
     * Constructors
     */
    MessageDAO() {};

    /*
     * Deconstructor
     */
    virtual ~MessageDAO() {};
    
    /**
     * Save message raw infomation
     * return two sequences
     */
    virtual int saveMessage(UInt& sequence, UInt& gwSequence,
		UInt msgType, UInt VSPSequence,
		String VSPId, String sourceNo,
		String destNo, String serviceId,
		Octet feeUserType, String feeType,
		String feeCode, String feeUserId,
		Octet dataType, Octet dataEncode,
		Octet regDelivery, String content,
		int bodyLength, String body)
		= 0;
		
    /**
     * Add a new MessageProduct to submit queue table
     */
    virtual int addMessageSubmit(UInt sequence, UInt gwSequence,
		int block_total, int blockNo, int queue, int routeId,
		UInt msgType, UInt VSPSequence, String VSPId,
    		String  sourceNo, String  destNo, String serviceId,
		String feeType, Octet regDelivery, String content,
    		int contentLength, int ifEncoded, int status)
		= 0; 

    /**
     * Fetch a Message Info from queue table
     */
    virtual int fetchMessageSubmit(string timeoutStatuses, int timeoutSeconds,
                string retryStatuses, int overRetry, string uncondStatuses,
                UInt& sequence, int& queue, int& routeid, string& VSPId,
                string& sourceNo, string& destNo, string& serviceId,
		int& status, int& returnCode,
                int& retryTimes, string& feeType,int& keptTime,int& returnType)
		= 0;
	
    /**
     * Update Submit Message Info in queue table
     */
    virtual int updateMessageSubmit(UInt sequence, int queue, int route,
		int status, int errCode, int retryTimes)
		= 0;

    /**
     * Clean up messages
     */
    virtual int cleanQueueSubmit(string statuses, int& recCount) = 0; 

    /**
     * Fetch one message from deliver queue table
     */
    virtual int fetchMessageDeliver(string timeoutStatus, int timeoutSeconds,
                string retryStatus, int overRetry, string& destNo,
                UInt& sequence, string& sourceNo,
                int& RegDelivery, UInt& GWsequence,
                int& MsgLength, string& MsgContent, int& IfEncode,
                int& retryTimes, UInt& vspSequence, int& returnType)
		= 0;

    /**
     * Update Message Info in deliver queue table
     */
    virtual int updateMessageDeliver(UInt sequence, int status, int errCode)
		= 0;

    /**
     * Clean up deliver queue table
     */
    virtual int cleanQueueDeliver(string CleanStatus, string timeoutStatus,
                int timeoutSeconds, string retryStatus, int overRetry,
                int TimeoutState, int RetryState, int& recCount)
		= 0;

    /**
     * Fetch on message from submit session table
     */
    virtual int fetchMessageSession(string timeoutStatus, string retryStatus,
                int timeoutSeconds, int overRetry, string& sourceNo,
                UInt& sequence, UInt& GWsequence,
                int& status, int& returnCode,
		UInt& vspSequence, int& returnType)
		= 0;

    /**
     * Update Message info in session table
     */
    virtual int updateMessageSession(UInt sequence, int status, int errCode)
		= 0;

    /**
     * Clean up submit session table
     */
    virtual int cleanSessionSubmit(string uncondStatus,
		string DeliverStatus, string IfDeliver,
                string timeoutStatus, int timeoutSeconds,
                int timeoutState, int& recCount)
		= 0;

    /**
     * Clean up deliver session table
     */
    virtual int cleanSessionDeliver(int keptTime, int& recCount) = 0;

     
    /**
     * Reset message status from ONProcess to Ready.
     * Process error will produce messages with ONProcess status
     * remain in the queue, so that can not be processed again
     * later.
     */
    virtual int resetMessageSubmit(int fromStatus, int interval,
			int toStatus, int&recCount) = 0;

    virtual int resetMessageDeliver(int fromStatus, int interval,
			int toStatus, int&recCount) = 0;

    virtual int resetMessageResponse(int fromStatus, int interval,
			int toStatus, int&recCount) = 0;
};

#endif
