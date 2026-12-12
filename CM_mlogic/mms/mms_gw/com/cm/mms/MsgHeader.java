/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
package com.cm.mms;

public class MsgHeader
{
	public MsgHeader(int TotalLength,int MsgType,int SeqNo)
	{
		this.TotalLength = TotalLength;
		this.MsgType = MsgType;
		this.SeqNo = SeqNo;
	}
	
	public MsgHeader (byte[] pdata,int mode)
	{
		Status = true;
		ErrorCode = 0;
		int msglen  = tool.Stream2Integer(pdata,0);
		int msgtype = tool.Stream2Integer(pdata,4);
		int seqno   = tool.Stream2Integer(pdata,8);
		if(msglen <12){
			ErrorCode = 1;
			Status = false;
		}
		if(msgtype <0){
			ErrorCode = 2;
			Status = false;
		}
		if(seqno  <0 ){
			ErrorCode = 3;
			Status = false;
		}			
				
		this.TotalLength = msglen;
		this.MsgType = msgtype;
		this.SeqNo = seqno;
		if(debugit.SHOW){
			if(mode==1){           //MO
				tool.MOLOG("=== Deliver Message Header ===");
				tool.MOLOG("MsgHeader.TotalLength = " + TotalLength);
				tool.MOLOG("MsgHeader.MsgType = " + MsgType);
				tool.MOLOG("MsgHeader.SeqNo = " + SeqNo);
				tool.MOLOG("MsgHeader.ErrorCode = " + ErrorCode);
				tool.MOLOG("==============================\n");
			}else if(mode==2){                 //MT
				tool.MTLOG("=== Submit ACK Message Header ===");
				tool.MTLOG("MsgHeader.TotalLength = " + TotalLength);
				tool.MTLOG("MsgHeader.MsgType = " + MsgType);
				tool.MTLOG("MsgHeader.SeqNo = " + SeqNo);
				tool.MTLOG("MsgHeader.ErrorCode = " + ErrorCode);
				tool.MTLOG("=================================\n");
			}else if(mode==3){         //模拟接收游戏submit数据
				tool.GameLOG("=== Submit Message Header ===");
				tool.GameLOG("MsgHeader.TotalLength = " + TotalLength);
				tool.GameLOG("MsgHeader.MsgType = " + MsgType);
				tool.GameLOG("MsgHeader.SeqNo = " + SeqNo);
				tool.GameLOG("MsgHeader.ErrorCode = " + ErrorCode);
				tool.GameLOG("=============================");
			}
		}
	}

	public void setTotalLength(int TotalLength){
		this.TotalLength = TotalLength;
	}
	
	public void setMsgType(int MsgType){
		this.MsgType = MsgType;
	}
	
	public void setSeqNo(int SeqNo)
	{
		this.SeqNo = SeqNo;
	}
	
	public int getTotalLength()
	{
		return this.TotalLength;
	}
	
	public int getMsgType(){
		return this.MsgType;
	}
	
	public int getSeqNo(){
		return this.SeqNo;
	}
	
	public void setStatus(boolean Status)
	{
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

	public void DEBUG()
	{
		System.out.println("========= Message Header =========");
		System.out.println("TotalLength	= " + TotalLength);
		System.out.println("MsgType  	= " + MsgType);
		System.out.println("SeqNo 		= " + SeqNo);		
		System.out.println("==============================\n");
		if(!Status){
			System.out.println("create MsgHeader Error ... ErrorCode = " + ErrorCode);
		}		
	}
	TOOL tool;
	DebugIT debugit;
	private int TotalLength;
	private int MsgType;
	private int SeqNo;
	private boolean Status = true;
	private int ErrorCode = 0;	

}
