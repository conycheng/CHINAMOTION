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
import java.sql.*;

import java.io.IOException;
import java.sql.CallableStatement;
import java.sql.Statement;
import java.sql.Connection;
import java.sql.Types;
import java.sql.ResultSet;
import java.sql.SQLException;

import oracle.jdbc.driver.*;
import java.lang.Integer;

public class MessageDAO
{
	public void setLogId(String newValue){logId = newValue;}
	public void setLogPass(String newValue){logPass = newValue;}
	public void setDriverClassName(String newValue){driverClassName = newValue;}
	public void setDbHostIp(String newValue){hostIp = newValue;}
	public void setDbSid(String newValue){dbSid = newValue;}
	public void setLogSQL(String newValue){LogSQL = newValue;}

	private String LogSQL = "./sql.err";

	public boolean open()
	{
		try{
			DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());

			String connString = driverClassName + ":" + hostIp + ":" + dbSid;

			Log.write(Log.INFO,LogSQL,connString);

			conn = DriverManager.getConnection (
				connString,
				logId,
				logPass);

			//"jdbc:oracle:thin:@dlsun511:1721:dbms733","scott", "tiger");
		
			conn.setAutoCommit(false);
		}
		catch(SQLException e)
		{
			Log.write(Log.ERROR,LogSQL,e.toString());
			return false;
		}

