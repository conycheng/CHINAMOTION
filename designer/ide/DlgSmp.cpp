/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */

#include "stdafx.h"

#include "golib.h"  //GO++ header
#include "goapp.h"  //GO++ header
#include "SCE.h"

#include "resource.h"
#include "SCEDoc.h"
#include "GInfo.h"
#include "DlgSMP.h"

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

class CSCEApp;
/////////////////////////////////////////////////////////////////////////////
// CDlgSmp dialog


CDlgSmp::CDlgSmp(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgSmp::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgSmp)
	m_Name = _T("");
	m_Flag = _T("");
	//}}AFX_DATA_INIT
}


void CDlgSmp::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgSmp)
	DDX_Control(pDX, IDC_LIST1, m_List);
	DDX_Text(pDX, IDC_EDIT1, m_Name);
	DDX_CBString(pDX, IDC_COMBO2, m_Flag);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgSmp, CDialog)
	//{{AFX_MSG_MAP(CDlgSmp)
	ON_BN_CLICKED(IDC_BUTTON1, OnButton1)
	ON_BN_CLICKED(IDC_BUTTON2, OnButton2)
	ON_BN_CLICKED(IDC_BUTTON3, OnButton3)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CDlgSmp message handlers

BOOL CDlgSmp::OnInitDialog() 
{
	CDialog::OnInitDialog();
	
	CListCtrl* list = (CListCtrl*)GetDlgItem(IDC_LIST1);
	list->InsertColumn(1,"执行模板名字",LVCFMT_LEFT,100);
	list->InsertColumn(0,"接收的消息",LVCFMT_LEFT,100);
	list->SetExtendedStyle(list->GetExtendedStyle()|LVS_EX_FULLROWSELECT);

	
	
	int cc = m_nFollowList.size();
	long ii = 0;
	for(FollowList::iterator it = m_nFollowList.begin();
					it != m_nFollowList.end();it ++)
	{
		FOLLOW follow;
		follow.Name = (*it).second.Name;
		follow.RecvMsg = (*it).second.RecvMsg;
		
		m_List.InsertItem(ii,follow.RecvMsg);
//		CString msg;
//		msg = "'" + follow.RecvMsg + "'";
		m_List.SetItem(ii++,1,LVIF_TEXT,
			//msg,//
			follow.Name,
			0,0,0,0);
	}

	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}
/////////////////////////////////////////////////////////////////////////////
// CDlgSmpDetail dialog


CDlgSmpDetail::CDlgSmpDetail(CWnd* pParent /*=NULL*/)
	: CDialog(CDlgSmpDetail::IDD, pParent)
{
	//{{AFX_DATA_INIT(CDlgSmpDetail)
//	m_Name = _T("");
//	m_Message = _T("");
	//}}AFX_DATA_INIT
}


void CDlgSmpDetail::DoDataExchange(CDataExchange* pDX)
{
	CDialog::DoDataExchange(pDX);
	//{{AFX_DATA_MAP(CDlgSmpDetail)
	DDX_CBString(pDX, IDC_COMBO_NAME, m_Name);
	DDX_Text(pDX, IDC_EDIT_MESSAGE, m_Message);
	//}}AFX_DATA_MAP
}


BEGIN_MESSAGE_MAP(CDlgSmpDetail, CDialog)
	//{{AFX_MSG_MAP(CDlgSmpDetail)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

void CDlgSmpDetail::InitComboBox()
{

	CComboBox* combo = (CComboBox*)GetDlgItem(IDC_COMBO_NAME);
	combo->ResetContent();
	mapSMPNames::iterator it;
	int i = 0;
	for(it = m_nSMPNames.begin();it != m_nSMPNames.end();it++)
		combo->InsertString(i++,(*it).second);

	combo->SelectString(0,m_Name);
}

void CDlgSmpDetail::UpdateComboBox()
{

}

