/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include <iostream.h>
#include <stdlib.h>
#include <fstream.h>
#include <pthread.h>
#include <unistd.h>
#include <signal.h>

#include "tcpip.h"
#include "package.h"
#include "pkg_ext.h"
#include "pkg_comm.h"
#include "pkg_busi.h"
#include "msgqry.h"
#include "sgiptype.h"

extern int SocketTimeOut;  
extern MsgQry RecvMsg;
extern TcpServer *FromSMG;
void * DealSMG(void *sockfd);
extern UINT_4 srcnode;    
UINT_4 timestamp();
extern UINT_4 sequence;

//int RecvBind = 0, RecvDeliver = 0;


//监听函数
void * Listening(void *t)
{
	int fd;
	pthread_t pid;

	while(1)
	{
		if( (fd=FromSMG->Accept()) == -1 )
		{
		    cout << "监听端口出错!" << endl;
		    exit(1);
		}
		if (pthread_create(&pid, NULL, &DealSMG, (void *)fd) != 0)
		{
		    cout << "创建DealSMG线程出错!" << endl;
		    exit(1);
		}
	}
}

/*
   处理函数：把从网关送过来的包校验无误后写入消息队列
*/
void * DealSMG(void *sockfd)
{
    int fd;
	PTHead pkghead = new THead(0,0,0,0,0);
	PTHead recvbuf, sendbuf;
	MSG_BUF buf, buf2;

	TcpClient *sp = new TcpClient();	

	fd = (int)sockfd;

	pthread_detach(pthread_self());

	sp->TcpOpen(fd);	

    //超过SocketTimeOut后断开连接。
	sp->TcpSelectRead(SocketTimeOut);		
	if ( sp->TcpReadable() )
	{
		//包头长度错误
		if ( sp->TcpRecv(buf.text, SGIP_HEAD_LEN) !=  SGIP_HEAD_LEN )
		{
			sp->TcpClose();
			delete sp;
			delete pkghead;
			pthread_exit(NULL);
		}
		//包错误
		if ( pkghead->Headfromstring(buf.text) != 0 )
		{
			sp->TcpClose();
			delete sp;
			delete pkghead;
			pthread_exit(NULL);
		}
		//包类型不对，必须先接收BIND包返回RESPONSE才能接收DELIVER、REPORT包
		if ( pkghead->get_cmd_id() != SGIP_BIND )
		{
			sp->TcpClose();
			delete sp;
			delete pkghead;
			pthread_exit(NULL);
		}
		//包体长度错误
		if ( sp->TcpRecv(buf.text+SGIP_HEAD_LEN, pkghead->get_msg_len()-SGIP_HEAD_LEN) 
			!= (int) pkghead->get_msg_len() - SGIP_HEAD_LEN )
		{
			sp->TcpClose();
			delete sp;
			delete pkghead;
			pthread_exit(NULL);
		}

		//接收到BIND包后发送BIND_RESP包
		recvbuf = new TBind();
		recvbuf->Fromstring(buf.text);

		//RecvBind = RecvBind + 1;
		//printf("Recv Bind = %d\n", RecvBind);

		sendbuf = new TBindResp(recvbuf->get_seq_sid(), recvbuf->get_seq_time(), recvbuf->get_seq_num(), 0, "");
		sendbuf->Tostring(buf.text);
		if ( sp->TcpSend(buf.text, sendbuf->get_msg_len()) != (int) sendbuf->get_msg_len() )
		{
			sp->TcpClose();
			delete sp;
			delete pkghead;
			delete recvbuf;
			delete sendbuf;
			pthread_exit(NULL);
		}
		else 
		{
			//printf("Send BindResp Success!\n");
		}
		delete recvbuf;
		delete sendbuf;
	}	
	else
	{
		sp->TcpClose();
		delete sp;
		delete pkghead;
		pthread_exit(NULL);
	}

	while(1)
	{
		 //超过SocketTimeOut后断开连接。
		sp->TcpSelectRead(SocketTimeOut);
		
		if ( sp->TcpReadable() )
		{
			//包头长度错误
			if ( sp->TcpRecv(buf.text, SGIP_HEAD_LEN) !=  SGIP_HEAD_LEN )
			{
				sp->TcpClose();
				delete sp;
				delete pkghead;
				pthread_exit(NULL);
			}
			//包错误
			if ( pkghead->Headfromstring(buf.text) != 0 )
			{
				sp->TcpClose();
				delete sp;
				delete pkghead;
				pthread_exit(NULL);
			}            
			//包体长度错误
			if ( sp->TcpRecv(buf.text+SGIP_HEAD_LEN, pkghead->get_msg_len()-SGIP_HEAD_LEN) 
		    	!= (int) pkghead->get_msg_len() - SGIP_HEAD_LEN )
			{
				sp->TcpClose();
				delete sp;
				delete pkghead;
				pthread_exit(NULL);
			}


			switch ( pkghead->get_cmd_id() )
			{
			case SGIP_DELIVER:
				sendbuf = new TDeliverResp(pkghead->get_seq_sid(), pkghead->get_seq_time(), pkghead->get_seq_num(), 0, "");
				sendbuf->Tostring(buf2.text);
				//printf("Send a DeliverResp Success!\n");
				break;
			
			case SGIP_REPORT:
				sendbuf = new TReportResp(pkghead->get_seq_sid(), pkghead->get_seq_time(), pkghead->get_seq_num(), 0, "");
				sendbuf->Tostring(buf2.text);				
				break;

			default:
				sendbuf = new TDeliverResp(pkghead->get_seq_sid(), pkghead->get_seq_time(), pkghead->get_seq_num(), 0, "");
				sendbuf->Tostring(buf2.text);
				sp->TcpClose();
				delete sendbuf;
				delete sp;
				delete pkghead;
				pthread_exit(NULL);
				break;			
			}
			if ( sp->TcpSend(buf2.text, sendbuf->get_msg_len())!=(int) sendbuf->get_msg_len() )
			{
				sp->TcpClose();
				delete sendbuf;
				delete pkghead;
				delete sp;
				pthread_exit(NULL);
			}
			delete sendbuf;

			buf.type = 1;
     		//RecvDeliver = RecvDeliver + 1;
			//printf("Receive Deliver = %d\n", RecvDeliver);

			while ( RecvMsg.SendNoWait(&buf, pkghead->get_msg_len()) != 0 )
			{
				sleep(1);
			}	
		}//end if ( sp->TcpReadable() )
		else
		{
			sp->TcpClose();
			delete sp;
			delete pkghead;
			pthread_exit(NULL);
		}
	}//end while(1)
}
