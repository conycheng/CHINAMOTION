# Microsoft Developer Studio Project File - Name="Go32" - Package Owner=<4>
# Microsoft Developer Studio Generated Build File, Format Version 6.00
# ** DO NOT EDIT **

# TARGTYPE "Win32 (x86) Static Library" 0x0104

CFG=Go32 - Win32 Debug static MFC Unicode
!MESSAGE This is not a valid makefile. To build this project using NMAKE,
!MESSAGE use the Export Makefile command and run
!MESSAGE 
!MESSAGE NMAKE /f "Go32.mak".
!MESSAGE 
!MESSAGE You can specify a configuration when running NMAKE
!MESSAGE by defining the macro CFG on the command line. For example:
!MESSAGE 
!MESSAGE NMAKE /f "Go32.mak" CFG="Go32 - Win32 Debug static MFC Unicode"
!MESSAGE 
!MESSAGE Possible choices for configuration are:
!MESSAGE 
!MESSAGE "Go32 - Win32 Release MFC DLL" (based on "Win32 (x86) Static Library")
!MESSAGE "Go32 - Win32 Debug MFC DLL" (based on "Win32 (x86) Static Library")
!MESSAGE "Go32 - Win32 Release static MFC" (based on "Win32 (x86) Static Library")
!MESSAGE "Go32 - Win32 Debug static MFC" (based on "Win32 (x86) Static Library")
!MESSAGE "Go32 - Win32 Release MFC DLL Unicode" (based on "Win32 (x86) Static Library")
!MESSAGE "Go32 - Win32 Debug MFC DLL Unicode" (based on "Win32 (x86) Static Library")
!MESSAGE "Go32 - Win32 Release static MFC Unicode" (based on "Win32 (x86) Static Library")
!MESSAGE "Go32 - Win32 Debug static MFC Unicode" (based on "Win32 (x86) Static Library")
!MESSAGE 

# Begin Project
# PROP AllowPerConfigDependencies 0
# PROP Scc_ProjName ""$/m.Logic/sce/Go32", JVAAAAAA"
# PROP Scc_LocalPath "."
CPP=cl.exe
RSC=rc.exe

!IF  "$(CFG)" == "Go32 - Win32 Release MFC DLL"

# PROP BASE Use_MFC 1
# PROP BASE Use_Debug_Libraries 0
# PROP BASE Output_Dir ".\Go32ar"
# PROP BASE Intermediate_Dir ".\Go32ar"
# PROP Use_MFC 2
# PROP Use_Debug_Libraries 0
# PROP Output_Dir ""
# PROP Intermediate_Dir ".\Go32ar"
# ADD BASE CPP /nologo /MT /W3 /GX /Ox /I "..\include" /D "WIN32" /D "NDEBUG" /D "_WINDOWS" /D "_MBCS" /FR /YX /c
# ADD CPP /nologo /MD /W3 /GX /O2 /Ob2 /I "..\include" /D "WIN32" /D "_WINDOWS" /D "_AFXDLL" /D "_MBCS" /D "NDEBUG" /Yu"GoStdafx.H" /FD /c
# SUBTRACT CPP /Fr
# ADD BASE RSC /l 0x409
# ADD RSC /l 0x409
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LIB32=link.exe -lib
# ADD BASE LIB32 /nologo
# ADD LIB32 /nologo /out:".\go32ar.lib"

!ELSEIF  "$(CFG)" == "Go32 - Win32 Debug MFC DLL"

# PROP BASE Use_MFC 1
# PROP BASE Use_Debug_Libraries 1
# PROP BASE Output_Dir ".\Go32ad"
# PROP BASE Intermediate_Dir ".\Go32ad"
# PROP Use_MFC 2
# PROP Use_Debug_Libraries 1
# PROP Output_Dir ""
# PROP Intermediate_Dir ".\Go32ad"
# ADD BASE CPP /nologo /MT /W3 /GX /Zi /Od /I "..\include" /D "WIN32" /D "_DEBUG" /D "_WINDOWS" /D "_MBCS" /FR /YX /c
# ADD CPP /nologo /MDd /W3 /Gm /Gi /GX /ZI /Od /I "..\include" /D "WIN32" /D "_WINDOWS" /D "_AFXDLL" /D "_MBCS" /D "_DEBUG" /Fp"Go32ad/Go32.pch" /Yu"GoStdafx.H" /Fo"Go32ad/" /Fd"Go32ad" /FD /c
# ADD BASE RSC /l 0x409
# ADD RSC /l 0x409
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LIB32=link.exe -lib
# ADD BASE LIB32 /nologo
# ADD LIB32 /nologo /out:".\go32ad.lib"

