/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include<sys/types.h>
#include<sys/ipc.h>
#include<sys/shm.h>
#include<sys/sem.h>
#include<iostream.h>
#include<errno.h>
#include <stdio.h>

#include "../include/ComZone.h"

#define _debug

void pr(string msg)
{
#ifdef _debug
	cout << msg.c_str() << endl;
#endif
}

void getlines(char * buffer)
{
	int i, ch;

	for( i = 0; (i < 80) &&  ((ch = getchar()) != EOF) 
                        && (ch != '\n'); i++ )
	buffer[i] = (char)ch;

	buffer[i] = '\0';

}

static void usage() {
    string progname = "";

    cout << 
	    "Command Usage \n\n"
	    "\ttime   - modify time \n\t\t eg:time example.xml\n"
	    "\tbye    - exit from system manager\n"
		"\texit   - exit from system manager"
	 << endl;

}

void Modify(string ff,CComZone *pRuntime);

main() 
{ 
	int semid; 
	CComZone *pRuntime = new CComZone;
/*	if(!pRuntime->GetMem())
	{
		cout << "\tServer Control Wrong\n";
		exit(0);
	}
*/	
	
   char buffer[81];
   char command[] = {"SM Control>"};
   
	printf( command );
	while(true)
	{
		getlines(buffer);
		if(!strcmp(buffer,"exit") || !strcmp(buffer,"bye"))
		{
			break;
		}
		else if(!strncmp(buffer,"time ",5))
		{
			string ff("");
			ff.append(&buffer[5]);
			Modify(ff,pRuntime);
		}
		else
		{
			usage();
		}
		printf( command );
	}

//	pConsole->Remove_s();
	delete pRuntime;
	cout << "\t##退出管理器!" <<endl;
} 

void Modify(string ff,CComZone *pRuntime)
{
	COMZONE serv;
	if(!pRuntime->ReadServiceInfo(atol((char*)ff.c_str()),serv))
	{
		cout << "系统无此服务" <<endl;
		return;
	}

	serv.heartbeat = 1000;
	if(!pRuntime->WriteServiceInfo(atol((char*)ff.c_str()),serv))
	{
		cout << "系统无此服务" <<endl;
		return;
	}

	cout<< "\t服务名" 
		<< "\tXML文件名" 
		<<	endl;
	cout<< "--------------"
		<< "-------"
		<< endl;
	cout<< "\t" 
		<< serv.sServiceName
		<< "\t" 
		<< serv.sXMLFName
		<< endl;

	cout << " time  "<< serv.heartbeat << endl;
	cout<< "\t##时间修改成功!\n";
}
