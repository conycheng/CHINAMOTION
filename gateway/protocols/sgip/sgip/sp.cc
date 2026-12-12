/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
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
#include "package.h"
#include "sgiptype.h"
#include "tcpip.h"
#include "pkg_comm.h"
#include "pkg_busi.h"


UINT_4 timestamp();

TcpClient *ToSMG = new TcpClient;
TcpClient *sp = new TcpClient();
TcpServer *FromSMG;
int sequence=0;
int srcnode;
int ConnectFlag=0;
int ConnectFlag2=0;
char local_ip[16];
short local_port;
char smg_ip[16];
short smg_port;
int fd;
char buf[SGIP_MAX_LEN];
PTHead pkghead = new THead(0,0,0,0,0);
PTHead recvbuf,sendbuf;


//---------------------------------------------------------------------------

void   SGIP_Init(char t_local_ip[],short t_local_port,char t_smg_ip[],short t_smg_port,int t_srcnode)
{
        strcpy(local_ip,t_local_ip);
        local_port = t_local_port;
        strcpy(smg_ip,t_smg_ip);
        smg_port = t_smg_port;
        srcnode = t_srcnode;
        FromSMG = new TcpServer(local_port);
}

int   SGIP_Bind(char loginname[],char passwd[])
{

    int smg_ip_c;
    smg_ip_c = inet_addr(smg_ip);
    if( ToSMG->Connect(smg_ip_c,smg_port) != 0 )
    {
        return -1;
    }
   sendbuf = new TBind(srcnode,timestamp(),sequence++,1,loginname,passwd,"");
   sendbuf->Tostring(buf);

   ToSMG->TcpSelect(0);
   if( ToSMG->TcpWriteable() )
   {
     if ( ToSMG->TcpSend(buf,sendbuf->get_msg_len()) != sendbuf->get_msg_len() )
        {
                ToSMG->TcpClose();
                return -2;
        }
   }
   delete sendbuf;

   ToSMG->TcpSelect(5);
     if( ToSMG->TcpReadable() )
      {
	  if( ToSMG->TcpRecv(buf,SGIP_HEAD_LEN) != SGIP_HEAD_LEN )
          {
                ToSMG->TcpClose();
                return -3;
          }
          pkghead->Headfromstring(buf);

     	  if( pkghead->get_cmd_id() != SGIP_BIND_RESP )
          {
                ToSMG->TcpClose();
                return -3;
          }

       	    recvbuf = new TBindResp();
            recvbuf->Fromstring(buf);

          if ( recvbuf->get_result() != 0 )
          {
                ToSMG->TcpClose();
                return recvbuf->get_result();
          }
       }
                ConnectFlag=1;
                return 0;

}

