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
 *         Modify: 增加对固网短信支持的变量, 变量以FIXED_开头. curber.
 *         Modify: 增加对彩信的支持变量MMS_ID（在CSMPVarHouse中). 
 *			zhst 2003/11/20
 *****************************************************************/
#include "../include/inc.h"
#include "../include/base.h"
#include "../include/utility.h"
#include "../include/VarHouse.h"

/********************************************
   系统变量集合对象,向CSysVarHouse对象中增加变量
   存取变量，更新变量，删出变量等.
*********************************************/ 

CSysVarHouse::CSysVarHouse()
{ //在这里对SMP所有系统变量定义.

//时间系统变量
	Int* pYear = new Int[1];
	pYear[0] = 0;
	m_SysIntHash.insert( make_pair(String("CURYEAR"), pYear) );
	
	Int* pMonth = new Int[1];
	pMonth[0] = 0;
	m_SysIntHash.insert( make_pair(String("CURMONTH"), pMonth) );

	Int* pDay = new Int[1];
	pDay[0] = 0;
	m_SysIntHash.insert( make_pair(String("CURDAY"), pDay) );
	
	Int* pHour = new Int[1];
	pHour[0] = 0;
	m_SysIntHash.insert( make_pair(String("CURHOUR"), pHour) );
	
	Int* pMinute = new Int[1];
	pMinute[0] = 0;
	m_SysIntHash.insert( make_pair(String("CURMINUTE"), pMinute) );
	
	Int* pSecond = new Int[1];
	pSecond[0] = 0;
	m_SysIntHash.insert( make_pair(String("CURSECOND"), pSecond) );
	
	Date* pDate = new Date[1];
	pDate[0] = Date("00000000000000");  //yyyymmddhhmmss
	m_SysDateHash.insert( make_pair(String("CURDATE"), pDate) );					
	
	//插入一个整型数组变量：<var name ="PRICELIST[100]" type = "INT" />
	//pint = new Int[100];
	//m_SysIntHash.insert( make_pair(String("PRICELIST"), pint) );
	
//@SERVICENUM,短信接入号
	String *pservicenum = new String[1];
	pservicenum[0] = "";
	m_SysStringHash.insert( make_pair(String("SERVICE_NUM"), pservicenum) );  

//通信接口中使用的系统变量
        //@VSP_ID   1 String  
        String* pvsp_id = new String[1];
        pvsp_id[0] = "";
        m_SysStringHash.insert( make_pair(String("VSP_ID"), pvsp_id) );  
        
        //@Service_Id  6 String
        String* pservice_id = new String[1];
        pservice_id[0] = "";
        m_SysStringHash.insert( make_pair(String("SERVICE_ID"), pservice_id) );   
        
        //@Fee_User_Type 7 Octet
	Int *pfee_user_type = new Int[1];
	pfee_user_type[0] = 0;
	m_SysIntHash.insert( make_pair(String("FEE_USER_TYPE"), pfee_user_type) );         
	
        //@Fee_Type  8 String
	String *pfee_type = new String[1];
	pfee_type[0] = "";
	m_SysStringHash.insert( make_pair(String("FEE_TYPE"), pfee_type) );
	        
        //@Fee_Code  9 String 
	String *pfee_code = new String[1];
	pfee_code[0] = "";
	m_SysStringHash.insert( make_pair(String("FEE_CODE"), pfee_code) );      

        //@Fee_Terminal_ID  10 String 
	String *pfee_terminal_id = new String[1];
	pfee_terminal_id[0] = "";
	m_SysStringHash.insert( make_pair(String("FEE_MOBILE"), pfee_terminal_id) );      
        		
}

