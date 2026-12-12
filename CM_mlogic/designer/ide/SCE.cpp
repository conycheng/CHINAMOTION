/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// SCE.cpp : Defines the class behaviors for the application.
//

#include "stdafx.h"
#include "golib.h"  //GO++ header
#include "goapp.h"  //GO++ header
#include "SCE.h"

#include "MainFrm.h"
#include "ChildFrm.h"
#include "SCEDoc.h"
#include "SCEView.h"

//GO++ header.
#include "goobject.h"
#include "gometa.h"
#include "gostroke.h"
#include "godoc.h"
#include "gogridvw.h"
#include "goiconvw.h"
#include "PrjCreate.h"
#include "Splash.h"
#include "resource.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

#pragma comment(lib,"version")

/////////////////////////////////////////////////////////////////////////////
// CSCEApp

BEGIN_MESSAGE_MAP(CSCEApp, CWinApp)
	//{{AFX_MSG_MAP(CSCEApp)
	ON_COMMAND(ID_APP_ABOUT, OnAppAbout)
	ON_COMMAND(IDM_PRJ_NEW, OnProjectCreate)
	ON_COMMAND(IDM_PRJ_OPEN, OnProjectOpen)
	ON_COMMAND(IDM_PRJ_SAVE, OnProjectSave)
	ON_COMMAND(ID_APP_EXIT, OnAppExit)
	ON_COMMAND_EX_RANGE(ID_FILE_MRU_MYFILE1, ID_FILE_MRU_MYFILE5,OnOpenRecentMyFile) 
	ON_UPDATE_COMMAND_UI(ID_FILE_MRU_MYFILE1, OnUpdateFileMruFile1)
	//}}AFX_MSG_MAP
	// Standard file based document commands
//	ON_COMMAND(ID_FILE_NEW, CWinApp::OnFileNew)
	ON_COMMAND(ID_FILE_OPEN, CWinApp::OnFileOpen)
	// Standard print setup command
	ON_COMMAND(ID_FILE_PRINT_SETUP, CWinApp::OnFilePrintSetup)
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSCEApp construction
mapTemplate m_nViewsList;
BOOL CSCEApp::OnUpdateUIs(CCmdUI* pCmdUI)
{
	m_pRecentListMyFiles->UpdateMenu(pCmdUI);
	return TRUE;
}
int MMINDEX ;
BOOL CSCEApp::OnOpenRecentMyFile(UINT nID)
{
	int nIndex = nID - ID_FILE_MRU_MYFILE1;

	MMINDEX = nIndex;

	CString strName;
	char lpszCurDir[1024];
	int nCurDir = sizeof(lpszCurDir);

	memset(lpszCurDir,0,sizeof(lpszCurDir));

	CString name;
	strName = m_pRecentListMyFiles->m_arrNames[nIndex];
	{
				if(m_bActive)
			{
			if(AfxMessageBox("是否保存文件",
				MB_YESNO|MB_ICONQUESTION|MB_DEFBUTTON2) != IDNO)
			{
				m_bSave = TRUE;
				POSITION pos;
				pos = pDocTemplate->GetFirstDocPosition();
				while(pos != NULL)
				{
					CDocument* pDoc = pDocTemplate->GetNextDoc(pos);
					CString str = pDoc->GetPathName();
					pDoc->DoSave(pDoc->GetPathName());
				}

				pos = palette_template->GetFirstDocPosition();
				while(pos != NULL)
				{
					CDocument* pDoc = palette_template->GetNextDoc(pos);
					pDoc->DoSave(m_nPrjName);
				}
			}
			else
				m_bSave = FALSE;
			}

			m_bClose = TRUE;
			palette_template->CloseAllDocuments(TRUE);
			pDocTemplate->CloseAllDocuments(TRUE);

			m_nViewsList.clear();
			m_nDoc.clear();
			m_nDocs.clear();
			m_nSMPNames.clear();

			m_bClose = FALSE;

			m_bNew = FALSE;
}
			m_nPrjName = strName;
			m_nPathName = strName;

			int hh = m_nPathName.ReverseFind('\\');
			m_nPathName = m_nPathName.Left(hh);
			m_nPathName += "\\";
			
			CFile file ;
				BOOL b = file.Open(m_nPrjName,CFile::modeRead);
				if(b == FALSE)
				{
					CUtils::ErrorMsg("打开文件失败");
					Clear();
					m_pRecentListMyFiles->Remove(nIndex);
					return FALSE;
				}
				file.Close();
			m_bSave = FALSE;
			palette_template->OpenDocumentFile(m_nPrjName);
			m_bActive = TRUE;
			mapDocs::iterator it;
			int size = m_nDocs.size();
			b = SetCurrentDirectory(m_nPathName);
			for(it = m_nDocs.begin();it != m_nDocs.end();it ++)
			{
				Active acc;
				acc = (*it).second;
				CString str = acc.Name;
				viewid = acc.smpid;
				
				std::string s;
				s = str.GetBuffer(str.GetLength());
				int pos = s.find_last_of("\\");
				if(pos != -1)
					s = s.substr(pos + 1);
				str = s.c_str();
			str = m_nPathName + str;
				//file judge
				CFile file ;
				BOOL b = file.Open(str,CFile::modeRead);
				if(b == FALSE)
				{
					CUtils::ErrorMsg("打开文件失败");
					Clear();
					m_pRecentListMyFiles->Remove(nIndex);

					return FALSE;
				}
				file.Close();
			//file judge
				pDocTemplate->OpenDocumentFile(str);
			}
			

			CString RName = strName;
			
			hh = strName.ReverseFind('\\');
			RName = strName.Mid(hh + 1);
			
			
//		RName.MakeUpper();
		((CMainFrame*)AfxGetMainWnd())->CurrentService("当前的服务名：",RName);
		((CMainFrame*)AfxGetMainWnd())->m_wndEdit.SetWindowText("");
ccfname = "";
m_bActive = TRUE;
	return TRUE;
}
CSCEApp::CSCEApp()
{
	// TODO: add construction code here,
	// Place all significant initialization in InitInstance
	m_nSelection = 0;
	palette_template = NULL;
	pDocTemplate = NULL;
	m_bActive = FALSE;
	m_pPal = NULL;
bError = FALSE;
}

