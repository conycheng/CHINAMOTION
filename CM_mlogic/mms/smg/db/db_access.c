
/* Result Sets Interface */
#ifndef SQL_CRSR
#  define SQL_CRSR
  struct sql_cursor
  {
    unsigned int curocn;
    void *ptr1;
    void *ptr2;
    unsigned int magic;
  };
  typedef struct sql_cursor sql_cursor;
  typedef struct sql_cursor SQL_CURSOR;
#endif /* SQL_CRSR */

/* Thread Safety */
typedef void * sql_context;
typedef void * SQL_CONTEXT;

/* Object support */
struct sqltvn
{
  unsigned char *tvnvsn; 
  unsigned short tvnvsnl; 
  unsigned char *tvnnm;
  unsigned short tvnnml; 
  unsigned char *tvnsnm;
  unsigned short tvnsnml;
};
typedef struct sqltvn sqltvn;

struct sqladts
{
  unsigned int adtvsn; 
  unsigned short adtmode; 
  unsigned short adtnum;  
  sqltvn adttvn[1];       
};
typedef struct sqladts sqladts;

static struct sqladts sqladt = {
  1,1,0,
};

/* Binding to PL/SQL Records */
struct sqltdss
{
  unsigned int tdsvsn; 
  unsigned short tdsnum; 
  unsigned char *tdsval[1]; 
};
typedef struct sqltdss sqltdss;
static struct sqltdss sqltds =
{
  1,
  0,
};

/* File name & Package Name */
struct sqlcxp
{
  unsigned short fillen;
           char  filnam[13];
};
static struct sqlcxp sqlfpn =
{
    12,
    "db_access.pc"
};


static const unsigned int sqlctx = 1;


static struct sqlexd {
   unsigned int   sqlvsn;
   unsigned int   arrsiz;
   unsigned int   iters;
   unsigned int   offset;
   unsigned short selerr;
   unsigned short sqlety;
   unsigned int   occurs;
            short *cud;
   unsigned char  *sqlest;
            char  *stmt;
   sqladts *sqladtp;
   sqltdss *sqltdsp;
            void  **sqphsv;
   unsigned int   *sqphsl;
            int   *sqphss;
            void  **sqpind;
            int   *sqpins;
   unsigned int   *sqparm;
   unsigned int   **sqparc;
   unsigned short  *sqpadto;
   unsigned short  *sqptdso;
            void  *sqhstv[20];
   unsigned int   sqhstl[20];
            int   sqhsts[20];
            void  *sqindv[20];
            int   sqinds[20];
   unsigned int   sqharm[20];
   unsigned int   *sqharc[20];
   unsigned short  sqadto[20];
   unsigned short  sqtdso[20];
} sqlstm = {10,20};

/* SQLLIB Prototypes */
extern sqlcxt (/*_ void **, unsigned int *,
                   struct sqlexd *, struct sqlcxp * _*/);
extern sqlcx2t(/*_ void **, unsigned int ,
                   struct sqlexd *, struct sqlcxp * _*/);
extern sqlbuft(/*_ void **, char * _*/);
extern sqlgs2t(/*_ void **, char * _*/);
extern sqlorat(/*_ void **, unsigned int *, void * _*/);

/* Forms Interface */
static int IAPSUCC = 0;
static int IAPFAIL = 1403;
static int IAPFTL  = 535;
extern void sqliem(/*_ char *, int * _*/);

typedef struct { unsigned short len; unsigned char arr[1]; } VARCHAR;
typedef struct { unsigned short len; unsigned char arr[1]; } varchar;

/* CUD (Compilation Unit Data) Array */
static short sqlcud0[] =
{10,4138,0,0,0,
5,0,0,1,0,0,32,87,0,0,0,0,0,1,0,
20,0,0,0,0,0,60,102,0,0,0,0,0,1,0,
35,0,0,0,0,0,58,107,0,0,1,1,0,1,0,3,109,0,0,
54,0,0,2,0,0,27,160,0,0,4,4,0,1,0,1,5,0,0,1,5,0,0,1,5,0,0,1,10,0,0,
85,0,0,0,0,0,59,181,0,0,1,1,0,1,0,3,109,0,0,
104,0,0,3,0,0,30,189,0,0,0,0,0,1,0,
119,0,0,4,324,0,6,294,0,0,20,20,0,1,0,1,3,0,0,1,68,0,0,1,5,0,0,1,5,0,0,1,5,0,0,
1,5,0,0,1,3,0,0,1,5,0,0,1,5,0,0,1,5,0,0,1,3,0,0,1,3,0,0,1,3,0,0,1,5,0,0,1,3,0,
0,1,5,0,0,2,68,0,0,2,68,0,0,2,3,0,0,2,5,0,0,
214,0,0,5,284,0,6,421,0,0,20,20,0,1,0,1,68,0,0,1,68,0,0,1,3,0,0,1,3,0,0,1,3,0,
0,1,3,0,0,1,3,0,0,1,68,0,0,1,5,0,0,1,5,0,0,1,5,0,0,1,5,0,0,1,5,0,0,1,3,0,0,1,3,
0,0,1,5,0,0,1,3,0,0,1,3,0,0,2,3,0,0,2,5,0,0,
309,0,0,6,114,0,6,503,0,0,4,4,0,1,0,1,5,0,0,2,3,0,0,2,3,0,0,2,5,0,0,
340,0,0,7,472,0,6,591,0,0,20,20,0,1,0,1,5,0,0,1,3,0,0,1,5,0,0,1,3,0,0,1,5,0,0,
2,3,0,0,2,3,0,0,2,3,0,0,2,5,0,0,2,5,0,0,2,5,0,0,2,5,0,0,2,3,0,0,2,3,0,0,2,3,0,
0,2,5,0,0,2,3,0,0,2,3,0,0,2,3,0,0,2,5,0,0,
435,0,0,8,150,0,6,699,0,0,8,8,0,1,0,1,3,0,0,1,3,0,0,1,3,0,0,1,3,0,0,1,3,0,0,1,
3,0,0,2,3,0,0,2,5,0,0,
482,0,0,9,404,0,6,788,0,0,18,18,0,1,0,1,5,0,0,1,5,0,0,1,3,0,0,1,3,0,0,1,5,0,0,
2,5,0,0,2,68,0,0,2,5,0,0,2,3,0,0,2,68,0,0,2,3,0,0,2,5,0,0,2,3,0,0,2,3,0,0,2,68,
0,0,2,3,0,0,2,3,0,0,2,5,0,0,
569,0,0,10,112,0,6,883,0,0,5,5,0,1,0,1,68,0,0,1,3,0,0,1,3,0,0,2,3,0,0,2,5,0,0,
604,0,0,11,310,0,6,970,0,0,14,14,0,1,0,1,5,0,0,1,5,0,0,1,3,0,0,1,3,0,0,1,5,0,0,
2,5,0,0,2,68,0,0,2,68,0,0,2,3,0,0,2,3,0,0,2,68,0,0,2,3,0,0,2,3,0,0,2,5,0,0,
675,0,0,12,116,0,6,1057,0,0,5,5,0,1,0,1,68,0,0,1,3,0,0,1,3,0,0,2,3,0,0,2,5,0,0,
710,0,0,13,215,0,6,1136,0,0,10,10,0,1,0,1,5,0,0,1,5,0,0,1,3,0,0,1,5,0,0,1,3,0,
0,1,3,0,0,1,3,0,0,2,3,0,0,2,3,0,0,2,5,0,0,
765,0,0,14,196,0,6,1224,0,0,9,9,0,1,0,1,5,0,0,1,5,0,0,1,5,0,0,1,5,0,0,1,3,0,0,
1,3,0,0,2,3,0,0,2,3,0,0,2,5,0,0,
816,0,0,15,113,0,6,1301,0,0,4,4,0,1,0,1,3,0,0,2,3,0,0,2,3,0,0,2,5,0,0,
847,0,0,16,146,0,6,1378,0,0,6,6,0,1,0,1,3,0,0,1,3,0,0,1,3,0,0,2,3,0,0,2,3,0,0,
2,5,0,0,
886,0,0,17,147,0,6,1454,0,0,6,6,0,1,0,1,3,0,0,1,3,0,0,1,3,0,0,2,3,0,0,2,3,0,0,
2,5,0,0,
925,0,0,18,147,0,6,1530,0,0,6,6,0,1,0,1,3,0,0,1,3,0,0,1,3,0,0,2,3,0,0,2,3,0,0,
2,5,0,0,
};


/*
 * Short Message Gateway System
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 *
 * Linux Lin
 *
 */

/*
 * $Id: db_access.pc,v 1.1.1.1 2003/10/16 08:04:52 chwzh Exp $
 */

#include <stdio.h>
#include <string.h>
#include <stdlib.h>
#include <unistd.h>
#include <stdarg.h>
#include <time.h>
#include <sys/types.h>
#include <sys/stat.h>
#include <fcntl.h>
#include <pthread.h>

#include  <sqlca.h>
#include  <sqlcpr.h>
#include  "db_access.h"


/* EXEC ORACLE OPTION (char_map=string); */ 


/* EXEC SQL BEGIN DECLARE SECTION; */ 


/* EXEC SQL END DECLARE SECTION; */ 


static char 	db_name[32];
static int	debug_flag = 0;
static char	errorlog[256];
static char*	progname;

static long      SQLCODE;

/*
 * struct to containt sql_context
 */
typedef struct ora_context {
    sql_context*         ctx;
    int                 state;
} ORA_CONTEXT;

static pthread_mutex_t mutex_db = PTHREAD_MUTEX_INITIALIZER;
/*
#define CTXNOS          2
*/
#define CTXNOS         3 

static ORA_CONTEXT      oractx[CTXNOS];
static sql_context      ctxses[CTXNOS];


/************************************************************ 
 * Forward function prototypes 
 ************************************************************/
static int do_log(char* fmt, va_list ap);
static int err_log(char* msg, ...);
static int write_log(char* filename, char* message);
static ORA_CONTEXT* get_context(void);
static int 
logon(sql_context ctx, char* user, char* passwd, char* db_string);
static void logoff(sql_context ctx);

/* Handle errors. Exit on any error. */
static void sql_error(char *ora_error) {
    char	msg[512];
    int		buf_len, msg_len;
    char	log[1024];

    /* EXEC SQL WHENEVER SQLERROR CONTINUE; */ 


    buf_len = sizeof(msg);
    sqlglm(msg, &buf_len, &msg_len);
    /* err_log("%s: %.*s", ora_error, msg_len, msg); */

    sprintf(log,"ORACLE error detected: %.*s", msg_len, msg);
    write_log(errorlog, log);

    /* EXEC SQL ROLLBACK WORK RELEASE; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 0;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )5;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlcxt((void **)0, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
}


    /* exit(2); */ /* 2--- oracle error */
}

int create_context(char* user, char* passwd, char* db_string) {
    char        username[32];
    char        password[32];
    int 	i;

    struct sqlca sqlca;
    int		rt = 0;

    strcpy(username, user);
    strcpy(password, passwd);

    /* EXEC SQL ENABLE THREADS; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 0;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )20;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlcxt((void **)0, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
}



    /* EXEC SQL WHENEVER SQLERROR DO sql_error("Oracle Error"); */

    for (i = 0; i < CTXNOS; i++) {
        /* EXEC SQL CONTEXT ALLOCATE :ctxses[i]; */ 

{
        struct sqlexd sqlstm;
        sqlstm.sqlvsn = 10;
        sqlstm.arrsiz = 1;
        sqlstm.sqladtp = &sqladt;
        sqlstm.sqltdsp = &sqltds;
        sqlstm.stmt = "";
        sqlstm.iters = (unsigned int  )1;
        sqlstm.offset = (unsigned int  )35;
        sqlstm.cud = sqlcud0;
        sqlstm.sqlest = (unsigned char  *)&sqlca;
        sqlstm.sqlety = (unsigned short)256;
        sqlstm.occurs = (unsigned int  )0;
        sqlstm.sqhstv[0] = (         void  *)&ctxses[i];
        sqlstm.sqhstl[0] = (unsigned int  )sizeof(void *);
        sqlstm.sqhsts[0] = (         int  )0;
        sqlstm.sqindv[0] = (         void  *)0;
        sqlstm.sqinds[0] = (         int  )0;
        sqlstm.sqharm[0] = (unsigned int  )0;
        sqlstm.sqadto[0] = (unsigned short )0;
        sqlstm.sqtdso[0] = (unsigned short )0;
        sqlstm.sqphsv = sqlstm.sqhstv;
        sqlstm.sqphsl = sqlstm.sqhstl;
        sqlstm.sqphss = sqlstm.sqhsts;
        sqlstm.sqpind = sqlstm.sqindv;
        sqlstm.sqpins = sqlstm.sqinds;
        sqlstm.sqparm = sqlstm.sqharm;
        sqlstm.sqparc = sqlstm.sqharc;
        sqlstm.sqpadto = sqlstm.sqadto;
        sqlstm.sqptdso = sqlstm.sqtdso;
        sqlcxt((void **)0, &sqlctx, &sqlstm, &sqlfpn);
        SQLCODE = sqlca.sqlcode;
}



	if (sqlca.sqlcode != 0) {
            sql_error("Oracle Error:");
        }

        if (sqlca.sqlcode > 0) {
            return ORA_ECOM;
        } else if (sqlca.sqlcode < 0) {
            return ORA_EFATAL;
        }

        if ((rt = logon(ctxses[i], user, passwd, db_string)) != 0) {
	    return rt;
	}

        oractx[i].ctx = ctxses[i];
        oractx[i].state = 0;
    }

    return 0;
}

