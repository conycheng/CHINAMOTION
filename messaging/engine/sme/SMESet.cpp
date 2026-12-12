/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Short Middleware
 *     Code: curber.     Date: 2002-06-27.
 *     Note
 *         Modify:
 *
 *****************************************************************/
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/Date.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"



#include "../include/SMESet.h"

/*********************************************
    一个SMP内所有的SME对象管理类。
**********************************************/

CSMESet::CSMESet() {
    m_nCounts = 0;
}

CSMESet::~CSMESet() { //要删除所有的SME
/*
	注意，对于DS和SQL,Proc，是否应该先释放SQL对象呢？
		  对于DllLib和DllCall，是否应该先释放DllCall对象呢?
*/	
    //LOG("~CSMESet()");
    SMEHashtable::iterator pi;
    //第一次清楚非DS和DLLLIB对象.
    pi = m_SmeHash.begin();
    while (pi != m_SmeHash.end()) {    	
        CSME* pSME = (*pi).second; 
        SMETYPE type = pSME->getType();
		if(type == SME_DS){
		    pi++;
		    continue;	 
	    }
		if(type == SME_DLLLIB){
		    pi++;
	        continue;
	    }    	
	    //WARN("delete object(type:%d) at first times", type);
        delete (*pi).second;
        (*pi).second = 0;
        pi++;
    }
    //第二次清楚DS和DLLLIB对象.
    pi = m_SmeHash.begin();
    while (pi != m_SmeHash.end()) {    	
        CSME* pSME = (*pi).second; 
        if(pSME != 0){
        	SMETYPE type = pSME->getType();  	
	    	//WARN("delete object(type:%d) at second times", type);
        	delete (*pi).second;
        	(*pi).second = 0;
    	}        
        pi++;
    }
    m_SmeHash.clear();
    m_nCounts = 0;
}

//XPL使用的方法
Bool CSMESet::addSME(SMEID smeid, PCSME pSme) {
    if (m_nCounts >= MAX_COUNTS)
        return false;

    SMEHashtable::iterator pi;
    pi = m_SmeHash.find(smeid);
    if (pi != m_SmeHash.end()) { //found.
        return false;
    }

    m_SmeHash.insert(make_pair(smeid, pSme));
    m_nCounts++;
    return true;
}


Bool CSMESet::delSME(SMEID smeid) {
    SMEHashtable::iterator pi;
    pi = m_SmeHash.find(smeid);
    if (pi != m_SmeHash.end()) { //found.
        delete (*pi).second;
        m_SmeHash.erase(pi);
        m_nCounts--;
        return true;
    }

    return false;
}

//FDL使用的方法
Bool CSMESet::getSME(SMEID smeid, PCSME &pSme) {
    SMEHashtable::iterator pi;
    pi = m_SmeHash.find(smeid);
    if (pi != m_SmeHash.end()) { //found.
        pSme = (*pi).second;
        return true;
    }

    return false;
}

SMEID CSMESet::getSMEID(SMETYPE smetype) {
	
    SMEHashtable::iterator pi;

    for (pi = m_SmeHash.begin(); pi != m_SmeHash.end(); pi++) {
        CSME *pSME = (*pi).second;
        if (pSME->getType() == smetype)
            return pSME->getID();
    }

    return 0;

}

int CSMESet::getSMEListID(SMETYPE smetype,SMEID smeid[]) {
	
    int counts =0;
    SMEHashtable::iterator pi;

    for (pi = m_SmeHash.begin(); pi != m_SmeHash.end(); pi++) {
        CSME *pSME = (*pi).second;
        if (pSME->getType() == smetype){
            smeid[counts] = pSME->getID();
            counts++;
        }    
    }

    return counts;

}