/////////////////////////////////////////////////////////////////////////////
// The one and only CSCEApp object

CSCEApp NEAR theApp;

/////////////////////////////////////////////////////////////////////////////
// CSCEApp initialization

BOOL CSCEApp::InitInstance()
{
	// CG: The following block was added by the Splash Screen component.
\
	{
\
		CCommandLineInfo cmdInfo;
\
		ParseCommandLine(cmdInfo);
\

\
		CSplashWnd::EnableSplashScreen(cmdInfo.m_bShowSplash);
\
	}
	
////////////////////////////////////
    // Initialize OLE.   
    if (!AfxOleInit()) return FALSE;

    // Initialize the GO++ DLL - makes GO++ class
    // implementations available to this application.

#ifdef _GODLL
    if (!GoInitDLL()) return FALSE;
#endif
    
    // Initialize the CGoAppMixIn portion of Cd1App.

    if (!InitGoInstance()) return FALSE;//2003

////////////////////////////////////

	AfxEnableControlContainer();

	// Standard initialization
	// If you are not using these features and wish to reduce the size
	//  of your final executable, you should remove from the following
	//  the specific initialization routines you do not need.

#ifdef _AFXDLL
	Enable3dControls();			// Call this when using MFC in a shared DLL
#else
	Enable3dControlsStatic();	// Call this when linking to MFC statically
#endif

	// Change the registry key under which our settings are stored.
	// TODO: You should modify this string to be something appropriate
	// such as the name of your company or organization.
	SetRegistryKey(_T("Local AppWizard-Generated Applications"));

	LoadStdProfileSettings();  // Load standard INI file options (including MRU)

	// Register the application's document templates.  Document templates
	//  serve as the connection between documents, frame windows and views.
m_nCount = 0;
viewid = -1;

//	CMultiDocTemplate* pDocTemplate;
	pDocTemplate = new CMultiDocTemplate(
		IDR_SCETYPE,
		RUNTIME_CLASS(CSCEDoc),
		RUNTIME_CLASS(CChildFrame), // custom MDI child frame
		RUNTIME_CLASS(CSCEView));
	AddDocTemplate(pDocTemplate);

	// create main MDI Frame window
	CMainFrame* pMainFrame = new CMainFrame;
	if (!pMainFrame->LoadFrame(IDR_MAINFRAME))
		return FALSE;
	m_pMainWnd = pMainFrame;
	m_pRecentListMyFiles =new 
	CRecentFileList( 5, "My Recent File List", "MyFile%d", 5 );
	m_pRecentListMyFiles->ReadList(); 


	pMainFrame->ShowWindow(m_nCmdShow);
    pMainFrame->UpdateWindow();

	//
	// Parse command line for standard shell commands, DDE, file open
	CCommandLineInfo cmdInfo;
	ParseCommandLine(cmdInfo);

	// Dispatch commands specified on the command line
	if (!ProcessShellCommand(cmdInfo))
		return FALSE;

	// The main window has been initialized, so show and update it.
	pMainFrame->ShowWindow(SW_SHOWMAXIMIZED   );//m_nCmdShow);
	pMainFrame->UpdateWindow();

    // Enable file manager drag/drop and DDE Execute open.

//    m_pMainWnd->DragAcceptFiles();
//    EnableShellOpen();
//    RegisterShellFileTypes();

		m_bNew = TRUE;
	((CSCEApp*)AfxGetApp())->Reini();

	return TRUE;
}