!ELSEIF  "$(CFG)" == "Go32 - Win32 Release static MFC"

# PROP BASE Use_MFC 2
# PROP BASE Use_Debug_Libraries 0
# PROP BASE Output_Dir ".\Go32___0"
# PROP BASE Intermediate_Dir ".\Go32___0"
# PROP BASE Target_Dir ""
# PROP Use_MFC 1
# PROP Use_Debug_Libraries 0
# PROP Output_Dir ""
# PROP Intermediate_Dir ".\Go32sr"
# PROP Target_Dir ""
# ADD BASE CPP /nologo /MD /W3 /GX /O2 /I "..\include" /D "WIN32" /D "NDEBUG" /D "_WINDOWS" /D "_AFXDLL" /D "_MBCS" /D "DOCKING" /Yu"GoStdafx.H" /c
# SUBTRACT BASE CPP /Fr
# ADD CPP /nologo /MT /W3 /GX /O2 /Ob2 /I "..\include" /D "WIN32" /D "_WINDOWS" /D "_MBCS" /D "NDEBUG" /Yu"GoStdafx.H" /FD /c
# SUBTRACT CPP /Fr
# ADD BASE RSC /l 0x409
# ADD RSC /l 0x409
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LIB32=link.exe -lib
# ADD BASE LIB32 /nologo /out:"Go32.lib"
# ADD LIB32 /nologo /out:".\go32sr.lib"

!ELSEIF  "$(CFG)" == "Go32 - Win32 Debug static MFC"

# PROP BASE Use_MFC 2
# PROP BASE Use_Debug_Libraries 1
# PROP BASE Output_Dir ".\Go32___W"
# PROP BASE Intermediate_Dir ".\Go32___W"
# PROP BASE Target_Dir ""
# PROP Use_MFC 1
# PROP Use_Debug_Libraries 1
# PROP Output_Dir ""
# PROP Intermediate_Dir ".\Go32sd"
# PROP Target_Dir ""
# ADD BASE CPP /nologo /MDd /W3 /Gm /Gi /GX /Zi /Od /I "..\include" /D "WIN32" /D "_DEBUG" /D "_WINDOWS" /D "_AFXDLL" /D "_MBCS" /D "DOCKING" /YX"GoStdafx.cpp" /c
# SUBTRACT BASE CPP /Fr
# ADD CPP /nologo /MTd /W3 /Gm /Gi /GX /ZI /Od /I "..\include" /D "WIN32" /D "_WINDOWS" /D "_MBCS" /D "_DEBUG" /Fp"Go32sd/Go32.pch" /Yu"GoStdafx.H" /Fo"Go32sd/" /Fd"Go32sd" /FD /c
# ADD BASE RSC /l 0x409
# ADD RSC /l 0x409
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LIB32=link.exe -lib
# ADD BASE LIB32 /nologo /out:"Go32d.lib"
# ADD LIB32 /nologo /out:".\go32sd.lib"

!ELSEIF  "$(CFG)" == "Go32 - Win32 Release MFC DLL Unicode"

# PROP BASE Use_MFC 2
# PROP BASE Use_Debug_Libraries 0
# PROP BASE Output_Dir "Go32___W"
# PROP BASE Intermediate_Dir "Go32___W"
# PROP BASE Target_Dir ""
# PROP Use_MFC 2
# PROP Use_Debug_Libraries 0
# PROP Output_Dir ""
# PROP Intermediate_Dir "Go32aur"
# PROP Target_Dir ""
# ADD BASE CPP /nologo /MD /W3 /GX /O2 /Ob2 /I "..\include" /D "NDEBUG" /D "_AFXDLL" /D "WIN32" /D "_WINDOWS" /D "_MBCS" /Yu"GoStdafx.H" /FD /c
# SUBTRACT BASE CPP /Fr
# ADD CPP /nologo /MD /W3 /GX /O2 /Ob2 /I "..\include" /D "WIN32" /D "_WINDOWS" /D "_AFXDLL" /D "_UNICODE" /D "NDEBUG" /Yu"GoStdafx.H" /FD /c
# SUBTRACT CPP /Fr
# ADD BASE RSC /l 0x409
# ADD RSC /l 0x409
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LIB32=link.exe -lib
# ADD BASE LIB32 /nologo /out:".\go32ar.lib"
# ADD LIB32 /nologo /out:".\go32aur.lib"

