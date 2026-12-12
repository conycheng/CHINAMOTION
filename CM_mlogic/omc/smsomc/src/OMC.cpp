/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "OMC.h"

OMCRun::OMCRun()
{
}

OMCRun::~OMCRun()
{

}

void signal_handler(int signo)
{
	switch (signo)
	{
		case SIGHUP:  break;
		case SIGUSR1:  break;
		case SIGALRM:  break;
		case SIGCHLD:  break;
		default: break;
	}
}

int main(int argc,char *argv[])
{
	Common::log(TO_BOTH,"main","%s %s","Welcome to use","SmsOMC");
	Common::LoadSettings();

	OMCRun insertQueue;
	OMCRun readQueue;
	OMCRun deleteQueue;

	deleteQueue.Create(DeleteQueue,0);
	readQueue.Create(ReadQueue,0);
	insertQueue.Create(InsertQueue,0);

	deleteQueue.Join();
	readQueue.Join();
	insertQueue.Join();

	Common::Realease();
}


