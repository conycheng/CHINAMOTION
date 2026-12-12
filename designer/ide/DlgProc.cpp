/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// DlgProc.cpp : implementation file
//

#include "stdafx.h"
#include "resource.h"
#include "SCEDoc.h"
#include "GInfo.h"
#include "DlgProc.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CDlgProc dialog


CDlgProc::CDlgProc(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgProc::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgProc)
	m_strDS = _T("");
	m_strName = _T("");
	m_strParamType = _T("");
	m_strParamValue = _T("");
	m_strParamDirect = _T("");
	//}}AFX_DATA_INIT
	m_nParamCounts = 0;

}


void CDlgProc::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgProc)
	DDX_Control(pDX, IDC_COMBO_DSS, m_cboDS);
	DDX_Control(pDX, IDC_COMBO_TYPE, m_cboType);
	DDX_Control(pDX, IDC_COMBO_VAR, m_cboVar);
	DDX_Control(pDX, IDC_COMBO_DIRECT, m_cboDirect);
	DDX_Control(pDX, IDC_LIST_PARAMS, m_lstParamList);
	DDX_Text(pDX, IDC_COMBO_TYPE, m_strParamType);
	DDX_Text(pDX, IDC_COMBO_VAR, m_strParamValue);
	DDX_Text(pDX, IDC_COMBO_DIRECT, m_strParamDirect);
	DDX_Text(pDX, IDC_EDIT_PROC_NAME, m_strName);
	DDX_Text(pDX, IDC_COMBO_DSS, m_strDS);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgProc, CDialog)
	//{{AFX_MSG_MAP(CDlgProc)
	ON_BN_CLICKED(IDC_BUTTON_ADD, OnParamAdd)
	ON_BN_CLICKED(IDC_BUTTON_DEL, OnParamDel)
	ON_WM_SHOWWINDOW()
	ON_CBN_SELCHANGE(IDC_COMBO_TYPE, OnSelchangeComboType)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgProc message handlers

void CDlgProc::OnParamAdd() 
{
	// TODO: Add your control notification handler code here
	UpdateData(TRUE);
	if(m_nParamCounts >= MAX_PARAM_COUNTS){
		AfxMessageBox("超出参数个数!");
		return;
	}

	if(m_strParamValue == ""){
		AfxMessageBox("参数不能为空!");
		return;
	}

	CString strItem;
	strItem.Format("%d",m_nParamCounts);
	m_lstParamList.InsertItem(m_nParamCounts,strItem);

	//m_cboType.GetLBText(m_cboType.GetCurSel(),strItem);
	m_lstParamList.SetItemText(m_nParamCounts,1,m_strParamType);
	
	//m_cboDirect.GetLBText(m_cboDirect.GetCurSel(),strItem);
	m_lstParamList.SetItemText(m_nParamCounts,2,m_strParamDirect);

	//m_cboVar.GetLBText(m_cboVar.GetCurSel(),strItem);
	m_lstParamList.SetItemText(m_nParamCounts,3,m_strParamValue);

	m_nParamCounts++;	
}

void CDlgProc::OnParamDel() 
{
	// TODO: Add your control notification handler code here
	POSITION pos = m_lstParamList.GetFirstSelectedItemPosition();
	if(pos == 0)
		return;

	int nItem = m_lstParamList.GetNextSelectedItem(pos);
	m_lstParamList.DeleteItem(nItem);

	m_nParamCounts--;
	
	CString strItem;
	for(int i=0; i<m_nParamCounts; i++){		
		strItem.Format("%d",i);
		m_lstParamList.SetItemText(i,0, strItem);
	}	
}

void CDlgProc::OnOK() 
{
	// TODO: Add extra validation here
	//在这里做合法性数据检查
	//eg 
	//if(FALSE){
	//	AfxMessageBox("输入错误!");
	//  return;
	//}
	

	for(int i=0; i<m_nParamCounts; i++)
		for(int j=0; j<3; j++)
			m_strParams[i][j] = m_lstParamList.GetItemText(i,j+1);
	
	CDialog::OnOK();
}

void CDlgProc::OnShowWindow(BOOL bShow, UINT nStatus) 
{
	CDialog::OnShowWindow(bShow, nStatus);
	
	// TODO: Add your message handler code here
	m_cboDirect.AddString("INPUT");
	m_cboDirect.AddString("OUTPUT");
	m_cboDirect.SetCurSel(0);

	//向Type Combox加入数据，
	m_cboType.ResetContent();
	CGInfo *gInfo = CSCEDoc::getGInfo();
	
	CStringList *pList = &(gInfo->m_DataTypeList);
	int nCounts = pList->GetCount();
	for(int i=0; i<nCounts; i++){
		POSITION pos = pList->FindIndex(i);
		m_cboType.AddString(pList->GetAt(pos));
	}
	m_cboType.SetCurSel(m_cboType.FindString(0,"STRING"));

	//查找数据源DS的Cell
	m_cboDS.ResetContent();
	
	pList = &(gInfo->getCellName(SME_DS));
	nCounts = pList->GetCount();
	for(i=0; i<nCounts; i++){
		POSITION pos = pList->FindIndex(i);
		m_cboDS.AddString(pList->GetAt(pos));
	}
	m_cboDS.SetCurSel(m_cboDS.FindString(0,m_strDS));
	
	//向Var Combox加入数据，
	m_cboVar.ResetContent();
	
	pList = &(gInfo->getVarName(XMLSTRING)); //&(gInfo->m_VarNameList);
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
	m_lstParamList.InsertColumn(2,"方向");
	m_lstParamList.SetColumnWidth(2, 70);
	m_lstParamList.InsertColumn(3,"参数值");	
	m_lstParamList.SetColumnWidth(3, 170);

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
		for(j=1; j<4; j++){
			m_lstParamList.SetItemText(i, j, m_strParams[i][j-1]);
		}
	}
	//显示完成	
}

void CDlgProc::OnSelchangeComboType() 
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
