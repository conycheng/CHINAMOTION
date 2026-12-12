/*
 * CM_MLogic - China Motion middleware archive (1992-2004)
 *
 * Copyright (c) 1992-2004 China Motion IT Ltd. All rights reserved.
 * Archived source code. No open-source license is granted.
 * See LICENSE and NOTICE for details.
 */
#include "msocket.h"
#include "printinfo.h"
#define LOG(msg,filename) Logfile(msg,filename)
//#define LOG(msg,filename) printf("%s\n",msg); 
#define FIXED_LENGTH 180 /**80* enclosed by zhst */ 
#define S	1	
#define F	0	
int sock = -1;
struct msg_t
{
	char *code;
	char *content;
};
void alarm_signal(int s)
{
	return ;
}
/*
struct msg_t ret_code[]=
{{"00","SUCCESS"},{"10","NO GAME"},{"11","INVALIDATE OPER-CODE"},{"12","LENGTH ERROR"},{"19","OTHER ERROR"},{"20","CREATE SOCKET FAILURE"},{"21","CONNECTION TIMEOUT"},{"22","SERVER NOT FOUND"},{"23","SEND FAILURE or TIMEOUT"},{"24","RECV FAILURE or TIMEOUT"},{"25","IP or PORT ERROR"},{"26","RETURN PACKET TOO SHORTER"},{NULL,NULL}};
*/
struct packet_t
{
	unsigned short msg_head_len;
	char body[500];
};



int InitialSocket(char *ip,char *port)
{	
	int ret = -1;

	if (ip && port)
	{
        	sock=Create(AF_INET,SOCK_STREAM,0);
        	if (sock > 0){
       			signal(SIGALRM,alarm_signal);
        		alarm(2);
        		ret=Connect(sock,ip,atoi(port),AF_INET);
        		alarm(0);
        		if (ret == 0)
			{
				signal(SIGPIPE,alarm_signal);
				return sock;
			}
			else
			{
        			Close(sock);
        			sock = -1;
                	}
        	}
	}
	return F;
}
int SendMsg(char *ip,char *port,char *original,char *result)
{
	int ret=-1;
	struct packet_t packet={0,};
	fd_set	read_set;

	LOG("Message --->","debug");
	
	if (original==NULL || strlen(original)!=FIXED_LENGTH || strlen(original)>=500){
		strcpy(result,"12");
		LOG(result,"debug");
		return F;
	}
	if (ip==NULL || strlen(ip)==0 || port==NULL || strlen(port)==0){
		strcpy(result,"25");
		LOG(result,"debug");
		return F;
	}	
	packet.msg_head_len=htons(2+strlen(original));
	strcpy(packet.body,original);
	if (sock <= 0){
		if (InitialSocket(ip,port) <= 0)
		{
			strcpy(result,"21");
			return F;
		}
	}
	if (sock > 0)
	{
		alarm(10);
		ret=Send(sock,(char *)&packet,2+strlen(original),0);
		alarm(0);
		if (ret<=0){
			strcpy(result,"23");
			LOG(result,"debug");
			Shutdown(sock,2);
			Close(sock);
			sock=0;
			return F;
		}
		FD_ZERO(&read_set);
		FD_SET(sock,&read_set);
		ret=Select(sock+1,&read_set,NULL,NULL,30);
		if (ret<=0){
			strcpy(result,"24");
			LOG(result,"debug");
			Shutdown(sock,2);
			Close(sock);
			sock=0;
			return F;
		}
		memset(&packet,0,sizeof(packet));
		alarm(10);
		ret=Recv(sock,(char *)&packet,500-1,0);
		alarm(0);
		if (ret<4){
			strcpy(result,"26");
			LOG(result,"debug");
			Shutdown(sock,2);
			Close(sock);
			sock=0;
			return F;
		}

		LOG("SUCESS","debug");
		*result=packet.body[0];
		*(result+1)=packet.body[1];
		//strncpy(result,packet.body,2);
//		Shutdown(sock,2);
//		Close(sock);
//		sock=0;
		return S;
	}
}	

#define LENGTH_SGIP_RESERVE 8
#define FIXED_LENGTH1 (FIXED_LENGTH + LENGTH_SGIP_RESERVE)

int SendMsg9581(char *ip,char *port,char *original,char *result)
{
	int ret=-1;
	struct packet_t packet={0,};
	fd_set	read_set;

	if (original==NULL || 
		strlen(original) > FIXED_LENGTH1 ||
		strlen(original) < FIXED_LENGTH  || 
		strlen(original)>=500)
	{
		strcpy(result,"12");
		return F;
	}

	if (ip==NULL || strlen(ip)==0 || port==NULL || strlen(port)==0)
	{
		strcpy(result,"25");
		return F;
	}	

	packet.msg_head_len=htons(2+strlen(original));
	strcpy(packet.body,original);
	if (sock <= 0)
	{
		if (InitialSocket(ip,port) <= 0)
		{
			strcpy(result,"21");
			return F;
		}
	}

	if (sock > 0)
	{
		alarm(10);
		ret=Send(sock,(char *)&packet,2+strlen(original),0);
		alarm(0);
		if (ret<=0)
		{
			strcpy(result,"23");
			LOG(result,"debug");
			Shutdown(sock,2);
			Close(sock);
			sock=0;
			return F;
		}
		
		FD_ZERO(&read_set);
		FD_SET(sock,&read_set);
		ret=Select(sock+1,&read_set,NULL,NULL,30);
		if (ret<=0)
		{
			strcpy(result,"24");
			LOG(result,"debug");
			Shutdown(sock,2);
			Close(sock);
			sock=0;
			return F;
		}
		
		memset(&packet,0,sizeof(packet));
		alarm(10);
		ret=Recv(sock,(char *)&packet,500-1,0);
		alarm(0);
		if (ret<4)
		{
			strcpy(result,"26");
			LOG(result,"debug");
			Shutdown(sock,2);
			Close(sock);
			sock=0;
			return F;
		}

		LOG("SUCESS","debug");
		*result=packet.body[0];
		*(result+1)=packet.body[1];
		return S;
	}
}	
