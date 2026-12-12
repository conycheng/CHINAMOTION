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
#include "../include/Date.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/SMGPacket.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"

#include "../include/SMEFlow.h"
#include "../include/SMESet.h"
#include "../include/CommBridge.h"
#include "../include/SMP.h"
#include "../include/SMPSet.h"

/*********************************************
    一个SMP内所有的SMP对象管理类。
**********************************************/

CSMPSet::CSMPSet()
{
   m_nCounts = 0;
   m_smpidList = new SMPID[MAX_COUNTS];	
   memset(m_smpidList,0x00,sizeof(SMPID)*MAX_COUNTS);
}
	
CSMPSet::~CSMPSet()
{//要删除所有的SMP
   //LOG("~CSMPSet()");
   SMPHashtable::iterator pi;
   pi = m_SmpHash.begin();
   while(pi != m_SmpHash.end()){
   	delete (*pi).second;   	
   	pi++;   	
   }
   m_SmpHash.clear(); 
   m_nCounts = 0;
   
   delete [] m_smpidList;	
}	

//XPL使用的方法
Bool CSMPSet::addSMP(SMPID smpid,PCSMP  pSmp)
{
   if(m_nCounts >= MAX_COUNTS)
      return false;
   
   SMPHashtable::iterator pi;
   pi = m_SmpHash.find(smpid);
   if(pi != m_SmpHash.end()){ //found.
      return false;
   }
      
   m_SmpHash.insert(make_pair(smpid,pSmp));
   m_smpidList[m_nCounts] = smpid;
   m_nCounts++;
   return true;
}
	
Bool CSMPSet::delSMP(SMPID smpid)
{
   SMPHashtable::iterator pi;
   pi = m_SmpHash.find(smpid);
   if(pi != m_SmpHash.end()){ //found.
   	delete (*pi).second;
   	m_SmpHash.erase(pi);    	
   	m_nCounts--;	
   	for(int i=0; i<MAX_COUNTS; i++)
            if(m_smpidList[m_nCounts] == smpid)
                 m_smpidList[m_nCounts] = 0;
                 
   	return true;  
   }
             
   return false;
}	
        
//FDL使用的方法
Bool CSMPSet::getSMP(SMPID smpid,PCSMP &pSmp)
{
   SMPHashtable::iterator pi;
   pi = m_SmpHash.find(smpid);
   if(pi != m_SmpHash.end()){ //found.
   	pSmp = (*pi).second;
   	return true;  	
   }
   
   return false;	
}	
      
Bool CSMPSet::getSMP(PCSMP &pSmp)
{
   SMPHashtable::iterator pi;
   pi = m_SmpHash.begin();
   if(pi != m_SmpHash.end()){  //取第一个。但只有一个SMP的时候使用.
   	pSmp = (*pi).second;
   	return true;  	
   }
   
   return false;	
}	

Bool CSMPSet::listSMP(int index,PCSMP &pSmp)
{
   if(index > MAX_COUNTS)
      return false;
      	
   SMPID smpid = m_smpidList[index];
   if(smpid <= 0)
      return false;
      
   SMPHashtable::iterator pi;
   pi = m_SmpHash.find(smpid);
   if(pi != m_SmpHash.end()){ //found.
   	pSmp =  (*pi).second;                 
   	return true;  
   }
             
   return false;   	
}	
