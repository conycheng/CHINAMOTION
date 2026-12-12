// Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
//
// stdafx.h : include file for standard system include files,
// or project specific include files that are used frequently, but
// are changed infrequently
//

#pragma once

#define __SERVER_SIDE__
#define _WIN32_WINNT 0x0500		//nt2k is required, iocomp is easier with it =)
#define WIN32_LEAN_AND_MEAN		// Exclude rarely-used stuff from Windows headers

#include <iostream>
#include <tchar.h>

#include <winsock2.h>
#include <windows.h>
#include <Mswsock.h>

#include "../DtLibrary/DtIncludes.h"
#include "../DtLibrary/dtlocker.h"
#include "../DtLibrary/dtexception.h"
#include "ChatErrors.h"

