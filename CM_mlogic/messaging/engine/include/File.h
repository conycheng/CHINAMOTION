/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _FILE_H
#define _FILE_H
/***********************************
     File元素对象
 ***********************************/
class CFile : public CSME 
{
public:
   static const int onOK = 0;
   static const int onERROR = 1;
   
public:
   CFile();
   CFile(SMEID smeid, CVarHouse* pVars);
   virtual ~CFile();
     	
public: //XPL方法
   static int    getEvtList(SMEEVT_ITEM evtlist[]);
   void   setFileName(String& filename);
   void   setToVarName(String& varname);
   void   setEncode(String& code);
   void   debug();


public: //FDL方法
   EVENT  toDo();

private:
   String m_fileName;
   String m_varName;
   String m_preCode;
   
   CVarHouse* m_pVars;

};	

#endif
