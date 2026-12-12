/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SENDMSG_H
#define _SENDMSG_H

/*************************************************
    发送短信元素，要发送的东西
   1）可能是字符常量。
   2）也可能是变量，从系统变量中取。
**************************************************/
#define MAX_PARAM_COUNTS   10

class CSendMsg : public CSME
{
public:
   static const EVENT onOK = 0;
   static const EVENT onERROR = 1;
   	
public:
   CSendMsg();
   CSendMsg(SMEID smeid,CVarHouse* pVars);
   virtual ~CSendMsg();
   
public: //XPL使用方法   
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void setContent(String &strContent); 
   void setDecode(String &strPreCode); 
   void setToMobile(String &strToMobile); 
   void debug();
   
public: //FDL使用方法
   EVENT toDo();
   
private:   
   String m_strToMobile;
   String m_strContent;
   String m_strPreCode;
   
   CVarHouse* m_pVars;
   
};

#endif
