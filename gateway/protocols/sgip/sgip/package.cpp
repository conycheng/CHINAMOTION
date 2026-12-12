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
#include <inttypes.h>
#include <sys/stat.h>
#include "package.h"
#include <pthread.h>

extern char filename[50];
extern long max_log_size;
extern ofstream ofs_ls;
extern ofstream ofs_tj;
extern pthread_mutex_t mutex_ofs_ls;
extern pthread_mutex_t mutex_ofs_tj;
extern pthread_mutex_t mutex_ofs_ts;


void THead::HeadDisplay(ostream &os)
{

	
	time_t now;
	time(&now);
	tm *aaa;
	aaa = localtime(&now);
	char ttt[20];
	char filename2[50];



	int logdate;
	char *cctime();
	UINT_4 timestamp();
	struct stat	stStat;

	pthread_mutex_lock( &mutex_ofs_ls );

	if(stat(filename, &stStat) < 0) {
		cerr <<  "Fail to get file status" ;
	}

	if (stStat.st_size > max_log_size)
	{
		logdate=timestamp();
	    if (logdate <= 1000000000)	
		{
			sprintf(filename,"../log/spproxy/spproxy.0%9d.log",logdate);
        }
        else
		{
			 sprintf(filename,"../log/spproxy/spproxy.%10d.log",logdate);
        }
		cout << "logfile name:" << filename << endl;
		ofs_ls.close();

		ofs_ls.open(filename,ios::app);
		if(!ofs_ls){
			cerr << "Error: create spproxy logfile" << endl;
			exit(1);
		}	
		ofs_ls << cctime() << "\tStart." << endl << endl;
		ofs_ls <<  "#EXAMPLE:" << endl;
		ofs_ls <<  "#SUBMIT :  HH24:MI:SS| SEQ1| SEQ2| SEQ3| SPNUMBER| USERNUMBER| RESULT" << endl;
		ofs_ls <<  "#DELIVER:  HH24:MI:SS| SEQ1| SEQ2| SEQ3| SPNUMBER| USERNUMBER| RESULT" << endl << endl << endl;
		
				ofs_tj.close();

		if (logdate <= 1000000000)
	    {  
			sprintf(filename2,"../log/spproxy/connect.0%9d.log",logdate);
		}
	    else
	    {
	      sprintf(filename2,"../log/spproxy/connect.%10d.log",logdate);
	    }
		cout << "logfile name:" << filename << endl;
		ofs_tj.open(filename2,ios::app);
		if(!ofs_tj){
			cerr << "Error: create spproxy logfile" << endl;
			exit(1);
		}



	}


	sprintf(ttt,"%02d:%02d:%02d",aaa->tm_hour,aaa->tm_min,aaa->tm_sec);
	os << ttt << "| " << seq_sid << "| " << seq_time << "| " << seq_num << "| ";

	pthread_mutex_unlock( &mutex_ofs_ls );


}

void THead::Headtostring(char *s)
{
	UINT_4 tmp = 0;
	int i = 0;

	tmp = htonl(msg_len);
	memcpy(s,&tmp,4);
	i+=4;

	tmp = htonl(cmd_id);
	memcpy(s+i,&tmp,4);
	i+=4;

	tmp = htonl(seq_sid);
	memcpy(s+i,&tmp,4);
	i+=4;

	tmp = htonl(seq_time);
	memcpy(s+i,&tmp,4);
	i+=4;

	tmp = htonl(seq_num);
	memcpy(s+i,&tmp,4);
	
}

int THead::Headfromstring(const char *s)
{
	UINT_4 tmp = 0;
	int i = 0;
	int result = 0;

	memcpy(&tmp,s,4);
	msg_len = ntohl(tmp);
	i+=4;

	memcpy(&tmp,s+i,4);
	cmd_id = ntohl(tmp);
	i+=4;

	memcpy(&tmp,s+i,4);
	seq_sid = ntohl(tmp);
	i+=4;

	memcpy(&tmp,s+i,4);
	seq_time = ntohl(tmp);
	i+=4;

	memcpy(&tmp,s+i,4);
	seq_num = ntohl(tmp);
	
	if( msg_len >= SGIP_MAX_LEN )
		return 1;

	switch(cmd_id){
	case SGIP_BIND:
		result =!( msg_len == BIND_LEN );
		break;
	case SGIP_BIND_RESP:
		result =!( msg_len == BIND_RESP_LEN );
		break;
	case SGIP_UNBIND:
		result =!( msg_len == UNBIND_LEN );
		break;
	case SGIP_UNBIND_RESP:
		result =!( msg_len == UNBIND_RESP_LEN );
		break;
	case SGIP_EXT_KEEP_ALIVE:
		result =!( msg_len == EXT_KEEP_ALIVE_LEN );
		break;
	case SGIP_BUSY:
		result =!( msg_len == EXT_KEEP_ALIVE_LEN );
		break;
	case SGIP_EXT_KEEP_ALIVE_RESP:
		result =!( msg_len == EXT_KEEP_ALIVE_RESP_LEN );
		break;
	case SGIP_SUBMIT:
		result =!( msg_len > SUBMIT_LEN );
		break;
	case SGIP_SUBMIT_RESP:
		result =!( msg_len == SUBMIT_RESP_LEN );
		break;
	case SGIP_DELIVER:
		result =!( msg_len > DELIVER_LEN );
		break;
	case SGIP_DELIVER_RESP:
		result =!( msg_len == DELIVER_RESP_LEN );
		break;
	case SGIP_REPORT:
		if( msg_len == REPORT_LEN+EXT_LEN || msg_len == REPORT_LEN ){
			result = 0;
		}else{
			result = 1;
		}
		break;
	case SGIP_REPORT_RESP:
		result =!( msg_len == REPORT_RESP_LEN );
		break;
	case SGIP_VFREPORT:
		if( msg_len >= VFREPORT_LEN ){
			result = 0;
		}else{
			result = 1;
		}
		break;
	case SGIP_VFREPORT_RESP:
		result =!( msg_len == VFREPORT_RESP_LEN );
		break;
	default:
		result = 1;
		break;
	}

	return result;
}

