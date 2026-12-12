/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*****************************************************************
 *     润迅短信业务中间件 CM Short Message Service Middleware
 *     Code: curber.     Date: 2002-07-2.
 *     Note
 *         Modify:
 *
 *****************************************************************/

#include "SMGPacket.h"

#include <string.h>	
#include <netinet/in.h>
#include <stdio.h>

#define   _NWORDER       //使用网络顺序

/********************************************
           SMG于VSP接口类
 *******************************************/ 

CSMGPacket::CSMGPacket()
{
   memset(m_buf,0x00,sizeof(m_buf));	
   memset(m_attrBeginPos,0,sizeof(m_attrBeginPos));
   m_len = HEADER_LEN;	
   m_attrcounts = 0;
   m_msgtype = 0;
   m_msgseq = 0; 
}

Bool CSMGPacket::Parse(char* pdata, int len)
{
    //从pdata内容构造一个.
   memset(m_buf,0x00,sizeof(m_buf));	
   memset(m_attrBeginPos,0,sizeof(m_attrBeginPos));
   m_len = 0;	
   m_msgseq = 0;
   m_msgtype = 0;
   m_attrcounts = 0; 

   //取包头信息：总长，消息类型，Seq
   int total = 0;
   memcpy(&total,pdata,4);
#ifdef  _NWORDER   
   total = ntohl(total);   
#endif

   if(total != len)
      return false;

   int msgtype = 0;   
   memcpy(&msgtype,&pdata[4],4); //消息类型
#ifdef _NWORDER
   msgtype = ntohl(msgtype);   
#endif   
   
   int msgseq = 0;      
   memcpy(&msgseq,&pdata[8],4);  //Seq
#ifdef _NWORDER
   msgseq = ntohl(msgseq);   
#endif  
      
   int pos = HEADER_LEN;
   while(pos <= len-3){
	   	m_attrBeginPos[m_attrcounts] = pos;
	   	//char attrcode = pdata[pos];
	   	short attrlen = 0;
	   	memcpy(&attrlen, &pdata[pos+1], 2);
	#ifdef  _NWORDER
	        attrlen = ntohs(attrlen);   	
	#endif
	
	   	pos += attrlen;
	   	if(pos > len)
	   	   return false;
	   	    
	   	m_attrcounts++;
   };
      
   m_len = len;	       
   m_msgseq = msgseq;
   m_msgtype = msgtype;
   memcpy(m_buf,pdata,len);
   return true;
}   

CSMGPacket::~CSMGPacket()
{
	
}
   
CSMGPacket::CSMGPacket(const CSMGPacket& another)
{
   memset(m_buf,0x00,sizeof(m_buf));	 	
   memcpy(m_buf, another.m_buf,MAX_PACKET_BUF_SIZE);
   m_len = another.m_len;
   
   m_attrcounts = another.m_attrcounts;
   memcpy(m_attrBeginPos,another.m_attrBeginPos,sizeof(m_attrBeginPos));    
   
   m_msgtype = another.m_msgtype;
   m_msgseq = another.m_msgseq; 	
}

CSMGPacket& CSMGPacket::operator = (const CSMGPacket& another)
{
   memset(m_buf,0x00,sizeof(m_buf));		
   memcpy(m_buf, another.m_buf,MAX_PACKET_BUF_SIZE);
   m_len = another.m_len;
   
   m_attrcounts = another.m_attrcounts;
   memcpy(m_attrBeginPos,another.m_attrBeginPos,sizeof(m_attrBeginPos));
   
   m_msgtype = another.m_msgtype;
   m_msgseq = another.m_msgseq; 
   
   return *this;   
}
	
