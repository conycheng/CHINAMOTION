/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// BuildMsg.h: interface for the CBuildMsg class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_BUILDMSG_H__8C13A594_9CC2_4911_B1FC_B7D4F1E33C14__INCLUDED_)
#define AFX_BUILDMSG_H__8C13A594_9CC2_4911_B1FC_B7D4F1E33C14__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

class CBuildMsg  
{
public:
	CBuildMsg();
	virtual ~CBuildMsg();

private:
	static CEdit *m_wndEdit;
public:
	static void GetInstance(CEdit *e)
	{
		m_wndEdit = e;
	}

public:
	static void Clear()
		{
		m_wndEdit->SetWindowText("");
		}

	static void WriteGeneral(CString msg)
		{
			m_wndEdit->ReplaceSel(msg);
			m_wndEdit->ReplaceSel("\r\n");
		}
	static void WriteLine(CString title,CString err)
		{
			m_wndEdit->ReplaceSel(title);
			m_wndEdit->ReplaceSel(":\t");
			m_wndEdit->ReplaceSel(err);
			m_wndEdit->ReplaceSel("\r\n");
		}
	static void WriteCell(CString strCellName,CString err)
		{
			m_wndEdit->ReplaceSel("名为\"");
			m_wndEdit->ReplaceSel(strCellName);
			m_wndEdit->ReplaceSel("\"的元素错误:\t");
			
			m_wndEdit->ReplaceSel(err);
			m_wndEdit->ReplaceSel("\r\n");
		
		}
};

#endif // !defined(AFX_BUILDMSG_H__8C13A594_9CC2_4911_B1FC_B7D4F1E33C14__INCLUDED_)
