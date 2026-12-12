# Microsoft Developer Studio Project File - Name="Go32DLL" - Package Owner=<4>
# Microsoft Developer Studio Generated Build File, Format Version 6.00
# ** DO NOT EDIT **

# TARGTYPE "Win32 (x86) Dynamic-Link Library" 0x0102

CFG=Go32DLL - Win32 Debug
!MESSAGE This is not a valid makefile. To build this project using NMAKE,
!MESSAGE use the Export Makefile command and run
!MESSAGE 
!MESSAGE NMAKE /f "Go32DLL.mak".
!MESSAGE 
!MESSAGE You can specify a configuration when running NMAKE
!MESSAGE by defining the macro CFG on the command line. For example:
!MESSAGE 
!MESSAGE NMAKE /f "Go32DLL.mak" CFG="Go32DLL - Win32 Debug"
!MESSAGE 
!MESSAGE Possible choices for configuration are:
!MESSAGE 
!MESSAGE "Go32DLL - Win32 Release" (based on "Win32 (x86) Dynamic-Link Library")
!MESSAGE "Go32DLL - Win32 Debug" (based on "Win32 (x86) Dynamic-Link Library")
!MESSAGE 

# Begin Project
# PROP AllowPerConfigDependencies 0
# PROP Scc_ProjName ""
# PROP Scc_LocalPath ""
CPP=cl.exe
MTL=midl.exe
RSC=rc.exe

!IF  "$(CFG)" == "Go32DLL - Win32 Release"

# PROP BASE Use_MFC 6
# PROP BASE Use_Debug_Libraries 0
# PROP BASE Output_Dir "Release"
# PROP BASE Intermediate_Dir "Release"
# PROP BASE Target_Dir ""
# PROP Use_MFC 6
# PROP Use_Debug_Libraries 0
# PROP Output_Dir "Release"
# PROP Intermediate_Dir "Release"
# PROP Ignore_Export_Lib 0
# PROP Target_Dir ""
# ADD BASE CPP /nologo /MD /W3 /GX /O2 /D "WIN32" /D "NDEBUG" /D "_WINDOWS" /D "_WINDLL" /D "_AFXDLL" /Yu"stdafx.h" /FD /c
# ADD CPP /nologo /MD /W3 /GX /O2 /I "../../include" /D "WIN32" /D "NDEBUG" /D "_WINDOWS" /D "_WINDLL" /D "_AFXDLL" /D "_AFXEXT" /D "_GOBUILDDLL" /YX"GoStdafx.h" /FD /c
# ADD BASE MTL /nologo /D "NDEBUG" /mktyplib203 /o "NUL" /win32
# ADD MTL /nologo /D "NDEBUG" /mktyplib203 /o "NUL" /win32
# ADD BASE RSC /l 0x813 /d "NDEBUG" /d "_AFXDLL"
# ADD RSC /l 0x813 /d "NDEBUG" /d "_AFXDLL"
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LINK32=link.exe
# ADD BASE LINK32 /nologo /subsystem:windows /dll /machine:I386
# ADD LINK32 /nologo /subsystem:windows /dll /machine:I386 /libpath:"../"

!ELSEIF  "$(CFG)" == "Go32DLL - Win32 Debug"

# PROP BASE Use_MFC 6
# PROP BASE Use_Debug_Libraries 1
# PROP BASE Output_Dir "Debug"
# PROP BASE Intermediate_Dir "Debug"
# PROP BASE Target_Dir ""
# PROP Use_MFC 6
# PROP Use_Debug_Libraries 1
# PROP Output_Dir "Debug"
# PROP Intermediate_Dir "Debug"
# PROP Ignore_Export_Lib 0
# PROP Target_Dir ""
# ADD BASE CPP /nologo /MDd /W3 /Gm /GX /Zi /Od /D "WIN32" /D "_DEBUG" /D "_WINDOWS" /D "_WINDLL" /D "_AFXDLL" /Yu"stdafx.h" /FD /c
# ADD CPP /nologo /MDd /W3 /Gm /GX /ZI /Od /I "../../include" /D "WIN32" /D "_DEBUG" /D "_WINDOWS" /D "_WINDLL" /D "_AFXDLL" /D "_AFXEXT" /D "_GOBUILDDLL" /FR /YX"GoStdAfx.h" /FD /c
# ADD BASE MTL /nologo /D "_DEBUG" /mktyplib203 /o "NUL" /win32
# ADD MTL /nologo /D "_DEBUG" /mktyplib203 /o "NUL" /win32
# ADD BASE RSC /l 0x813 /d "_DEBUG" /d "_AFXDLL"
# ADD RSC /l 0x813 /d "_DEBUG" /d "_AFXDLL"
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LINK32=link.exe
# ADD BASE LINK32 /nologo /subsystem:windows /dll /debug /machine:I386 /pdbtype:sept
# ADD LINK32 /nologo /subsystem:windows /dll /debug /machine:I386 /pdbtype:sept /libpath:"../"

