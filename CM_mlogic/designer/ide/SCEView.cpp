/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// SCEView.cpp : implementation of the CSCEView class
//

#include "stdafx.h"
#include "resource.h"
#include "golib.h"  //GO++ header
#include "goapp.h"  //GO++ header
#include "SCE.h"

#include "SCEDoc.h"
#include "SCEView.h"
#include "MainFrm.h"

// GO++ header   
#include "goarea.h"
#include "gobitmap.h"
#include "gorect.h"
#include "gordrect.h"
#include "goellips.h"
#include "gometa.h"
#include "gotext.h"
#include "gocalout.h"
#include "goanchor.h"
#include "gocontrl.h"
#include "goruler.h"

//SCE header
#include "GoRecNod.h"
#include "Base.h"

#include "CellObject.h"


#include "CellStart.h"
#include "CellRecvMsg.h"
#include "CellSendMsg.h"
#include "CellAlgorithm.h"
#include "CellAssign.h"
#include "CellDllCall.h"
#include "CellDllLib.h"
#include "CellDS.h"
#include "CellFile.h"
#include "CellIf.h"
#include "CellLog.h"
#include "CellProc.h"
#include "CellSleep.h"
#include "CellSQL.h"
#include "CellVar.h"
#include "CellEnd.h"


#include "GInfo.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif


/////////////////////////////////////////////////////////////////////////////
// CSCEView

IMPLEMENT_DYNCREATE(CSCEView, CGoView)

BEGIN_MESSAGE_MAP(CSCEView, CGoView)
	//{{AFX_MSG_MAP(CSCEView)
	ON_WM_CREATE()
    ON_COMMAND(ID_EDIT_CUT, OnEditCut)
   ON_UPDATE_COMMAND_UI(ID_EDIT_CUT, OnUpdateEditCut)
 	ON_WM_LBUTTONUP()

	ON_WM_KEYDOWN()
/*
	ON_WM_KEYUP()
	ON_WM_SYSKEYDOWN()
	ON_WM_SYSKEYUP()
*/
	ON_WM_RBUTTONUP()

//	ON_COMMAND(ID_CELL_START, OnCellStart)
	ON_COMMAND(ID_CELL_RECVMSG, OnCellRecvmsg)
	ON_COMMAND(ID_CELL_SENDMSG, OnCellSendmsg)
	ON_COMMAND(ID_CELL_END, OnCellEnd)

	ON_COMMAND(IDM_PROPERTY,OnProperty)


	ON_COMMAND(ID_CELL_ALGORITHM, OnButtonAlgo)
	ON_COMMAND(ID_CELL_ASSIGN, OnButtonAssign)
	ON_COMMAND(ID_CELL_DS, OnButtonDs)
	ON_COMMAND(ID_CELL_END, OnButtonExit)
	ON_COMMAND(ID_CELL_FILE, OnButtonFile)
	ON_COMMAND(ID_CELL_IF, OnButtonIf)
	ON_COMMAND(ID_CELL_PROC, OnButtonProc)
	ON_COMMAND(ID_CELL_SQL, OnButtonSql)
	ON_COMMAND(ID_CELL_START, OnButtonStart)
	ON_COMMAND(ID_CELL_VAR, OnButtonVar)
	ON_COMMAND(ID_CELL_SENDMSG, OnButtonSendmsg)
	ON_COMMAND(ID_CELL_RECVMSG, OnButtonRecvmsg)
	
	ON_COMMAND(ID_CELL_DLLLIB, OnButtonDllLib)
	ON_COMMAND(ID_CELL_DLLCALL, OnButtonDllCall)
	ON_COMMAND(ID_CELL_LOG, OnButtonLog)

	ON_COMMAND(ID_CELL_SLEEP, OnButtonSleep)
	ON_UPDATE_COMMAND_UI(ID_CELL_SLEEP, OnUpdateButtonSleep)
	
	ON_UPDATE_COMMAND_UI(ID_CELL_DLLLIB, OnUpdateButtonDllLib)
	ON_UPDATE_COMMAND_UI(ID_CELL_DLLCALL, OnUpdateButtonDllCall)
	ON_UPDATE_COMMAND_UI(ID_CELL_LOG, OnUpdateButtonLog)

	ON_UPDATE_COMMAND_UI(ID_CELL_ALGORITHM, OnUpdateButtonAlgo)
	ON_UPDATE_COMMAND_UI(ID_CELL_ASSIGN, OnUpdateButtonAssign)
	ON_UPDATE_COMMAND_UI(ID_CELL_DS, OnUpdateButtonDs)
	ON_UPDATE_COMMAND_UI(ID_CELL_END, OnUpdateButtonExit)
	ON_UPDATE_COMMAND_UI(ID_CELL_FILE, OnUpdateButtonFile)
	ON_UPDATE_COMMAND_UI(ID_CELL_IF, OnUpdateButtonIf)
	ON_UPDATE_COMMAND_UI(ID_CELL_PROC, OnUpdateButtonProc)
	ON_UPDATE_COMMAND_UI(ID_CELL_SQL, OnUpdateButtonSql)
	ON_UPDATE_COMMAND_UI(ID_CELL_START, OnUpdateButtonStart)
	ON_UPDATE_COMMAND_UI(ID_CELL_VAR, OnUpdateButtonVar)
	ON_UPDATE_COMMAND_UI(ID_CELL_SENDMSG, OnUpdateButtonSendmsg)
	ON_UPDATE_COMMAND_UI(ID_CELL_RECVMSG, OnUpdateButtonRecvmsg)

	ON_COMMAND(ID_VIEW_SCALESUB10, OnViewScalesub10)
	ON_COMMAND(ID_VIEW_SCALEADD10, OnViewScaleadd10)
	ON_COMMAND(ID_VIEW_SUPERZOOM, OnViewSuperzoom)
	ON_COMMAND(ID_VIEW_SCALETOFIT, OnViewScaletofit)
   ON_COMMAND(ID_VIEW_SCALE100, OnViewScale100)
