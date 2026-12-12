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
#define FIXED_LENGTH 80 
#define S	1	
#define F	0	
int sock = -1;
struct msg_t
{
	char *code;
	char *content;
};

/*
struct msg_t ret_code[]=
{{"00","SUCCESS"},{"10","NO GAME"},{"11","INVALIDATE OPER-CODE"},{"12","LENGTH ERROR"},{"19","OTHER ERROR"},{"20","CREATE SOCKET FAILURE"},{"21","CONNECTION TIMEOUT"},{"22","SERVER NOT FOUND"},{"23","SEND FAILURE or TIMEOUT"},{"24","RECV FAILURE or TIMEOUT"},{"25","IP or PORT ERROR"},{"26","RETURN PACKET TOO SHORTER"},{NULL,NULL}};
*/
struct packet_t
{
	unsigned short msg_head_len;
	char body[500];
};

struct INDIVIDUAL
{
	char id[25];
	char name[25];
	char frCode[25];
	char dwName[51];
	char cbType[25];
	char sbWage[25];
	char ylbxMonths[25];
	char grFund[25];

	char grjfFund[25];

	char yhrFund[25];
	char ylwhrFund[25];
	char qjMonths[25];
	char qjFund[25];
	char qjDate[25];

};

struct PARATY
{
	char frCode[25];
	char dwName[51];
	char chStatus[25];
	char dwzrs[25];
	char ylbxrs[25];
	char gsbxrs[25];
	char xybxrs[25];
	char ylobxrs[25];
	char sybxrs[25];
	char qjMonths[25];
	char qjFund[25];
	char qjDate[25];
	char djzh[25];
	char sfrq[25];
	char fzrq[25];
	char yxrq[25];
	char fzlb[25];
	char zjnsd[25];
	char zjnsrq[25];
	char nsfs[25];
};

struct INDIVIDUAL FormatIndividual(char *str)
{
	struct INDIVIDUAL tmp;
	int i,j,len=strlen(str),count=0;
	memset(&tmp,0,sizeof(tmp));
	for (i=j=0;i<len;i++)
	{
		if (str[i]=='\r' && str[i+1]=='\n')
		{
			count++;
			switch(count)
			{
			case 1:
				strncpy(tmp.id,str+j,i-j);
				break;
			case 2:
				strncpy(tmp.name ,str+j,i-j);
				break;
			case 3:
				strncpy(tmp.frCode ,str+j,i-j);
				break;
			case 4:
				strncpy(tmp.dwName ,str+j,i-j);
				break;
			case 5:
				strncpy(tmp.cbType ,str+j,i-j);
				break;
			case 6:
				strncpy(tmp.sbWage ,str+j,i-j);
				break;
			case 7:
				strncpy(tmp.ylbxMonths ,str+j,i-j);
				break;
			case 8:
				strncpy(tmp.grFund ,str+j,i-j);
				break;

			case 9:
				strncpy(tmp.grjfFund ,str+j,i-j);
				break;

			case 10:
				strncpy(tmp.yhrFund ,str+j,i-j);
				break;
			case 11:
				strncpy(tmp.ylwhrFund ,str+j,i-j);
				break;
			case 12:
				strncpy(tmp.qjMonths ,str+j,i-j);
				break;
			case 13:
				strncpy(tmp.qjFund ,str+j,i-j);
				break;
			case 14:
				strncpy(tmp.qjDate ,str+j,i-j);
				break;
			default:
				break;
			}
			i++;
			j=i+1;
			if (count==13)
			{
//				strcpy(memo,str+j);
				return tmp;
			}
		}
	}
	return tmp;
}