CSysVarHouse::~CSysVarHouse()
{ //释放哈希表里面的所以变量.
        //LOG("~CSysVarHouse()");
	IntHashtable::iterator pi;
	pi = m_SysIntHash.begin();
	while( pi != m_SysIntHash.end()){
		delete [] (PInt)(*pi).second;
                pi++;
	}
        m_SysIntHash.clear();
		
	StringHashtable::iterator ps;
	ps = m_SysStringHash.begin();
	while( ps != m_SysStringHash.end()){
		delete [] (PString)(*ps).second;
                ps++;
	}		
	m_SysStringHash.clear();
		
	FloatHashtable::iterator pf;
	pf = m_SysFloatHash.begin();
	while( pf != m_SysFloatHash.end()){
		delete [] (PFloat)(*pf).second;
                pf++;
	}
        m_SysFloatHash.clear();
        	

	BoolHashtable::iterator pb;
	pb = m_SysBoolHash.begin();
	while( pb != m_SysBoolHash.end()){
		delete [] (PBool)(*pb).second;
                pb++;
	} 
	m_SysBoolHash.clear();
		

	DateHashtable::iterator pd;
	pd = m_SysDateHash.begin();
	while( pd != m_SysDateHash.end()){
		delete [] (PDate)(*pd).second;
                pd++;
	}		
	m_SysDateHash.clear();
        
	       
}
    
Bool   CSysVarHouse::Remove(String name)
{//删出一变量,释放空间
	IntHashtable::iterator pi;
	pi = m_SysIntHash.find(name);
	if( pi != m_SysIntHash.end()){
		delete [] (PInt)(*pi).second;
		m_SysIntHash.erase(pi);
		return true;
	}

	StringHashtable::iterator ps;
	ps = m_SysStringHash.find(name);
	if( ps != m_SysStringHash.end()){
		delete [] (PString)(*ps).second;
		m_SysStringHash.erase(ps);
		return true;
	}

	FloatHashtable::iterator pf;
	pf = m_SysFloatHash.find(name);
	if( pf != m_SysFloatHash.end()){
		delete [] (PFloat)(*pf).second;
		m_SysFloatHash.erase(pf);
		return true;
	}

	BoolHashtable::iterator pb;
	pb = m_SysBoolHash.find(name);
	if( pb != m_SysBoolHash.end()){
		delete [] (PBool)(*pb).second;
		m_SysBoolHash.erase(pb);
		return true;
	}

	DateHashtable::iterator pd;
	pd = m_SysDateHash.find(name);
	if( pd != m_SysDateHash.end()){
		delete [] (PDate)(*pd).second;
		m_SysDateHash.erase(pd);
		return true;
	}
	
	return false;

}
         
Bool   CSysVarHouse::getVar(String name,Int& rtn)
{//取变量值:"a","a[index]"
	///取系统及时变量.如当前的时间。
        if(name == "CURYEAR")
        {
            rtn = UTIL::getCurYear();
            setVar(name, (PInt)&rtn);
            return true;	
        }	
        else if(name == "CURMONTH")
        {
            rtn = UTIL::getCurMonth();
            setVar(name, (PInt)&rtn);
            return true;        	
        }        	
        else if(name == "CURDAY")
        {
            rtn = UTIL::getCurDay();
            setVar(name, (PInt)&rtn);
            return true;        	
        }
        else if(name == "CURHOUR")
        {
            rtn = UTIL::getCurHour();
            setVar(name, (PInt)&rtn);
            return true;        	
        }
        else if(name == "CURMINUTE")
        {
            rtn = UTIL::getCurMinute();
            setVar(name, (PInt)&rtn);
            return true;        	
        }        	
        else if(name == "CURSECOND")
        {
            rtn = UTIL::getCurSecond();
            setVar(name, (PInt)&rtn);
            return true;        	
	}		
	
	int index =0;
	String basename;         
	basename = UTIL::getArrayBaseName(name);            
	index = UTIL::getArrayIndex(name);
                
	IntHashtable::iterator pi;
	pi = m_SysIntHash.find(basename);
	if( pi != m_SysIntHash.end()){
		
		rtn = *((PInt)((*pi).second+index));
		return true;
	}

	return false;
}

Bool  CSysVarHouse::getVar(String name,Float& rtn)
{
	int index =0;
	String  basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);
	
	FloatHashtable::iterator pf;
	pf = m_SysFloatHash.find(basename);
	if( pf != m_SysFloatHash.end()){
		
		rtn = *((PFloat)((*pf).second+index));
		return true;
	}
	return false;
}

