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

public class SendSmcData
{
	public int res;
	public int sequ_no;
	public int sp_return;
	public int iflen;
	public int binary_len;
	public int msg_level;
	public int sgip_fee_type;
	public int tp_pid;
	public int fee;
	public int gw_id;
	public int retry_times;
	public int mobile_vendor;
	public int data_fail;
	public int display_flag;
	public int rseq_no;
	public int block_total;
	public int block_no;
	public int delivery;
	public int msglen;
	public int ifencode;
	public int mt_flag;
	public int msg_length;
	public int fee_user_type;
	public int data_encode;
	public int data_type;
	public int tp_udhi;
	public int msg_fmt;
	public int smgpsms_type;
	public int subscribe_id;
	public int request_id;
	public int area_id;
	public int op_code;
	public int iis_id;

	public String smgpmess_type;//[5], 
	public String subscribe;//[5], 
	public String request;//[5];
	public String area;//[5], 
	public String operate;//[5], 
	public String smgpmess_id;//[8];
	public String display;//[5], 
	public String m_pid;//[5], 
	public String m_udhi;//[5];
	public String src_mobile;//[25], 
	public String givenvalue;//[10], 
	public String mtbuf;//[256];
	public String status_list;//[10];
	public String src;//[25], 
	public String dest;//[25], 
	public String msg;//[2048], 
	public String code;//[10], 
	public byte	  []ifmsg;//[2048];
	public String user_type;//[3];
	public String fmt;//[3];
	public String w_type;//[3], 
	public String v_time;//[20], 
	public String a_time;//[20], 
	public String mobile;//[5];
	public String msg_head;//[128], 
	public String binary_str;//[64], 
	public String msg_contt;//[1024];
	public String service_id;//[12], 
	public String fee_type;//[10], 
	public String fee_code;//[10], 
	public String fixed_fee;//[10];//, 
	public String mo_flag;//[5]; 
	public String fee_terminal_id;//[25], 
	public String msg_content;//[512], 
	public String mobile_model;//[15]; 

	public String mms_id;
};

