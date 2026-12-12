/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// ComZone.cpp: implementation of the CComZone class.
//
//////////////////////////////////////////////////////////////////////

#include "ComZoneBase.h"

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

struct sembuf
CComZoneBase::p = { 0, -1, SEM_UNDO };
struct sembuf
CComZoneBase::v = { 0, 1, SEM_UNDO };


CComZoneBase::CComZoneBase ()
{
}

CComZoneBase::~CComZoneBase ()
{

}