		return true;
	}

	public void close()
	{
		if(conn != null) 
		{
			try{
				conn.close(); // Close the connection
			}
			catch(SQLException e)
			{
			}
		}     		
	}
	
	private String driverClassName;
	private String hostIp;
	private String logId;
	private String logPass;
	private String dbSid;

	private SendSmcData msgSendSmcData = null;	
	private Connection conn;

	
 	/** 
	 * 取MT内容
	 */
	public SendSmcData sms_scan_send_queue(int smc_id,String sta_list,int try_time)
	{
		SendSmcData sendData = null;

		short len;
		int	r_tn;
		int	i_smc_id=0;
		String i_sta_list;//[50]={0};
		int	i_try_time;
		int o_seq_no;
		int o_block_total;
		int o_block_no;
		String o_src;//[25]={0};
		String o_dest;//[25]={0};
		String o_service_id;//[25]={0};
		int o_delivery;
		int o_msglen; 
		String o_msg;//[4000];//={0};
		int o_ifencode=0; 
		String o_feetype;//[20];//={0};
		String o_r_code = "9";//[20];//={0};

		//fetch input data  into call parameters
		i_smc_id = smc_id;
		i_sta_list = sta_list;
		i_try_time = try_time;
	
		r_tn = 9;
		o_seq_no = 0;
		o_block_total = 1;
		o_block_no = 0;
		o_delivery = 0;
		o_ifencode = 0;
		o_msglen = 0;

		Log.write(Log.INFO,LogSQL,"Calling PL/SQL Stored Procedure...Please wait ");
		CallableStatement stmt = null;

		String callString = new String();
		callString = "begin scan_send_queue(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?); end;";

		try 
		{
			stmt = conn.prepareCall(callString);
      
			//INPUT
			stmt.setInt(1, i_smc_id); 
			stmt.setString(2, i_sta_list); 
			stmt.setInt(3, i_try_time); 
			
			//OUTPUT
			stmt.registerOutParameter(4, Types.INTEGER);
			stmt.registerOutParameter(5, Types.INTEGER);
			stmt.registerOutParameter(6, Types.INTEGER);
			stmt.registerOutParameter(7, Types.VARCHAR);
			stmt.registerOutParameter(8, Types.VARCHAR);
			stmt.registerOutParameter(9, Types.VARCHAR);
			stmt.registerOutParameter(10, Types.INTEGER);
			stmt.registerOutParameter(11, Types.INTEGER);
			stmt.registerOutParameter(12, Types.VARCHAR);
			stmt.registerOutParameter(13, Types.INTEGER);
			stmt.registerOutParameter(14, Types.VARCHAR);
			stmt.registerOutParameter(15, Types.VARCHAR);

			// Execute the callable statement
			stmt.execute();
			
			o_seq_no		= stmt.getInt(4);
			o_block_total	= stmt.getInt(5);
			o_block_no		= stmt.getInt(6);
			o_src			= stmt.getString(7);
			o_dest			= stmt.getString(8);
			o_service_id	= stmt.getString(9);
			o_delivery		= stmt.getInt(10);
			o_msglen		= stmt.getInt(11);
			o_msg			= stmt.getString(12);
			o_ifencode		= stmt.getInt(13);
			o_feetype		= stmt.getString(14);
			o_r_code		= stmt.getString(15);
			
			sendData = new SendSmcData();

			sendData.gw_id			= i_smc_id;
			sendData.status_list	= i_sta_list;
			sendData.retry_times		= i_try_time;
			sendData.rseq_no			= o_seq_no;
			sendData.block_total	= o_block_total;
			sendData.block_no		= o_block_no;
			sendData.src			= o_src;
			sendData.dest			= o_dest;
			sendData.service_id		= o_service_id;
			sendData.delivery		= o_delivery;
			sendData.msglen			= o_msglen;
			sendData.msg			= o_msg;
			sendData.ifencode		= o_ifencode;
			sendData.fee_type		= o_feetype;
			sendData.sp_return		= Integer.parseInt(o_r_code);
		} 
		catch(SQLException ex) 
		{ 
			Log.write(Log.ERROR,LogSQL,
				"Error while Calling PL/SQL Procedure\n" + ex.toString());
		} 
		finally 
		{
			try 
			{
				if(stmt != null) 
				{
					stmt.close(); 
				}
			} 
			catch(SQLException ex) 
			{
				
			}
		}

		return sendData;
	}

	/**
	 * MT返回MscMsgId号记录
	 */
	public int sms_update_send_queue_state(
		int smc_id,
		int seq_no,
		int block_no,
		String smcmsg_id,
		int	status,
		int return_code)//,	//String r_code)
	{
		short	len;
		int		r_tn;
		int		i_smc_id;
		int		i_seq_no;
		int		i_block_no;
		String	i_smcmsg_id;//[32]={0};
		int		i_status;
		int		i_return_code;
		String	o_r_code;//[20]={0};

		r_tn = 9;
		i_smc_id = smc_id;
		i_seq_no = seq_no;
		i_block_no = block_no;
		i_smcmsg_id = smcmsg_id;
		i_status = status;
		i_return_code = return_code;
	
		o_r_code =  "9";
	
		Log.write(Log.INFO,LogSQL,"Calling PL/SQL Stored Procedure sms_update_send_queue_state ...Please wait ");
		CallableStatement stmt = null;

		String callString = new String();
		callString = "begin update_send_queue_state(?,?,?,?,?,?,?); end;";

		try 
		{
			stmt = conn.prepareCall(callString);
    
			//INPUT
			stmt.setInt(1,i_smc_id);
   			stmt.setInt(2,i_seq_no);
			stmt.setInt(3,i_block_no);
			stmt.setString(4,i_smcmsg_id);
			stmt.setInt(5,i_status);
			stmt.setInt(6,i_return_code);
									
			//OUTPUT
			stmt.registerOutParameter(7, Types.VARCHAR);

			// Execute the callable statement
			stmt.execute();
			
			o_r_code		= stmt.getString(7);
			    
			r_tn = Integer.parseInt(o_r_code);

		} 
		catch(SQLException ex) 
		{ 
			Log.write(Log.ERROR,LogSQL,
				"Error while Calling PL/SQL Procedure\n" + ex.toString());
		} 
		finally 
		{
			try 
			{
				if(stmt != null) 
				{
					stmt.close(); 
				}
			} 
			catch(SQLException ex) 
			{
				
			}
		}

		return r_tn;
	}

	/**
	 * MO原始记录
	 */

	/**
	 * 通过下面的变量去结果
	 */
	private String dbSeqNo;
	public String getdbSeqNo(){return dbSeqNo;}

	public int sms_save_smc_original_msg(
		int smc_id,
		int msg_type,
		String src,
		String dest,
		int delivery,
		int msglen,
		String msg,
		String content)//String seq_no)//,String r_code)
	{
		short	len;
		int		r_tn;
		int		i_smc_id;
		int		i_msg_type;
		String 	i_src;//[25]={0};
		String	i_dest;//[25]={0};
		int		i_delivery;
		int		i_msglen;
		String	i_msg;//[512]={0};
		String 	i_content;//[512]={0};
		String	o_seq_no;//[25]={0};
		String	o_r_code;//[20]={0};
	
		r_tn = 9;
		i_smc_id = smc_id;
		i_msg_type = msg_type;
		i_src = src;
		i_dest = dest;
		i_delivery = delivery;
		i_msglen = msglen;
		i_msg =  msg;
		i_content = content;
		o_seq_no = "0";
		o_r_code = "9";

		dbSeqNo	= o_seq_no;

		Log.write(Log.INFO,LogSQL,"Calling PL/SQL Stored Procedure...Please wait ");
		CallableStatement stmt = null;

		String callString = new String();
		callString = "begin save_smc_original_msg(?,?,?,?,?,?,?,?,?,?); end;";

		try 
		{
			stmt = conn.prepareCall(callString);
    
			//INPUT
			stmt.setInt(1,i_smc_id);
   			stmt.setInt(2,i_msg_type);
			stmt.setString(3,i_src);
			stmt.setString(4,i_dest);
			stmt.setInt(5,i_delivery);
			stmt.setInt(6,i_msglen);
			stmt.setString(7,i_msg);
			stmt.setString(8,i_content);
			
			//OUTPUT
			stmt.registerOutParameter(9, Types.VARCHAR);
			stmt.registerOutParameter(10, Types.VARCHAR);

			// Execute the callable statement
			stmt.execute();
			
			o_seq_no		= stmt.getString(9);
			o_r_code		= stmt.getString(10);
		
			dbSeqNo = o_seq_no;
			r_tn = Integer.parseInt(o_r_code);
		}
		catch(SQLException ex) 
		{ 
			Log.write(Log.ERROR,LogSQL,
				"Error while Calling PL/SQL Procedure\n" + ex.toString());
		} 
		finally 
		{
			try 
			{
				if(stmt != null) 
				{
					stmt.close(); 
				}
			} 
			catch(SQLException ex) 
			{
				
			}
		}
		return r_tn;
	}


	/** 
	 * 状态报告
	 */
	public int sms_save_deliver_msg(
		String seq_no,
		int smc_id,
		int msg_type,
		String smcmsg_id,
		String src,
		String dest,
		int delivery,
		int msglen,
		String msg,
		int	ifencode,
		String msg_state)//,char *r_code)
	{
		short	len;
		int		r_tn;
		String	i_seq_no;//[25]={0};
		int		i_smc_id;
		int		i_msg_type;
		String	i_smcmsg_id;//[32]={0};
		String	i_src;//[21]={0};
		String	i_dest;//[21]={0};
		int		i_delivery;
		int		i_msglen;
		String	i_msg;//[512]={0};
		int		i_ifencode;
		String	i_msg_state;//[20]={0};
		String	o_r_code;//[20]={0};
	
		r_tn = 9;
		i_seq_no = seq_no;
		i_smc_id = smc_id;
		i_msg_type = msg_type;
		i_smcmsg_id = smcmsg_id;
		i_src = src;
		i_dest = dest;
		i_delivery = delivery;
		i_msglen = msglen;
		i_msg = msg;
		i_ifencode = ifencode;
		i_msg_state = msg_state;
		o_r_code = "9";
	
 		Log.write(Log.INFO,LogSQL,"Calling PL/SQL Stored Procedure...Please wait ");
		CallableStatement stmt = null;

		String callString = new String();
		callString = "begin save_deliver_msg(?,?,?,?,?,?,?,?,?,?,?,?); end;";

		try 
		{
			stmt = conn.prepareCall(callString);
    
			//INPUT
			stmt.setString(1,i_seq_no);
   			stmt.setInt(2,i_smc_id);
			stmt.setInt(3,i_msg_type);
			stmt.setString(4,i_smcmsg_id);
			stmt.setString(5,i_src);
			stmt.setString(6,i_dest);
			stmt.setInt(7,i_delivery);
			stmt.setInt(8,i_msglen);
			stmt.setString(9,i_msg);
			stmt.setInt(10,i_ifencode);
			stmt.setString(11,i_msg_state);
			
			//OUTPUT
			stmt.registerOutParameter(12, Types.VARCHAR);
			
			// Execute the callable statement
			stmt.execute();
			
			o_r_code		= stmt.getString(12);
		
			r_tn = Integer.parseInt(o_r_code);
		}
		catch(SQLException ex) 
		{ 
			Log.write(Log.ERROR,LogSQL,
				"Error while Calling PL/SQL Procedure\n" + ex.toString());
		} 
		finally 
		{
			try 
			{
				if(stmt != null) 
				{
					stmt.close(); 
				}
			} 
			catch(SQLException ex) 
			{
				
			}
		}
		return r_tn;
	}


	/**
	 * MO非状态报告
	 */
	public int sms_save_mo_msg(
		String seq_no,
		int	smc_id,
		int msg_type,
		String src,
		String dest,
		int delivery,
		int msglen,
		String msg,
		int	ifencode)//,char *r_code)
	{
		short	len;
		int		r_tn;
		String	i_seq_no;//[25]={0};
		int		i_smc_id;
		int		i_msg_type;
		String	i_src;//[25]={0};
		String	i_dest;//[25]={0};
		int		i_delivery;
		int		i_msglen;
		String	i_msg;//[512]={0};
		int		i_ifencode;
		String	o_r_code;//[20]={0};
	
		r_tn = 9;
		i_seq_no = seq_no;
		i_smc_id = smc_id;
		i_msg_type = msg_type;
		i_src = src;
		i_dest = dest;
		i_delivery = delivery;
		i_msglen = msglen;
		i_msg = msg;
		i_ifencode = ifencode;
		o_r_code = "9";
	 
 		Log.write(Log.INFO,LogSQL,"Calling PL/SQL Stored Procedure...Please wait ");
		CallableStatement stmt = null;

		String callString = new String();
		callString = "begin save_mo_msg(?,?,?,?,?,?,?,?,?,?); end;";

		try 
		{
			stmt = conn.prepareCall(callString);
    
			//INPUT
			stmt.setString(1,i_seq_no);
   			stmt.setInt(2,i_smc_id);
			stmt.setInt(3,i_msg_type);
			stmt.setString(4,i_src);
			stmt.setString(5,i_dest);
			stmt.setInt(6,i_delivery);
			stmt.setInt(7,i_msglen);
			stmt.setString(8,i_msg);
			stmt.setInt(9,i_ifencode);
			
			//OUTPUT
			stmt.registerOutParameter(10, Types.VARCHAR);
			
			// Execute the callable statement
			stmt.execute();
			
			o_r_code		= stmt.getString(10);
		
			r_tn = Integer.parseInt(o_r_code);
		}
		catch(SQLException ex) 
		{ 
			Log.write(Log.ERROR,LogSQL,
				"Error while Calling PL/SQL Procedure\n" + ex.toString());
		} 
		finally 
		{
			try 
			{
				if(stmt != null) 
				{
					stmt.close(); 
				}
			} 
			catch(SQLException ex) 
			{
				
			}
		}
		return r_tn;
	}


	public String mt_path;
	public String mt_name;

	public int mms_mt_get_mms_id(String	 mms_id)
 	{
		String i_mms_id = mms_id;
		String o_r_code = "9";

		mt_path = "";
		mt_name = "";

		Log.write(Log.INFO,LogSQL,"Calling PL/SQL Stored Procedure	mms_mt_get_mms_id...Please wait ");
		CallableStatement stmt = null;

		String callString = new String();
		callString = "begin mms_mt_get_mms_id(?,?,?,?); end;";

		try 
		{
			stmt = conn.prepareCall(callString);
    
			//INPUT
			stmt.setString(1,i_mms_id);
   			
			//OUTPUT
			stmt.registerOutParameter(2, Types.VARCHAR);
			stmt.registerOutParameter(3, Types.VARCHAR);
			stmt.registerOutParameter(4, Types.VARCHAR);
			
			// Execute the callable statement
			stmt.execute();
			mt_name			= stmt.getString(2);
			mt_path		= stmt.getString(3);
			o_r_code		= stmt.getString(4);		
		}
		catch(SQLException ex) 
		{ 
			Log.write(Log.ERROR,LogSQL,
				"Error while Calling PL/SQL Procedure\n" + ex.toString());
		} 
		finally 
		{
			try 
			{
				if(stmt != null) 
				{
					stmt.close(); 
				}
			} 
			catch(SQLException ex) 
			{
				
			}
		}
		return Integer.parseInt(o_r_code);
	}


	public String mo_cat_path;

	public int mms_mo_get_category_path(String cat_id)
	{
		String i_cat_id = cat_id;
		String o_r_code = "9";

		mo_cat_path = "";
		
		Log.write(Log.INFO,LogSQL,"Calling PL/SQL Stored Procedure	mms_mo_get_category_path...Please wait ");
		CallableStatement stmt = null;

		String callString = new String();
		callString = "begin mms_mo_get_category_path(?,?,?); end;";

		try 
		{
			stmt = conn.prepareCall(callString);
    
			//INPUT
			stmt.setString(1,i_cat_id);
   			
			//OUTPUT
			stmt.registerOutParameter(2, Types.VARCHAR);
			stmt.registerOutParameter(3, Types.VARCHAR);
			
			// Execute the callable statement
			stmt.execute();
			mo_cat_path		= stmt.getString(2);
			o_r_code		= stmt.getString(3);		
		}
		catch(SQLException ex) 
		{ 
			Log.write(Log.ERROR,LogSQL,
				"Error while Calling PL/SQL Procedure\n" + ex.toString());
		} 
		finally 
		{
			try 
			{
				if(stmt != null) 
				{
					stmt.close(); 
				}
			} 
			catch(SQLException ex) 
			{
				
			}
		}
		return Integer.parseInt(o_r_code);
	}


	public int mms_mo_put_mms_id(
		String mms_id,
		String mms_path,
		String mms_file,
		String cat_id)
 	{
		String i_id = mms_id;
		String i_path = mms_path;
		String i_file = mms_file;
		String i_cat_id = cat_id;
		String o_r_code = "9";

		Log.write(Log.INFO,LogSQL,"Calling PL/SQL Stored Procedure	mms_mt_get_mms_id...Please wait ");
		CallableStatement stmt = null;

		String callString = new String();
		callString = "begin mms_mo_put_mms_id(?,?,?,?,?); end;";

		try 
		{
			stmt = conn.prepareCall(callString);
    
			//INPUT
			stmt.setString(1,i_id);
   			stmt.setString(2,i_path);
   			stmt.setString(3,i_file);
   			stmt.setString(4,i_cat_id);
   			
			//OUTPUT
			stmt.registerOutParameter(5, Types.VARCHAR);
			
			// Execute the callable statement
			stmt.execute();
			o_r_code		= stmt.getString(5);		
		}
		catch(SQLException ex) 
		{ 
			Log.write(Log.ERROR,LogSQL,
				"Error while Calling PL/SQL Procedure\n" + ex.toString());
		} 
		finally 
		{
			try 
			{
				if(stmt != null) 
				{
					stmt.close(); 
				}
			} 
			catch(SQLException ex) 
			{
				
			}
		}
		return Integer.parseInt(o_r_code);
	}
}