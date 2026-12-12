/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _SMGPACKET_H
#define _SMGPACKET_H

/********************************************
           SMG与VSP接口类
 *******************************************/    
enum ATTR_CODE{
   Attr_VSP_ID = 1,                //String
   Attr_SMG_ID = 2,                //String
   Attr_Src_Terminal_Id = 3,       //String
   Attr_Dest_Terminal_Id = 5,      //String
   Attr_Service_Id  = 6,           //String
   Attr_Fee_User_Type = 7,         //Octet
   Attr_Fee_Type  = 8,             //String
   Attr_Fee_Code  = 9,             //String
   Attr_Fee_Terminal_Id = 10,      //String
   Attr_Priority  = 11,            //Octet
   Attr_Data_Type  = 12,           //Octet
   Attr_Data_Encode  = 13,         //Octet
   Attr_Registered_delivery = 14,  //Octet
   Attr_Message_State = 15,        //Integer
   Attr_Valid_Time  = 16,          //Time
   Attr_Schedule_Time = 17,        //Time
   Attr_Done_Time  = 18,           //Time
   Attr_Submit_Time  = 19,         //Time
   Attr_Content   = 20,            //Octets
   Attr_Error_Code = 21,           //Integer
   Attr_Reply_Message = 22,        //String
   Attr_Mobile_Vendor  = 23,       //Octet
   Attr_GW_Message_Id = 24,         //Integer
   Attr_Mobile_Model  = 26,         //Octet
   Attr_MOT_Flag = 27,              //Octet for SGIP.
   Attr_Fixed_Message_Style = 28,   //Octet for fixed
   Attr_Fixed_Subscribe_Type = 29,  //Octet for fixed
   Attr_Fixed_Request_Method = 30,   //Octet for fixed
   Attr_Fixed_Area_Code = 31,        //Octet for fixed
   Attr_Fixed_Operation_Code = 32,   //Integer for fixed
   Attr_Fixed_Top_Fee = 33,           //String for fixed   
   Attr_Display_Flag = 34             //Octet 在手机上直接显示短信
   
};

#define MAX_ATTR_CODE  40

enum ATTR_TYPE{
   NODEF = 0,
   OCTET = 1,
   INTEGER,
   SHORT,
   TIME,
   STRING,
   OCTETS
};
   
#define   OCTET_LEN     1
#define   INTEGER_LEN   4
#define   SHORT_LEN     2
#define   TIME_STRLEN      strlen("YYYYMMDDhhmmss")

#define   HEADER_LEN    12

#define   TYPE_SUBMIT    		0x00000001    //VSP->GW:中间件发短信
#define   TYPE_SUBMIT_RESP 	    0x00000003    //VSP<-GW:"移动网关收到"报告
#define   TYPE_SUBMIT_RECP 	    0x00000005    //VSP<-GW:"用户手机收到"报告
#define   TYPE_DELIVER   		0x00000007    //VSP<-GW:上行信息


#define MAX_PACKET_BUF_SIZE 4*1024   
#define MAX_ATTR_COUNTS     100

typedef   bool Bool;
typedef   int  MSG_TYPE; 
class CSMGPacket
{
public:
   CSMGPacket();
   Bool Parse(char* pdata, int len); //从pdata内容构造一个.
   virtual ~CSMGPacket();
   CSMGPacket(const CSMGPacket&nother);
   CSMGPacket& operator = (const CSMGPacket&nother);
   
public:     
   Bool  setAttribute(ATTR_CODE code, ATTR_TYPE type, const void* pdata, int datalen = 0);
   Bool  getAttribute(ATTR_CODE code, ATTR_TYPE &type, void* pdata, int &len);
   Bool  isAttributeExist(ATTR_CODE code);
      
   int   getPacketLen() { return m_len; }
   char* getPacketBuffer() { return m_buf; } 

   MSG_TYPE  getPacketType() { return m_msgtype; }
   void      setPacketType(MSG_TYPE msgtype){ m_msgtype = msgtype;	}
   int       getPacketSeq() { return m_msgseq; }
   void      setPacketSeq(int msgseq) { m_msgseq = msgseq; }
 
private: 
   ATTR_TYPE getAttrType(ATTR_CODE code);

   char  m_buf[MAX_PACKET_BUF_SIZE]; 
   int   m_len;
   
   int   m_attrcounts;
   int   m_attrBeginPos[MAX_ATTR_COUNTS]; 
  
   int   m_msgtype;
   int   m_msgseq; 
};	

#endif
