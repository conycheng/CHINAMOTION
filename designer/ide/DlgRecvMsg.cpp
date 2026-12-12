/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DlgRecvMsg.cpp : implementation file
//

#include "stdafx.h"
#include "resource.h"
#include "SCEDoc.h"
#include "GInfo.h"
#include "DlgRecvMsg.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDlgRecvMsg dialog


CDlgRecvMsg::CDlgRecvMsg(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgRecvMsg::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgRecvMsg)
	m_strCmd = _T("");
	m_strSeperate = _T("");
	m_strParamType = _T("");
	m_strParamValue = _T("");
	m_nParamCounts = 0;
	m_bSensitivity = FALSE;
	//}}AFX_DATA_INIT
	for(int i=0; i<MAX_PARAM_COUNTS; i++)
		m_bNewVar[i] = FALSE;

}


void CDlgRecvMsg::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgRecvMsg)
	DDX_Text(pDX, IDC_EDIT_CMD, m_strCmd);
	DDV_MaxChars(pDX, m_strCmd, 32);
	DDX_Text(pDX, IDC_EDIT_SEPERATE, m_strSeperate);
	DDX_Control(pDX, IDC_COMBO_TYPE, m_cboType);
	DDX_Control(pDX, IDC_COMBO_VAR, m_cboVar);
	DDX_Control(pDX, IDC_LIST_PARAMS, m_lstParamList);
	DDX_Text(pDX,IDC_COMBO_TYPE, m_strParamType);
	DDX_Text(pDX,IDC_COMBO_VAR, m_strParamValue);
	DDV_MaxChars(pDX, m_strParamValue, 1000);
	DDX_Check(pDX, IDC_CHECK_SENSITIVITY, m_bSensitivity);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgRecvMsg, CDialog)
	//{{AFX_MSG_MAP(CDlgRecvMsg)
	ON_BN_CLICKED(IDC_BUTTON_ADD, OnParamAdd)
	ON_BN_CLICKED(IDC_BUTTON_DEL, OnParamDel)
	ON_WM_SHOWWINDOW()
	ON_CBN_SELCHANGE(IDC_COMBO_TYPE, OnSelchangeComboType)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgRecvMsg message handlers

void CDlgRecvMsg::OnParamAdd() 
{
	UpdateData(TRUE);
	// TODO: Add your control notification handler code here
	if(m_nParamCounts >= MAX_PARAM_COUNTS){
		AfxMessageBox("超出参数个数!");
		return;
	}

	if(m_strParamValue == ""){
		AfxMessageBox("输入接收变量!");
		return;
	}

	VAR_TYPE type;
	if(m_strParamValue[0] != '@')
		m_strParamValue = "@" + m_strParamValue;

	CGInfo *pGInfo = CSCEDoc::getGInfo();
	if(pGInfo->haveVarName(m_strParamValue,type)){
		//接收短信参数变量名已经存在!
		m_bNewVar[m_nParamCounts] = FALSE;		
	}else{
		m_bNewVar[m_nParamCounts] = TRUE;
		//新增加变量
		if(m_strParamType == "STRING") type = XMLSTRING;
		if(m_strParamType == "INT")    type = XMLINT;
		if(m_strParamType == "FLOAT")  type = XMLFLOAT;
		if(m_strParamType == "DATE")   type = XMLDATE;
		if(m_strParamType == "BOOL")   type = XMLBOOL;
		pGInfo->addVarName(m_strParamValue,type);
	}

	CString strItem;
	strItem.Format("%d",m_nParamCounts);
	m_lstParamList.InsertItem(m_nParamCounts,strItem);

	//m_cboType.GetLBText(m_cboType.GetCurSel(),strItem);
	m_lstParamList.SetItemText(m_nParamCounts,1,m_strParamType);
	
	//m_cboVar.GetLBText(m_cboVar.GetCurSel(),strItem);
	m_lstParamList.SetItemText(m_nParamCounts,2,m_strParamValue);

	m_nParamCounts++;		
}

void CDlgRecvMsg::OnParamDel() 
{
	// TODO: Add your control notification handler code here
	POSITION pos = m_lstParamList.GetFirstSelectedItemPosition();
	if(pos == 0)
		return;

	int nItem = m_lstParamList.GetNextSelectedItem(pos);
	CString strVarName = m_lstParamList.GetItemText(nItem,2);
	if(m_bNewVar[nItem] == TRUE){
		CGInfo *pGInfo = CSCEDoc::getGInfo();
		pGInfo->delVarName(strVarName);
	}
	m_lstParamList.DeleteItem(nItem);

	m_nParamCounts--;
	
	CString strItem;
	for(int i=0; i<m_nParamCounts; i++){		
		strItem.Format("%d",i);
		m_lstParamList.SetItemText(i,0, strItem);
	}		
}

