/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _VARHOUSE_H
#define _VARHOUSE_H

/********************************************
   变量集合对象,向CVarHouse对象中增加变量
   存取变量，更新变量，删出变量等.
*********************************************/
class CVarHouse
{
protected:
    CVarHouse(){};
    virtual ~CVarHouse(){};
    
public:
    virtual Bool   Remove(String name) = 0;           //删出一变量,释放空间
    
    //增加变量,变量名：eg:"a","a[size],a[]"这3种形式
    virtual Bool  addVar(String name, PInt pvalue,   Int size=1) = 0; 
    virtual Bool  addVar(String name, PFloat pvalue, Int size=1) = 0; 
    virtual Bool  addVar(String name, PString pvalue,Int size=1) = 0;
    virtual Bool  addVar(String name, PBool pvalue,  Int size=1) = 0; 
    virtual Bool  addVar(String name, PDate pvalue,  Int size=1) = 0; 
    
    //取变量值,变量名：eg: "a","a[index]"这2种形式    
    virtual Bool  getVar(String name,   Int& rtn) = 0;  //取变量值
    virtual Bool  getVar(String name, Float& rtn) = 0;
    virtual Bool  getVar(String name,String& rtn) = 0;    
    virtual Bool  getVar(String name,  Bool& rtn) = 0;
    virtual Bool  getVar(String name,  Date& rtn) = 0;
    
    //改变变量值,变量名：eg:"a","a[index]"这2种形式
    virtual Bool  setVar(String name, PInt pvalue) = 0; 
    virtual Bool  setVar(String name, PFloat pvalue) = 0; 
    virtual Bool  setVar(String name, PString pvalue) = 0;
    virtual Bool  setVar(String name, PBool pvalue) = 0; 
    virtual Bool  setVar(String name, PDate pvalue) = 0; 
    
    virtual Bool  isExist(String name,VARTYPE& type) = 0; //判断变量是否存在.eg："a".    
           
 };
 

class CSysVarHouse : public CVarHouse
{ 
public:
    CSysVarHouse(); //在这里对SMP所有系统变量定义.
    virtual ~CSysVarHouse();
    
public:
    virtual Bool   Remove(String name);           //删出一变量,释放空间

    //增加变量,变量名：eg:"a","a[size]","a[]"这3种形式
    virtual Bool  addVar(String name, PInt pvalue,Int size){ }; 
    virtual Bool  addVar(String name, PFloat pvalue,Int size){ }; 
    virtual Bool  addVar(String name, PString pvalue,Int size){ };
    virtual Bool  addVar(String name, PBool pvalue,Int size){ }; 
    virtual Bool  addVar(String name, PDate pvalue,Int size){ }; 
         
    virtual Bool  getVar(String name,Int& rtn);  //取变量值
    virtual Bool  getVar(String name,Float& rtn);
    virtual Bool  getVar(String name,String& rtn);    
    virtual Bool  getVar(String name,Bool& rtn);
    virtual Bool  getVar(String name,Date& rtn);
    
    virtual Bool  setVar(String name, PInt pvalue); //增加或者改变变量值
    virtual Bool  setVar(String name, PFloat pvalue); 
    virtual Bool  setVar(String name, PString pvalue);   
    virtual Bool  setVar(String name, PBool pvalue); 
    virtual Bool  setVar(String name, PDate pvalue); 
    
    virtual Bool  isExist(String name,VARTYPE& type);//判断变量是否存在.
    
 
       
private:
    IntHashtable    m_SysIntHash;
    StringHashtable m_SysStringHash;
    FloatHashtable  m_SysFloatHash; 
    BoolHashtable   m_SysBoolHash;
    DateHashtable   m_SysDateHash;
            
};


class CSMPVarHouse : public CVarHouse
{
public:
    CSMPVarHouse();
    virtual ~CSMPVarHouse();
    void BindSysHouse(CSysVarHouse *pSysVarHouse);
    
public:
    void           preDefine();
    void           clearAll();
    virtual Bool   Remove(String name);           //删出一变量,释放空间

    //增加变量,变量名：eg:"a","a[size]","a[]"这3种形式
    virtual Bool  addVar(String name, PInt pvalue,   Int size=1); 
    virtual Bool  addVar(String name, PFloat pvalue, Int size=1); 
    virtual Bool  addVar(String name, PString pvalue,Int size=1);   
    virtual Bool  addVar(String name, PBool pvalue,  Int size=1); 
    virtual Bool  addVar(String name, PDate pvalue,  Int size=1);     
    
    //取变量值    
    virtual Bool  getVar(String name,Int& rtn);        
    virtual Bool  getVar(String name,Float& rtn);
    virtual Bool  getVar(String name,String& rtn);    
    virtual Bool  getVar(String name,Bool& rtn);
    virtual Bool  getVar(String name,Date& rtn);
    
    //改变变量值
    virtual Bool  setVar(String name, PInt pvalue); 
    virtual Bool  setVar(String name, PFloat pvalue); 
    virtual Bool  setVar(String name, PString pvalue);   
    virtual Bool  setVar(String name, PBool pvalue); 
    virtual Bool  setVar(String name, PDate pvalue); 
    
    virtual Bool  isExist(String name,VARTYPE& type); //判断变量是否存在.

    
private:  
    CSysVarHouse*   m_pSysVarHouse;
    
    IntHashtable    m_UserIntHash;
    StringHashtable m_UserStringHash;
    FloatHashtable  m_UserFloatHash; 
    BoolHashtable   m_UserBoolHash;
    DateHashtable   m_UserDateHash;  
};


#endif
