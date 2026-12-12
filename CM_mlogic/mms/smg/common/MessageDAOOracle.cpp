/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: MessageDAOOracle.cpp,v 1.1.1.1 2003/10/16 08:04:53 chwzh Exp $
 */

#include "db_access.h"
#include "Logger.h"
#include "MessageDAOOracle.h"

extern char*	baseDir;
extern char*	logDir;
extern char*	progName;
extern bool	Debug;

static const char*	_oraconf	= "proc.conf";
static const char*	_oralog		= "oradb.log";

MessageDAOOracle::MessageDAOOracle() {

    // get oracle connection configuration

    if (readConfig() != 0) {
	cerr << "DAO Oracle Configuration error" << endl;
	exit(SMG_EFATAL);
    }


    // Set Oracle error log
    if (Debug) {
        ora_setlog(1, progName, _logFile);
    } else {
        ora_setlog(0, progName, _logFile);
    }


    // Create contexts for threads
    if (create_context(_db_user, _db_pass, _db_string) != 0) {
	cerr << "DAO create context error" << endl;
	exit(SMG_EFATAL);
    } 
}

MessageDAOOracle::~MessageDAOOracle() {
    // Destroy contexts
    destroy_context();

}
    
int MessageDAOOracle::readConfig() {
    FILE*	fp;
    char	file[256];
    char	buffer[256];
    char	instruct[128];
    char	value[128];
    int		lineno = 0;

    snprintf(file, 256, "%s/%s", baseDir, _oraconf);

    if ((fp = fopen(file, "r")) == NULL) {
	Logger::log(L_CON|L_ERR, "cannot open %s", file);
	return -1;
    }

    // Set default Log file
    snprintf(_logFile, 256, "%s/%s", logDir, _oralog);

    while(fgets(buffer, 256, fp) != NULL) {
	lineno++;
        if (buffer[0] == '#' || buffer[0] == '\n') {
            continue;
	}

        instruct[0] = 0;
        if (sscanf(buffer, "%s%s", instruct, value) < 2) {
            Logger::log(L_ERR, "%s[%d]: syntax error", file, lineno);
            continue;
        }
        if (instruct[0] == '#') instruct[0] = 0;

	if (!strcasecmp(instruct, "OraUser")) {
	    strncpy(_db_user, value, 32);
	}

	if (!strcasecmp(instruct, "OraPass")) {
	    strncpy(_db_pass, value, 32);
	}

	if (!strcasecmp(instruct, "OraSID")) {
	    strncpy(_db_string, value, 64);
	}

        //if (!strcasecmp(instruct, "Log")) {
	//   snprintf(_logFile, 256, "%s/%s", logDir, value);
	//   Logger::Debug("Database log: %s", _logFile);
        //}

    }

    fclose(fp);

    return 0;
}

