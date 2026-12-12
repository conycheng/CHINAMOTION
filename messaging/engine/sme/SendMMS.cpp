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
 *         Modify: zhst  Date: 2003-11-18. Add MMS support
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
#include "../include/SMGPacket.h"

#include "../include/smspipe.h"
#include "../include/SendMMS.h"

/*************************************************
  发送短信元素，要发送的东西
   1）可能是字符常量。
   2）也可能是变量，从系统变量中取。
**************************************************/
CSendMMS::CSendMMS() {
    m_strToMobile = "";
    m_strContent = "";
    m_strPreCode = "";
    m_strMMS_ID = "";
    m_pVars = 0;

}
CSendMMS::CSendMMS(SMEID smeid, CVarHouse* pVars) : CSME(SME_SENDMMS, smeid) {
    m_strToMobile = "";
    m_strContent = "";
    m_strPreCode = "";
    m_strMMS_ID = "";
    m_pVars = pVars;
}
CSendMMS::~CSendMMS() {
    //LOG("~CSendMMS()");
}

//XPL使用方法

int CSendMMS::getEvtList(SMEEVT_ITEM evtlist[]) {
    SMEEVT_ITEM  EvtList[2];
    REGEVT(0, "onOK", 0);
    REGEVT(1, "onError", 1);
    memcpy(evtlist, EvtList, sizeof(EvtList));
    return sizeof(EvtList) / sizeof(SMEEVT_ITEM);
}

void CSendMMS::setContent(String &strContent) {
    m_strContent = strContent;
}

void CSendMMS::setDecode(String &strPreCode) {
    m_strPreCode = strPreCode;
}

void CSendMMS::setToMobile(String &strToMobile) {
    m_strToMobile = strToMobile;
}

void CSendMMS::setMMS_ID(const String& strMMS_ID){
   m_strMMS_ID = strMMS_ID;
}

void CSendMMS::debug()
{
    cout <<"发送短信MMS：CSendMMS(ID:" << getID() << ")" << endl;
    cout <<"\t--内容:" << m_strContent << endl;
    cout <<"\t--解码:" << m_strPreCode << endl;
    cout <<"\t--目标号码:" << m_strToMobile << endl;
    cout <<"\t--MMS_ID:" << m_strMMS_ID << endl;
    cout <<"----------" << endl;

}

EVENT CSendMMS::fetchMMS_ID(String &mms)
{
    //========================
    //Int intvalue = 0;
    //Float floatvalue = 0;
    String stringvalue = "";
    //Bool boolvalue = false;
    //Date datevalue;
    //========================

    String mms_var = "";
    mms = m_strMMS_ID;
    if(true == UTIL::convertNormal(m_pVars, m_strMMS_ID, mms_var)){
        //现在exptmp ="a[5]", "a"形式.
        VARTYPE type;
        if (false == m_pVars->isExist(mms_var, type)) {
            SMELOG("错误：变量不存在");
            return onERROR;  //变量没有定义
        }

        switch (type) {
            case XMLINT:
            case XMLFLOAT:
                return onERROR;

            case XMLSTRING:
                m_pVars->getVar(mms_var, stringvalue);
                mms = stringvalue;
                break;

            case XMLBOOL:
            case XMLDATE:

                return onERROR;

            default:
                return onERROR;
        }
    } //mms取到.

    SMELOG("彩信MMS_ID:%s", mms.c_str());


 //   pkt.setAttribute(Attr_MMS_Id, STRING, mms.c_str());

  return onOK;
}