static ORA_CONTEXT* get_context() {
    int i;
    pthread_mutex_lock(&mutex_db);
    for ( ; ; ) {
        for (i = 0; i < CTXNOS; i++) {
            if (oractx[i].state == 0) {
                oractx[i].state = 1;
                pthread_mutex_unlock(&mutex_db);
                return &oractx[i];
            }
        }
    }

    pthread_mutex_unlock(&mutex_db);
    return (ORA_CONTEXT*)NULL;
}

static int 
logon(sql_context ctx, char* user, char* passwd, char* db_string) {

    char        username[32];
    char        password[32];

    struct sqlca sqlca;

    strcpy(username, user);
    strcpy(password, passwd);

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("Oracle Error"); */
    /* EXEC SQL CONTEXT USE :ctx; */ 

    /* EXEC SQL CONNECT :username IDENTIFIED BY :password
            USING :db_string; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 4;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.iters = (unsigned int  )10;
    sqlstm.offset = (unsigned int  )54;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)username;
    sqlstm.sqhstl[0] = (unsigned int  )32;
    sqlstm.sqhsts[0] = (         int  )32;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)password;
    sqlstm.sqhstl[1] = (unsigned int  )32;
    sqlstm.sqhsts[1] = (         int  )32;
    sqlstm.sqindv[1] = (         void  *)0;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)db_string;
    sqlstm.sqhstl[2] = (unsigned int  )0;
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)0;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
}



    if (sqlca.sqlcode != 0) {
	sql_error("Oracle Error:");
    }

    if (sqlca.sqlcode > 0) {
        return ORA_ECOM;
    } else if (sqlca.sqlcode < 0) {
	return ORA_EFATAL;
    }

    return 0;
}

void destroy_context() {

    int i;
    for (i = 0; i < CTXNOS; i++) {
        /* EXEC SQL WHENEVER SQLERROR DO sql_error("Oracle Error"); */ 

        /* EXEC SQL CONTEXT FREE :ctxses[i]; */ 

{
        struct sqlexd sqlstm;
        sqlstm.sqlvsn = 10;
        sqlstm.arrsiz = 4;
        sqlstm.sqladtp = &sqladt;
        sqlstm.sqltdsp = &sqltds;
        sqlstm.stmt = "";
        sqlstm.iters = (unsigned int  )1;
        sqlstm.offset = (unsigned int  )85;
        sqlstm.cud = sqlcud0;
        sqlstm.sqlest = (unsigned char  *)&sqlca;
        sqlstm.sqlety = (unsigned short)256;
        sqlstm.occurs = (unsigned int  )0;
        sqlstm.sqhstv[0] = (         void  *)&ctxses[i];
        sqlstm.sqhstl[0] = (unsigned int  )sizeof(void *);
        sqlstm.sqhsts[0] = (         int  )0;
        sqlstm.sqindv[0] = (         void  *)0;
        sqlstm.sqinds[0] = (         int  )0;
        sqlstm.sqharm[0] = (unsigned int  )0;
        sqlstm.sqadto[0] = (unsigned short )0;
        sqlstm.sqtdso[0] = (unsigned short )0;
        sqlstm.sqphsv = sqlstm.sqhstv;
        sqlstm.sqphsl = sqlstm.sqhstl;
        sqlstm.sqphss = sqlstm.sqhsts;
        sqlstm.sqpind = sqlstm.sqindv;
        sqlstm.sqpins = sqlstm.sqinds;
        sqlstm.sqparm = sqlstm.sqharm;
        sqlstm.sqparc = sqlstm.sqharc;
        sqlstm.sqpadto = sqlstm.sqadto;
        sqlstm.sqptdso = sqlstm.sqtdso;
        sqlcxt((void **)0, &sqlctx, &sqlstm, &sqlfpn);
        SQLCODE = sqlca.sqlcode;
        if (sqlca.sqlcode < 0) sql_error("Oracle Error");
}


    }
}

static void logoff(sql_context ctx) {

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("Oracle Error"); */ 

    /* EXEC SQL CONTEXT USE :ctx; */ 

    /* EXEC SQL COMMIT WORK RELEASE; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 4;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )104;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("Oracle Error");
}



}

/* Connect to Oracle db, keep connection if success*/
int  ora_connect(char* user,char* passwd, char* db_string) {
    char	username[32];
    char	password[32];

    strncpy(db_name,db_string,sizeof(db_name));
    strcpy(username, user);
    strcpy(password, passwd);

    /******* Can not be precompiled when using context ********
    EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!");
    EXEC SQL CONNECT :username IDENTIFIED BY :password  
  	AT :db_name USING :db_string;
    ***********************************************************
    */

    return 0;
}

/* disconnect_ora() function*/
void ora_disconnect()
{
    /******* Can not be precompiled when using context ********
    EXEC SQL AT :db_name  ROLLBACK WORK RELEASE;
    ***********************************************************
    */

    return;
}

SP_RESULT* save_sp_init_msg(SP_INIT_MSG* msg, UInt* seqno, UInt* gwseqno) {
    /* result code and text struct */
    SP_RESULT* 	sp_result;
    
    /* stored procedure input parameters */
    int		msgtype;
/*cwz
    long	vspseqno;
*/
    UInt	vspseqno;
    char*	vspid;
    char*	srcno;
    char*	destno;
    char*	service_id;
    int		fee_user_type;
    char*	fee_type;
    char*	fee_code;
    char*	fee_user_id;
    int		data_type;
    int		data_encode;
    int		reg_delivery;
    char*	msg_content;
    int		body_length;
    char*	msg_body;

 
    /* stored procedure ouput parameters */
    int	        rt_code=0;
    UInt        rt_gwseqno=0;
    UInt	rt_seqno=0;
    char	rt_text[128]={0};	

    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    struct sqlca sqlca;

    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
	fprintf(stderr, "save_init_msg: no memory!!\n");
	exit(1);
    }

    /* get stored procedure parameters */
    msgtype = msg->msgtype;
    vspseqno = msg->vspseqno;
    vspid = msg->vspid;
    srcno = msg->srcno;
    destno = msg->destno;
    service_id = msg->service_id;
    fee_user_type = msg->fee_user_type;
    fee_type = msg->fee_type;
    fee_code = msg->fee_code;
    fee_user_id = msg->fee_user_id;
    data_type = msg->data_type;
    data_encode = msg->data_encode;
    reg_delivery = msg->reg_delivery;
    msg_content = msg->msg_content;
    body_length = msg->body_length;
    msg_body = msg->msg_body;
    
    octx = get_context();
    ctx = octx->ctx;

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */

    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
	BEGIN save_vsp_original_msg(
		:msgtype,
		:vspseqno,
		:vspid,
		:srcno,
		:destno,
		:service_id,
		:fee_user_type,
		:fee_type,
		:fee_code,
		:fee_user_id,
		:data_type,
		:data_encode,
		:reg_delivery,
		:msg_content,
		:body_length,
		:msg_body,
		:rt_seqno:out_ind,
		:rt_gwseqno:out_ind,
		:rt_code:out_ind,
		:rt_text:out_ind
	    );
	END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin save_vsp_original_msg ( :msgtype , :vspseqno , :vs\
pid , :srcno , :destno , :service_id , :fee_user_type , :fee_type , :fee_code\
 , :fee_user_id , :data_type , :data_encode , :reg_delivery , :msg_content , \
:body_length , :msg_body , :rt_seqno:out_ind , :rt_gwseqno:out_ind , :rt_code\
:out_ind , :rt_text:out_ind ) ; END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )119;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)&msgtype;
    sqlstm.sqhstl[0] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)&vspseqno;
    sqlstm.sqhstl[1] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)0;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)vspid;
    sqlstm.sqhstl[2] = (unsigned int  )0;
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)0;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)srcno;
    sqlstm.sqhstl[3] = (unsigned int  )0;
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)0;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqhstv[4] = (         void  *)destno;
    sqlstm.sqhstl[4] = (unsigned int  )0;
    sqlstm.sqhsts[4] = (         int  )0;
    sqlstm.sqindv[4] = (         void  *)0;
    sqlstm.sqinds[4] = (         int  )0;
    sqlstm.sqharm[4] = (unsigned int  )0;
    sqlstm.sqadto[4] = (unsigned short )0;
    sqlstm.sqtdso[4] = (unsigned short )0;
    sqlstm.sqhstv[5] = (         void  *)service_id;
    sqlstm.sqhstl[5] = (unsigned int  )0;
    sqlstm.sqhsts[5] = (         int  )0;
    sqlstm.sqindv[5] = (         void  *)0;
    sqlstm.sqinds[5] = (         int  )0;
    sqlstm.sqharm[5] = (unsigned int  )0;
    sqlstm.sqadto[5] = (unsigned short )0;
    sqlstm.sqtdso[5] = (unsigned short )0;
    sqlstm.sqhstv[6] = (         void  *)&fee_user_type;
    sqlstm.sqhstl[6] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[6] = (         int  )0;
    sqlstm.sqindv[6] = (         void  *)0;
    sqlstm.sqinds[6] = (         int  )0;
    sqlstm.sqharm[6] = (unsigned int  )0;
    sqlstm.sqadto[6] = (unsigned short )0;
    sqlstm.sqtdso[6] = (unsigned short )0;
    sqlstm.sqhstv[7] = (         void  *)fee_type;
    sqlstm.sqhstl[7] = (unsigned int  )0;
    sqlstm.sqhsts[7] = (         int  )0;
    sqlstm.sqindv[7] = (         void  *)0;
    sqlstm.sqinds[7] = (         int  )0;
    sqlstm.sqharm[7] = (unsigned int  )0;
    sqlstm.sqadto[7] = (unsigned short )0;
    sqlstm.sqtdso[7] = (unsigned short )0;
    sqlstm.sqhstv[8] = (         void  *)fee_code;
    sqlstm.sqhstl[8] = (unsigned int  )0;
    sqlstm.sqhsts[8] = (         int  )0;
    sqlstm.sqindv[8] = (         void  *)0;
    sqlstm.sqinds[8] = (         int  )0;
    sqlstm.sqharm[8] = (unsigned int  )0;
    sqlstm.sqadto[8] = (unsigned short )0;
    sqlstm.sqtdso[8] = (unsigned short )0;
    sqlstm.sqhstv[9] = (         void  *)fee_user_id;
    sqlstm.sqhstl[9] = (unsigned int  )0;
    sqlstm.sqhsts[9] = (         int  )0;
    sqlstm.sqindv[9] = (         void  *)0;
    sqlstm.sqinds[9] = (         int  )0;
    sqlstm.sqharm[9] = (unsigned int  )0;
    sqlstm.sqadto[9] = (unsigned short )0;
    sqlstm.sqtdso[9] = (unsigned short )0;
    sqlstm.sqhstv[10] = (         void  *)&data_type;
    sqlstm.sqhstl[10] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[10] = (         int  )0;
    sqlstm.sqindv[10] = (         void  *)0;
    sqlstm.sqinds[10] = (         int  )0;
    sqlstm.sqharm[10] = (unsigned int  )0;
    sqlstm.sqadto[10] = (unsigned short )0;
    sqlstm.sqtdso[10] = (unsigned short )0;
    sqlstm.sqhstv[11] = (         void  *)&data_encode;
    sqlstm.sqhstl[11] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[11] = (         int  )0;
    sqlstm.sqindv[11] = (         void  *)0;
    sqlstm.sqinds[11] = (         int  )0;
    sqlstm.sqharm[11] = (unsigned int  )0;
    sqlstm.sqadto[11] = (unsigned short )0;
    sqlstm.sqtdso[11] = (unsigned short )0;
    sqlstm.sqhstv[12] = (         void  *)&reg_delivery;
    sqlstm.sqhstl[12] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[12] = (         int  )0;
    sqlstm.sqindv[12] = (         void  *)0;
    sqlstm.sqinds[12] = (         int  )0;
    sqlstm.sqharm[12] = (unsigned int  )0;
    sqlstm.sqadto[12] = (unsigned short )0;
    sqlstm.sqtdso[12] = (unsigned short )0;
    sqlstm.sqhstv[13] = (         void  *)msg_content;
    sqlstm.sqhstl[13] = (unsigned int  )0;
    sqlstm.sqhsts[13] = (         int  )0;
    sqlstm.sqindv[13] = (         void  *)0;
    sqlstm.sqinds[13] = (         int  )0;
    sqlstm.sqharm[13] = (unsigned int  )0;
    sqlstm.sqadto[13] = (unsigned short )0;
    sqlstm.sqtdso[13] = (unsigned short )0;
    sqlstm.sqhstv[14] = (         void  *)&body_length;
    sqlstm.sqhstl[14] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[14] = (         int  )0;
    sqlstm.sqindv[14] = (         void  *)0;
    sqlstm.sqinds[14] = (         int  )0;
    sqlstm.sqharm[14] = (unsigned int  )0;
    sqlstm.sqadto[14] = (unsigned short )0;
    sqlstm.sqtdso[14] = (unsigned short )0;
    sqlstm.sqhstv[15] = (         void  *)msg_body;
    sqlstm.sqhstl[15] = (unsigned int  )0;
    sqlstm.sqhsts[15] = (         int  )0;
    sqlstm.sqindv[15] = (         void  *)0;
    sqlstm.sqinds[15] = (         int  )0;
    sqlstm.sqharm[15] = (unsigned int  )0;
    sqlstm.sqadto[15] = (unsigned short )0;
    sqlstm.sqtdso[15] = (unsigned short )0;
    sqlstm.sqhstv[16] = (         void  *)&rt_seqno;
    sqlstm.sqhstl[16] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[16] = (         int  )0;
    sqlstm.sqindv[16] = (         void  *)&out_ind;
    sqlstm.sqinds[16] = (         int  )0;
    sqlstm.sqharm[16] = (unsigned int  )0;
    sqlstm.sqadto[16] = (unsigned short )0;
    sqlstm.sqtdso[16] = (unsigned short )0;
    sqlstm.sqhstv[17] = (         void  *)&rt_gwseqno;
    sqlstm.sqhstl[17] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[17] = (         int  )0;
    sqlstm.sqindv[17] = (         void  *)&out_ind;
    sqlstm.sqinds[17] = (         int  )0;
    sqlstm.sqharm[17] = (unsigned int  )0;
    sqlstm.sqadto[17] = (unsigned short )0;
    sqlstm.sqtdso[17] = (unsigned short )0;
    sqlstm.sqhstv[18] = (         void  *)&rt_code;
    sqlstm.sqhstl[18] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[18] = (         int  )0;
    sqlstm.sqindv[18] = (         void  *)&out_ind;
    sqlstm.sqinds[18] = (         int  )0;
    sqlstm.sqharm[18] = (unsigned int  )0;
    sqlstm.sqadto[18] = (unsigned short )0;
    sqlstm.sqtdso[18] = (unsigned short )0;
    sqlstm.sqhstv[19] = (         void  *)rt_text;
    sqlstm.sqhstl[19] = (unsigned int  )128;
    sqlstm.sqhsts[19] = (         int  )0;
    sqlstm.sqindv[19] = (         void  *)&out_ind;
    sqlstm.sqinds[19] = (         int  )0;
    sqlstm.sqharm[19] = (unsigned int  )0;
    sqlstm.sqadto[19] = (unsigned short )0;
    sqlstm.sqtdso[19] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("Oracle Error");
}



    /* release context */
    octx->state = 0;

    if (sqlca.sqlcode != 0) {
        sql_error("Oracle Error");
    }

    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        sp_result->code = ORA_ECOM;
        return(sp_result);
    } else if (sqlca.sqlcode < 0) {
        sp_result->code = ORA_EFATAL;
        return(sp_result);
    }

    /* return two sequences to caller */
    *seqno = rt_seqno;
    *gwseqno = rt_gwseqno;

    sp_result->code = rt_code;

    return(sp_result);
}

