/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "common.h"

ushort Common::seq = 0;

inline bool Common::Parser(char* buffer,INFO* info)
{
	string sp = "#";
	string in(buffer);
	int p;
	int id  = 0;

	while(1)
	{
		p = in.find_first_of(sp);
		if(p >=0)
		{
			switch(id)
			{
			case 0:
				info->dt = in.substr(0,p);
				break;
			case 1:
				info->errid = atol((in.substr(0,p)).c_str());
				break;
			case 2:
				info->host = in.substr(0,p);
				break;
			case 3:
				info->appname = in.substr(0,p);
				break;
			}

			id++;
			if((int)(in.length()) > p + 1)
				in = in.substr(p + 1,in.length() - p -1);
			else
			{
				Log::log("general",buffer);
				return false;
			}

			if(id == 4)
				break;
		}
		else
		{
			Log::log("general",buffer);
			return false;
		}
	}

	info->message = in;

	switch(info->errid)
	{
	case E_FATAL:// 0:  //致命错误
	case E_ERROR:// 1: // 错误
		info->errid = state_report_urgent;
		break;
	case E_WARNNING:      //2  警告
		info->errid = state_report_warning;
		break;
	case E_INFO://  3  //一般信息
	case E_DEBUG:// 4  //Debug信息
	default:
		info->errid = state_report_info;
		break;
	}

	return true;
}

inline bool Common::Packet(OMC *m_pOmc,char* buffer)
{		
	cout << "\tSequence=" << seq << "/" <<MAXSEQ << "\t" << buffer << endl;
	++seq %= MAXSEQ;
		
	//char	version;//版本	1byte 
	m_pOmc->OMC_DATA_REPORT.version = VERSION;

	//char	coauth[8];//共同体	 8bytes
	memcpy(m_pOmc->OMC_DATA_REPORT.coauth,Common::coAuth.c_str(),8);

	//char	pdu_type;//PDU类型	 1byte
	m_pOmc->OMC_DATA_REPORT.pdu_type = PDU_TYPE_REPORT;
		
	//ushort sequence;//报文序列号	  2bytes 
	m_pOmc->OMC_DATA_REPORT.sequence = htons(seq);
		
	//ushort syscode;//系统代码 2byte	
	m_pOmc->OMC_DATA_REPORT.syscode = htons(Common::SysCode);

	//char	omcid;//OMC代码   1byte
	m_pOmc->OMC_DATA_REPORT.omcid = Common::site;

	/*2003-04-25 16:22:16#
						3#
							mid#
						smlink#
							smlink started from smlink
							*/

	//char	state;//状态代码	 1byte 		
	//char	message[494];//

	INFO info;
	if(!Parser(buffer,&info))
		return false;
	
	//ushort eventid;//事件代码	 2bytes
	EvtDict::iterator it = evts.find(info.appname);
	if(it == evts.end())
		return false;

	ushort val  = (*it).second;

	//
	
	Common::log(Common::mode,"packet",
		"\tAppName = %s\tValue = %d",
		info.appname.c_str(),val);


	m_pOmc->OMC_DATA_REPORT.eventid = htons(val);//Common::EventCode);

	m_pOmc->OMC_DATA_REPORT.state = info.errid;
	
	memcpy(m_pOmc->OMC_DATA_REPORT.message,
		info.message.c_str(),info.message.length());

	return true;
}


inline void Common::UnPacket(OMC *m_pOmc,char* buffer,long length)
{
	memcpy(m_pOmc,buffer,length);
}

string Common::oHost;
long Common::oPort;

string Common::aHost;
long Common::aPort;

string Common::coAuth;
char Common::site;
ushort Common::SysCode;
ushort Common::EventCode;

long Common::TryTimes;
long Common::MaxLive;

bool Common::NeedActiveTest;
long Common::Interval;

string Common::omclog;
long Common::min;
long Common::max;

string Common::backlog;
string Common::handledlog;
string Common::errorlog;

QUEUE Common::Queue;
MODE Common::mode;

pthread_mutex_t Common::m_nLock = PTHREAD_MUTEX_INITIALIZER;

void Common::Lock()
{
	pthread_mutex_lock (&Common::m_nLock);
}

void Common::Unlock()
{
	pthread_mutex_unlock (&Common::m_nLock);
}

void Common::Realease()
{
	pthread_mutex_destroy(&Common::m_nLock);
}

Common::Common()
{

}

Common::~Common()
{

}

EvtDict Common::evts;

