# Microsoft Developer Studio Project File - Name="SCE" - Package Owner=<4>
# Microsoft Developer Studio Generated Build File, Format Version 6.00
# ** DO NOT EDIT **

# TARGTYPE "Win32 (x86) Application" 0x0101

CFG=SCE - Win32 Debug
!MESSAGE This is not a valid makefile. To build this project using NMAKE,
!MESSAGE use the Export Makefile command and run
!MESSAGE 
!MESSAGE NMAKE /f "SCE.mak".
!MESSAGE 
!MESSAGE You can specify a configuration when running NMAKE
!MESSAGE by defining the macro CFG on the command line. For example:
!MESSAGE 
!MESSAGE NMAKE /f "SCE.mak" CFG="SCE - Win32 Debug"
!MESSAGE 
!MESSAGE Possible choices for configuration are:
!MESSAGE 
!MESSAGE "SCE - Win32 Release" (based on "Win32 (x86) Application")
!MESSAGE "SCE - Win32 Debug" (based on "Win32 (x86) Application")
!MESSAGE 

# Begin Project
# PROP AllowPerConfigDependencies 0
# PROP Scc_ProjName ""$/m.Logic/sce/SCE", SQAAAAAA"
# PROP Scc_LocalPath "."
CPP=cl.exe
MTL=midl.exe
RSC=rc.exe

!IF  "$(CFG)" == "SCE - Win32 Release"

# PROP BASE Use_MFC 6
# PROP BASE Use_Debug_Libraries 0
# PROP BASE Output_Dir "Release"
# PROP BASE Intermediate_Dir "Release"
# PROP BASE Target_Dir ""
# PROP Use_MFC 5
# PROP Use_Debug_Libraries 0
# PROP Output_Dir "Release"
# PROP Intermediate_Dir "Release"
# PROP Ignore_Export_Lib 0
# PROP Target_Dir ""
# ADD BASE CPP /nologo /MD /W3 /GX /O2 /D "WIN32" /D "NDEBUG" /D "_WINDOWS" /D "_AFXDLL" /Yu"stdafx.h" /FD /c
# ADD CPP /nologo /MT /W3 /GX /O2 /D "WIN32" /D "NDEBUG" /D "_WINDOWS" /D "_MBCS" /Yu"stdafx.h" /FD /c
# ADD BASE MTL /nologo /D "NDEBUG" /mktyplib203 /win32
# ADD MTL /nologo /D "NDEBUG" /mktyplib203 /win32
# ADD BASE RSC /l 0x804 /d "NDEBUG" /d "_AFXDLL"
# ADD RSC /l 0x804 /d "NDEBUG"
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LINK32=link.exe
# ADD BASE LINK32 /nologo /subsystem:windows /machine:I386
# ADD LINK32 /nologo /subsystem:windows /machine:I386

!ELSEIF  "$(CFG)" == "SCE - Win32 Debug"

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
# ADD BASE CPP /nologo /MDd /W3 /Gm /GX /ZI /Od /D "WIN32" /D "_DEBUG" /D "_WINDOWS" /D "_AFXDLL" /Yu"stdafx.h" /FD /GZ /c
# ADD CPP /nologo /MDd /W3 /Gm /GX /ZI /Od /D "WIN32" /D "_DEBUG" /D "_WINDOWS" /D "_MBCS" /D "_AFXDLL" /FR /Yu"stdafx.h" /FD /GZ /c
# SUBTRACT CPP /WX
# ADD BASE MTL /nologo /D "_DEBUG" /mktyplib203 /win32
# ADD MTL /nologo /D "_DEBUG" /mktyplib203 /win32
# ADD BASE RSC /l 0x804 /d "_DEBUG" /d "_AFXDLL"
# ADD RSC /l 0x804 /d "_DEBUG" /d "_AFXDLL"
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LINK32=link.exe
# ADD BASE LINK32 /nologo /subsystem:windows /debug /machine:I386 /pdbtype:sept
# ADD LINK32 /nologo /subsystem:windows /debug /machine:I386 /pdbtype:sept

!ENDIF 

# Begin Target

# Name "SCE - Win32 Release"
# Name "SCE - Win32 Debug"
# Begin Group "Source Files"

# PROP Default_Filter "cpp;c;cxx;rc;def;r;odl;idl;hpj;bat"
# Begin Source File

SOURCE=.\BuildMsg.cpp
# End Source File
# Begin Source File

SOURCE=.\CellAlgorithm.cpp
# End Source File
# Begin Source File

