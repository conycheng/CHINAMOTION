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

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif


BOOL CSCEApp::Compile()
{
	//clear msg panel
	CBuildMsg::Clear();

//	AfxMessageBox("开始编译!");
	POSITION pos = pDocTemplate->GetFirstDocPosition();
	while(pos != NULL)
	{
		CSCEDoc* pDoc = (CSCEDoc*)pDocTemplate->GetNextDoc(pos);
		if(!pDoc->Compile())
		{
		//	CUtils::InfoMsg("元素编译错误");
			CBuildMsg::WriteGeneral("元素编译错误");
			return FALSE;
		}
	}
	if(!m_nPalDoc->Compile())
		{
			//CUtils::InfoMsg("模板编译错误");
			CBuildMsg::WriteGeneral("模板编译错误");
			
			return FALSE;
		}
	//AfxMessageBox("编译成功!");
	return TRUE;
}

void CSCEApp::CreateXML()
{
//	if(AfxMessageBox("连接结束，是否保存文件?",
//		MB_YESNO|MB_ICONQUESTION|MB_DEFBUTTON3) == IDNO)
//		return ;
	ccfname = "";
	if(!Compile())
		return;

	//moved up by zhst begin
	CString msg;
	if(!m_nPalDoc->JudgeSettings(msg))
		{
		msg ="请在\"服务属性设置\"中设定" + msg;
//		CBuildMsg::WriteLine("设置问题",msg);
		return;
		}
	if(!m_nPalDoc->SMPJudgeFlag())
		{
		CBuildMsg::WriteLine("模板错误","请设置相关模板的起始属性！");
   return;   
  }
	//move up by zhst end

	/*
	BOOL bOpenFileDialog = FALSE;
	m_bNew  = TRUE;
	LPCTSTR lpszDefExt = "svc";
	LPCTSTR lpszFileName = "default";
	DWORD dwFlags = OFN_HIDEREADONLY | OFN_OVERWRITEPROMPT;
	LPCTSTR lpszFilter = "Service Scripts(*.svc)|*.svc||";
	
	
	CFileDialog *dlg = new CFileDialog(bOpenFileDialog,
		lpszDefExt, 
		lpszFileName,
		dwFlags,
		lpszFilter);
	*/
	CString m_nPathName1;
	CString m_nPrjName1;
	
	m_nPathName1 = m_nPrjName;
	int pos1 = m_nPathName1.ReverseFind('.');
	m_nPathName1 = m_nPathName1.Left(pos1);
	m_nPathName1 += ".svc";
	//if(dlg->DoModal() == IDOK)
	//{
	//	m_nPathName1 = dlg->GetPathName();
	//	m_nPrjName1 = dlg->GetFileName();
	//}
	//else
	//	return ;
	
//	CString Msg;
//	Msg = "服务已经保存在文件\"" + m_nPathName1 + "\"中了";
//	AfxMessageBox(Msg);

	ccfname = m_nPathName1.GetBuffer(m_nPathName1.GetLength());
	if(ccfname==""){
		char DEFAULT_SVC_FILENAME[]= "c:\\test.svc";
		CString msg = "文件默认保存在\"";
		msg += DEFAULT_SVC_FILENAME ;
		msg += "\"";
		AfxMessageBox(msg);
		ccfname = DEFAULT_SVC_FILENAME;
	}
	CFile f;
	int count = 0;

	WriteXMLHead(f);
	WriteServiceInfo(f);

	/*
	POSITION pos1 = pDocTemplate->GetFirstDocPosition();
	while(pos1 != NULL)
	{
		CSCEDoc* pDoc = (CSCEDoc*)pDocTemplate->GetNextDoc(pos1);
		int size = pDoc->getCellObjCount();
		if(size <= 0){
			CString smpName = pDoc->GetTitle();
			int pos = smpName.Find(".smp");
			smpName = smpName.Left(pos);
			smpName = "名为" + smpName + "的模板为空，请检查";
			AfxMessageBox(smpName);
			return;
		}
	}
	*/
	
	POSITION pos = pDocTemplate->GetFirstDocPosition();
	while(pos != NULL)
	{
		CSCEDoc* pDoc = (CSCEDoc*)pDocTemplate->GetNextDoc(pos);
		pDoc->CreateXML(f);
		count ++;
	}
	
	if(count > 1){
		if(m_nPalDoc->SMPJudgeFlag()){
			m_nPalDoc->CreateSMPRelation(f);
		}else{
			//AfxMessageBox("请设置相关模板的起始属性！");
			WriteXMLEnd(f);
			return;   
		}
	}

	WriteXMLEnd(f);
	msg.Format( "编译成功，文件已经保存在\n%s！",ccfname.c_str());

	if(m_pPal != NULL)
	m_pPal->Msg(msg);
	else
		{
	msg.Format( "编译成功，文件保存在\n%s！",ccfname.c_str());

	CBuildMsg::WriteGeneral(msg);
	}
}

void CSCEApp::WriteXMLHead(CFile& f)
{
	CString s = "<?xml version=\"1.0\" encoding=\"ISO8859-1\" standalone=\"no\"?>\r\n";
	s += "<!DOCTYPE smpxml SYSTEM \"smpxml.dtd\">\r\n";
	s += "<smpxml>\r\n";
	f.Open(ccfname.c_str(),//DEFAULT_SVC_PATH,
		CFile::modeCreate|CFile::modeWrite);
//	f.SeekToEnd();
	f.Write(s,strlen(s));//2002
//	f.Close();
}

void CSCEApp::WriteServiceInfo(CFile& f)
{
	CString s;
	s = "\t<description>\r\n";
	/*
	s += "\t\t<Introduction>通过图形界面生成的业务文件</Introduction>\r\n";
	s += "\t\t<VSP_ID>cmims</VSP_ID>\r\n";
	s += "\t\t<Service_Id>3</Service_Id>\r\n";
	s += "\t\t<Fee_User_Type>0</Fee_User_Type>\r\n";
	s += "\t\t<Fee_Type>05</Fee_Type>\r\n";
	s += "\t\t<Fee_Code>8</Fee_Code>\r\n";
	s += "\t</description>\r\n\r\n";
	*/

	s += "\t\t<Introduction>" + m_nPalDoc->m_Introduction  + "</Introduction>\r\n";
	s += "\t\t<VSP_ID>" + m_nPalDoc->m_VSPID + "</VSP_ID>\r\n";
	s += "\t\t<Service_Id>" + m_nPalDoc->m_ServiceID + "</Service_Id>\r\n";
	s += "\t\t<Fee_User_Type>" + m_nPalDoc->GetFeeUserType() + "</Fee_User_Type>\r\n";
	s += "\t\t<Fee_Type>" + m_nPalDoc->GetFeeType() + "</Fee_Type>\r\n";
	s += "\t\t<Fee_Code>" + m_nPalDoc->m_FeeCode + "</Fee_Code>\r\n";
	s += "\t</description>\r\n\r\n";
	
	f.Write(s,strlen(s));
}

void CSCEApp::WriteXMLEnd(CFile& f)
{
	CString s = "</smpxml>\r\n";
//	f.Open(DEFAULT_SVC_PATH,CFile::modeNoTruncate|CFile::modeWrite);
//	f.SeekToEnd();
	f.Write(s,strlen(s));
	f.Close();
}