SP_RESULT* msg_submit(SP_SUBMIT_MSG* msg) {
    SP_RESULT* sp_result = NULL;

    /* stored procedure input parameters */
    UInt	seqno;
/*cwz
    int		gwseqno;
*/
    UInt	gwseqno;
    int		block_total;
    int		blockno;
    int		queue;
    int		routeid;
    int		msgtype;
/*cwz
    int		vspseqno;
*/
    UInt	vspseqno;
    char*	vspid;
    char*	srcno;
    char*	destno;
    char*	service_id;
    char*	fee_type;
    int		reg_delivery;
    int		content_length;
    char*	content;
    int		ifencoded;
    int		status;

 
    /* stored procedure ouput parameters */
    int		rt_code=0;
    char	rt_text[128]={0};
    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    struct sqlca sqlca;

    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
	fprintf(stderr, "msg_submit: no memory!!\n");
	exit(1);
    }

    /* get stored procedure parameters */
    seqno = msg->seqno;
    gwseqno = msg->gwseqno;
    block_total = msg->block_total;
    blockno = msg->blockno;
    queue = msg->queue;
    routeid = msg->routeid;

    msgtype = msg->msgtype;
    vspseqno = msg->vspseqno;
    vspid = msg->vspid;
    srcno = msg->srcno;
    destno = msg->destno;
    service_id = msg->service_id;
    fee_type = msg->fee_type;
    reg_delivery = msg->reg_delivery;
    content_length = msg->content_length;
    content = msg->content;
    ifencoded = msg->ifencoded;
    status = msg->status;

    octx = get_context();
    ctx = octx->ctx;

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */

    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
	BEGIN write_send_sequence (
		:seqno,
		:gwseqno,
		:block_total,
		:blockno,
		:queue,
		:routeid,
		:msgtype,
		:vspseqno,
		:vspid,
		:srcno,
		:destno,
		:service_id,
		:fee_type,
		:reg_delivery,
		:content_length,
		:content,
		:ifencoded,
		:status,
		:rt_code:out_ind,
		:rt_text:out_ind
	   );
	END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin write_send_sequence ( :seqno , :gwseqno , :block_t\
otal , :blockno , :queue , :routeid , :msgtype , :vspseqno , :vspid , :srcno \
, :destno , :service_id , :fee_type , :reg_delivery , :content_length , :cont\
ent , :ifencoded , :status , :rt_code:out_ind , :rt_text:out_ind ) ; END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )214;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)&seqno;
    sqlstm.sqhstl[0] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)&gwseqno;
    sqlstm.sqhstl[1] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)0;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)&block_total;
    sqlstm.sqhstl[2] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)0;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)&blockno;
    sqlstm.sqhstl[3] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)0;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqhstv[4] = (         void  *)&queue;
    sqlstm.sqhstl[4] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[4] = (         int  )0;
    sqlstm.sqindv[4] = (         void  *)0;
    sqlstm.sqinds[4] = (         int  )0;
    sqlstm.sqharm[4] = (unsigned int  )0;
    sqlstm.sqadto[4] = (unsigned short )0;
    sqlstm.sqtdso[4] = (unsigned short )0;
    sqlstm.sqhstv[5] = (         void  *)&routeid;
    sqlstm.sqhstl[5] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[5] = (         int  )0;
    sqlstm.sqindv[5] = (         void  *)0;
    sqlstm.sqinds[5] = (         int  )0;
    sqlstm.sqharm[5] = (unsigned int  )0;
    sqlstm.sqadto[5] = (unsigned short )0;
    sqlstm.sqtdso[5] = (unsigned short )0;
    sqlstm.sqhstv[6] = (         void  *)&msgtype;
    sqlstm.sqhstl[6] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[6] = (         int  )0;
    sqlstm.sqindv[6] = (         void  *)0;
    sqlstm.sqinds[6] = (         int  )0;
    sqlstm.sqharm[6] = (unsigned int  )0;
    sqlstm.sqadto[6] = (unsigned short )0;
    sqlstm.sqtdso[6] = (unsigned short )0;
    sqlstm.sqhstv[7] = (         void  *)&vspseqno;
    sqlstm.sqhstl[7] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[7] = (         int  )0;
    sqlstm.sqindv[7] = (         void  *)0;
    sqlstm.sqinds[7] = (         int  )0;
    sqlstm.sqharm[7] = (unsigned int  )0;
    sqlstm.sqadto[7] = (unsigned short )0;
    sqlstm.sqtdso[7] = (unsigned short )0;
    sqlstm.sqhstv[8] = (         void  *)vspid;
    sqlstm.sqhstl[8] = (unsigned int  )0;
    sqlstm.sqhsts[8] = (         int  )0;
    sqlstm.sqindv[8] = (         void  *)0;
    sqlstm.sqinds[8] = (         int  )0;
    sqlstm.sqharm[8] = (unsigned int  )0;
    sqlstm.sqadto[8] = (unsigned short )0;
    sqlstm.sqtdso[8] = (unsigned short )0;
    sqlstm.sqhstv[9] = (         void  *)srcno;
    sqlstm.sqhstl[9] = (unsigned int  )0;
    sqlstm.sqhsts[9] = (         int  )0;
    sqlstm.sqindv[9] = (         void  *)0;
    sqlstm.sqinds[9] = (         int  )0;
    sqlstm.sqharm[9] = (unsigned int  )0;
    sqlstm.sqadto[9] = (unsigned short )0;
    sqlstm.sqtdso[9] = (unsigned short )0;
    sqlstm.sqhstv[10] = (         void  *)destno;
    sqlstm.sqhstl[10] = (unsigned int  )0;
    sqlstm.sqhsts[10] = (         int  )0;
    sqlstm.sqindv[10] = (         void  *)0;
    sqlstm.sqinds[10] = (         int  )0;
    sqlstm.sqharm[10] = (unsigned int  )0;
    sqlstm.sqadto[10] = (unsigned short )0;
    sqlstm.sqtdso[10] = (unsigned short )0;
    sqlstm.sqhstv[11] = (         void  *)service_id;
    sqlstm.sqhstl[11] = (unsigned int  )0;
    sqlstm.sqhsts[11] = (         int  )0;
    sqlstm.sqindv[11] = (         void  *)0;
    sqlstm.sqinds[11] = (         int  )0;
    sqlstm.sqharm[11] = (unsigned int  )0;
    sqlstm.sqadto[11] = (unsigned short )0;
    sqlstm.sqtdso[11] = (unsigned short )0;
    sqlstm.sqhstv[12] = (         void  *)fee_type;
    sqlstm.sqhstl[12] = (unsigned int  )0;
    sqlstm.sqhsts[12] = (         int  )0;
    sqlstm.sqindv[12] = (         void  *)0;
    sqlstm.sqinds[12] = (         int  )0;
    sqlstm.sqharm[12] = (unsigned int  )0;
    sqlstm.sqadto[12] = (unsigned short )0;
    sqlstm.sqtdso[12] = (unsigned short )0;
    sqlstm.sqhstv[13] = (         void  *)&reg_delivery;
    sqlstm.sqhstl[13] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[13] = (         int  )0;
    sqlstm.sqindv[13] = (         void  *)0;
    sqlstm.sqinds[13] = (         int  )0;
    sqlstm.sqharm[13] = (unsigned int  )0;
    sqlstm.sqadto[13] = (unsigned short )0;
    sqlstm.sqtdso[13] = (unsigned short )0;
    sqlstm.sqhstv[14] = (         void  *)&content_length;
    sqlstm.sqhstl[14] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[14] = (         int  )0;
    sqlstm.sqindv[14] = (         void  *)0;
    sqlstm.sqinds[14] = (         int  )0;
    sqlstm.sqharm[14] = (unsigned int  )0;
    sqlstm.sqadto[14] = (unsigned short )0;
    sqlstm.sqtdso[14] = (unsigned short )0;
    sqlstm.sqhstv[15] = (         void  *)content;
    sqlstm.sqhstl[15] = (unsigned int  )0;
    sqlstm.sqhsts[15] = (         int  )0;
    sqlstm.sqindv[15] = (         void  *)0;
    sqlstm.sqinds[15] = (         int  )0;
    sqlstm.sqharm[15] = (unsigned int  )0;
    sqlstm.sqadto[15] = (unsigned short )0;
    sqlstm.sqtdso[15] = (unsigned short )0;
    sqlstm.sqhstv[16] = (         void  *)&ifencoded;
    sqlstm.sqhstl[16] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[16] = (         int  )0;
    sqlstm.sqindv[16] = (         void  *)0;
    sqlstm.sqinds[16] = (         int  )0;
    sqlstm.sqharm[16] = (unsigned int  )0;
    sqlstm.sqadto[16] = (unsigned short )0;
    sqlstm.sqtdso[16] = (unsigned short )0;
    sqlstm.sqhstv[17] = (         void  *)&status;
    sqlstm.sqhstl[17] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[17] = (         int  )0;
    sqlstm.sqindv[17] = (         void  *)0;
    sqlstm.sqinds[17] = (         int  )0;
    sqlstm.sqharm[17] = (unsigned int  )0;
    sqlstm.sqadto[17] = (unsigned short )0;
    sqlstm.sqtdso[17] = (unsigned short )0;
    sqlstm.sqhstv[18] = (         void  *)&rt_code;
    sqlstm.sqhstl[18] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[18] = (         int  )0;
    sqlstm.sqindv[18] = (         void  *)&out_ind;
    sqlstm.sqinds[18] = (         int  )0;
    sqlstm.sqharm[18] = (unsigned int  )0;
    sqlstm.sqadto[18] = (unsigned short )0;
    sqlstm.sqtdso[18] = (unsigned short )0;
    sqlstm.sqhstv[19] = (         void  *)rt_text;
    sqlstm.sqhstl[19] = (unsigned int  )128;
    sqlstm.sqhsts[19] = (         int  )0;
    sqlstm.sqindv[19] = (         void  *)&out_ind;
    sqlstm.sqinds[19] = (         int  )0;
    sqlstm.sqharm[19] = (unsigned int  )0;
    sqlstm.sqadto[19] = (unsigned short )0;
    sqlstm.sqtdso[19] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("Oracle Error");
}



    /* Release context */
    octx->state = 0;

    if (sqlca.sqlcode != 0) {
        sql_error("Oracle Error:");
    }

    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        rt_code =  ORA_ECOM;
    } else if (sqlca.sqlcode < 0) {
        rt_code = ORA_EFATAL;
    }

    sp_result->code = rt_code;

    return(sp_result);
}

