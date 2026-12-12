/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/***********************************************
 *      
 **********************************************/

package com.cm.mms;

import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;

public class SMGPacket
{
	public SMGPacket()
	{
		msgBuffer  = new byte[MAX_PACKET_BUF_SIZE]; 
		attrBeginPos = new int[MAX_ATTR_COUNTS];    //
		currentPos = 0;	
		attrCounts = 0;
		Status = true;		//create ok
		ErrorCode = 0;
	}
	
	public SMGPacket(int mode){				
		msgBuffer  = new byte[MAX_PACKET_BUF_SIZE]; 
		attrBeginPos = new int[MAX_ATTR_COUNTS];    //
		for(int i=0;i<MAX_PACKET_BUF_SIZE;i++)
			msgBuffer[i] = 0;
		for(int i=0;i<MAX_ATTR_COUNTS;i++)
			attrBeginPos[i] = 0;
		currentPos = HEADER_LEN;	
		attrCounts = 0;	
		iPos = 0;
	}
	
	public void Clear()
	{   
		if(msgBuffer != null)
			for(int i=0;i<MAX_PACKET_BUF_SIZE;i++)
				msgBuffer[i] = 0;
		if(attrBeginPos != null)
			for(int i=0;i<MAX_ATTR_COUNTS;i++)
				attrBeginPos[i] = 0;

		currentPos = 0;//HEADER_LEN;	
		attrCounts = 0;
		iPos = 0;
	}
	
	public SMGPacket (byte[] pdata,int bufLen,int mode) 	//从读入的内容构造一个.//bufLen是实际长度
	{	
		msgBuffer  = new byte[MAX_PACKET_BUF_SIZE]; 
		attrBeginPos = new int[MAX_ATTR_COUNTS];    //
		currentPos = HEADER_LEN;	
		attrCounts = 0;
		Status = true;		//create ok
		ErrorCode = 0;

		int packetLength = 0;            //总长度
		
		packetLength = tool.Stream2Integer(pdata,0);

		if(packetLength != bufLen) {
			ErrorCode = 1;
			Status = false;		
		}
		
		//需要判断ntoh?
		int pos = HEADER_LEN;
		
		//得到属性个数，和各个属性在网络字节序的偏移位置
		short attrlen = 0;
		while(pos <= packetLength-3){
			attrBeginPos[attrCounts] = pos;
			attrlen = tool.Stream2Short(pdata,pos+1);
			pos += attrlen;
			attrCounts++;
			if(pos > packetLength){
				ErrorCode = 2;
				Status = false;		
			}
		}

		currentPos = pos;
		
		if(debugit.SHOW){
			tool.MOLOG("============ DELIVER 数据包 =============");
			tool.MOLOG("包长度  ：" + packetLength);
			tool.MOLOG("属性个数：" + attrCounts);
			for(int i=0;i<attrCounts;i++){
				tool.MOLOG("属性"+i+"的起始位置是：" + attrBeginPos[i]);

			}						
			tool.MOLOG("=========================================");
		}
	
		try{
			System.arraycopy(pdata,0,msgBuffer,0,bufLen);
		}catch(Exception e){	
			e.printStackTrace();
		}		
	}

	/**
	解析读入的数据，设置smgpacket的各个元素值
	0  成功
	>1 错误
	*/
	public int Parse(byte[] pdata,int bufLen){				  
		int packetLength = 0;            //总长度
		
		packetLength = tool.Stream2Integer(pdata,0);
		//需要判断ntoh?
		
		if(packetLength != bufLen)
			return 1;
		  
		int pos = HEADER_LEN;
		
		//得到属性个数，和各个属性在网络字节序的偏移位置
		while(pos <= packetLength-3){
			attrBeginPos[attrCounts] = pos;
			short attrlen = 0;
			attrlen = tool.Stream2Short(pdata,pos+1);
			pos += attrlen;
			if(pos > packetLength)
			   return 1;
			    
			attrCounts++;
		}
		//setPacketLength(packetLength);
		
		if(debugit.SHOW){
			tool.MOLOG("包长度  ：" + packetLength);
			tool.MOLOG("属性个数：" + attrCounts);
			for(int i=0;i<attrCounts;i++){
	//			System.out.println("属性"+i+"的起始位置是：" + attrBeginPos[i]);
				tool.MOLOG("属性"+i+"的起始位置是：" + attrBeginPos[i]);		
			}						
		}
		
		try{
			//System.arraycopy(pdata,0,tmp,0,bufLen);
			System.arraycopy(pdata,0,msgBuffer,0,bufLen);
		}catch(Exception e){
			e.printStackTrace();
		}		
		
		return 0;
	}

