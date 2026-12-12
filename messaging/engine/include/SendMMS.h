/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SENDMMS_H
#define _SENDMMS_H

/**
 * add Variables:
 *             m_strMMS_ID;
 * to support MMS Application
 * modified by zhst 2003/11/18
 */

/*************************************************
    发送短信元素，要发送的东西
   1）可能是字符常量。
   2）也可能是变量，从系统变量中取。
**************************************************/
#define MAX_PARAM_COUNTS   10

class CSendMMS : public CSME
{
public:
   static const EVENT onOK = 0;
   static const EVENT onERROR = 1;
   	
public:
   CSendMMS();
   CSendMMS(SMEID smeid,CVarHouse* pVars);
   virtual ~CSendMMS();
   
public: //XPL使用方法   
   static int  getEvtList(SMEEVT_ITEM evtlist[]);
   void setContent(String &strContent); 
   void setDecode(String &strPreCode); 
   void setToMobile(String &strToMobile);
   void setMMS_ID(const String &strMMS_ID); 
   void debug();
   
public: //FDL使用方法
   EVENT toDo();
   
private:   
   String m_strToMobile;
   String m_strContent;
   String m_strPreCode;
   String m_strMMS_ID;
   
   CVarHouse* m_pVars;  

private:
   EVENT fetchMMS_ID(String&); 
};

#endif