SP_RESULT* move_submit_to_session(SP_SUBMIT_TO_SESSION* cond, int* reccount) {
    SP_RESULT* sp_result = NULL;

    /* stored procedure input parameters */
    char*	move_condition;

    /* stored procedure ouput parameters */
    int		rt_code=0, rt_reccount=0;
    char        rt_text[128]={0};

    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    /* Local sqlca struct */
    struct sqlca sqlca;

    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
        fprintf(stderr, "move_submit_to_session: no memory!!\n");
        exit(1);
    }

    /* get stored procedure parameters */ 

    move_condition = cond->movecondition;

    octx = get_context();
    ctx = octx->ctx;

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */

    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
        BEGIN move_to_vsp_session(
                :move_condition,
                :rt_reccount:out_ind,
		:rt_code:out_ind,
		:rt_text:out_ind
          );
        END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin move_to_vsp_session ( :move_condition , :rt_reccou\
nt:out_ind , :rt_code:out_ind , :rt_text:out_ind ) ; END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )309;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)move_condition;
    sqlstm.sqhstl[0] = (unsigned int  )0;
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)&rt_reccount;
    sqlstm.sqhstl[1] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)&out_ind;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)&rt_code;
    sqlstm.sqhstl[2] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)&out_ind;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)rt_text;
    sqlstm.sqhstl[3] = (unsigned int  )128;
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)&out_ind;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("Oracle Error");
}



    /* Release context */
    octx->state = 0;

    if (sqlca.sqlcode != 0) {
        sql_error("Oracle Error:");
    }

    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        sp_result->code = ORA_ECOM;
        return(sp_result);
    } else if (sqlca.sqlcode < 0) {
        sp_result->code = ORA_EFATAL;
        return(sp_result);
    }

    /* return process record count to caller */
    *reccount = rt_reccount;

    sp_result->code = rt_code;

    return(sp_result);
}

SP_RESULT* read_submit_msg(SP_READ_SUBMIT_MSG* cond,
                           SP_READ_SUBMIT_OUT* outmsg) { 

    SP_RESULT* sp_result = NULL;

    /* stored procedure input parameters */
    char*	in_timeout_status;
    int		in_time_interval;
    char*	in_retry_status;
    int		in_retry_times;
    char*       in_fail_status;

    /* stored procedure ouput parameters */
    long        rt_msg_o_sn=0;
    int         rt_queue_id=0, rt_route_id=0;
    int         rt_status=0, rt_return_code=0;
    int         rt_retry_times=0, rt_time_interval=0, rt_rtn_type=0;
    char        rt_vsp_id[128]={0}, rt_src_no[128]={0};
    char        rt_dst_no[128]={0}, rt_service_id[128]={0};
    char        rt_fee_type[128]={0};
    int         rt_code=0;
    char        rt_text[128]={0};

    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    /* Local sqlca struct */
    struct sqlca sqlca;

    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
        fprintf(stderr, "read_submit_msg: no memory!!\n");
        exit(1);
    }

    /* get stored procedure parameters */

    in_timeout_status = cond->timeoutstatus;
    in_time_interval  = cond->timeinterval;
    in_retry_status   = cond->retrystatus;
    in_retry_times    = cond->retrytimes;
    in_fail_status    = cond->failstatus;

    octx = get_context();
    ctx = octx->ctx;

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */

    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
        BEGIN get_one_vsp_submit(
                :in_timeout_status,
		:in_time_interval,
		:in_retry_status,
		:in_retry_times,
		:in_fail_status,
		:rt_msg_o_sn:out_ind,
		:rt_queue_id:out_ind,
		:rt_route_id:out_ind,
		:rt_vsp_id:out_ind,
		:rt_src_no:out_ind,
		:rt_dst_no:out_ind,
		:rt_service_id:out_ind,
		:rt_status:out_ind,
		:rt_return_code:out_ind,
		:rt_retry_times:out_ind,
		:rt_fee_type:out_ind,
		:rt_time_interval:out_ind,
		:rt_rtn_type:out_ind,
		:rt_code:out_ind,
		:rt_text:out_ind
          );
        END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin get_one_vsp_submit ( :in_timeout_status , :in_time\
_interval , :in_retry_status , :in_retry_times , :in_fail_status , :rt_msg_o_\
sn:out_ind , :rt_queue_id:out_ind , :rt_route_id:out_ind , :rt_vsp_id:out_ind\
 , :rt_src_no:out_ind , :rt_dst_no:out_ind , :rt_service_id:out_ind , :rt_sta\
tus:out_ind , :rt_return_code:out_ind , :rt_retry_times:out_ind , :rt_fee_typ\
e:out_ind , :rt_time_interval:out_ind , :rt_rtn_type:out_ind , :rt_code:out_i\
nd , :rt_text:out_ind ) ; END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )340;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)in_timeout_status;
    sqlstm.sqhstl[0] = (unsigned int  )0;
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)&in_time_interval;
    sqlstm.sqhstl[1] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)0;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)in_retry_status;
    sqlstm.sqhstl[2] = (unsigned int  )0;
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)0;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)&in_retry_times;
    sqlstm.sqhstl[3] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)0;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqhstv[4] = (         void  *)in_fail_status;
    sqlstm.sqhstl[4] = (unsigned int  )0;
    sqlstm.sqhsts[4] = (         int  )0;
    sqlstm.sqindv[4] = (         void  *)0;
    sqlstm.sqinds[4] = (         int  )0;
    sqlstm.sqharm[4] = (unsigned int  )0;
    sqlstm.sqadto[4] = (unsigned short )0;
    sqlstm.sqtdso[4] = (unsigned short )0;
    sqlstm.sqhstv[5] = (         void  *)&rt_msg_o_sn;
    sqlstm.sqhstl[5] = (unsigned int  )sizeof(long);
    sqlstm.sqhsts[5] = (         int  )0;
    sqlstm.sqindv[5] = (         void  *)&out_ind;
    sqlstm.sqinds[5] = (         int  )0;
    sqlstm.sqharm[5] = (unsigned int  )0;
    sqlstm.sqadto[5] = (unsigned short )0;
    sqlstm.sqtdso[5] = (unsigned short )0;
    sqlstm.sqhstv[6] = (         void  *)&rt_queue_id;
    sqlstm.sqhstl[6] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[6] = (         int  )0;
    sqlstm.sqindv[6] = (         void  *)&out_ind;
    sqlstm.sqinds[6] = (         int  )0;
    sqlstm.sqharm[6] = (unsigned int  )0;
    sqlstm.sqadto[6] = (unsigned short )0;
    sqlstm.sqtdso[6] = (unsigned short )0;
    sqlstm.sqhstv[7] = (         void  *)&rt_route_id;
    sqlstm.sqhstl[7] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[7] = (         int  )0;
    sqlstm.sqindv[7] = (         void  *)&out_ind;
    sqlstm.sqinds[7] = (         int  )0;
    sqlstm.sqharm[7] = (unsigned int  )0;
    sqlstm.sqadto[7] = (unsigned short )0;
    sqlstm.sqtdso[7] = (unsigned short )0;
    sqlstm.sqhstv[8] = (         void  *)rt_vsp_id;
    sqlstm.sqhstl[8] = (unsigned int  )128;
    sqlstm.sqhsts[8] = (         int  )0;
    sqlstm.sqindv[8] = (         void  *)&out_ind;
    sqlstm.sqinds[8] = (         int  )0;
    sqlstm.sqharm[8] = (unsigned int  )0;
    sqlstm.sqadto[8] = (unsigned short )0;
    sqlstm.sqtdso[8] = (unsigned short )0;
    sqlstm.sqhstv[9] = (         void  *)rt_src_no;
    sqlstm.sqhstl[9] = (unsigned int  )128;
    sqlstm.sqhsts[9] = (         int  )0;
    sqlstm.sqindv[9] = (         void  *)&out_ind;
    sqlstm.sqinds[9] = (         int  )0;
    sqlstm.sqharm[9] = (unsigned int  )0;
    sqlstm.sqadto[9] = (unsigned short )0;
    sqlstm.sqtdso[9] = (unsigned short )0;
    sqlstm.sqhstv[10] = (         void  *)rt_dst_no;
    sqlstm.sqhstl[10] = (unsigned int  )128;
    sqlstm.sqhsts[10] = (         int  )0;
    sqlstm.sqindv[10] = (         void  *)&out_ind;
    sqlstm.sqinds[10] = (         int  )0;
    sqlstm.sqharm[10] = (unsigned int  )0;
    sqlstm.sqadto[10] = (unsigned short )0;
    sqlstm.sqtdso[10] = (unsigned short )0;
    sqlstm.sqhstv[11] = (         void  *)rt_service_id;
    sqlstm.sqhstl[11] = (unsigned int  )128;
    sqlstm.sqhsts[11] = (         int  )0;
    sqlstm.sqindv[11] = (         void  *)&out_ind;
    sqlstm.sqinds[11] = (         int  )0;
    sqlstm.sqharm[11] = (unsigned int  )0;
    sqlstm.sqadto[11] = (unsigned short )0;
    sqlstm.sqtdso[11] = (unsigned short )0;
    sqlstm.sqhstv[12] = (         void  *)&rt_status;
    sqlstm.sqhstl[12] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[12] = (         int  )0;
    sqlstm.sqindv[12] = (         void  *)&out_ind;
    sqlstm.sqinds[12] = (         int  )0;
    sqlstm.sqharm[12] = (unsigned int  )0;
    sqlstm.sqadto[12] = (unsigned short )0;
    sqlstm.sqtdso[12] = (unsigned short )0;
    sqlstm.sqhstv[13] = (         void  *)&rt_return_code;
    sqlstm.sqhstl[13] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[13] = (         int  )0;
    sqlstm.sqindv[13] = (         void  *)&out_ind;
    sqlstm.sqinds[13] = (         int  )0;
    sqlstm.sqharm[13] = (unsigned int  )0;
    sqlstm.sqadto[13] = (unsigned short )0;
    sqlstm.sqtdso[13] = (unsigned short )0;
    sqlstm.sqhstv[14] = (         void  *)&rt_retry_times;
    sqlstm.sqhstl[14] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[14] = (         int  )0;
    sqlstm.sqindv[14] = (         void  *)&out_ind;
    sqlstm.sqinds[14] = (         int  )0;
    sqlstm.sqharm[14] = (unsigned int  )0;
    sqlstm.sqadto[14] = (unsigned short )0;
    sqlstm.sqtdso[14] = (unsigned short )0;
    sqlstm.sqhstv[15] = (         void  *)rt_fee_type;
    sqlstm.sqhstl[15] = (unsigned int  )128;
    sqlstm.sqhsts[15] = (         int  )0;
    sqlstm.sqindv[15] = (         void  *)&out_ind;
    sqlstm.sqinds[15] = (         int  )0;
    sqlstm.sqharm[15] = (unsigned int  )0;
    sqlstm.sqadto[15] = (unsigned short )0;
    sqlstm.sqtdso[15] = (unsigned short )0;
    sqlstm.sqhstv[16] = (         void  *)&rt_time_interval;
    sqlstm.sqhstl[16] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[16] = (         int  )0;
    sqlstm.sqindv[16] = (         void  *)&out_ind;
    sqlstm.sqinds[16] = (         int  )0;
    sqlstm.sqharm[16] = (unsigned int  )0;
    sqlstm.sqadto[16] = (unsigned short )0;
    sqlstm.sqtdso[16] = (unsigned short )0;
    sqlstm.sqhstv[17] = (         void  *)&rt_rtn_type;
    sqlstm.sqhstl[17] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[17] = (         int  )0;
    sqlstm.sqindv[17] = (         void  *)&out_ind;
    sqlstm.sqinds[17] = (         int  )0;
    sqlstm.sqharm[17] = (unsigned int  )0;
    sqlstm.sqadto[17] = (unsigned short )0;
    sqlstm.sqtdso[17] = (unsigned short )0;
    sqlstm.sqhstv[18] = (         void  *)&rt_code;
    sqlstm.sqhstl[18] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[18] = (         int  )0;
    sqlstm.sqindv[18] = (         void  *)&out_ind;
    sqlstm.sqinds[18] = (         int  )0;
    sqlstm.sqharm[18] = (unsigned int  )0;
    sqlstm.sqadto[18] = (unsigned short )0;
    sqlstm.sqtdso[18] = (unsigned short )0;
    sqlstm.sqhstv[19] = (         void  *)rt_text;
    sqlstm.sqhstl[19] = (unsigned int  )128;
    sqlstm.sqhsts[19] = (         int  )0;
    sqlstm.sqindv[19] = (         void  *)&out_ind;
    sqlstm.sqinds[19] = (         int  )0;
    sqlstm.sqharm[19] = (unsigned int  )0;
    sqlstm.sqadto[19] = (unsigned short )0;
    sqlstm.sqtdso[19] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("Oracle Error");
}



    /* Release context */
    octx->state = 0;

    if (sqlca.sqlcode != 0) {
        sql_error("Oracle Error:");
    }

    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        sp_result->code = ORA_ECOM;
	return(sp_result);
    } else if (sqlca.sqlcode < 0) {
        sp_result->code = ORA_EFATAL;
	return(sp_result);
    }

    outmsg->msg_o_sn = rt_msg_o_sn;
    outmsg->queue_id = rt_queue_id;
    outmsg->route_id = rt_route_id;
    strcpy(outmsg->vsp_id, rt_vsp_id);
    strcpy(outmsg->src_no, rt_src_no);
    strcpy(outmsg->dst_no, rt_dst_no);
    outmsg->status   = rt_status;
    outmsg->return_code = rt_return_code;
    outmsg->retry_times = rt_retry_times;
    strcpy(outmsg->service_id, rt_service_id);
    strcpy(outmsg->fee_type, rt_fee_type);
    outmsg->time_interval = rt_time_interval;
    outmsg->rtn_type = rt_rtn_type;

    sp_result->code = rt_code;

    return(sp_result);
}

