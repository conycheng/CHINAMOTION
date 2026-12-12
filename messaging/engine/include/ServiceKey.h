/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _ServiceKey
#define _ServiceKey

/***************************************
   每一个服务（Service）是通过该服务的
   RootSMP的短信格式唯一区别一个Service
 **************************************/  
class ServiceKey{
public:
   ServiceKey(){
   	memset(command,0x00,sizeof(command));
   	seperate =' ';
   	paramcounts = 0;
   }	
   
   ServiceKey(const ServiceKey & other){
   	memcpy(command,other.command,sizeof(command));
   	seperate = other.seperate;
   	paramcounts = other.paramcounts;
   }
   
   ServiceKey& operator = (const ServiceKey& other){
   	memcpy(command,other.command,sizeof(command));
   	seperate = other.seperate;
   	paramcounts = other.paramcounts;
        return *this;
   }

/* 
   ServiceKey& operator & (const ServiceKey& other){
   	memcpy(command,other.command,sizeof(command));
   	seperate = other.seperate;
   	paramcounts = other.paramcounts;
        return *this;
   }
*/
   bool operator ==(ServiceKey& other) {
   	if(command[0]=='\0' && other.command[0]=='\0')
   	    return false;
   	    
   	if(strncmp(command,other.command,sizeof(command)) == 0)
   	   if(seperate == other.seperate)
   	      if(paramcounts == other.paramcounts)
   	          return true;
   	          
   	return false;          
   }

   bool operator !=(ServiceKey& other) {
   	if(command[0]=='\0' && other.command[0]=='\0')
   	    return true;
   	       	
   	if(strncmp(command,other.command,sizeof(command)) != 0)
   	   return true;
   	   
   	if(seperate != other.seperate)
   	   return true;
   	   
   	if(paramcounts != other.paramcounts)
   	   return true;
   	          
   	return false;          
   } 
   
   bool operator < (ServiceKey& other) {   	
      	if(strncmp(command,other.command,sizeof(command)) < 0)
   	   return true;
   	   
   	if(seperate < other.seperate)
   	   return true;
   	   
   	if(paramcounts < other.paramcounts)
   	   return true;
   	          
   	return false;   
   }
   	
public:
   char   command[SM_LENGTH];
   char   seperate;
   int    paramcounts;
};

#endif