Bool CSysVarHouse::getVar(String name,String& rtn)
{
	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);

	StringHashtable::iterator ps;
	ps = m_SysStringHash.find(basename);
	if( ps != m_SysStringHash.end()){
		
		rtn = *((PString)((*ps).second+index));
		return true;
	}
	//
	        
	return false;
}

Bool   CSysVarHouse::getVar(String name,Bool& rtn)
{
	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);

	BoolHashtable::iterator pb;
	pb = m_SysBoolHash.find(basename);
	if( pb != m_SysBoolHash.end()){
		
		rtn = *((PBool)((*pb).second+index));
		return true;
	}
	return false;
}

Bool   CSysVarHouse::getVar(String name,Date& rtn)
{
	///取系统及时变量.如当前的时间。
        if(name == "CURDATE"){
            rtn = UTIL::getCurDate();
            setVar(name,(PDate)&rtn);
            return true;	
        }
        	
	int index =0;
	String basename;
	basename =UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);

	DateHashtable::iterator pd;
	pd = m_SysDateHash.find(basename);
	if( pd != m_SysDateHash.end()){
		
		rtn = *((PDate)((*pd).second+index));
		return true;
	}
        	
	return false; 
}
    
Bool  CSysVarHouse::setVar(String name, PInt pvalue)
{//改变变量值
	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);
	
	//这个变量不存在,返回false	
	IntHashtable::iterator pi;
	pi = m_SysIntHash.find(basename);
	if( pi == m_SysIntHash.end()){
           return false;
	}	
		
	*((PInt)((*pi).second+index)) = *pvalue;
	return true;
	
}
Bool  CSysVarHouse::setVar(String name, PFloat pvalue)
{//改变变量值
	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);
	
	//这个变量不存在,返回false	
	FloatHashtable::iterator pf;
	pf = m_SysFloatHash.find(basename);
	if( pf == m_SysFloatHash.end()){
           return false;
	}	
		
	*((PFloat)((*pf).second+index)) = *pvalue;
	return true;

}
Bool  CSysVarHouse::setVar(String name, PString pvalue)
{//改变变量值
	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);
	
	//这个变量不存在,返回false	
	StringHashtable::iterator ps;
	ps = m_SysStringHash.find(basename);
	if( ps == m_SysStringHash.end()){
           return false;
	}	
		
	*((PString)((*ps).second+index)) = *pvalue;
	return true;

}
Bool  CSysVarHouse::setVar(String name, PBool pvalue)
{//改变变量值
	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);
	
	//这个变量不存在,返回false	
	BoolHashtable::iterator pb;
	pb = m_SysBoolHash.find(basename);
	if( pb == m_SysBoolHash.end()){
           return false;
	}	
		
	*((PBool)((*pb).second+index)) = *pvalue;
	return true;

}
Bool  CSysVarHouse::setVar(String name, PDate pvalue)
{//改变变量值
	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);
	
	//这个变量不存在,返回false	
	DateHashtable::iterator pd;
	pd = m_SysDateHash.find(basename);
	if( pd == m_SysDateHash.end()){
           return false;
	}	
	
	
	*((PDate)((*pd).second+index)) = *pvalue;
	return true;

}
    
Bool  CSysVarHouse::isExist(String name, VARTYPE& type)
{//判断变量是否存在.
	String basename;
	basename = UTIL::getArrayBaseName(name);
	IntHashtable::iterator pi;
	pi = m_SysIntHash.find(basename);
	if( pi != m_SysIntHash.end()){
		type = XMLINT;
		return true;
	}

	StringHashtable::iterator ps;
	ps = m_SysStringHash.find(basename);
	if( ps != m_SysStringHash.end()){
		type = XMLSTRING;
		return true;
	}

	FloatHashtable::iterator pf;
	pf = m_SysFloatHash.find(basename);
	if( pf != m_SysFloatHash.end()){
                type = XMLFLOAT;
		return true;
	}

	BoolHashtable::iterator pb;
	pb = m_SysBoolHash.find(basename);
	if( pb != m_SysBoolHash.end()){
                type = XMLBOOL;
		return true;
	}

	DateHashtable::iterator pd;
	pd = m_SysDateHash.find(basename);
	if( pd != m_SysDateHash.end()){
                type = XMLDATE;
		return true;
	}
	
	type = XMLNULL;
		
	return false;
}
            
