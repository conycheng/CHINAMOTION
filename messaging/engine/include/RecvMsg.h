/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _RECVMSG_H
#define _RECVMSG_H

/*************************************************
  接收短信元素.接收到的东西放在系统变量
**************************************************/

class CRecvMsg : public CSME
{
public:
   static const EVENT onOK = 0;
   static const EVENT onERROR = 1;
   static const int MAX_PARAM_COUNTS = SM_LENGTH; 

public:
   CRecvMsg();
   CRecvMsg(SMEID smeid,CVarHouse* pVars);
   virtual ~CRecvMsg();
   
public: //XPL使用方法
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void setMsgFormat(String strCmd,char chSeperate,UINT nParamCounts,Bool bSensibility=false);
   void setParam(int index,String strParamName, String strParamType);
   void setRelay(String strRelayIP="", int nRelayPort=0);
   void debug();
   
public: //FDL使用方法
   EVENT toDo();

public:  //Runtime使用的方法
   void   TransferMsg(CSMGPacket &pkt);
     
private:
   String m_strCmd;
   char   m_chSeperate;
   UINT   m_nParamCounts;
   String m_strParamArray[MAX_PARAM_COUNTS];  
   String m_strTypeArray[MAX_PARAM_COUNTS]; 
   Bool   m_bSensibility;
   
   CSMGPacket m_pkt;  //存放短信数据包.
   
   CVarHouse* m_pVars;
   
//转发包增加的函数和变量 2003-09-04 curber.   
   Bool  Connect();
   void  Close();
   Bool  SendPkt(char *sendbuf, int len);
   int   RecvPkt(char *recvbuf, int len);
   String  m_strRelayIP; 
   int     m_nRelayPort;
   int     m_hSocket;
//end   
};

#endif
