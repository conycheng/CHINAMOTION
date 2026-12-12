/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// Logger.cpp: implementation of the CLogger class.
//
//////////////////////////////////////////////////////////////////////


#include "Logger.h"
#include<iostream>
//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CLogger::CLogger ()
{

}

CLogger::~CLogger ()
{

}
void
CLogger::Log (string strLog)
{
  cout << strLog << endl;
}

void
CLogger::Debug (std::string strDebug)
{
  cout << strDebug << endl;
}