Bool CSMGPacket::setAttribute(ATTR_CODE code, ATTR_TYPE type, const void* pdata, int datalen)
{
    
    if(m_attrcounts >= MAX_ATTR_COUNTS)
       return false;
    
    if(MAX_PACKET_BUF_SIZE < m_len+datalen+3)  //超出m_buf的总长。
       return false;
          
    m_attrBeginPos[m_attrcounts] = m_len;
    
    char   attr_code;
    short  value_len = 0;
    short  tmp_len = 0;
    int    tmp_int = 0;
    short  tmp_short = 0;
    switch (type){
    	case OCTET:
    	     attr_code = (char)code;
    	     m_buf[m_len] = attr_code; 
    	     m_len ++;
    	     
    	     value_len = OCTET_LEN;

#ifdef  _NWORDER //长度变网络顺序
             tmp_len = htons(value_len+3);
    	     memcpy(&m_buf[m_len], &tmp_len, 2);
#else
             tmp_len = value_len+3;
             memcpy(&m_buf[m_len], &tmp_len, 2);            	     
#endif    	     
    	     m_len += 2;
    	     
    	     memcpy(&m_buf[m_len], pdata, value_len);
    	     m_len += value_len;
    	     break;
    	     
        case INTEGER:
    	     attr_code = (char)code;
    	     m_buf[m_len] = attr_code;
    	     m_len ++;
    	     
    	     value_len = INTEGER_LEN;
#ifdef  _NWORDER  //长度变网络顺序
             tmp_len = htons(value_len+3);
    	     memcpy(&m_buf[m_len], &tmp_len, 2);
#else
             tmp_len = value_len+3;
             memcpy(&m_buf[m_len], &tmp_len, 2);            	     
#endif 
    	     m_len += 2;
    	   
#ifdef _NWORDER   //内容变网络顺序 	     	     
    	     tmp_int = *(int*)pdata;
    	     tmp_int = htonl(tmp_int);
    	     memcpy(&m_buf[m_len], &tmp_int, value_len);
#else    	     
    	     memcpy(&m_buf[m_len], pdata, value_len);
#endif    	     
    	     m_len += value_len;        
             break;
             
        case SHORT:
    	     attr_code = (char)code;
    	     m_buf[m_len] = attr_code;
    	     m_len ++;
    	     
    	     value_len = SHORT_LEN;
#ifdef  _NWORDER  //长度变网络顺序
             tmp_len = htons(value_len+3);
    	     memcpy(&m_buf[m_len], &tmp_len, 2);
#else
             tmp_len = value_len+3;
             memcpy(&m_buf[m_len], &tmp_len, 2);            	     
#endif 
    	     m_len += 2;

#ifdef _NWORDER   //内容变网络顺序 	     
    	     tmp_short = *(short*)pdata;
    	     tmp_short = htons(tmp_short);
    	     memcpy(&m_buf[m_len], &tmp_short, value_len);
#else      	     
    	     memcpy(&m_buf[m_len], pdata, value_len);
#endif    	     
    	     m_len += value_len;        
             break;   
                       
        case TIME:
    	     attr_code = (char)code;
    	     m_buf[m_len] = attr_code;
    	     m_len ++;
    	     
    	     value_len = TIME_STRLEN;
#ifdef  _NWORDER  //长度变网络顺序
             tmp_len = htons(value_len+3);
    	     memcpy(&m_buf[m_len], &tmp_len, 2);
#else
             tmp_len = value_len+3;
             memcpy(&m_buf[m_len], &tmp_len, 2);            	     
#endif 
    	     m_len += 2;
    	     
    	     memcpy(&m_buf[m_len], pdata, value_len);
    	     m_len += value_len;        
             break;
             
        case STRING:
    	     attr_code = (char)code;
    	     m_buf[m_len] = attr_code;
    	     m_len ++;
    	     
    	     value_len = strlen((char*)pdata);
#ifdef  _NWORDER  //长度变网络顺序
             tmp_len = htons(value_len+3);
    	     memcpy(&m_buf[m_len], &tmp_len, 2);
#else
             tmp_len = value_len+3;
             memcpy(&m_buf[m_len], &tmp_len, 2);            	     
#endif 
    	     m_len += 2;
    	     
    	     memcpy(&m_buf[m_len], pdata, value_len);
    	     m_len += value_len;        
             break;
             
        case OCTETS:
    	     attr_code = (char)code;
    	     m_buf[m_len] = attr_code;
    	     m_len ++;
    	     
    	     value_len = datalen;
#ifdef  _NWORDER  //长度变网络顺序
             tmp_len = htons(value_len+3);
    	     memcpy(&m_buf[m_len], &tmp_len, 2);
#else
             tmp_len = value_len+3;
             memcpy(&m_buf[m_len], &tmp_len, 2);            	     
#endif 
    	     m_len += 2;
    	     
    	     memcpy(&m_buf[m_len], pdata, value_len);
    	     m_len += value_len;        
             break;  
                        
        default:
             return false;
    }// switch
    
    m_attrcounts ++;
    
    //改变Header的总长度字段.
#ifdef _NWORDER
    int total = htonl(m_len); 
    memcpy(m_buf, &total, 4);
#else
    memcpy(m_buf, &m_len, 4);
#endif
    //设MsgType
#ifdef _NWORDER
    int msgtype = htonl(m_msgtype); 
    memcpy(&m_buf[4], &msgtype, 4);
#else
    memcpy(&m_buf[4], &m_msgtype, 4);
#endif
    //设MsgSeq
#ifdef _NWORDER
    int msgseq = htonl(m_msgseq); 
    memcpy(&m_buf[8], &msgseq, 4);
#else
    memcpy(&m_buf[8], &m_msgseq, 4);
#endif   
 
    return true;
}
   
