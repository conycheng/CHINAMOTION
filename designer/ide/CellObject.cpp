/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/******************************************************************
 *     润迅短信业务中间件SCE CM Short Message Short Middleware SCE
 *     Code: curber.     Date: 2002-11-08.
 *     Note
 *         Modify: 
 *
 *****************************************************************/
#include "stdafx.h"
//#include "resource.h"

//#include "SCE.h"
#include "SCEDoc.h"
//#include "SCEView.h"
//#include "MainFrm.h"

#include "GoRecNod.h"

#include "Base.h"
#include "CellObject.h"
#include "GInfo.h"

IMPLEMENT_SERIAL(CCellObject, CObject, 1)
CCellObject::CCellObject()
{
	m_nSMEType = SME_NULL;	
	int i = 0;
	for(i=0; i<1+MAX_TOLINK_COUNTS; i++)
		m_ToLinkArray[i] = 0;
	for(i=0; i<MAX_FROMLINK_COUNTS; i++)
		m_FromLinkArray[i] = 0;
	m_strCellName = "";
	
//	m_KVPairs.clear();  //XML属性的：key->value对
	
	for(i=0; i<MAX_TOLINK_COUNTS; i++)
	 	memset(&m_tagItem[i],0x00,sizeof(TAG_ITEM));	

	m_nFromPorts = 0;
	m_nToPorts = 0;

	m_nCellID = 0;
}

CCellObject::CCellObject(SMETYPE smeType, CString strCellName,UINT nCellID)
{
	m_nSMEType = smeType;	
	int i = 0;
	for(i=0; i<1+MAX_TOLINK_COUNTS; i++)
		m_ToLinkArray[i] = 0;
	for(i=0; i<MAX_FROMLINK_COUNTS; i++)
		m_FromLinkArray[i] = 0;
	m_strCellName = strCellName;
	
//	m_KVPairs.clear();  //XML属性的：key->value对
	
	
	for(i=0; i<MAX_TOLINK_COUNTS; i++)
	 	memset(&m_tagItem[i],0x00,sizeof(TAG_ITEM));	

	m_nFromPorts = 0;
	m_nToPorts = 0;	

	m_nCellID = nCellID;
/*
//加入名字到全局CGInfo类中.
	CGInfo *gInfo = CSCEDoc::getGInfo();
	gInfo->addCellName(strCellName,smeType);
*/

	CGInfo *gInfo ;
	if(smeType !=SME_SMP)
		gInfo = CSCEDoc::getGInfo();
	else
		gInfo = CSCEDoc::getGInfo(FALSE);

	gInfo->addCellName(strCellName,smeType);

}	

CCellObject::~CCellObject()
{
}	

/*
CCellObject::CCellObject(const CCellObject &another)
{
	m_nSMEType = SME_NULL;	
	int i = 0;
	for(i=0; i<MAX_TOLINK_COUNTS; i++)
		m_ToLinkArray[i] = another.m_ToLinkArray[i];
	for(i=0; i<MAX_FROMLINK_COUNTS; i++)
		m_FromLinkArray[i] = another.m_FromLinkArray[i];
	m_strCellName = another.m_strCellName;
	
//	m_KVPairs = another.m_KVPairs;  //XML属性的：key->value对	
	
	for(i=0; i<MAX_TOLINK_COUNTS; i++)
	 	memcpy(&m_tagItem[i],&another.m_tagItem[i],sizeof(TAG_ITEM));	
	 	
	m_nFromPorts = another.m_nFromPorts;
	m_nToPorts = another.m_nToPorts;
}	

CCellObject& CCellObject::operator = (const CCellObject &another)
{
	m_nSMEType = SME_NULL;	
	int i = 0;	
	for(i=0; i<MAX_TOLINK_COUNTS; i++)
		m_ToLinkArray[i] = another.m_ToLinkArray[i];
	for(i=0; i<MAX_FROMLINK_COUNTS; i++)
		m_FromLinkArray[i] = another.m_FromLinkArray[i];
	m_strCellName = another.m_strCellName;
	
//	m_KVPairs = another.m_KVPairs;  //XML属性的：key->value对	
	
	for(i=0; i<MAX_TOLINK_COUNTS; i++)
	 	memcpy(&m_tagItem[i],&another.m_tagItem[i],sizeof(TAG_ITEM));	

	m_nFromPorts = another.m_nFromPorts;
	m_nToPorts = another.m_nToPorts;	
}	
*/    

SMETYPE  CCellObject::getSMEType()
{
	return m_nSMEType;
}
	
CString  CCellObject::getSMEName()
{
	return CString(m_tagItem[0].tag);
}
CString  CCellObject::getCellName()
{
	return m_strCellName;	
}
void  CCellObject::setCellName(CString strCellName)
{
//加入名字到全局CGInfo类中.
	CGInfo *gInfo = CSCEDoc::getGInfo();

	gInfo->delCellName(m_strCellName);
	m_strCellName = strCellName;
	gInfo->addCellName(m_strCellName,m_nSMEType);
}
UINT  CCellObject::getToPortCounts()
{
	return 	m_nToPorts;
}
UINT  CCellObject::getFromPortCounts()
{
	return m_nFromPorts;
}	
UINT  CCellObject::getToLinks()
{
	UINT counts = 0;
	int i = 0;
	for(i=1; i<1+MAX_TOLINK_COUNTS; i++){
		if(m_tagItem[i].links == 1)
		    counts++;
	}
	return counts;
}
UINT  CCellObject::getFromLinks()
{
	UINT counts = 0;
	int i = 0;
	for(i=0; i<MAX_FROMLINK_COUNTS; i++){
		if(m_FromLinkArray[i] != 0)
			counts++;
	}	
	return counts++;
}