int   SGIP_Submit(char spnumber[],
                char chargenumber[],
                int user_count,
                char usernumber[],
                char corpid[],
                char service_type[],
                UINT_1 fee_type,
                char fee_value[],
                char given_value[],
                UINT_1 agent_flag,
				UINT_1 mo_flag,
				UINT_1 priority,
				char expire_time[],
				char schedule_time[],
				UINT_1 report_flag,
				UINT_1 tp_pid,
				UINT_1 tp_udhi,
				UINT_1 message_coding,
				UINT_1 message_type,
				UINT_4 message_length,
				char message_content[],
				char reserve[],
		        UINT_4 *sequencenumber1,
                UINT_4 *sequencenumber2,
                UINT_4 *sequencenumber3)
{


  char *ptr;
  int stringlen,i;
  char usernumber1[1024];
  char usernumber2[][22]={"0000000000"};
  if (ConnectFlag == 0)
  {
        return -1;
  }

/*
  *sequencenumber1 = srcnode;
  *sequencenumber2 = timestamp();
  *sequencenumber3 = sequence++;
*/
  //Ö£½¨±ø modified 
  if(*sequencenumber3 == 0){
     *sequencenumber1 = srcnode;
     *sequencenumber2 = timestamp();
     *sequencenumber3 = sequence++;
  }

  if (user_count==1)
  {
	  strcpy(usernumber2[0],usernumber);
  }
 
  else
  {
  
	strcpy(usernumber1,usernumber);

	for(i=0;((ptr = strchr(usernumber1,'#'))!=(char *)NULL);i++)
	{
		stringlen=strlen(usernumber1)-strlen(ptr);
		strncpy(usernumber2[i],usernumber1,stringlen);
		usernumber2[i][stringlen]='\0';
		strcpy(usernumber1,usernumber+stringlen);
	}

  }


   sendbuf = new TSubmit(*sequencenumber1,*sequencenumber2,*sequencenumber3,
                         spnumber,
                         chargenumber,
                         user_count,
                         usernumber2,
                         corpid,
                         service_type,
                         fee_type,
                         fee_value,
                         given_value,
                         agent_flag,
		         mo_flag,
		         priority,
		         expire_time,
		         schedule_time,
		         report_flag,
		         tp_pid,
		         tp_udhi,
		         message_coding,
		         message_type,
		         message_length,
		         message_content,
		         reserve);

   sendbuf->Tostring(buf);

   ToSMG->TcpSelect(5);
   if( ToSMG->TcpWriteable() )
   {
     if ( ToSMG->TcpSend(buf,sendbuf->get_msg_len()) != sendbuf->get_msg_len() )
        {
                ToSMG->TcpClose();
                ConnectFlag=0;
                return -2;
        }
   }
   delete sendbuf;

   ToSMG->TcpSelect(5);
     if( ToSMG->TcpReadable() )
      {
	  if( ToSMG->TcpRecv(buf,SGIP_HEAD_LEN) != SGIP_HEAD_LEN )
          {
                ToSMG->TcpClose();
                ConnectFlag=0;
                return -3;
          }
          pkghead->Headfromstring(buf);

     	  if( pkghead->get_cmd_id() != SGIP_SUBMIT_RESP )
          {
                ToSMG->TcpClose();
                ConnectFlag=0;
                return -99;
          }

       	    recvbuf = new TSubmitResp();
            recvbuf->Fromstring(buf);

          if ( recvbuf->get_result() != 0 )
          {
                ToSMG->TcpClose();
                ConnectFlag=0;
                return recvbuf->get_result();
          }

       }

                 return 0;
}

int   SGIP_Unbind()
{

  ConnectFlag=0;

   sendbuf = new TUnbind(srcnode,timestamp(),sequence++);
   sendbuf->Tostring(buf);

   ToSMG->TcpSelect(0);
   if( ToSMG->TcpWriteable() )
   {
     if ( ToSMG->TcpSend(buf,sendbuf->get_msg_len()) != sendbuf->get_msg_len() )
        {
                ToSMG->TcpClose();
                return -2;
        }
   }
   delete sendbuf;

   ToSMG->TcpSelect(5);
     if( ToSMG->TcpReadable() )
      {
	  if( ToSMG->TcpRecv(buf,SGIP_HEAD_LEN) != SGIP_HEAD_LEN )
          {
                ToSMG->TcpClose();
                return -3;
          }
          pkghead->Headfromstring(buf);

     	  if( pkghead->get_cmd_id() != SGIP_UNBIND_RESP )
          {
                ToSMG->TcpClose();
                return -3;
          }

       	    recvbuf = new TBindResp();
            recvbuf->Fromstring(buf);

          if ( recvbuf->get_result() != 0 )
          {
                ToSMG->TcpClose();
                return recvbuf->get_result();
          }
       }
                ToSMG->TcpClose();
                return 0;

}

int   SGIP_Listen()
{
        if (FromSMG->Listen() == -1)
        {
                return 1;
        }
        return 0;
}