Bool CSMGPacket::getAttribute(ATTR_CODE code, ATTR_TYPE &type, void* pdata, int &len)
{
    
    for (int i=0; i<m_attrcounts; i++) {
    	if (m_buf[ m_attrBeginPos[i] ] == (char)code){
            ATTR_TYPE tmp_type = getAttrType(code); 
    	    if(tmp_type == NODEF)
    	         return false;
	     
            short attr_len = 0;
    	    memcpy(&attr_len, &m_buf[m_attrBeginPos[i]+1],2);
#ifdef _NWORDER    	    
    	    attr_len = ntohs(attr_len);	    
#endif    	    
    	    len = attr_len-3; //return len(数据的长度,不包含len,type.).
    	    
    	    short tmp_short = 0;
    	    int   tmp_int = 0;
            switch (tmp_type)
    	    {
    	    	case SHORT:
    	    	     memcpy(&tmp_short,&m_buf[m_attrBeginPos[i]+3],2); 
#ifdef _NWORDER    	    	     
    	    	     tmp_short = ntohs(tmp_short);
#endif    	    	     
    	    	     memcpy(pdata, &tmp_short,2); 
    	    	     break;
    	    	case INTEGER:
    	    	     memcpy(&tmp_int, &m_buf[m_attrBeginPos[i]+3],4);  
#ifdef _NWORDER    	    	     
    	    	     tmp_int = ntohl(tmp_int);
#endif    	    	     
    	    	     memcpy(pdata, &tmp_int,4);     	    	     
    	    	     break;    	    	
    	    	default:
    	    	     memcpy(pdata, &m_buf[m_attrBeginPos[i]+3],len); 
    	    }
    	    type = tmp_type;    	  	    	    	    	    
    	    return true;
    	} //if.
    } //for.
    
    return false;	
}
	
Bool CSMGPacket::isAttributeExist(ATTR_CODE code)
{
    for (int i=0; i<m_attrcounts; i++) {
    	if (m_buf[ m_attrBeginPos[i] ] == (char)code)
    	     return true;
    }	
    
    return false;
}
   	
ATTR_TYPE CSMGPacket::getAttrType(ATTR_CODE code)
{
    switch (code) {
          case Attr_VSP_ID:               //String
          case Attr_SMG_ID:               //String
          case Attr_Src_Terminal_Id:      //String
          case Attr_Dest_Terminal_Id:     //String
          case Attr_Service_Id:           //String
          case Attr_Reply_Message:        //String
          case Attr_Fee_Type:             //String
          case Attr_Fee_Code:             //String
          case Attr_Fee_Terminal_Id:      //String
          case Attr_Message_State:        //String          
          case Attr_Fixed_Top_Fee:        //String for fixed
               return STRING;
          
          case Attr_GW_Message_Id:        //Integer
//          case Attr_Message_State:        //Integer
          case Attr_Error_Code:           //Integer  
          case Attr_Fixed_Operation_Code: //Integer for fixed
               return INTEGER;
                  
          case Attr_Valid_Time:           //Time
          case Attr_Schedule_Time:        //Time
          case Attr_Done_Time:            //Time
          case Attr_Submit_Time:          //Time
               return TIME;
          
          case Attr_Mobile_Vendor:        //Octet
          case Attr_Fee_User_Type:        //Octet
          case Attr_Priority:             //Octet
          case Attr_Data_Type:            //Octet
          case Attr_Data_Encode:          //Octet
          case Attr_Registered_delivery:  //Octet
          case Attr_Mobile_Model:         //Octet
          case Attr_Display_Flag:         //Octet
          case Attr_MOT_Flag:             //Octet for SGIP
          case Attr_Fixed_Message_Style:   //Octet for fixed
          case Attr_Fixed_Subscribe_Type:   //Octet for fixed
          case Attr_Fixed_Request_Method:   //Octet for fixed
          case Attr_Fixed_Area_Code:        //Octet for fixed
               return OCTET;
          
          case Attr_Content:             //Octets
               return OCTETS;
    }
    
    return NODEF;	
}