/////////////////////////////////////////////////////////////////////////////
// CAboutDlg dialog used for App About

class CAboutDlg : public CDialog
{
public:
	CAboutDlg();

// Dialog Data
	//{{AFX_DATA(CAboutDlg)
	enum { IDD = IDD_ABOUTBOX };
	//}}AFX_DATA

	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CAboutDlg)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:
	//{{AFX_MSG(CAboutDlg)
	virtual BOOL OnInitDialog();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
};

CAboutDlg::CAboutDlg() : CDialog(CAboutDlg::IDD)
{
	//{{AFX_DATA_INIT(CAboutDlg)
	//}}AFX_DATA_INIT
}

void CAboutDlg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CAboutDlg)
	//}}AFX_DATA_MAP
}

BEGIN_MESSAGE_MAP(CAboutDlg, CDialog)
	ON_WM_CONTEXTMENU()
	//{{AFX_MSG_MAP(CAboutDlg)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

// App command to run the dialog
void CSCEApp::OnAppAbout()
{
	CAboutDlg aboutDlg;
	aboutDlg.DoModal();
}

/////////////////////////////////////////////////////////////////////////////
// CSCEApp message handlers


int CSCEApp::ExitInstance() 
{
	// TODO: Add your specialized code here and/or call the base class
    int status = ExitGoInstance(); // what to do with an error here?2003

//    delete CRecordPort::m_pPortBitmapRecord;    // only one port bitmap handled by CGoPort
//    CRecordPort::m_pPortBitmapRecord = NULL;
//    delete CRecordPort::m_pPortBitmapRecordMask;    // only one port bitmap handled by CGoPort
//    CRecordPort::m_pPortBitmapRecordMask = NULL;
m_pRecentListMyFiles->WriteList(); 
delete m_pRecentListMyFiles;
	return CWinApp::ExitInstance();
}

CSCEApp::~CSCEApp()
{
}

void CSCEApp::Reini()
{
	palette_template = new CMultiDocTemplate(IDR_GOPALTYPE,
                                                RUNTIME_CLASS(CPaletteDoc),
																								RUNTIME_CLASS(CD1PalFrame),
                                                RUNTIME_CLASS(CGoPaletteView));
  AddDocTemplate(palette_template);
  InitializePalette();
}

