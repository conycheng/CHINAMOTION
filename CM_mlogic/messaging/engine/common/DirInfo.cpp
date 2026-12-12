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

extern "C" {
#include <sys/stat.h>
#include <sys/types.h>
#include <unistd.h>
#include <dirent.h>
}

#include "../include/DirInfo.h"


/*************************************
     列举目录下的所有文件.
 ************************************/
     	
CDirInfo::CDirInfo()
{
   m_pDir = 0;	
   m_pDirent = 0;
}	

CDirInfo::CDirInfo(String path)
{
   m_pDir = 0;	
   m_pDirent = 0;	
   m_strPath = path;
   m_pDir = opendir(m_strPath.c_str());   
   
}	
   
String& CDirInfo::enumFile(String suffix)
{
   if(m_pDir == 0)
      return "";
 
   struct stat statbuf;  
   while(1){
      m_pDirent = readdir(m_pDir);
      if(m_pDirent == 0)
          return ""
      //判断是否是文件
      stat(m_pDirent->d_name,&statbuf);
      if(statbuf.st_mode & S_ISREG){
      	 //判定是否是suffix文件后缀名.
      	 String filename = direntp->d_name;
      	 int posi = 0;
      	 if((posi = filename.find_last_of('.')) == -1)
      	    continue;
      	 
      	 String tmpsuffix = filename.substr(posi+1);
      	 
      	 if(tmpsuffix != suffix)
      	    continue;
      	 
      	 return filename;      	    
      }	  
                       
   }// end while(1).	      	
}	