//	 ON_COMMAND(IDM_GRID,OnGrid)
 // ON_UPDATE_COMMAND_UI(ID_VIEW_SCALE100, OnUpdateViewScale100)
   
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSCEView construction/destruction


CSCEView::CSCEView()
{
	// TODO: add construction code here
	m_nMsg = _T("确定删除元素");
	
}

CSCEView::~CSCEView()
{
	CGoView::~CGoView();
}

void CSCEView::OnGrid()
{
   SetGridSkew(0);     
//	SetGridStyle(GridDot);
	SetGridOrigin(CPoint(0,0));
  SetGridStyle(GridLine);
}
//void CSCEView::OnInitialUpdate( )
//{
//	CMDIChildWnd *pWnd=(CMDIChildWnd *)GetParentFrame(); 
//	pWnd->MDIMaximize(); 

//}

/////////////////////////////////////////////////////////////////////////////
// CSCEView diagnostics

#ifdef _DEBUG
void CSCEView::AssertValid() const
{
	CView::AssertValid();
}

void CSCEView::Dump(CDumpContext& dc) const
{
	CView::Dump(dc);
}

#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////
// CSCEView message handlers



int CSCEView::OnCreate(LPCREATESTRUCT lpCreateStruct) 
{
	if (CGoView::OnCreate(lpCreateStruct) == -1)
		return -1;
	
	// TODO: Add your specialized creation code here
	
	return 0;
}
//图形编辑支持方法
CGoLink* CSCEView::NewLink(CGoPort* pFrom, CGoPort* pTo)
{
	CGoLink* pLink = NULL;
	if ( (pFrom->IsKindOf(RUNTIME_CLASS(CRecordPort))) &&
		(pTo->IsKindOf(RUNTIME_CLASS(CRecordPort))) )	{ 

		CRecordPort* pTmpFrom = (CRecordPort*)pFrom;
		CRecordPort* pTmpTo = (CRecordPort*)pTo;
		if( (pTmpFrom->m_nPortFlag == pTmpTo->m_nPortFlag) ||
			(pTmpFrom->m_nPortFlag==PORT_ENTER && pTmpTo->m_nPortFlag == PORT_OUT)){
				AfxMessageBox("非法创建Link");
				return NULL;

		}
		pLink = new CRecordArrowLink(pFrom, pTo);
		////////////////////////////////////////////////////////////////
		//创建了从From到To的连接，那么需要修改CSCEDoc的m_NodeList，表达出这种关系
		
		//CCellObject *pFromObj = pDoc->getNode(pFrom)->getCellObj();
		//UINT  nFromTagIndex = pDoc->get(pFrom)->getTagIndex(pFrom);

		//CCellObject *pToObj = pDoc->getNode(pTo)->getCellObj();
		//UINT  nToTagIndex = pDoc->get(pTo)->getTagIndex(pTo);
		
		//pFromObj->setLinkedObj(nFromTagIndex, pToObj);
		//pToObj->setLinkedObj(nToTagIndex,pFromObj);

		////////////////////////////////////////////////////////////////
	}

	ASSERT(pLink); 
    
    CGoDocument* pDoc = GetDocument();
    pDoc->AddObjectToDocument(pLink);
    return pLink;
}