	/**
	解析读入的数据，设置smgpacket body的各个元素值
	0  成功
	>1 错误
	*/
	public int ParseBody(byte[] pdata){	
	
					  
		int i;
		try{
			//System.arraycopy(pdata,0,tmp,0,bufLen);
			//System.arraycopy(pdata,0,msgBuffer,0,pdata.length);
			//for(i=0;i<MAX_PACKET_BUF_SIZE;i++)
			//	msgBuffer[i] = 0;

			for(i=0;i<pdata.length;i++)
			{
				msgBuffer[i] = pdata[i];
	//			System.out.println(i + " " + pdata[i]);
			}
		}catch(Exception e){
			e.printStackTrace();
		}	
			
		int packetLength;            //总长度
		attrCounts = 0;
		
		packetLength = pdata.length;
		  
		int pos = 0;
		
		//得到属性个数，和各个属性在网络字节序的偏移位置
		while(pos <= packetLength-3){
			attrBeginPos[attrCounts] = pos;
			short attrlen = 0;
			attrlen = tool.Stream2Short(pdata,pos+1);
			pos += attrlen;
			if(pos > packetLength)
			   return 1;
			    
			attrCounts++;
		}
		//setPacketLength(packetLength);
		
		if(debugit.SHOW){
			tool.MOLOG("包长度  ：" + packetLength);
			tool.MOLOG("属性个数：" + attrCounts);
			for(i=0;i<attrCounts;i++)
			{
				tool.MOLOG("属性"+i+"的起始位置是：" + attrBeginPos[i]+"的类型是：    " + pdata[attrBeginPos[i]]);		
				
				getAttribute(pdata[attrBeginPos[i]]);//);
			}						
		}
		
		
		return 0;
	}
	/**
	*@param code ATTR_CODE
	*@param type ATTR_TYPE
	*@param pdata bytes[] value from inputStream
	*which must be omited while it's @datalen equals 0
	*/
	public boolean setAttribute(byte code,byte[] pdata){		
	    if(attrCounts >= MAX_ATTR_COUNTS)
			return false;
	    
		System.out.println(ATTR_CODE.getAttributeName(code));
		int len = pdata.length;
		
		System.out.println("Attr message len = " + len);
		if(len <=0) return false;
		
	    if(MAX_PACKET_BUF_SIZE < currentPos+len+3)  //超出m_buf的总长。
	    	return false;
	    
		msgBuffer[currentPos] = code;
		currentPos += 1;
				
		short attrLen = (short)((new Integer(len)).shortValue() + 3);
		//!!!!!!!tool.Short2Stream(msgBuffer,currentPos,attrLen);
		byte []allen = tool.Short2Stream(attrLen);
		msgBuffer[currentPos] = allen[0];
		msgBuffer[currentPos + 1] = allen[1];

		currentPos += 2;
		try{		
			System.arraycopy(pdata,0,msgBuffer,currentPos,len);
		}catch(Exception e){}
		currentPos += len;		
		
		System.out.println("Attr message len2 = " + currentPos);
		
		return true;
	}

	public int setAttribute(byte code,String s, int datalen){
		if(s == "" || s == null) return 1;
		byte sByte[] = s.getBytes();//tool.String2Stream(s);
		return setAttribute(code,sByte) == true?1:0;//,datalen);!!!!!!!!
	}
	
	/** 
	 * new added for DATETIME
	 */

	public int setAttribute(int code,Date s)
	{
		String d = sdf.format(s);
		byte sByte[] = tool.String2Stream(d);
		return setAttribute(code,sByte,sByte.length);
	}
	
	static SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMddHHmmss");

	public int setAttribute(int code,int value,int datalen){
		if(value<0) return 1;
		byte iByte[] = tool.Integer2Stream(value);		
		return setAttribute(code,iByte,datalen);
	}	