struct PARATY FormatParaty(char *str)
{
	struct PARATY tmp;
	int i,j,len=strlen(str),count=0;
	memset(&tmp,0,sizeof(tmp));
	for (i=j=0;i<len;i++)
	{
		if (str[i]=='\r' && str[i+1]=='\n')
		{
			count++;
			switch(count)
			{
			case 1:
				strncpy(tmp.frCode ,str+j,i-j);
				break;
			case 2:
				strncpy(tmp.dwName  ,str+j,i-j);
				break;
			case 3:
				strncpy(tmp.chStatus ,str+j,i-j);
				break;
			case 4:
				strncpy(tmp.dwzrs  ,str+j,i-j);
				break;
			case 5:
				strncpy(tmp.ylbxrs ,str+j,i-j);
				break;
			case 6:
				strncpy(tmp.gsbxrs ,str+j,i-j);
				break;
			case 7:
				strncpy(tmp.xybxrs  ,str+j,i-j);
				break;
			case 8:
				strncpy(tmp.ylobxrs ,str+j,i-j);
				break;
			case 9:
				strncpy(tmp.sybxrs  ,str+j,i-j);
				break;
			case 10:
				strncpy(tmp.qjMonths  ,str+j,i-j);
				break;
			case 11:
				strncpy(tmp.qjFund  ,str+j,i-j);
				break;
			case 12:
				strncpy(tmp.qjDate  ,str+j,i-j);
				break;
			case 13:
				strncpy(tmp.djzh  ,str+j,i-j);
				break;
			case 14:
				strncpy(tmp.sfrq  ,str+j,i-j);
				break;
			case 15:
				strncpy(tmp.fzrq  ,str+j,i-j);
				break;
			case 16:
				strncpy(tmp.yxrq  ,str+j,i-j);
				break;
			case 17:
				strncpy(tmp.fzlb  ,str+j,i-j);
				break;
			case 18:
				strncpy(tmp.zjnsd  ,str+j,i-j);
				break;
			case 19:
				strncpy(tmp.zjnsrq  ,str+j,i-j);
				break;
			case 20:
				strncpy(tmp.nsfs  ,str+j,i-j);
				break;
			default:
				break;
			}
			i++;
			j=i+1;
			if (count==20)
				return tmp;
		}
	}
	return tmp;
}
void alarm_signal(int s)
{
	return ;
}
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
int SendMsg(char *ip,char *port,char *original,char *msgOne,char *msgTwo,char *result)
{
	int ret=-1;
	char type[5] = {0,},pass[10] = {"778879"},idcard[20] ={0,};
	struct packet_t packet={0,};
	struct INDIVIDUAL indi ;
	struct PARATY para;
	fd_set	read_set;	
	if (original==NULL || strlen(original) < 4 || strlen(original)>=500){
		strcpy(result,"12");
		//LOG(result,"debug");
		return F;
	}
	if (ip==NULL || strlen(ip)==0 || port==NULL || strlen(port)==0){
		strcpy(result,"25");
		//LOG(result,"debug");
		return F;
	}	
	if ( strncmp(original,"CMP ",4) == 0)
	{
		strcpy(type,"1001");
		strcpy(idcard,original + 4);
	}
	else if (strncmp(original,"CMC ",4) == 0)
	{
		strcpy(type,"1011");
		strcpy(idcard,original + 4);
	}
	if (strlen( type ) <= 0)
	{
		strcpy(result,"99");
		return F;
	}
	sprintf(packet.body,"%s\r\n%s\r\n%s\r\n(END)\r\n",type,pass,idcard);
//	packet.msg_head_len=htons(2+strlen(original));
//	strcpy(packet.body,original);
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
		ret=Send(sock,packet.body,strlen(packet.body),0);
		alarm(0);
		if (ret<=0){
			strcpy(result,"23");
			//LOG(result,"debug");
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
			//LOG(result,"debug");
			Shutdown(sock,2);
			Close(sock);
			sock=0;
			return F;
		}
		memset(&packet,0,sizeof(packet));
		alarm(10);
		ret=Recv(sock,packet.body,500-1,0);
		alarm(0);
		if (ret<4){
			strcpy(result,"26");
			//LOG(result,"debug");
			Shutdown(sock,2);
			Close(sock);
			sock=0;
			return F;
		}
		if ( strcmp (type ,"1001") ==0)
		{
			memset((char *)&indi,0,sizeof(indi));
			indi = FormatIndividual(packet.body);
			sprintf(msgOne,"珠海社保信息:参加%s保险,工资%s元,养老缴费%s月,本金%s元,",indi.cbType,indi.sbWage ,indi.ylbxMonths ,indi.grFund );
			sprintf(msgTwo,"养老个人缴费本金%s元.医疗卡累计%s元,未划共%s元.详情见99018;zhldj.gov.cn",indi.grjfFund ,indi.yhrFund ,indi.ylwhrFund);
		}
		else
		{
			memset((char *)&para,0,sizeof(para));
			para = FormatParaty(packet.body);
			sprintf(msgOne,"珠海社保信息:%s,状态%s,养老人数%s,医疗人数%s,新欠%s。详情见99018:zhldj.gov.cn",
						para.frCode ,para.chStatus ,para.ylbxrs ,para.ylobxrs ,para.qjDate);
			*msgTwo = '\0';

		}
//		LOG("SUCESS","debug");
		*result='0';
		*(result+1)='0';
		Shutdown(sock,2);
		Close(sock);
		sock=0;
		return S;
	}
}	
