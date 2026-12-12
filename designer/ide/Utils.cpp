/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// Utils.cpp: implementation of the CUtils class.
//
//////////////////////////////////////////////////////////////////////

#include "stdafx.h"
#include "Utils.h"

#include "golib.h"  //GO++ header
#include "goapp.h"  //GO++ header

#ifdef _DEBUG
#undef THIS_FILE
static char THIS_FILE[]=__FILE__;
#define new DEBUG_NEW
#endif

//////////////////////////////////////////////////////////////////////
// Construction/Destruction
//////////////////////////////////////////////////////////////////////

CUtils::CUtils()
{

}

CUtils::~CUtils()
{

}

void CUtils::ErrorMsg(CString msg)
{
	CString t;
	t.LoadString(AFX_IDS_APP_TITLE);
	MessageBox(NULL,msg, t, 
  MB_ICONERROR | MB_OK);

}
void CUtils::InfoMsg(CString msg)
{
	CString t;
	t.LoadString(AFX_IDS_APP_TITLE);
	MessageBox(NULL,msg, t, 
  MB_ICONINFORMATION | MB_OK);

}
/////////////////////////////////////////////////////////////////////////// 
// BrowseDirDialog.cpp 
////////////////////////////////////////////////////////////////////// 

#include "stdafx.h" 
#include <shlobj.h>

static int __stdcall BrowseCtrlCallback(HWND hwnd, UINT uMsg, LPARAM lParam, LPARAM lpData) 
{ 
CBrowseDirDialog* pBrowseDirDialogObj = (CBrowseDirDialog*)lpData; 
if (uMsg == BFFM_INITIALIZED
&& !pBrowseDirDialogObj->m_SelDir.IsEmpty())
{ 
::SendMessage(hwnd,BFFM_SETSELECTION,TRUE,(LPARAM)(LPCTSTR)(pBrowseDirDialogObj->m_SelDir)); 
} 
else // uMsg == BFFM_SELCHANGED 
{ 
} 
return 0; 
} 
//构造函数 
CBrowseDirDialog::CBrowseDirDialog() 
{ 
} 
//析构函数 
CBrowseDirDialog::~CBrowseDirDialog() 
{ 
} 
int CBrowseDirDialog::DoBrowse() 
{ 
	m_Title = "选择的文件路径";
LPMALLOC pMalloc; 
if (SHGetMalloc (&pMalloc)!= NOERROR) 
{ 
return 0; 
} 
BROWSEINFO bInfo; 
LPITEMIDLIST pidl; 
ZeroMemory ( (PVOID) &bInfo,sizeof (BROWSEINFO)); 
if (!m_InitDir.IsEmpty ()) 
{ 
OLECHAR olePath[MAX_PATH]; 
ULONG chEaten; 
ULONG dwAttributes; 
HRESULT hr; 
LPSHELLFOLDER pDesktopFolder; 
if (SUCCEEDED(SHGetDesktopFolder(&pDesktopFolder))) 
{ 
MultiByteToWideChar(CP_ACP,MB_PRECOMPOSED, m_InitDir.GetBuffer(MAX_PATH), -1, 
olePath, MAX_PATH); 

m_InitDir.ReleaseBuffer (-1); 
hr = pDesktopFolder->ParseDisplayName(NULL,NULL,olePath,&chEaten,&pidl, 
&dwAttributes); 
if (FAILED(hr)) 
{ 
pMalloc ->Free (pidl); 
pMalloc ->Release (); 
return 0; 
} 
bInfo.pidlRoot = pidl; 
} 
} 
bInfo.hwndOwner = NULL; 
bInfo.pszDisplayName = m_Path.GetBuffer (MAX_PATH); 
bInfo.lpszTitle = (m_Title.IsEmpty()) ? "打开":m_Title; 
bInfo.ulFlags = BIF_RETURNFSANCESTORS|BIF_RETURNONLYFSDIRS; 
bInfo.lpfn = BrowseCtrlCallback; 
bInfo.lParam = (LPARAM)this; 
if ((pidl = ::SHBrowseForFolder(&bInfo)) == NULL) 
{ 
return 0; 
} 
m_Path.ReleaseBuffer(); 
m_ImageIndex = bInfo.iImage; 
if (::SHGetPathFromIDList(pidl,m_Path.GetBuffer(MAX_PATH)) == FALSE) 
{ 
pMalloc ->Free(pidl); 
pMalloc ->Release(); 
return 0; 
} 
m_Path.ReleaseBuffer(); 
pMalloc ->Free(pidl); 
pMalloc ->Release(); 
return 1; 
} 
