/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SME_H
#define _SME_H

/**************************************************
   SME基类，所有短信模板元素都继承SME基类
 **************************************************/

class CSME
{
protected:
   CSME();
   CSME(SMETYPE smetype,SMEID smeid);
   
public:   
   virtual ~CSME();
   
public:   
   virtual void    debug();
   virtual EVENT   toDo();

   
   SMETYPE         getType();
   SMEID           getID();
   
   void            setSMELog(CDbgLog *pLog);
   
protected:
   CDbgLog* m_pLog;
   
private:  
   SMETYPE  m_nSMETYPE;
   SMEID    m_nSMEID;
   
};

#endif
