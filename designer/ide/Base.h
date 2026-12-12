/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _BASE_H
#define _BASE_H
#define SME_SMP 9999
#define DEFAULT_SVC_PATH "c:\\1.svc"

enum  VAR_TYPE{
	XMLNULL = 0,
	XMLINT = 1,
	XMLFLOAT = 2,
	XMLSTRING = 3,
	XMLDATE = 4,
	XMLBOOL = 5,
};

enum SMETYPE{
	SME_NULL =      0,
	SME_VAR =       1,	
    SME_ASSIGN =    2,
	SME_ALGORITHM = 3,
	SME_IF =        4,	
	SME_DS =        5,	
	SME_SQL =       6,
	SME_PROC =      7,
    SME_FILE =      8,	
	SME_RECVMSG =   9,
	SME_SENDMSG =   10,
	SME_LOG =       11,
	SME_EXIT =      12,
	SME_SLEEP =     13,
    SME_DLLLIB =    14,
	SME_DLLCALL =   15,
	
	SME_START =     99,
};

typedef struct{
        UINT     index;
        char  	 tag[32]; 
        UINT     links;            
}TAG_ITEM;

#define  MAX_FROMLINK_COUNTS    1024
#define  MAX_TOLINK_COUNTS    	10
#define  MAX_ELEMENT_COUNTS     30

#define  MAX_PARAM_COUNTS       10

#define  REG_TAG(idx,str)                             		\
         do{                                          		\
         	if(idx == 0)							  		\
         		if(m_nSMEType == SME_START)                 \
         	    	m_nFromPorts = 0;                     	  	\
         	    else                                        \
         	    	m_nFromPorts = 1;                     	  	\
         	else                                      		\
         		if(m_nSMEType != SME_EXIT) m_nToPorts++;	\
	        memset(&m_tagItem[idx],0x00,sizeof(TAG_ITEM)); 	\
         	m_tagItem[idx].index = idx;               		\
            strcpy(m_tagItem[idx].tag, str); 		  		\
            m_tagItem[idx].links = 0;                		\
         }while(0)
         
#define  KV_BEGIN(element)                                  \
		 {  int  index_spwub123 = 0;                        \
		    for(int i_spwub123=0; i_spwub123<MAX_ELEMENT_COUNTS; i_spwub123++){        \
		    	if(m_KVName[i_spwub123] == ""){             \
		    	     index_spwub123 = i_spwub123;           \
		    	     m_KVName[index_spwub123] = element;    \
		    	     break;                                 \
		    	}                                           \
		    }

#define  ADD_KVP(key,value)                                 \
			do{                                                \
         		m_KVPairs[index_spwub123].SetAt(key,value);     \
			}while(0) 
		    		
#define  KV_END()                                           \
		 }

#define  KV_CLEAR()											\
		 do{								                \
		    for(int i_spwub123=0; i_spwub123<MAX_ELEMENT_COUNTS; i_spwub123++){        \
		    	m_KVName[i_spwub123] = "";                  \
				m_KVPairs[i_spwub123].RemoveAll();             \
			}                                               \
		 }while(0)




 #define DECLARE_SERIAL_CELL(class_name)		\
	_DECLARE_DYNCREATE(class_name)				\
	friend CArchive& AFXAPI						\
	operator>>(CArchive& ar, class_name* &pOb);




#endif   //_BASE_H