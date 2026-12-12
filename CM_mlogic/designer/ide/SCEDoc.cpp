/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
// SCEDoc.cpp : implementation of the CSCEDoc class
//

#include "stdafx.h"
#include "golib.h"  //GO++ header
#include "goapp.h"  //GO++ header
#include "SCE.h"

#include "GoRecNod.h"
#include "CellObject.h"
#include "CompileDlg.h"

#include "SCEDoc.h"

#include "godoc.h"
#include "GInfo.h"
#include "sceview.h"

#include <afxcoll.h>

#ifdef _DEBUG
#define new DEBUG_NEW
#undef THIS_FILE
static char THIS_FILE[] = __FILE__;
#endif

/////////////////////////////////////////////////////////////////////////////
// CSCEDoc
//UINT CSCEDoc::nCellID = 0;

IMPLEMENT_DYNCREATE(CSCEDoc, CGoDocument)

BEGIN_MESSAGE_MAP(CSCEDoc, CGoDocument)
	//{{AFX_MSG_MAP(CSCEDoc)
		// NOTE - the ClassWizard will add and remove mapping macros here.
//		ON_COMMAND(ID_BUILD_LINK,OnLinkXml)
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSCEDoc construction/destruction
void CSCEDoc::OnLinkXml()
{
	CFile f;
}

CSCEDoc::CSCEDoc()
{
	// TODO: add one-time construction code here
	m_pGInfo = new CGInfo();
	SetPaperColor(RGB(249,254,237));
}

CSCEDoc::~CSCEDoc()
{
	delete m_pGInfo;
}

