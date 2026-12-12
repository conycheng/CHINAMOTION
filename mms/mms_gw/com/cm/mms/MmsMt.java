/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*
 * @(#)mms-mt.java	1.0  2003/11/21
 *
 * 
 */

package com.cm.mms;

import com.huawei.mms.pdu.*;
import com.huawei.mms.vas.*;
import java.util.*;
import java.io.*;
import java.lang.Thread;

/**
 * @author cm
 * @version 1.0
 */

public class MmsMt
{
	static private Profile profile = null;
	static private MessageDAO messageDao = null;
	static private MMSender mmsSender = null;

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
		Log.write(Log.INFO,Log.MT_Message,"Start OK!");
		return true;
	}

	private static boolean openDB()
	{
		//create a db connection
		if(messageDao == null)
			messageDao = new MessageDAO();

		if(messageDao == null)
		{
			Log.write(Log.INFO,Log.MT_Message,"Dao Start Error!");
			return false;
		}

		messageDao.setLogId(profile.getUserName());
		messageDao.setLogPass(profile.getPassWord());
		messageDao.setDriverClassName(profile.getDriverClassName());
		messageDao.setDbSid(profile.getDbSid());
		messageDao.setDbHostIp(profile.getDbHostIp());
		messageDao.setLogSQL(Log.MT_SQL);
		return messageDao.open(); 
	}

	private static boolean createMMSSender()
	{
	    //1.	创建MM7消息发送接口
        if(mmsSender == null)
			mmsSender = new MMSender();

        //2.	设置VASP注册的各种信息
        VAS.VASP_ID = profile.getCorpId();//"900009";
        VAS.VAS_ID = profile.getSrcId();//"9009";
        VAS.VAS_USER = profile.getIcpId();//"yourName";
        VAS.VAS_PASSWORD = profile.getIcpPass();//"yourPassword";
        VAS.MMSC_URL = profile.getServerIp();//"http://61.144.250.225/vas";

		if(mmsSender != null)
			return true;

		return false;
	}

	private	static boolean debug_flag = true;
	private	static SendSmcData sendData;

	private static String idxName = "";
	private static String idxPath = "";
	private	static SMGPacket pkt = null;

	public static void main(String[] args)
    {
		if(!loadSettings(args)) return;

		if(!openDB()) return;

		if(!createMMSSender()) return;
		
		int sp_rtn;
		int db_error = 0;

		int gwId = (int)profile.getGwId();
		String QueStatus = profile.getQueStatus();
		int TryTime = (int)profile.getTryTime();

		if(pkt == null)
			pkt = new SMGPacket();
				
		for(;;)
		{
			System.out.println("Begin Retrieve!");
			sendData = messageDao.sms_scan_send_queue(gwId,QueStatus,TryTime);
			
			sp_rtn = sendData.sp_return;

			if(sp_rtn != 0 && sp_rtn != 1 && sp_rtn != 9)
			{
				System.out.println(" ***\033[1;31m数据库返回异常\033[0;00m***");
				Log.write(Log.ERROR, Log.MT_SQL,"SMS_SCAN_SEND_QUEUE ERROR");
				
				break;
			}
						
			if (sp_rtn==0)
			{
				db_error = 0;
		
				if (debug_flag)
				{
					System.out.println(" ***\033[1;36m原始数据\033[0;00m***");
					System.out.println(" scan sp_return = " + sendData.sp_return);
					System.out.println(" rseq_no = " + sendData.rseq_no);
					System.out.println(" block_total = " + sendData.block_total);
					System.out.println(" block_no = " + sendData.block_no);
					System.out.println(" src = " + sendData.src);
					System.out.println(" dest = " + sendData.dest);
					System.out.println(" delivery = " + sendData.delivery);
					System.out.println(" msglen = " + sendData.msglen);
					System.out.println(" msg = " + sendData.msg);
					System.out.println(" ifencode = " + sendData.ifencode);
					System.out.println(" fee_type = " + sendData.fee_type);
				}
			}

			if (sendData.sp_return==9)
			{
				db_error = 0;
				System.out.println(" ***\033[1;33m没有数据 delay 3\033[0;00m***");
				try
				{
					Thread.sleep(1000);
				}
				catch(InterruptedException e)
				{ Log.write(Log.WARN,Log.MT_Message,e.toString());}
				continue;
			}
		
			if (sendData.sp_return==1)
			{
				db_error++;

				Log.write(Log.ERROR, Log.MT_SQL,"scan_send_queue abnormity: return 1");

				System.out.println(" ***\033[1;31m数据库返回异常\033[0;00m***");

				if( db_error>5 )
				{
					Log.write(Log.ERROR, Log.MT_SQL, "SMS_SCAN_SEND_QUEUE RETUEN 1 OVER 5 TIMES");
					break;
				}	

				try
				{
					Thread.sleep(2*100);
				}

				catch(InterruptedException e)
					{ Log.write(Log.WARN,Log.MT_Message,e.toString());}
				continue;
			}

			if(sp_rtn != 0) continue;

			sendData.ifmsg = Base64.decode(sendData.msg);
			sendData.iflen = sendData.ifmsg.length;

			pkt.Clear();

			if(pkt.ParseBody(sendData.ifmsg) != 0)
			{
				Log.write(Log.ERROR,Log.MT_Message,"pkt parse wrong!");
				continue;
			}

			padSendMsg();			

			if(debug_flag)
			{
				System.out.println(sendData.iflen);
				System.out.println(sendData.mms_id);
			}

			if(sendData.mms_id == null)
			{
				Log.write(Log.ERROR,Log.MT_Common,"mms_id is null!");
				continue;			
			}

			if(messageDao.mms_mt_get_mms_id(sendData.mms_id) != 0)
			{
				Log.write(Log.ERROR,Log.MT_Common,"get mms_id error in mt!");
				continue;
			}

			idxPath = messageDao.mt_path;
			idxName = messageDao.mt_name;

			if(idxName == "")
			{
				Log.write(Log.ERROR,Log.MT_SQL,"no file of mms_id="
					+ sendData.mms_id);

				continue;
			}

			MMessage message = new MMessage();
				
			VAS.Service_Code = "0";

			//1源号码
			//VAS.From	= sendData.src + "/TYPE=PLMN";
			//2目标号码
			message.clearTo();
			VAS.To	= sendData.dest + "/TYPE=PLMN";
			message.setFrom(sendData.src +  "/TYPE=PLMN");	
		//	message.addTo(sendData.dest +  "/TYPE=PLMN");	
			
			System.out.println("<----------------");
			Vector mmto = message.getTo();
			for(int h = 0;h<mmto.size();h++)
			{
				System.out.println(((MMSAddress)mmto.get(h)).getAddress());
			}

			System.out.println("<----------------");		
			//3.状态报告
			if(sendData.delivery == 1)
				message.setDeliveryReport(true);
			else
				message.setDeliveryReport(false);		
			//4.
			VAS.Charging = sendData.fee_code;	

			//2.发送时间
			message.setDate(new java.util.Date());

			//3.优先
			message.setPriority(message.PRIORITY_NORMAL); 

			//4.标题
			message.setSubject(sendData.msg_contt);						
			message.setContentType(message.CT_APPLICATION_MULTIPART_MIXED);

/*			if(!encapsularMMS())
			{
				Log.write(Log.ERROR,Log.MT_Common,"encap wrong!");				
				continue;
			}
*/
			byte[] fname = null;
			try
			{
				fname = readFromFile(idxName);
			}
			catch(IOException e)
			{
				Log.write(Log.ERROR,Log.MT_Common,"Read encapMMS error");
				//return false;
				continue;
			}
			IdxNames idx = new IdxNames();
		
			if(!idx.parse(fname))
			{
				Log.write(Log.ERROR,Log.MT_Common,"idx parse wrong!");				
				//return false;
				continue;
			}
			
			message.setSubject(sendData.msg_contt);

			message.setContentType(message.CT_APPLICATION_MULTIPART_RELATED );
        
			String Name;
			String Type;
			Name = (String)idx.getName().get(Integer.toString(0));
			Type = (String)idx.getType().get(Integer.toString(0));

			String smil = Name + "." + Type;

			message.setPresentationId( smil );

			byte[] content = null;
        
			MMSContent mmc = new MMSContent ();

			try
			{
				content = readFromFile( idxPath + FileManager.os + smil );
			}
			catch( IOException e )
			{
				content = new byte[0];
				e.printStackTrace();
			}
			mmc.setContent(content,0, content.length);
			mmc.setType(message.CT_APPLICATION_SMIL);
			mmc.setContentId( smil );
			message.addContent(mmc);

			String mms_f_name;

			for(int i=1;i<idx.getType().size();i++)
			{
				Name = (String)idx.getName().get(Integer.toString(i));
				Type = (String)idx.getType().get(Integer.toString(i));

				mms_f_name =  Name + "." + Type;
				if(debug_flag)
					System.out.println("MMS_NAME--->" + mms_f_name + "!!!");

				try
				{
					content = readFromFile( idxPath + FileManager.os + mms_f_name );
					System.out.println( " " + content.length );
				}
				catch( IOException e )
				{
					content = new byte[0];
					e.printStackTrace();
				}
				mmc = new MMSContent ();
				mmc.setContent(content,0, content.length);//添加内容体

				if(Type.compareToIgnoreCase("html") == 0)
					mmc.setType(message.CT_TEXT_HTML);
				else if(Type.compareToIgnoreCase("txt") == 0)
					mmc.setType(message.CT_TEXT_PLAIN);
				else if(Type.compareToIgnoreCase("gif") == 0)
					mmc.setType(message.CT_IMAGE_GIF);
				else if(Type.compareToIgnoreCase("jpg") == 0)
					mmc.setType(message.CT_IMAGE_JPEG);
				else if(Type.compareToIgnoreCase("tiff") == 0)
					mmc.setType(message.CT_IMAGE_TIFF);
				else if(Type.compareToIgnoreCase("png") == 0)
					mmc.setType(message.CT_IMAGE_PNG);
				else if(Type.compareToIgnoreCase("wbmp") == 0)
					mmc.setType(message.CT_IMAGE_WBMP);
				else
				{
					Log.write(Log.ERROR,Log.MT_Common,"file type doesn't support!");
					byte[] a = Type.getBytes();
					continue;
				}

				mmc.setContentId(mms_f_name );//"fttfani.gif" );//该ID对应于smil文件中描述的消息内容的ID
				mmc.setContentLocation( mms_f_name);//"fttfani.gif" );//设置该内容在消息中的位置ID，建议设置的和ContentId一致
				message.addContent(mmc);//将创建好的内容添加到消息
			}

			if(debug_flag)
				System.out.println("encapsularMMS OK!");

			
			if(debug_flag)
				System.out.println("sending...");

			System.out.println(message.toString(" "));

			SendResult result = mmsSender.sendEx(message);

			if(debug_flag)
			{
				System.out.println("Message ID=" + result.messageID);
				System.out.println("retCode   =" + result.retCode);
				System.out.println("retMessage=" + result.retMessage);
			}
						
			System.out.println("Update_send_queue:" + updateSendQueue(result));

			try{Thread.sleep(100);	}
			catch(InterruptedException e){ Log.write(Log.WARN,Log.MT_Message,e.toString());}
		}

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
	
	/*
	private static boolean encapsularMMS()
	{
		byte[] fname = null;
		try{
			fname = readFromFile(idxName);
		}catch(IOException e)
		{
			Log.write(Log.ERROR,Log.MT_Common,"Read encapMMS error");
			return false;
		}
		IdxNames idx = new IdxNames();
		
		if(!idx.parse(fname))
		{
			Log.write(Log.ERROR,Log.MT_Common,"idx parse wrong!");				
			return false;
		}
			
        message.setSubject(sendData.msg_contt);

        message.setContentType(message.CT_APPLICATION_MULTIPART_RELATED );
        
		String Name;
		String Type;
		Name = (String)idx.getName().get(Integer.toString(0));
		Type = (String)idx.getType().get(Integer.toString(0));

		String smil = Name + "." + Type;

		message.setPresentationId( smil );

		byte[] content = null;
        
        MMSContent mmc = new MMSContent ();

        try
        {
            content = readFromFile( idxPath + FileManager.os + smil );
        }
        catch( IOException e )
        {
            content = new byte[0];
            e.printStackTrace();
        }
        mmc.setContent(content,0, content.length);
        mmc.setType(message.CT_APPLICATION_SMIL);
        mmc.setContentId( smil );
        message.addContent(mmc);

		String mms_f_name;

        for(int i=1;i<idx.getType().size();i++)
		{
			Name = (String)idx.getName().get(Integer.toString(i));
			Type = (String)idx.getType().get(Integer.toString(i));

			mms_f_name =  Name + "." + Type;
			if(debug_flag)
				System.out.println("MMS_NAME--->" + mms_f_name + "!!!");

			try
			{
				content = readFromFile( idxPath + FileManager.os + mms_f_name );
				System.out.println( " " + content.length );
			}
			catch( IOException e )
			{
				content = new byte[0];
				e.printStackTrace();
			}
			mmc = new MMSContent ();
			mmc.setContent(content,0, content.length);//添加内容体

			if(Type.compareToIgnoreCase("html") == 0)
				mmc.setType(message.CT_TEXT_HTML);
			else if(Type.compareToIgnoreCase("txt") == 0)
				mmc.setType(message.CT_TEXT_PLAIN);
			else if(Type.compareToIgnoreCase("gif") == 0)
				mmc.setType(message.CT_IMAGE_GIF);
			else if(Type.compareToIgnoreCase("jpg") == 0)
				mmc.setType(message.CT_IMAGE_JPEG);
			else if(Type.compareToIgnoreCase("tiff") == 0)
				mmc.setType(message.CT_IMAGE_TIFF);
			else if(Type.compareToIgnoreCase("png") == 0)
				mmc.setType(message.CT_IMAGE_PNG);
			else if(Type.compareToIgnoreCase("wbmp") == 0)
				mmc.setType(message.CT_IMAGE_WBMP);
			else
			{
				Log.write(Log.ERROR,Log.MT_Common,"file type doesn't support!");
				byte[] a = Type.getBytes();
				continue;
			}

			mmc.setContentId(mms_f_name );//"fttfani.gif" );//该ID对应于smil文件中描述的消息内容的ID
			mmc.setContentLocation( mms_f_name);//"fttfani.gif" );//设置该内容在消息中的位置ID，建议设置的和ContentId一致
			message.addContent(mmc);//将创建好的内容添加到消息
		}

		if(debug_flag)
			System.out.println("encapsularMMS OK!");

		return true;
	}	
	*/
	
	private static int updateSendQueue(SendResult result)
	{
		int seq_no = sendData.sequ_no;
		int sp_gwid = profile.getGwId();
		int sp_seq_no1 ; 
		int sp_block_no; 
		String sp_smcmsg_id;
		int sp_status;
		int sp_code;

		int smsc_error;

		sp_smcmsg_id = result.messageID;
		//sp_code = Integer.parseInt(result.retCode);//分解成int
		if(result.messageID == "-1")
			sp_code = 9;//出错
		else 
			sp_code = 0;//正确
		
		if( debug_flag )
			Log.write(Log.WARN,Log.MT_Message,"submit res = " + result.retMessage);

		if (sp_code>0) 
		{
			sp_status = 11;
			smsc_error = 1;
			Log.write(Log.WARN,Log.MT_Message, result.retMessage);
		} 
		else 
		{	
			sp_status = 10;
			smsc_error = 0;
		}	


		sp_seq_no1 = seq_no/100;
		sp_block_no = seq_no%100;
			
		System.out.println("sp_gwid:" + sp_gwid);
		System.out.println("sp_seq_no1:" + sp_seq_no1);
		System.out.println("sp_block_no:" + sp_block_no);

		return messageDao.sms_update_send_queue_state(
			sp_gwid, 
			sp_seq_no1, 
			sp_block_no, 
			sp_smcmsg_id, 
			sp_status, 
			sp_code);
	}

	private static void padSendMsg()
	{
		//消息内容
		if(pkt.getAttribute(ATTR_CODE.Attr_Content))
		{
			int type = pkt.getAttrType();
			sendData.msg_contt = new String(pkt.getAttrOctets());
			System.out.println("------->");
			System.out.println("        " + sendData.msg_contt);
		}

		//发送序号
		sendData.sequ_no = sendData.rseq_no*100+sendData.block_no;

		//费率
		if(pkt.getAttribute(ATTR_CODE.Attr_Fee_Code))
		{
			int type = pkt.getAttrType();
			sendData.fee_code = new String(pkt.getAttrString());
			System.out.println("------->");
			System.out.println("        " + sendData.fee_code);
			if(Integer.parseInt(sendData.fee_code) <=0)
			{
				sendData.fee_code = "000010";
				System.out.println("modify ->");
				System.out.println("        " + sendData.fee_code);
			}
		}

		//mms_id
		if(pkt.getAttribute(ATTR_CODE.Attr_MMS_Id))
		{
			int type = pkt.getAttrType();
			sendData.mms_id = new String(pkt.getAttrString());
			System.out.println("------->");
			System.out.println("        " + sendData.mms_id);
		}

		if( debug_flag )
		{
			System.out.println(" ***%s最终数据%s***");
			System.out.println(" seq_no = " + sendData.sequ_no);
			System.out.println(" src = " + sendData.src);
			System.out.println(" src_mobile = " + sendData.src_mobile);
			System.out.println(" dest = " + sendData.dest);
			System.out.println(" mms_id = " + sendData.mms_id);
			System.out.println(" msg_level = "+ sendData.msg_level);
			System.out.println(" delivery = "+ sendData.delivery);
			System.out.println(" service_id = " + sendData.service_id);
			System.out.println(" msg_length = " + sendData.msg_length);
			System.out.println(" smgpsms_type = " + sendData.smgpsms_type);
			System.out.println(" iis_id = " + sendData.iis_id);
			System.out.println(" subscribe_id = " + sendData.subscribe_id);
			System.out.println(" request_id = " + sendData.request_id);
			System.out.println(" area_id = " + sendData.area_id);
			System.out.println(" op_code = " + sendData.op_code);
			System.out.println(" data_type = " +  sendData.data_type);
			System.out.println(" data_encode = " + sendData.data_encode);
			System.out.println(" msg_fmt = " + sendData.msg_fmt);
			System.out.println(" v_time = " + sendData.v_time);
			System.out.println(" a_time = " + sendData.a_time);
			System.out.println(" fee_user_type = " + sendData.fee_user_type);
			System.out.println(" tp_pid = " + sendData.tp_pid);
			System.out.println(" tp_udhi = " + sendData.tp_udhi);
			System.out.println(" fee_user_type = " + sendData.fee_user_type);
            System.out.println(" fee_terminal_id = " + sendData.fee_terminal_id);
 			System.out.println(" fee_type = " + sendData.fee_type);
            System.out.println(" fee_code = " + sendData.fee_code);
			System.out.println(" mt_flag = " + sendData.mt_flag);
		}		
	}
}