/********************************************
   用户变量集合对象,向CSMPVarHouse对象中增加变量
   存取变量，更新变量，删出变量等.
*********************************************/ 

CSMPVarHouse::CSMPVarHouse()
{
	m_pSysVarHouse = 0;
		    
}

CSMPVarHouse::~CSMPVarHouse()
{
//还没有实现	
        //LOG("~CSMPVarHouse()");  
        clearAll(); 
}	

void CSMPVarHouse::preDefine()
{
	//@ORGIMOBILE,短信源目标号码（如果是定时信息，该系统变量为空）
	String *porgimobile = new String[1];
	porgimobile[0] = "";
	m_UserStringHash.insert( make_pair(String("ORGIMOBILE"), porgimobile) );

	//@PCOUNTS，输入参数个数
	Int *ppcounts = new Int[1];
	ppcounts[0] = 0;
	m_UserIntHash.insert( make_pair(String("PCOUNTS"), ppcounts) ); 
		
	//2003-09-01去掉下面2个系统变量	    	  
	//@INPUTPARAMCOUNTS，输入参数个数
	//Int *pinputparamcounts = new Int[1];
	//pinputparamcounts[0] = 0;
	//m_UserIntHash.insert( make_pair(String("INPUTPARAMCOUNTS"), pinputparamcounts) ); 	
	
	//@INPUTSEPERATE，输入参数分隔符
	//String *pinputseperate = new String[1];
	//pinputseperate[0] = "";
	//m_UserStringHash.insert( make_pair(String("INPUTSEPERATE"), pinputseperate) );	
	
	//@MSGCONTENT，整个短信
	String *pmsgcontent = new String[1];
	pmsgcontent[0] = "";
	m_UserStringHash.insert( make_pair(String("MSGCONTENT"), pmsgcontent) );		


/*	
	//@OUTPUTPARAMCOUNTS，输出参数个数
	Int *poutputparamcounts = new Int[1];
	poutputparamcounts[0] = 0;
	m_UserIntHash.insert( make_pair(String("OUTPUTPARAMCOUNTS"), poutputparamcounts) ); 
		
	//@OUTPUTSEPERATE, 输出参数分隔符
	String *poutputseperate = new String[1];
	poutputseperate[0] = "";
	m_UserStringHash.insert( make_pair(String("OUTPUTSEPERATE"), poutputseperate) );
*/
			
	//@DESTMOBILE，短信目标号码
	String *pdestmobile = new String[1];
	pdestmobile[0] = "";
	m_UserStringHash.insert( make_pair(String("DESTMOBILE"), pdestmobile) );	
	
	//@CMD,短信命令.
	String *pcmd = new String[1];
	pcmd[0] = "";
	m_UserStringHash.insert( make_pair(String("CMD"), pcmd) );	
	
	//@MSGSEQ，消息序号
	Int *pmsgseq = new Int[1];
	pmsgseq[0] = 0xffffffff;
	m_UserIntHash.insert( make_pair(String("MSGSEQ"), pmsgseq) );
		
//通信接口中使用的系统变量	               
        //@Data_Type 12 Octet
	Int *pdata_type = new Int[1];
	pdata_type[0] = 0;
	m_UserIntHash.insert( make_pair(String("DATA_TYPE"), pdata_type) );       
	  
        //@Data_Encode 13 Octet	
	Int *pdata_encode = new Int[1];
	pdata_encode[0] = 0;
	m_UserIntHash.insert( make_pair(String("DATA_ENCODE"), pdata_encode) );   
	
	//@Mobile_Vendor 23 Octet	
	Int *pmobile_vendor = new Int[1];
	pmobile_vendor[0] = 0x000000ff;;
	m_UserIntHash.insert( make_pair(String("MOBILE_VENDOR"), pmobile_vendor) );    

	//@Mobile_Model 26 Octet	
	Int *pmobile_model = new Int[1];
	pmobile_model[0] = 0x000000ff;;
	m_UserIntHash.insert( make_pair(String("MOBILE_MODEL"), pmobile_model) );    
	
	//@Registered_Delivery 14 Octet	
	Int *pregistered_delivery = new Int[1];
	pregistered_delivery[0] = 0x000000ff;
	m_UserIntHash.insert( make_pair(String("REGISTERED_DELIVERY"), pregistered_delivery) ); 
	
	//@MOT_Flag 27 Octet	
	Int *pmot_flag = new Int[1];
	pmot_flag[0] =0x000000ff;
	m_UserIntHash.insert( make_pair(String("MOT_FLAG"), pmot_flag) ); 	

	//@Display_Flag 34 Octet	
	Int *pdisplay_flag = new Int[1];
	pdisplay_flag[0] = 0x000000ff;
	m_UserIntHash.insert( make_pair(String("DISPLAY_FLAG"), pdisplay_flag) ); 	 
	
	//@Message_State 15 String //状态报告包中
	String *pmessage_state = new String[1];
	pmessage_state[0] = "";
	m_UserStringHash.insert( make_pair(String("MESSAGE_STATE"), pmessage_state) );  	 
	
	//@Error_Code 21 Integer	//状态报告包中
	Int *perror_code = new Int[1];
	perror_code[0] = 0;
	m_UserIntHash.insert( make_pair(String("ERROR_CODE"), perror_code) ); 	
	
//==============固网短信的
	//@GW_Message_Id 24 Interger
	 Int *pgw_message_id = new Int[1];
	 pgw_message_id[0] = 0xffffffff;
	 m_UserIntHash.insert( make_pair(String("GW_MESSAGE_ID"), pgw_message_id) );

	//@Fixed_Message_Style 7 Octet
	 Int *pfixed_message_style = new Int[1];
	 pfixed_message_style[0] = 0x000000ff;
	 m_UserIntHash.insert( make_pair(String("FIXED_MESSAGE_STYLE"), pfixed_message_style) );
		
	//@Fixed_Subscribe_Type 7 Octet
	 Int *pfixed_subscribe_type = new Int[1];
	 pfixed_subscribe_type[0] = 0x000000ff;
	 m_UserIntHash.insert( make_pair(String("FIXED_SUBSCRIBE_TYPE"), pfixed_subscribe_type) );
	 
	 //@Fixed_Request_Method 7 Octet
	 Int *pfixed_request_method = new Int[1];
	 pfixed_request_method[0] = 0x000000ff;
	 m_UserIntHash.insert( make_pair(String("FIXED_REQUEST_METHOD"), pfixed_request_method) );
	 
	 //@Fixed_Area_Code 7 Octet
	 Int *pfixed_area_code = new Int[1];
	 pfixed_area_code[0] = 0x000000ff;
	 m_UserIntHash.insert( make_pair(String("FIXED_AREA_CODE"), pfixed_area_code) );
	 
	 //@Fixed_Operation_Code 7 Integer
	 Int *pfixed_operation_code = new Int[1];
	 pfixed_operation_code[0] = 0xffffffff;
	 m_UserIntHash.insert( make_pair(String("FIXED_OPERATION_CODE"), pfixed_operation_code) );

    //@Fixed_Top_Fee  33 String 
	String *pfixed_top_fee = new String[1];
	pfixed_top_fee[0] = "";
	m_UserStringHash.insert( make_pair(String("FIXED_TOP_FEE"), pfixed_top_fee) );  
//==============固网短信END	

//==============铃声图片增加
	Int *ptp_pid = new Int[1];
	ptp_pid[0] = 0xffffffff;
 	m_UserIntHash.insert( make_pair(String("TP_PID"), ptp_pid) );	

	Int *ptp_udhi = new Int[1];
	ptp_udhi[0] = 0xffffffff;
 	m_UserIntHash.insert( make_pair(String("TP_UDHI"), ptp_udhi) );	 	
//==============铃声图片增加END


        //@MMS_ID，整个短信的彩信信息编码MMS_ID 
	//added by zhst 2003/11/20
        String *pmms_id = new String[1];
        pmms_id[0] = "";
        m_UserStringHash.insert( make_pair(String("MMS_ID"), pmms_id) );



}	

