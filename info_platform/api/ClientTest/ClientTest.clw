; CLW file contains information for the MFC ClassWizard

[General Info]
Version=1
LastClass=CClientTestDlg
LastTemplate=CDialog
NewFileInclude1=#include "stdafx.h"
NewFileInclude2=#include "ClientTest.h"

ClassCount=4
Class1=CClientTestApp
Class2=CClientTestDlg
Class3=CAboutDlg

ResourceCount=3
Resource1=IDD_ABOUTBOX
Resource2=IDR_MAINFRAME
Resource3=IDD_CLIENTTEST_DIALOG

[CLS:CClientTestApp]
Type=0
HeaderFile=ClientTest.h
ImplementationFile=ClientTest.cpp
Filter=N

[CLS:CClientTestDlg]
Type=0
HeaderFile=ClientTestDlg.h
ImplementationFile=ClientTestDlg.cpp
Filter=D
BaseClass=CDialog
VirtualFilter=dWC

[CLS:CAboutDlg]
Type=0
HeaderFile=ClientTestDlg.h
ImplementationFile=ClientTestDlg.cpp
Filter=D

[DLG:IDD_ABOUTBOX]
Type=1
Class=CAboutDlg
ControlCount=4
Control1=IDC_STATIC,static,1342177283
Control2=IDC_STATIC,static,1342308480
Control3=IDC_STATIC,static,1342308352
Control4=IDOK,button,1342373889

[DLG:IDD_CLIENTTEST_DIALOG]
Type=1
Class=CClientTestDlg
ControlCount=3
Control1=IDOK,button,1342242817
Control2=IDCANCEL,button,1342242816
Control3=IDC_BUTTON1,button,1342242816