bool THead::IsMyResp(PTHead p)
{
	return  (( (cmd_id+0x80000000)==p->get_cmd_id() ) &&
				(seq_sid == p->get_seq_sid()) &&
				(seq_time == p->get_seq_time()) &&
				(seq_num == p->get_seq_num()) );
}

TPackageBuf::TPackageBuf(int n)
{
//	if( (n<10) || (n>22) ) n = 16;
	
	size = n;
	count = 0;
	rear=0;
	front=0;
	packages = new PTHead[size];
	pAckResp = new int[size];
	
	for(int i=0;i<size;i++)
	{
		pAckResp[i] = 0;	
		packages[i] = NULL;
	}
}

TPackageBuf::~TPackageBuf()
{
	for(int i=0;i<count;i++)
		delete packages[i];
	delete pAckResp;	
	delete packages;
}

int TPackageBuf::PutPackage(PTHead pkg)
{
	if(count == size){
		cout << "Packages Full" << endl;
		return -1;
	}
	//packages[count++] = pkg;
	//return 0;
	packages[rear]=pkg;
	count++;
	rear=(rear+1)%size;
	return 0;

}

PTHead TPackageBuf::GetPackage(int flag)
{
	PTHead tmp;
	tmp = packages[front];
	if(count == 0){
		cout << "Packages Empty" << endl;
		return NULL;
	}
	if(flag == 1){
		packages[front]=NULL;
		SetRespStat(front,0);
		count--;
		front=(front+1)%size;
		for(;;)
		{
			if( GetRespStat(front) != 1)
				break;
			OutPackage();	
		}
	}
	return tmp;
}

int TPackageBuf::OutPackage()
{
	if(count==0)
	{
		cout<<"delete from an empty TPackageBuf queue"<<endl;
		return -1;
     	}
	delete packages[front];
	packages[front]=NULL;
	SetRespStat(front,0);

	count--;
	front=(front+1)%size;
	return 0;
}

int TPackageBuf::PackagePosition(PTHead resp)
{
	int i;
	
	if(front<rear)
	{
		for(i=front;i<rear;i++)
			if(packages[i]->IsMyResp(resp))return i;	
	}
	else if(count != 0)
	{	
		for(i=front;i<size;i++)
			if(packages[i]->IsMyResp(resp))return i;	
		for(i=0;i<rear;i++)
			if(packages[i]->IsMyResp(resp))return i;	
	}

	return -1;
}

void TPackageBuf::SetRespStat(int position,int stat)
{
	pAckResp[position]=stat;
}

int TPackageBuf::GetRespStat(int position)
{
	return 	pAckResp[position];
}

int TPackageBuf::InRespPackage(PTHead pkg)
{
	int i;
	i=PackagePosition(pkg);
	if (i==-1)return -1;	
	if(i==front)
	{
		OutPackage();
		for(;;)
		{
			int b;
			b=GetRespStat(front);
			if (b!=1) return 0;
			OutPackage();	
		}
	}
	else
	{
		SetRespStat(i,1);
		return 0;	
	}
}

void TPackageBuf::ShowAllPackage()
{
	int i;
	char *tmp = new char[61];
	cout << "Number of package (count)== " << count << endl;
	cout<<" front:"<<front<<" rear:"<<rear<<endl;
	if(front<rear)
	{
		for(i=front;i<rear;i++)
		{
			cout << "NO:" << i << endl;
			packages[i]->Display();
		}
	}
	else if(count != 0)
	{
		cout << "front > rear" << endl;
		for(i=front;i<size;i++)
		{
			cout << "NO:" << i << endl;
			packages[i]->Display();
		}
		for(i=0;i<rear;i++)
		{
			cout << "NO:" << i << endl;
			packages[i]->Display();
		}
	}	
	cout << "End" << endl;

}
