/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef __DLGSMP_H__
#define __DLGSMP_H__
#include "GoRecNod.h"

#include "Base.h"
#include "CellObject.h"

#include "cellsmp.h"//"mainfrm.h"
/////////////////////////////////////////////////////////////////////////////
// CSListCtrl window

class CSListCtrl : public CListCtrl
{
// Construction
public:
	CSListCtrl();

// Attributes
public:

// Operations
public:

// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CSListCtrl)
	//}}AFX_VIRTUAL

// Implementation
public:
	virtual ~CSListCtrl();

	// Generated message map functions
protected:
	//{{AFX_MSG(CSListCtrl)
	afx_msg void OnClick(NMHDR* pNMHDR, LRESULT* pResult);
	//}}AFX_MSG

	DECLARE_MESSAGE_MAP()
private:
		int m_nItem;
public:
	int GetItemIndex(){return m_nItem;}
};

/////////////////////////////////////////////////////////////////////////////
// CDlgSmp dialog


class CDlgSmp : public CDialog
{
// Construction
public:
	CDlgSmp(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgSmp)
	enum { IDD = IDD_DIALOG_SMP };
	CSListCtrl	m_List;
	CString	m_Name;
	CString	m_Flag;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgSmp)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgSmp)
	virtual BOOL OnInitDialog();
	afx_msg void OnButton1();
	afx_msg void OnButton2();
	afx_msg void OnButton3();
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
public:
	FollowList m_nFollowList;
private:
	void FollowQueue(){
	long cc = m_List.GetItemCount( );
			m_nFollowList.clear();
			for(long i = 0;i < cc ;i++)
			{
				FOLLOW follow;
				follow.Name = m_List.GetItemText(i,1);
				follow.RecvMsg = m_List.GetItemText(i,0);
				m_nFollowList.insert(std::make_pair(i,follow));
			}
	}
};
/////////////////////////////////////////////////////////////////////////////
// CDlgSmpDetail dialog

class CDlgSmpDetail : public CDialog
{
// Construction
public:
	CDlgSmpDetail(CWnd* pParent = NULL);   // standard constructor

// Dialog Data
	//{{AFX_DATA(CDlgSmpDetail)
	enum { IDD = IDD_DIALOG_SMP_DETAIL };
	CString	m_Name;
	CString	m_Message;
	//}}AFX_DATA


// Overrides
	// ClassWizard generated virtual function overrides
	//{{AFX_VIRTUAL(CDlgSmpDetail)
	protected:
	virtual void DoDataExchange(CDataExchange* pDX);    // DDX/DDV support
	//}}AFX_VIRTUAL

// Implementation
protected:

	// Generated message map functions
	//{{AFX_MSG(CDlgSmpDetail)
	virtual BOOL OnInitDialog();
	virtual void OnOK();
	//}}AFX_MSG
	DECLARE_MESSAGE_MAP()
public:
	void InitComboBox();
	void UpdateComboBox();
};

#endif __DLGSMP_H__