void CSCEApp::GetFileNew()
{
	CWinApp::OnFileNew();
}
void CSCEApp::AddToRecentFileList(LPCTSTR lpszPathName)
{
	CString strExt;
	CString strPathName = lpszPathName;
	int nPos = strPathName.ReverseFind( '.' );
	if ( nPos != -1 )
	strExt = strPathName.Mid( nPos + 1 );
	if ( strExt.CompareNoCase( "msf") == 0||
		strExt.CompareNoCase( "scf") == 0 )
	{
		if (m_pRecentListMyFiles!= NULL)
		{
			TCHAR szTemp[_MAX_PATH];
		//	AfxFullPath(szTemp, lpszPathName);
			sprintf(szTemp,"%s",lpszPathName);
			m_pRecentListMyFiles->Add(szTemp);
		}
	}
//	else // Otherwise, let base class put it on default MRU
//		CWinApp::AddToRecentFileList(lpszPathName);
}

void CSCEApp::OnProjectCreate() 
{
	// TODO: Add your command handler code here
	CPrjCreate prj;
	if(prj.DoModal() != IDOK)
		return;


	bool flag = false;
	viewid = -1;
	
	BOOL bOpenFileDialog = FALSE;
	m_bNew  = TRUE;
 
	
	CString m_nPathName1;
	CString m_nPrjName1;
	flag = TRUE;

		m_nPathName1 = prj.m_Dir;
		m_nPrjName1 = prj.m_FileName + ".msf";//".scf";
		m_nPathName1 += "\\" + m_nPrjName1;

	if(flag)
	{
		if(m_bActive)
		{
		if(AfxMessageBox("是否保存文件",
		MB_YESNO|MB_ICONQUESTION|MB_DEFBUTTON2) != IDNO)
		{
			m_bSave = TRUE;
			POSITION pos;
			pos = pDocTemplate->GetFirstDocPosition();
			while(pos != NULL)
			{
				CDocument* pDoc = pDocTemplate->GetNextDoc(pos);
				CString str = pDoc->GetPathName();
				pDoc->DoSave(pDoc->GetPathName());
			}

			pos = palette_template->GetFirstDocPosition();
			while(pos != NULL)
			{
				CDocument* pDoc = palette_template->GetNextDoc(pos);
				pDoc->DoSave(m_nPrjName);
			}
		}
		else
			m_bSave = FALSE;
		}
		m_nViewsList.clear();
		m_nDoc.clear();
		m_nDocs.clear();
		m_nSMPNames.clear();
		m_bSave = FALSE;
		
		m_bClose = TRUE;	
		palette_template->CloseAllDocuments(TRUE);
		pDocTemplate->CloseAllDocuments(TRUE);

			m_bClose = FALSE;
		viewid = -1;
		m_nPathName = m_nPathName1;
		m_nPrjName = m_nPrjName1;
		CString RName = m_nPrjName;
 		m_bActive = TRUE;
		palette_template->OpenDocumentFile(NULL);
		m_nPathName.Find(m_nPrjName);
		
		CString tPath,tPrj;
		tPath = m_nPathName;
		tPrj = m_nPrjName1;

		tPath.MakeUpper();
		tPrj.MakeUpper();

		int pos = tPath.Find(tPrj);
		m_nPathName = m_nPathName.Left(pos);
		
		CreateDirectory(m_nPathName,NULL);
		m_nPathName = m_nPathName ;//+ "\\";
		m_nPrjName = m_nPathName + m_nPrjName;
		AddToRecentFileList(m_nPrjName);
		BOOL p = SetCurrentDirectory(m_nPathName);
		pDocTemplate->OpenDocumentFile(NULL);
		m_nPalDoc->SetName();
		AddToRecentFileList(m_nPrjName);
//		RName.MakeUpper();
		((CMainFrame*)AfxGetMainWnd())->CurrentService("当前的服务名：",RName);
		((CMainFrame*)AfxGetMainWnd())->m_wndEdit.SetWindowText("");
		ccfname = "";
 	}

	
}

