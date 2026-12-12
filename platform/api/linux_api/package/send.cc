/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
/*
    发送线程
*/
#include <time.h>
#include <stdio.h>
#include <iostream.h>
#include <fstream.h>
#include <string.h>
#include <stdlib.h>
#include <sys/types.h>
#include <netinet/in.h>
#include <sys/socket.h>
#include <arpa/inet.h>
#include <netdb.h>
#include <inttypes.h>
#include <sys/stat.h>
#include <pthread.h>

#include "tcpip.h"
#include "package.h"
#include "pkg_ext.h"
#include "pkg_comm.h"
#include "pkg_busi.h"
#include "msgqry.h"
#include "sgiptype.h"

extern int SocketTimeOut;
extern char loginname[16], passwd[16];
extern char smg_ip[16];
extern short smg_port;

extern MsgQry SendMsg;
extern UINT_4 srcnode,sequence;
UINT_4 timestamp();

void * SendSubmit(void *t)
{
	int Recode;
	int len;
	int smg_ip_c = inet_addr(smg_ip);

    PTHead pkghead = new THead(0,0,0,0,0);
	PTHead  sendbuf;
	TSubmit *sendbuf2 = new TSubmit();
	TSubmitResp *recvbuf2 = new TSubmitResp();
	MSG_BUF SubmitBuf, BindBuf, buf;
	TcpClient *ToSMG = new TcpClient();
	int ConnFlag = 0; //ConnFlag = 1 表示已经连上SMG。

	pthread_detach(pthread_self());

	while ( (Recode = SendMsg.Recv(&SubmitBuf, SGIP_MAX_LEN, 0)) != -1 )
	{
		if ( ConnFlag!=1 )
		{
			sendbuf = new TBind( srcnode, timestamp(), sequence++, 1, loginname, passwd, "");
			sendbuf->Tostring(BindBuf.text);
			delete sendbuf;
			if( ToSMG->Connect(smg_ip_c, smg_port) != 0 )
			{
				ConnFlag = -1;
				fprintf(stderr,  "无法连接SMG!\n");
				//delete pkghead;
				sleep(1);
				continue;
			}
			if( ToSMG->TcpSend(BindBuf.text, BIND_LEN) != BIND_LEN)
			{
				ConnFlag = -2;
				fprintf(stderr,  "无法发送Bind包到SMG!\n");
				//delete pkghead;
				sleep(1);
				continue;
			}
			ToSMG->TcpSelectRead(5);
			if ( ToSMG->TcpReadable() )
			{
				//接收网关的BindResp包头长度错误
				if( ToSMG->TcpRecv(buf.text, SGIP_HEAD_LEN) != SGIP_HEAD_LEN )
				{
					ToSMG->TcpClose();
					//delete pkghead;
					ConnFlag = -3;
					fprintf(stderr, "接收网关的BindResp包长度错误！\n");
					continue;
				}
				//接收网关的BindResp包体错误
				if ( pkghead->Headfromstring(buf.text) != 0 )
				{
					ToSMG->TcpClose();
					//delete pkghead;
					ConnFlag = -4;
					fprintf(stderr, "接收网关的BindResp包体错误！\n");
					continue;
				}
				//接收网关的应答包错误，不是BindResp包
				if( pkghead->get_cmd_id() != SGIP_BIND_RESP )
				{
					ToSMG->TcpClose();
					//delete pkghead;
					ConnFlag = -5;
					fprintf(stderr, "接收网关的应答包类型错误！\n");
					continue;
				}
				//接收包体错误
				if ( ToSMG->TcpRecv(buf.text+SGIP_HEAD_LEN, pkghead->get_msg_len()-SGIP_HEAD_LEN)
					!= (int) pkghead->get_msg_len()-SGIP_HEAD_LEN )
				{
					ToSMG->TcpClose();
					//delete pkghead;
					ConnFlag = -6;
					fprintf(stderr, "接收网关的BindResp包体错误！\n");
					continue;
				}
				if (buf.text[20]!=0)
				{
					ConnFlag = -7;
					ToSMG->TcpClose();
					//delete pkghead;
					fprintf(stderr,"网关返回的BindResp result字段非零,为 %d\n",buf.text[20]);
					continue;
				}
				else
				{
					ConnFlag = 1;
				}
			}
			else
			{
				ConnFlag = -8;			
				fprintf(stderr,"接收网关的BindResp超时 ! \n");
				continue;
			}	
		}		

        //连接已建立        
		sendbuf2->Fromstring(SubmitBuf.text);
		if ( ToSMG->TcpSend(SubmitBuf.text, sendbuf2->get_msg_len()) != (int) sendbuf2->get_msg_len() )
		{
			ToSMG->TcpClose();
			ConnFlag = -9;
			//delete pkghead;
			fprintf(stderr, "发送Submit包失败！\n");
			SendMsg.SendNoWait(&SubmitBuf,sendbuf2->get_msg_len());
			continue;
		}

		ToSMG->TcpSelectRead(5);
		if( ToSMG->TcpReadable() )
		{
			//接收SubmitResp包失败
			if( (len=ToSMG->TcpRecv(buf.text, SUBMIT_RESP_LEN) )!= SUBMIT_RESP_LEN )
			{
				ToSMG->TcpClose();
				//delete pkghead;
				ConnFlag = -10;
				fprintf(stderr, "接收SubmitResp包失败, len = %d！\n",len );
				SendMsg.SendNoWait(&SubmitBuf,sendbuf2->get_msg_len());
				continue;
			}


			recvbuf2->Fromstring(buf.text);

            //接收的不是SubmitResp包
			if( recvbuf2->get_cmd_id() != SGIP_SUBMIT_RESP )
			{
				ToSMG->TcpClose();
				//delete pkghead;
				ConnFlag = -11;
				fprintf(stderr, "接收Resp包类型不对！\n");
				SendMsg.SendNoWait(&SubmitBuf,sendbuf2->get_msg_len());
				continue;
			}

			int i = recvbuf2->get_result();
			if ( i != 0 )
			{
				//ToSMG->TcpClose();
				ConnFlag = -12;
				//delete pkghead;
				SendMsg.SendNoWait(&SubmitBuf,sendbuf2->get_msg_len());
				continue;
			}
			else
			{
				cerr << " 发送Submit成功" << endl;
				continue;
			}
		}//end if( ToSMG->TcpReadable() )
		else
		{
			ToSMG->TcpClose();
			//delete pkghead;
			ConnFlag = -13;
			SendMsg.SendNoWait(&SubmitBuf,sendbuf2->get_msg_len());
			continue;
		}	    
	}
	cerr << "接收发送的消息队列错误!" << endl;
	delete pkghead;
	delete sendbuf2;
	delete recvbuf2;
	pthread_exit(NULL);
	return 0;
}