SOURCE=.\CellAssign.cpp
# End Source File
# Begin Source File

SOURCE=.\CellDllCall.cpp
# End Source File
# Begin Source File

SOURCE=.\CellDllLib.cpp
# End Source File
# Begin Source File

SOURCE=.\CellDS.cpp
# End Source File
# Begin Source File

SOURCE=.\CellEnd.cpp
# End Source File
# Begin Source File

SOURCE=.\CellFile.cpp
# End Source File
# Begin Source File

SOURCE=.\CellIf.cpp
# End Source File
# Begin Source File

SOURCE=.\CellLog.cpp
# End Source File
# Begin Source File

SOURCE=.\CellObject.cpp
# End Source File
# Begin Source File

SOURCE=.\CellProc.cpp
# End Source File
# Begin Source File

SOURCE=.\CellRecvMsg.cpp
# End Source File
# Begin Source File

SOURCE=.\CellSendMsg.cpp
# End Source File
# Begin Source File

SOURCE=.\CellSleep.cpp
# End Source File
# Begin Source File

SOURCE=.\CellSmp.cpp
# End Source File
# Begin Source File

SOURCE=.\CellSQL.cpp
# End Source File
# Begin Source File

SOURCE=.\CellStart.cpp
# End Source File
# Begin Source File

SOURCE=.\CellVar.cpp
# End Source File
# Begin Source File

SOURCE=.\ChildFrm.cpp
# End Source File
# Begin Source File

SOURCE=.\CompileDlg.cpp
# End Source File
# Begin Source File

SOURCE=.\CompileXML.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgAlgorithm.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgAssign.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgDllCall.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgDllLib.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgDS.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgFile.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgIf.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgLog.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgProc.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgRecvMsg.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgSendMsg.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgSleep.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgSmp.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgSQL.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgSrcHead.cpp
# End Source File
# Begin Source File

SOURCE=.\DlgVar.cpp
# End Source File
# Begin Source File

SOURCE=.\GInfo.cpp
# End Source File
# Begin Source File

SOURCE=.\GoRecNod.cpp
# End Source File
# Begin Source File

SOURCE=.\MainFrm.cpp
# End Source File
# Begin Source File

SOURCE=.\PrjCreate.cpp
# End Source File
# Begin Source File

SOURCE=.\scbarg.cpp
# End Source File
# Begin Source File

SOURCE=.\SCE.cpp
# End Source File
# Begin Source File

SOURCE=.\SCE.rc
# End Source File
# Begin Source File

SOURCE=.\SCEDoc.cpp
# End Source File
# Begin Source File

SOURCE=.\SCEView.cpp
# End Source File
# Begin Source File

SOURCE=.\sizecbar.cpp
# End Source File
# Begin Source File

SOURCE=.\Splash.cpp
# End Source File
# Begin Source File

SOURCE=.\StdAfx.cpp
# ADD CPP /Yc"stdafx.h"
# End Source File
# Begin Source File

SOURCE=.\Utils.cpp
# End Source File
# End Group
# Begin Group "Header Files"

# PROP Default_Filter "h;hpp;hxx;hm;inl"
# Begin Source File

SOURCE=.\Base.h
# End Source File
# Begin Source File

SOURCE=.\BuildMsg.h
# End Source File
# Begin Source File

SOURCE=.\CellAlgorithm.h
# End Source File
# Begin Source File

SOURCE=.\CellAssign.h
# End Source File
# Begin Source File

SOURCE=.\CellDllCall.h
# End Source File
# Begin Source File

SOURCE=.\CellDllLib.h
# End Source File
# Begin Source File

SOURCE=.\CellDS.h
# End Source File
# Begin Source File

SOURCE=.\CellEnd.h
# End Source File
# Begin Source File

SOURCE=.\CellFile.h
# End Source File
# Begin Source File

SOURCE=.\CellIf.h
# End Source File
# Begin Source File

SOURCE=.\CellLog.h
# End Source File
# Begin Source File

SOURCE=.\CellObject.h
# End Source File
# Begin Source File

SOURCE=.\CellProc.h
# End Source File
# Begin Source File

SOURCE=.\CellRecvMsg.h
# End Source File
# Begin Source File

SOURCE=.\CellSendMsg.h
# End Source File
# Begin Source File

SOURCE=.\CellSleep.h
# End Source File
# Begin Source File

SOURCE=.\CellSmp.h
# End Source File
# Begin Source File