SP_RESULT* set_submit_msg(SP_SET_SUBMIT_MSG* msg) {
    SP_RESULT* sp_result = NULL;

    /* stored procedure input parameters */
    long	msg_o_sn;
    int		queue_id;
    int		route_id;
    int         status;
    int		return_code;
    int 	retry_times;

    /* stored procedure ouput parameters */
    int         rt_code=0;
    char        rt_text[128]={0};

    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    /* Local sqlca struct */
    struct sqlca sqlca;

    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
        fprintf(stderr, "set_submit_msg: no memory!!\n");
        exit(1);
    }

    /* get stored procedure parameters */

    msg_o_sn = msg->msg_o_sn;
    queue_id = msg->queue_id;
    route_id = msg->route_id;
    status   = msg->status;
    return_code = msg->return_code;
    retry_times = msg->retry_times;

    octx = get_context();
    ctx = octx->ctx;

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */

    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
        BEGIN set_msg_submit_state(
		:msg_o_sn,
		:queue_id,
		:route_id,
		:status,
		:return_code,
		:retry_times,
		:rt_code:out_ind,
		:rt_text:out_ind
          );
        END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin set_msg_submit_state ( :msg_o_sn , :queue_id , :ro\
ute_id , :status , :return_code , :retry_times , :rt_code:out_ind , :rt_text:\
out_ind ) ; END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )435;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)&msg_o_sn;
    sqlstm.sqhstl[0] = (unsigned int  )sizeof(long);
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)&queue_id;
    sqlstm.sqhstl[1] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)0;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)&route_id;
    sqlstm.sqhstl[2] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)0;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)&status;
    sqlstm.sqhstl[3] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)0;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqhstv[4] = (         void  *)&return_code;
    sqlstm.sqhstl[4] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[4] = (         int  )0;
    sqlstm.sqindv[4] = (         void  *)0;
    sqlstm.sqinds[4] = (         int  )0;
    sqlstm.sqharm[4] = (unsigned int  )0;
    sqlstm.sqadto[4] = (unsigned short )0;
    sqlstm.sqtdso[4] = (unsigned short )0;
    sqlstm.sqhstv[5] = (         void  *)&retry_times;
    sqlstm.sqhstl[5] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[5] = (         int  )0;
    sqlstm.sqindv[5] = (         void  *)0;
    sqlstm.sqinds[5] = (         int  )0;
    sqlstm.sqharm[5] = (unsigned int  )0;
    sqlstm.sqadto[5] = (unsigned short )0;
    sqlstm.sqtdso[5] = (unsigned short )0;
    sqlstm.sqhstv[6] = (         void  *)&rt_code;
    sqlstm.sqhstl[6] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[6] = (         int  )0;
    sqlstm.sqindv[6] = (         void  *)&out_ind;
    sqlstm.sqinds[6] = (         int  )0;
    sqlstm.sqharm[6] = (unsigned int  )0;
    sqlstm.sqadto[6] = (unsigned short )0;
    sqlstm.sqtdso[6] = (unsigned short )0;
    sqlstm.sqhstv[7] = (         void  *)rt_text;
    sqlstm.sqhstl[7] = (unsigned int  )128;
    sqlstm.sqhsts[7] = (         int  )0;
    sqlstm.sqindv[7] = (         void  *)&out_ind;
    sqlstm.sqinds[7] = (         int  )0;
    sqlstm.sqharm[7] = (unsigned int  )0;
    sqlstm.sqadto[7] = (unsigned short )0;
    sqlstm.sqtdso[7] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("Oracle Error");
}



    /* Release context */
    octx->state = 0;

    if (sqlca.sqlcode != 0) {
        sql_error("Oracle Error");
    }

    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        sp_result->code = ORA_ECOM;
        return(sp_result);
    } else if (sqlca.sqlcode < 0) {
        sp_result->code = ORA_EFATAL;
        return(sp_result);
    }

    sp_result->code = rt_code;

    return(sp_result);
}

SP_RESULT* read_deliver_msg(SP_READ_DELIVER_MSG* cond,
			    SP_READ_DELIVER_OUT* outmsg) {

    SP_RESULT* sp_result = NULL;

    /* stored procedure input parameters */
    char*	timeout_status;
    int		time_interval;
    char*	retry_status;
    int		retry_times;
    char*	dst_no;

    /* stored procedure ouput parameters */
    int         rt_code=0;
    char        rt_text[128]={0};

    UInt	rt_log_i_sn=0, rt_vsp_sn=0;
    char	rt_dst_no[VALUELEN+1]={0};
    char	rt_src_no[VALUELEN+1]={0};
    int		rt_regdelivery=0, rt_msglength=0;
    UInt        rt_gw_o_sn=0;
    char        rt_msgcontent[MAXLEN+1]={0};
    int         rt_ifencode=0, rt_retry_times=0, rt_rtn_type=0;

    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    /* Local sqlca struct */
    struct sqlca sqlca;

    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
        fprintf(stderr, "read_deliver_msg: no memory!!\n");
        exit(1);
    }

    /* get stored procedure parameters */
    timeout_status = cond->timeoutstatus;
    time_interval  = cond->timeinterval;
    retry_status   = cond->retrystatus;
    retry_times    = cond->retrytimes;
    dst_no         = cond->dstno;

    octx = get_context();
    ctx = octx->ctx;

     /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */ 
 

    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
        BEGIN get_one_vsp_deliver(
		:timeout_status,
		:retry_status,
		:time_interval,
		:retry_times,
		:dst_no,
		:rt_dst_no:out_ind,
		:rt_log_i_sn:out_ind,
		:rt_src_no:out_ind,
		:rt_regdelivery:out_ind,
		:rt_gw_o_sn:out_ind,
		:rt_msglength:out_ind,
		:rt_msgcontent:out_ind,
		:rt_ifencode:out_ind,
		:rt_retry_times:out_ind,
		:rt_vsp_sn:out_ind,
		:rt_rtn_type:out_ind,
		:rt_code:out_ind,
		:rt_text:out_ind
          );
        END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin get_one_vsp_deliver ( :timeout_status , :retry_sta\
tus , :time_interval , :retry_times , :dst_no , :rt_dst_no:out_ind , :rt_log_\
i_sn:out_ind , :rt_src_no:out_ind , :rt_regdelivery:out_ind , :rt_gw_o_sn:out\
_ind , :rt_msglength:out_ind , :rt_msgcontent:out_ind , :rt_ifencode:out_ind \
, :rt_retry_times:out_ind , :rt_vsp_sn:out_ind , :rt_rtn_type:out_ind , :rt_c\
ode:out_ind , :rt_text:out_ind ) ; END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )482;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)timeout_status;
    sqlstm.sqhstl[0] = (unsigned int  )0;
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)retry_status;
    sqlstm.sqhstl[1] = (unsigned int  )0;
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)0;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)&time_interval;
    sqlstm.sqhstl[2] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)0;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)&retry_times;
    sqlstm.sqhstl[3] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)0;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqhstv[4] = (         void  *)dst_no;
    sqlstm.sqhstl[4] = (unsigned int  )0;
    sqlstm.sqhsts[4] = (         int  )0;
    sqlstm.sqindv[4] = (         void  *)0;
    sqlstm.sqinds[4] = (         int  )0;
    sqlstm.sqharm[4] = (unsigned int  )0;
    sqlstm.sqadto[4] = (unsigned short )0;
    sqlstm.sqtdso[4] = (unsigned short )0;
    sqlstm.sqhstv[5] = (         void  *)rt_dst_no;
    sqlstm.sqhstl[5] = (unsigned int  )257;
    sqlstm.sqhsts[5] = (         int  )0;
    sqlstm.sqindv[5] = (         void  *)&out_ind;
    sqlstm.sqinds[5] = (         int  )0;
    sqlstm.sqharm[5] = (unsigned int  )0;
    sqlstm.sqadto[5] = (unsigned short )0;
    sqlstm.sqtdso[5] = (unsigned short )0;
    sqlstm.sqhstv[6] = (         void  *)&rt_log_i_sn;
    sqlstm.sqhstl[6] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[6] = (         int  )0;
    sqlstm.sqindv[6] = (         void  *)&out_ind;
    sqlstm.sqinds[6] = (         int  )0;
    sqlstm.sqharm[6] = (unsigned int  )0;
    sqlstm.sqadto[6] = (unsigned short )0;
    sqlstm.sqtdso[6] = (unsigned short )0;
    sqlstm.sqhstv[7] = (         void  *)rt_src_no;
    sqlstm.sqhstl[7] = (unsigned int  )257;
    sqlstm.sqhsts[7] = (         int  )0;
    sqlstm.sqindv[7] = (         void  *)&out_ind;
    sqlstm.sqinds[7] = (         int  )0;
    sqlstm.sqharm[7] = (unsigned int  )0;
    sqlstm.sqadto[7] = (unsigned short )0;
    sqlstm.sqtdso[7] = (unsigned short )0;
    sqlstm.sqhstv[8] = (         void  *)&rt_regdelivery;
    sqlstm.sqhstl[8] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[8] = (         int  )0;
    sqlstm.sqindv[8] = (         void  *)&out_ind;
    sqlstm.sqinds[8] = (         int  )0;
    sqlstm.sqharm[8] = (unsigned int  )0;
    sqlstm.sqadto[8] = (unsigned short )0;
    sqlstm.sqtdso[8] = (unsigned short )0;
    sqlstm.sqhstv[9] = (         void  *)&rt_gw_o_sn;
    sqlstm.sqhstl[9] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[9] = (         int  )0;
    sqlstm.sqindv[9] = (         void  *)&out_ind;
    sqlstm.sqinds[9] = (         int  )0;
    sqlstm.sqharm[9] = (unsigned int  )0;
    sqlstm.sqadto[9] = (unsigned short )0;
    sqlstm.sqtdso[9] = (unsigned short )0;
    sqlstm.sqhstv[10] = (         void  *)&rt_msglength;
    sqlstm.sqhstl[10] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[10] = (         int  )0;
    sqlstm.sqindv[10] = (         void  *)&out_ind;
    sqlstm.sqinds[10] = (         int  )0;
    sqlstm.sqharm[10] = (unsigned int  )0;
    sqlstm.sqadto[10] = (unsigned short )0;
    sqlstm.sqtdso[10] = (unsigned short )0;
    sqlstm.sqhstv[11] = (         void  *)rt_msgcontent;
    sqlstm.sqhstl[11] = (unsigned int  )65536;
    sqlstm.sqhsts[11] = (         int  )0;
    sqlstm.sqindv[11] = (         void  *)&out_ind;
    sqlstm.sqinds[11] = (         int  )0;
    sqlstm.sqharm[11] = (unsigned int  )0;
    sqlstm.sqadto[11] = (unsigned short )0;
    sqlstm.sqtdso[11] = (unsigned short )0;
    sqlstm.sqhstv[12] = (         void  *)&rt_ifencode;
    sqlstm.sqhstl[12] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[12] = (         int  )0;
    sqlstm.sqindv[12] = (         void  *)&out_ind;
    sqlstm.sqinds[12] = (         int  )0;
    sqlstm.sqharm[12] = (unsigned int  )0;
    sqlstm.sqadto[12] = (unsigned short )0;
    sqlstm.sqtdso[12] = (unsigned short )0;
    sqlstm.sqhstv[13] = (         void  *)&rt_retry_times;
    sqlstm.sqhstl[13] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[13] = (         int  )0;
    sqlstm.sqindv[13] = (         void  *)&out_ind;
    sqlstm.sqinds[13] = (         int  )0;
    sqlstm.sqharm[13] = (unsigned int  )0;
    sqlstm.sqadto[13] = (unsigned short )0;
    sqlstm.sqtdso[13] = (unsigned short )0;
    sqlstm.sqhstv[14] = (         void  *)&rt_vsp_sn;
    sqlstm.sqhstl[14] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[14] = (         int  )0;
    sqlstm.sqindv[14] = (         void  *)&out_ind;
    sqlstm.sqinds[14] = (         int  )0;
    sqlstm.sqharm[14] = (unsigned int  )0;
    sqlstm.sqadto[14] = (unsigned short )0;
    sqlstm.sqtdso[14] = (unsigned short )0;
    sqlstm.sqhstv[15] = (         void  *)&rt_rtn_type;
    sqlstm.sqhstl[15] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[15] = (         int  )0;
    sqlstm.sqindv[15] = (         void  *)&out_ind;
    sqlstm.sqinds[15] = (         int  )0;
    sqlstm.sqharm[15] = (unsigned int  )0;
    sqlstm.sqadto[15] = (unsigned short )0;
    sqlstm.sqtdso[15] = (unsigned short )0;
    sqlstm.sqhstv[16] = (         void  *)&rt_code;
    sqlstm.sqhstl[16] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[16] = (         int  )0;
    sqlstm.sqindv[16] = (         void  *)&out_ind;
    sqlstm.sqinds[16] = (         int  )0;
    sqlstm.sqharm[16] = (unsigned int  )0;
    sqlstm.sqadto[16] = (unsigned short )0;
    sqlstm.sqtdso[16] = (unsigned short )0;
    sqlstm.sqhstv[17] = (         void  *)rt_text;
    sqlstm.sqhstl[17] = (unsigned int  )128;
    sqlstm.sqhsts[17] = (         int  )0;
    sqlstm.sqindv[17] = (         void  *)&out_ind;
    sqlstm.sqinds[17] = (         int  )0;
    sqlstm.sqharm[17] = (unsigned int  )0;
    sqlstm.sqadto[17] = (unsigned short )0;
    sqlstm.sqtdso[17] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("oracle error!");
}



    /* Release context */
    octx->state = 0;

    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        sp_result->code = ORA_ECOM;
        return(sp_result);
    } else if (sqlca.sqlcode < 0) {
        sp_result->code = ORA_EFATAL;
        return(sp_result);
    }

    strcpy(outmsg->dstno, rt_dst_no);
    outmsg->log_i_sn = rt_log_i_sn;
    strcpy(outmsg->src_no, rt_src_no);
    outmsg->regdelivery = rt_regdelivery;
    outmsg->gw_o_sn = rt_gw_o_sn;
    outmsg->msglength = rt_msglength;
    strcpy(outmsg->msgcontent, rt_msgcontent);
    outmsg->ifencode = rt_ifencode;
    outmsg->retry_times = rt_retry_times;
    outmsg->vsp_sn = rt_vsp_sn;
    outmsg->rtn_type = rt_rtn_type;
 
    sp_result->code = rt_code;

    return(sp_result);
}

