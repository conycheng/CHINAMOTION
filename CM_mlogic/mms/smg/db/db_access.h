/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: db_access.h,v 1.1.1.1 2003/10/16 08:04:52 chwzh Exp $
 */

#ifndef DB_ACCESS_H
#define DB_ACCESS_H

#ifdef  __cplusplus
extern "C" {
#endif

#define MAXLEN		65535
#define VALUELEN	256
#define LONGLEN		1200

/* Stored Procedure return codes */
#define	ORA_OK			0
#define ORA_ECOM		1
#define ORA_ENOTFD		9
#define ORA_EFATAL		10

typedef unsigned int	UInt;

typedef struct sp_init_msg {
    int		msgtype;
    UInt	vspseqno;
    char	vspid[VALUELEN+1];
    char	srcno[VALUELEN+1];
    char	destno[VALUELEN+1];
    char	service_id[VALUELEN+1];
    int		fee_user_type;
    char	fee_type[8];
    char	fee_code[VALUELEN+1];
    char	fee_user_id[VALUELEN+1];	
    int		data_type;
    int		data_encode;
    int		reg_delivery;
    char	msg_content[MAXLEN+1];
    int		body_length;
    char	msg_body[MAXLEN+1];
} SP_INIT_MSG;

typedef struct sp_submit_msg {
    UInt	seqno;
    UInt	gwseqno;
    int		block_total;
    int		blockno;
    int		queue;
    int		routeid;
    int		msgtype;
    UInt	vspseqno;
    char	vspid[VALUELEN+1];
    char	srcno[VALUELEN+1];
    char	destno[VALUELEN+1];
    char	service_id[VALUELEN+1];
    char	fee_type[8];
    int		reg_delivery;
    int		content_length;
    char	content[MAXLEN+1];
    int		ifencoded;
    int		status;
} SP_SUBMIT_MSG;

typedef struct sp_submit_to_session {
    char        movecondition[VALUELEN+1];
} SP_SUBMIT_TO_SESSION;

typedef struct sp_read_submit_msg {
    char	timeoutstatus[VALUELEN+1];
    int 	timeinterval;
    char	retrystatus[VALUELEN+1];
    int		retrytimes;
    char	failstatus[VALUELEN+1];
} SP_READ_SUBMIT_MSG;

typedef struct sp_read_submit_out {
    long	msg_o_sn;
    int		queue_id;
    int		route_id;
    char	vsp_id[VALUELEN+1];
    char	src_no[VALUELEN+1];
    char	dst_no[VALUELEN+1];
    char	service_id[VALUELEN+1];
    int		status;
    int		return_code;
    int		retry_times;
    char	fee_type[VALUELEN+1];
    int		time_interval;
    int		rtn_type;
} SP_READ_SUBMIT_OUT;

typedef struct sp_set_submit_msg {
    long	msg_o_sn;
    int		queue_id;
    int		route_id;
    int		status;
    int		return_code;
    int		retry_times;
} SP_SET_SUBMIT_MSG;

typedef struct sp_read_deliver_msg {
    char	timeoutstatus[VALUELEN+1];
    int		timeinterval;
    char	retrystatus[VALUELEN+1];
    int		retrytimes;
    char	dstno[LONGLEN+1];
} SP_READ_DELIVER_MSG;

typedef struct sp_read_deliver_out {
    char	dstno[VALUELEN+1];
    UInt	log_i_sn;
    char	src_no[VALUELEN+1];
    int		regdelivery;
    UInt	gw_o_sn;
    int		msglength;
    char        msgcontent[MAXLEN+1];
    int		ifencode;
    int		retry_times;
    UInt	vsp_sn;		/* Add on 2003/05/21 */
    int         rtn_type;
} SP_READ_DELIVER_OUT;

typedef struct sp_set_deliver_msg {
    UInt	log_i_sn;
    int		status;
    int		return_code;
} SP_SET_DELIVER_MSG;

typedef struct sp_read_vsp_session_msg {
    char	timeoutstatus[VALUELEN+1];
    char	retrystatus[VALUELEN+1];
    int		timeinterval;
    int		retrytimes;
    char	sourceNo[LONGLEN+1];
} SP_READ_VSP_SESSION_MSG;

typedef struct sp_read_vsp_session_out {
    char	sourceNo[VALUELEN+1];
/*    long	msg_o_sn;
    int		gw_o_sn;
*/
    UInt	msg_o_sn;
    UInt	gw_o_sn;
    int		status;
    int		return_code;
    UInt		vsp_sn;		/* Add on 2003/05/21 */
    int         rtn_type;
} SP_READ_VSP_SESSION_OUT;

typedef struct sp_set_vsp_session_msg {
    UInt	msg_o_sn;
    int		status;
    int		return_code;
} SP_SET_VSP_SESSION_MSG;

typedef struct sp_deliver_to_session {
    char	remove_list[VALUELEN+1];
    char	timeout_list[VALUELEN+1];
    int		time_interval;
    char	retry_list[VALUELEN+1];
    int		retry_times;
    int		timeout_status;
    int		retry_status; 
} SP_DELIVER_TO_SESSION;

typedef struct sp_vsp_session_bak {
    char	uncond_list[VALUELEN+1];
    char	deliver_list[VALUELEN+1];
    char	if_deliver[VALUELEN+1];
    char	timeout_list[VALUELEN+1];
    int		time_interval;
    int         timeout_status;
} SP_VSP_SESSION_BAK;

typedef struct sp_smc_session_bak {
    int		hold_time;
} SP_SMC_SESSION_BAK;

typedef struct sp_reset_msg {
    int		from_status;
    int		time_interval;
    int		to_status;
} SP_RESET_MSG;

typedef struct sp_result {
    int		code;
    char	text[128];
} SP_RESULT;


/* Function Prototypes */

int		ora_connect(char* ,char* , char*);
void		ora_disconnect();
SP_RESULT*	save_sp_init_msg(SP_INIT_MSG*, UInt*, UInt*);
SP_RESULT*	msg_submit(SP_SUBMIT_MSG*);
SP_RESULT*	move_submit_to_session(SP_SUBMIT_TO_SESSION*, int*);
SP_RESULT*      read_submit_msg(SP_READ_SUBMIT_MSG*, SP_READ_SUBMIT_OUT*);
SP_RESULT*	set_submit_msg(SP_SET_SUBMIT_MSG*);
SP_RESULT*	read_deliver_msg(SP_READ_DELIVER_MSG*, SP_READ_DELIVER_OUT*);
SP_RESULT*      set_deliver_msg(SP_SET_DELIVER_MSG*);
SP_RESULT*	read_vsp_session_msg(SP_READ_VSP_SESSION_MSG*, SP_READ_VSP_SESSION_OUT*);
SP_RESULT*	set_vsp_session_msg(SP_SET_VSP_SESSION_MSG*);
SP_RESULT*	move_deliver_to_session(SP_DELIVER_TO_SESSION*, int*);
SP_RESULT*	move_vsp_session_to_bak(SP_VSP_SESSION_BAK*, int*);
SP_RESULT*	move_smc_session_to_bak(SP_SMC_SESSION_BAK*, int*);
SP_RESULT*	reset_msg_submit(SP_RESET_MSG* cond, int* reccount);
SP_RESULT*	reset_msg_deliver(SP_RESET_MSG* cond, int* reccount);
SP_RESULT*	reset_msg_response(SP_RESET_MSG* cond, int* reccount);

/* Create contexts for later db operation */
int             create_context(char*, char*, char*);
void            destroy_context(void);

/* Set database error log file and debug option */
void		ora_setlog(int debug, char* pname, char* file);

#ifdef  __cplusplus
}
#endif

#endif
