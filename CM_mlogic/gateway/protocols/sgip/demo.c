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
//#include "package.h"
#include "sgiptype.h"
//#include "tcpip.h"
//#include "pkg_comm.h"
//#include "pkg_busi.h"

int main()
{
	int recode;
	unsigned int sequencenumber1;
	unsigned int sequencenumber2;
	unsigned int sequencenumber3;
	int waittime;
	int type;
	DeliverStr t_Deliverstr;
	ReportStr  t_Reportstr;

	SGIP_Init("192.168.100.98",8802,"192.168.100.67",8801,390000);
	recode=SGIP_Bind("openet","openet");
	if (recode!=0)
	{
		printf("login failed, recode=%d\n",recode);
		exit(1);
	}

	recode=SGIP_Submit("12345",
                "8613823687074",
                1,
                "8613823687074",
                "330021",
                "",
                1,
                "0",
                "0",
                0,
				0,
				1,
				"",
				"",
				0,
				0,
				0,
				8,
				0,
				2,
				"12",
				"",
                &sequencenumber1,
                &sequencenumber2,
                &sequencenumber3);
	printf("SGIP_Submit() return code=%d\n",recode);
	recode=SGIP_Unbind();
	printf("SGIP_Unbind() return code=%d\n",recode);
	recode=SGIP_Listen();
	printf("SGIP_Listen() return code=%d\n",recode);
	while(1)
	{
		recode=SGIP_GetPackage(5,&type,&t_Deliverstr,&t_Reportstr);
		printf("return code=%d\n",recode);
		printf("type=%d\n",type);
		printf("username=%s\n",t_Deliverstr.usernumber);
		printf("spnumber=%s\n",t_Deliverstr.spnumber);
		printf("tppid=%d\n",t_Deliverstr.tp_pid);
		printf("udhi=%d\n",t_Deliverstr.tp_udhi);
		printf("coding=%d\n",t_Deliverstr.messagecoding);
		printf("length=%d\n",t_Deliverstr.messagelength);
		printf("messagecontent=%s@\n",t_Deliverstr.messagecontent);	
	}
}