BOOL CDlgSmpDetail::OnInitDialog() 
{
	CDialog::OnInitDialog();
	InitComboBox();
	return TRUE;  // return TRUE unless you set the focus to a control
	              // EXCEPTION: OCX Property Pages should return FALSE
}

/////////////////////////////////////////////////////////////////////////////
// CDlgSmpDetail message handlers

void CDlgSmp::OnButton1() 
{
	CDlgSmpDetail		detail;
	BOOL bRepeated = FALSE;
	if(detail.DoModal() == IDOK)
	{
		if(detail.m_Name != "" && detail.m_Message != "")
		{
			FollowList::iterator it;
			for(it = m_nFollowList.begin();
					it != m_nFollowList.end();it++)
					{
						if(((*it).second).Name == detail.m_Name)
						{
							bRepeated = TRUE;
							break;
						}
					}
			if(!bRepeated)
			{
				int id = m_List.GetItemCount( );
				m_List.InsertItem(id,detail.m_Message);
				m_List.SetItem(id,1,LVIF_TEXT,detail.m_Name,0,0,0,0);
			}
			else
				CUtils::ErrorMsg("重复的模板名字,增加失败");
		}
	}
	FollowQueue();		
}


void CDlgSmp::OnButton2() 
{
	int id = m_List.GetItemIndex();
	if(m_List.GetItemIndex() < 0)
		{
		AfxMessageBox("请选定行");//late
		return;
		}


	CDlgSmpDetail		detail;

	detail.m_Name = m_List.GetItemText(m_List.GetItemIndex(),1);
	detail.m_Message = m_List.GetItemText(m_List.GetItemIndex(),0);
	if(detail.DoModal() == IDOK)
	{
		if(detail.m_Name != "" && detail.m_Message != "")
		{
			m_List.SetItem(id,1,LVIF_TEXT,detail.m_Name,0,0,0,0);
			m_List.SetItem(id,0,LVIF_TEXT,detail.m_Message,0,0,0,0);
		/*	CString msg = detail.m_Message;
			msg = msg.Mid(1);
			msg = msg.Left(msg.GetLength() - 1);
			m_List.SetItem(id,1,LVIF_TEXT,
				msg,//detail.m_Message,
				0,0,0,0);
				*/
		}
	}

	FollowQueue();
}

void CDlgSmp::OnButton3() 
{	
	CString title;

	title = m_List.GetItemText(m_List.GetItemIndex(),1);
	if(title == "")
		return;

	title = "确定要删除名为[" + title + "]的模板关系";
	
	if(AfxMessageBox(title,
	MB_OKCANCEL|MB_ICONQUESTION|MB_DEFBUTTON2) == IDCANCEL)
	return;

	m_List.DeleteItem(m_List.GetItemIndex());
	FollowQueue();
}
/////////////////////////////////////////////////////////////////////////////
// CSListCtrl

CSListCtrl::CSListCtrl()
{
	m_nItem = -1;
}

CSListCtrl::~CSListCtrl()
{
}


BEGIN_MESSAGE_MAP(CSListCtrl, CListCtrl)
	//{{AFX_MSG_MAP(CSListCtrl)
	ON_NOTIFY_REFLECT(NM_CLICK, OnClick)
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSListCtrl message handlers

void CSListCtrl::OnClick(NMHDR* pNMHDR, LRESULT* pResult) 
{
  NM_LISTVIEW* pNMListView = (NM_LISTVIEW*) pNMHDR;
	m_nItem = pNMListView->iItem;
	
	*pResult = 0;
}

void CDlgSmpDetail::OnOK() 
{
	UpdateData(TRUE);
	if(m_Name == "" || m_Message == "")
		{
		AfxMessageBox("输入的数据不能为空!");
		return ;
		}
	CDialog::OnOK();
}

void CDlgSmp::OnOK() 
{
	UpdateData(TRUE);
	if(m_Flag == "")
		{
		AfxMessageBox("请设定起止标志");
		return;
		}
	CDialog::OnOK();
}