SP_RESULT* set_deliver_msg(SP_SET_DELIVER_MSG* msg) {
    SP_RESULT* sp_result = NULL;

    /* stored procedure input parameters */
    UInt	log_i_sn;
    int         status;
    int		return_code;

    /* stored procedure ouput parameters */
    int         rt_code=0;
    char        rt_text[128]={0};

    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    /* Local sqlca struct */
    struct sqlca sqlca;

    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
        fprintf(stderr, "set_deliver_msg: no memory!!\n");
        exit(1);
    }

    /* get stored procedure parameters */

    log_i_sn = msg->log_i_sn;
    status   = msg->status;
    return_code = msg->return_code;

    octx = get_context();

    ctx = octx->ctx;

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */

    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
        BEGIN set_msg_deliver_state(
		:log_i_sn,
		:status,
		:return_code,
		:rt_code:out_ind,
		:rt_text:out_ind
          );
        END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin set_msg_deliver_state ( :log_i_sn , :status , :ret\
urn_code , :rt_code:out_ind , :rt_text:out_ind ) ; END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )569;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)&log_i_sn;
    sqlstm.sqhstl[0] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)&status;
    sqlstm.sqhstl[1] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)0;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)&return_code;
    sqlstm.sqhstl[2] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)0;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)&rt_code;
    sqlstm.sqhstl[3] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)&out_ind;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqhstv[4] = (         void  *)rt_text;
    sqlstm.sqhstl[4] = (unsigned int  )128;
    sqlstm.sqhsts[4] = (         int  )0;
    sqlstm.sqindv[4] = (         void  *)&out_ind;
    sqlstm.sqinds[4] = (         int  )0;
    sqlstm.sqharm[4] = (unsigned int  )0;
    sqlstm.sqadto[4] = (unsigned short )0;
    sqlstm.sqtdso[4] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("oracle error!");
}


    /* Release context */
    octx->state = 0;

    if (sqlca.sqlcode != 0) {
        sql_error("Oracle Error");
    }

    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        sp_result->code = ORA_ECOM;
        return(sp_result);
    } else if (sqlca.sqlcode < 0) {
        sp_result->code = ORA_EFATAL;
        return(sp_result);
    }

    sp_result->code = rt_code;

    return(sp_result);
}

SP_RESULT*  read_vsp_session_msg(SP_READ_VSP_SESSION_MSG* cond,
                                 SP_READ_VSP_SESSION_OUT* outmsg) {

    SP_RESULT* sp_result = NULL;

    /* stored procedure input parameters */
    char*	timeout_status;
    char*	retry_status;
    int		time_interval;
    int		retry_times;
    char*	sourceNo;

    /* stored procedure ouput parameters */
    int         rt_code=0;
    char        rt_text[128]={0};

    char	rt_sourceNo[VALUELEN+1]={0};
/*    long	rt_msg_o_sn=0, rt_vsp_sn=0;
*/
    UInt	rt_msg_o_sn=0, rt_vsp_sn=0;
/*    int		rt_gw_o_sn=0, rt_status=0;
*/
    int		rt_status=0;
    UInt	rt_gw_o_sn=0;
    int         rt_return_code=0, rt_rtn_type=0;

    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    /* Local sqlca struct */
    struct sqlca sqlca;

    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
        fprintf(stderr, "read_vsp_session_msg: no memory!!\n");
        exit(1);
    }

    /* get stored procedure parameters */
    timeout_status = cond->timeoutstatus;
    retry_status   = cond->retrystatus;
    time_interval  = cond->timeinterval;
    retry_times    = cond->retrytimes;
    sourceNo       = cond->sourceNo;

    octx = get_context();
    ctx = octx->ctx;

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */

    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
        BEGIN get_one_vsp_session(
		:timeout_status,
		:retry_status,
		:time_interval,
		:retry_times,
		:sourceNo,
		:rt_sourceNo:out_ind,
		:rt_msg_o_sn:out_ind,
		:rt_gw_o_sn:out_ind,
		:rt_status:out_ind,
		:rt_return_code:out_ind,
		:rt_vsp_sn:out_ind,
		:rt_rtn_type:out_ind,
		:rt_code:out_ind,
		:rt_text:out_ind
          );
        END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin get_one_vsp_session ( :timeout_status , :retry_sta\
tus , :time_interval , :retry_times , :sourceNo , :rt_sourceNo:out_ind , :rt_\
msg_o_sn:out_ind , :rt_gw_o_sn:out_ind , :rt_status:out_ind , :rt_return_code\
:out_ind , :rt_vsp_sn:out_ind , :rt_rtn_type:out_ind , :rt_code:out_ind , :rt\
_text:out_ind ) ; END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )604;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)timeout_status;
    sqlstm.sqhstl[0] = (unsigned int  )0;
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)retry_status;
    sqlstm.sqhstl[1] = (unsigned int  )0;
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)0;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)&time_interval;
    sqlstm.sqhstl[2] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)0;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)&retry_times;
    sqlstm.sqhstl[3] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)0;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqhstv[4] = (         void  *)sourceNo;
    sqlstm.sqhstl[4] = (unsigned int  )0;
    sqlstm.sqhsts[4] = (         int  )0;
    sqlstm.sqindv[4] = (         void  *)0;
    sqlstm.sqinds[4] = (         int  )0;
    sqlstm.sqharm[4] = (unsigned int  )0;
    sqlstm.sqadto[4] = (unsigned short )0;
    sqlstm.sqtdso[4] = (unsigned short )0;
    sqlstm.sqhstv[5] = (         void  *)rt_sourceNo;
    sqlstm.sqhstl[5] = (unsigned int  )257;
    sqlstm.sqhsts[5] = (         int  )0;
    sqlstm.sqindv[5] = (         void  *)&out_ind;
    sqlstm.sqinds[5] = (         int  )0;
    sqlstm.sqharm[5] = (unsigned int  )0;
    sqlstm.sqadto[5] = (unsigned short )0;
    sqlstm.sqtdso[5] = (unsigned short )0;
    sqlstm.sqhstv[6] = (         void  *)&rt_msg_o_sn;
    sqlstm.sqhstl[6] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[6] = (         int  )0;
    sqlstm.sqindv[6] = (         void  *)&out_ind;
    sqlstm.sqinds[6] = (         int  )0;
    sqlstm.sqharm[6] = (unsigned int  )0;
    sqlstm.sqadto[6] = (unsigned short )0;
    sqlstm.sqtdso[6] = (unsigned short )0;
    sqlstm.sqhstv[7] = (         void  *)&rt_gw_o_sn;
    sqlstm.sqhstl[7] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[7] = (         int  )0;
    sqlstm.sqindv[7] = (         void  *)&out_ind;
    sqlstm.sqinds[7] = (         int  )0;
    sqlstm.sqharm[7] = (unsigned int  )0;
    sqlstm.sqadto[7] = (unsigned short )0;
    sqlstm.sqtdso[7] = (unsigned short )0;
    sqlstm.sqhstv[8] = (         void  *)&rt_status;
    sqlstm.sqhstl[8] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[8] = (         int  )0;
    sqlstm.sqindv[8] = (         void  *)&out_ind;
    sqlstm.sqinds[8] = (         int  )0;
    sqlstm.sqharm[8] = (unsigned int  )0;
    sqlstm.sqadto[8] = (unsigned short )0;
    sqlstm.sqtdso[8] = (unsigned short )0;
    sqlstm.sqhstv[9] = (         void  *)&rt_return_code;
    sqlstm.sqhstl[9] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[9] = (         int  )0;
    sqlstm.sqindv[9] = (         void  *)&out_ind;
    sqlstm.sqinds[9] = (         int  )0;
    sqlstm.sqharm[9] = (unsigned int  )0;
    sqlstm.sqadto[9] = (unsigned short )0;
    sqlstm.sqtdso[9] = (unsigned short )0;
    sqlstm.sqhstv[10] = (         void  *)&rt_vsp_sn;
    sqlstm.sqhstl[10] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[10] = (         int  )0;
    sqlstm.sqindv[10] = (         void  *)&out_ind;
    sqlstm.sqinds[10] = (         int  )0;
    sqlstm.sqharm[10] = (unsigned int  )0;
    sqlstm.sqadto[10] = (unsigned short )0;
    sqlstm.sqtdso[10] = (unsigned short )0;
    sqlstm.sqhstv[11] = (         void  *)&rt_rtn_type;
    sqlstm.sqhstl[11] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[11] = (         int  )0;
    sqlstm.sqindv[11] = (         void  *)&out_ind;
    sqlstm.sqinds[11] = (         int  )0;
    sqlstm.sqharm[11] = (unsigned int  )0;
    sqlstm.sqadto[11] = (unsigned short )0;
    sqlstm.sqtdso[11] = (unsigned short )0;
    sqlstm.sqhstv[12] = (         void  *)&rt_code;
    sqlstm.sqhstl[12] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[12] = (         int  )0;
    sqlstm.sqindv[12] = (         void  *)&out_ind;
    sqlstm.sqinds[12] = (         int  )0;
    sqlstm.sqharm[12] = (unsigned int  )0;
    sqlstm.sqadto[12] = (unsigned short )0;
    sqlstm.sqtdso[12] = (unsigned short )0;
    sqlstm.sqhstv[13] = (         void  *)rt_text;
    sqlstm.sqhstl[13] = (unsigned int  )128;
    sqlstm.sqhsts[13] = (         int  )0;
    sqlstm.sqindv[13] = (         void  *)&out_ind;
    sqlstm.sqinds[13] = (         int  )0;
    sqlstm.sqharm[13] = (unsigned int  )0;
    sqlstm.sqadto[13] = (unsigned short )0;
    sqlstm.sqtdso[13] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("oracle error!");
}



    /* Release context */
    octx->state = 0;

    if (sqlca.sqlcode != 0) {
        sql_error("Oracle Error");
    }
    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        sp_result->code = ORA_ECOM;
        return(sp_result);
    } else if (sqlca.sqlcode < 0) {
        sp_result->code = ORA_EFATAL;
        return(sp_result);
    }

    strcpy(outmsg->sourceNo, rt_sourceNo);
    outmsg->msg_o_sn = rt_msg_o_sn;
    outmsg->gw_o_sn = rt_gw_o_sn;
    outmsg->status = rt_status;
    outmsg->return_code = rt_return_code;
    outmsg->vsp_sn = rt_vsp_sn;
    outmsg->rtn_type = rt_rtn_type;
 
    sp_result->code = rt_code;

    return(sp_result);
}

SP_RESULT* set_vsp_session_msg(SP_SET_VSP_SESSION_MSG* msg) {
    SP_RESULT* sp_result = NULL;

    /* stored procedure input parameters */
    UInt	msg_o_sn;
    int         status;
    int		return_code;

    /* stored procedure ouput parameters */
    int         rt_code=0;
    char        rt_text[128]={0};

    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    /* Local sqlca struct */
    struct sqlca sqlca;
    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
        fprintf(stderr, "set_vsp_session_msg: no memory!!\n");
        exit(1);
    }

    /* get stored procedure parameters */

    msg_o_sn = msg->msg_o_sn;
    status   = msg->status;
    return_code = msg->return_code;

    octx = get_context();
    ctx = octx->ctx;

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */
    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
        BEGIN set_vsp_msg_session_state(
		:msg_o_sn,
		:status,
		:return_code,
		:rt_code:out_ind,
		:rt_text:out_ind
          );
        END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin set_vsp_msg_session_state ( :msg_o_sn , :status , \
:return_code , :rt_code:out_ind , :rt_text:out_ind ) ; END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )675;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)&msg_o_sn;
    sqlstm.sqhstl[0] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)&status;
    sqlstm.sqhstl[1] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)0;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)&return_code;
    sqlstm.sqhstl[2] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)0;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)&rt_code;
    sqlstm.sqhstl[3] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)&out_ind;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqhstv[4] = (         void  *)rt_text;
    sqlstm.sqhstl[4] = (unsigned int  )128;
    sqlstm.sqhsts[4] = (         int  )0;
    sqlstm.sqindv[4] = (         void  *)&out_ind;
    sqlstm.sqinds[4] = (         int  )0;
    sqlstm.sqharm[4] = (unsigned int  )0;
    sqlstm.sqadto[4] = (unsigned short )0;
    sqlstm.sqtdso[4] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("oracle error!");
}


    /* Release context */
    octx->state = 0;

    if (sqlca.sqlcode != 0) {
        sql_error("Oracle Error");
    }

    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        sp_result->code = ORA_ECOM;
        return(sp_result);
    } else if (sqlca.sqlcode < 0) {
        sp_result->code = ORA_EFATAL;
        return(sp_result);
    }

    sp_result->code = rt_code;

    return(sp_result);
}