void CDlgRecvMsg::OnOK() 
{
	// TODO: Add extra validation here
	//在这里做合法性数据检查
	//eg 
	//if(FALSE){
	//	AfxMessageBox("输入错误!");
	//  return;
	//}
	

	CGInfo *pGInfo = CSCEDoc::getGInfo();
	for(int i=0; i<m_nParamCounts; i++){
		for(int j=0; j<2; j++){
			m_strParams[i][j] = m_lstParamList.GetItemText(i,j+1);			
		}
	}
	for(i=m_nParamCounts; i<10; i++){
		m_strParams[i][0] = "";
		m_strParams[i][1] = "";
	}

	CDialog::OnOK();
}

void CDlgRecvMsg::OnShowWindow(BOOL bShow, UINT nStatus) 
{
	CDialog::OnShowWindow(bShow, nStatus);
	
	// TODO: Add your message handler code here
	//向Combox加入数据，
	m_cboType.ResetContent();
	CGInfo *gInfo = CSCEDoc::getGInfo();
	
	CStringList *pList = &(gInfo->m_DataTypeList);
	int nCounts = pList->GetCount();
	for(int i=0; i<nCounts; i++){
		POSITION pos = pList->FindIndex(i);
		m_cboType.AddString(pList->GetAt(pos));
	}
	m_cboType.SetCurSel(m_cboType.FindString(0,"STRING"));
		
	//向Combox加入数据，
	m_cboVar.ResetContent();
//	CGInfo *gInfo = CSCEDoc::getGInfo();
	
	pList = &(gInfo->getVarName(XMLSTRING));
	nCounts = pList->GetCount();
	for(i=0; i<nCounts; i++){
		POSITION pos = pList->FindIndex(i);
		m_cboVar.AddString(pList->GetAt(pos));
	}
	m_cboVar.SetCurSel(-1);


	m_lstParamList.InsertColumn(0,"编号");
	m_lstParamList.SetColumnWidth(0, 50);
	m_lstParamList.InsertColumn(1,"类型");
	m_lstParamList.SetColumnWidth(1, 70);
	m_lstParamList.InsertColumn(2,"保存到变量");	
	m_lstParamList.SetColumnWidth(2, 200);

	m_lstParamList.SetExtendedStyle(LVS_EX_FULLROWSELECT|LVS_REPORT|m_lstParamList.GetExtendedStyle());

	//显示已有数据
		//先计算m_nParamCounts
	int j=0;
	for(i=0; i<MAX_PARAM_COUNTS; i++)	{
		if(m_strParams[i][1] == ""){
			break;
		}
	}
	m_nParamCounts = i;

	for(i = 0; i < m_nParamCounts; i++){	
		CString tmp;
		tmp.Format("%d",i);
		m_lstParamList.InsertItem(i,tmp);
	}
	for(i=0; i<m_nParamCounts; i++)	{
		for(j=1; j<3; j++){
			m_lstParamList.SetItemText(i, j, m_strParams[i][j-1]);
		}

		//删除变量
		if(m_bNewVar[i] == TRUE)
			gInfo->delVarName(m_strParams[i][2]);
	}
	
	
}

void CDlgRecvMsg::OnSelchangeComboType() 
{
	// TODO: Add your control notification handler code here
	UpdateData(TRUE);
	//向变量名Combox加入数据，
	m_cboVar.ResetContent();
	CGInfo *gInfo = CSCEDoc::getGInfo();
	CStringList *pList = &(gInfo->getVarName());
	if(m_strParamType == "INT")	
		pList = &(gInfo->getVarName(XMLINT));  //只取INT变量
	if(m_strParamType == "FLOAT")	
		pList = &(gInfo->getVarName(XMLFLOAT));
	if(m_strParamType == "BOOL")	
		pList = &(gInfo->getVarName(XMLBOOL));
	if(m_strParamType == "DATE")	
		pList = &(gInfo->getVarName(XMLDATE));
	if(m_strParamType == "STRING")	
		pList = &(gInfo->getVarName(XMLSTRING));

	int nCounts = pList->GetCount();
	for(int i=0; i<nCounts; i++){
		POSITION pos = pList->FindIndex(i);
		m_cboVar.AddString(pList->GetAt(pos));
	}
	m_cboVar.SetCurSel(-1);			
}