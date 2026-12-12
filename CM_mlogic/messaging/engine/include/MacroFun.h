/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef _MAROCFUN_H
#define _MAROCFUN_H

extern "C" {
#include <time.h>	
}
       	
#define WARN(fmt, args...)                            \
do{     char        _pstr[32] = { 0 };                \
        time_t      _aclock;                          \
        time( &_aclock );                             \
        struct tm * _tmtime = localtime( &_aclock );  \
        strftime(_pstr,32, "%d/%m/%Y %T", _tmtime);   \
        fprintf(stdout, "%s: ",_pstr);                \
	fprintf(stdout, fmt, ##args);                 \
	fprintf(stdout, "\n");                        \
}while (0)


//Debug输出信息到屏幕.
#ifdef DEBUG
	#define SCR(msg)                                              \
	do{                                                           \
	     if(g_DEBUG){                                             \
	     	char        _pstr[32] = { 0 };                        \
                time_t      _aclock;                                  \
                time( &_aclock );                                     \
                struct tm * _tmtime = localtime( &_aclock );          \
                strftime(_pstr,32, "%d/%m/%Y %T", _tmtime);           \
	        fprintf(stdout, "%s File:%s Line:%d\n\t",_pstr, __FILE__, __LINE__); \
	        fprintf(stdout, "%s\n", msg);                         \
	     }                                                        \
	}while (0)
	        
	#define SCRFMT(fmt, args...)                                  \
	do{                                                           \
	     if(g_DEBUG){                                             \
	     	char        _pstr[32] = { 0 };                        \
                time_t      _aclock;                                  \
                time( &_aclock );                                     \
                struct tm * _tmtime = localtime( &_aclock );          \
                strftime(_pstr,32, "%d/%m/%Y %T", _tmtime);           \
	        fprintf(stdout, "%s File:%s Line:%d\n\t",_pstr, __FILE__, __LINE__); \
    		fprintf(stdout, fmt, ##args);                         \
    		fprintf(stdout, "\n");                                \
    	     }                                                        \
	}while (0)
				        
#else	
	#define SCR(msg)  do{ ; }while(0)
	#define SCRFMT(fmt, args...)  do{ ; }while(0)
#endif

//LOG信息到文件
#ifdef  ENLOG
	//SME元素执行详细过程中使用的Log
	#define SMELOG(fmt, args...)         \
	do{                                  \
	     if(g_ENLOG)                     \
	        m_pLog->LogFmt(fmt, ##args); \
	}while (0)

	//SMP执行详细过程中使用的Log
	#define SMPLOG(fmt, args...)         \
	do{                                  \
	     if(g_ENLOG)                     \
	        m_pLog->LogFmt(fmt, ##args); \
	}while (0)
	
	//SVC执行详细过程中使用的Log
	#define SVCLOG(fmt, args...)         \
	do{                                  \
	    if(g_ENLOG)                      \
	        m_pLog->LogFmt(fmt, ##args); \
	}while (0)
#else	
	#define SMELOG(args...) do{ ; }while(0)
	#define SMPLOG(args...) do{ ; }while(0)
	#define SVCLOG(args...) do{ ; }while(0)	
#endif
	
#define MIN(a, b)  (((a) < (b)) ? (a) : (b))
#define MAX(a, b)  (((a) > (b)) ? (a) : (b))

#define  REGEVT(idx,lab,code)                \
         do{                                 \
            memset(&EvtList[idx],0x00,sizeof(SMEEVT_ITEM)); \
            strcpy(EvtList[idx].xmllab,lab); \
            EvtList[idx].event = code;       \
         }while(0)
         

#define CHK_OCI_RETURN()                     \
        do{                                  \
            if(status != OCI_SUCCESS)        \
                return onDBERROR;            \
        }while(0)
         

#endif