SP_RESULT* move_deliver_to_session(SP_DELIVER_TO_SESSION* cond,
                                  int* reccount) {
    SP_RESULT* sp_result = NULL;

    /* stored procedure input parameters */
    char*	remove_list;
    char*	timeout_list;
    char*	retry_list;
    int		timeout_status;
    int		time_interval, retry_times, retry_status;

    /* stored procedure ouput parameters */
    int		rt_code=0, rt_reccount=0;
    char        rt_text[128]={0};

    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    /* Local sqlca struct */
    struct sqlca sqlca;

    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
        fprintf(stderr, "move_deliver_to_session: no memory!!\n");
        exit(1);
    }

    /* get stored procedure parameters */ 

    remove_list = cond->remove_list;
    timeout_list = cond->timeout_list;
    time_interval = cond->time_interval;
    retry_list = cond->retry_list;
    retry_times = cond->retry_times;
    timeout_status = cond->timeout_status;
    retry_status = cond->retry_status;

    octx = get_context();
    ctx = octx->ctx;

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */

    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
        BEGIN move_deliver_to_smc_session(
                :remove_list,
                :timeout_list,
                :time_interval,
                :retry_list,
                :retry_times,
                :timeout_status,
                :retry_status,
                :rt_reccount:out_ind,
		:rt_code:out_ind,
		:rt_text:out_ind
          );
        END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin move_deliver_to_smc_session ( :remove_list , :time\
out_list , :time_interval , :retry_list , :retry_times , :timeout_status , :r\
etry_status , :rt_reccount:out_ind , :rt_code:out_ind , :rt_text:out_ind ) ; \
END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )710;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)remove_list;
    sqlstm.sqhstl[0] = (unsigned int  )0;
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)timeout_list;
    sqlstm.sqhstl[1] = (unsigned int  )0;
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)0;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)&time_interval;
    sqlstm.sqhstl[2] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)0;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)retry_list;
    sqlstm.sqhstl[3] = (unsigned int  )0;
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)0;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqhstv[4] = (         void  *)&retry_times;
    sqlstm.sqhstl[4] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[4] = (         int  )0;
    sqlstm.sqindv[4] = (         void  *)0;
    sqlstm.sqinds[4] = (         int  )0;
    sqlstm.sqharm[4] = (unsigned int  )0;
    sqlstm.sqadto[4] = (unsigned short )0;
    sqlstm.sqtdso[4] = (unsigned short )0;
    sqlstm.sqhstv[5] = (         void  *)&timeout_status;
    sqlstm.sqhstl[5] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[5] = (         int  )0;
    sqlstm.sqindv[5] = (         void  *)0;
    sqlstm.sqinds[5] = (         int  )0;
    sqlstm.sqharm[5] = (unsigned int  )0;
    sqlstm.sqadto[5] = (unsigned short )0;
    sqlstm.sqtdso[5] = (unsigned short )0;
    sqlstm.sqhstv[6] = (         void  *)&retry_status;
    sqlstm.sqhstl[6] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[6] = (         int  )0;
    sqlstm.sqindv[6] = (         void  *)0;
    sqlstm.sqinds[6] = (         int  )0;
    sqlstm.sqharm[6] = (unsigned int  )0;
    sqlstm.sqadto[6] = (unsigned short )0;
    sqlstm.sqtdso[6] = (unsigned short )0;
    sqlstm.sqhstv[7] = (         void  *)&rt_reccount;
    sqlstm.sqhstl[7] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[7] = (         int  )0;
    sqlstm.sqindv[7] = (         void  *)&out_ind;
    sqlstm.sqinds[7] = (         int  )0;
    sqlstm.sqharm[7] = (unsigned int  )0;
    sqlstm.sqadto[7] = (unsigned short )0;
    sqlstm.sqtdso[7] = (unsigned short )0;
    sqlstm.sqhstv[8] = (         void  *)&rt_code;
    sqlstm.sqhstl[8] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[8] = (         int  )0;
    sqlstm.sqindv[8] = (         void  *)&out_ind;
    sqlstm.sqinds[8] = (         int  )0;
    sqlstm.sqharm[8] = (unsigned int  )0;
    sqlstm.sqadto[8] = (unsigned short )0;
    sqlstm.sqtdso[8] = (unsigned short )0;
    sqlstm.sqhstv[9] = (         void  *)rt_text;
    sqlstm.sqhstl[9] = (unsigned int  )128;
    sqlstm.sqhsts[9] = (         int  )0;
    sqlstm.sqindv[9] = (         void  *)&out_ind;
    sqlstm.sqinds[9] = (         int  )0;
    sqlstm.sqharm[9] = (unsigned int  )0;
    sqlstm.sqadto[9] = (unsigned short )0;
    sqlstm.sqtdso[9] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("oracle error!");
}



    /* Release context */
    octx->state = 0;

    if (sqlca.sqlcode != 0) {
        sql_error("Oracle Error");
    }

    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        sp_result->code = ORA_ECOM;
        return(sp_result);
    } else if (sqlca.sqlcode < 0) {
        sp_result->code = ORA_EFATAL;
        return(sp_result);
    }

    /* return process record count to caller */
    *reccount = rt_reccount;

    sp_result->code = rt_code;

    return(sp_result);
}

SP_RESULT* move_vsp_session_to_bak(SP_VSP_SESSION_BAK* cond,
                                   int* reccount) {
    SP_RESULT* sp_result = NULL;

    /* stored procedure input parameters */
    char*	uncond_list;
    char*	deliver_list;
    char*	if_deliver;
    char*	timeout_list;
    int		time_interval;
    int		timeout_status;

    /* stored procedure ouput parameters */
    int		rt_code=0, rt_reccount=0;
    char        rt_text[128]={0};

    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    /* Local sqlca struct */
    struct sqlca sqlca;

    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
        fprintf(stderr, "move_vsp_session_to_bak: no memory!!\n");
        exit(1);
    }

    /* get stored procedure parameters */ 

    uncond_list   = cond->uncond_list;
    deliver_list   = cond->deliver_list;
    if_deliver     = cond->if_deliver;
    timeout_list   = cond->timeout_list;
    time_interval  = cond->time_interval;
    timeout_status = cond->timeout_status;

    octx = get_context();
    ctx = octx->ctx;

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */

    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
        BEGIN move_vsp_session_to_bak(
                :uncond_list,
                :deliver_list,
                :if_deliver,
                :timeout_list,
                :time_interval,
		:timeout_status,
                :rt_reccount:out_ind,
		:rt_code:out_ind,
		:rt_text:out_ind
          );
        END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin move_vsp_session_to_bak ( :uncond_list , :deliver_\
list , :if_deliver , :timeout_list , :time_interval , :timeout_status , :rt_r\
eccount:out_ind , :rt_code:out_ind , :rt_text:out_ind ) ; END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )765;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)uncond_list;
    sqlstm.sqhstl[0] = (unsigned int  )0;
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)deliver_list;
    sqlstm.sqhstl[1] = (unsigned int  )0;
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)0;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)if_deliver;
    sqlstm.sqhstl[2] = (unsigned int  )0;
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)0;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)timeout_list;
    sqlstm.sqhstl[3] = (unsigned int  )0;
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)0;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqhstv[4] = (         void  *)&time_interval;
    sqlstm.sqhstl[4] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[4] = (         int  )0;
    sqlstm.sqindv[4] = (         void  *)0;
    sqlstm.sqinds[4] = (         int  )0;
    sqlstm.sqharm[4] = (unsigned int  )0;
    sqlstm.sqadto[4] = (unsigned short )0;
    sqlstm.sqtdso[4] = (unsigned short )0;
    sqlstm.sqhstv[5] = (         void  *)&timeout_status;
    sqlstm.sqhstl[5] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[5] = (         int  )0;
    sqlstm.sqindv[5] = (         void  *)0;
    sqlstm.sqinds[5] = (         int  )0;
    sqlstm.sqharm[5] = (unsigned int  )0;
    sqlstm.sqadto[5] = (unsigned short )0;
    sqlstm.sqtdso[5] = (unsigned short )0;
    sqlstm.sqhstv[6] = (         void  *)&rt_reccount;
    sqlstm.sqhstl[6] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[6] = (         int  )0;
    sqlstm.sqindv[6] = (         void  *)&out_ind;
    sqlstm.sqinds[6] = (         int  )0;
    sqlstm.sqharm[6] = (unsigned int  )0;
    sqlstm.sqadto[6] = (unsigned short )0;
    sqlstm.sqtdso[6] = (unsigned short )0;
    sqlstm.sqhstv[7] = (         void  *)&rt_code;
    sqlstm.sqhstl[7] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[7] = (         int  )0;
    sqlstm.sqindv[7] = (         void  *)&out_ind;
    sqlstm.sqinds[7] = (         int  )0;
    sqlstm.sqharm[7] = (unsigned int  )0;
    sqlstm.sqadto[7] = (unsigned short )0;
    sqlstm.sqtdso[7] = (unsigned short )0;
    sqlstm.sqhstv[8] = (         void  *)rt_text;
    sqlstm.sqhstl[8] = (unsigned int  )128;
    sqlstm.sqhsts[8] = (         int  )0;
    sqlstm.sqindv[8] = (         void  *)&out_ind;
    sqlstm.sqinds[8] = (         int  )0;
    sqlstm.sqharm[8] = (unsigned int  )0;
    sqlstm.sqadto[8] = (unsigned short )0;
    sqlstm.sqtdso[8] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("oracle error!");
}



    /* Release context */
    octx->state = 0;

    if (sqlca.sqlcode != 0) {
        sql_error("Oracle Error");
    }

    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        sp_result->code = ORA_ECOM;
        return(sp_result);
    } else if (sqlca.sqlcode < 0) {
        sp_result->code = ORA_EFATAL;
        return(sp_result);
    }

    /* return process record count to caller */
    *reccount = rt_reccount;

    sp_result->code = rt_code;

    return(sp_result);
}

SP_RESULT* move_smc_session_to_bak(SP_SMC_SESSION_BAK* cond,
                                   int* reccount) {
    SP_RESULT* sp_result = NULL;

    /* stored procedure input parameters */
    int		hold_time;

    /* stored procedure ouput parameters */
    int		rt_code=0, rt_reccount=0;
    char        rt_text[128]={0};

    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    /* Local sqlca struct */
    struct sqlca sqlca;

    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
        fprintf(stderr, "move_smc_session_to_bak: no memory!!\n");
        exit(1);
    }

    /* get stored procedure parameters */ 

    hold_time = cond->hold_time;

    octx = get_context();
    ctx = octx->ctx;

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */

    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
        BEGIN move_smc_session_to_bak(
                :hold_time,
                :rt_reccount:out_ind,
		:rt_code:out_ind,
		:rt_text:out_ind
          );
        END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin move_smc_session_to_bak ( :hold_time , :rt_reccoun\
t:out_ind , :rt_code:out_ind , :rt_text:out_ind ) ; END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )816;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)&hold_time;
    sqlstm.sqhstl[0] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)&rt_reccount;
    sqlstm.sqhstl[1] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)&out_ind;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)&rt_code;
    sqlstm.sqhstl[2] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)&out_ind;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)rt_text;
    sqlstm.sqhstl[3] = (unsigned int  )128;
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)&out_ind;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("oracle error!");
}



    /* Release context */
    octx->state = 0;

    if (sqlca.sqlcode != 0) {
        sql_error("Oracle Error");
    }

    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        sp_result->code = ORA_ECOM;
        return(sp_result);
    } else if (sqlca.sqlcode < 0) {
        sp_result->code = ORA_EFATAL;
        return(sp_result);
    }

    /* return process record count to caller */
    *reccount = rt_reccount;

    sp_result->code = rt_code;

    return(sp_result);
}

/*
 * Added by Linux, 2002/9/6
 */
