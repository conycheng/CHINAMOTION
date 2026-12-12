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
 *         Modify: 修改，如果“传统”精确匹配未成功，尝试”regex“匹配
 *                 2002-12-18 by curber
 *
 *****************************************************************/
 #include "../include/inc.h"
#include "../include/base.h"
#include "../include/Date.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"

#include "../include/SMPFlow.h"

extern "C" {
#include <regex.h>	
}
/************************************
  SMP流程描述数据结构类。
  cursmpid   msg   nextsmpid
  --------------------------
  0          ""    smp_a      <-----BEGIN.  
  smp_a     "xx"   smp_b
  smp_b     "xx"   smp_c
  smp_c      ""    0          <-----END.
  --------------------------
*************************************/

CSMPFlow::CSMPFlow()
{
    memset(m_flowData,0x00,sizeof(m_flowData));
}	
CSMPFlow::~CSMPFlow()
{
//    SCR("~CSMPFlow()");
	
}	

//XPL使用方法
void CSMPFlow::addItem(int index,SMPFLOW_ITEM* pItem)
{
   memcpy(&m_flowData[index],pItem,sizeof(SMPFLOW_ITEM));
}
	
void CSMPFlow::delItem(int index)
{
   memset(&m_flowData[index],0x00,sizeof(SMPFLOW_ITEM));	
}	

//FDL使用方法
SMPID CSMPFlow::getFirstSMPID()
{
  //cursmpid msg nextsmpid
  //0        ""     xx
  //表示是入口。
  Bool found = false;
  int i = 0;
  for(i=0; i<MAX_ITEM; i++){
      if(m_flowData[i].cursmpid ==0 
        && m_flowData[i].msg[0] == '\0'
        && m_flowData[i].nextsmpid != 0)
      {
      	  found = true;
          break;
      }
  } 
     
  if(!found)          
     return 0; //没有入口.
     
  return m_flowData[i].nextsmpid;        	
}
	
SMPID CSMPFlow::getNextSMPID(SMPID cursmpid,String &msg)
{
  Bool found = false;
  int i = 0;
  for(i=0; i<MAX_ITEM; i++){
      if(m_flowData[i].cursmpid == cursmpid && msg == m_flowData[i].msg){
      	  found = true;
          break;
      }
  }    

//2002-12-18：修改，如果“传统”精确匹配未成功，尝试”regex“匹配
  if(!found){
//=============add=====================
	  for(i=0; i<MAX_ITEM; i++){
	      if(m_flowData[i].cursmpid == cursmpid){
	      	  regex_t comp_buf;
	      	  int err = regcomp(&comp_buf, m_flowData[i].msg, REG_EXTENDED);  
	      	  if(err){
	      	  	 return 0;
	      	  }
      	      regmatch_t subs[10]; /* store matched string position */  
			  err = regexec (&comp_buf, msg.c_str(), 10, subs, 0); 
			  regfree(&comp_buf);
			  if(err == REG_NOMATCH){
			  	 return 0;
			  }			  			  			  	      	  
	      	  return m_flowData[i].nextsmpid; 	          
	      }
	  } 	
//=============end=====================
     return 0; //没有下一个SMP.   	
  }
         
  return m_flowData[i].nextsmpid; 
}
	
SMPID CSMPFlow::getEndSMPID()
{
  Bool found = false;
  int i = 0;
  for(i=0; i<MAX_ITEM; i++){
      if(m_flowData[i].cursmpid != 0 
         && m_flowData[i].msg[0] == '\0'
         && m_flowData[i].nextsmpid == 0){
      	  found = true;
          break;
      }
  }    
  if(!found)          
     return 0; //没有最后一个SMP.   	
         
  return m_flowData[i].cursmpid;    
}
	
void CSMPFlow::PrintFlow()
{
   int i=0;	
   for(i=0; i<MAX_ITEM; i++){
      if(m_flowData[i].cursmpid==0 && m_flowData[i].msg[0]=='\0' && m_flowData[i].nextsmpid==0)
         continue;		
      else
         printf("SMPFLOW[%05d]:cursmpid:%d,msg:%s,nextsmpid:%d\n",
                      i,m_flowData[i].cursmpid,m_flowData[i].msg,m_flowData[i].nextsmpid);
   }
   
}	

	