void CSCEApp::OnProjectOpen() 
{
		BOOL bOpenFileDialog = TRUE;
	LPCTSTR lpszDefExt = "msf";//scf";
	LPCTSTR lpszFileName = "";
	DWORD dwFlags = OFN_HIDEREADONLY | OFN_OVERWRITEPROMPT;
	LPCTSTR lpszFilter = "Service Files(*.msf)|*.msf|Service Callflow Files(*.scf)|*.scf||";
 
	
	CFileDialog dlg(bOpenFileDialog,
		lpszDefExt, 
		lpszFileName,
		dwFlags,
		lpszFilter);

	if(dlg.DoModal() == IDOK)
		{
			

			if(m_bActive)
			{
			if(AfxMessageBox("是否保存文件",
				MB_YESNO|MB_ICONQUESTION|MB_DEFBUTTON2) != IDNO)
			{
				m_bSave = TRUE;
				POSITION pos;
				pos = pDocTemplate->GetFirstDocPosition();
				while(pos != NULL)
				{
					CDocument* pDoc = pDocTemplate->GetNextDoc(pos);
					CString str = pDoc->GetPathName();
					pDoc->DoSave(pDoc->GetPathName());
				}

				pos = palette_template->GetFirstDocPosition();
				while(pos != NULL)
				{
					CDocument* pDoc = palette_template->GetNextDoc(pos);
					pDoc->DoSave(m_nPrjName);
				}
			}
			else
				m_bSave = FALSE;
			}

			m_bClose = TRUE;
			palette_template->CloseAllDocuments(TRUE);
			pDocTemplate->CloseAllDocuments(TRUE);

			m_nViewsList.clear();
			m_nDoc.clear();
			m_nDocs.clear();
			m_nSMPNames.clear();

			m_bClose = FALSE;

			m_bNew = FALSE;
			m_nPathName = dlg.GetPathName();
			m_nPrjName = dlg.GetFileName();
			m_nPathName.Find(m_nPrjName);

			CString tPath,tPrj;
			tPath = m_nPathName;
			tPrj = m_nPrjName;
			tPath.MakeUpper();
			tPrj.MakeUpper();
			int pos = tPath.Find(tPrj);
			m_nPathName = m_nPathName.Left(pos);
			
			CString RName;
			RName = m_nPrjName;

			m_nPrjName = m_nPathName + m_nPrjName;
	
			m_bSave = FALSE;
			palette_template->OpenDocumentFile(m_nPrjName);
			m_bActive = TRUE;
			mapDocs::iterator it;
			int size = m_nDocs.size();
			BOOL b = SetCurrentDirectory(m_nPathName);
			for(it = m_nDocs.begin();it != m_nDocs.end();it ++)
			{
				Active acc;
				acc = (*it).second;
				CString str = acc.Name;
				viewid = acc.smpid;
				
				std::string s;
				s = str.GetBuffer(str.GetLength());
				int pos = s.find_last_of("\\");
				if(pos != -1)
					s = s.substr(pos + 1);
				str = s.c_str();
				str = m_nPathName + str;
			//file judge
				CFile file ;
				BOOL b = file.Open(str,CFile::modeRead);
				if(b == FALSE)
				{
					CUtils::ErrorMsg("打开文件失败");
					Clear();
					return;
				}
				file.Close();
			//file judge
				pDocTemplate->OpenDocumentFile(str);
			}

			AddToRecentFileList(m_nPrjName);
			((CMainFrame*)AfxGetMainWnd())->CurrentService("当前的服务名：",m_nPrjName);
			((CMainFrame*)AfxGetMainWnd())->m_wndEdit.SetWindowText("");
			ccfname = "";

 	}

}
void CSCEApp::OnProjectSave()
{
	if(m_nPrjName != "")
		{
			m_bSave = TRUE;
			palette_template->SaveAllModified();
			pDocTemplate->SaveAllModified();
			AddToRecentFileList(m_nPrjName);
			m_bSave = FALSE;
		}
}