void CSCEView::OnKeyDown(UINT nChar, UINT nRepCnt, UINT nFlags) 
{
    SHORT x = GetKeyState(VK_CONTROL);
    switch (nChar) {
	  case VK_DELETE: {
			if(m_pSelection->GetSelectedCount() == 0)
			{
				m_pPal->DeleteSMP();
				break;
			}
			m_nMsg = "确定删除元素";
		
				  OnEditCut();
		  break;
		}	
      default:
	    CGoView::OnKeyDown(nChar, nRepCnt, nFlags);
        break;
    }
}

BOOL CSCEView::DoLButtonDblClk(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC)
{
	CString tmp;
	// coded to pick any object, whether selectable or not...
	CGoObject* pObj = GetDocument()->PickInDocument(pDC, pointLP, FALSE);
	if(pObj == 0)
		return FALSE;

	CGoObject* pParent = pObj->GetParent();
    if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CRecordNode))) 
	{
        CRecordNode* pRecNode = (CRecordNode*)pParent;
		CCellObject* pCellObj = pRecNode->getCellObj();
		tmp.Format("pCellObj Name:%s",pCellObj->getCellName());
//		AfxMessageBox(tmp);
		if(pCellObj == 0){
			return FALSE;
		}
		SMETYPE type = SME_NULL;
		type = pCellObj->getSMEType();

		tmp.Format("type:%d",type);
//		AfxMessageBox(tmp);

		switch(type){
case SME_START:
				break;
			case SME_EXIT:
				break;

			case SME_VAR:
				pCellObj->doDlg();
				break;
			case SME_ASSIGN:
				pCellObj->doDlg();
				break;
			case SME_ALGORITHM:
				pCellObj->doDlg();
				break;
			case SME_IF:
				pCellObj->doDlg();
				break;
			case SME_DS:
				pCellObj->doDlg();
				break;
			case SME_SQL:
				pCellObj->doDlg();
				break;
			case SME_PROC:
				pCellObj->doDlg();
				break;
			case SME_FILE:
				pCellObj->doDlg();
				break;
			case SME_RECVMSG:
				pCellObj->doDlg();
				break;
			case SME_SENDMSG:
				pCellObj->doDlg();
				break;
			case SME_LOG:
				pCellObj->doDlg();
				break;
			case SME_SLEEP:
				pCellObj->doDlg();
				break;
			case SME_DLLLIB:
				pCellObj->doDlg();
				break;
			case SME_DLLCALL:
				pCellObj->doDlg();
				break;

			default:
				AfxMessageBox("不能识别的元素:%d", type);
		}
	}
	return TRUE;
}

CCellObject *pPointerObj = 0;

