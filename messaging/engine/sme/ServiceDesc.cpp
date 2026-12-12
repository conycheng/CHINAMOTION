/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Short Middleware
 *     Code: curber.     Date: 2002-07-2.
 *     Note
 *         Modify:
 *
 *****************************************************************/
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/MacroFun.h"
#include "../include/Date.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"
#include "../include/DbgLog.h"
#include "../include/SME.h"

#include "../include/ServiceDesc.h"
/************************************
         服务描述类
 ************************************/ 
 
CServiceDesc::CServiceDesc(CVarHouse *pVars)
{
    m_pVars = pVars;
}

CServiceDesc::~CServiceDesc()
{
}	
    
void CServiceDesc::setService_Id(String &service_id)
{
    String svcid = service_id;	
    m_pVars->setVar(String("SERVICE_ID"), &svcid);	
    return;	
}	
void CServiceDesc::setVSP_ID(String &vsp_id)
{
    String vspid = vsp_id;	
    m_pVars->setVar(String("VSP_ID"), &vspid);	
    return;	

}	
void CServiceDesc::setFee_User_Type(int &fee_user_type)
{
    int feeusertype = fee_user_type;
    m_pVars->setVar(String("FEE_USER_TYPE"),&feeusertype);	
    return;	
}	
void CServiceDesc::setFee_Type(String &fee_type)
{
    String feetype = fee_type;
    m_pVars->setVar(String("FEE_TYPE"),&feetype);    	
    return;	
}
void CServiceDesc::setFee_Code(String &fee_code)
{
    String feecode = fee_code;
    m_pVars->setVar(String("FEE_CODE"),&feecode);  	
    return;	
}	