void CSMPVarHouse::clearAll()
{
	IntHashtable::iterator pi;
	pi = m_UserIntHash.begin();
	while( pi != m_UserIntHash.end()){
		delete [] (PInt)(*pi).second;
                pi++;
	}
        m_UserIntHash.clear();
        
	StringHashtable::iterator ps;
	ps = m_UserStringHash.begin();
	while( ps != m_UserStringHash.end()){
		delete [] (PString)(*ps).second;
                ps++;
	}
	m_UserStringHash.clear();
	
	FloatHashtable::iterator pf;
	pf = m_UserFloatHash.begin();
	while( pf != m_UserFloatHash.end()){
		delete [] (PFloat)(*pf).second;
                pf++; 
	}
        m_UserFloatHash.clear();

	BoolHashtable::iterator pb;
	pb = m_UserBoolHash.begin();
	while( pb != m_UserBoolHash.end()){
		delete [] (PBool)(*pb).second;
                pb++;
	}
	m_UserBoolHash.clear();

	DateHashtable::iterator pd;
	pd = m_UserDateHash.begin();
	while( pd != m_UserDateHash.end()){
		delete [] (PDate)(*pd).second;
                pd++;
	}
	m_UserDateHash.clear();	
}	

void CSMPVarHouse::BindSysHouse(CSysVarHouse *pSysVarHouse)
{
        m_pSysVarHouse = pSysVarHouse;  
}
	   
