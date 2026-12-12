/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _COMMBRIDGE_H
#define _COMMBRIDGE_H

extern "C" {
#include <sys/types.h>
#include <sys/ipc.h>
#include <sys/sem.h>
}

#include "CommZone.h"

class CCommBridge
{
public:
    CCommBridge();
    CCommBridge(int no);
    virtual ~CCommBridge();
    
    //void  attachTo(int no) { m_No = no; }
public:
    Bool  Lock();   //¼ÏËø,³¢ÊÔtimes´Î.                      //step 1
    
    Bool  getCommZone(PCOMMZONE &pCommZone);                 //step 2..n
    Bool  freeCommZone(PCOMMZONE pCommZone);       
    Bool  clearCommZone();    
    Bool  setSMEID(SMPID smpid,SMEID smeid);
    Bool  setSMPQueueSize(SMPID smpid,long size);
    Bool  setServiceStartTime();
    Bool  setServiceState(ServiceState state);
    Bool  setHeartBeat();
    Bool  setCmdFlag(CmdFlag cmdFlag);
    Bool  increaseHandledMsg();    
    Bool  increaseRejMsg();
    Bool  clearUseFlag();
    void  dispCommZone();
    
    Bool  Unlock();          //½â¿ªËø                        //last step
  
private:    
    int      m_No;
    void*    m_pMem;
    Bool     m_bLocked;

};	

#endif