void CSCEView::OnProperty()
{
	CCellObject *pCellObj = pPointerObj;
	if(pCellObj == 0)
		return;

		SMETYPE type = SME_NULL;
		type = pCellObj->getSMEType();

	switch(type)
		{
			case SME_START:
				break;
			case SME_EXIT:
				break;

			case SME_VAR:
				pCellObj->doDlg();
				break;
			case SME_ASSIGN:
				pCellObj->doDlg();
				break;
			case SME_ALGORITHM:
				pCellObj->doDlg();
				break;
			case SME_IF:
				pCellObj->doDlg();
				break;
			case SME_DS:
				pCellObj->doDlg();
				break;
			case SME_SQL:
				pCellObj->doDlg();
				break;
			case SME_PROC:
				pCellObj->doDlg();
				break;
			case SME_FILE:
				pCellObj->doDlg();
				break;
			case SME_RECVMSG:
				pCellObj->doDlg();
				break;
			case SME_SENDMSG:
				pCellObj->doDlg();
				break;
			case SME_LOG:
				pCellObj->doDlg();
				break;
			case SME_SLEEP:
				pCellObj->doDlg();
				break;
			case SME_DLLLIB:
				pCellObj->doDlg();
				break;
			case SME_DLLCALL:
				pCellObj->doDlg();
				break;

			default:
				AfxMessageBox("不能识别的元素:%d", type);
		}
}

void CSCEView::DoRButtonDown(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC)
{
	pPointerObj = 0;
	CString tmp;
	// coded to pick any object, whether selectable or not...
	CGoObject* pObj = GetDocument()->PickInDocument(pDC, pointLP, FALSE);
	if(pObj == 0)
		return;// FALSE;

	CGoObject* pParent = pObj->GetParent();
	
    if (pParent && pParent->IsKindOf(RUNTIME_CLASS(CRecordNode))) 
	{
        CRecordNode* pRecNode = (CRecordNode*)pParent;
		CCellObject* pCellObj = pRecNode->getCellObj();
		tmp.Format("pCellObj Name:%s",pCellObj->getCellName());
		if(pCellObj == 0){
			return ;//FALSE;
		}

		pPointerObj = pCellObj;
	
	}
	if(pPointerObj != 0)
			GetSelection()->SelectObject(pParent);
		else
		GetSelection()->SelectObject(pObj);

	CPoint pt(pointDP);

	ClientToScreen(&pt);
	CMenu menu;

	if(pPointerObj != 0)
	switch(pPointerObj->getSMEType())
		{
			case SME_START:
			case SME_EXIT:
				m_nMsg = "确定删除元素";
				VERIFY(menu.LoadMenu(MENU_POP_CELL1));
				break;
			default:
				m_nMsg = "确定删除元素";
				VERIFY(menu.LoadMenu(MENU_POP_CELL));
				break;
		}
	if(pObj != 0 && pPointerObj == 0)
	{
		m_nMsg = "确定删除元素间的连接线";
		VERIFY(menu.LoadMenu(MENU_POP_CELL1));
	}
	CMenu* pPopup = menu.GetSubMenu(0);
	ASSERT(pPopup != NULL);
	CWnd* pWndPopupOwner = this;

	while (pWndPopupOwner->GetStyle() & WS_CHILD)
		pWndPopupOwner = pWndPopupOwner->GetParent();
	pPopup->TrackPopupMenu(TPM_LEFTALIGN | TPM_RIGHTBUTTON, pt.x, pt.y,
		pWndPopupOwner);

	return;
}


void CSCEView::DoMouseMove(UINT nFlags, CPoint pointDP, CPoint pointLP, CClientDC* pDC)
{
	//CMainFrame *pMF = (CMainFrame*)::AfxGetMainWnd();
	//pMF->SetBarInfo(pointLP.x,pointLP.y,pointDP.x,pointDP.y);
	CGoView::DoMouseMove(nFlags, pointDP, pointLP, pDC);
}
 
void CSCEView::SetEditControl(CGoTextEdit* pEdit)
{
    CGoGridView::SetEditControl(pEdit);
    if (pEdit)
        ((CSCEApp*)AfxGetApp())->MainFrame()->SetInLineEditView(this);
    else
        ((CSCEApp*)AfxGetApp())->MainFrame()->SetInLineEditView(NULL);
}

void CSCEView::OnEditCut()
{
    // *** Doesn't put anything in the clipboard yet. ***
		
		if(AfxMessageBox(m_nMsg,MB_YESNO|MB_ICONQUESTION|MB_DEFBUTTON2) != IDNO)
			m_pSelection->DeleteObjects();
}

void CSCEView::OnUpdateEditCut(CCmdUI* pCmdUI)
{
    // Enable the menu item if at least 1 object is selected.

    pCmdUI->Enable(!m_pSelection->IsEmpty());   
}