!ELSEIF  "$(CFG)" == "Go32 - Win32 Debug MFC DLL Unicode"

# PROP BASE Use_MFC 2
# PROP BASE Use_Debug_Libraries 1
# PROP BASE Output_Dir "Go32___0"
# PROP BASE Intermediate_Dir "Go32___0"
# PROP BASE Target_Dir ""
# PROP Use_MFC 2
# PROP Use_Debug_Libraries 1
# PROP Output_Dir ""
# PROP Intermediate_Dir "Go32aud"
# PROP Target_Dir ""
# ADD BASE CPP /nologo /MDd /W3 /Gm /Gi /GX /Zi /Od /I "..\include" /D "_DEBUG" /D "_AFXDLL" /D "WIN32" /D "_WINDOWS" /D "_MBCS" /Yu"GoStdafx.H" /FD /c
# SUBTRACT BASE CPP /Fr
# ADD CPP /nologo /MDd /W3 /Gm /Gi /GX /ZI /Od /I "..\include" /D "WIN32" /D "_WINDOWS" /D "_AFXDLL" /D "_UNICODE" /D "_DEBUG" /Yu"GoStdafx.H" /Fd"Go32aud" /FD /c
# ADD BASE RSC /l 0x409
# ADD RSC /l 0x409
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LIB32=link.exe -lib
# ADD BASE LIB32 /nologo /out:".\go32ad.lib"
# ADD LIB32 /nologo /out:".\go32aud.lib"

!ELSEIF  "$(CFG)" == "Go32 - Win32 Release static MFC Unicode"

# PROP BASE Use_MFC 1
# PROP BASE Use_Debug_Libraries 0
# PROP BASE Output_Dir "Go32___2"
# PROP BASE Intermediate_Dir "Go32___2"
# PROP BASE Target_Dir ""
# PROP Use_MFC 1
# PROP Use_Debug_Libraries 0
# PROP Output_Dir ""
# PROP Intermediate_Dir "Go32sur"
# PROP Target_Dir ""
# ADD BASE CPP /nologo /MT /W3 /GX /O2 /Ob2 /I "..\include" /D "NDEBUG" /D "WIN32" /D "_WINDOWS" /D "_MBCS" /Yu"GoStdafx.H" /FD /c
# SUBTRACT BASE CPP /Fr
# ADD CPP /nologo /MT /W3 /GX /O2 /Ob2 /I "..\include" /D "WIN32" /D "_WINDOWS" /D "_UNICODE" /D "NDEBUG" /Yu"GoStdafx.H" /FD /c
# SUBTRACT CPP /Fr
# ADD BASE RSC /l 0x409
# ADD RSC /l 0x409
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LIB32=link.exe -lib
# ADD BASE LIB32 /nologo /out:".\go32sr.lib"
# ADD LIB32 /nologo /out:".\go32sur.lib"

!ELSEIF  "$(CFG)" == "Go32 - Win32 Debug static MFC Unicode"

