/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Short Middleware
 *     Code: curber.     Date: 2002-06-27.
 *     Note
 *         Modify:
 *
 *****************************************************************/
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/CommBridge.h"

void main(){
   bool bRtn;
   COMMZONE* pZone = 0;
   CCommBridge bridge(0);
   
   bRtn = bridge.Lock();
   if(bRtn == false)
      cout << "Lock Fail!" << endl;
      
   cout << "Lock: Success"  << endl;

   bRtn = bridge.getCommZone(pZone);
   if(bRtn == true){
   	cout << "getCommZone OK" << endl;
   	bridge.dispCommZone();            	
   }
   
     
   bRtn = bridge.Unlock();
   cout << "Unlock:" << bRtn << endl;

}




