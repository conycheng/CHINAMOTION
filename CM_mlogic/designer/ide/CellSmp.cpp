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
#include "DlgSmp.h"

IMPLEMENT_SERIAL(CCellSMP, CCellObject, 1)
CCellSMP::CCellSMP()
{
}

CCellSMP::~CCellSMP()
{
	m_nFollowList.clear();
}

CCellSMP::CCellSMP(CString strCellName,UINT nCellID) : CCellObject((SMETYPE)SME_SMP,strCellName,nCellID)
{
	REG_TAG(0,"模板");
//	REG_TAG(1,"       here");	

}	
	
BOOL  CCellSMP::createNode(CPoint loc)
{
//创建图形对象
	UINT nRecordWith = 200;

    m_pNode = new CRecordNode();
    m_pNode->bindCellObj(this);
    
    m_pNode->Initialize(
			loc, 
			nRecordWith, 
			m_nFromPorts+m_nToPorts, 
			m_strCellName,
			CELL_START,FALSE);

		for(int i=0; i<(m_nFromPorts+m_nToPorts); i++)		    
    	m_pNode->AddField(m_tagItem[i].tag, i);   
    
		m_pNode->SetResizable(FALSE);
		m_pNode->SetSelectable(FALSE);
	  
	return TRUE;	
}	

void CCellSMP::doDlg()
{
	//judge one smp 
	if(m_nPalDoc->GetObjectCount() <= 1)
		return;
	
	
	CDlgSmp dlg;



int cc = m_nFollowList.size();
long ii = 0;
for(FollowList::iterator it = m_nFollowList.begin();
					it != m_nFollowList.end();it ++,ii++)
{
		FOLLOW follow;
		follow.Name = (*it).second.Name;
		follow.RecvMsg = (*it).second.RecvMsg;
		dlg.m_nFollowList.insert(std::make_pair(ii,follow));
}
					dlg.m_Name = m_nName;
					dlg.m_Flag = m_nFlag;

		if(dlg.DoModal() == IDOK)
		{
			m_nName = dlg.m_Name;
			m_nFlag = dlg.m_Flag;
			m_nFollowList.clear();

			ii = 0;
			for(FollowList::iterator 
				it1 = dlg.m_nFollowList.begin();
					it1 != dlg.m_nFollowList.end();it1 ++,ii++)
			{
				FOLLOW follow;
				follow.Name = (*it1).second.Name;
				follow.RecvMsg = (*it1).second.RecvMsg;
				m_nFollowList.insert(std::make_pair(ii,follow));
			}
		}

} 	

void  CCellSMP::mkKVP()
{
	KV_CLEAR();						
	KV_BEGIN("PSMP")
		ADD_KVP("name", m_nName);	
		if(m_nFlag == "中间")	
			ADD_KVP("flag", "");
		else if(m_nFlag == "开始")	
			ADD_KVP("flag", "START");
		else if(m_nFlag == "结束")	
			ADD_KVP("flag", "END");
	KV_END()	

	FollowList::iterator it;
	for(it = m_nFollowList.begin(); 
					it!= m_nFollowList.end(); it++)
	{
		KV_BEGIN("follow")
			ADD_KVP("name", ((*it).second).Name);
			ADD_KVP("receivemsg", ((*it).second).RecvMsg);
		KV_END()	
	}
}    

void CCellSMP::Serialize(CArchive& ar)
{


	CCellObject::Serialize(ar);
	
		if (ar.IsStoring())
    {
			int cc = m_nFollowList.size();
	    ar << cc;
			for(FollowList::iterator it = m_nFollowList.begin();
					it != m_nFollowList.end();it ++)
					{
						FOLLOW follow;
						follow = (*it).second;
						ar << follow.Name;
						ar << follow.RecvMsg;
					}
			ar << m_nName;
			ar << m_nFlag;

			ar << this->GetCellID();

		}
    else
    {
			m_nFollowList.clear();

			long cc;
	    ar >> cc;
			for(long i = 0;i < cc;i++)
			{
				FOLLOW follow;
				ar >> follow.Name;
				ar >> follow.RecvMsg;
				m_nFollowList.insert(std::make_pair(i,follow));
			}

			ar >> m_nName;
			ar >> m_nFlag;
			long id;
			ar >> id;

			this->SetName(m_nName);
			m_nSMPNames.insert(
				std::make_pair(id,m_nName));
			
			
	  }	
}	