///////////////////////////////
void CSCEView::OnCellStartLoc(CPoint loc)
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("Start%d",nCellID);

//创建图形对象    
	CCellStart *pStart = new CCellStart(strCellName,nCellID);
//	CPoint loc (iOriginCx, iOriginCy);
    pStart->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pStart->getNode();
    GetDocument()->AddObjectToDocument(pNode);  	
}


void CSCEView::OnCellRecvmsgLoc(CPoint loc) 
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("RecvMsg%d",nCellID);

//创建图形对象    
	CCellRecvMsg *pRecvMsg = new CCellRecvMsg(strCellName,nCellID);
	//CPoint loc (iOriginCx, iOriginCy);
    pRecvMsg->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pRecvMsg->getNode();
    GetDocument()->AddObjectToDocument(pNode);  
}

void CSCEView::OnCellSendmsgLoc(CPoint loc) 
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("SendMsg%d",nCellID);

//创建图形对象    
	CCellSendMsg *pSendMsg = new CCellSendMsg(strCellName,nCellID);
	//CPoint loc (iOriginCx, iOriginCy);
    pSendMsg->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pSendMsg->getNode();
    GetDocument()->AddObjectToDocument(pNode);  
	
}

void CSCEView::OnCellEndLoc(CPoint loc)
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("End");

//创建图形对象    
	CCellEnd *pEnd = new CCellEnd(strCellName,nCellID);
	//CPoint loc (iOriginCx, iOriginCy);
    pEnd->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pEnd->getNode();
    GetDocument()->AddObjectToDocument(pNode);  	
}

void CSCEView::OnCellVarLoc(CPoint loc)
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("Var%d",nCellID);

//创建图形对象    
	CCellVar *pVar = new CCellVar(strCellName,nCellID);
	//CPoint loc (iOriginCx, iOriginCy);
    pVar->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pVar->getNode();
    GetDocument()->AddObjectToDocument(pNode);  
}

void CSCEView::OnCellAssignLoc(CPoint loc)
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("Assign%d",nCellID);

//创建图形对象    
	CCellAssign *pAssign = new CCellAssign(strCellName,nCellID);
	//CPoint loc (iOriginCx, iOriginCy);
    pAssign->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pAssign->getNode();
    GetDocument()->AddObjectToDocument(pNode);  
}


void CSCEView::OnCellIfLoc(CPoint loc)
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("If%d",nCellID);

//创建图形对象    
	CCellIf *pIf = new CCellIf(strCellName,nCellID);
	//CPoint loc (iOriginCx, iOriginCy);
    pIf->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pIf->getNode();
    GetDocument()->AddObjectToDocument(pNode);  
}


void CSCEView::OnCellAlgorithmLoc(CPoint loc)
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("Algorithm%d",nCellID);

//创建图形对象    
	CCellAlgorithm *pAlgorithm = new CCellAlgorithm(strCellName,nCellID);
	//CPoint loc (iOriginCx, iOriginCy);
    pAlgorithm->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pAlgorithm->getNode();
    GetDocument()->AddObjectToDocument(pNode);  
}


void CSCEView::OnCellDSLoc(CPoint loc)
{
	//TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("DS%d",nCellID);

//创建图形对象    
	CCellDS *pDS = new CCellDS(strCellName,nCellID);
	//CPoint loc (iOriginCx, iOriginCy);
    pDS->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pDS->getNode();
    GetDocument()->AddObjectToDocument(pNode);  
}


void CSCEView::OnCellProcLoc(CPoint loc)
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("Proc%d",nCellID);

//创建图形对象    
	CCellProc *pProc = new CCellProc(strCellName,nCellID);
	//CPoint loc (iOriginCx, iOriginCy);
    pProc->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pProc->getNode();
    GetDocument()->AddObjectToDocument(pNode);  
}


void CSCEView::OnCellSQLLoc(CPoint loc)
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("SQL%d",nCellID);

//创建图形对象    
	CCellSQL *pSQL = new CCellSQL(strCellName,nCellID);
//	CPoint loc (iOriginCx, iOriginCy);
    pSQL->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pSQL->getNode();
    GetDocument()->AddObjectToDocument(pNode);  
}


