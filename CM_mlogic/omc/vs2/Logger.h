/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// Logger.h: interface for the CLogger class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_LOGGER_H__2B0ADA00_5EBD_4A83_BADF_5001884DC4B2__INCLUDED_)
#define AFX_LOGGER_H__2B0ADA00_5EBD_4A83_BADF_5001884DC4B2__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000
#include <string>
class CLogger  
{
public:
	CLogger();
	virtual ~CLogger();
public:
	static void Log(std::string strLog);
	static void Debug(std::string strDebug);
};

#endif // !defined(AFX_LOGGER_H__2B0ADA00_5EBD_4A83_BADF_5001884DC4B2__INCLUDED_)