Bool  CSMPVarHouse::Remove(String name)
{ //删出一变量,释放空间
	IntHashtable::iterator pi;
	pi = m_UserIntHash.find(name);
	if( pi != m_UserIntHash.end()){
		delete [] (PInt)(*pi).second;
		m_UserIntHash.erase(pi);
		return true;
	}

	StringHashtable::iterator ps;
	ps = m_UserStringHash.find(name);
	if( ps != m_UserStringHash.end()){
		delete [] (PString)(*ps).second;
		m_UserStringHash.erase(ps);
		return true;
	}

	FloatHashtable::iterator pf;
	pf = m_UserFloatHash.find(name);
	if( pf != m_UserFloatHash.end()){
		delete [] (PFloat)(*pf).second;
		m_UserFloatHash.erase(pf);
		return true;
	}

	BoolHashtable::iterator pb;
	pb = m_UserBoolHash.find(name);
	if( pb != m_UserBoolHash.end()){
		delete [] (PBool)(*pb).second; 
		m_UserBoolHash.erase(pb);
		return true;
	}

	DateHashtable::iterator pd;
	pd = m_UserDateHash.find(name);
	if( pd != m_UserDateHash.end()){
		delete [] (PDate)(*pd).second;
		m_UserDateHash.erase(pd);
		return true;
	}
}

    //增加变量,变量名：eg:"a","a[x]"这2种形式
