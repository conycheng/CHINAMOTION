/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _DIRINFO_H
#define _DIRINFO_H

/*************************************
     列举目录下的所有文件.
 ************************************/
class  CDirInfo{    	
public:
   CDirInfo();
   CDirInfo(String path);
   
public:
   String& enumFile(int order);
   
private:
   String         m_strPath;
   DIR           *m_pDir;
   struct dirent *m_pDirent;

}

#endif
