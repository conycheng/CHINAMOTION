/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// Utils.h: interface for the CUtils class.
//
//////////////////////////////////////////////////////////////////////

#if !defined(AFX_UTILS_H__9A0CFD95_5D72_42C3_8287_143FE04AEA2E__INCLUDED_)
#define AFX_UTILS_H__9A0CFD95_5D72_42C3_8287_143FE04AEA2E__INCLUDED_

#if _MSC_VER > 1000
#pragma once
#endif // _MSC_VER > 1000

class CUtils  
{
public:
	static void ErrorMsg(CString msg);
	static void InfoMsg(CString msg);
	CUtils();
	virtual ~CUtils();

};
////////////////////////////////////////////////////////////////////////
// BrowseDirDialog.h
//////////////////////////////////////////////////////////////////////
class CBrowseDirDialog
{ 
public: 
CBrowseDirDialog(); 
virtual ~CBrowseDirDialog(); 
int DoBrowse(); 
CString m_Path; //存放返回的路径信息 
CString m_InitDir; //初始显示的路径名,默认为桌面 
CString m_SelDir; //打开对话框后,默认选中的目录名,缺省为根目录 
CString m_Title; //设置对话框中浏览信息的标题,默认为"打开" 
int m_ImageIndex; 
}; 

#endif // !defined(AFX_UTILS_H__9A0CFD95_5D72_42C3_8287_143FE04AEA2E__INCLUDED_)