bool Common::LoadSettings()
{
	char docname[] = {"omc.xml"};

	TiXmlDocument doc(docname);
	bool loadOkay = doc.LoadFile();

	if ( !loadOkay )
	{
		printf( 
			"Could not load test file '%s'. Error='%s'. Exiting.\n", 
			docname,
			doc.ErrorDesc().c_str());
		exit( 1 );
	}

	TiXmlNode* node = 0;
	TiXmlElement* todoElement = 0;
	TiXmlElement* itemElement = 0;


	node = doc.FirstChild( "omc" );
	assert( node );
	todoElement = node->ToElement();
	assert( todoElement  );

	node = todoElement->FirstChildElement();
	assert( node );

	itemElement = node->ToElement();
	
	string xml;

	evts.clear();
	
	while(1)
	{
		assert( itemElement  );

		string value = itemElement->Value();
		
		if(value == "oServer")
		{
			oHost = *itemElement->Attribute("Host");
			xml = *itemElement->Attribute("Port");
			oPort = atol((char*)xml.c_str());

			cout << oHost << oPort << endl;
		}

		if(value == "aServer")
		{
			aHost = *itemElement->Attribute("Host");
			xml = *itemElement->Attribute("Port");
			aPort = atol((char*)xml.c_str());
			cout << aHost << aPort << endl;
		}
	
		if(value == "coAuth")
		{
			coAuth = *itemElement->Attribute("value");

			long l = coAuth.length();
			if(l < 8)
				for(int i=0;i<8-l;i++)
					coAuth = coAuth + " ";
			cout << coAuth << endl;
		}
		//<Site value = "sz" />
		if(value == "Site")
		{
			xml = *itemElement->Attribute("value");
			site = xml.at(0);

			cout << site << endl;
		}	
		
		//<Site value = "sz" />
		if(value == "SysCode")
		{
			xml = *itemElement->Attribute("value");
			SysCode = (ushort)atol((char*)xml.c_str());

			cout << SysCode << endl;
		}	

		if(value == "EventCode")
		{
			xml = *itemElement->Attribute("value");
			EventCode = (ushort)atol((char*)xml.c_str());

			cout << EventCode << endl;
		}
	
		//<evt name="smmid" value = "1" />
		if(value == "evt")
		{
			string e_name = *itemElement->Attribute("name");
			xml = *itemElement->Attribute("value");
			ushort e_val = (ushort)atol((char*)xml.c_str());
			evts.insert(make_pair(e_name,e_val));

			cout << "dict:" << e_name << " " << e_val << endl;
		}


		if(value == "Comm")
    {
      std::string tmp = *itemElement->Attribute("TryTimes");
   		TryTimes = atol((char*)tmp.c_str());
			if(TryTimes <=0) TryTimes = 1;
			if(TryTimes > 3) TryTimes = 3;
			
			tmp = *itemElement->Attribute("MaxLive");
   		MaxLive = atol((char*)tmp.c_str());
			if(MaxLive <=0) MaxLive = 1;
			if(MaxLive > 300) MaxLive = 300;

			cout << TryTimes << MaxLive << endl;
   }

		if(value == "HeartBeat")
    {
      std::string tmp = *itemElement->Attribute("Need");

			if(tmp == "Y" || tmp == "y")
   			NeedActiveTest = true;
			else
				NeedActiveTest = false;
			
			tmp = *itemElement->Attribute("Interval");
   		Interval = atol((char*)tmp.c_str());
			if(Interval <=10) Interval = 10;
			if(Interval > 300) Interval = 300;
   }

	//<omclog path = "/home/smrun/omclog/smmid.err" />
		if(value == "omclog")
		{
			omclog = *itemElement->Attribute("path");

			xml = *itemElement->Attribute("begin");
			min = atol((char*)xml.c_str());

			xml = *itemElement->Attribute("end");
			max = atol((char*)xml.c_str());
		}

	//<log back = "log/back.log" handled = "log/handled.log" />
		if(value == "log")
		{
			backlog = *itemElement->Attribute("back");
			handledlog = *itemElement->Attribute("handled");
			errorlog = *itemElement->Attribute("error");
			cout << "====" << endl;
		}
	//<logmode value = 2 />
		if(value == "logmode")
		{
			xml = *itemElement->Attribute("value");
			if(xml == "0")
				mode = TO_SCREEN;
			else if(xml == "1")
				mode = TO_FILE;
			else
				mode = TO_BOTH;
		}

		itemElement = itemElement->NextSiblingElement();//itemElement->NextSiblingElement();
		if(itemElement == 0)
			break;
	}

	return true;
}

string Common::getTime(long inTime)
{
	const long size = 1024;
	char outTime[size];
	tm* date = localtime(&inTime);
	memset(outTime,0,size);
	/*
	sprintf(outTime,"%02d-%02d %02d:%02d:%02d",
		date->tm_mon + 1,
		date->tm_mday,
		date->tm_hour,date->tm_min,date->tm_sec);
		*/
	strftime(outTime,size,"%Y-%m-%d %H:%M:%S",date);
	return outTime;
}



void Common::log(MODE method,string fname,char* fmt,...)
{
	const long MAX_LOGFORMAT_SIZE = 1024;		
	char logMsg[MAX_LOGFORMAT_SIZE]; 

	if(method == TO_NOTHING)
	{
		return ;
	}

	va_list argptr;
	va_start(argptr, fmt);
	vsprintf(logMsg,fmt,argptr);
	va_end( argptr );

	string cur = getTime(time(0L));
	cur = "[" + cur;
	cur = cur + "]\t";
	cur = cur + logMsg;
	
	if(method == TO_SCREEN || method == TO_BOTH)
	{
		printf("%s\n",cur.c_str());
	}
	if(method == TO_FILE|| method == TO_BOTH)
	{
		if(fname != "")
			Log::log(fname,logMsg);
	}
}