//FDL使用方法
EVENT CSendMMS::toDo() 
{
    SMELOG("-->发送短信MMS SME");	
    String mobile = ""; //对方的手机号码.
    String msg = "";    //要发的短信内容.

    char buf[64] = "";
    String tmpstr;
    //========================
    Int intvalue = 0;
    Float floatvalue = 0;
    String stringvalue = "";
    Bool boolvalue = false;
    Date datevalue;
    //========================

    String content_var = "";  
    msg = m_strContent;         
    if(true == UTIL::convertNormal(m_pVars, m_strContent, content_var)){
        //现在exptmp ="a[5]", "a"三种形式.
        VARTYPE type;
        if (false == m_pVars->isExist(content_var, type)) {
            return onERROR;         //变量没有定义
        }

        switch (type) {
            case XMLINT:
                m_pVars->getVar(content_var, intvalue);
                sprintf(buf, "%d", intvalue);
                msg = String(buf);
                break;
            case XMLFLOAT:
                m_pVars->getVar(content_var, floatvalue);
                sprintf(buf, "%f", floatvalue);
                msg = String(buf);
                break;
            case XMLSTRING:
                m_pVars->getVar(content_var, stringvalue);
                msg = stringvalue;
                break;
            case XMLBOOL:
                m_pVars->getVar(content_var, boolvalue);
                msg = (boolvalue == true) ? BOOLTRUE : BOOLFALSE;
                break;
            case XMLDATE:
                m_pVars->getVar(content_var, datevalue);
                datevalue.GetFormatString(tmpstr);
                msg = tmpstr;
                break;
            default:
                return onERROR;
        }
    } //msg取到.

    SMELOG("短信内容:%s", msg.c_str());

    String mobile_var = "";   
    mobile = m_strToMobile;    
    if(true == UTIL::convertNormal(m_pVars, m_strToMobile, mobile_var)){
        //现在exptmp ="a[5]", "a"形式.
        VARTYPE type;
        if (false == m_pVars->isExist(mobile_var, type)) {
            SMELOG("错误：变量不存在"); 	
            return onERROR;  //变量没有定义
        }

        switch (type) {
            case XMLINT:
            case XMLFLOAT:
                return onERROR;

            case XMLSTRING:                
                m_pVars->getVar(mobile_var, stringvalue);
                mobile = stringvalue;                
                break;

            case XMLBOOL:
            case XMLDATE:
                return onERROR;

            default:
                return onERROR;
        }
    } //mobile取到.
        
    SMELOG("短信目标号码:%s", mobile.c_str());

    //写入到发送PIPE中去。
    CSmsPipe *pPipe = CSmsPipe::getSmsPipe();
    CSMGPacket pkt;
            
    //@VSP_ID   1 String  
    String VSP_ID;
    m_pVars->getVar("VSP_ID", VSP_ID);
    pkt.setAttribute(Attr_VSP_ID, STRING, VSP_ID.c_str());
    SMELOG("VSP_ID: %s",VSP_ID.c_str());
    
    //@Service_Id  6 String
    String Service_Id;
    m_pVars->getVar("SERVICE_ID", Service_Id);
    pkt.setAttribute(Attr_Service_Id, STRING, Service_Id.c_str());
    SMELOG("SERVICE_ID: %s",Service_Id.c_str());
    
    //@Fee_User_Type 7 Octet
    Int Fee_User_Type;
    m_pVars->getVar("FEE_USER_TYPE", Fee_User_Type);
    pkt.setAttribute(Attr_Fee_User_Type, OCTET, &Fee_User_Type);
    SMELOG("FEE_USER_TYPE: %d",Fee_User_Type);

    if(Fee_User_Type == 3){ //对Fee_Terminal_Id计费
    	String Fee_Terminal_Id;
    	m_pVars->getVar("FEE_MOBILE", Fee_Terminal_Id);
    	pkt.setAttribute(Attr_Fee_Terminal_Id, STRING, Fee_Terminal_Id.c_str());
    	SMELOG("FEE_MOBILE: %s",Fee_Terminal_Id.c_str());
    }
    
    //@Fee_Type  8 String
    String Fee_Type;
    m_pVars->getVar("FEE_TYPE", Fee_Type);
    pkt.setAttribute(Attr_Fee_Type, STRING, Fee_Type.c_str()); 
    SMELOG("FEE_TYPE: %s",Fee_Type.c_str());    
    
    //@Fee_Code  9 String   
    String Fee_Code;
    m_pVars->getVar("FEE_CODE", Fee_Code);
    pkt.setAttribute(Attr_Fee_Code, STRING, Fee_Code.c_str()); 
    SMELOG("FEE_CODE: %s",Fee_Code.c_str());    
    
    //@Data_Type 12 Octet
    Int Data_Type;
    m_pVars->getVar("DATA_TYPE", Data_Type); 

//begin::for MMS Application 
//added by zhst
    const Int DATA_TYPE_MMS_TEXT = 10;
    Data_Type = DATA_TYPE_MMS_TEXT;//Is MMS Text Message
    String mms;
    if(fetchMMS_ID(mms) != onOK)
	return onERROR;
    pkt.setAttribute(Attr_MMS_Id, STRING, mms.c_str());
//end::for MMS Application

    pkt.setAttribute(Attr_Data_Type, OCTET, &Data_Type);   
    SMELOG("DATA_TYPE: %d",Data_Type);    
     
    //@Data_Encode 13 Octet	
    Int Data_Encode;
    m_pVars->getVar("DATA_ENCODE", Data_Encode);
    pkt.setAttribute(Attr_Data_Encode, OCTET, &Data_Encode); 
    SMELOG("DATA_ENCODE: %d",Data_Encode);    
    
    //@Mobile_Vendor 23 Octet	
    Int Mobile_Vendor;
    m_pVars->getVar("MOBILE_VENDOR", Mobile_Vendor);
    if(Mobile_Vendor != 0x000000ff){
    	pkt.setAttribute(Attr_Mobile_Vendor, OCTET, &Mobile_Vendor); 
    	SMELOG("MOBILE_VENDOR: %d",Mobile_Vendor); 
    }

    //@Mobile_Model 26 Octet	
    Int Mobile_Model;
    m_pVars->getVar("MOBILE_MODEL", Mobile_Model); 
    if(Mobile_Model != 0x000000ff){  
    	pkt.setAttribute(Attr_Mobile_Model, OCTET, &Mobile_Model); 
    	SMELOG("MOBILE_MODEL: %d",Mobile_Model); 
    }
    
    Int MsgSeq = 0;
    //@Registered_Delivery 14 Octet	
    Int Registered_Delivery;    
    m_pVars->getVar("REGISTERED_DELIVERY", Registered_Delivery);
    if(Registered_Delivery != 0x000000ff){ 
       pkt.setAttribute(Attr_Registered_delivery, OCTET, &Registered_Delivery); 
       SMELOG("REGISTERED_DELIVERY: %d",Registered_Delivery);
              
       if(Registered_Delivery == 0){ //没有接收状态报告包
			MsgSeq = UTIL::seqmaker(1,(UINT)MsgSeq);
        	SMELOG("Random MSGSEQ:0x%08x", (UINT)MsgSeq);
    		pkt.setPacketSeq(MsgSeq);
       }        
       if(Registered_Delivery == 1 || Registered_Delivery == 2){ //有接收状态报告包    		    		
    		m_pVars->getVar("MSGSEQ", MsgSeq); 
    		if(MsgSeq == 0xffffffff){          	
    			SMELOG("WARN:服务希望接受状态报告包,但是没有给@MSGSEQ赋值,所以系统自动赋随机值");
    			MsgSeq = UTIL::seqmaker(1,(UINT)MsgSeq);
        		SMELOG("Random MSGSEQ:0x%08x", (UINT)MsgSeq);
    		}else{
    			MsgSeq = UTIL::seqmaker(0,(UINT)MsgSeq);
        		SMELOG("Regular MSGSEQ:0x%08x", (UINT)MsgSeq);
        	}
    		pkt.setPacketSeq(MsgSeq);
       }
    } else {
    		MsgSeq = UTIL::seqmaker(1,(UINT)MsgSeq);
        	SMELOG("Random MSGSEQ:0x%08x", (UINT)MsgSeq);
    		pkt.setPacketSeq(MsgSeq);    	
    }  
	   
    //@MOT_Flag 27 Octet for SGIP
    Int MOT_Flag;
    m_pVars->getVar("MOT_FLAG", MOT_Flag);
    if(MOT_Flag != 0x000000ff){
       pkt.setAttribute(Attr_MOT_Flag, OCTET, &MOT_Flag); 
       SMELOG("MOT_FLAG: %d",MOT_Flag);
    }   
       	   
    //@SERVICE_NUM,短信接入号码
    String SERVICE_NUM;
    m_pVars->getVar("SERVICE_NUM", SERVICE_NUM);
    pkt.setAttribute(Attr_Src_Terminal_Id, STRING, SERVICE_NUM.c_str()); 
    SMELOG("短信接入号（源号码): %s",SERVICE_NUM.c_str());    

    //@Diaplsy_Flag 34 Octet 
    Int Display_Flag;
    m_pVars->getVar("DISPLAY_FLAG", Display_Flag);
    if(Display_Flag != 0x000000ff){
       pkt.setAttribute(Attr_Display_Flag, OCTET, &Display_Flag); 
       SMELOG("DISPLAY_FLAG: %d",Display_Flag);
    }
//===========图片铃声增加的
	Int TP_PID;
	m_pVars->getVar("TP_PID", TP_PID);   
	if(TP_PID != 0xffffffff){ 
		pkt.setAttribute(Attr_TP_PID, OCTET, &TP_PID);
		SMELOG("TP_PID:%d",TP_PID);
	}
	
	Int TP_UDHI;
	m_pVars->getVar("TP_UDHI", TP_UDHI);   
	if(TP_UDHI != 0xffffffff){ 
		pkt.setAttribute(Attr_TP_UDHI, OCTET, &TP_UDHI);
		SMELOG("TP_UDHI:%d",TP_UDHI);
	}
//===========是固网短信，需要增设固网相关Key ==================     
    Int GW_Message_Id;
    m_pVars->getVar("GW_MESSAGE_ID", GW_Message_Id);
    if(GW_Message_Id != 0xffffffff){ 
    	//Attr_GW_Message_Id    	
		pkt.setAttribute(Attr_GW_Message_Id, INTEGER, &GW_Message_Id); 
		SMELOG("GW_MESSAGE_ID:%d",GW_Message_Id);
	}
		    	    	
    //Attr_Fixed_Operation_Code
    Int Fixed_Operation_Code;
    m_pVars->getVar("FIXED_OPERATION_CODE",Fixed_Operation_Code);
    if(Fixed_Operation_Code != 0xffffffff){  	
		pkt.setAttribute(Attr_Fixed_Operation_Code, INTEGER, &Fixed_Operation_Code);     	    	
		SMELOG("FIXED_OPERATION_CODE:0x%x",Fixed_Operation_Code);
	}
		
	//Attr_Fixed_Message_Style
	Int Fixed_Message_Style;
    m_pVars->getVar("FIXED_MESSAGE_STYLE",Fixed_Message_Style);
	if(Fixed_Message_Style != 0x000000ff){    	
		pkt.setAttribute(Attr_Fixed_Message_Style, OCTET, &Fixed_Message_Style);     	    	
		SMELOG("FIXED_MESSAGE_STYLE:%d",Fixed_Message_Style);
	}

	//Attr_Fixed_Top_Fee
	String Fixed_Top_Fee;
   	m_pVars->getVar("FIXED_TOP_FEE",Fixed_Top_Fee);
	if(Fixed_Top_Fee != ""){    	
		pkt.setAttribute(Attr_Fixed_Top_Fee, STRING, &Fixed_Top_Fee);     	    	
		SMELOG("FIXED_TOP_FEE:%s",Fixed_Top_Fee.c_str());
	}
				
   	//Attr_Fixed_Request_Method
   	Int Fixed_Request_Method;
   	m_pVars->getVar("FIXED_REQUEST_METHOD",Fixed_Request_Method);
   	if(/*Fixed_Request_Method != 0x000000ff && */Fixed_Operation_Code == 0x8081){
		pkt.setAttribute(Attr_Fixed_Request_Method, OCTET, &Fixed_Request_Method);     	
		SMELOG("FIXED_REQUEST_METHOD:%d",Fixed_Request_Method);
	}	
		
   	//Attr_Fixed_Area_Code
   	Int Fixed_Area_Code;
   	m_pVars->getVar("FIXED_AREA_CODE",Fixed_Area_Code);
   	if(/*Fixed_Area_Code != 0x000000ff && */Fixed_Operation_Code == 0x8081){
		pkt.setAttribute(Attr_Fixed_Area_Code, OCTET, &Fixed_Area_Code);     	    	    	
		SMELOG("FIXED_AREA_CODE:%d",Fixed_Area_Code);
	}
//=========================================================
         
    //目标手机号码
    pkt.setAttribute(Attr_Dest_Terminal_Id, STRING, mobile.c_str()); 
  
    //短信的内容.           
    if (m_strPreCode == "TRUE" || m_strPreCode == "true") { //需要解码.
        int len = msg.length();
        SMELOG("编码长度:%d",len);
        int msglength = len/2;   //系统使用2倍编码法，所以解码要除2。
        SMELOG("解码长度:%d",msglength);
        //char *buf = new char[msglength];
        char buf[1024]; 
        UTIL::decode(buf, msg.c_str(), msg.length());
        SMELOG("解码完成");
        if(false == pkt.setAttribute(Attr_Content, OCTETS, buf, msglength)){
           SMELOG("把短信内容(长度: %s)加入到包中失败，可能是超长",msglength);
           //delete [] buf;
           return onERROR;
        }   
        SMELOG("解码清除");
        //delete [] buf;
    }else{
        if(false == pkt.setAttribute(Attr_Content, OCTETS, msg.c_str(), msg.length())){
           SMELOG("把短信内容(长度: %s)加入到包中失败，可能是超长",msg.length());	
           return onERROR;
        }	
    }
    
    SMELOG("包总长度: %d",pkt.getPacketLen());
       
    SMELOG("发送短信MMS..."); 
    int rtn = pPipe->SendMsg(pkt.getPacketBuffer(), pkt.getPacketLen());    
    if(rtn <= 0){
        SMELOG("发送短信失败");
        return onERROR;
    }

    return onOK;

}