int MessageDAOOracle::saveMessage(UInt& sequence,
			UInt& gwSequence,
			UInt msgType,
			UInt VSPSequence,
			String VSPId,
			String sourceNo,
			String destNo,
			String serviceId,
			Octet feeUserType,
			String feeType,
			String feeCode,
			String feeUserId,
			Octet dataType,
			Octet dataEncode,
			Octet regDelivery,
			String content,
			int bodyLength,
			String body) {

    // Save Message raw infomation to database
    SP_INIT_MSG		message;
    SP_INIT_MSG*	msgptr = &message;
    SP_RESULT*		result = NULL;
    UInt		rt_seqno;
    UInt		rt_gwseqno;
    int			rt;

    memset(msgptr, 0, sizeof(SP_INIT_MSG));

    msgptr->msgtype = msgType;
    msgptr->vspseqno = VSPSequence;
    strncpy(msgptr->vspid, VSPId.c_str(), VALUELEN);
    strncpy(msgptr->srcno, sourceNo.c_str(), VALUELEN);
    strncpy(msgptr->destno, destNo.c_str(), VALUELEN);
    strncpy(msgptr->service_id, serviceId.c_str(), VALUELEN);
    msgptr->fee_user_type = (int)feeUserType;
    strncpy(msgptr->fee_type, feeType.c_str(), VALUELEN);
    strncpy(msgptr->fee_code, feeCode.c_str(), VALUELEN);
    strncpy(msgptr->fee_user_id, feeUserId.c_str(), VALUELEN);
    msgptr->data_type = (int)dataType;
    msgptr->data_encode = (int)dataEncode;
    msgptr->reg_delivery = (int)regDelivery;
    strncpy(msgptr->msg_content, content.c_str(), MAXLEN);
    msgptr->body_length = bodyLength;
    strncpy(msgptr->msg_body, body.c_str(), MAXLEN);

    result = save_sp_init_msg(msgptr, &rt_seqno, &rt_gwseqno);

    sequence = rt_seqno;
    gwSequence = rt_gwseqno;

    switch (result->code) {
	case ORA_OK:
	    // Logger::Debug("saveMessage OK");
    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
	    Logger::log(L_ERR, "saveMessage fatal error: %d, %s",
                        result->code, result->text);

	    exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "saveMessage common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	case ORA_ENOTFD:
	    Logger::log(L_WARN, "saveMessage notfound: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDBNFD;
	    break;
	default:
	    Logger::log(L_ERR, "saveMessage other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }

    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;

    return rt;
}
		
int MessageDAOOracle::addMessageSubmit(UInt sequence,
			UInt gwSequence,
			int blockTotal,
    			int blockNo,
			int queue,
			int routeId,
			UInt msgType,
    			UInt VSPSequence,
			String VSPId,
    			String  sourceNo,
			String  destNo,
			String serviceId,
			String feeType,
    			Octet regDelivery,
			String content,
    			int contentLength,
			int ifEncoded,
			int status) {

    SP_RESULT*		result = NULL;
    SP_SUBMIT_MSG	message;
    SP_SUBMIT_MSG*	msgptr = &message;
    int			rt = 0;

    memset(msgptr, 0, sizeof(SP_SUBMIT_MSG));

    msgptr->seqno = sequence;
    msgptr->gwseqno = gwSequence;
    msgptr->block_total = blockTotal;
    msgptr->blockno = blockNo;
    msgptr->queue = queue;
    msgptr->routeid = routeId;

    msgptr->msgtype = msgType;
    msgptr->vspseqno = VSPSequence;
    strncpy(msgptr->vspid, VSPId.c_str(), VALUELEN);
    strncpy(msgptr->srcno, sourceNo.c_str(), VALUELEN);
    strncpy(msgptr->destno, destNo.c_str(), VALUELEN);
    strncpy(msgptr->service_id, serviceId.c_str(), VALUELEN);
    strncpy(msgptr->fee_type, feeType.c_str(), VALUELEN);
    msgptr->reg_delivery = (int)regDelivery;
    msgptr->content_length = contentLength;
    strncpy(msgptr->content, content.c_str(), MAXLEN);

    msgptr->ifencoded = ifEncoded;
    msgptr->status = status;

    result = msg_submit(&message);

    // Add Message to queue table
    switch (result->code) {
	case ORA_OK:
	    // Logger::Debug("addMessageSubmit OK");
    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
 	    Logger::log(L_ERR, "addMessageSubmit fatal error: %d, %s",
                 result->code, result->text);

            exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "addMessageSubmit common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	case ORA_ENOTFD:
	    Logger::log(L_WARN, "addMessageSubmit notfound: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDBNFD;
	    break;
	default:
	    Logger::log(L_ERR, "addMessageSubmit other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }

    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;

    return rt;
}

int MessageDAOOracle::fetchMessageSubmit(string timeoutStatus,
			int timeoutSeconds,
			string retryStatus,
			int overRetry,
			string uncondStatus,
			UInt& sequence,
			int& queue,
			int& routeid,
			string& VSPId,
	 		string& sourceNo,
			string& destNo,
			string& serviceId,
			int& status,
			int& returnCode,
			int& retryTimes,
			string& feeType,
			int& keptTime,
			int& returnType) {

    // Fetch message info from queue table,
    // in order to change ruote or set timeout.

    SP_RESULT*		result = NULL;
    SP_READ_SUBMIT_MSG	message;
    SP_READ_SUBMIT_MSG*	msgptr = &message;
    SP_READ_SUBMIT_OUT  rt_message;
    SP_READ_SUBMIT_OUT* rt_msgptr = &rt_message;
    int			rt = 0;

    memset(msgptr, 0, sizeof(SP_READ_SUBMIT_MSG));
    memset(rt_msgptr, 0, sizeof(SP_READ_SUBMIT_OUT));

    strcpy(msgptr->timeoutstatus, timeoutStatus.c_str());
    msgptr->timeinterval = timeoutSeconds;
    strcpy(msgptr->retrystatus, retryStatus.c_str());
    msgptr->retrytimes = overRetry;
    strcpy(msgptr->failstatus, uncondStatus.c_str());
     
    result = read_submit_msg(&message, &rt_message);

    switch (result->code) {
	case ORA_OK:
	    // Logger::Debug("fetchMessageSubmit OK");

            sequence   = rt_msgptr->msg_o_sn;
            queue      = rt_msgptr->queue_id;
            routeid    = rt_msgptr->route_id;
            VSPId      = rt_msgptr->vsp_id;
            sourceNo   = rt_msgptr->src_no;
            destNo     = rt_msgptr->dst_no;
            serviceId  = rt_msgptr->service_id;
            status     = rt_msgptr->status;
            returnCode = rt_msgptr->return_code;
            retryTimes = rt_msgptr->retry_times;
            feeType    = rt_msgptr->fee_type;
            keptTime   = rt_msgptr->time_interval;
            returnType = rt_msgptr->rtn_type;

    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
 	    Logger::log(L_ERR, "fetchMessageSubmit fatal error: %d, %s",
                 result->code, result->text);

            exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "fetchMessageSubmit common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	case ORA_ENOTFD:
	    // Logger::Debug("fetchMessageSubmit notfound: %d, %s",
	    //		result->code, result->text);
    	    rt = SMG_EDBNFD;
	    break;
	default:
	    Logger::log(L_ERR, "fetchMessageSubmit other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }

    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;

    return rt;
}
	
int MessageDAOOracle::updateMessageSubmit(UInt sequence,
			int queue,
			int route,
			int status,
			int errCode,
			int retryTimes) {

    // Update message info in queue table
    // in order to change route or set status timeout.

    SP_RESULT*		result = NULL;
    SP_SET_SUBMIT_MSG	message;
    SP_SET_SUBMIT_MSG*	msgptr = &message;
    int			rt = 0;

    memset(msgptr, 0, sizeof(SP_SET_SUBMIT_MSG));
    
    msgptr->msg_o_sn = sequence;
    msgptr->queue_id = queue;
    msgptr->route_id = route;
    msgptr->status   = status;
    msgptr->return_code = errCode;
    msgptr->retry_times = retryTimes;

    // Update Message in queue table

    result = set_submit_msg(&message);

    switch (result->code) {
	case ORA_OK:
	    // Logger::Debug("updateMessageSubmit OK");
    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
 	    Logger::log(L_ERR, "updateMessageSubmit fatal error: %d, %s",
                 result->code, result->text);

            exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "updateMessageSubmit common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	case ORA_ENOTFD:
	    Logger::log(L_WARN, "updateMessageSubmit notfound: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDBNFD;
	    break;
	default:
	    Logger::log(L_ERR, "updateMessageSubmit other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }

    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;

    return rt;
}

int MessageDAOOracle::cleanQueueSubmit(string statuses,
                                       int& recCount) {
    // move messages from queue table to session table
    // according to the statuses list.

    SP_RESULT*		result = NULL;
    SP_SUBMIT_TO_SESSION  message;
    SP_SUBMIT_TO_SESSION* msgptr = &message;
    int 		rec_Count;
    int			rt = 0;

    memset(msgptr, 0, sizeof(SP_SUBMIT_TO_SESSION));

    strcpy(msgptr->movecondition, statuses.c_str());
 
    result = move_submit_to_session(&message, &rec_Count);

    switch (result->code) {
	case ORA_OK:
	    // Logger::Debug("cleanQueueSubmit OK");

            recCount = rec_Count;

    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
 	    Logger::log(L_ERR, "cleanQueueSubmit fatal error: %d, %s",
                 result->code, result->text);

            exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "cleanQueueSubmit common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	default:
	    Logger::log(L_ERR, "cleanQueueSubmit other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }

    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;

    return rt;
}

int  MessageDAOOracle::fetchMessageDeliver(string timeoutStatus,
		int timeoutSeconds,
                string retryStatus, int overRetry, string& destNo,
                UInt& sequence, string& sourceNo,
                int& RegDelivery, UInt& GWsequence,
                int& MsgLength, string& MsgContent, int& IfEncode,
                int& retryTimes, UInt& vspSequence, int& returnType) {

    SP_RESULT*		result = NULL;
    SP_READ_DELIVER_MSG	 message;
    SP_READ_DELIVER_MSG* msgptr = &message;
    SP_READ_DELIVER_OUT	 rt_message;
    SP_READ_DELIVER_OUT* rt_msgptr = &rt_message;
    int			rt = 0;

    memset(msgptr, 0, sizeof(SP_READ_DELIVER_MSG));
    memset(rt_msgptr, 0, sizeof(SP_READ_DELIVER_OUT));

    strncpy(msgptr->timeoutstatus, timeoutStatus.c_str(), VALUELEN);
    msgptr->timeinterval = timeoutSeconds;
    strncpy(msgptr->retrystatus, retryStatus.c_str(), VALUELEN);
    msgptr->retrytimes = overRetry;

    strncpy(msgptr->dstno, destNo.c_str(), LONGLEN);
     
    result = read_deliver_msg(&message, &rt_message);

    switch (result->code) {
	case ORA_OK:
	    //Logger::Debug("fetchMessageDeliver OK");

	    // Check sequence
	    if (rt_msgptr->log_i_sn <= 0) {
		Logger::log(L_WARN, "Unusual sequence: %d, %s",
			rt_msgptr->log_i_sn, result->text);

		rt = SMG_EDBNFD;
		break;
	    }

            destNo    = rt_msgptr->dstno;
            sequence    = rt_msgptr->log_i_sn;
            sourceNo    = rt_msgptr->src_no;
            RegDelivery = rt_msgptr->regdelivery;
            GWsequence  = rt_msgptr->gw_o_sn;
            MsgLength   = rt_msgptr->msglength;
            MsgContent  = rt_msgptr->msgcontent;
            IfEncode    = rt_msgptr->ifencode;
            retryTimes  = rt_msgptr->retry_times;
	    vspSequence = rt_msgptr->vsp_sn;
            returnType  = rt_msgptr->rtn_type;

    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
 	    Logger::log(L_ERR, "fetchMessageDeliver fatal error: %d, %s",
                 result->code, result->text);

            exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "fetchMessageDeliver common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	case ORA_ENOTFD:
	    // Logger::Debug("fetchMessageDeliver notfound: %d, %s",
	    // 			result->code, result->text);
    	    rt = SMG_EDBNFD;
	    break;
	default:
	    Logger::log(L_ERR, "fetchMessageDeliver other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }

    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;

    return rt;
}

int MessageDAOOracle::updateMessageDeliver(UInt sequence,
				 int status, int errCode) {

    SP_RESULT*		result = NULL;
    SP_SET_DELIVER_MSG	message;
    SP_SET_DELIVER_MSG*	msgptr = &message;
    int			rt = 0;

    memset(msgptr, 0, sizeof(SP_SET_DELIVER_MSG));
    
    msgptr->log_i_sn    = sequence;
    msgptr->status      = status;
    msgptr->return_code = errCode;

    result = set_deliver_msg(&message);

    switch (result->code) {
	case ORA_OK:
	    // Logger::Debug("updateMessageDeliver OK");
    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
 	    Logger::log(L_ERR, "updateMessageDeliver fatal error: %d, %s",
                 result->code, result->text);

            exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "updateMessageDeliver common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	case ORA_ENOTFD:
	    Logger::log(L_WARN, "updateMessageDeliver notfound: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDBNFD;
	    break;
	default:
	    Logger::log(L_ERR, "updateMessageDeliver other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }
    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;
    return rt;
}

int MessageDAOOracle::cleanQueueDeliver(string CleanStatus,
			string timeoutStatus,
			int timeoutSeconds,
			string retryStatus,
			int overRetry,
                	int TimeoutState,
			int RetryState,
			int& recCount) {

    SP_RESULT*	result = NULL;
    SP_DELIVER_TO_SESSION  message;
    SP_DELIVER_TO_SESSION* msgptr = &message;
    int rec_Count;
    int rt = 0;

    memset(msgptr, 0, sizeof(SP_DELIVER_TO_SESSION));

    strcpy(msgptr->remove_list, CleanStatus.c_str());
    strcpy(msgptr->timeout_list, timeoutStatus.c_str());
    msgptr->time_interval = timeoutSeconds;
    strcpy(msgptr->retry_list, retryStatus.c_str());
    msgptr->retry_times = overRetry;
    msgptr->timeout_status = TimeoutState;
    msgptr->retry_status = RetryState;
 
    result = move_deliver_to_session(&message, &rec_Count);

    switch (result->code) {
	case ORA_OK:
	    // Logger::Debug("cleanQueueDeliver OK");

            recCount = rec_Count;

    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
 	    Logger::log(L_ERR, "cleanQueueDeliver fatal error: %d, %s",
                 result->code, result->text);

            exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "cleanQueueDeliver common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	default:
	    Logger::log(L_ERR, "cleanQueueDeliver other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }

    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;

    return rt;
}

int MessageDAOOracle::fetchMessageSession(string timeoutStatus,
		string retryStatus,
                int timeoutSeconds, int overRetry, string& sourceNo,
                UInt& sequence, UInt& GWsequence,
                int& status, int& returnCode,
		UInt& vspSequence, int& returnType) {

    SP_RESULT*			result = NULL;
    SP_READ_VSP_SESSION_MSG	message;
    SP_READ_VSP_SESSION_MSG*	msgptr = &message;
    SP_READ_VSP_SESSION_OUT	rt_message;
    SP_READ_VSP_SESSION_OUT*	rt_msgptr = &rt_message;
    int				rt = 0;

    memset(msgptr, 0, sizeof(SP_READ_VSP_SESSION_MSG));
    memset(rt_msgptr, 0, sizeof(SP_READ_VSP_SESSION_OUT));

    strcpy(msgptr->timeoutstatus, timeoutStatus.c_str());
    strcpy(msgptr->retrystatus, retryStatus.c_str());
    msgptr->timeinterval = timeoutSeconds;
    msgptr->retrytimes = overRetry;
    strncpy(msgptr->sourceNo, sourceNo.c_str(), LONGLEN);
     
    result = read_vsp_session_msg(&message, &rt_message);

    switch (result->code) {
	case ORA_OK:
	    // Logger::Debug("fetchMessageSession OK");

            // Check sequence
            if (rt_msgptr->msg_o_sn <= 0) {
                Logger::log(L_WARN, "Response: unusual sequence: %d, %s",
                        rt_msgptr->msg_o_sn, result->text);

                rt = SMG_EDBNFD;
                break;
            }

            sourceNo    = rt_msgptr->sourceNo;
            sequence    = rt_msgptr->msg_o_sn;
            GWsequence  = rt_msgptr->gw_o_sn;
            status      = rt_msgptr->status;
            returnCode  = rt_msgptr->return_code;
	    vspSequence = rt_msgptr->vsp_sn;
            returnType  = rt_msgptr->rtn_type;

    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
 	    Logger::log(L_ERR, "fetchMessageSession fatal error: %d, %s",
                 result->code, result->text);

            exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "fetchMessageSession common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	case ORA_ENOTFD:
	    // Logger::Debug("fetchMessageSession notfound: %d, %s",
	    //		result->code, result->text);
    	    rt = SMG_EDBNFD;
	    break;
	default:
	    Logger::log(L_ERR, "fetchMessageSession other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }

    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;

    return rt;
}

int MessageDAOOracle::updateMessageSession(UInt sequence,
		int status, int errCode) {

    SP_RESULT*			result = NULL;
    SP_SET_VSP_SESSION_MSG	message;
    SP_SET_VSP_SESSION_MSG*	msgptr = &message;
    int				rt = 0;

    memset(msgptr, 0, sizeof(SP_SET_VSP_SESSION_MSG));
    
    msgptr->msg_o_sn    = sequence;
    msgptr->status      = status;
    msgptr->return_code = errCode;

    result = set_vsp_session_msg(&message);

    switch (result->code) {
	case ORA_OK:
	    // Logger::Debug("updateMessageSession OK");
    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
 	    Logger::log(L_ERR, "updateMessageSession fatal error: %d, %s",
                 result->code, result->text);

            exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "updateMessageSession common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	case ORA_ENOTFD:
	    Logger::log(L_WARN, "updateMessageSession notfound: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDBNFD;
	    break;
	default:
	    Logger::log(L_ERR, "updateMessageSession other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }
    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;
    return rt;
}

int MessageDAOOracle::cleanSessionSubmit(
			string uncondStatus,
			string DeliverStatus,
			string IfDeliver,
			string timeoutStatus,
			int timeoutSeconds,
			int timeoutState,
                	int& recCount) {

    SP_RESULT*	result = NULL;
    SP_VSP_SESSION_BAK	message;
    SP_VSP_SESSION_BAK* msgptr = &message;
    int			rt = 0;

    int rec_Count;

    memset(msgptr, 0, sizeof(SP_VSP_SESSION_BAK));

    strcpy(msgptr->uncond_list, uncondStatus.c_str());
    strcpy(msgptr->deliver_list, DeliverStatus.c_str());
    strcpy(msgptr->if_deliver, IfDeliver.c_str());
    strcpy(msgptr->timeout_list, timeoutStatus.c_str());
    msgptr->time_interval = timeoutSeconds;
    msgptr->timeout_status = timeoutState;
 
    result = move_vsp_session_to_bak(&message, &rec_Count);

    switch (result->code) {
	case ORA_OK:
	    // Logger::Debug("cleanSessionSubmit OK");

            recCount = rec_Count;

    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
 	    Logger::log(L_ERR, "cleanSessionSubmit fatal error: %d, %s",
                 result->code, result->text);

            exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "cleanSessionSubmit common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	default:
	    Logger::log(L_ERR, "cleanSessionSubmit other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }

    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;

    return rt;
}

int MessageDAOOracle::cleanSessionDeliver(int keptTime,
			int& recCount) {

    SP_RESULT*	result = NULL;
    SP_SMC_SESSION_BAK	message;
    SP_SMC_SESSION_BAK* msgptr = &message;
    int rt = 0;

    int rec_Count;

    memset(msgptr, 0, sizeof(SP_SMC_SESSION_BAK));

    msgptr->hold_time = keptTime;
 
    result = move_smc_session_to_bak(&message, &rec_Count);

    switch (result->code) {
	case ORA_OK:
	    // Logger::Debug("cleanSessionDeliver OK");

            recCount = rec_Count;

    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
 	    Logger::log(L_ERR, "cleanSessionDeliver fatal error: %d, %s",
                 result->code, result->text);

            exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "cleanSessionDeliver common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	default:
	    Logger::log(L_ERR, "cleanSessionDeliver other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }

    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;

    return rt;
}

//
// Added by Linux, 2002/9/6
//
int MessageDAOOracle::resetMessageSubmit(
			int fromStatus,
			int interval,
			int toStatus,
                	int& recCount) {

    SP_RESULT*	result = NULL;
    SP_RESET_MSG	message;
    SP_RESET_MSG* 	msgptr = &message;
    int			rt = 0;

    int rec_Count = 0;

    memset(msgptr, 0, sizeof(SP_RESET_MSG));

    msgptr->from_status = fromStatus;
    msgptr->time_interval = interval;
    msgptr->to_status = toStatus;
 
    result = reset_msg_submit(&message, &rec_Count);

    switch (result->code) {
	case ORA_OK:
	    // Logger::Debug("resetMessageSubmit OK");

            recCount = rec_Count;

    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
 	    Logger::log(L_ERR, "resetMessageSubmit fatal error: %d, %s",
                 result->code, result->text);

            exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "resetMessageSubmit common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	default:
	    Logger::log(L_ERR, "resetMessageSubmit other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }

    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;

    return rt;
}

int MessageDAOOracle::resetMessageDeliver(
			int fromStatus,
			int interval,
			int toStatus,
                	int& recCount) {

    SP_RESULT*	result = NULL;
    SP_RESET_MSG	message;
    SP_RESET_MSG* 	msgptr = &message;
    int			rt = 0;

    int rec_Count = 0;

    memset(msgptr, 0, sizeof(SP_RESET_MSG));

    msgptr->from_status = fromStatus;
    msgptr->time_interval = interval;
    msgptr->to_status = toStatus;
 
    result = reset_msg_deliver(&message, &rec_Count);

    switch (result->code) {
	case ORA_OK:
	    // Logger::Debug("resetMessageDeliver OK");

            recCount = rec_Count;

    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
 	    Logger::log(L_ERR, "resetMessageDeliver fatal error: %d, %s",
                 result->code, result->text);

            exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "resetMessageDeliver common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	default:
	    Logger::log(L_ERR, "resetMessageDeliver other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }

    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;

    return rt;
}

int MessageDAOOracle::resetMessageResponse(
			int fromStatus,
			int interval,
			int toStatus,
                	int& recCount) {

    SP_RESULT*	result = NULL;
    SP_RESET_MSG	message;
    SP_RESET_MSG* 	msgptr = &message;
    int			rt = 0;

    int rec_Count = 0;

    memset(msgptr, 0, sizeof(SP_RESET_MSG));

    msgptr->from_status = fromStatus;
    msgptr->time_interval = interval;
    msgptr->to_status = toStatus;
 
    result = reset_msg_response(&message, &rec_Count);

    switch (result->code) {
	case ORA_OK:
	    // Logger::Debug("resetMessageResponse OK");

            recCount = rec_Count;

    	    rt = SMG_OK;
	    break;
	case ORA_EFATAL:
 	    Logger::log(L_ERR, "resetMessageResponse fatal error: %d, %s",
                 result->code, result->text);

            exit(SMG_EDB);
	case ORA_ECOM:
	    Logger::log(L_ERR, "resetMessageResponse common error: %d, %s",
			result->code, result->text);
    	    rt = SMG_EDB;
	    break;
	default:
	    Logger::log(L_ERR, "resetMessageResponse other error: %d, %s",
			result->code, result->text);
    	    rt = SMG_ECOM;

	    break;
    }

    // result space was malloced in db access object
    // free now
    free(result);
    result = NULL;

    return rt;
}

int MessageDAOOracle::openConnection() {
    // make oralce connection

    // Note!
    // Unfunctional ora_connect() 
    // in case of multithreaded.
    ora_connect(_db_user, _db_pass, _db_string);

    _connected = true;

    Logger::Debug("Database connected");

    // return 0 on success
    return 0;
}


void MessageDAOOracle::closeConnection() {
    // disconnect oracle
    
    if (_connected) {

	// Note!
	// Unfunctional ora_disconnect()
    	// in case of multuthreaded.
	ora_disconnect();
	_connected = false;

        Logger::Debug("Database disconnected");
    }
}
