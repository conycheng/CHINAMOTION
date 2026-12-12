/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/ServiceKey.h"

bool ServiceKey::operator ==(ServiceKey& other)
{
   	if(command[0]=='\0' && other.command[0]=='\0')
   	    return false;
   	    
   	//////////////////////////////////////////////////////
   	if(strncmp(command,other.command,sizeof(command)) == 0)
   	   if(paramcounts==0 && other.paramcounts==0)
   	   		return true;
	//////////////////////////////////////////////////////       	   		
	
    if(strncmp(command,other.command,sizeof(command)) == 0)       	   		
    	if(seperate == other.seperate)
#ifdef ENABLE_PARAMCOUNTS   	   
   	      if(paramcounts == other.paramcounts)
#endif   	      
   	          return true;

   	          
   	return false;   	
}

bool ServiceKey::operator !=(ServiceKey& other)
{
   	if(command[0]=='\0' && other.command[0]=='\0')
   	    return true;
   	    
   	//////////////////////////////////////////////////////    
    if(strncmp(command,other.command,sizeof(command)) == 0)
       	if(paramcounts==0 && other.paramcounts==0)
   	   		return false;
    //////////////////////////////////////////////////////
    
   	if(strncmp(command,other.command,sizeof(command)) != 0)
   	   return true;
   	   
   	if(seperate != other.seperate)
   	   return true;
   	      	   
#ifdef ENABLE_PARAMCOUNTS   	   
   	if(paramcounts != other.paramcounts)
   	   return true;
#endif   	   
   	          
   	return false;    	
}

bool ServiceKey::operator < (ServiceKey& other)
{
    if(strncmp(command,other.command,sizeof(command)) < 0)
   	   return true;
   	   
   	if(seperate < other.seperate)
   	   return true;

#ifdef ENABLE_PARAMCOUNTS   	      	   
   	if(paramcounts < other.paramcounts)
   	   return true;
#endif   	   
   	          
   	return false;   	
}	