# PROP BASE Use_MFC 1
# PROP BASE Use_Debug_Libraries 1
# PROP BASE Output_Dir "Go32___1"
# PROP BASE Intermediate_Dir "Go32___1"
# PROP BASE Target_Dir ""
# PROP Use_MFC 1
# PROP Use_Debug_Libraries 1
# PROP Output_Dir ""
# PROP Intermediate_Dir "Go32sud"
# PROP Target_Dir ""
# ADD BASE CPP /nologo /MTd /W3 /Gm /Gi /GX /Zi /Od /I "..\include" /D "_DEBUG" /D "WIN32" /D "_WINDOWS" /D "_MBCS" /Yu"GoStdafx.H" /FD /c
# SUBTRACT BASE CPP /Fr
# ADD CPP /nologo /MTd /W3 /Gm /Gi /GX /ZI /Od /I "..\include" /D "WIN32" /D "_WINDOWS" /D "_UNICODE" /D "_DEBUG" /Yu"GoStdafx.H" /Fd"Go32sud" /FD /c
# ADD BASE RSC /l 0x409
# ADD RSC /l 0x409
BSC32=bscmake.exe
# ADD BASE BSC32 /nologo
# ADD BSC32 /nologo
LIB32=link.exe -lib
# ADD BASE LIB32 /nologo /out:".\go32sd.lib"
# ADD LIB32 /nologo /out:".\go32sud.lib"

!ENDIF 

# Begin Target

# Name "Go32 - Win32 Release MFC DLL"
# Name "Go32 - Win32 Debug MFC DLL"
# Name "Go32 - Win32 Release static MFC"
# Name "Go32 - Win32 Debug static MFC"
# Name "Go32 - Win32 Release MFC DLL Unicode"
# Name "Go32 - Win32 Debug MFC DLL Unicode"
# Name "Go32 - Win32 Release static MFC Unicode"
# Name "Go32 - Win32 Debug static MFC Unicode"
# Begin Group "source Files"

# PROP Default_Filter "cpp;c;cxx;rc;def;r;odl;hpj;bat;for;f90"
# Begin Source File

SOURCE=..\source\Console.cpp
# End Source File
# Begin Source File

SOURCE=..\source\Go3DRect.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoAnchor.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoApp.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoArea.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoBitmap.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoBmCach.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoCalout.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoCdib.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoContrl.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoDoc.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoDraw.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoEdit.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoEllips.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoGridvw.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoHandle.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoIconvw.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoItem.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoLayout.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoLink.cpp
# End Source File
# Begin Source File

SOURCE=..\source\Golinklabel.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoList.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoMeta.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoMFrame.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoObject.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoPalett.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoPoly.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoPort.cpp
# End Source File
# Begin Source File

SOURCE=..\source\Goppline.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoRdRect.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoRect.cpp
# End Source File
# Begin Source File

SOURCE=..\source\Goruler.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoSelect.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoStdafx.cpp
# ADD CPP /Yc"GoStdafx.H"
# End Source File
# Begin Source File

SOURCE=..\source\GoStroke.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoText.cpp
# End Source File
# Begin Source File

SOURCE=..\source\GoView.cpp
# End Source File
# End Group
# Begin Group "Header Files"

# PROP Default_Filter "h;hpp;hxx;hm;inl;fi;fd"
# Begin Source File

SOURCE=..\include\Console.h
# End Source File
# Begin Source File

SOURCE=..\Include\Go.h
# End Source File
# Begin Source File

SOURCE=..\Include\Go3DRect.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoAnchor.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoApp.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoArea.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoBitmap.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoBmCach.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoCalout.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoCdib.h
# End Source File
# Begin Source File

SOURCE=..\source\GoCliApp.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoContrl.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoDoc.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoDraw.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoEdit.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoEllips.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoGridvw.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoHandle.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoIconvw.h
# End Source File
# Begin Source File

SOURCE=..\source\GoImpl.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoItem.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoLayout.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoLink.h
# End Source File
# Begin Source File

SOURCE=..\include\Golinklabel.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoList.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoMeta.h
# End Source File
# Begin Source File

SOURCE=..\Include\Gomframe.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoObject.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoPalett.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoPoly.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoPort.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoRdRect.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoRect.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoSelect.h
# End Source File
# Begin Source File

SOURCE=..\source\GoStdafx.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoStroke.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoText.h
# End Source File
# Begin Source File

SOURCE=..\Include\GoView.h
# End Source File
# Begin Source File

SOURCE=..\source\Wmfdcode.h
# End Source File
# End Group
# Begin Group "Resource Files"

# PROP Default_Filter "ico;cur;bmp;dlg;rc2;rct;bin;cnt;rtf;gif;jpg;jpeg;jpe"
# End Group
# End Target
# End Project