!ENDIF 

# Begin Target

# Name "Go32DLL - Win32 Release"
# Name "Go32DLL - Win32 Debug"
# Begin Group "Source Files"

# PROP Default_Filter "cpp;c;cxx;rc;def;r;odl;idl;hpj;bat"
# Begin Source File

SOURCE=.\Go32DLL.cpp
# End Source File
# Begin Source File

SOURCE=.\Go32DLL.def
# End Source File
# Begin Source File

SOURCE=.\Go32DLL.rc
# End Source File
# Begin Source File

SOURCE=..\..\source\Go3drect.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Goanchor.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\GOAPP.CPP
# End Source File
# Begin Source File

SOURCE=..\..\source\Goarea.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Gobitmap.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Gobmcach.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Gocalout.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Gocdib.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Gocontrl.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Godoc.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Godraw.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Goedit.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Goellips.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Gogridvw.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Gohandle.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Goiconvw.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Goitem.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\GoLayout.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Golink.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Golinklabel.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Golist.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Gometa.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Gomframe.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Goobject.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Gopalett.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Gopoly.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Goport.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Goppline.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Gordrect.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Gorect.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Goruler.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Goselect.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\GOSTDAFX.CPP
# End Source File
# Begin Source File

SOURCE=..\..\source\Gostroke.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Gotext.cpp
# End Source File
# Begin Source File

SOURCE=..\..\source\Goview.cpp
# End Source File
# End Group
# Begin Group "Header Files"

# PROP Default_Filter "h;hpp;hxx;hm;inl"
# Begin Source File

SOURCE=..\..\Include\Go.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\Go3DRect.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoAnchor.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoApp.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoArea.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoBitmap.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoBmCach.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoCalout.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoCdib.h
# End Source File
# Begin Source File

SOURCE=..\..\source\GoCliApp.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoContrl.h
# End Source File
# Begin Source File

SOURCE=..\..\include\godll.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoDoc.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoDraw.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoEdit.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoEllips.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoGridvw.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoHandle.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoIconvw.h
# End Source File
# Begin Source File

SOURCE=..\..\source\GoImpl.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoItem.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoLayout.h
# End Source File
# Begin Source File

SOURCE=..\..\include\golib.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoLink.h
# End Source File
# Begin Source File

SOURCE=..\..\include\Golinklabel.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoList.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoMeta.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\Gomframe.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoObject.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoPalett.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoPoly.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoPort.h
# End Source File
# Begin Source File

SOURCE=..\..\include\Goppline.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoRdRect.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoRect.h
# End Source File
# Begin Source File

SOURCE=..\..\include\Goruler.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoSelect.h
# End Source File
# Begin Source File

SOURCE=..\..\source\GoStdafx.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoStroke.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoText.h
# End Source File
# Begin Source File

SOURCE=..\..\Include\GoView.h
# End Source File
# Begin Source File

SOURCE=..\..\source\Wmfdcode.h
# End Source File
# Begin Source File

SOURCE=..\..\include\wmfexint.h
# End Source File
# End Group
# Begin Group "Resource Files"

# PROP Default_Filter "ico;cur;bmp;dlg;rc2;rct;bin;cnt;rtf;gif;jpg;jpeg;jpe"
# End Group
# Begin Source File

SOURCE=.\ReadMe.txt
# End Source File
# End Target
# End Project
