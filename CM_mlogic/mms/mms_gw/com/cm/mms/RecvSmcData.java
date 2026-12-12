/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
package com.cm.mms;

import java.util.*;
import java.io.*;

public class RecvSmcData
{
	public int res;
	public int len;//, 
	public int seq_no;
	public int sp_gwid;//, 
	public int sp_seq_no1;//, 
	public int sp_block_no;//, 
	public int sp_status;//, 
	public int sp_code;//, 
	public int sp_return;

	public String st;//[3];//, 
	public String src;//[25];//, 
	public String dest;//[25];//, 
	public String o_msg;//[512];
	public String sp_rcode;//[10];//, 
	public String sp_smcmsg_id;//[25];//, 
	public String seqno;//[25];
	public String stat;//[5];//, 
	public String status;//[15], 
	public String buf;//[512];

 	public int sp_bodylen;//, 
	public int sp_conlen;//, 
	public int sp_msglen;
    public int sp_delivrecp;//, 
	public int sp_msg_type;//, 
	public int sp_ifencode;

	public String sp_seq_no;//[25];//, 
	public String sp_submit_time;//[18], 
	public String sp_do_time;//[18];
	public String sp_bodymsg;//[512], 
	public String sp_content;//[512], 
	public String msg;//[512];

	public String mms_id;
}
 