BOOL CSCEDoc::OnNewDocument()
{

	if( ((CSCEApp*)AfxGetApp())->m_nCount ++ == 0)
	{
		GetApp()->SetStop(TRUE);
		return FALSE;
	}
	else
		GetApp()->SetStop(FALSE);

	if (!CDocument::OnNewDocument())
		return FALSE;
	
	// TODO: add reinitialization code here
	// (SDI documents will reuse this document)
    SetMinSize (CSize(21*GetUnitSize()/4,28*GetUnitSize()/4));   // half of the default size in default minimum
    SetDocumentSize (CSize(2*21*GetUnitSize(),2*28*GetUnitSize()));       // 2* (21 cm X 27) cm (sort of 8.5 x 11)

		long id = actSMP;

		m_nDoc.insert(std::make_pair(id,this));

		CString ss;
		ss.Format("SmpName%d.smp",id);
		ss = ((CSCEApp*)AfxGetApp())->m_nPathName  + ss;

		CDocument::SetPathName(ss);
	iid = id;

	Active acc;
	acc.smpid = id;
	acc.Name = ss;
	m_nDocs.insert(std::make_pair(id,acc));


	return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
// CSCEDoc serialization

void CSCEDoc::Serialize(CArchive& ar)
{
	CGoDocument::Serialize(ar);
	m_pGInfo->Serialize(ar);//modified by zhst,<2002-12-31>

	if(ar.IsStoring())
		{
		}
	else
		{
				long jj= viewid - 1;
				m_nDoc.insert(std::make_pair(jj,this));
		}
}

/////////////////////////////////////////////////////////////////////////////
// CSCEDoc diagnostics

#ifdef _DEBUG
void CSCEDoc::AssertValid() const
{
	CDocument::AssertValid();
}

void CSCEDoc::Dump(CDumpContext& dc) const
{
	CDocument::Dump(dc);
}
#endif //_DEBUG

/////////////////////////////////////////////////////////////////////////////

//遍历所有的CRecordNode对象，找出其中的Linked关系。
//同时把有“关系"的对于的CCellObject加入到CObArray中.
BOOL CSCEDoc::Compile()
{ 
	m_nCplWarnCounts = 0;    //编译警告数
	CString  strCplMsg = ""; //编译信息
	CString  strTmp = ""; 

	//将m_CellObjArray清空	
	m_CellObjArray.RemoveAll();
	m_ComiledObjArray.RemoveAll();

	m_pCompileDlg = new CCompileDlg();
	m_pCompileDlg->Create(IDD_DIALOG_COMPILE,NULL);
	m_pCompileDlg->ShowWindow(SW_HIDE);//SHOW);

	CBuildMsg::WriteGeneral("Compiling...");
	//定位"Start" Node.
	CGoObject *pObj = 0;
	
	UINT nObjCounts = GetObjectCount();	
	if(nObjCounts <=0 ){
		//m_pCompileDlg->logShow("没有元素可编译");
		CBuildMsg::WriteGeneral("错误: 没有元素可编译");
		return FALSE;
	}

//编译前复位所有Link关系
	POSITION pos = GetFirstObjectPos();
	int i=0;
	for(i=0; i<nObjCounts; i++)
	{
		pObj = GetNextObjectAtTop(pos);
		if(pObj->IsKindOf(RUNTIME_CLASS(CRecordNode))) //是CRecordNode对象
		{ 
			CRecordNode *pNode = (CRecordNode *)pObj;			
			CCellObject *pCell = pNode->getCellObj();
			if(pCell != 0)
				pCell->ResetLink();
		}
	} //for


	pos = GetFirstObjectPos();
	for(i=0; i<nObjCounts; i++)
	{
		pObj = GetNextObjectAtTop(pos);
		if(pObj->IsKindOf(RUNTIME_CLASS(CRecordNode))) //是CRecordNode对象
		{ 
			CRecordNode *pNode = (CRecordNode *)pObj;
			if(pNode->getNodePos() == CELL_START){
				 //m_pCompileDlg->logShow("开始编译Start元素");				 
				 CompileCell(pNode); //从"Start"开始遍历
				 strTmp.Format("编译结果: - %d warning(s)", m_nCplWarnCounts);
				 CBuildMsg::WriteGeneral(strTmp);
				 return TRUE;
			}
		}
	} //for
	if(i == nObjCounts)
		//m_pCompileDlg->logShow("逻辑缺少入口\"Start\"元素");
		CBuildMsg::WriteGeneral("错误: 逻辑缺少入口\"Start\"元素");

	return FALSE;
}

void CSCEDoc::CompileCell(CRecordNode *pNode)
{
	CString  strCplMsg = ""; //编译信息
	CString  strTmp1 = ""; 
	CString  strTmp2 = ""; 

	CRecordNode *pNode1 = pNode;
	
	pNode1->refCellData(); //图型数据反馈到CCellObject中
	CCellObject *pCellObj1 = pNode1->getCellObj();	

	//防止死循环，对于编译过的pNode的CellObj不在编译
	if(FindObj(&m_ComiledObjArray,pCellObj1))
		return;
	m_ComiledObjArray.Add(pCellObj1);
	//防止死循环结束

	pCellObj1->mkKVP();    //组装KVP数据，便于生成XML.
	m_CellObjArray.Add(pCellObj1);             //加入到CellObjArray中	
	//遍历所有outport
	UINT nToPorts = pCellObj1->getToPortCounts();
	//m_pCompileDlg->logShow("......有%d个Port", nToPorts);
	strTmp1 = pCellObj1->getCellName();
	strCplMsg.Format("编译%s,有%d个Port", (LPCTSTR)strTmp1, nToPorts);
	CBuildMsg::WriteGeneral(strCplMsg);
	if(nToPorts == 0){
		//m_pCompileDlg->logShow("没有To Port,是End元素");
		return ;
	}

	for(int j=1; j<=nToPorts; j++){
		CRecordNode *pNode2 = getToLinkedNode(pNode1, j);
		if(pNode2 == 0) {
			//m_pCompileDlg->logShow("\t............编译第%d个Port相Linked的元素：空", j);
			strCplMsg.Format("warning: -%s............第%d个Port没有连接",(LPCTSTR)strTmp1, j);
			m_nCplWarnCounts++;
			CBuildMsg::WriteGeneral(strCplMsg);
			continue;
		}
		CCellObject *pCellObj2 = pNode2->getCellObj();		
		//////////////////////////////////////////////
		//建立pCellObj1与pCellObj2的关系		
		pCellObj1->setLinkedObj(j,pCellObj2);
		pCellObj2->setLinkedObj(0,pCellObj1);
		//////////////////////////////////////////////	
		m_CellObjArray.Add(pCellObj2);             //加入到CellObjArray中		
		if(pNode1 == pNode2) //防止自己与自己的Linked编译的时候死循环.
			continue;

		//m_pCompileDlg->logShow("............编译第%d个Port相Linked的元素", j);
		strTmp2 = pCellObj2->getCellName();
		strCplMsg.Format("\t%s............第%d个Port连接的元素是:%s",(LPCTSTR)strTmp1, j, (LPCTSTR)strTmp2);
		CBuildMsg::WriteGeneral(strCplMsg);
		CompileCell(pNode2);
	}
	return;
}

CRecordNode* CSCEDoc::getToLinkedNode(CRecordNode *pNode, UINT nTagIndex)
{
	ASSERT(nTagIndex > 0);

	if(nTagIndex > pNode->getFields())
		 return 0;

	CRecordField *pField = pNode->FindFieldWithIndex(nTagIndex);
	CRecordPort *pPort = (CRecordPort*)pField->GetPort();

	CRecordArrowLink *pLink = (CRecordArrowLink*)pPort->GetToLink();
	if(pLink == 0) //Port没有Link连接
		return 0;

    CRecordPort* pToPort = (CRecordPort*)pLink->GetToPort();
	ASSERT(pToPort != 0);

	return  pToPort->RecNode();
	
}

CGInfo* CSCEDoc::getGInfo(BOOL bFlag)
{
	CMDIChildWnd* pChild=(CMDIChildWnd*)((CFrameWnd*)AfxGetApp()->m_pMainWnd)->GetActiveFrame();
	if(pChild == 0)
		return 0;
	if(bFlag)
		{
		CSCEDoc* pDoc=(CSCEDoc*)pChild->GetActiveDocument();
		if(pDoc == 0)
			return 0;
		return pDoc->m_pGInfo;
	}
	else
		{
		CPaletteDoc* pDoc = m_nPalDoc;
		return m_nPalDoc->m_pGInfo;
		}
}
void CSCEDoc::OnCloseDocument() 
{
	// TODO: Add your specialized code here and/or call the base class
	CGoDocument::OnCloseDocument();
}

BOOL CSCEDoc::SaveModified() 
{
	// TODO: Add your specialized code here and/or call the base class
	
	if(m_bSave)	
	CDocument::DoSave(GetPathName());

	return TRUE;//CGoDocument::SaveModified();
}

/////////////////////////////////////////////////////////////
UINT CPaletteDoc::nCellID = 0;

IMPLEMENT_DYNCREATE(CPaletteDoc, CGoDocument)

BEGIN_MESSAGE_MAP(CPaletteDoc, CGoDocument)
	//{{AFX_MSG_MAP(CSCEDoc)
		// NOTE - the ClassWizard will add and remove mapping macros here.
		//    DO NOT EDIT what you see in these blocks of generated code!
	//}}AFX_MSG_MAP
END_MESSAGE_MAP()

/////////////////////////////////////////////////////////////////////////////
// CSCEDoc construction/destruction

CPaletteDoc::CPaletteDoc()
{
	// TODO: add one-time construction code here
	m_pGInfo = new CGInfo();
	m_FeeUserType = _T("");
	m_VSPID = _T("");
	m_ServiceID = _T("");
	m_FeeCode = _T("");
	m_Introduction = _T("");
	m_FeeType = _T("");
	SetPaperColor(RGB(166,253,248));
}

CPaletteDoc::~CPaletteDoc()
{
	delete m_pGInfo;
}

BOOL CPaletteDoc::OnNewDocument()
{
	if (!CDocument::OnNewDocument())
		return FALSE;

	// TODO: add reinitialization code here
	// (SDI documents will reuse this document)
  SetMinSize (CSize(21*GetUnitSize()/4,28*GetUnitSize()/4));   // half of the default size in default minimum
  SetDocumentSize (CSize(2*21*GetUnitSize(),2*28*GetUnitSize()));       // 2* (21 cm X 27) cm (sort of 8.5 x 11)
	m_nPalDoc = this;	
	return TRUE;
}

/////////////////////////////////////////////////////////////////////////////
// CSCEDoc serialization

void CPaletteDoc::Serialize(CArchive& ar)
{
	if(ar.IsStoring())
		{
		try{
			CString sss = "Input Data: Version :";
		ar << sss;
		ar << CGInfo::version;
		}
		catch(...)
		{
			GetApp()->Error();
			return;
		}
		mapDocs::iterator it;
		long size = m_nDocs.size();
		ar << size;
		for(it = m_nDocs.begin();it != m_nDocs.end();it ++)
		{
			Active acc;
			acc = (*it).second;
			ar << acc.smpid;
			ar << acc.Name;
		}

		ar << m_FeeUserType;
		ar << m_VSPID;
		ar << m_ServiceID;
		ar << m_FeeCode;
		ar << m_Introduction;
		ar << m_FeeType;
		}
	else
		{
			try
			{
				CString hhh;
				ar >> hhh;
				ar >> 		CGInfo::version ;

				long version = CGInfo::version;
				
				m_nDocs.clear();
				m_nSMPNames.clear();

				long sum;
				ar >> sum;
				for(int i = 0;i < sum;i++)
				{
					Active acc;
					ar >> acc.smpid;
					ar >> acc.Name;
					long hh = acc.smpid;
					m_nDocs.insert(std::make_pair(hh,acc));
				}
				viewid = 1;
				m_nPalDoc = this;		
				ar >> m_FeeUserType;
				ar >> m_VSPID;
				ar >> m_ServiceID;
				ar >> m_FeeCode;
				ar >> m_Introduction;
				ar >> m_FeeType;
			}
			catch(CFileException* e)
			{
				GetApp()->Error();
				return;
			}
			catch(...)
			{
				GetApp()->Error();
				return;
			}
		}

try{
	CGoDocument::Serialize(ar);
}
		catch(...)
		{
				GetApp()->Error();
			return;

		}



}

/////////////////////////////////////////////////////////////////////////////
// CSCEDoc diagnostics

#ifdef _DEBUG
void CPaletteDoc::AssertValid() const
{
	CDocument::AssertValid();
}

void CPaletteDoc::Dump(CDumpContext& dc) const
{
	CDocument::Dump(dc);
}
#endif //_DEBUG

CRecordNode* CPaletteDoc::getToLinkedNode(CRecordNode *pNode, UINT nTagIndex)
{
	ASSERT(nTagIndex > 0);

	if(nTagIndex > pNode->getFields())
		 return 0;

	CRecordField *pField = pNode->FindFieldWithIndex(nTagIndex);
	CRecordPort *pPort = (CRecordPort*)pField->GetPort();

	CRecordArrowLink *pLink = (CRecordArrowLink*)pPort->GetToLink();
	if(pLink == 0) //Port没有Link连接
		return 0;

    CRecordPort* pToPort = (CRecordPort*)pLink->GetToPort();
	ASSERT(pToPort != 0);

	return  pToPort->RecNode();
	
}


UINT CPaletteDoc::mkCellID()
{
	return nCellID++;
}

void CPaletteDoc::OnCloseDocument() 
{
	// TODO: Add your specialized code here and/or call the base class
	CGoDocument::OnCloseDocument();
}

BOOL CPaletteDoc::SaveModified() 
{
	// TODO: Add your specialized code here and/or call the base class
	if(m_bSave)
		CDocument::DoSave(GetPathName());

	return TRUE;
}

BOOL CPaletteDoc::SetName()
{
	CSCEApp* app = (CSCEApp*)AfxGetApp();
	SetPathName(app->m_nPrjName);

	
	return TRUE;
}

BOOL CSCEDoc::CreateXML(CFile& f)
{ 
	//在这里，遍历m_CellObjArray中的所有对象，生成XML文件。
	CString s;
	m_pCompileDlg = new CCompileDlg();
	m_pCompileDlg->Create(IDD_DIALOG_COMPILE,NULL);
	m_pCompileDlg->ShowWindow(SW_HIDE);
	//m_pCompileDlg->ShowWindow(SW_NORMAL);	

	while(!m_StringStack.empty())
		m_StringStack.pop();  //return TRUE;
	m_BuildedObjArray.RemoveAll();

    CCellObject *pStart = 0;
	int size = m_CellObjArray.GetSize();
	for(int i=0; i<size; i++){
		pStart = (CCellObject*)m_CellObjArray.GetAt(i);
		if(pStart->getSMEType() == SME_START){
			CString str = pStart->getCellName();
			//AfxMessageBox(str);
			//打印"<smp ....>"
			//m_pCompileDlg->LogXML(0, CString("<smp name=\"")+str+CString("\">") );
			CString smpName = this->GetTitle();
			int pos = smpName.Find(".smp");
			smpName = smpName.Left(pos);
			s = "\t<smp name=\"" + smpName + "\">\r\n";
			f.Write(s,strlen(s));
			//压栈"</smp>"
			m_StringStack.push(CString("</smp>"));
			CCellObject *pNext = 0;
			pNext = pStart->getToLinkedObj(1);
			if(pNext != 0)
				CreateCellXML(f,pNext);

			//Pop栈打印			
			CString strBack = m_StringStack.top();
			m_StringStack.pop();
			int nTabs = m_StringStack.size();
			//m_pCompileDlg->LogXML(nTabs, strBack);	
			LogMe(f,nTabs,strBack);
		}
	}
	//AfxMessageBox("生成XML文件完成");
	return TRUE;
}

void CSCEDoc::CreateCellXML(CFile& f,CCellObject *pObj)
{
//	CString tmp;
//	tmp.Format("%s:%d",pObj->getCellName(),pObj->getFromLinks());
//	AfxMessageBox(tmp);

	//防止死循环
	if(FindObj(&m_BuildedObjArray,pObj)){
		//打印<goto ...>
		int nTabs = m_StringStack.size();
		CString strGoto = "<goto label=\""+pObj->getCellName()+"\"/>";
		//m_pCompileDlg->LogXML(nTabs, strGoto);
		LogMe(f,nTabs,strGoto);
		return;
	}
	m_BuildedObjArray.Add(pObj);
	//防止死循环结束

	int nTabs = m_StringStack.size();

	//打印元素
	CString strSMEName = pObj->getSMEName();
	CString strCellName = pObj->getCellName();
	
	CString strKVPs = "";
	GetCellKVP(pObj,0,strKVPs);

	BOOL bNeedPrint = FALSE;
	CString strSME = "";
	///
	int l = pObj->getToLinks();
	CCellObject *p = pObj->getToLinkedObj("onOK");
	CString s = pObj->m_KVName[1]; 
	///
	if((pObj->getToLinks()==0) ||
			(pObj->getToLinks()==1 && pObj->getToLinkedObj("onOK")!=0 && pObj->m_KVName[1]=="" ) ){
		strSME = "<"+strSMEName+" label=\""+strCellName+"\" "+strKVPs+"/>";		
		bNeedPrint = FALSE;
	}else{
		strSME = "<"+strSMEName+" label=\""+strCellName+"\" "+strKVPs+">";	
		bNeedPrint = TRUE;
	}
	
	//m_pCompileDlg->LogXML(nTabs, strSME);
	LogMe(f,nTabs,strSME);

	for(int i= 1; i<MAX_ELEMENT_COUNTS; i++){
		if(GetCellKVP(pObj,i,strKVPs) == TRUE){
			//因为var元素可以定义多个变量. 所以第二个认为是的一个的子元素.
			//不能缩进,所以修改下面3行
			if(strSMEName == "var")
				strKVPs = "<" + strKVPs + "/>";
			else
				//不能缩进,修改结束
				strKVPs = "    <" + strKVPs + "/>";
			//m_pCompileDlg->LogXML(nTabs,strKVPs);
			LogMe(f,nTabs,strKVPs);
		}
	}
	//压栈元素
	CString strBack = "</"+strSMEName+">";
	m_StringStack.push(strBack);

	CCellObject *pNext = 0;
	for(i=1; i<=MAX_TOLINK_COUNTS; i++){
		pNext = pObj->getToLinkedObj(i);
		if(pNext == 0) continue;
		
		if(strncmp(pObj->m_tagItem[i].tag,"onOK", 4) == 0){
			//从stack中pop出1条，并打印出来，然后处理onOK指向的下一个元素

			//第一次
			CString strTag =m_StringStack.top();
			m_StringStack.pop();
			nTabs = m_StringStack.size();
			if(bNeedPrint){
				//m_pCompileDlg->LogXML(nTabs, strTag);
				LogMe(f,nTabs,strTag);
			}
			//else
			//	m_pCompileDlg->LogXML(nTabs, " "); //空行
									
			CreateCellXML(f,pNext);

			return;
		}

		nTabs = m_StringStack.size();
		//打印出口
		CString strTag = "<"+CString(pObj->m_tagItem[i].tag)+">";
		//s = "<"+CString(pObj->m_tagItem[i].tag)+">";
		//m_pCompileDlg->LogXML(nTabs, strTag);
		LogMe(f,nTabs,strTag);
		//压栈出口
		strTag = "</"+CString(pObj->m_tagItem[i].tag)+">";
		m_StringStack.push(strTag);

		CreateCellXML(f,pNext);

		//Pop栈打印出口		
		strTag =m_StringStack.top();
		m_StringStack.pop();
		nTabs = m_StringStack.size();
		//m_pCompileDlg->LogXML(nTabs, strTag);
		LogMe(f,nTabs,strTag);	
	}
	//Pop栈打印元素	
	strBack = m_StringStack.top();
	m_StringStack.pop();
	nTabs = m_StringStack.size();
	if(bNeedPrint){
		//m_pCompileDlg->LogXML(nTabs, strBack);	
		LogMe(f,nTabs,strBack);
	}
	//else
	//	m_pCompileDlg->LogXML(nTabs, " "); //空行
}

/**
@Replace the special character with correnponding entity
@param src the key value pairs' value
@param spstr is the special character which should be replaced
@the following 1、2 and 3 must be replaced while 4 and 5 may not
1、	&	&amp;
2、	<	&lt;
3、	"	&quot;
4、	>	&gt;
5、	'	&apos;
*/
CString CSCEDoc::entityReplace(CString src,CString spstr)
{
	CString strTar = "", strleft="";
	int i=1;
	while(true)
	{
		int pos = src.Find(spstr);
		if(pos <0)
			break;
		strleft = src.Left(pos);
		CString ss1 = src.Left(pos-1);

		if(strcmp(spstr,"&")){
			strTar += strleft + "&amp;";
		}else if(strcmp(spstr,"<")){
			strTar += strleft + "&lt;";
		}else if(strcmp(spstr,"\"")){
			strTar += strleft + "&quot;";
		}

		src = src.Mid(pos+1,src.GetLength()-strleft.GetLength());
		if(src.GetLength() <=0)
			break;
	}
	strTar += src;

	return strTar;
}

/**
@entity replacement 
@param src is the string that may contain such special characters which 
 should be replaced
*/
CString CSCEDoc::KVPReplace(CString src)
{
	CString strTar = "";
	strTar = entityReplace(src,"&");
	strTar = entityReplace(strTar,"<");
	strTar = entityReplace(strTar,"\"");
	return strTar;
}

void CSCEDoc::LogMe(CFile& f,UINT nTabs,CString msg)
{
   	CString strTmp = "\t" + CString(' ',nTabs) + CString(' ',nTabs) + CString(' ',nTabs) + CString(' ',nTabs);
	strTmp += msg;

	strTmp += _T("\r\n");
	int nLen = strTmp.GetLength();
	f.Write(strTmp,nLen);
}

void CPaletteDoc::CreateSMPRelation(CFile& f)
{
/**
<psmp name="" flag="START|END">
	<follow name="" receivemsg=""/>
	<follow name="" receivemsg=""/>
</psmp>
*/
	CString s;
	s = "\t<smprelation>\r\n";
	f.Write(s,strlen(s));

	int size = m_CellObjArray.GetSize();
	for(int i=0;i<size;i++){
		CCellObject *p = (CCellObject*)m_CellObjArray.GetAt(i);
		SMP2SMP(f,p);
	}

	s = "\t</smprelation>\r\n";
	f.Write(s,strlen(s));
}

void CPaletteDoc::SMP2SMP(CFile& f,CCellObject* pCurrentNode)
{
	CString s;

	int lines = 0;
	for(lines=0; lines<MAX_ELEMENT_COUNTS;lines++){
		if(pCurrentNode->m_KVPairs[lines].GetCount() == 0)
			break;
	}

	for(int i=0; i<lines;i++){
		if(i==0)	s = "\t\t<psmp ";
		else		s = "\t\t\t<follow ";
		f.Write(s,strlen(s));
		WriteFollowElement(&pCurrentNode->m_KVPairs[i],f);
		if (i==0)	s = ">\r\n";
		else		s = "/>\r\n";
		f.Write(s,strlen(s));
	}
	s = "\t\t</psmp>\r\n";
	f.Write(s,strlen(s));
}

void CPaletteDoc::WriteFollowElement(CMapStringToString *map,CFile& f)
{
	POSITION pos;
	CString v;
	CString k;
	CString s;
	for(pos=map->GetStartPosition();pos!=NULL;)
	{
		map->GetNextAssoc(pos,k,v);
		if(k=="flag" & v=="")	continue;
		s = k + "=\"" + v + "\" ";
		f.Write(s,strlen(s));
	}
}

//qadded by zhst
BOOL CPaletteDoc::Compile()
{
	CGoObject *pObj = 0;

	UINT nObjCounts = GetObjectCount();	
	if(nObjCounts <=0 ){
		return FALSE;
	}
	m_CellObjArray.RemoveAll();

	POSITION pos = GetFirstObjectPos();
	int i=0;
	for(i=0; i<nObjCounts; i++)
	{
		pObj = GetNextObjectAtTop(pos);
		if(pObj->IsKindOf(RUNTIME_CLASS(CRecordNode))) //是CRecordNode对象
		{ 
			CRecordNode *pNode = (CRecordNode *)pObj;
			pNode->refCellData(); //图型数据反馈到CCellObject中
			CCellObject *pCellObj1 = pNode->getCellObj();
			pCellObj1->mkKVP();    //组装KVP数据，便于生成XML.
			m_CellObjArray.Add(pCellObj1);             //加入到CellObjArray中	
		}
	} //for
	return TRUE;
}

#include "DlgSrcHead.h"

void CPaletteDoc::OnSettings()
{
	CDialogSrcHead dlg;
	dlg.m_FeeCode = m_FeeCode;
	dlg.m_FeeType = m_FeeType;
	dlg.m_FeeUserType = m_FeeUserType;
	
	
	dlg.m_Introduction = m_Introduction;
	dlg.m_ServiceID = m_ServiceID;
	dlg.m_VSPID = m_VSPID;

	if(dlg.DoModal() == IDOK)
	{
		m_FeeCode = dlg.m_FeeCode;
		m_FeeType = dlg.m_FeeType;
		m_FeeUserType = dlg.m_FeeUserType;

		m_Introduction = dlg.m_Introduction;
		m_ServiceID = dlg.m_ServiceID;
		m_VSPID = dlg.m_VSPID;
	}
}

//added by zhst
#include "CellSmp.h"

BOOL CPaletteDoc::SMPJudgeFlag()
{
	CGoObject *pObj = 0;

	UINT nObjCounts = GetObjectCount();	
	if(nObjCounts <=0 ){
		return FALSE;
	}

	POSITION pos = GetFirstObjectPos();
	int i=0;
	int cStart = 0;
	int cEnd = 0;
	for(i=0; i<nObjCounts; i++)
	{
		pObj = GetNextObjectAtTop(pos);
		if(pObj->IsKindOf(RUNTIME_CLASS(CRecordNode))) //是CRecordNode对象
		{ 
			CRecordNode *pNode = (CRecordNode *)pObj;
			pNode->refCellData(); //图型数据反馈到CCellObject中
			CCellObject *pCellObj1 = pNode->getCellObj();
			CCellSMP * smp = (CCellSMP*)pCellObj1;
			POSITION pos1;
			CString v;
			CString k;
			CString s;
			for(pos1=smp->m_KVPairs->GetStartPosition();pos1!=NULL;)
			{
				smp->m_KVPairs->GetNextAssoc(pos1,k,v);
				if(k=="flag")
				{
					if(v=="START")	
						cStart ++;
					else if(v == "END")
						cEnd ++;
				}
			}
		}
	} //for

	if(nObjCounts == 1)
		return true;
	if(nObjCounts > 1)
		{
			if(cStart == 1)//. && cEnd == 1)
				return true;
		}
	return false;
}
//added by zhst

BOOL CPaletteDoc::JudgeSettings(CString &msg)
{
	BOOL bFlag = TRUE;
	int cc = 0;
	if(m_VSPID == "")
		{
		msg = "请在\"服务属性设置\"中设定虚拟SP号码";
		CBuildMsg::WriteLine("服务属性设置问题",msg);
		cc++;
		}
	if(m_ServiceID == "")
		{
		msg = "请在\"服务属性设置\"中设定服务号码";
		CBuildMsg::WriteLine("服务属性设置问题",msg);
		cc++;
		}
	if(GetFeeUserType() == "")
		{
		msg = "请在\"服务属性设置\"中设定计费用户类型";
		CBuildMsg::WriteLine("服务属性设置问题",msg);
		cc++;
		}
	if(GetFeeType() == "")
		{
		msg = "请在\"服务属性设置\"中设定资费类别";
		CBuildMsg::WriteLine("服务属性设置问题",msg);
		cc++;
		}
	if(m_FeeCode == "")
		{msg = "请在\"服务属性设置\"中设定信息费用";
		CBuildMsg::WriteLine("服务属性设置问题",msg);
		cc++;
		}
	else
		{
		long length = m_FeeCode.GetLength();
		for(int i = 0;i < length;i++)
		{
			if(m_FeeCode.GetAt(i) < '0' || m_FeeCode.GetAt(i) > '9')
			{
				msg = "\"服务属性设置\"中信息费用应该是0~9的数字";
				CBuildMsg::WriteLine("服务属性设置问题",msg);
				cc ++;
				break;
			}
		}
		}
	if(m_Introduction == "")
		{msg = "请在\"服务属性设置\"中设定说明";
		CBuildMsg::WriteLine("服务属性设置问题",msg);
		cc++;
		}
	msg.Format("\t\"服务属性设置\"中共有%d个错误",cc);
	CBuildMsg::WriteGeneral(msg);
	if(cc>0)
		return FALSE;
	return TRUE;

}
//2003-1-22begin

BOOL CSCEDoc::FindObj(CObArray* pObjArray,CCellObject *pObj)
{
	UINT nObjCounts = pObjArray->GetSize();
	if(nObjCounts <=0 ){		
		return FALSE;
	}

	CCellObject *pCellObj = 0;	
	for(int i=0; i<nObjCounts; i++)
	{
		pCellObj = (CCellObject*)pObjArray->GetAt(i);
		if(pCellObj == pObj)  //found.
			return TRUE;
	}

	return FALSE;
}

BOOL  CSCEDoc::GetCellKVP(CCellObject *pObj,UINT nIndex,CString &strKVP)
{
	if(nIndex > MAX_ELEMENT_COUNTS)
		return FALSE;

	CString tmp = "";
	if(nIndex == 0)
		tmp = " ";
	else
		tmp = pObj->m_KVName[nIndex] + " ";

	POSITION  pos = 0;
	pos = pObj->m_KVPairs[nIndex].GetStartPosition();
	if(pos == 0)
		return FALSE;

	CString key = "";
	CString value = "";
	do{
		key = "";
		value = "";
		pObj->m_KVPairs[nIndex].GetNextAssoc(pos,key,value);
//		tmp =tmp + key + "=\"" + value+"\" ";
		tmp =tmp + key + "=\"" + KVPReplace(value) +"\" ";
	}while(pos != 0);
	
	strKVP = tmp;

	return TRUE;
}

/*Bug修正历史：
	
  修改：修改编译2次出现的Bug
		修改CRecordLabel，增加DoEndEdit，防止名字重复！
*/
//2003-1-22 end