SP_RESULT* reset_msg_submit(SP_RESET_MSG* cond, int* reccount) {
    SP_RESULT* sp_result = NULL;

    /* stored procedure input parameters */
    int		from_status, to_status;
    int		time_interval;

    /* stored procedure ouput parameters */
    int		rt_code=0, rt_reccount=0;
    char        rt_text[128]={0};

    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    /* Local sqlca struct */
    struct sqlca sqlca;

    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
        fprintf(stderr, "reset_msg_submit: no memory!!\n");
        exit(1);
    }

    /* get stored procedure parameters */ 

    from_status = cond->from_status;
    to_status = cond->to_status;
    time_interval = cond->time_interval;

    octx = get_context();
    ctx = octx->ctx;

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */

    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
        BEGIN reset_submit_dealing_rec(
		:from_status,
		:time_interval,
		:to_status,
                :rt_reccount:out_ind,
		:rt_code:out_ind,
		:rt_text:out_ind
          );
        END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin reset_submit_dealing_rec ( :from_status , :time_in\
terval , :to_status , :rt_reccount:out_ind , :rt_code:out_ind , :rt_text:out_\
ind ) ; END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )847;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)&from_status;
    sqlstm.sqhstl[0] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)&time_interval;
    sqlstm.sqhstl[1] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)0;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)&to_status;
    sqlstm.sqhstl[2] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)0;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)&rt_reccount;
    sqlstm.sqhstl[3] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)&out_ind;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqhstv[4] = (         void  *)&rt_code;
    sqlstm.sqhstl[4] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[4] = (         int  )0;
    sqlstm.sqindv[4] = (         void  *)&out_ind;
    sqlstm.sqinds[4] = (         int  )0;
    sqlstm.sqharm[4] = (unsigned int  )0;
    sqlstm.sqadto[4] = (unsigned short )0;
    sqlstm.sqtdso[4] = (unsigned short )0;
    sqlstm.sqhstv[5] = (         void  *)rt_text;
    sqlstm.sqhstl[5] = (unsigned int  )128;
    sqlstm.sqhsts[5] = (         int  )0;
    sqlstm.sqindv[5] = (         void  *)&out_ind;
    sqlstm.sqinds[5] = (         int  )0;
    sqlstm.sqharm[5] = (unsigned int  )0;
    sqlstm.sqadto[5] = (unsigned short )0;
    sqlstm.sqtdso[5] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("oracle error!");
}



    /* Release context */
    octx->state = 0;

    if (sqlca.sqlcode != 0) {
        sql_error("Oracle Error");
    }

    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        sp_result->code = ORA_ECOM;
        return(sp_result);
    } else if (sqlca.sqlcode < 0) {
        sp_result->code = ORA_EFATAL;
        return(sp_result);
    }

    /* return process record count to caller */
    *reccount = rt_reccount;

    sp_result->code = rt_code;

    return(sp_result);
}

SP_RESULT* reset_msg_deliver(SP_RESET_MSG* cond, int* reccount) {
    SP_RESULT* sp_result = NULL;

    /* stored procedure input parameters */
    int		from_status, to_status;
    int		time_interval;

    /* stored procedure ouput parameters */
    int		rt_code=0, rt_reccount=0;
    char        rt_text[128]={0};

    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    /* Local sqlca struct */
    struct sqlca sqlca;

    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
        fprintf(stderr, "reset_msg_deliver: no memory!!\n");
        exit(1);
    }

    /* get stored procedure parameters */ 

    from_status = cond->from_status;
    to_status = cond->to_status;
    time_interval = cond->time_interval;

    octx = get_context();
    ctx = octx->ctx;

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */

    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
        BEGIN reset_deliver_dealing_rec(
		:from_status,
		:time_interval,
		:to_status,
                :rt_reccount:out_ind,
		:rt_code:out_ind,
		:rt_text:out_ind
          );
        END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin reset_deliver_dealing_rec ( :from_status , :time_i\
nterval , :to_status , :rt_reccount:out_ind , :rt_code:out_ind , :rt_text:out\
_ind ) ; END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )886;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)&from_status;
    sqlstm.sqhstl[0] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)&time_interval;
    sqlstm.sqhstl[1] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)0;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)&to_status;
    sqlstm.sqhstl[2] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)0;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)&rt_reccount;
    sqlstm.sqhstl[3] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)&out_ind;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqhstv[4] = (         void  *)&rt_code;
    sqlstm.sqhstl[4] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[4] = (         int  )0;
    sqlstm.sqindv[4] = (         void  *)&out_ind;
    sqlstm.sqinds[4] = (         int  )0;
    sqlstm.sqharm[4] = (unsigned int  )0;
    sqlstm.sqadto[4] = (unsigned short )0;
    sqlstm.sqtdso[4] = (unsigned short )0;
    sqlstm.sqhstv[5] = (         void  *)rt_text;
    sqlstm.sqhstl[5] = (unsigned int  )128;
    sqlstm.sqhsts[5] = (         int  )0;
    sqlstm.sqindv[5] = (         void  *)&out_ind;
    sqlstm.sqinds[5] = (         int  )0;
    sqlstm.sqharm[5] = (unsigned int  )0;
    sqlstm.sqadto[5] = (unsigned short )0;
    sqlstm.sqtdso[5] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("oracle error!");
}



    /* Release context */
    octx->state = 0;

    if (sqlca.sqlcode != 0) {
        sql_error("Oracle Error");
    }

    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        sp_result->code = ORA_ECOM;
        return(sp_result);
    } else if (sqlca.sqlcode < 0) {
        sp_result->code = ORA_EFATAL;
        return(sp_result);
    }

    /* return process record count to caller */
    *reccount = rt_reccount;

    sp_result->code = rt_code;

    return(sp_result);
}

SP_RESULT* reset_msg_response(SP_RESET_MSG* cond, int* reccount) {
    SP_RESULT* sp_result = NULL;

    /* stored procedure input parameters */
    int		from_status, to_status;
    int		time_interval;

    /* stored procedure ouput parameters */
    int		rt_code=0, rt_reccount=0;
    char        rt_text[128]={0};

    short	out_ind;

    /* Context variable */
    ORA_CONTEXT* octx;
    sql_context  ctx;

    /* Local sqlca struct */
    struct sqlca sqlca;

    sp_result = (SP_RESULT*)malloc(sizeof(SP_RESULT));
    if(sp_result == NULL){
        fprintf(stderr, "reset_msg_response: no memory!!\n");
        exit(1);
    }

    /* get stored procedure parameters */ 

    from_status = cond->from_status;
    to_status = cond->to_status;
    time_interval = cond->time_interval;

    octx = get_context();
    ctx = octx->ctx;

    /* EXEC SQL WHENEVER SQLERROR DO sql_error("oracle error!"); */

    /* EXEC SQL CONTEXT USE :ctx; */ 


    /* EXEC SQL EXECUTE
        BEGIN reset_session_dealing_rec(
		:from_status,
		:time_interval,
		:to_status,
                :rt_reccount:out_ind,
		:rt_code:out_ind,
		:rt_text:out_ind
          );
        END;
    END-EXEC; */ 

{
    struct sqlexd sqlstm;
    sqlstm.sqlvsn = 10;
    sqlstm.arrsiz = 20;
    sqlstm.sqladtp = &sqladt;
    sqlstm.sqltdsp = &sqltds;
    sqlstm.stmt = "begin reset_session_dealing_rec ( :from_status , :time_i\
nterval , :to_status , :rt_reccount:out_ind , :rt_code:out_ind , :rt_text:out\
_ind ) ; END ;";
    sqlstm.iters = (unsigned int  )1;
    sqlstm.offset = (unsigned int  )925;
    sqlstm.cud = sqlcud0;
    sqlstm.sqlest = (unsigned char  *)&sqlca;
    sqlstm.sqlety = (unsigned short)256;
    sqlstm.occurs = (unsigned int  )0;
    sqlstm.sqhstv[0] = (         void  *)&from_status;
    sqlstm.sqhstl[0] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[0] = (         int  )0;
    sqlstm.sqindv[0] = (         void  *)0;
    sqlstm.sqinds[0] = (         int  )0;
    sqlstm.sqharm[0] = (unsigned int  )0;
    sqlstm.sqadto[0] = (unsigned short )0;
    sqlstm.sqtdso[0] = (unsigned short )0;
    sqlstm.sqhstv[1] = (         void  *)&time_interval;
    sqlstm.sqhstl[1] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[1] = (         int  )0;
    sqlstm.sqindv[1] = (         void  *)0;
    sqlstm.sqinds[1] = (         int  )0;
    sqlstm.sqharm[1] = (unsigned int  )0;
    sqlstm.sqadto[1] = (unsigned short )0;
    sqlstm.sqtdso[1] = (unsigned short )0;
    sqlstm.sqhstv[2] = (         void  *)&to_status;
    sqlstm.sqhstl[2] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[2] = (         int  )0;
    sqlstm.sqindv[2] = (         void  *)0;
    sqlstm.sqinds[2] = (         int  )0;
    sqlstm.sqharm[2] = (unsigned int  )0;
    sqlstm.sqadto[2] = (unsigned short )0;
    sqlstm.sqtdso[2] = (unsigned short )0;
    sqlstm.sqhstv[3] = (         void  *)&rt_reccount;
    sqlstm.sqhstl[3] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[3] = (         int  )0;
    sqlstm.sqindv[3] = (         void  *)&out_ind;
    sqlstm.sqinds[3] = (         int  )0;
    sqlstm.sqharm[3] = (unsigned int  )0;
    sqlstm.sqadto[3] = (unsigned short )0;
    sqlstm.sqtdso[3] = (unsigned short )0;
    sqlstm.sqhstv[4] = (         void  *)&rt_code;
    sqlstm.sqhstl[4] = (unsigned int  )sizeof(int);
    sqlstm.sqhsts[4] = (         int  )0;
    sqlstm.sqindv[4] = (         void  *)&out_ind;
    sqlstm.sqinds[4] = (         int  )0;
    sqlstm.sqharm[4] = (unsigned int  )0;
    sqlstm.sqadto[4] = (unsigned short )0;
    sqlstm.sqtdso[4] = (unsigned short )0;
    sqlstm.sqhstv[5] = (         void  *)rt_text;
    sqlstm.sqhstl[5] = (unsigned int  )128;
    sqlstm.sqhsts[5] = (         int  )0;
    sqlstm.sqindv[5] = (         void  *)&out_ind;
    sqlstm.sqinds[5] = (         int  )0;
    sqlstm.sqharm[5] = (unsigned int  )0;
    sqlstm.sqadto[5] = (unsigned short )0;
    sqlstm.sqtdso[5] = (unsigned short )0;
    sqlstm.sqphsv = sqlstm.sqhstv;
    sqlstm.sqphsl = sqlstm.sqhstl;
    sqlstm.sqphss = sqlstm.sqhsts;
    sqlstm.sqpind = sqlstm.sqindv;
    sqlstm.sqpins = sqlstm.sqinds;
    sqlstm.sqparm = sqlstm.sqharm;
    sqlstm.sqparc = sqlstm.sqharc;
    sqlstm.sqpadto = sqlstm.sqadto;
    sqlstm.sqptdso = sqlstm.sqtdso;
    sqlcxt(&ctx, &sqlctx, &sqlstm, &sqlfpn);
    SQLCODE = sqlca.sqlcode;
    if (sqlca.sqlcode < 0) sql_error("oracle error!");
}



    /* Release context */
    octx->state = 0;

    if (sqlca.sqlcode != 0) {
        sql_error("Oracle Error");
    }

    strncpy(sp_result->text, rt_text, 128);

    if (sqlca.sqlcode > 0) {
        sp_result->code = ORA_ECOM;
        return(sp_result);
    } else if (sqlca.sqlcode < 0) {
        sp_result->code = ORA_EFATAL;
        return(sp_result);
    }

    /* return process record count to caller */
    *reccount = rt_reccount;

    sp_result->code = rt_code;

    return(sp_result);
}

void ora_setlog(int debug, char* pname, char* file) {
    debug_flag = debug;
    progname = pname;

    strncpy(errorlog, file, 256);
}

static int err_log(char* msg, ...) {
    int         r;
    va_list     ap;

    va_start(ap, msg);
    r = do_log(msg, ap);
    va_end(ap);

    return r;
}

static int do_log(char* fmt, va_list ap) {
    FILE*       msgfd;
    char*       s = ": ";
    unsigned char*   x;
    char        buffer[2048];
    time_t      timeval;
    int         len;
    int		nulldir = 0;

    if (!strcmp(errorlog, "")) {
        nulldir = 1;
    }

    if ( nulldir || debug_flag) {
        if (!debug_flag) {
            fprintf(stderr, "%s: ", progname);
        }

        timeval = time(0);
        strcpy(buffer, ctime(&timeval));
        strcpy(buffer + 24, s);
        len = strlen(buffer);

        vsprintf(buffer + len, fmt, ap);
        /* vfprintf(stderr, fmt, ap); */
        fprintf(stderr, "%s", buffer);
        fflush(stderr);
        fprintf(stderr, "\n");

    }

    if (nulldir || debug_flag) {
        return 0;
    }

    if (strcmp(errorlog, "stdout") != 0) {
        if((msgfd = fopen(errorlog, "a")) == NULL) {
            fprintf(stderr, "%s: Couldn't open %s for logging\n",
                        progname, errorlog);
            return -1;
        }
    } else {
        msgfd = stdout;
    }

    timeval = time(0);
    strcpy(buffer, ctime(&timeval));
    sprintf(buffer + 24, ": %d", (int)getpid());

    len = strlen(buffer);
    strcpy(buffer + len, s);
    len = strlen(buffer);

    vsprintf(buffer + len, fmt, ap);

    /* Filter out characters not in Latin-1. */
    for (x = (unsigned char*)buffer; *x; x++) {
        if (*x == '\r' || *x == '\n') {
            *x = ' ';
        } else if (*x < 32 || (*x >= 128 && *x <= 160)) {
            *x = '?';
        }
    }
    strcat(buffer, "\n");

    fputs(buffer, msgfd);
    fflush(msgfd);
    if (msgfd != stdout) {
        fclose(msgfd);
    }

    return 0;
}

static int write_log(char* filename, char* message)
{
        FILE  *flog;
        time_t mytime;

        if ((flog = fopen(filename, "a+")) == NULL) {
                printf("filename:%s",filename);
                perror("Open log file fail!\n");
                return -1;
        } else {
                time(&mytime);
                fprintf(flog,"%s\nTime:  %s\n",message,ctime(&mytime));
                fclose(flog);
        }

        /* return 1 if write log successful */
        return 1;
}