Bool  CSMPVarHouse::addVar(String name, PInt pvalue,Int size)
{
	//插入一个Int变量
	int arraysize = UTIL::getArraySize(name);
        if(arraysize == -1)
	    arraysize = size;
	
	String basename;
	basename = UTIL::getArrayBaseName(name);
	IntHashtable::iterator pi;
        pi = m_UserIntHash.find(basename);
        if(pi != m_UserIntHash.end()){ //found.
            return false;
        }      
        
	Int* pint = new Int[arraysize];
	memset(pint,0x00,sizeof(Int)*arraysize);
	for(int i=0; i<size; i++)
	    pint[i] = pvalue[i];
	     
	m_UserIntHash.insert( make_pair(basename, pint) );
		
}
Bool  CSMPVarHouse::addVar(String name, PFloat pvalue,Int size)
{
	//插入一个Float变量
        int arraysize = UTIL::getArraySize(name);
        if(arraysize == -1)
            arraysize = size;
            
	String basename;
	basename = UTIL::getArrayBaseName(name);
	FloatHashtable::iterator pi;
        pi = m_UserFloatHash.find(basename);
        if(pi != m_UserFloatHash.end()){ //found.
            return false;
        } 
              
	Float* pfloat = new Float[arraysize];
	memset(pfloat,0x00,sizeof(Float)*arraysize);
	for(int i=0; i<size; i++)
	    pfloat[i] = pvalue[i];
	    	    
	m_UserFloatHash.insert( make_pair(basename, pfloat) );	
}
Bool  CSMPVarHouse::addVar(String name, PString pvalue,int size)
{
	//插入一个String变量
        int arraysize = UTIL::getArraySize(name);
        if(arraysize == -1)
            arraysize = size;

	String basename;
	basename = UTIL::getArrayBaseName(name);
	StringHashtable::iterator pi;
        pi = m_UserStringHash.find(basename);
        if(pi != m_UserStringHash.end()){ //found.
            return false;
        } 
              
	String* pstring = new String[arraysize];
	for(int i=0; i<size; i++)
	    pstring[i] = pvalue[i];
	     
	m_UserStringHash.insert( make_pair(basename, pstring) );	
}	
Bool  CSMPVarHouse::addVar(String name, PBool pvalue,int size)
{
	//插入一个Bool变量
        int arraysize = UTIL::getArraySize(name);
        if(arraysize == -1)
            arraysize = size;

	String basename;
	basename = UTIL::getArrayBaseName(name);
	BoolHashtable::iterator pi;
        pi = m_UserBoolHash.find(basename);
        if(pi != m_UserBoolHash.end()){ //found.
            return false;
        } 
              
	Bool* pbool = new Bool[arraysize];
	for(int i=0; i<size; i++)
	    pbool[i] = pvalue[i];
	     	    
	m_UserBoolHash.insert( make_pair(basename, pbool) );	
}	
Bool  CSMPVarHouse::addVar(String name, PDate pvalue,int size)
{
        //插入一个Date变量
        int arraysize = UTIL::getArraySize(name);
        if(arraysize == -1)
            arraysize = size;

	String basename;
	basename = UTIL::getArrayBaseName(name);
	DateHashtable::iterator pi;
        pi = m_UserDateHash.find(basename);
        if(pi != m_UserDateHash.end()){ //found.
            return false;
        }
         
	Date* pdate = new Date[arraysize];
	for(int i=0; i<size; i++)
	    pdate[i] = pvalue[i];
	    	    
	m_UserDateHash.insert( make_pair(basename, pdate) );	
}	
    
    //取变量值    
Bool  CSMPVarHouse::getVar(String name,Int& rtn)
{//取变量值:"a","a[index]"

	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);	
        //cout << "getArrayIndex:" << index << endl;
	IntHashtable::iterator pi;
	pi = m_UserIntHash.find(basename);
	if( pi != m_UserIntHash.end()){	        			
		rtn = *((PInt)((*pi).second+index));
		return true;
	}
	
        if(m_pSysVarHouse !=0)
		return m_pSysVarHouse->getVar(name,rtn);
	
	return false;	
}	
Bool  CSMPVarHouse::getVar(String name,Float& rtn)
{	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);
	
	FloatHashtable::iterator pf;
	pf = m_UserFloatHash.find(basename);
	if( pf != m_UserFloatHash.end()){		
		rtn = *((PFloat)((*pf).second+index));
		return true;
	}
	
	if(m_pSysVarHouse !=0)
	    return m_pSysVarHouse->getVar(name,rtn);
	    
	return false;    
}	
Bool  CSMPVarHouse::getVar(String name,String& rtn)
{
	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);

	StringHashtable::iterator ps;
	ps = m_UserStringHash.find(basename);
	if( ps != m_UserStringHash.end()){
		rtn = *((PString)(*ps).second+index);
		return true;
	}
	
	if(m_pSysVarHouse !=0)
	        return m_pSysVarHouse->getVar(name,rtn);
	        
        return false;	        
}	
Bool  CSMPVarHouse::getVar(String name,Bool& rtn)
{
	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name); 
	index = UTIL::getArrayIndex(name);

	BoolHashtable::iterator pb;
	pb = m_UserBoolHash.find(basename);
	if( pb != m_UserBoolHash.end()){
				
		rtn = *((PBool)((*pb).second+index));
		return true;
	}
	if(m_pSysVarHouse !=0)
	      return m_pSysVarHouse->getVar(name,rtn);
	      
        return false;	      
}	
Bool  CSMPVarHouse::getVar(String name,Date& rtn)
{	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);

	DateHashtable::iterator pd;
	pd = m_UserDateHash.find(basename);
	if( pd != m_UserDateHash.end()){
		
		rtn = *((PDate)((*pd).second+index));
		return true;
	}
        if(m_pSysVarHouse !=0)
		return m_pSysVarHouse->getVar(name,rtn);
		
	return false;
}	
    
    //改变变量值