void CSCEView::OnCellDllLibLoc(CPoint loc)
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("DllLib%d",nCellID);

//创建图形对象    
	CCellDllLib *pDllLib = new CCellDllLib(strCellName,nCellID);
	//CPoint loc (iOriginCx, iOriginCy);
    pDllLib->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pDllLib->getNode();
    GetDocument()->AddObjectToDocument(pNode);  
}


void CSCEView::OnCellDllCallLoc(CPoint loc)
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("DllCall%d",nCellID);

//创建图形对象    
	CCellDllCall *pDllCall = new CCellDllCall(strCellName,nCellID);
	//CPoint loc (iOriginCx, iOriginCy);
    pDllCall->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pDllCall->getNode();
    GetDocument()->AddObjectToDocument(pNode);  
}


void CSCEView::OnCellLogLoc(CPoint loc)
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("Log%d",nCellID);

//创建图形对象    
	CCellLog *pLog = new CCellLog(strCellName,nCellID);
	//CPoint loc (iOriginCx, iOriginCy);
    pLog->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pLog->getNode();
    GetDocument()->AddObjectToDocument(pNode);  
}

void CSCEView::OnCellSleepLoc(CPoint loc)
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("Sleep%d",nCellID);

//创建图形对象    
	CCellSleep *pFile = new CCellSleep(strCellName,nCellID);
	//CPoint loc (iOriginCx, iOriginCy);
    pFile->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pFile->getNode();
    GetDocument()->AddObjectToDocument(pNode);  
}
			
void CSCEView::OnCellFileLoc(CPoint loc)
{
	// TODO: Add your command handler code here
//基本数据
    UINT nCellID = CSCEDoc::getGInfo()->mkCellID();
	CString strCellName;
	strCellName.Format("File%d",nCellID);
	//创建图形对象    
	CCellFile *pFile = new CCellFile(strCellName,nCellID);
	//CPoint loc (iOriginCx, iOriginCy);
    pFile->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pFile->getNode();
    GetDocument()->AddObjectToDocument(pNode);  
}

void CSCEView::OnBuildCompile()
{
	CSCEDoc* pDoc = (CSCEDoc*)GetDocument();
	pDoc->Compile();
}
void CSCEView::OnLButtonUp(UINT nFlags, CPoint point) 
{
	// TODO: Add your message handler code here and/or call default
	CClientDC dc(this);
	OnPrepareDC(&dc); 
	CPoint pointLP = point;
	dc.DPtoLP(&pointLP);
			

	switch(m_nSelection)
	{
		case SME_NULL:
			break;
		case SME_START:
			OnCellStartLoc(pointLP);
			break;
		case	SME_VAR:
			OnCellVarLoc(pointLP);
			break;
    case SME_ASSIGN:
			OnCellAssignLoc(pointLP);
			break;
		case SME_ALGORITHM:
			OnCellAlgorithmLoc(pointLP);
			break;
		case SME_IF:
			OnCellIfLoc(pointLP);
			break;
		case SME_DS:
			OnCellDSLoc(pointLP);
			break;
		case SME_SQL:
			OnCellSQLLoc(pointLP);
			break;
		case SME_PROC:

			OnCellProcLoc(pointLP);
			break;
		case SME_FILE:
			OnCellFileLoc(pointLP);
			break;
		case SME_RECVMSG:
			OnCellRecvmsgLoc(pointLP);
			break;
		case SME_SENDMSG:
			OnCellSendmsgLoc(pointLP);
			break;
		case SME_LOG:
			OnCellLogLoc(pointLP);
			break;
		case SME_EXIT:
			OnCellEndLoc(pointLP);
			break;
		case SME_DLLLIB:
			OnCellDllLibLoc(pointLP);
			break;
		case SME_DLLCALL:
			OnCellDllCallLoc(pointLP);
			break;
		case SME_SLEEP:
			OnCellSleepLoc(pointLP);
			break;
		default:
			break;
	}
	m_nSelection = SME_NULL;

	CGoGridView::OnLButtonUp(nFlags, point);
}
void CSCEView::OnCellEnd() 
{
	// TODO: Add your command handler code here
	m_nSelection = SME_EXIT;
}
void CSCEView::OnCellSendmsg() 
{
	// TODO: Add your command handler code here
	m_nSelection = SME_SENDMSG;
}
void CSCEView::OnCellRecvmsg() 
{
	// TODO: Add your command handler code here
	m_nSelection = SME_RECVMSG;
}