void CSCEApp::OnAppExit() 
{
	if(OnExitButton() == IDCANCEL)
		return;
	
	CWinApp::OnAppExit();
}
void CSCEApp::ClearDoc(int smpid)
{
	mapDocs::iterator it;
	int size = m_nDocs.size();
	for(it = m_nDocs.begin();it != m_nDocs.end();it ++)
	{
		Active acc;
		acc = (*it).second;
		long smp = acc.smpid;
		if(smp == smpid)
		{
			CString str = acc.Name;
///
				std::string s;
				s = str.GetBuffer(str.GetLength());
				int pos1 = s.find_last_of("\\");
				if(pos1 != -1)
					s = s.substr(pos1 + 1);
				str = s.c_str();
			POSITION pos = pDocTemplate->GetFirstDocPosition();
			while(pos != NULL)
			{
				CDocument* pDoc = pDocTemplate->GetNextDoc(pos);
				CString strFName = pDoc->GetPathName( );
///
				std::string s;
				s = strFName.GetBuffer(str.GetLength());
				int pos1 = s.find_last_of("\\");
				if(pos1 != -1)
					s = s.substr(pos1 + 1);
				strFName = s.c_str();

				if(str == strFName)
				{
					pDoc->DoSave(strFName);
					pDoc->OnCloseDocument( );
					m_nDocs.erase(it);
	//				delete pDoc;
					goto end;
				}
			}
		}
	}
	return;
//	m_nViewsList.clear();
	m_nDoc.clear();
end:	
	mapSMPNames::iterator it1;
	for(it1 = m_nSMPNames.begin();it1 != m_nSMPNames.end();it1++)
	{
		if((*it1).first == smpid)
		{
			m_nSMPNames.erase(it1);
			break;
		}
	}
	mapDoc::iterator it2;
	for(it2 = m_nDoc.begin();it2 != m_nDoc.end();it2++)
	{
		if((*it2).first == smpid)
		{
			m_nDoc.erase(it2);
			break;
		}
	}
	mapTemplate::iterator it3;
	for(it3 = m_nViewsList.begin();it3 != m_nViewsList.end();it3++)
	{
		if((*it3).first == smpid)
		{
			m_nViewsList.erase(it3);
			break;
		}
	}
	
}

void CSCEApp::SetSCEDocTitle(CString oldTitle, 
														 CString newTitle,
														 long ids)
{
	CString fName = m_nPathName + newTitle + ".smp";
	mapDoc::iterator it2;
	for(it2 = m_nDoc.begin();it2 != m_nDoc.end();it2++)
	{
		if((*it2).first == ids)
		{
			CSCEDoc* pDoc = (*it2).second;
			pDoc->SetTitle(newTitle);
			pDoc->SetPathName(fName);
			break;
		}
	}

	mapDocs::iterator it3;
	for(it3 = m_nDocs.begin();it3 != m_nDocs.end();it3++)
	{
		if((*it3).first == ids)
		{
			Active act;
			act.smpid = ids;
			act.Name = fName;
			m_nDocs[ids] = act;
			break;
		}
	}
}

