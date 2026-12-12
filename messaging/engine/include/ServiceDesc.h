/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SERVICEDESC_H
#define _SERVICEDESC_H

/************************************
         ∑˛ŒÒ√Ë ˆ¿‡
 ************************************/ 
 
class CServiceDesc
{
public:
    CServiceDesc(CVarHouse *pVars); //CSysVarHouse 
    virtual ~CServiceDesc();
    
public:
    void setService_Id(String &service_id);
    void setVSP_ID(String &vsp_id);
    void setFee_User_Type(int &fee_user_type);
    void setFee_Type(String &fee_type);
    void setFee_Code(String &fee_code);

private:
    CVarHouse* m_pVars;    

};

#endif;	