SOURCE=.\CellSQL.h
# End Source File
# Begin Source File

SOURCE=.\CellStart.h
# End Source File
# Begin Source File

SOURCE=.\CellVar.h
# End Source File
# Begin Source File

SOURCE=.\ChildFrm.h
# End Source File
# Begin Source File

SOURCE=.\CompileDlg.h
# End Source File
# Begin Source File

SOURCE=.\DlgAlgorithm.h
# End Source File
# Begin Source File

SOURCE=.\DlgAssign.h
# End Source File
# Begin Source File

SOURCE=.\DlgDllCall.h
# End Source File
# Begin Source File

SOURCE=.\DlgDllLib.h
# End Source File
# Begin Source File

SOURCE=.\DlgDS.h
# End Source File
# Begin Source File

SOURCE=.\DlgFile.h
# End Source File
# Begin Source File

SOURCE=.\DlgIf.h
# End Source File
# Begin Source File

SOURCE=.\DlgLog.h
# End Source File
# Begin Source File

SOURCE=.\DlgProc.h
# End Source File
# Begin Source File

SOURCE=.\DlgRecvMsg.h
# End Source File
# Begin Source File

SOURCE=.\DlgSendMsg.h
# End Source File
# Begin Source File

SOURCE=.\DlgSleep.h
# End Source File
# Begin Source File

SOURCE=.\DlgSmp.h
# End Source File
# Begin Source File

SOURCE=.\DlgSQL.h
# End Source File
# Begin Source File

SOURCE=.\DlgSrcHead.h
# End Source File
# Begin Source File

SOURCE=.\DlgVar.h
# End Source File
# Begin Source File

SOURCE=.\GInfo.h
# End Source File
# Begin Source File

SOURCE=.\GoRecNod.h
# End Source File
# Begin Source File

SOURCE=.\MainFrm.h
# End Source File
# Begin Source File

SOURCE=.\PrjCreate.h
# End Source File
# Begin Source File

SOURCE=.\Resource.h
# End Source File
# Begin Source File

SOURCE=.\scbarg.h
# End Source File
# Begin Source File

SOURCE=.\SCE.h
# End Source File
# Begin Source File

SOURCE=.\SCEDoc.h
# End Source File
# Begin Source File

SOURCE=.\SCEView.h
# End Source File
# Begin Source File

SOURCE=.\sizecbar.h
# End Source File
# Begin Source File

SOURCE=.\Splash.h
# End Source File
# Begin Source File

SOURCE=.\StdAfx.h
# End Source File
# Begin Source File

SOURCE=.\Utils.h
# End Source File
# End Group
# Begin Group "Resource Files"

# PROP Default_Filter "ico;cur;bmp;dlg;rc2;rct;bin;rgs;gif;jpg;jpeg;jpe"
# Begin Source File

SOURCE=.\res\bmp00001.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00002.bmp
# End Source File
# Begin Source File

SOURCE=.\res\bmp00003.bmp
# End Source File
# Begin Source File

SOURCE=.\res\ico00001.ico
# End Source File
# Begin Source File

SOURCE=.\res\idr_main.ico
# End Source File
# Begin Source File

SOURCE=.\res\idr_scet.ico
# End Source File
# Begin Source File

SOURCE=.\res\record_p.bmp
# End Source File
# Begin Source File

SOURCE=.\res\record_p_mask.bmp
# End Source File
# Begin Source File

SOURCE=.\res\SCE.ico
# End Source File
# Begin Source File

SOURCE=.\res\SCE.rc2
# End Source File
# Begin Source File

SOURCE=.\res\SCEDoc.ico
# End Source File
# Begin Source File

SOURCE=.\res\selectio.bmp
# End Source File
# Begin Source File

SOURCE=.\res\splash1.bmp
# End Source File
# Begin Source File

SOURCE=.\Splsh16.bmp
# End Source File
# Begin Source File

SOURCE=.\res\Toolbar.bmp
# End Source File
# End Group
# Begin Source File

SOURCE=.\ReadMe.txt
# End Source File
# End Target
# End Project
# Section SCE : {72ADFD78-2C39-11D0-9903-00A0C91BC942}
# 	1:10:IDB_SPLASH:103
# 	2:21:SplashScreenInsertKey:4.0
# End Section
# Section SCE : {72ADFD6C-2C39-11D0-9903-00A0C91BC942}
# 	1:13:MENU_POP_CELL:104
# 	1:27:CG_IDR_POPUP_GO_PALETTE_BAR:102
# End Section
