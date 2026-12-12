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
#include <sys/msg.h>
#include <netinet/in.h>
#include <sys/socket.h>
#include <arpa/inet.h>
#include <netdb.h>
#include <inttypes.h>
#include <sys/stat.h>
#include <pthread.h>

#include "msgqry.h"
#include "package.h"
#include "sgiptype.h"
#include "tcpip.h"
#include "pkg_comm.h"
#include "pkg_busi.h"

int main()
{
	int recode;
	unsigned int sequencenumber1;
	unsigned int sequencenumber2;
	unsigned int sequencenumber3;
	int type;
	int RecvCount = 0;
	DeliverStr t_Deliverstr;
	ReportStr t_Reportstr;
    //SGIP_Init("61.141.129.156",8801,"211.96.96.211",9881,331040,60);
	SGIP_Init("192.168.0.95",9688,"192.168.0.95",8882,331040,"test","test",60);
	
	while(1)
	{		
	    recode=SGIP_GetPackage(&type,&t_Deliverstr,&t_Reportstr,1);
		if ( recode == 0 )
		{
			switch ( type )
			{
			case 1:
				printf("Receive a Deliver!\n");
				break;
			case 2:
				printf("Receive a Report!\n");		
				break;
			default:
				printf("Receive Err! \n");
				break;
			}
/*			printf("type=%d\n",type);
			printf("usernumber=%s\n", t_Deliverstr.usernumber);
			printf("spnumber=%s\n", t_Deliverstr.spnumber);
			printf("tppid=%d\n",t_Deliverstr.tp_pid);
			printf("udhi=%d\n",t_Deliverstr.tp_udhi);
			printf("messagecoding=%d\n", t_Deliverstr.messagecoding);
			printf("messagelength=%d\n", t_Deliverstr.messagelength);
			printf("messagecontent=%s\n", t_Deliverstr.messagecontent);			
*/
			RecvCount++;
			printf("收到Deliver包个数：%d\n", RecvCount);
            
            recode=SGIP_Submit("448","8613043433399",1,"8613043433399","34010","",1,"0","0",0,2,1,"","",1,0,0,0,0,4,"test","",
                &sequencenumber1,
                &sequencenumber2,
                &sequencenumber3);
		}
		
	}
}
