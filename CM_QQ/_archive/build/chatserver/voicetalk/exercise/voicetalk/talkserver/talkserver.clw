; CLW file contains information for the MFC ClassWizard

[General Info]
Version=1
LastClass=CTalkserverDlg
LastTemplate=CDialog
NewFileInclude1=#include "stdafx.h"
NewFileInclude2=#include "talkserver.h"

ClassCount=3
Class1=CTalkserverApp
Class2=CTalkserverDlg
Class3=CAboutDlg

ResourceCount=3
Resource1=IDD_TALKSERVER_DIALOG
Resource2=IDR_MAINFRAME
Resource3=IDD_ABOUTBOX

[CLS:CTalkserverApp]
Type=0
HeaderFile=talkserver.h
ImplementationFile=talkserver.cpp
Filter=N

[CLS:CTalkserverDlg]
Type=0
HeaderFile=talkserverDlg.h
ImplementationFile=talkserverDlg.cpp
Filter=D
BaseClass=CDialog
VirtualFilter=dWC
LastObject=CTalkserverDlg

[CLS:CAboutDlg]
Type=0
HeaderFile=talkserverDlg.h
ImplementationFile=talkserverDlg.cpp
Filter=D

[DLG:IDD_ABOUTBOX]
Type=1
Class=CAboutDlg
ControlCount=6
Control1=IDC_STATIC,static,1342177283
Control2=IDC_STATIC,static,1342308480
Control3=IDC_STATIC,static,1342308352
Control4=IDC_STATIC,static,1342308352
Control5=IDC_STATIC,static,1342308352
Control6=IDOK,button,1342373889

[DLG:IDD_TALKSERVER_DIALOG]
Type=1
Class=CTalkserverDlg
ControlCount=3
Control1=IDC_PROTOCOL,listbox,1353793795
Control2=IDC_CLIENT,listbox,1353793795
Control3=IDOK,button,1342242816