BOOL CAboutDlg::OnInitDialog() 
{
	CDialog::OnInitDialog();
	CString Name[] = {
	"Jan","Feb","Mar","Apr","May","Jun",      
		"Jul","Aug","Sep","Oct","Nov","Dec"};


	CString dt;
	dt = __DATE__;
	CString mon = dt.Left(3);
	for(int i=0;i<12;i++)
		{
		if(mon == Name[i])
		{
			mon.Format("%d",i+1);
			break;
		}
		}
	CString dat = dt.Mid(4,2);
	
	dat.Format("%d",atoi(dat.GetBuffer(dat.GetLength())));

	TCHAR szFileName[] = "SCE.EXE";

	DWORD dwVersionInfoSize;
	DWORD dwZero; 
	dwVersionInfoSize = GetFileVersionInfoSize(szFileName, &dwZero);
	if (dwVersionInfoSize)
	{
     void* pVersionInfo = malloc(dwVersionInfoSize);
			if (!GetFileVersionInfo(szFileName, 0, dwVersionInfoSize, pVersionInfo))
     {
          free(pVersionInfo);
          return FALSE;
     }

     VS_FIXEDFILEINFO* pFixedFileInfo;
     UINT nBytesReturned;
     if (!VerQueryValue(pVersionInfo, "\\", (void**)&pFixedFileInfo, &nBytesReturned))
     {
          free(pVersionInfo);
          return TRUE;
     }
          
     char szMessage[255];
		 memset(szMessage,0,sizeof(szMessage));
     _stprintf(szMessage, 
				"%d.%d",
        HIWORD(pFixedFileInfo->dwFileVersionMS), 
        LOWORD(pFixedFileInfo->dwFileVersionMS)
		);
	CStatic *pStatic = (CStatic*)GetDlgItem(IDC_STATIC_VERSION);
	CString ff;
	ff.Format("%s.",szMessage);
	ff += mon;
	ff += ".";
	ff += dat;
	pStatic->SetWindowText(ff);
  free(pVersionInfo);
}
	
	CStatic *p = (CStatic*)GetDlgItem(IDC_STATIC_TITLE);
	CFont* pFont = p->GetFont();
	LOGFONT LogFont;
	pFont->GetLogFont(&LogFont );
	LogFont.lfHeight = 12;                      
	LogFont.lfWidth = 12;                      
	CFont Font;
	Font.CreateFontIndirect(&LogFont);  
	p->SetFont(&Font);

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

void CSCEApp::SetStop(BOOL bStop)
{
	CMainFrame *pFrame = (CMainFrame*)AfxGetMainWnd();
	if(bStop)
		{
//			pFrame->m_wndToolBar.
//			p->Enable();
//			pFrame->GetDlgItem(ID_BUTTON_SMP_DRAW)->SetEnabled(FALSE);
		}
	else
		{
		}
}

int CSCEApp::OnExitButton()
{
	UINT id;
	{
		if(m_bActive)
		{
		id = AfxMessageBox("是否保存文件?",
		MB_YESNOCANCEL|MB_ICONQUESTION|MB_DEFBUTTON3);

		if (id == IDCANCEL)
			return id;

		if(id == IDYES)
		{
			m_bSave = TRUE;
			POSITION pos;
			pos = pDocTemplate->GetFirstDocPosition();
			while(pos != NULL)
			{
				CDocument* pDoc = pDocTemplate->GetNextDoc(pos);
				CString str = pDoc->GetPathName();
				pDoc->DoSave(pDoc->GetPathName());
			}

			pos = palette_template->GetFirstDocPosition();
			while(pos != NULL)
			{
				CDocument* pDoc = palette_template->GetNextDoc(pos);
				pDoc->DoSave(m_nPrjName);
			}
		}
		else
			m_bSave = FALSE;
		}
		m_nViewsList.clear();
		m_nDoc.clear();
		m_nDocs.clear();
		m_nSMPNames.clear();
		m_bSave = FALSE;
		
		palette_template->CloseAllDocuments(TRUE);
		pDocTemplate->CloseAllDocuments(TRUE);
	}
	return id;
}

BOOL CSCEApp::PreTranslateMessage(MSG* pMsg)
{
	// CG: The following lines were added by the Splash Screen component.
	if (CSplashWnd::PreTranslateAppMessage(pMsg))
		return TRUE;

	return CWinApp::PreTranslateMessage(pMsg);
}

void CSCEApp::Clear()
{
	m_nViewsList.clear();
	m_nDoc.clear();
	m_nDocs.clear();
	m_nSMPNames.clear();
	m_bSave = FALSE;
	m_bActive = FALSE;
	palette_template->CloseAllDocuments(TRUE);
	pDocTemplate->CloseAllDocuments(TRUE);
}

void CSCEApp::OnFileMruFile1() 
{
	// TODO: Add your command handler code here
	
}

void CSCEApp::OnUpdateFileMruFile1(CCmdUI* pCmdUI) 
{
	// TODO: Add your command update UI handler code here
	m_pRecentListMyFiles->UpdateMenu(pCmdUI);
		
}

void CSCEApp::Error()
{
		//			Clear();
					m_pRecentListMyFiles->Remove(MMINDEX);
					bError = TRUE;
					CUtils::ErrorMsg("文件格式错误");
}