Bool  CSMPVarHouse::setVar(String name, PInt pvalue)
{//改变变量值
	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);
	
	//这个变量不存在,返回改变系统变量	
	IntHashtable::iterator pi;
	pi = m_UserIntHash.find(basename);
	if( pi != m_UserIntHash.end()){
           *((PInt)((*pi).second+index)) = *pvalue;
           return true;
	}	
	
	if(m_pSysVarHouse !=0)
		return m_pSysVarHouse->setVar(name,pvalue);
		
        return false;		
}
	
Bool  CSMPVarHouse::setVar(String name, PFloat pvalue)
{//改变变量值
	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);
	
	//这个变量不存在,返回false	
	FloatHashtable::iterator pf;
	pf = m_UserFloatHash.find(basename);
	if( pf != m_UserFloatHash.end()){
	   *((PFloat)((*pf).second+index)) = *pvalue;	
           return true;
	}	
	
	if(m_pSysVarHouse !=0)			
		return m_pSysVarHouse->setVar(name,pvalue);
	
	return false;	

}
	
Bool  CSMPVarHouse::setVar(String name, PString pvalue)
{//改变变量值
	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);

	//这个变量不存在,返回false	
	StringHashtable::iterator ps;
	ps = m_UserStringHash.find(basename);
	if( ps != m_UserStringHash.end()){
	   *((PString)((*ps).second+index)) = *pvalue;	
           return true;
	}	
	
	if(m_pSysVarHouse !=0)		
		return m_pSysVarHouse->setVar(name,pvalue);
	
	return false;
}
	
Bool  CSMPVarHouse::setVar(String name, PBool pvalue)
{//改变变量值
	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);
	
	//这个变量不存在,返回false	
	BoolHashtable::iterator pb;
	pb = m_UserBoolHash.find(basename);
	if( pb != m_UserBoolHash.end()){
	   *((PBool)((*pb).second+index)) = *pvalue;		
           return true;
	}	
	
	if(m_pSysVarHouse !=0)	
		return m_pSysVarHouse->setVar(name,pvalue);
	
	return false;
}	
Bool  CSMPVarHouse::setVar(String name, PDate pvalue)
{//改变变量值
	int index =0;
	String basename;
	basename = UTIL::getArrayBaseName(name);
	index = UTIL::getArrayIndex(name);
	
	//这个变量不存在,返回false	
	DateHashtable::iterator pd;
	pd = m_UserDateHash.find(basename);
	if( pd != m_UserDateHash.end()){
           *((PDate)((*pd).second+index)) = *pvalue;		
           return true;
	}	
	
	if(m_pSysVarHouse !=0)		
		return m_pSysVarHouse->setVar(name,pvalue);
	
	return false;
}	

Bool  CSMPVarHouse::isExist(String name, VARTYPE& type)
{//判断变量是否存在.
	String basename;
	basename = UTIL::getArrayBaseName(name);
	IntHashtable::iterator pi;
	pi = m_UserIntHash.find(basename);
	if( pi != m_UserIntHash.end()){
		type = XMLINT;
		return true;
	}

	StringHashtable::iterator ps;
	ps = m_UserStringHash.find(basename);
	if( ps != m_UserStringHash.end()){ 
		type = XMLSTRING;
		return true;
	}

	FloatHashtable::iterator pf;
	pf = m_UserFloatHash.find(basename);
	if( pf != m_UserFloatHash.end()){
                type = XMLFLOAT;
		return true;
	}

	BoolHashtable::iterator pb;
	pb = m_UserBoolHash.find(basename);
	if( pb != m_UserBoolHash.end()){
                type = XMLBOOL;
		return true;
	}

	DateHashtable::iterator pd;
	pd = m_UserDateHash.find(basename);
	if( pd != m_UserDateHash.end()){
                type = XMLDATE;
		return true;
	}
	
	if(m_pSysVarHouse !=0)
		return m_pSysVarHouse->isExist(name,type);
		
	return false;
}
