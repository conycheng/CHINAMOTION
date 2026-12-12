/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*
 * @(#)mms-mo.java	1.0  2003/11/26
 *
 * 
 */

package com.cm.mms;

import com.huawei.mms.pdu.*;
import com.huawei.mms.vas.*;
import java.util.*;
import java.io.*;
import java.lang.Thread;
import java.util.Date;
/**
 * @author cm
 * @version 1.0
 */

public class MmsMo
	implements MMessageHandle
{
	private static Profile profile = null;
	private static MessageDAO messageDao = null;
	private static MMSender mmsSender = null;
	private static boolean debug_flag = true;
	private static String CategoryId = null;

	private static String LocalPref = "000";
	private static String catPath = null;

	private static boolean createIdx(String seqno,byte[] cont)
	{
		try
		{
			writeToFile(seqno,cont);
		}
		catch(IOException e)
		{
			Log.write(Log.INFO,"./err.log",e.toString());
			return false;
		}

		return true;
	}

    private static boolean writeToFile(
		String file_name,byte []buf) 
		throws IOException
    {
        FileOutputStream fin = new FileOutputStream(file_name);
        fin.write(buf);
        fin.close();
        return true;
    }
	
    private static boolean loadSettings(String []args)
	{
		//load default settings
		if(args.length != 1)
		{
			System.out.println("\tWrong Parameter NUmber :" + args.length);
			System.out.println("");
			System.out.println("Usage: run gatewayid");
			System.out.println("	gatewayid - Gateway No.");
			System.out.println("");
			return false;
		}
		String strParm = "0";
		profile = new Profile();    
		if(!profile.initialize(strParm))
		{
			Log.write(Log.INFO,"./err.log","Start Error!");
			return false;
		}

		profile.debug();

		Log.initialize(profile.getLogPath());
		CategoryId = profile.getCategoryId() + profile.getGwId();

		Log.write(Log.INFO,Log.MO_Message,"Start OK!");
		return true;
	}

	private static boolean openDB()
	{
		//create a db connection
		if(messageDao == null)
			messageDao = new MessageDAO();

		if(messageDao == null)
		{
			Log.write(Log.INFO,Log.MO_Message,"Dao Start Error!");
			return false;
		}

		messageDao.setLogId(profile.getUserName());
		messageDao.setLogPass(profile.getPassWord());
		messageDao.setDriverClassName(profile.getDriverClassName());
		messageDao.setDbSid(profile.getDbSid());
		messageDao.setDbHostIp(profile.getDbHostIp());
		messageDao.setLogSQL(Log.MO_SQL);
		
		return messageDao.open(); 
	}

	public static void main(String[] args)
    {
		if(!loadSettings(args)) return;

		if(!openDB()) return;

		if(messageDao.mms_mo_get_category_path(CategoryId) != 0)
		{
			Log.write(Log.INFO,Log.MO_Message,"cannot find " + CategoryId);
			return;
		}

		catPath = messageDao.mo_cat_path;

		Log.write(Log.INFO,Log.MO_Message,"Category Id = " + CategoryId);
		Log.write(Log.INFO,Log.MO_Message,"Cat Path    = " + catPath);

		//sp_test();

			
	    MMReceiver receiver = new MMReceiver();
        
		receiver.setListenIP(profile.getServerIp());
        receiver.setListenPort(profile.getServerPort());

        //3.	注册消息处理过程
        receiver.setMessageHandle( new MmsMo() );

        //4.	启动接收线程
        receiver.start();
        
		boolean exit_system = false;
		for(;;)
		{
			if(exit_system)
				break;

			exit_system = false;
		}

        receiver.stop();

		messageDao.close();
    }

    private static byte[] readFromFile(String file_name) throws IOException
    {
        FileInputStream fin = new FileInputStream(file_name);
        byte [] buf = new byte[fin.available()];
        fin.read(buf);
        fin.close();
        return buf;
    }
	
    /**
     * 该方法用于对从MMSC传递过来的消息进行处理
     * @param message 原始消息
     */
    public void handle(MMessage message)
    {
		byte MessageType = message.getMessageType();

		switch(MessageType)
		{
		case MMSConstants.MESSAGE_TYPE_M_DELIVERY_IND:
			Deliver(message);
			break;

		case MMSConstants.MESSAGE_TYPE_M_NOTIFICATION_IND:
		case MMSConstants.MESSAGE_TYPE_M_ACKNOWLEDGE_IND:
			Report(message);
			break;
		default:
			Log.write(Log.ERROR,Log.MO_Message,"Unsupported Data!");
			break;
		}
	}

	private void Report(MMessage message)
	{
		String status;
		String sp_smcmsg_id = message.getMessageId();
		Date sp_submit_time = message.getDeliveryTime();
		Date sp_do_time = message.getDate();
		int sp_delivrecp = 1;
		int	sp_ifencode = 1;
		int sp_msg_type = 5;
		int sp_gwid = profile.getGwId();
		int sp_return;


		byte state = message.getMessageStatus();
		switch(state)
		{
		case MMSConstants.MESSAGE_STATUS_EXPIRED:
			status = "EXPIRED";//	2	EXPIRED	消息过期;
			break;

		case MMSConstants.MESSAGE_STATUS_RETRIEVED:// = -127;
			status = "DELIVERED";//	1	DELIVRD	消息已成功发送到终端
			break;

		case MMSConstants.MESSAGE_STATUS_REJECTED://
			status = "REJECTED";//	7	REJECTD	消息被拒绝		
			break;

		case MMSConstants.MESSAGE_STATUS_DEFERRED:// = -125;
			status = "ACCEPTED";//	5	ACCEPTD	消息已被SMC接收
			//DELETED	3	DELETED	消息被删除
			//UNDELIVERABLE	4	UNDELIV	消息无法投递
			//ACCEPTED	5	ACCEPTD	消息已被SMC接收
			break;

		case MMSConstants.MESSAGE_STATUS_UNRECOGNISED:// = -124;
		default:
			status = "UNKNOWN";//	6	UNKNOWN	消息的状态未知
			break;
		}
		

		int sp_bodylen=0;
		String o_msg="";
		String sp_seq_no="";
		String src="";
		String dest="";
		String msg="";

 		MMSAddress mmfrom = message.getFrom();
		Vector mmto = message.getTo();
		src = mmfrom.getAddress();

        dest = ((MMSAddress)mmto.get(0)).getAddress();
	
        msg = message.getSubject();

		sp_return=messageDao.sms_save_smc_original_msg(
			sp_gwid, //int
			sp_msg_type, //int
			src, //String
			dest, //String
			sp_delivrecp, //int
			sp_bodylen, //int
			o_msg, //String
			msg); //String
		
			
		if( debug_flag )
		{
			System.out.println(" MO C save original res = " + sp_return);
			System.out.println(" sp_seq_no = " + sp_seq_no);
		}

		if( sp_return != 0 )
		{
       		Log.write(
				Log.ERROR,Log.MO_SQL,
					sp_return + ":" + 
					sp_gwid + ":" + 
					sp_msg_type + ":" + 
					src +":" + 
					dest+ ":" + 
					msg);
		}

		if( sp_return==0 )
		{
			//从上面取结果
			sp_seq_no = messageDao.getdbSeqNo();
		
 			SMGPacket pkt = new SMGPacket();
			pkt.Clear();
			
			pkt.setAttribute(ATTR_CODE.Attr_Done_Time,sp_do_time);
			pkt.setAttribute(ATTR_CODE.Attr_Submit_Time,sp_submit_time);
			pkt.setAttribute(ATTR_CODE.Attr_Message_State,status,status.length());
			pkt.setAttribute(ATTR_CODE.Attr_GW_Message_Id,sp_smcmsg_id,sp_smcmsg_id.length());

			String sp_bodymsg =Base64.encode(pkt.msgBuffer);
			sp_bodylen = sp_bodymsg.length();

			sp_return=messageDao.sms_save_deliver_msg(
				sp_seq_no, 
				sp_gwid, 
				sp_msg_type,
				sp_smcmsg_id, 
				src, 
				dest, 
				sp_delivrecp, 
				sp_bodylen, 
				sp_bodymsg, 
				sp_ifencode, 
				status);
		
			if( debug_flag )
				System.out.println(" MO C save deliver res = " + sp_return);

			if( sp_return != 0 )
			{
       			Log.write(
				Log.ERROR,Log.MO_SQL,
					sp_return + ":" + 
					sp_gwid + ":" + 
					sp_msg_type + ":" + 
					src +":" + 
					dest+ ":" + 
					msg);
			}
		}
	}

	public void Deliver(MMessage message)
	{
		System.out.println(message.toString());

		int sp_delivrecp = 0;
		int	sp_ifencode = 1;
		int sp_msg_type = 7;
		int sp_gwid = profile.getGwId();
		int sp_return;


		int sp_bodylen=0;
		String o_msg="";
		String sp_seq_no="";
		String src="";
		String dest="";
		String msg="";

 		MMSAddress mmfrom = message.getFrom();
		src = mmfrom.getAddress();
		src = "86" + src;

	//	Vector mmto = message.getTo();
      //  dest = ((MMSAddress)mmto.get(0)).getAddress();
		dest = profile.getCountryCode() + profile.getSrcId();
	
        msg = message.getSubject();

 		sp_return=messageDao.sms_save_smc_original_msg(
			sp_gwid, //int
			sp_msg_type, //int
			src, //String
			dest, //String
			sp_delivrecp, //int
			sp_bodylen, //int
			o_msg, //String
			msg); //String
					
		if( debug_flag )
		{
			System.out.println(" MO C save original res = " + sp_return);
			System.out.println(" sp_seq_no = " + sp_seq_no);
		}

		if( sp_return != 0 )
		{
       		Log.write(
				Log.ERROR,Log.MO_SQL,
				sp_return + ":" + sp_gwid + ":" + sp_msg_type + ":" + src +":" + dest+ ":" + msg);

			return;
		}

		//从上面取结果
		sp_seq_no = messageDao.getdbSeqNo();
		
		String mms_id = LocalPref + sp_seq_no;

		SMGPacket pkt = new SMGPacket();
		pkt.Clear();			
		pkt.setAttribute(ATTR_CODE.Attr_Content,msg,msg.length());
		pkt.setAttribute(ATTR_CODE.Attr_MMS_Id,mms_id,mms_id.length());
		
		String sp_bodymsg =Base64.encode(pkt.msgBuffer);
		sp_bodylen = sp_bodymsg.length();

		sp_return = messageDao.sms_save_mo_msg(
			sp_seq_no, 
			sp_gwid, 
			sp_msg_type, 
			src, 
			dest, 
			sp_delivrecp,  
			sp_bodylen, 
			sp_bodymsg, 
			sp_ifencode);

		if( debug_flag )
			System.out.println(" MO C save deliver res = " + sp_return);

		if( sp_return != 0 )
		{
       		Log.write(
				Log.ERROR,Log.MO_SQL,
					sp_return + ":" + 
					sp_gwid + ":" + 
					sp_msg_type + ":" + 
					src +":" + 
					dest+ ":" + 
					msg);

			return;
		}
	

System.out.println( "收到多媒体消息，内容如下：" );
System.out.println( "来自：" + message.getFrom() );
System.out.println( "标题：" + message.getSubject() );
System.out.println( "消息ID：" + message.getMessageId() );

System.out.println( message.toString() );

/**
        Vector to = message.getTo();
        if( to != null )
        {
            int size = to.size();
            for ( int i = 0; i < size; i ++ )
            {
                MMSAddress tmp = (MMSAddress)to.get( i );
                if( tmp != null )
                {
                    System.out.println( "发送方号码：" + tmp.getAddress() );
                }
            }
        }

        System.out.println( "消息内容：" );
        for ( Iterator i = message.getContents().iterator(); i.hasNext(); )
        {
            MMSContent mmc = (MMSContent)i.next();
            System.out.println(mmc.toString());//或者提取消息并进行相关操作
        }

*/
		//下面是创建文件
		//1. declare
		String strCurDate;
		String strIdxPath;
		String strIdxName;
		String strSeq = sp_seq_no;

		//1. 系统日期
		strCurDate = FileManager.dateString(new java.util.Date());
		
		//2. 如果没有该天的目录，则创建
		if(!FileManager.createEnforce(catPath,strCurDate))
		{
			Log.write(
				Log.ERROR,Log.MO_Message,"创建" + catPath+ " " + strCurDate + "出错");

			return;
		}

		//3. 创建该MMS_ID对应的目录（用上行LOG_SN_I）
		strIdxPath = catPath + FileManager.os + strCurDate;
		strIdxName = strSeq;
		FileManager.createEnforce(strIdxPath,strIdxName);
		strIdxPath = strIdxPath + FileManager.os + strIdxName;
		

		String strFileName = "";
		String strType = "";
		String Smil = "";
		String conn = "";
		
		//------------------------信息解包并且保存-------------------------
		for ( Iterator i = message.getContents().iterator(); i.hasNext(); )
        {
            MMSContent mmc = (MMSContent)i.next();
            
			System.out.println(mmc.toString());//或者提取消息并进行相关操作

			strFileName = mmc.getContentId();
			strFileName += ".";

			strType = mmc.getType();

			if(strType.compareToIgnoreCase(message.CT_TEXT_PLAIN) ==0)
				strType = "txt";
			if(strType.compareToIgnoreCase(message.CT_IMAGE_JPEG)==0)
				strType = "jpg";
			if(strType.compareToIgnoreCase(message.CT_IMAGE_GIF)==0)
				strType = "gif";
			if(strType.compareToIgnoreCase(message.CT_IMAGE_WBMP)==0)
				strType = "wbmp";
			if(strType.compareToIgnoreCase(message.CT_APPLICATION_SMIL)==0)
			{
				strType = "smil";
				Smil = strFileName;
			}
			else
				strType = "txt";

			if(strType.compareTo("smil") != 0)
			{
				conn = conn + strType + " " + strFileName + "\r\n";
			}
			
			strFileName = strIdxPath + FileManager.os + strFileName + "." + strType;
			try{
				mmc.saveToFile(strFileName);
			}
			catch(IOException e)
			{
			}
        }
		//-----------------------------------------------------------------
		
		//4.索引文件名字
		strIdxName = strIdxName + ".idx";
		
		String strIdxName1 = strIdxPath + FileManager.os +  strIdxName;

		System.out.println(strIdxName1);

		if(Smil.compareTo("") != 0)
		{
			conn = "smil " + Smil + "\r\n" + conn;
		}

		createIdx(strIdxName1,conn.getBytes());
		//

		if(messageDao.mms_mo_put_mms_id(
			"000" + strSeq,
			strIdxPath,
			strIdxName,
			CategoryId) != 0)
		{
			Log.write(
				Log.ERROR,Log.MO_Message,"保存" + strIdxName +"出错");
		}

    }


	public static void sp_test()
	{
		int sp_delivrecp = 0;
		int	sp_ifencode = 1;
		int sp_msg_type = 7;
		int sp_gwid = profile.getGwId();
		int sp_return;


		String o_msg="22";
		String sp_seq_no="1";
		String src="13312345678";
		String dest="869580";
		String msg="db*这是一个测试Test Ce!23";
		int sp_bodylen=msg.length();

 		sp_seq_no = "1234";
		
		String mms_id = "234";

		sp_return=messageDao.sms_save_smc_original_msg(
			sp_gwid, //int
			sp_msg_type, //int
			src, //String
			dest, //String
			sp_delivrecp, //int
			sp_bodylen, //int
			o_msg, //String
			msg); //String
					
		if( debug_flag )
		{
			System.out.println(" MO C save original res = " + sp_return);
			System.out.println(" sp_seq_no = " + sp_seq_no);
		}

		if( sp_return != 0 )
		{
       		Log.write(
				Log.ERROR,Log.MO_SQL,
				sp_return + ":" + sp_gwid + ":" + sp_msg_type + ":" + src +":" + dest+ ":" + msg);

			return;
		}

		SMGPacket pkt = new SMGPacket();
		pkt.Clear();			
		pkt.setAttribute(ATTR_CODE.Attr_Content,msg.getBytes());//,msg.length());
		pkt.setAttribute(ATTR_CODE.Attr_MMS_Id,mms_id,mms_id.length());


		System.out.println("msg = " + msg.length());
		System.out.println("mms_id =" + mms_id.length());


		int mm_len = pkt.getPacketLength();

		byte [] mm = new byte[mm_len];		
		for(int h = 0;h< mm_len;h++)
			mm[h] = pkt.msgBuffer[h];

		System.out.println("len message = " + mm_len);
		String sp_bodymsg =Base64.encode(mm);
		sp_bodylen = sp_bodymsg.length();

		
Log.write(Log.INFO,Log.MO_SQL,"sp_seq_no = " + sp_seq_no);
Log.write(Log.INFO,Log.MO_SQL,"sp_gwid = " + sp_gwid);
Log.write(Log.INFO,Log.MO_SQL,"sp_msg_type = " + sp_msg_type);
Log.write(Log.INFO,Log.MO_SQL,"src = " + src);
Log.write(Log.INFO,Log.MO_SQL,"dest = " + dest);
Log.write(Log.INFO,Log.MO_SQL,"sp_delivrecp = " + sp_delivrecp);
Log.write(Log.INFO,Log.MO_SQL,"sp_bodylen = " + sp_bodylen);
Log.write(Log.INFO,Log.MO_SQL,"sp_bodymsg = " + sp_bodymsg);
Log.write(Log.INFO,Log.MO_SQL,"sp_ifencode = " + sp_ifencode);

		//从上面取结果
		sp_seq_no = messageDao.getdbSeqNo();
		sp_return = messageDao.sms_save_mo_msg(
			sp_seq_no, 
			sp_gwid, 
			sp_msg_type, 
			src, 
			dest, 
			sp_delivrecp,  
			sp_bodylen, 
			sp_bodymsg, 
			sp_ifencode);

		if( debug_flag )
			System.out.println(" MO C save deliver res = " + sp_return);

		if( sp_return != 0 )
		{
       		Log.write(
				Log.ERROR,Log.MO_SQL,
					sp_return + ":" + 
					sp_gwid + ":" + 
					sp_msg_type + ":" + 
					src +":" + 
					dest+ ":" + 
					msg);

			return;
		}


   }
}