CCellObject* CCellObject::getToLinkedObj(UINT nTagIndex)
{
	ASSERT(nTagIndex <= MAX_TOLINK_COUNTS);
	return m_ToLinkArray[nTagIndex];
}

CCellObject* CCellObject::getToLinkedObj(CString strLabel)
{
	int i = 0;
	CCellObject *obj = 0;
	for(i=1; i<=MAX_TOLINK_COUNTS; i++){
		if(m_tagItem[i].tag == strLabel){
		     obj =  m_ToLinkArray[i];
			 break;
		}
	}	
	return obj;
}

CCellObject* CCellObject::getFromLinkedObj(UINT nNo)
{	
	ASSERT(nNo < MAX_FROMLINK_COUNTS);	
	return m_FromLinkArray[nNo];	
}

BOOL  CCellObject::setLinkedObj(UINT nTagIndex, CCellObject* pCellObj)
{
	if(nTagIndex == 0){ //
		for(int i=0; i<MAX_FROMLINK_COUNTS; i++){
		 	if(m_FromLinkArray[i] == 0){
		 		m_FromLinkArray[i] = pCellObj;
		 		m_tagItem[0].links++;
		 		return TRUE;
		 	}					
		}
	}else{
		m_ToLinkArray[nTagIndex] = pCellObj;
		m_tagItem[nTagIndex].links = 1;
		return TRUE;
	}
	
	return FALSE;
}	

//当pLinkedObj删除时候，清除自己与linkedObj的关联.
BOOL  CCellObject::OffLinkedObj(CCellObject* pLinkedObj)
{
	int i = 0;
	for(i=0; i<MAX_FROMLINK_COUNTS; i++){
		if(m_FromLinkArray[i] != 0)
			if(m_FromLinkArray[i]->m_nCellID == pLinkedObj->m_nCellID){
			 	m_FromLinkArray[i] = 0;
			 	m_tagItem[1].links--;
			 	return TRUE;
			}
	}	

	for(i=1; i<=MAX_TOLINK_COUNTS; i++){
		if(m_ToLinkArray[i] != 0)
			if(m_ToLinkArray[i]->m_nCellID == pLinkedObj->m_nCellID){
			 	m_ToLinkArray[i] = 0;
			 	m_tagItem[i].links = 0;
			 	return TRUE;
			}
	}
	
	return FALSE;			
}

void  CCellObject::BroadcastEscape()
{
	int i = 0;
	for(i=0; i<MAX_FROMLINK_COUNTS; i++){
		if(m_FromLinkArray[i] != 0)
			m_FromLinkArray[i]->OffLinkedObj(this);
	}	

	for(i=1; i<=MAX_TOLINK_COUNTS; i++){
		if(m_ToLinkArray[i] != 0)			
			(m_ToLinkArray[i])->OffLinkedObj(this);
	}
	
	return;	
}
   
void CCellObject::ResetLink()
{
	for(int i=0; i<1+MAX_TOLINK_COUNTS; i++)
		m_ToLinkArray[i] = 0;
	for(i=0; i<MAX_FROMLINK_COUNTS; i++)
		m_FromLinkArray[i] = 0;

}
 	
BOOL  CCellObject::checkSyntax() 
{ 
	return TRUE; 
}
void  CCellObject::debug() 
{ 
	return; 
}

void  CCellObject::RunTrochoid(UINT nTagIndex) 
{ 
	return; 
}

CString CCellObject::RuntimeInfo()
{
	CString info = "no runtime info!";
 	return info; 
}		
	
BOOL  CCellObject::createNode(CPoint loc)
{		
	
	return FALSE;
}	

void CCellObject::doDlg()
{

} 	

void  CCellObject::mkKVP()
{
	
}  
	
void CCellObject::Serialize(CArchive& ar)
{
	int i=0;
//	for(i=0; i<MAX_ELEMENT_COUNTS; i++)
//			m_KVPairs[i].Serialize(ar);

	int tmp;
    if (ar.IsStoring())
    {
		tmp = m_nSMEType;
	    ar << tmp;
//		for(i=0; i<MAX_TOLINK_COUNTS;i++)
//			ar << m_ToLinkArray[i];
//		for(i=0; i<MAX_FROMLINK_COUNTS;i++)
//			ar << m_FromLinkArray[i];
        ar << m_strCellName;
		for(i=0; i<(1+MAX_TOLINK_COUNTS); i++){
			ar << m_tagItem[i].index;
		    for(int j=0; j<32; j++)
				ar << m_tagItem[i].tag[j];        
			ar << m_tagItem[i].links;    
		}

        ar << m_nFromPorts; 
		ar << m_nToPorts;
		
		for(i=0; i<MAX_ELEMENT_COUNTS; i++)
			ar << m_KVName[i];

		ar << m_nCellID;
    }
    else
    {
	    ar >> tmp;
	    m_nSMEType = (SMETYPE)tmp;
//		for(i=0; i<MAX_TOLINK_COUNTS;i++)
//			ar >> m_ToLinkArray[i];
//		for(i=0; i<MAX_FROMLINK_COUNTS;i++)
//			ar >> m_FromLinkArray[i];
        ar >> m_strCellName;
		for(i=0; i<(1+MAX_TOLINK_COUNTS); i++){
			ar >> m_tagItem[i].index;
		    for(int j=0; j<32; j++)
				ar >> m_tagItem[i].tag[j];        
			int links;
			ar >> links; //disable: m_tagItem[i].links;    
		}

        ar >> m_nFromPorts; 
		ar >> m_nToPorts;

		for(i=0; i<MAX_ELEMENT_COUNTS; i++)
			ar >> m_KVName[i];

		ar >> m_nCellID;
    }
}


