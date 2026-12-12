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
 #include "base.h"

#ifndef _CELLOBJECT_H
#define _CELLOBJECT_H               

class CRecordNode;
class CCellObject : public CObject
{
public:
	DECLARE_SERIAL_CELL(CCellObject)
public:
	CCellObject();
	CCellObject(SMETYPE smeType,CString strCellName,UINT nCellID);
	virtual ~ CCellObject();

//CellObject(const CCellObject &another);
//  CCellObject& operator = (const CCellObject &another);	
public:
    virtual void Serialize(CArchive& ar);
    
public:
	SMETYPE  getSMEType();
	CString  getSMEName();
	CString  getCellName();
	void     setCellName(CString strCellName);
	UINT     getToPortCounts();
	UINT     getFromPortCounts();
	UINT     getToLinks();
	UINT     getFromLinks();
	CCellObject* getToLinkedObj(UINT nTagIndex);   //nTagIndex 从1...N
	CCellObject* getToLinkedObj(CString strLabel); 
	CCellObject* getFromLinkedObj(UINT nNo); //nNo 是:0...N

	BOOL         setLinkedObj(UINT nTagIndex, CCellObject* pCellObj);

	//每次编译业务前清楚对象间的Link关系，避免多次编译出现的Bug
	void         ResetLink();

	//当linkedObj删除时候，清除自己与linkedObj的关联.
	BOOL  OffLinkedObj(CCellObject *pLinkedObj);
	void  BroadcastEscape();
	      
    CRecordNode *getNode() { return m_pNode; }
    
	virtual BOOL  createNode(CPoint loc);    
	virtual BOOL  checkSyntax();
	virtual void  debug();
	virtual void  RunTrochoid(UINT nTagIndex);
	virtual CString RuntimeInfo();	
		
	virtual void  doDlg(); // = 0;		
	virtual void  mkKVP(); // = 0;
	
public:
	TAG_ITEM  	       m_tagItem[1+MAX_TOLINK_COUNTS];	
	CMapStringToString m_KVPairs[MAX_ELEMENT_COUNTS]; //XML属性的：key->value对
	CString            m_KVName[MAX_ELEMENT_COUNTS];  //{"dllcall","param","param","param","param","param","param","param"}
/*
0		<dllcall use="smlib" function="sm_splitString">
1			<param type="STRING" direct="INPUT" value="@as_flag"/>
2			<param type="STRING" direct="OUTPUT" value="@UserFlag"/>
3			<param type="STRING" direct="OUTPUT" value="@InfoCode"/>
4			<param type="STRING" direct="OUTPUT" value="@SerType"/>
5			<param type="STRING" direct="OUTPUT" value="@FeeType"/>
6			<param type="STRING" direct="OUTPUT" value="@MoFlag"/>
7			<param type="STRING" direct="OUTPUT" value="@FeeValue"/>
			<onError>
				<log msg="onError: 分割字符串失败，继续处理下一个记录"/>
				<goto label="selSendOne"/>
			</onError>
		</dllcall>
*/	
protected:
	SMETYPE  	 m_nSMEType;	
	CCellObject* m_ToLinkArray[1+MAX_TOLINK_COUNTS]; //0:no used.
	CCellObject* m_FromLinkArray[MAX_FROMLINK_COUNTS];
	CString  	 m_strCellName;					
	UINT         m_nFromPorts;  //0：“start” SME  =1;
	UINT         m_nToPorts;    //0: “end”  SME,  >=1;


	UINT 		 m_nCellID;
	CRecordNode *m_pNode;

};

#endif //_CELLOBJECT_H