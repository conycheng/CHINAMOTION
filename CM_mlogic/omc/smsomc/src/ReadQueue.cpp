/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "TUdp.h"
#include <vector>

void* ReadQueue(void* param)
{
	Common::log(Common::mode,"retrieve","%s","Read Queue Thread was Started!");
	TUdp client;

	client.setHost(Common::oHost);
	client.setPort(Common::oPort);

	client.CreateClient();

	long length;
	char buffer[1024];

	long cur;
	long prev;
	cur = prev = time(0L);

	while(1)
	{
		if(Common::NeedActiveTest)
		{
			cur = time(0L);

			if(cur - prev > Common::Interval)
			{
				++Common::seq %= MAXSEQ;
				OMC omc;

				memset(&omc.OMC_DATA,0,sizeof(omc));
				omc.OMC_DATA_REPORT.version = VERSION;
				memcpy(omc.OMC_DATA_REPORT.coauth,
					Common::coAuth.c_str(),8);
				omc.OMC_DATA_REPORT.pdu_type = PDU_TYPE_REPORT;
				omc.OMC_DATA_REPORT.sequence = htons(Common::seq);
				omc.OMC_DATA_REPORT.syscode = htons(Common::SysCode);
				omc.OMC_DATA_REPORT.eventid = htons(Common::EventCode);
				omc.OMC_DATA_REPORT.omcid = Common::site;
				omc.OMC_DATA_REPORT.state = state_report_info;
				memcpy(omc.OMC_DATA_REPORT.message,"Á´Â·²âÊÔ",sizeof("Á´Â·²âÊÔ"));

				long len = sizeof(omc);
				client.Write((char*)&omc.OMC_DATA,len);
				cout << "sequence = " << Common::seq << endl;
				prev = cur;
			}
		}
		
		Common::Lock();
		if(Common::Queue.size() <= 0)
		{
			Common::Unlock();
			sleep(1);
			continue;
		}

		QUEUE::iterator it;
		for(it = Common::Queue.begin();it != Common::Queue.end();it++)
		{
			PACKET *pkt = (*it).second;
			length = pkt->length;
			
			if(pkt->rtimes >= Common::TryTimes)
			{

				//handled data
				Log::log(Common::errorlog,
				pkt->omc.OMC_DATA_REPORT.message);

				delete pkt;
				Common::Queue.erase(it);
				Common::Unlock();
				continue;
			}

			if(pkt->timestamp + Common::MaxLive * pkt->rtimes <= time(0L))
			{
				memcpy(buffer,&pkt->omc.OMC_DATA_REPORT,length);
				
				Common::log(Common::mode,
					"retrieve","Send L=%d Trys=%d Seq=%d Msg=%s",length,pkt->rtimes,
					pkt->seq,
					pkt->omc.OMC_DATA_REPORT.message);
		
				//handled data
				Common::log(Common::mode,"send","\tSending Data Is ...");
				Common::log(Common::mode,"send","Ver = %d",pkt->omc.OMC_DATA_REPORT.version);
				Common::log(Common::mode,"send","Pwd = %s",pkt->omc.OMC_DATA_REPORT.coauth);
				Common::log(Common::mode,"send","Pdu = %d",pkt->omc.OMC_DATA_REPORT.pdu_type);
				Common::log(Common::mode,"send","Seq = %d",pkt->omc.OMC_DATA_REPORT.sequence);
				Common::log(Common::mode,"send","Sys = %d",pkt->omc.OMC_DATA_REPORT.syscode);
				Common::log(Common::mode,"send","Evt = %d",pkt->omc.OMC_DATA_REPORT.eventid);
				Common::log(Common::mode,"send","Sta = %d",pkt->omc.OMC_DATA_REPORT.state);
				Common::log(Common::mode,"send","Omc = %d",pkt->omc.OMC_DATA_REPORT.omcid);
				Common::log(Common::mode,"send","Msg = %s",pkt->omc.OMC_DATA_REPORT.message);

		
				pkt->rtimes++;
				client.Write(buffer,length);
			}
		}

		Common::Unlock();		


		usleep(1000*100);
		continue;
	}

	return 0;
}
