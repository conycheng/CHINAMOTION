/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageDAOOracle.h,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#ifndef MESSAGEDAOORACLE_H
#define MESSAGEDAOORACLE_H

#include <stdio.h>
#include "MessageDAO.h"
#include "db_access.h"

class MessageDAOOracle : public MessageDAO {
public:
    /*
     * Constructors
     */
    MessageDAOOracle();

    /*
     * Deconstructor
     */
    ~MessageDAOOracle();
    
    /**
     * Save message raw infomation
     * return two sequences
     */
    int saveMessage(UInt& sequence, UInt& gwSequence,
		UInt msgType, UInt VSPSequence,
		String VSPId, String sourceNo,
		String destNo, String serviceId,
		Octet feeUserType, String feeType,
		String feeCode, String feeUserId,
		Octet dataType, Octet dataEncode,
		Octet regDelivery, String content,
		int bodyLength, String body);
		
    /**
     * Add a new MessageProduct to submit queue table
     */
    int addMessageSubmit(UInt sequence, UInt gwSequence,
    		int block_total, int blockNo, int queue, int routeId,
		UInt msgType, UInt VSPSequence, String VSPId,
    		String  sourceNo, String  destNo, String serviceId,
		String feeType, Octet regDelivery, String content,
    		int contentLength, int ifEncoded, int status); 

    /**
     * Fetch a Message Info from submit queue table
     * For Lauhwa: calls get_one_vsp_submit()
     */
    int fetchMessageSubmit(string timeoutStatuses, int timeoutSeconds,
		string retryStatuses, int overRetry, string uncondStatuses,
		UInt& sequence, int& queue, int& routeid, string& VSPId,
	 	string& sourceNo, string& destNo, string& serviceId,
		int& status, int& returnCode,
		int& retryTimes, string& feeType,int& keptTime,int& returnType);
	
    /**
     * Update Message Info in queue table
     * For Lauhwa: calls set_msg_submit_state()
     */
    int updateMessageSubmit(UInt sequence, int queue, int route,
		int status, int errCode, int retryTimes);

    /**
     * Clean up messages
     * statuses format: each status is separated with comma, such as:
     * "0,1,11"
     * For Lauhwa: calls move_to_vsp_session()
     */
    int cleanQueueSubmit(string statuses, int& recCount); 

    /**
     * Fetch one message from deliver queue table
     * For Lauhwa: calls get_one_vsp_deliver()
     */
    int fetchMessageDeliver(string timeoutStatus, int timeoutSeconds,
		string retryStatus, int overRetry, string& destNo,
		UInt& sequence, string& sourceNo,
		int& RegDelivery, UInt& GWsequence,
		int& MsgLength, string& MsgContent, int& IfEncode,
		int& retryTimes, UInt& vspSequence, int& returnType);

    /**
     * Update Message Info in deliver queue table
     * For Lauhwa: calls set_msg_deliver_state()
     */
    int updateMessageDeliver(UInt sequence, int status, int errCode);

    /**
     * Clean up deliver queue table
     * For Lauhwa: calls move_deliver_to_smc_session()
     */
    int cleanQueueDeliver(string CleanStatus, string timeoutStatus,
		int timeoutSeconds, string retryStatus, int overRetry,
		int TimeoutState, int RetryState, int& recCount);

    /**
     * Fetch on message from submit session table
     * For Lauhwa: calls get_one_vsp_session()
     */
    int fetchMessageSession(string timeoutStatus, string retryStatus,
		int timeoutSeconds, int overRetry, string& sourceNo,
		UInt& sequence, UInt& GWsequence,
		int& status, int& returnCode,
		UInt& vspSequence, int& returnType);

    /**
     * Update Message info in session table
     * For Lauhwa: calls set_vsp_msg_session_state()
     */
    int updateMessageSession(UInt sequence, int status, int errCode);

    /**
     * Clean up submit session table
     * For Lauhwa: calls move_vsp_session_to_bak()
     */
    int cleanSessionSubmit(string uncondStatus,
		string DeliverStatus, string IfDeliver,
		string timeoutStatus, int timeoutSeconds,
		int timeoutState, int& recCount);

    /**
     * Clean up deliver session table
     * For Lauhwa: calls  move_smc_session_to_bak()
     */
    int cleanSessionDeliver(int keptTime, int& recCount);

    /**
     * Added by Linux, 2002/9/6
     * Functions to reset message status from
     * ONProcess to Ready.
     */
    int resetMessageSubmit(int fromStatus, int interval,
			int toStatus, int&recCount);

    int resetMessageDeliver(int fromStatus, int interval,
                        int toStatus, int&recCount);

    int resetMessageResponse(int fromStatus, int interval,
                        int toStatus, int&recCount);

private:
    bool	_connected;
    char	_db_user[32];
    char	_db_pass[32];
    char	_db_string[64];
    char	_logFile[256];

    /**
     * Read DAO Connection Configuration
     */
    int readConfig();

    /**
     * Open Oracle connection
     */
    int openConnection();

    /**
     * Close Oracle connection
     */
    void closeConnection();

};

#endif