void CSCEView::OnButtonAlgo() 
{
	// TODO: Add your command handler code here
	m_nSelection = SME_ALGORITHM;
}

void CSCEView::OnButtonAssign() 
{
	// TODO: Add your command handler code here
	m_nSelection = SME_ASSIGN;
}

void CSCEView::OnButtonDs() 
{
	// TODO: Add your command handler code here
	m_nSelection = SME_DS;
}

void CSCEView::OnButtonExit() 
{
	// TODO: Add your command handler code here
	m_nSelection = SME_EXIT;
}

void CSCEView::OnButtonFile() 
{
	// TODO: Add your command handler code here
	m_nSelection = SME_FILE;
}

void CSCEView::OnButtonIf() 
{
	// TODO: Add your command handler code here
	m_nSelection = SME_IF;
}

void CSCEView::OnButtonProc() 
{
	// TODO: Add your command handler code here
	m_nSelection = SME_PROC;
}

void CSCEView::OnButtonSql() 
{
	// TODO: Add your command handler code here
	m_nSelection = SME_SQL;
}

void CSCEView::OnButtonStart() 
{
	// TODO: Add your command handler code here
	m_nSelection = SME_START;
}

void CSCEView::OnButtonVar() 
{
	// TODO: Add your command handler code here
	m_nSelection = SME_VAR;
}
void CSCEView::OnButtonSendmsg()
{
	// TODO: Add your command update UI handler code here
	m_nSelection = SME_SENDMSG;
}
void CSCEView::OnButtonRecvmsg()
{
	// TODO: Add your command update UI handler code here
	m_nSelection = SME_RECVMSG;
}
void CSCEView::OnButtonDllLib()
{
	m_nSelection = SME_DLLLIB;
}
void CSCEView::OnButtonDllCall()
{
	m_nSelection = SME_DLLCALL;
}
void CSCEView::OnButtonLog()
{
	m_nSelection = SME_LOG;
}

void CSCEView::OnButtonSleep()
{
	m_nSelection = SME_SLEEP;
}

void CSCEView::OnUpdateButtonSleep(CCmdUI* pCmdUI)
{
	if(m_nSelection == SME_SLEEP)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}
	
void CSCEView::OnUpdateButtonDllLib(CCmdUI* pCmdUI)
{
	if(m_nSelection == SME_DLLLIB)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}

void CSCEView::OnUpdateButtonDllCall(CCmdUI* pCmdUI)
{
	if(m_nSelection == SME_DLLCALL)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}

void CSCEView::OnUpdateButtonLog(CCmdUI* pCmdUI)
{
	if(m_nSelection == SME_LOG)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}

	
void CSCEView::OnUpdateButtonAlgo(CCmdUI* pCmdUI) 
{
	if(m_nSelection == SME_ALGORITHM)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}


void CSCEView::OnUpdateButtonAssign(CCmdUI* pCmdUI) 
{
		if(m_nSelection == SME_ASSIGN)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}

void CSCEView::OnUpdateButtonDs(CCmdUI* pCmdUI) 
{
		if(m_nSelection == SME_DS)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}

void CSCEView::OnUpdateButtonExit(CCmdUI* pCmdUI) 
{
	if(m_nSelection == SME_EXIT)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}

void CSCEView::OnUpdateButtonFile(CCmdUI* pCmdUI) 
{
	// TODO: Add your command update UI handler code here
	if(m_nSelection == SME_FILE)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}

void CSCEView::OnUpdateButtonIf(CCmdUI* pCmdUI) 
{
	// TODO: Add your command update UI handler code here
	if(m_nSelection == SME_IF)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}

void CSCEView::OnUpdateButtonProc(CCmdUI* pCmdUI) 
{
	// TODO: Add your command update UI handler code here
	if(m_nSelection == SME_PROC)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}

