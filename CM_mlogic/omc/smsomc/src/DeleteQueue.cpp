/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "TUdp.h"

void* DeleteQueue(void* param)
{
	Common::log(Common::mode,
		"delete","%s","Delete Queue Thread was Started!");
	TUdp server;

	server.setHost(Common::aHost);
	server.setPort(Common::aPort);

	server.CreateServer();

	long length;
	OMC omc;
	long size = sizeof(omc);

	long ackSeq = 0;

	fd_set rset;
	int selectval;
	int iMaxSocket;

	int sd = server.getHandle();

	iMaxSocket = sd + 1;

	int want_timeout = 0;

	while(1)
	{
		FD_SET (sd, &rset);
		
		if (want_timeout)
		{
			struct timeval tv;

			tv.tv_sec = 0;
			tv.tv_usec = want_timeout;
			selectval = select(iMaxSocket, &rset, NULL, NULL, &tv);
		}
		else
			selectval = select(iMaxSocket, &rset, NULL, NULL, NULL);

		if(selectval <= 0)
			break;
		

		if (FD_ISSET (sd, &rset))
		{
			memset(&omc,0,sizeof(omc));

			if((length = server.Read((char*)&omc,size)) <= 0)
				continue;

			ackSeq = ntohs(omc.OMC_DATA_ACK.sequence);
			omc.OMC_DATA_ACK.sequence = ntohs(omc.OMC_DATA_ACK.sequence);
			omc.OMC_DATA_ACK.eventid = ntohs(omc.OMC_DATA_ACK.eventid);
			omc.OMC_DATA_ACK.syscode = ntohs(omc.OMC_DATA_ACK.syscode);
			
			
			Common::log(Common::mode,"recv","\tIncoming Data Is ...");
			Common::log(Common::mode,"recv","Ver = %d",omc.OMC_DATA_ACK.version);
			Common::log(Common::mode,"recv","Pwd = %s",omc.OMC_DATA_ACK.coauth);
			Common::log(Common::mode,"recv","Pdu = %d",omc.OMC_DATA_ACK.pdu_type);
			Common::log(Common::mode,"recv","Seq = %d",omc.OMC_DATA_ACK.sequence);
			Common::log(Common::mode,"recv","Sys = %d",omc.OMC_DATA_ACK.syscode);
			Common::log(Common::mode,"recv","Evt = %d",omc.OMC_DATA_ACK.eventid);
			Common::log(Common::mode,"recv","Omc = %d",omc.OMC_DATA_ACK.omcid);
			Common::log(Common::mode,"recv","Msg = %s",omc.OMC_DATA_ACK.message);

					

			if(strncmp(omc.OMC_DATA_ACK.coauth,Common::coAuth.c_str(),8))
				continue;

			if(omc.OMC_DATA_ACK.pdu_type != PDU_TYPE_ACK)
				continue;

			Common::Lock();
			QUEUE::iterator it = Common::Queue.find(ackSeq);
			if(it != Common::Queue.end())
			{
				delete (*it).second;
				Common::Queue.erase(it);
				
				Common::log(Common::mode,
					Common::handledlog,
					"seq = %d",
					omc.OMC_DATA_ACK.sequence);
				
				//handled data
			}
			Common::Unlock();
		}
	}
	return 0;
}