int   SGIP_GetPackage(int waittime,int *type,DeliverStr *t_Deliverstr,ReportStr *t_Reportstr)
{
  int recved=0;

 while (ConnectFlag2 != 1)
   {
        if( (fd=FromSMG->Accept()) == -1 )
        {
                return -1;
	}

        sp->TcpOpen(fd);

	sp->TcpSelectRead(waittime);
	        if( sp->TcpReadable() )
                {
			if( sp->TcpRecv(buf,SGIP_HEAD_LEN) != SGIP_HEAD_LEN )
                        {
                                sp->TcpClose();
                                break;
                        }
			if(pkghead->Headfromstring(buf) != 0)
                        {
			        sp->TcpClose();
                                break;
			}
			if(pkghead->get_cmd_id() != SGIP_BIND )
                        {
                                sp->TcpClose();
                                break;
                        }
        		if( sp->TcpRecv(buf+SGIP_HEAD_LEN,pkghead->get_msg_len()-SGIP_HEAD_LEN) != pkghead->get_msg_len()-SGIP_HEAD_LEN )
                        {
				sp->TcpClose();
                                break;
                        }
                        recvbuf = new TBind();
			recvbuf->Fromstring(buf);

			sendbuf = new TBindResp(recvbuf->get_seq_sid(),recvbuf->get_seq_time(),recvbuf->get_seq_num(),0,"");
        		sendbuf->Tostring(buf);
			if (sp->TcpSend(buf,sendbuf->get_msg_len()) != sendbuf->get_msg_len())
			{
                		sp->TcpClose();
                                break;
			}
                        else
                        {
                                ConnectFlag2 = 1;
                                recved = 1;
                                break;
                        }
	         }
                        if( recved!=1 )
                        {
                              return -1;
                        }
	}


 while ( ConnectFlag2 == 1)
 {
         sp->TcpSelectRead(waittime);
		if( sp->TcpReadable() )
                {
			if( sp->TcpRecv(buf,SGIP_HEAD_LEN) != SGIP_HEAD_LEN )
                        {
                                ConnectFlag2 = 0;
                                sp->TcpClose();
                                return -1;
                        }

        		if(pkghead->Headfromstring(buf) != 0)
                        {
                                ConnectFlag2 = 0;
                                sp->TcpClose();
                                return -2;
                        }
        		if( sp->TcpRecv(buf+SGIP_HEAD_LEN,pkghead->get_msg_len()-SGIP_HEAD_LEN) != pkghead->get_msg_len()-SGIP_HEAD_LEN )
                        {
                                ConnectFlag2 = 0;
                                sp->TcpClose();
                                return -3;
                        }
			switch( pkghead->get_cmd_id() )
                        {
                        case SGIP_DELIVER:
                                *type = 1;
                                recvbuf = new TDeliver();
								recvbuf->Fromstring(buf);
                                strcpy(t_Deliverstr->usernumber,recvbuf->get_user_number());
                                strcpy(t_Deliverstr->spnumber,recvbuf->get_sp_number());
                                t_Deliverstr->tp_pid = recvbuf->get_tp_pid();
                                t_Deliverstr->tp_udhi = recvbuf->get_tp_udhi();
                                t_Deliverstr->messagecoding = recvbuf->get_msg_coding();
                                t_Deliverstr->messagelength = recvbuf->get_msg_length();
                                strcpy(t_Deliverstr->messagecontent,recvbuf->get_msg_content());
                                sendbuf = new TDeliverResp(recvbuf->get_seq_sid(),recvbuf->get_seq_time(),recvbuf->get_seq_num(),0,"");
        	        			sendbuf->Tostring(buf);
		        	if (sp->TcpSend(buf,sendbuf->get_msg_len()) != sendbuf->get_msg_len())
		        	{
		        	      sp->TcpClose();
                                      return -4;
		        	}
                                return 0;
                        case  SGIP_REPORT:
                                *type = 2;
                                recvbuf = new TReport();
                                recvbuf->Fromstring(buf);
                                t_Reportstr->sequencenumber1 = recvbuf->get_sub_seq_sid();
                                t_Reportstr->sequencenumber2 = recvbuf->get_sub_seq_time();
                                t_Reportstr->sequencenumber3 = recvbuf->get_sub_seq_num();
                                strcpy(t_Reportstr->usernumber,recvbuf->get_user_number());
                                t_Reportstr->state = recvbuf->get_state();
                                t_Reportstr->errcode = recvbuf->get_err_code();
                                sendbuf = new TReportResp(recvbuf->get_seq_sid(),recvbuf->get_seq_time(),recvbuf->get_seq_num(),0,"");
        	        	sendbuf->Tostring(buf);
		        	if (sp->TcpSend(buf,sendbuf->get_msg_len()) != sendbuf->get_msg_len())
		        	{
		        	      sp->TcpClose();
                                      return -4;
		        	}
                                return 0;
                          }
                 }
 }
 return 0;
}