void CSCEView::OnUpdateButtonSql(CCmdUI* pCmdUI) 
{
	// TODO: Add your command update UI handler code here
	if(m_nSelection == SME_SQL)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);
	
}
void CSCEView::OnUpdateButtonStart(CCmdUI* pCmdUI) 
{
	// TODO: Add your command update UI handler code here
	if(m_nSelection == SME_START)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}
void CSCEView::OnUpdateButtonVar(CCmdUI* pCmdUI) 
{
	// TODO: Add your command update UI handler code here
	if(m_nSelection == SME_VAR)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}


void CSCEView::OnUpdateButtonSendmsg(CCmdUI* pCmdUI) 
{
	// TODO: Add your command update UI handler code here
	if(m_nSelection == SME_SENDMSG)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}
void CSCEView::OnUpdateButtonRecvmsg(CCmdUI* pCmdUI) 
{
	// TODO: Add your command update UI handler code here
	if(m_nSelection == SME_RECVMSG)
		pCmdUI->SetCheck(TRUE);
	else
		pCmdUI->SetCheck(FALSE);

}

void CSCEView::OnViewScalesub10() 
{
	SetScale(GetScale()-10);
}

void CSCEView::OnViewScaleadd10() 
{

	// zoom in, stay centered.

    CRect rectBefore;
    GetClientRectLP(&rectBefore);
    CSize sizehalf((rectBefore.right-rectBefore.left)/2, (rectBefore.bottom-rectBefore.top)/2);
	CPoint ptCenter = rectBefore.TopLeft() + sizehalf;

	SetScale(GetScale()+10);

    CRect rectAfter;
    GetClientRectLP(&rectAfter);
    CSize sizehalf2((rectAfter.right-rectAfter.left)/2, (rectAfter.bottom-rectAfter.top)/2);

    CPoint ptTopLeft = ptCenter - sizehalf2;  
    ScrollToPoint(ptTopLeft);   // DP


}

void CSCEView::OnViewSuperzoom() 
{
	DoBirdsEyeView();
}

void CSCEView::OnViewScaletofit() 
{
    GetDocument()->SetMinSize(CSize(100,100));    // make sure the doc doesn't have too big a default min size
	SetScaleToFit();
}



void CSCEView::OnViewScale100()
{
    SetScale(100);
    Invalidate() ;
    UpdateWindow() ;    
}
/*
void CSCEView::OnUpdateViewScale100(CCmdUI* pCmdUI)
{
    pCmdUI->SetCheck( (GetScale() == 100) ? TRUE : FALSE ) ;      
}
*/


void CSCEView::OnActivateView(BOOL bActivate, CView* pActivateView, CView* pDeactiveView) 
{
	// TODO: Add your specialized code here and/or call the base class
	if(	GetApp()->m_bClose)
		return;
	   SetGridSkew(0);     
	//	SetGridWidth(50);
	//	SetGridHeight(50);

   SetGridStyle(GridLine);
//	SetGridStyle(GridDot);
SetGridOrigin(CPoint(0,0));
	long id;
	if(bActivate)
		{
		mapDoc::iterator it;
		for(it = m_nDoc.begin();it != m_nDoc.end();it++)
		{
			CSCEDoc* pDoc = (*it).second;
			POSITION pos = pDoc->GetFirstViewPosition();
			while(pos != NULL)
			{
				CSCEView *pView = (CSCEView *)pDoc->GetNextView(pos);
				if(pView == pActivateView)
				{
					id = (*it).first;
					m_pPal->OnActivate(id);
					break;
				}
			}
		}
		}
	
	CView::OnActivateView(bActivate, pActivateView, pDeactiveView);
}

void CSCEView::OnCellAlgoLoc(CPoint loc)
{
	// TODO: Add your command handler code here
//基本数据
  UINT nCellID = CSCEDoc::getGInfo()->mkCellID();//2002-12
	CString strCellName;
	strCellName.Format("Algorithm%d",nCellID);

//创建图形对象    
	CCellAlgorithm *pAlgorithm = new CCellAlgorithm(strCellName,nCellID);
//	CPoint loc (iOriginCx, iOriginCy);
    pAlgorithm->createNode(loc);
	
//增加到文档对象中
	CRecordNode *pNode = pAlgorithm->getNode();
    GetDocument()->AddObjectToDocument(pNode);  

}
