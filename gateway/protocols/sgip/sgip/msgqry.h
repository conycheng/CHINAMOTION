/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#ifndef MSGQRY_H
#define MSGQRY_H
#include <sys/msg.h>
#include <sys/types.h>
#include <sys/ipc.h>
#include "sgiptype.h"

typedef struct my_msgbuf{
	long type;
	char text[SGIP_MAX_LEN+1024];
}MSG_BUF;

class MsgQry{
	public:
		MsgQry();
		~MsgQry();
		int Init(int);
		int Send(MSG_BUF *buf,int len);
		int SendNoWait(MSG_BUF *buf,int len);
		int Recv(MSG_BUF *buf,int len);
		int RecvNoWait(MSG_BUF *buf,int len);
		int RecvNoWait2(MSG_BUF *buf,int len);
	private:
		key_t key;
		int msqid;
		int msgflag;
};

#endif