	public int setAttribute(int code,byte[] pdata, int datalen){
		if(pdata.length<=0) return 1;

		setErrorCode(0);
		setStatus(true);
		
	    if(attrCounts >= MAX_ATTR_COUNTS){
	    	setErrorCode(2);
	    	setStatus(false);	    	
			return 2;
		}
	    
	    //if(MAX_PACKET_BUF_SIZE < currentPos+datalen+3){  //超出m_buf的总长。
	    if(MAX_PACKET_BUF_SIZE < currentPos+pdata.length+3){  //超出m_buf的总长。
	    	setErrorCode(3);
	    	setStatus(false);	    	
			return 3;
	    }
	    
		//int attrType = attr_type.getAttrType(code);
	    byte attrCode = (byte)(new Integer(code).byteValue());
		msgBuffer[currentPos] = attrCode;
		currentPos += 1;
//System.out.println("after add attrCode ,currentPos = " + currentPos);
				
		int len = pdata.length;
		short attrLen = (short)((new Integer(len+3)).shortValue());
		byte tmp[] = new byte[2];
		tmp = tool.Short2Stream(attrLen);
		try{
			System.arraycopy(tmp,0,msgBuffer,currentPos,2);
		}catch(Exception e){}
		currentPos += 2;
		
		attrBeginPos[iPos] = currentPos -1 ;
		
//System.out.println("attrBeginPos[" + iPos + "] = " + attrBeginPos[iPos]);

//System.out.println("after add attrLength ,currentPos = " + currentPos);
		
		try{
			System.arraycopy(pdata,0,msgBuffer,currentPos,len);
		}catch(Exception e){}
		currentPos += len;				
				
		//tool.MTLOG(attr_code.getAttributeName(attrCode) + 
		//			" \t长度： " + len + 
		//			" \t起始位置： " + attrBeginPos[iPos] + 
		//			" \t包长度: " + currentPos
		//			);		
//System.out.println("after add attrValue ,currentPos = " + currentPos);
		iPos ++;
		attrCounts ++;

		return 0;
	}
		
	public void clearBuffer(){
		currentPos = 12;
		for(int i=0;i<MAX_PACKET_BUF_SIZE;i++){
			msgBuffer[i] = 0;
		}
	}
	
	public void setHeader(){
		tool.Integer2Stream(msgBuffer,0,currentPos);
		tool.Integer2Stream(msgBuffer,0,0);
		tool.Integer2Stream(msgBuffer,0,0);
	}

	//mode 1 SMDeliverAck Header
	//mode 2 SMSubmit	Header
	public void setHeader(MsgHeader msgHeader,int mode){
		if(mode==1){
			byte temp[] = new byte[4];
			temp = tool.Integer2Stream(msgHeader.getTotalLength());
			try{
				System.arraycopy(temp,0,msgBuffer,0,4);
			}catch(Exception e){}
			
			temp = tool.Integer2Stream(msgHeader.getMsgType());
			try{
				System.arraycopy(temp,0,msgBuffer,4,4);
			}catch(Exception e){}
			
			temp = tool.Integer2Stream(msgHeader.getSeqNo());
			try{
				System.arraycopy(temp,0,msgBuffer,8,4);
			}catch(Exception e){}
//			for(int i=0;i<12;i++)
	//			System.out.println("msgBuffer[" + i + "] = " + msgBuffer[i]);
		}else if(mode==2){
			byte temp[] = new byte[4];
			temp = tool.Integer2Stream(msgHeader.getTotalLength());
			try{
				System.arraycopy(temp,0,msgBuffer,0,4);
			}catch(Exception e){}
			
			temp = tool.Integer2Stream(msgHeader.getMsgType());
			try{
				System.arraycopy(temp,0,msgBuffer,4,4);
			}catch(Exception e){}
			
			temp = tool.Integer2Stream(msgHeader.getSeqNo());
			try{
				System.arraycopy(temp,0,msgBuffer,8,4);
			}catch(Exception e){}			
//			for(int i=0;i<12;i++)
	//			System.out.println("msgBuffer[" + i + "] = " + msgBuffer[i]);
		}
	}

	public boolean isAttributeExist(byte code){
	    for (int i=0; i<attrCounts; i++) {
	    	if (msgBuffer[ attrBeginPos[i] ] == code)
	    	     return true;
	    }	
	    
	    return false;
	}
    
	public int getPacketLength(){
		return currentPos;
	}
	
	public void setPacketLength(int iLen){
		currentPos = iLen;
	}
	
	public void setAttrCounts(int attrCounts){
		this.attrCounts = attrCounts;
	}
		
	public int getAttrCounts(){
		return attrCounts;
	}
	
	public void setMsgBuffer(byte[] msgBuffer)
	{
		this.msgBuffer = msgBuffer;
	}
   
	public byte[] getMsgBuffer() 
	{
		return msgBuffer; 
	} 
	
