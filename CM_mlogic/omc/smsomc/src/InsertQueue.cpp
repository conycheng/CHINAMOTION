/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "TUdp.h"
#include <iostream.h>
#include <fstream.h>

void ReadAllFiles(string dirname);


void* InsertQueue(void* param)
{
	cout << "Insert Queue Thread was Started!" << endl;

	string dirname = Common::omclog;//"/home/devp/omclog";
	cout << "OMCLOG Path = " << dirname << endl;

	while(1)
	{
		ReadAllFiles(dirname);

		sleep(3);
	}

	return 0;
}

void AddQueueToTail(string fName)
{

	ifstream fp(fName.c_str());

	char buffer[1024];

	while(1)
	{
		Common::Lock();
		if(Common::Queue.size() > 100)
		{
			Common::Unlock();
			fp.close();
			sleep(1);
			return;
		}
		Common::Unlock();

		if(fp.eof())
			break;

		memset(buffer,0,1024);
		fp.getline(buffer,1024);
		if(strlen(buffer) <= 0)
		{

			continue;
		}


		PACKET *pkt = new PACKET;
		if(!Common::Packet(&pkt->omc,(char*)buffer))
		{
			delete pkt;
			Common::log(Common::mode,"insert","%s","Error in Packet");
			continue;
		}

		ushort sequence = ntohs(pkt->omc.OMC_DATA_REPORT.sequence);
		pkt->timestamp = time(0L);
		pkt->rtimes = 0;
		pkt->seq = sequence;
		pkt->length = sizeof(pkt->omc);


		
		Common::Lock();
		if(Common::Queue.size() <= 100)
		{
			Common::log(Common::mode,"insert","Queue Added! Seq = %d",sequence);
			Common::Queue.insert(make_pair(sequence,pkt));
			Common::log(Common::mode,Common::backlog,"%s",buffer);
		}
		else
		{
			Common::Unlock();
			break;
		}
		Common::Unlock();
	}

	fp.close();

	cout << "File Name = " << fName << endl;
	
	string erase;
	erase = "rm " + fName;

	system(erase.c_str());
	
}

void ReadAllFiles(string dirname)
{
	DIR* dirp;
	struct dirent* direntp;
	dirp = opendir( dirname.c_str() );
	
	string fName;

	string obj;
	string firstname;
	string extname;


	if( dirp != NULL )
	{
		for(;;)
		{
			direntp = readdir( dirp );
			if( direntp == NULL ) break;
			obj = direntp->d_name;

			if(obj.length() < 9)
				continue;

			firstname = obj.substr(0,5);
			extname = obj.substr(obj.length () - 3,3);

			if(firstname == "smmid" && extname == "err")
			{
				fName = direntp->d_name;
				fName = dirname + "/"+ fName;
				Common::log(Common::mode,"insert","File Name is : %s",fName.c_str());
				AddQueueToTail(fName);
			}
		}
		closedir( dirp );
		free(direntp);
	}
}

