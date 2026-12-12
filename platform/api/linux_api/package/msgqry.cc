/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <stdio.h>
#include <string.h>
#include "sgiptype.h"
#include "msgqry.h"

extern int errno;

MsgQry::MsgQry()
{
	key = 0;
	msgflag = 0;
}

MsgQry::~MsgQry()
{
}

int MsgQry::Init(int t_key)
{
	key = t_key;
	if( ( msqid=msgget(key,0666|IPC_CREAT)) <= 0 ){
#ifdef MYDEBUF
		fprintf(stderr,"msgget() errno=%d:%s\n",errno,strerror(errno));
#endif
		return 1;
	}else{
		fprintf(stderr,"Open System Message Query OK! msqid = %d\n",msqid);
		return 0;
	}
}
int MsgQry::Send(MSG_BUF *buf,int len)
{
	int recode;
	recode = msgsnd(msqid,(struct msgbuf*)buf,(size_t)len,0);
	if( recode == -1 ){	/* Msg Full */
		recode = ERR_MSGQRY_FULL;
#ifdef MYDEBUF
		fprintf(stderr,"msgsnd() errno=%d:%s\n",errno,strerror(errno));
#endif
	}
	return recode;
}

int MsgQry::SendNoWait(MSG_BUF *buf,int len)
{
	int recode;
	recode = msgsnd(msqid,(struct msgbuf*)buf,(size_t)len,IPC_NOWAIT);
	if( recode == -1 ){	/* Msg Full */
		recode = ERR_MSGQRY_FULL;
#ifdef MYDEBUF
		fprintf(stderr,"msgsnd() errno=%d:%s\n",errno,strerror(errno));
#endif
	}
	return recode;
}
int MsgQry::Recv(MSG_BUF *buf,int len,int Flag)
{
	int recode;
	msgflag = Flag;
	fprintf(stderr,"Flag = %d \n",Flag);
	recode = msgrcv(msqid,(struct msgbuf*)buf,(size_t)len,0,msgflag);
	if( recode == -1 ){
#ifdef MYDEBUF
		fprintf(stderr,"msgrcv() errno=%d:%s\n",errno,strerror(errno));
#endif
	}
	return recode;
}
int MsgQry::RecvNoWait(MSG_BUF *buf,int len)
{
	int recode;
//	recode = msgrcv(msqid,(struct msgbuf*)buf,(size_t)len,buf->type,IPC_NOWAIT);
	recode = msgrcv(msqid,(struct msgbuf*)buf,(size_t)len,buf->type,0);
	if( recode <= -1 ){
#ifdef MYDEBUF
		fprintf(stderr,"msgrcv() errno=%d:%s\n",errno,strerror(errno));
#endif
	}
	return recode;
}

int MsgQry::RecvNoWait2(MSG_BUF *buf,int len)
{
	int recode;
	recode = msgrcv(msqid,(struct msgbuf*)buf,(size_t)len,buf->type,IPC_NOWAIT);
//	recode = msgrcv(msqid,(struct msgbuf*)buf,(size_t)len,buf->type,0);
	if( recode <= -1 ){
#ifdef MYDEBUF
		fprintf(stderr,"msgrcv() errno=%d:%s\n",errno,strerror(errno));
#endif
	}
	return recode;
}