	public void setAttrBeginPos(int[] attrBeginPos){
		this.attrBeginPos = attrBeginPos;
	}
	
	public int[] getAttrBeginPos(){
		return attrBeginPos;
	}
	
	public void setStatus(boolean Status){
		this.Status = Status;
	}
	
	public boolean getStatus(){
		return Status;
	}
	
	public void setErrorCode(int ErrorCode){
		this.ErrorCode = ErrorCode;
	}
	
	public int getErrorCode(){
		return ErrorCode;
	}

	public static final int MAX_PACKET_BUF_SIZE = 1024*8;	//存放上行数据的缓冲区
	public static final int MAX_ATTR_COUNTS = 100;          //最大属性个数
	public static final int MAX_ATTR_CODE = 80;
	public static final int HEADER_LEN = 12;
	public static final int OCTET_LEN   =  1;
	public static final int SHORT_LEN   =  2;	
	public static final int TIME_LEN    = 14;	
	public static final String TIME_FORMAT = "YYYYMMDDhhmmss";
	
	public byte[] msgBuffer;

	private int currentPos = 0;
	private int attrCounts = 0;
	private int[] attrBeginPos;
	
	private int MsgType ;
	private int SeqNo;
	private boolean Status = false;
	private int ErrorCode = 0;		//构造出错的返回值
	private int mode;
	private static int iPos = 0;
	
	ATTR_CODE attr_code;
	ATTR_TYPE attr_type;
	DebugIT debugit;
	TOOL tool;

	private byte	attr_byte;
	private int		attr_int;
	private short	attr_short;
	private String	attr_string;
	private byte[]	attr_octets;

	public byte getAttrByte(){return attr_byte;}
	public int getAttrInt(){return attr_int;}
	public short getAttrShort(){return attr_short;}
	public String getAttrString(){return attr_string;}
	public byte[] getAttrOctets(){return attr_octets;}

	public int getAttrType(){return m_iAttrType;}
	private int m_iAttrType;

	boolean getAttribute(byte code)
	{
		m_iAttrType = ATTR_TYPE.SMG_NODEF;

//		System.out.println("attr_count = " + attrCounts
//		 + "code=" + code );

		for (int i=0; i<attrCounts; i++) 
	    {
	//		System.out.println("Buffer = " + msgBuffer[attrBeginPos[i]]);
	
	    	if (msgBuffer[attrBeginPos[i]] == code)
	    	{
	            m_iAttrType = ATTR_TYPE.getAttrType(code); 

		//		System.out.println("attr_type = " + m_iAttrType);

	    	    if(m_iAttrType == ATTR_TYPE.SMG_NODEF)
	    	    	return false;				
				
	            short attr_len = 0;
	   			attr_len = tool.Stream2Short(msgBuffer,attrBeginPos[i]+1);
	    	    
				int len = attr_len-3; //return len(数据的长度,不包含len,type.).
	    	    
		//		System.out.println("len = " + len);

				if(len <= 0) 
					return false;
	    	    
    	    	byte attrvalue[] = new byte[len];
    	    	attrvalue = tool.Stream2Content(msgBuffer,attrBeginPos[i]+1);

				if(m_iAttrType == ATTR_TYPE.SMG_OCTET)
				{
					attr_byte = attrvalue[0];
					System.out.println("属性"+i+"数值:         " + attr_byte);
				}
				else if(m_iAttrType == ATTR_TYPE.SMG_STRING)
				{
					byte []s = new byte[len];
    	    		for(int j=0;j<len;j++)
						s[j] += attrvalue[j];
					attr_string = new String(s);   	    	
					System.out.println("属性"+i+"数值:         " + attr_string);
				}
				else if(m_iAttrType == ATTR_TYPE.SMG_SHORT)
				{
					attr_short = tool.Stream2Short(attrvalue,0);
					System.out.println("属性"+i+"数值:         " + attr_short);
				}
				else if(m_iAttrType == ATTR_TYPE.SMG_INTEGER)
				{
					attr_int = tool.Stream2Integer(attrvalue,0,4);
					System.out.println("属性"+i+"数值:         " + attr_int);
				}
				else if(m_iAttrType == ATTR_TYPE.SMG_OCTETS)
				{
					if(attr_octets == null)
						attr_octets = new byte[len];
					attr_octets = attrvalue;
					System.out.println("属性"+i+"数值:         " + attr_octets);
				}

    	    	return true;
	    	} //if.
	    } //for.
		return false;
	}
}
